---
type: reading-pack
area: "Power and Industrial Plant Engineering"
subject: Thermodynamics 1
topic: "Ideal gases & processes"
subtopic:
  - Gas laws & equation of state
  - Gas processes
  - Gas property calculations
  - Steam quality & properties
  - Saturation & phase change
  - Specific heat & calorimetry
  - Carnot cycles
concepts:
  - absolute, gage and vacuum pressure, temperature scales
  - ideal gas law, gas constant R, mass and density of gases
  - constant volume, constant pressure, isothermal, isentropic and polytropic processes
  - work, change of internal energy and enthalpy of an ideal gas
  - specific heats cp, cv and k, calorimetry and mixing
  - saturated liquid and vapor, quality, h = hf + x hfg
  - rigid vessel and constant pressure steam processes
  - entropy change, Carnot efficiency, air-standard Otto cycle
sources:
  - "ALCO, Philippine ME board problems, Thermodynamics, printed pp. 1-71 (PDF pp. 4-39): Properties, Laws of Thermodynamics, Thermodynamic Cycle, Pure Substance, Heat Capacity"
  - "Standard textbook theory (Cengel and Boles; Sta. Maria; Faires): marked as standard textbook result in the text"
status: unread
board-subject: PIPE
tags:
  - thermodynamics-1
  - reading-pack
  - ideal-gas
  - steam-properties
  - heat-capacity
  - alco
semester: 2nd Year - 1st Semester
needs:
  - "[[Equations of State; Ideal and Real Gases]]"
  - "[[Energy, Work, Heat, and the First Law for Closed Systems]]"
  - "[[Entropy]]"
---
# Thermodynamic Properties and Processes of Gases and Vapors

> [!abstract] Overview
> - **Section 1** sets pressure (absolute, gage, vacuum), temperature scales, density and specific gravity.
> - **Section 2** covers the ideal gas law, gas constants and tank problems (Example 1).
> - **Section 3** lists the five gas processes with their work and heat formulas (Examples 2 and 3).
> - **Section 4** covers specific heats, calorimetry and entropy of mixing (Examples 4 and 5).
> - **Section 5** covers wet steam, quality, the saturation tables and steam processes (Examples 6 and 7).
> - **Section 6** covers Carnot and Otto cycles (Example 8).
> - A solving guide, self-checks and three appendices close the pack.

**Sources.** The problems come from the ALCO board problem book (Thermodynamics, ME boards 1982 to 1999). It has no teaching text, so the theory in Sections 1 to 6 is the standard textbook result (Cengel and Boles, Sta. Maria) and is marked *(standard textbook result)*. Every ALCO problem is cited as *(ALCO, Thermodynamics No. n, p. n)* with the book's printed page. Capote and Mandawe does not cover this topic.

**How to read this pack.** Most board thermodynamics problems use one of three tools: $pV = mRT$, a process relation from Section 3, or the steam relation $h = h_f + xh_{fg}$. The pack gives each tool, then a board problem that uses it. Work in absolute pressure and absolute temperature every time.

**Assumed background.** Unit conversion and algebra only. The question-bank notes are [[Thermodynamic fundamentals & properties]], [[Ideal gases & processes]] and [[Pure substances & steam properties]]; the course notes are [[Properties of Pure Compressible Substances]] and [[Equations of State; Ideal and Real Gases]] (see [[Thermodynamics 1 Overview]]).

## 1. Pressure, temperature and density

![[thermo-01-pressure-scales.png|520]]
*Fig. 1. Gage, vacuum and absolute pressure measured from the same atmospheric line.*

> [!info] Pressure *(standard textbook result)*
> - $p_{abs} = p_{atm} + p_{gage}$; for a vacuum, $p_{abs} = p_{atm} - p_{vac}$.
> - A fluid column gives $p = \rho g h = \gamma h$. For sea water at SG 1.03 and 2000 m depth: $p = (1.03)(9.81)(2000) = 20{,}209$ kPa, about 20.2 MPa *(ALCO, Thermodynamics No. 1, p. 1)*.
> - Standard atmosphere: 101.325 kPa = 14.7 psia = 760 mm Hg = 29.92 in Hg.
> - The ALCO solutions convert with 14.7 psi per 101.325 kPa: 35 psig is $35(101.325/14.7) = 241.25$ kPa gage, or 342.57 kPa absolute *(ALCO, Thermodynamics No. 4, p. 2)*.

> [!info] Temperature scales *(standard textbook result)*
> - $K = {}^\circ C + 273$ (273.15 for exact work); ${}^\circ R = {}^\circ F + 460$; ${}^\circ F = \tfrac{9}{5}{}^\circ C + 32$.
> - A temperature difference of 1 K equals 1 °C, and 1 R equals 1 °F.
> - Ice point 273 K = 491.67 R; 400 K = 720 R; 700 K = 800.6 °F *(ALCO, Thermodynamics Nos. 12 and 13, pp. 4-5)*.

> [!info] Density, specific volume, specific gravity *(standard textbook result)*
> - $\rho = m/V$, $v = V/m = 1/\rho$, SG = $\rho/\rho_{water}$ with $\rho_{water} = 1000$ kg/m³ (62.4 lb/ft³).
> - Volumes add when liquids mix completely: 100 g of water and 150 g of alcohol (790 kg/m³) give $V = 0.100/1000 + 0.150/790 = 2.899\times 10^{-4}$ m³, so $v = 1.1596$ cm³/g and SG = 0.862 *(ALCO, Thermodynamics Nos. 25 and 26, pp. 10-11)*.
> - A 2 m diameter, 3 m high tank of SG 0.9 oil holds $0.9(1000)\tfrac{\pi}{4}(2)^2(3) = 8482$ kg *(ALCO, Thermodynamics No. 24, p. 10)*.

> [!tip] Quick fact
> Flow energy is $pV$ per unit mass. If 124 L/min carries 2 kJ/s, then $p = 2(60)/0.124 = 967.7$ kPa = 140.4 psi *(ALCO, Thermodynamics No. 33, p. 15)*. Enthalpy $h = u + pv$ in any unit set: $9800 = u + 1000(6.5)$ gives $u = 3300$ ft-lb/lb *(ALCO, Thermodynamics No. 34, p. 15)*.

## 2. The ideal gas law

> [!info] Equation of state *(standard textbook result)*
> $$pV = mRT \qquad pv = RT \qquad pV = nR_uT$$
> $R = R_u/M$ with $R_u = 8.314$ kJ/kmol-K; $R_{air} = 0.287$ kJ/kg-K (53.3 ft-lb/lb-R). Use **absolute** $p$ and $T$. For air at 3200 lb/ft² and 800 R, $v = RT/p = 53.3(800)/3200 = 13.33$ ft³/lb *(ALCO, Thermodynamics No. 44, p. 21)*.[^t44]

> [!info] Fixed-mass shortcut *(standard textbook result)*
> $$\frac{p_1V_1}{T_1} = \frac{p_2V_2}{T_2}$$
> Cancel what stays constant: constant $T$ gives Boyle's law, constant $V$ gives $p_1/T_1 = p_2/T_2$, constant $p$ gives $V_1/T_1 = V_2/T_2$.

> [!tip] Quick fact
> A tire at 30 psig and 50 °F, heated to 75 °F at constant volume, reads $(44.7)(535/510) - 14.7 = 32.19$ psig, not $30(535/510)$. The gage pressure must be turned into absolute first *(ALCO, Thermodynamics No. 51, p. 24)*.

![[thermo-02-pv-gas-processes.png|480]]
*Fig. 2. The five ideal gas processes drawn from one state on the p-V plane.*

> [!example] Worked Example 1. Air removed from a tank at constant temperature (ALCO Thermodynamics No. 69)
> A 3 m³ tank of compressed air falls from 700 kPa to 180 kPa while the temperature stays at 28 °C. What percentage of the mass was used? *(ALCO, Thermodynamics No. 69, p. 33)*
>
> **1. Mass before and after** ($T = 301$ K, $R = 0.287$)
>
> $m_1 = \dfrac{700(3)}{0.287(301)} = 24.31$ kg, $\quad m_2 = \dfrac{180(3)}{0.287(301)} = 6.25$ kg
>
> **2. Fraction removed**
>
> Same $V$, $R$, $T$, so the mass is proportional to pressure: $\dfrac{m_1 - m_2}{m_1} = \dfrac{700 - 180}{700} = 0.7429$.
>
> > [!success] Answer
> > 74.29%, the book's 74 (choice A).

## 3. Ideal gas processes

> [!info] Process relations *(standard textbook result)*
> | Process | Relation | Work $\int p\,dV$ | Heat $Q$ |
> |---|---|---|---|
> | Constant volume | $p_1/T_1 = p_2/T_2$ | 0 | $mc_v\Delta T = \Delta U$ |
> | Constant pressure | $V_1/T_1 = V_2/T_2$ | $p(V_2 - V_1) = mR\Delta T$ | $mc_p\Delta T = \Delta H$ |
> | Isothermal | $pV = C$ | $p_1V_1\ln(V_2/V_1) = p_1V_1\ln(p_1/p_2)$ | $Q = W$, $\Delta U = 0$ |
> | Isentropic | $pV^k = C$ | $\dfrac{p_2V_2 - p_1V_1}{1 - k}$ | 0 |
> | Polytropic | $pV^n = C$ | $\dfrac{p_2V_2 - p_1V_1}{1 - n}$ | $mc_n\Delta T$ |
>
> For the polytropic and isentropic cases: $\dfrac{T_2}{T_1} = \left(\dfrac{V_1}{V_2}\right)^{n-1} = \left(\dfrac{p_2}{p_1}\right)^{(n-1)/n}$ (use $k$ for the isentropic case). For any ideal gas, $\Delta U = mc_v\Delta T$ and $\Delta H = mc_p\Delta T$ in every process.

> [!tip] Quick fact
> Compressing to one-half the volume while the absolute temperature doubles gives $p_2 = p_1(V_1/V_2)(T_2/T_1) = 4p_1$: the pressure quadruples *(ALCO, Thermodynamics No. 77, p. 37)*. Isothermal compression of 800 ft³/min of air from 14.7 to 120 psia needs $W = p_1V_1\ln(p_1/p_2)$, which is $-3.556\times 10^{6}$ ft-lb/min, or 107.7 hp *(ALCO, Thermodynamics No. 78, p. 38)*.

> [!warning] Adiabatic means $pV^k$ = constant only when it is also reversible
> The board treats "adiabatic compression" of a gas as isentropic, so $T_2/T_1 = (V_1/V_2)^{k-1}$. In a diesel problem, air at 120 °F (580 R) compressed to one-twelfth of its volume reaches $580(12)^{0.4} = 1567$ R = 1107 °F *(ALCO, Thermodynamics No. 49, p. 23)*.[^t49]

> [!example] Worked Example 2. Polytropic compression of air (ALCO Thermodynamics No. 80)
> Air is compressed so that $PV^{1.4}$ is constant. 0.02 m³ at 101.3 kPa and 4 °C is compressed to 405 kPa gage. Find the final temperature. *(ALCO, Thermodynamics No. 80, p. 39)*
>
> **1. Absolute pressures**
>
> $p_1 = 101.3$ kPa, $p_2 = 405 + 101.3 = 506.3$ kPa.
>
> **2. Temperature ratio**
>
> $\dfrac{T_2}{T_1} = \left(\dfrac{p_2}{p_1}\right)^{(n-1)/n} = \left(\dfrac{506.3}{101.3}\right)^{0.4/1.4}$, so $T_2 = 277(1.5836) = 438.7$ K.
>
> > [!success] Answer
> > $t_2 = 438.7 - 273 = 165.7$ °C (choice C).

> [!example] Worked Example 3. Work of heating ammonia at constant pressure (ALCO Thermodynamics No. 65)
> 22 kg of ammonia in a cylinder with a piston starts at 413 kPa and 38 °C. 2900 kJ of heat is added until it is at 413 kPa and 100 °C. Find the work done. *(ALCO, Thermodynamics No. 65, pp. 30-31)*
>
> **1. Gas constant** ($M = 17$): $R = 8.3143/17 = 0.489$ kJ/kg-K.
>
> **2. Volumes**
>
> $V_1 = \dfrac{mRT_1}{p} = \dfrac{22(0.489)(311)}{413} = 8.10$ m³, $\quad V_2 = \dfrac{22(0.489)(373)}{413} = 9.72$ m³
>
> **3. Work at constant pressure**
>
> $W = p(V_2 - V_1) = 413(9.716 - 8.101) = 667$ kJ. The first law then gives $\Delta U = Q - W = 2900 - 667 = 2233$ kJ.
>
> > [!success] Answer
> > About 667 kJ.[^t65]

## 4. Specific heats, calorimetry and mixing

> [!info] Specific heats of an ideal gas *(standard textbook result)*
> - $c_p - c_v = R$ and $k = c_p/c_v$, so $c_v = \dfrac{R}{k - 1}$ and $c_p = \dfrac{kR}{k - 1}$.
> - Air: $c_p = 1.005$ kJ/kg-K (the board often rounds to 1.0), $c_v = 0.718$ (often 0.716 or 0.171 Btu/lb-R), $k = 1.4$, $R = 0.287$.
> - Constant-volume heating: $Q = mc_v\Delta T$. Constant-pressure heating: $Q = mc_p\Delta T$. For 20 kg of air from 20 to 280 °C at constant pressure, $Q = 20(1.0)(260) = 5200$ kJ *(ALCO, Thermodynamics No. 43, p. 20)*.
> - Average $c_p$ from heat and temperature rise: $522 = 1(c_p)(800 - 300)$ gives $c_p = 1.044$ kJ/kg-K *(ALCO, Thermodynamics No. 66, p. 31)*.
> - A gas with $R = 58.8$ ft-lb/lb-R and $k = 1.26$ has $c_v = \dfrac{58.8/778}{0.26} = 0.2906$ Btu/lb-R. 20 Btu added to 5 lb at constant volume raises 90 °F to 103.76 °F *(ALCO, Thermodynamics No. 75, p. 36)*.

> [!info] Water and calorimetry *(standard textbook result)*
> - $c_{water} = 4.187$ kJ/kg-K = 1 Btu/lb-F = 1 cal/g-C; 1 cal = 4.187 J.
> - Mixing with no loss: heat lost by the hot body = heat gained by the cold body, $m_hc_h(t_h - t_f) = m_cc_c(t_f - t_c)$.
> - 500 cal into 2 L of water at 30 °C raises it by $0.5/2 = 0.25$ °C to 30.25 °C, not 35.7 *(ALCO, Thermodynamics No. 132, p. 69)*.

> [!info] Entropy change *(standard textbook result)*
> - Isothermal heat transfer: $\Delta S = Q/T$ with $T$ absolute. 100 Btu = 105.5 kJ at 100 °F (310.78 K) gives $\Delta S = 0.3395$ kJ/K *(ALCO, Thermodynamics No. 82, p. 40)*.
> - Body of constant specific heat: $\Delta S = mc\ln(T_2/T_1)$.

> [!example] Worked Example 4. Specific heat of a metal by mixing (ALCO Thermodynamics No. 133)
> 0.20 kg of metal at 100 °C is plunged into 0.04 kg of water at 20 °C. The mixture settles at 48 °C. Find the specific heat of the metal. *(ALCO, Thermodynamics No. 133, pp. 69-70)*
>
> **1. Energy balance** (the latent heat of ice in the statement is not needed)
>
> $0.20\,c_m(100 - 48) = 0.04(4.19)(48 - 20)$
>
> **2. Solve**
>
> $c_m = \dfrac{0.04(4.19)(28)}{0.20(52)} = 0.451$ kJ/kg-K.
>
> > [!success] Answer
> > 0.451 kJ/kg-K (choice D).

> [!example] Worked Example 5. Entropy change of hot iron in cold water (ALCO Thermodynamics No. 135)
> 30 kg of iron ($c_p = 0.4$ kJ/kg-K) at 493 K (220 °C) is put into 14.33 kg of water at 10 °C. Find the equilibrium temperature and the change in entropy. *(ALCO, Thermodynamics No. 135, pp. 70-71)*
>
> **1. Equilibrium temperature**
>
> $30(0.4)(220 - t) = 14.33(4.187)(t - 10)$, so $12(220 - t) = 60.0(t - 10)$ and $t = 45$ °C (318 K).
>
> **2. Entropy changes** (absolute temperatures)
>
> Iron: $12\ln\dfrac{318.15}{493.15} = -5.26$ kJ/K. Water: $60.0\ln\dfrac{318.15}{283.15} = +6.99$ kJ/K.
>
> **3. Net for the isolated system**
>
> $\Delta S = -5.26 + 6.99 = +1.73$ kJ/K, positive, as the second law requires.
>
> > [!success] Answer
> > $t = 45$ °C. The book's choice D, $-6.6$ kJ/K, is the iron's heat loss divided by the final temperature, $-2100/318$; it is not the true entropy change.[^t135]

## 5. Pure substances: wet steam and the tables

![[thermo-03-saturation-dome.png|500]]
*Fig. 3. Saturation dome with a wet state on the constant-temperature line between $f$ and $g$.*

> [!info] Saturated mixtures *(standard textbook result)*
> - Quality $x = m_g/(m_f + m_g)$; moisture content is $y = 1 - x$.
> - Any specific property of a wet mixture: $v = v_f + xv_{fg}$, $u = u_f + xu_{fg}$, $h = h_f + xh_{fg}$, $s = s_f + xs_{fg}$, with $v_{fg} = v_g - v_f$ and so on.
> - Find $x$ from a known property: $x = (v - v_f)/v_{fg}$, or $x = (s - s_f)/s_{fg}$.
> - Constant-pressure heating of wet steam: $Q = \Delta h$; work $= p\,\Delta V$. Constant-volume heating (rigid vessel): $W = 0$, $Q = \Delta U$. Isothermal heating of wet steam: $Q = T\Delta s$.
> - Look up $h_f$, $h_{fg}$ at the **saturation** pressure or temperature; compressed-liquid and superheated states need their own tables.

> [!tip] Quick fact
> Evaporating 0.18 kg of saturated water at 95 °C to dry vapor changes the volume by $m(v_g - v_f) = 0.18(1.9819 - 0.0010397) = 0.3566$ m³ *(ALCO, Thermodynamics No. 104, p. 53)*. For liquid water heated in a rigid vessel until all of it is vapor, $Q = m(u_g - u_f) = mu_{fg}$; 20 kg at 40 °C needs $20(2262.6) = 45{,}252$ kJ *(ALCO, Thermodynamics No. 106, p. 54)*.

> [!example] Worked Example 6. Enthalpy of wet steam (ALCO Thermodynamics No. 103)
> Find the enthalpy of steam at 100 psi and 97% quality. $h_f = 298.55$ Btu/lb, $h_{fg} = 889.119$ Btu/lb. *(ALCO, Thermodynamics No. 103, p. 53)*
>
> **1. Wet mixture relation**
>
> $h = h_f + xh_{fg} = 298.55 + 0.97(889.119) = 1161.0$ Btu/lb.
>
> **2. In SI** (for comparison with the Cengel tables): $1161(2.326) = 2700$ kJ/kg.
>
> > [!success] Answer
> > 1161 Btu/lb (choice B).

> [!example] Worked Example 7. Half the tank volume is liquid (ALCO Thermodynamics No. 111)
> A tank holds exactly 1 kg of water, liquid and vapor in equilibrium at 1 MPa. Liquid and vapor each occupy one-half of the tank volume. Find the enthalpy of the contents. At 1 MPa the book gives $v_f = 0.0011273$, $v_g = 0.1944$ m³/kg, $h_f = 762.81$, $h_{fg} = 2015.3$ kJ/kg. *(ALCO, Thermodynamics No. 111, pp. 57-58)*
>
> **1. Masses in terms of the tank volume $V$**
>
> $m_f = \dfrac{0.5V}{0.0011273} = 443.54V$, $\quad m_g = \dfrac{0.5V}{0.1944} = 2.572V$.
>
> **2. Quality**
>
> $x = \dfrac{m_g}{m_g + m_f} = \dfrac{2.572}{2.572 + 443.54} = 0.005765$.
>
> **3. Enthalpy**
>
> $h = 762.81 + 0.005765(2015.3) = 774.4$ kJ/kg.
>
> > [!success] Answer
> > 774.4 kJ/kg (choice B). Although the volumes are equal, the vapor is only 0.58% of the mass.[^t111]

## 6. Carnot and Otto cycles

![[thermo-05-carnot-ts.png|420]]
*Fig. 4. Carnot cycle on the T-s plane: two isotherms and two isentropes.*

> [!info] Carnot cycle *(standard textbook result)*
> - Efficiency $e = \dfrac{W}{Q_A} = 1 - \dfrac{Q_R}{Q_A} = \dfrac{T_H - T_L}{T_H}$ with **absolute** temperatures. It is the upper limit for any engine between the same two reservoirs.
> - Steam engine between 150 and 550 °C: $e = (823 - 423)/823 = 48.6\%$ *(ALCO, Thermodynamics No. 83, p. 41)*.
> - Between 1200 and 225 °F: $e = (1660 - 685)/1660 = 58.73\%$ *(ALCO, Thermodynamics No. 87, p. 43)*.
> - From heats: 130 Btu in, 49 Btu out, source 700 °F (1160 R): $T_L = 1160(49/130) = 437.2$ R = $-22.8$ °F *(ALCO, Thermodynamics No. 86, p. 43)*.
> - From power: 35 kJ/s in, 15 kW out, sink 26 °C: $T_H = 299/(1 - 15/35) = 523.25$ K = 250.25 °C *(ALCO, Thermodynamics No. 85, p. 42)*.

![[thermo-04-otto-cycle.png|560]]
*Fig. 5. Air-standard Otto cycle on the p-V and T-s planes.*

> [!info] Air-standard Otto cycle *(standard textbook result)*
> - Processes: 1-2 isentropic compression, 2-3 constant-volume heat addition, 3-4 isentropic expansion, 4-1 constant-volume heat rejection.
> - Compression ratio $r = V_1/V_2$ (total volume over clearance volume); $e = 1 - \dfrac{1}{r^{k-1}}$, with $k = 1.4$ for air.
> - State 2 from state 1: $p_2 = p_1r^k$ and $T_2 = T_1r^{k-1}$.
> - For an engine, $V_1 = V_c + V_D$ where $V_D$ is the piston displacement (bore area times stroke), so $r = 1 + V_D/V_c$.

> [!example] Worked Example 8. Otto cycle states and efficiency (ALCO Thermodynamics Nos. 64 and 84)
> **(a)** The compression ratio of an ideal Otto cycle is 6:1; the initial conditions are 101.3 kPa and 20 °C. Find the pressure and temperature at the end of adiabatic compression. *(ALCO, Thermodynamics No. 64, pp. 30-31)*
> **(b)** An engine has bore 15 cm, stroke 45 cm and clearance volume 2000 cm³. Find the air-standard Otto efficiency. *(ALCO, Thermodynamics No. 84, pp. 41-42)*
>
> **1. Part (a) states**
>
> $p_2 = 101.3(6)^{1.4} = 1244.5$ kPa, $\quad T_2 = 293(6)^{0.4} = 599.97$ K (326.97 °C). The efficiency of this cycle is $1 - 1/6^{0.4} = 51.2\%$.
>
> **2. Part (b) compression ratio**
>
> $V_D = \dfrac{\pi}{4}(15)^2(45) = 7952.16$ cm³, $\quad r = \dfrac{2000 + 7952.16}{2000} = 4.976$.
>
> **3. Part (b) efficiency**
>
> $e = 1 - \dfrac{1}{(4.976)^{0.4}} = 47.37\%$.
>
> > [!success] Answer
> > (a) 1244.5 kPa and about 600 K. (b) 47.4%.[^t64]

## 7. Self-checks

> [!question]- 1. A gage reads 45 psig at 80 °F and the gas is heated to 130 °F in a closed container. What is the final pressure?
> > [!success]- Answer
> > Use absolute values: $p_2 = (59.7)(590/540) = 65.23$ psia, which is 50.5 psig *(ALCO, Thermodynamics No. 79, pp. 38-39)*.

> [!question]- 2. Why does the Carnot formula fail with temperatures in °C?
> > [!success]- Answer
> > Efficiency is a ratio of absolute temperatures. In °C, 157 to 100 °C would give 36%; in kelvin it is $(430 - 373)/430 = 13.25\%$ *(ALCO, Thermodynamics No. 102, p. 52)*.

> [!question]- 3. For wet steam at known pressure, which table values do you need to find $h$?
> > [!success]- Answer
> > $h_f$ and $h_{fg}$ at that saturation pressure, and the quality $x$. Then $h = h_f + xh_{fg}$.

> [!question]- 4. In a rigid vessel, is the heat equal to $\Delta H$ or $\Delta U$?
> > [!success]- Answer
> > $\Delta U$, because there is no boundary work. Steam at 2 MPa and 250 °C cooled to 50% quality loses $u_2 - u_1 = 1753.34 - 2679.6 = -926.26$ kJ/kg *(ALCO, Thermodynamics No. 107, p. 55)*.

> [!question]- 5. What is the difference between $c_p$ and $c_v$ for an ideal gas, and why is $c_p$ larger?
> > [!success]- Answer
> > $c_p - c_v = R$. At constant pressure part of the heat leaves as expansion work, so more heat is needed per degree.

> [!question]- 6. A constant-pressure change from 0.567 m³ to 0.283 m³ at 689.5 kPa: what is $\Delta U$ of the air?
> > [!success]- Answer
> > $\Delta U = \dfrac{c_v}{R}(p_2V_2 - p_1V_1) = \dfrac{0.716}{0.287}(689.5)(0.283 - 0.567) = -488.5$ kJ; the internal energy falls by 488.5 kJ *(ALCO, Thermodynamics No. 76, p. 37)*.

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. Gas state change, fixed mass**
- **Spot it:** "volume at ... pressure and temperature", "tire", "tank", "closed container".
- **3-Minute Steps:** 1) Convert every $p$ to absolute and every $T$ to K or R. 2) Write $p_1V_1/T_1 = p_2V_2/T_2$ and cancel the constant. 3) Convert the answer back to gage or °C if asked.
- **Traps & conventions:** gage versus absolute; °C added to 273, °F added to 460.
- **Sanity check:** heating at constant volume must raise the pressure.

**Pattern 2. Mass or density of a gas**
- **Spot it:** "how many grams", "mass of gas", "density", "specific volume".
- **3-Minute Steps:** 1) $R = 8.314/M$ (kJ/kg-K) or use 53.3 for air in ft-lb/lb-R. 2) $m = pV/RT$. 3) Match $p$ units to $R$ (kPa with kJ, psf with ft-lb).
- **Traps & conventions:** psf versus psi; $R$ for air is 0.287 in SI.
- **Sanity check:** air at room conditions is about 1.2 kg/m³.

**Pattern 3. Process with work or heat**
- **Spot it:** "compressed adiabatically", "polytropic", "isothermal", "constant pressure".
- **3-Minute Steps:** 1) Name the process and write its relation from Section 3. 2) Find $T_2$ and $p_2$. 3) Use $W$ and $Q$ from the process table.
- **Traps & conventions:** "adiabatic" means $k$; "$PV^{1.4}$ = constant" means $n = 1.4$; hp is ft-lb/min divided by 33,000.
- **Sanity check:** compression raises $T$ and $p$; isothermal compression has $Q$ out equal to $W$ in.

**Pattern 4. Heat capacity and mixing**
- **Spot it:** "specific heat", "plunged into", "no heat loss", "final temperature".
- **3-Minute Steps:** 1) Heat lost = heat gained. 2) Use $c_p$ for liquids and solids. 3) Solve for the unknown $c$ or $t_f$.
- **Traps & conventions:** cal versus kcal; latent heat enters only if a phase changes.
- **Sanity check:** $t_f$ lies between the two starting temperatures.

**Pattern 5. Steam with quality**
- **Spot it:** "quality", "moisture", "wet steam", "saturated".
- **3-Minute Steps:** 1) Read $f$ and $fg$ values at the saturation state. 2) $x = 1 - y$ if moisture is given. 3) Apply $h = h_f + xh_{fg}$ (or $v$, $u$, $s$). 4) For a rigid vessel use $Q = \Delta U$; for constant pressure use $Q = \Delta h$.
- **Traps & conventions:** quality and moisture are opposites; tank "half volume liquid" is not half mass.
- **Sanity check:** $h_f \le h \le h_g$.

**Pattern 6. Cycle efficiency**
- **Spot it:** "Carnot", "Otto", "compression ratio", "thermal efficiency".
- **3-Minute Steps:** 1) Carnot: absolute temperatures. 2) Otto: $e = 1 - r^{1-k}$. 3) Find $r$ from clearance if given.
- **Traps & conventions:** the solutions use $k = 1.4$ (cold air-standard).
- **Sanity check:** Carnot efficiency exceeds the real efficiency; both lie below 1.

## Appendix A. Formula sheet

| Quantity | Formula |
|---|---|
| Absolute pressure | $p_{abs} = p_{atm} + p_{gage}$; $p_{atm} - p_{vac}$ |
| Fluid column | $p = \rho g h$ |
| Ideal gas | $pV = mRT$, $R = R_u/M$, $R_u = 8.314$ kJ/kmol-K |
| Combined gas law | $p_1V_1/T_1 = p_2V_2/T_2$ |
| Specific heats | $c_p - c_v = R$, $c_v = R/(k - 1)$, $c_p = kR/(k - 1)$ |
| Constant volume | $Q = mc_v\Delta T$, $W = 0$ |
| Constant pressure | $Q = mc_p\Delta T$, $W = p\Delta V = mR\Delta T$ |
| Isothermal | $W = Q = p_1V_1\ln(V_2/V_1)$ |
| Isentropic or polytropic | $p_1V_1^n = p_2V_2^n$; $T_2/T_1 = (p_2/p_1)^{(n-1)/n}$; $W = (p_2V_2 - p_1V_1)/(1 - n)$ |
| Internal energy, enthalpy | $\Delta U = mc_v\Delta T$, $\Delta H = mc_p\Delta T$ |
| Calorimetry | $m_hc_h\Delta t_h = m_cc_c\Delta t_c$ |
| Wet mixture | $h = h_f + xh_{fg}$, same for $v$, $u$, $s$ |
| Entropy | $\Delta S = Q/T$ (isothermal); $mc\ln(T_2/T_1)$ |
| Carnot | $e = (T_H - T_L)/T_H$ |
| Otto | $e = 1 - 1/r^{k-1}$, $r = 1 + V_D/V_c$ |

## Appendix B. Board traps

1. **Gage pressure in the gas law.** Add atmospheric pressure first; the tire problem differs by 2 psi if you forget.
2. **Absolute temperature.** Use 273 or 460 every time, also in Carnot and entropy formulas.
3. **Convention split: cp and k.** The ALCO solutions take $c_p = 1.0$ kJ/kg-K and $k = 1.4$ for air; Cengel uses 1.005 and temperature-variable tables for exact work. The differences are small, so the board answer follows the rounded values.
4. **Convention split: steam tables.** ALCO uses older English-unit tables (Keenan and Keyes style, psia and Btu); Cengel uses IAPWS-IF97 SI tables. Values of $h$, $s$, $v$ differ in the third or fourth digit; use the numbers a problem gives you.
5. **Pound-mass versus pound-force.** 778 ft-lb per Btu connects $R$ in ft-lb/lb-R to $c_v$ in Btu/lb-R.
6. **Quality is not volume fraction.** A tank half full of liquid by volume can be 99% liquid by mass.
7. **Entropy of an isolated system.** Add the changes of both bodies; the iron-in-water answer of $-6.6$ kJ/K is only part of it.
8. **Answer key mismatches.** Several ALCO items (Nos. 49, 50, 65, 84, 104) have choices that do not contain the worked answer; trust the calculation (see footnotes).
9. **"Adiabatic" means $pV^k$ = constant** in board problems, and "isothermal" means $pV$ = constant with $Q = W$.
10. **Latent heat is a distractor** in a calorimetry problem where nothing melts or boils (No. 133).

## Appendix C. Source index

ALCO, *Thermodynamics* problems and solutions. The PDF page is the printed page number divided by two, plus 4 (each PDF page holds two printed pages).

| Printed page | ALCO content | Pack section |
|---|---|---|
| 1 to 5 | Properties: pressure, temperature scales, Nos. 1 to 13 | 1 |
| 10 to 11 | Density, specific volume and gravity, Nos. 24 to 26 | 1 |
| 14 to 15 | Laws of Thermodynamics: enthalpy, flow energy, Nos. 31 to 34 | 1 |
| 18 to 25 | Gas laws and process relations, Nos. 39 to 53 | 2, 3 |
| 30 to 33 | Otto compression, ammonia, cp, tank problems, Nos. 64 to 69 | 2, 3, 4, 6 |
| 36 to 40 | Nos. 75 to 82 (constant volume, polytropic, isothermal, entropy) | 3, 4 |
| 41 to 43 | Thermodynamic Cycle: Carnot and engine, Nos. 83 to 88 | 6 |
| 52 to 59 | Pure Substance: quality, rigid vessel, Nos. 103 to 112 | 5 |
| 69 to 71 | Heat Capacity: Nos. 132 to 135 | 4 |

Not worked in full: No. 49 and No. 50 (the answer choices do not contain the correct value; No. 49 is quoted in Section 3 with a footnote). See the footnotes.

[^t49]: In No. 49 the book works the diesel compression to 1107 °F, but none of the four printed choices (981 to 1010) matches that value. The calculation $580(12)^{0.4} = 1567$ R is correct; the choices look like they belong to another version of the problem.

[^t65]: The book's solution gives 667 kJ, which matches $mR\Delta T = 22(0.489)(62)$, but the printed choices are 630, 304, 420 and 502, so the key cannot be matched. With $R = 8.3145/17.031 = 0.4882$ the work is 666 kJ. Trust the calculation.

[^t135]: The text says the water is at 10 °C, the sketch says 20 °C; the solution and this pack use 10 °C, which gives 45 °C. The book's $-6.6$ kJ/K divides the iron's heat loss (2100 kJ) by the final temperature; the exact iron change is $-5.26$ kJ/K. The sum with the water ($+6.99$) is $+1.73$ kJ/K.

[^t111]: The book labels 0.1944 as $v_{fg}$ but uses it as $v_g$. Standard IAPWS values at 1 MPa are about $v_g = 0.1944$, $h_f = 762.5$, $h_{fg} = 2014.6$ kJ/kg, so $x = 0.005767$ and $h = 774.1$ kJ/kg. The 0.3 kJ/kg difference from the book's 774.43 comes from the older tables.

[^t64]: In No. 64 printed choices B and C give 60 °C, which is not the compressed temperature (600 K, or 327 °C); choice A (599.96 K) is the right one. In No. 84 the answer 47.37% is not among the printed choices (46.2, 44.2, 45.4, 40.3); the calculation is correct.

[^t44]: In No. 44 (air at 3200 lb/ft² and 800 R) the book writes $v = 13.375$ ft³/lb, but $53.3(800)/3200 = 13.325$; the printed choice B (13.3) matches the correct value.
