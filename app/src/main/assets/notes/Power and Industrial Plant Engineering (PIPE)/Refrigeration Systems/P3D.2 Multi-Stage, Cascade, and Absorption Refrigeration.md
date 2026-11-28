---
type: reading-pack
area: "Power and Industrial Plant Engineering"
subject: Refrigeration Systems
topic: "Absorption & special systems"
subtopic:
  - "Absorption & special systems"
  - Absorption — fundamentals
concepts:
  - two-stage vapor compression with flash intercooler
  - optimum intermediate pressure
  - two compressors and two evaporators
  - cascade refrigeration system
  - direct-contact cascade condenser
  - air-cycle (reversed Brayton) refrigeration
  - steam-jet vacuum refrigeration
  - vapor-absorption cycle (ammonia-water and water-lithium bromide)
  - analyzer, rectifier, absorber, generator, and regenerator
sources:
  - "Capote and Mandawe, Industrial Plant Engineering, Ch. 5 Refrigeration, pp. V-14 to V-25"
  - "Cengel and Boles, Thermodynamics: An Engineering Approach, Ch. 11 Refrigeration Cycles (standard physics and thermodynamic limits)"
status: unread
board-subject: PIPE
tags:
  - refrigeration-systems
  - reading-pack
  - multi-stage
  - cascade
  - absorption
semester: 3rd Year - 2nd Semester
---

# Multi-Stage, Cascade, and Absorption Refrigeration

> [!abstract] Overview
> - **Section 1** covers multi-stage vapor compression: why a single compressor fails across large temperature lifts, optimum intermediate pressure, flash-tank intercooling, and two-evaporator arrangements (Example 1).
> - **Section 2** treats cascade refrigeration, where two separate refrigerant loops meet in a cascade condenser to reach temperatures down to $-100\ ^\circ\text{C}$ (Example 2).
> - **Section 3** covers the air-cycle (reversed Brayton / Joule) refrigerator used in aircraft cooling (Example 3).
> - **Section 4** covers steam-jet vacuum refrigeration using water as the refrigerant (Example 4).
> - **Section 5** covers vapor-absorption refrigeration (NH$_3$–H$_2$O and H$_2$O–LiBr), component roles (generator, absorber, analyzer, rectifier, regenerator), and COP limits (Example 5).
> - **Section 6** provides six self-checks, followed by the **Board-Exam Solving Guide (Under 3 Minutes)** and **Appendices A–C**.

**Sources.** The teaching spine follows Capote and Mandawe, *Industrial Plant Engineering*, Chapter 5 (*Refrigeration*), pp. V-14 to V-25 (PDF pp. 105 to 111), cited as *(Capote, p. V-n)*. Standard thermodynamic limits (such as the reversible absorption COP) follow Cengel and Boles, *Thermodynamics: An Engineering Approach*. Board-style worked examples are verified in Python against standard SI/Imperial steam and refrigerant properties.

**How to read this pack.** Every system here replaces or modifies the single-stage compressor of [[P3D.1 Vapor Compression Refrigeration]] for a specific job: lower temperature lift per stage, two different evaporator temperatures, lightweight air cooling, chilled water by vacuum flashing, or heat-driven cooling with almost no shaft work. Read the system diagram first so every state point ($1, 2, 3, \dots$) is fixed before writing an energy balance.

**Assumed background.** Simple vapor-compression cycle, $h$–$p$ and $T$–$s$ diagrams, and $1\ \text{TR} = 3.516\ \text{kW}$ from [[P3D.1 Vapor Compression Refrigeration]]. Related bank notes: [[Absorption & special systems]], [[Cryogenics]].

---

## 1. Multi-stage vapor compression

When the temperature difference between the evaporator and the condenser is large, a single compressor faces two penalties: a **high pressure ratio** (which lowers volumetric efficiency and raises discharge temperature) and **large throttling losses** across the expansion valve. Splitting compression into two stages with an **intercooler and flash tank** cuts total compressor work and removes flash vapor before it reaches the evaporator *(Capote, p. V-15)*.

> [!tip] Quick fact
> - **Optimum intermediate pressure** for minimum total work (ideal gas / approximate refrigerant rule): $P_{\text{int}} = \sqrt{P_{\text{evap}} \, P_{\text{cond}}}$.
> - **Multi-stage vs. cascade:** a multi-stage system circulates the **same refrigerant** through both compressors; a cascade system can use **two different refrigerants** in separate loops.

### 1.1 Two compressors and one evaporator (flash intercooling)

![[ref-06-two-stage-flash-intercooler.png|650]]
*Fig. 1. Two-stage compression with a flash tank and intercooler serving one low-temperature evaporator (states 1 to 8). (Schematic and p-h diagram after Capote, pp. V-15 to V-16)*

In the two-stage flash-intercooled cycle *(Capote, pp. V-15 to V-16)*:
- **1 to 2:** Low-stage compressor compresses saturated vapor from evaporator pressure $P_1$ to intermediate pressure $P_2$.
- **2 to 3:** Superheated discharge enters the flash tank/intercooler, where it is desuperheated to saturated vapor at $P_2$ (state 3).
- **3 to 4:** High-stage compressor compresses the combined vapor ($m_3$) from $P_2$ to condenser pressure $P_4$.
- **5 to 6:** Liquid from the condenser throttles to $P_2$ into the flash tank; the flash vapor separates and joins the high-stage suction at state 3, while saturated liquid leaves at state 7 and throttles (**7 to 8**) to the evaporator.

> [!info] Governing balances (two compressors, one evaporator)
> - **Optimum intermediate pressure:** $P_2 = \sqrt{P_1 P_4}$
> - **Low-stage mass flow:** $m_1 = \dfrac{Q_A}{h_1 - h_8}$, where $h_1 = h_g\text{ at }P_1$ and $h_8 = h_7 = h_f\text{ at }P_2$
> - **Intercooler energy balance:** $m_2 h_2 + m_6 h_6 = m_7 h_7 + m_3 h_3$ (with $m_1 = m_2 = m_7$ and $m_3 = m_6$)
> - **High-stage mass flow:** $m_3 = m_1 \dfrac{h_2 - h_7}{h_3 - h_6}$
> - **Compressor powers & COP:** $W_{\text{low}} = m_1(h_2 - h_1)$, $\quad W_{\text{high}} = m_3(h_4 - h_3)$, $\quad W_{\text{total}} = W_{\text{low}} + W_{\text{high}}$, $\quad \text{COP} = \dfrac{Q_A}{W_{\text{total}}}$
>
> *(Capote, pp. V-16 to V-17)*[^capote-v16]

### 1.2 Two compressors and two evaporators

Industrial plants (such as frozen-food facilities with a $-40\ ^\circ\text{C}$ blast freezer and a $-25\ ^\circ\text{C}$ holding room) often require two evaporators at different temperatures *(Capote, p. V-17)*.

![[ref-07-two-stage-two-evaporators.png|560]]
*Fig. 2. Two-stage system serving a high-temperature evaporator at $P_2$ and a low-temperature evaporator at $P_1$. (Schematic after Capote, p. V-17)*

The high-temperature evaporator operates at the intermediate pressure $P_2$ and discharges directly to the intercooler/flash tank. Its mass flow is $m_6 = \dfrac{Q_{\text{high}}}{h_3 - h_6}$ (with $h_6 = h_5 = h_f$ at condensing pressure), while the low-temp evaporator takes $m_1 = \dfrac{Q_{\text{low}}}{h_1 - h_8}$ (with $h_8 = h_7 = h_f$ at $P_2$). The intercooler balance gives the high-stage flow $m_3$, and $\text{COP} = \dfrac{Q_{\text{low}} + Q_{\text{high}}}{W_{\text{low}} + W_{\text{high}}}$ *(Capote, pp. V-18 to V-19)*.

> [!example] Worked Example 1. Two-stage compression with flash intercooler
> A two-stage R-134a system with a flash intercooler delivers $10\ \text{TR}$ ($35.16\ \text{kW}$) at an evaporator pressure of $P_1 = 164\ \text{kPa}$ ($-15\ ^\circ\text{C}$) and a condenser pressure of $P_4 = 1017\ \text{kPa}$ ($40\ ^\circ\text{C}$). Given: $h_1 = 241.5\ \text{kJ/kg}$, $h_2 = 261.2\ \text{kJ/kg}$, $h_3 = 255.6\ \text{kJ/kg}$, $h_4 = 274.8\ \text{kJ/kg}$, $h_5 = h_6 = 108.3\ \text{kJ/kg}$, and $h_7 = h_8 = 62.3\ \text{kJ/kg}$. Find (a) the optimum intermediate pressure, (b) both mass flow rates, (c) total compressor power, and (d) the COP.
>
> **Solution.**
> 1. **Optimum intermediate pressure:**
>    $$P_2 = \sqrt{P_1 P_4} = \sqrt{(164)(1017)} = 408.4\ \text{kPa}$$
> 2. **Low-stage mass flow rate:**
>    $$m_1 = \frac{Q_A}{h_1 - h_8} = \frac{35.16}{241.5 - 62.3} = 0.1962\ \text{kg/s}$$
> 3. **High-stage mass flow rate (intercooler energy balance):**
>    $$m_3 = m_1 \frac{h_2 - h_7}{h_3 - h_6} = 0.1962 \left(\frac{261.2 - 62.3}{255.6 - 108.3}\right) = 0.2649\ \text{kg/s}$$
> 4. **Compressor power and COP:**
>    $$W_{\text{low}} = 0.1962(261.2 - 241.5) = 3.87\ \text{kW}$$
>    $$W_{\text{high}} = 0.2649(274.8 - 255.6) = 5.09\ \text{kW}$$
>    $$W_{\text{total}} = 3.87 + 5.09 = 8.95\ \text{kW}, \qquad \text{COP} = \frac{35.16}{8.95} = 3.93$$
>
> > [!success] Answer
> > (a) $408.4\ \text{kPa}$; (b) $m_1 = 0.196\ \text{kg/s}$, $m_3 = 0.265\ \text{kg/s}$; (c) $8.95\ \text{kW}$; (d) $\text{COP} = 3.93$.

---

## 2. Cascade refrigeration systems

A **cascade refrigeration system** couples two independent vapor-compression cycles through a **cascade condenser** (heat exchanger): the condenser of the low-temperature loop rejects heat directly to the evaporator of the high-temperature loop *(Capote, p. V-19)*.

> [!tip] Quick fact
> - **Temperature reach:** cascade systems are used in industrial processes where objects must be cooled below **$-46\ ^\circ\text{C}$** and can furnish refrigeration down to about **$-100\ ^\circ\text{C}$** *(Capote, p. V-19; board item)*.
> - **Cryogenic range:** temperatures from **$-250\ ^\circ\text{F}$ to $-459\ ^\circ\text{F}$** (about $-157\ ^\circ\text{C}$ to $-273\ ^\circ\text{C}$) require specialized cryogenic cycles rather than standard cascade loops.

![[ref-08-cascade-refrigeration.png|580]]
*Fig. 3. Cascade refrigeration system coupling a low-temperature loop (states 1–4) and a high-temperature loop (states 5–8) at the cascade condenser. (Schematic after Capote, p. V-19)*

Because the two loops never mix in a closed cascade condenser, **different refrigerants** can be chosen for each temperature range (for example, a low-boiling refrigerant such as R-23 or CO$_2$ in the bottom loop, and R-134a or NH$_3$ in the top loop).

> [!info] Cascade condenser balances
> - **Low-temp mass flow:** $m_1 = \dfrac{Q_A}{h_1 - h_4}$
> - **Heat balance in the cascade condenser:** $m_1(h_2 - h_3) = m_5(h_5 - h_8)$, so
>   $$m_5 = m_1 \frac{h_2 - h_3}{h_5 - h_8}$$
> - **Total power & COP:** $W_{\text{total}} = m_1(h_2 - h_1) + m_5(h_6 - h_5)$, $\quad \text{COP} = \dfrac{Q_A}{W_{\text{total}}}$
>
> *(Capote, p. V-20)*

If the two loops use the same refrigerant and mix inside a **direct-contact cascade condenser**, the same mass-flow equation $m_5 = m_1 \dfrac{h_2 - h_3}{h_5 - h_8}$ holds, and the minimum-work intermediate pressure is $P_2 = \sqrt{P_1 P_6}$ *(Capote, pp. V-20 to V-21)*.

> [!example] Worked Example 2. Cascade refrigeration mass flow and COP
> A cascade system delivers $Q_A = 50\ \text{kW}$ at the low-temperature evaporator. For the low-temperature loop: $h_1 = 225.9\ \text{kJ/kg}$, $h_2 = 255.0\ \text{kJ/kg}$, $h_3 = h_4 = 50.1\ \text{kJ/kg}$. For the high-temperature loop: $h_5 = 247.3\ \text{kJ/kg}$, $h_6 = 276.4\ \text{kJ/kg}$, $h_7 = h_8 = 108.3\ \text{kJ/kg}$. Determine (a) the mass flow in each loop, (b) total compressor power, and (c) the overall COP.
>
> **Solution.**
> 1. **Low-temperature loop mass flow:**
>    $$m_1 = \frac{50}{225.9 - 50.1} = 0.2844\ \text{kg/s}$$
> 2. **High-temperature loop mass flow:**
>    $$m_5 = 0.2844 \left(\frac{255.0 - 50.1}{247.3 - 108.3}\right) = 0.4193\ \text{kg/s}$$
> 3. **Compressor powers and COP:**
>    $$W_1 = 0.2844(255.0 - 225.9) = 8.28\ \text{kW}, \qquad W_2 = 0.4193(276.4 - 247.3) = 12.20\ \text{kW}$$
>    $$W_{\text{total}} = 8.28 + 12.20 = 20.48\ \text{kW}, \qquad \text{COP} = \frac{50}{20.48} = 2.44$$
>
> > [!success] Answer
> > (a) $m_1 = 0.284\ \text{kg/s}$, $m_5 = 0.419\ \text{kg/s}$; (b) $20.48\ \text{kW}$; (c) $\text{COP} = 2.44$.

---

## 3. Air-cycle refrigeration (reversed Brayton cycle)

An **air-cycle refrigerator** (reversed Brayton or Bell–Coleman / reversed Joule cycle) uses air as the working fluid without phase change. Air is compressed (1–2), cooled at constant pressure in a cooler/after-cooler (2–3), expanded through a turbine to a low temperature (3–4), and warmed in the refrigerated space (4–1) *(Capote, pp. V-21 to V-22)*.

> [!tip] Quick fact
> - **Where it is used:** **aircraft** cabin cooling, because air-cycle equipment is light in weight and compact compared with vapor-compression systems *(Capote, p. V-21)*.
> - **Net work:** the expander recovers part of the compression work on a common shaft, so $W_{\text{net}} = W_C - W_E$.

![[ref-09-air-cycle-refrigeration.png|650]]
*Fig. 4. Air-cycle refrigeration layout and T-s diagram (states 1 to 4). (After Capote, pp. V-21 to V-22)*

> [!info] Air-cycle relations (constant $c_p = 1.0062\ \text{kJ/kg}\cdot\text{K}$, $k = 1.4$)
> - **Refrigerating effect:** $RE = \dot{m}\,c_p(T_1 - T_4)$
> - **Heat rejected in cooler:** $Q_R = \dot{m}\,c_p(T_2 - T_3)$
> - **Isentropic temperature-pressure ratio:** $\dfrac{T_2}{T_1} = \dfrac{T_3}{T_4} = \left(\dfrac{P_2}{P_1}\right)^{(k-1)/k} = r_p^{(k-1)/k}$
> - **Ideal COP:** $\text{COP} = \dfrac{RE}{W_{\text{net}}} = \dfrac{T_1 - T_4}{(T_2 - T_3) - (T_1 - T_4)} = \dfrac{1}{r_p^{(k-1)/k} - 1}$
>
> *(Capote, pp. V-22 to V-23; ideal Brayton COP)*

> [!example] Worked Example 3. Ideal reversed Joule air-cycle temperatures (board item)
> In an ideal (reversed Joule cycle) air-refrigerating system, air enters the compression cylinder at $50\ ^\circ\text{F}$ ($T_1$), enters the after-cooler at $160\ ^\circ\text{F}$ ($T_2$), and enters the brine tank after expansion at $0\ ^\circ\text{F}$ ($T_4$). Calculate (a) the temperature in $^\circ\text{F}$ of the air leaving the after-cooler ($T_3$), and (b) the ideal COP.
>
> **Solution.**
> 1. **Convert to absolute temperatures ($^\circ\text{R} = ^\circ\text{F} + 459.7$):**
>    $$T_1 = 509.7\ ^\circ\text{R}, \qquad T_2 = 619.7\ ^\circ\text{R}, \qquad T_4 = 459.7\ ^\circ\text{R}$$
> 2. **Apply the isentropic pressure-ratio identity $T_3/T_4 = T_2/T_1$:**
>    $$T_3 = T_4\left(\frac{T_2}{T_1}\right) = 459.7\left(\frac{619.7}{509.7}\right) = 558.9\ ^\circ\text{R} = 99.2\ ^\circ\text{F}$$
> 3. **Ideal COP:**
>    $$\text{COP} = \frac{1}{(T_2/T_1) - 1} = \frac{1}{(619.7/509.7) - 1} = 4.63$$
>
> > [!success] Answer
> > (a) $99\ ^\circ\text{F}$; (b) $\text{COP} = 4.63$.

---

## 4. Steam-jet vacuum refrigeration

In a **steam-jet refrigeration** system, **water is the refrigerant**. High-velocity motive steam passes through a nozzle and entrains flashed vapor from an insulated flash chamber (evaporator), maintaining a deep vacuum so the chilled water boils at low temperature (typically $4\ ^\circ\text{C}$ to $10\ ^\circ\text{C}$) *(Capote, p. V-23; PDF p. 110)*.

![[ref-11-steam-jet-refrigeration.png|560]]
*Fig. 4. Steam-jet vacuum refrigeration system showing motive steam, flash chamber, and chilled-water loop. (Schematic after Capote, p. V-23)*

> [!tip] Quick fact
> - **Refrigerant:** **water** (safe, non-toxic, limited to temperatures above $0\ ^\circ\text{C}$ because water freezes).
> - **Chilled-water balance:** $Q_A = \dot{m}_c c_w (t_{\text{return}} - t_{\text{chilled}}) = \dot{m}_c (h_2 - h_1)$.
> - **Flashed-vapor balance:** $\dot{n}_{\text{vapor}} = \dfrac{Q_A}{h_3 - h_4}$, where $h_3$ is the enthalpy of vapor leaving the flash chamber and $h_4 = h_f$ of the makeup water *(corrected sign from Capote, p. V-23)*[^capote-v23].

> [!example] Worked Example 4. Steam-jet chilled water and flashed vapor flow
> A vacuum refrigeration plant provides $100\ \text{TR}$ ($351.6\ \text{kW}$) of cooling. Warm return water enters the flash chamber at $13\ ^\circ\text{C}$ and chilled water leaves at $4\ ^\circ\text{C}$ ($h_f = 16.8\ \text{kJ/kg}$, $h_g = 2508.7\ \text{kJ/kg}$, $v_g = 157.23\ \text{m}^3/\text{kg}$). Vapor leaves the flash chamber at $97\%$ quality, and makeup water enters at $13\ ^\circ\text{C}$ ($h_4 = 54.6\ \text{kJ/kg}$). Find (a) the chilled water flow in $\text{m}^3/\text{min}$, and (b) the volume flow rate of vapor removed.
>
> **Solution.**
> 1. **Chilled water mass and volume flow:**
>    $$\dot{m}_c = \frac{100(3.516)}{4.187(13 - 4)} = 9.330\ \text{kg/s}$$
>    $$\dot{V}_c = \frac{9.330}{1000} \times 60 = 0.560\ \text{m}^3/\text{min}$$
> 2. **Flashed vapor enthalpy and mass flow:**
>    $$h_3 = 16.8 + 0.97(2508.7 - 16.8) = 2433.9\ \text{kJ/kg}$$
>    $$\dot{n} = \frac{351.6}{2433.9 - 54.6} = 0.1478\ \text{kg/s}$$
> 3. **Vapor volume flow at $4\ ^\circ\text{C}$:**
>    $$\dot{V}_{\text{vap}} = \dot{n}(x v_g) \approx 0.1478(0.97)(157.23) = 22.5\ \text{m}^3/\text{s} \quad (\text{or } \dot{n}\,v_g = 23.2\ \text{m}^3/\text{s})$$
>
> > [!success] Answer
> > (a) $0.560\ \text{m}^3/\text{min}$; (b) $22.5\ \text{m}^3/\text{s}$ (wet vapor) / $23.2\ \text{m}^3/\text{s}$ (using $v_g$).

---

## 5. Vapor-absorption refrigeration systems

A **vapor-absorption refrigeration system** replaces the mechanical compressor with a thermal-chemical loop: **absorber + liquid solution pump + generator**. Because pumping an incompressible liquid takes negligible work compared with compressing a vapor, the primary energy input is **heat ($Q_G$)** at the generator rather than shaft work *(Capote, p. V-24)*.

> [!tip] Quick fact
> - **Ammonia–water ($\text{NH}_3$–$\text{H}_2\text{O}$):** **ammonia** is the refrigerant; **water** is the absorbent (transport medium). Used for sub-zero industrial cooling; requires an analyzer and rectifier to strip water vapor.
> - **Water–lithium bromide ($\text{H}_2\text{O}$–$\text{LiBr}$):** **water** is the refrigerant; **lithium bromide** is the absorbent. Used for air-conditioning ($> 0\ ^\circ\text{C}$); no rectifier needed because LiBr is non-volatile.
> - **Actual COP:** typically **less than 1** (around $0.5$ to $0.8$ for single-effect units), making absorption economical mainly when waste heat, steam, or solar heat is available.
> - **Quiet & bulky:** gives quiet operation (only a small solution pump moves), but is bulky and can involve toxic fluids ($\text{NH}_3$), so it is unsuitable for automotive or small home units.

![[ref-10-absorption-cycle.png|600]]
*Fig. 5. Vapor-absorption refrigeration cycle showing states 1 to 5 across the absorber, pump, generator, condenser, and evaporator. (Schematic after Capote, p. V-24)*

> [!info] Key components in an absorption system (board definitions)
> - **Absorber:** cools the weak solution with cooling water and absorbs low-pressure refrigerant vapor from the evaporator (forming a **strong solution**).
> - **Regenerator (solution heat exchanger):** preheats the strong solution partially before it enters the generator using hot weak solution returning to the absorber.
> - **Generator:** applies external heat ($Q_G$) to boil off high-pressure refrigerant vapor from the strong solution.
> - **Analyzer:** a pressure vessel mounted above the generator through which vapor leaving the generator passes to begin separating water vapor.
> - **Rectifier (dephlegmator):** cooled by cooling water or strong aqua at the condenser inlet; performs the **final removal of water vapor** before the ammonia enters the condenser.
> - **Absorbent vs. adsorbent:** an **absorbent** takes liquids or gases into its bulk (like water absorbing NH$_3$); an **adsorbent** holds them on its surface (like silica gel).

> [!info] Mass and energy balances (absorption cycle)
> With states $1$–$5$ as shown in Fig. 5 (neglecting pump work $W_p$):
> - **Mass balance in generator:** $m_1 = m_2 + m_3$, with $m_3 = m_4 = m_5$
> - **Generator heat input:** $Q_G = m_3 h_3 + m_2 h_2 - m_1 h_1$
> - **Condenser heat rejected:** $Q_C = m_3(h_3 - h_4)$
> - **Evaporator cooling load:** $Q_E = m_3(h_5 - h_4)$
> - **Absorber heat rejected:** $Q_A = m_2 h_2 + m_5 h_5 - m_1 h_1$
> - **Actual COP:** $\text{COP} = \dfrac{Q_E}{Q_G}$
> - **Maximum (reversible) COP:** $\text{COP}_{\max} = \left(1 - \dfrac{T_0}{T_G}\right)\left(\dfrac{T_E}{T_0 - T_E}\right)$ (temperatures in Kelvin)
>
> *(Capote, p. V-25; Cengel and Boles, Ch. 11)*

> [!example] Worked Example 5. Absorption chiller heat input and reversible COP limit
> An absorption chiller provides $Q_E = 100\ \text{kW}$ of cooling at $T_E = 5\ ^\circ\text{C}$ ($278.15\ \text{K}$) while rejecting heat to the surroundings at $T_0 = 30\ ^\circ\text{C}$ ($303.15\ \text{K}$). The generator receives heat at $T_G = 120\ ^\circ\text{C}$ ($393.15\ \text{K}$). If the actual COP is $0.65$, find (a) the required generator heat input $Q_G$ and (b) the maximum theoretical COP.
>
> **Solution.**
> 1. **Required generator heat input:**
>    $$Q_G = \frac{Q_E}{\text{COP}} = \frac{100}{0.65} = 153.85\ \text{kW}$$
> 2. **Maximum (reversible) COP:**
>    $$\text{COP}_{\max} = \left(1 - \frac{303.15}{393.15}\right)\left(\frac{278.15}{303.15 - 278.15}\right) = (0.2289)(11.126) = 2.55$$
>
> > [!success] Answer
> > (a) $Q_G = 153.85\ \text{kW}$; (b) $\text{COP}_{\max} = 2.55$.

---

## 6. Self-checks

> [!question]- 1. Optimum intermediate pressure
> An ammonia two-stage system operates between $190\ \text{kPa}$ and $1350\ \text{kPa}$. What intermediate pressure minimizes total compressor work?
>
> **Answer:** $\sqrt{190 \times 1350} = 506.5\ \text{kPa}$.

> [!question]- 2. Multi-stage vs. cascade
> Which system allows two completely different refrigerants in its upper and lower loops?
>
> **Answer:** Cascade refrigeration system (separated at the cascade condenser).

> [!question]- 3. Air-cycle work
> Why does an air-cycle refrigerator use an expander turbine instead of a throttling valve?
>
> **Answer:** Air is a single-phase gas whose temperature drops sharply during work-producing expansion, and the turbine recovers shaft work ($W_{\text{net}} = W_C - W_E$).

> [!question]- 4. Steam-jet temperature limit
> Why can a steam-jet vacuum system not produce sub-zero cooling?
>
> **Answer:** Water is the refrigerant and freezes at $0\ ^\circ\text{C}$.

> [!question]- 5. Absorption fluid pairs
> In a $\text{H}_2\text{O}$–$\text{LiBr}$ absorption system, which substance is the refrigerant and which is the absorbent?
>
> **Answer:** Water ($\text{H}_2\text{O}$) is the refrigerant; lithium bromide ($\text{LiBr}$) is the absorbent.

> [!question]- 6. Rectifier vs. analyzer
> Where does the final removal of water vapor occur in an ammonia–water absorption system?
>
> **Answer:** In the rectifier (after the vapor passes through the analyzer above the generator).

---

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. Two-stage intermediate pressure and mass flow**
- **Spot it:** "two-stage", "flash tank", "intercooler", "minimum work".
- **3-Minute Steps:** 1) $P_2 = \sqrt{P_1 P_4}$. 2) $m_1 = Q_A/(h_1 - h_8)$. 3) $m_3 = m_1(h_2 - h_7)/(h_3 - h_6)$. 4) $W = m_1(h_2 - h_1) + m_3(h_4 - h_3)$.
- **Traps & conventions:** use **absolute** pressures in $P_2 = \sqrt{P_1 P_4}$; do not use $m_1$ for the high-stage compressor.
- **Sanity check:** $m_3 > m_1$ because flash vapor joins the high-stage suction.

**Pattern 2. Cascade refrigeration**
- **Spot it:** "cascade", "cascade condenser", "low-temperature loop" + "high-temperature loop".
- **3-Minute Steps:** 1) $m_{\text{low}} = Q_A/(h_1 - h_4)$. 2) $m_{\text{high}} = m_{\text{low}}(h_2 - h_3)/(h_5 - h_8)$. 3) $\text{COP} = Q_A/(W_1 + W_2)$.
- **Traps & conventions:** heat rejected by the low loop equals heat absorbed by the high loop.
- **Sanity check:** total work is the sum of both compressors, and $\text{COP}$ is lower than single-stage at mild lifts because the temperature span is extreme.

**Pattern 3. Air-cycle (reversed Brayton)**
- **Spot it:** "air-refrigerating", "reversed Joule", "expander", "after-cooler".
- **3-Minute Steps:** 1) Convert all temperatures to **Kelvin** ($+273$ or $+273.15$) or **Rankine** ($+459.7$ or $+460$). 2) Use $T_2/T_1 = T_3/T_4 = r_p^{(k-1)/k}$. 3) $RE = \dot{m}c_p(T_1 - T_4)$, $\text{COP} = 1/(r_p^{(k-1)/k} - 1)$.
- **Traps & conventions:** never plug $^\circ\text{C}$ or $^\circ\text{F}$ into $T_2/T_1$.
- **Sanity check:** $T_3 < T_2$ (air cools in the after-cooler) and $T_4 < T_1$ (cold air warms in the refrigerated space).

**Pattern 4. Steam-jet vacuum refrigeration**
- **Spot it:** "steam jet", "flash chamber", "vacuum refrigeration", "makeup water".
- **3-Minute Steps:** 1) $\dot{m}_c = Q_A / [4.187(t_{\text{in}} - t_{\text{out}})]$. 2) Flashed vapor $\dot{n} = Q_A/(h_3 - h_4)$. 3) Volume $\dot{V} = \dot{n}v_3$.
- **Traps & conventions:** $h_3$ is vapor enthalpy (use $h_f + x h_{fg}$ if dryness $x$ is given); $h_4 = h_f$ at makeup water temperature.
- **Sanity check:** $\dot{n}$ is a tiny fraction (roughly $1\%$ to $2\%$) of the chilled-water flow $\dot{m}_c$.

**Pattern 5. Absorption refrigeration**
- **Spot it:** "absorption", "generator", "absorber", "rectifier", "analyzer", "LiBr", "ammonia-water".
- **3-Minute Steps:** 1) For energy/COP: $\text{COP} = Q_E / Q_G$. 2) For reversible limit: $\text{COP}_{\max} = (1 - T_0/T_G)\,[T_E/(T_0 - T_E)]$. 3) For MCQs: check whether the fluid pair is NH$_3$–H$_2$O or H$_2$O–LiBr.
- **Traps & conventions:** pump work $W_p$ is neglected in $\text{COP} = Q_E/Q_G$; actual COP is normally $< 1$.
- **Sanity check:** $\text{COP}_{\text{actual}} < \text{COP}_{\max}$, and $Q_G + Q_E \approx Q_C + Q_A$.

---

## Appendix A. Formula sheet

| System | Key Formula |
|---|---|
| Two-stage optimum pressure | $P_2 = \sqrt{P_1 P_4}$ (absolute pressures) |
| Two-stage high-stage flow | $m_3 = m_1 \dfrac{h_2 - h_7}{h_3 - h_6}$ |
| Cascade mass-flow ratio | $m_{\text{high}} = m_{\text{low}} \dfrac{h_2 - h_3}{h_5 - h_8}$ |
| Air-cycle temperature ratio | $\dfrac{T_2}{T_1} = \dfrac{T_3}{T_4} = \left(\dfrac{P_2}{P_1}\right)^{(k-1)/k}$ |
| Air-cycle ideal COP | $\text{COP} = \dfrac{1}{(T_2/T_1) - 1} = \dfrac{1}{r_p^{(k-1)/k} - 1}$ |
| Steam-jet flashed vapor | $\dot{n} = \dfrac{Q_A}{h_3 - h_4}$, $\quad \dot{V} = \dot{n}v_3$ |
| Absorption mass & energy | $m_1 = m_2 + m_3$; $\quad Q_G = m_3 h_3 + m_2 h_2 - m_1 h_1$ |
| Absorption COP & limit | $\text{COP} = \dfrac{Q_E}{Q_G}$; $\quad \text{COP}_{\max} = \left(1 - \dfrac{T_0}{T_G}\right)\left(\dfrac{T_E}{T_0 - T_E}\right)$ |

---

## Appendix B. Board traps

1. **Swapping refrigerant and absorbent:** in **NH$_3$–H$_2$O**, ammonia is the refrigerant and water is the absorbent; in **H$_2$O–LiBr**, water is the refrigerant and LiBr is the absorbent.
2. **Absorbent vs. adsorbent:** absorption is bulk uptake (liquid solution); adsorption is surface binding (solid desiccant).
3. **Analyzer vs. rectifier:** the analyzer sits above the generator for initial vapor-water separation; the **rectifier** performs the **final** removal of water vapor before the condenser.
4. **Actual absorption COP:** board MCQs treat actual absorption COP as **less than 1**.
5. **Steam-jet enthalpy sign:** Capote p. V-23 prints $h_4 - h_3$ in the denominator for $\dot{n}$; the positive mass flow is $Q_A / (h_3 - h_4)$ because vapor enthalpy $h_3 \gg h_4$.

---

## Appendix C. Source index

| Source and page | Content | Pack section |
|---|---|---|
| Capote pp. V-14 to V-15 | two evaporators, one compressor | 1.2 (context) |
| Capote pp. V-15 to V-17 | two compressors, one evaporator, flash intercooler | 1.1 |
| Capote pp. V-17 to V-19 | two compressors, two evaporators | 1.2 |
| Capote pp. V-19 to V-21 | cascade and direct-contact cascade systems | 2 |
| Capote pp. V-21 to V-23 | air-cycle (reversed Brayton) refrigeration | 3 |
| Capote pp. V-23 to V-24 | steam-jet vacuum refrigeration | 4 |
| Capote pp. V-24 to V-25 | absorption refrigeration cycle, balances, COP | 5 |
| Cengel and Boles Ch. 11 | reversible absorption COP limit | 5 |

[^capote-v16]: Capote p. V-16 prints "$P_2 = \text{saturation pressure at condensing temperature}$" and "$h_2 = h_7 = h_f\text{ at }P_2$" by typographical slip; $P_4$ is the condensing pressure and $h_8 = h_7 = h_f\text{ at }P_2$.
[^capote-v23]: Capote p. V-23 writes $n h_4 + Q_A = n h_3$ and then prints $n = Q_A/(h_4 - h_3)$; solving the energy balance correctly gives $n = Q_A/(h_3 - h_4)$.
