---
type: reading-pack
area: "Power and Industrial Plant Engineering"
subject: Refrigeration Systems
topic: "Vapor-compression cycle"
subtopic:
  - Cycle analysis & COP
  - Refrigerating effect & capacity
  - Cycle modifications
  - Capacity & displacement
  - Ice making
concepts:
  - ton of refrigeration, refrigerating effect
  - simple (standard) vapor compression cycle on p-h and T-s
  - COP, power per ton, heat rejected
  - chilled water and condenser water balances
  - reversed Carnot cycle, COP of refrigerator and heat pump
  - piston displacement, clearance and volumetric efficiency
  - compressor, mechanical and motor efficiencies
  - subcooling and superheating
  - product load, ice plant and cold storage load
sources:
  - "ALCO, Philippine ME board problem book, Refrigeration, printed pp. 390-421 (PDF pp. 199-214), Nos. 1-52"
  - "Capote and Mandawe, Industrial Plant Engineering, Ch. 5 Refrigeration, pp. V-1 to V-9"
status: unread
board-subject: PIPE
tags:
  - refrigeration-systems
  - reading-pack
  - vapor-compression
  - alco
semester: 3rd Year - 2nd Semester
needs:
  - "[[Refrigeration and Heat Pump Cycles]]"
  - "[[Conduction, Convection, Radiation and Heat Exchangers]]"
---
# Vapor Compression Refrigeration

> [!abstract] Overview
> - **Section 1** names the four parts of the circuit and what each does.
> - **Section 2** gives the standard cycle on the p-h and T-s diagrams and the five formulas that solve most board items: refrigerating effect, mass flow, compressor work, COP and heat rejected (Examples 1 and 2).
> - **Section 3** handles the water side: chilled water loads and condenser water balances (Example 3).
> - **Section 4** covers the reversed Carnot cycle and the COP of a refrigerator against a heat pump (Example 4).
> - **Section 5** covers piston displacement, clearance, volumetric efficiency and the compressor efficiencies (Examples 5 and 6).
> - **Section 6** adds subcooling and superheating (Example 7).
> - **Section 7** covers product load, ice plants and cold storage (Example 8).

**Sources.** Teaching text comes from Capote and Mandawe, *Industrial Plant Engineering*, Chapter 5, cited as *(Capote, p. V-n)*. Worked problems come from the ALCO board problem book, cited as *(ALCO, Refrigeration No. n, p. n)* with the printed page. Parts marked *(standard textbook result)* are well-known theory written without a page citation (Stoecker, Cengel and Sta. Maria give the same results).

**How to read this pack.** Nearly every board item in this lesson is the same three lines: refrigerating effect $h_1 - h_4$, compressor work $h_2 - h_1$, and a ton of refrigeration of 3.516 kW. Sections 2 and 3 hold those lines. The rest is arithmetic around water flows, efficiencies and displacement.

**Property values.** ALCO problems print their own enthalpies and specific volumes for the refrigerant (R-12, ammonia, R-22). This pack uses only the numbers each problem prints and gives no property tables of its own. For a problem without printed values you need the refrigerant table the board hands out.

**Assumed background.** First law and the Rankine-style idea of a cycle from Thermodynamics. The question-bank notes are [[Vapor-compression cycle]], [[Coefficient of Performance, COP (Refrigeration)]], [[Compressor (Refrigeration)]], [[Actual Volumetric Efficiency (Refrigeration)]], [[Clearance volumetric efficiency (Refrigeration)]], [[Effects of Subcooling the Liquid]], [[Effects of Superheating the Suction Vapor]] and [[Cold storage & ice plants]].

## 1. The circuit and its four parts

Refrigeration removes heat from a space or substance and keeps it **below the surrounding temperature**. A vapor compression system does this with four parts through which a low boiling point fluid circulates *(Capote, p. V-1)*.

![[ref-01-vapor-compression-circuit.png|460]]
*Fig. 1. Simple vapor compression circuit with the four state points used in every formula. (Schematic after Capote, p. V-2)*

> [!info] The four parts
> - **Compressor**: the heart of the system. Reciprocating, rotary and centrifugal types are the usual three; reciprocating and rotary are positive displacement, centrifugal works by centrifugal force.
> - **Condenser**: takes the superheated vapor from the compressor, removes the superheat, then liquefies it. It is the point where heat leaves the system, to air or water.
> - **Expansion valve**: lowers the pressure of the liquid and meters the flow to the evaporator.
> - **Evaporator**: a heat exchanger where the cold boiling refrigerant takes heat from the air, water or other substance being cooled.
>
> *(Capote, p. V-3)*

## 2. The standard cycle, refrigerating effect and COP

The standard (simple) cycle is the one reference cycle every other case is compared with *(Capote, p. V-4)*.

![[ref-03-t-s-simple-cycle.png|440]]
*Fig. 2. T-s diagram of the simple cycle, states 1 to 4. (Sketch after Capote, p. V-4)*

> [!info] Processes of the standard cycle
> | Path | Process |
> |---|---|
> | 1 to 2 | reversible adiabatic (isentropic) compression from saturated vapor to condenser pressure |
> | 2 to 3 | constant pressure cooling and condensing to saturated liquid |
> | 3 to 4 | throttling at **constant enthalpy** from the condenser to the evaporator pressure (irreversible) |
> | 4 to 1 | constant pressure evaporation to saturated vapor |
>
> *(Capote, p. V-4)*

> [!info] Formulas of the simple cycle ($m$ in kg/s, $h$ in kJ/kg)
> | Quantity | Formula |
> |---|---|
> | Refrigerating effect | $h_1 - h_4$ |
> | Refrigerating capacity | $Q_A = m(h_1 - h_4)$ kW; in tons, $Q_A/3.516$ |
> | Compressor work | $W_c = m(h_2 - h_1)$ |
> | Heat rejected | $Q_R = m(h_2 - h_3)$, and $Q_R = Q_A + W_c$ |
> | State 4 after throttling | $h_4 = h_3 = h_f + x\,h_{fg}$ |
> | COP | $\dfrac{Q_A}{W_c} = \dfrac{h_1 - h_4}{h_2 - h_1}$ |
> | Power per ton | $\dfrac{W_c}{\text{TR}} = \dfrac{3.516\,m(h_2 - h_1)}{m(h_1 - h_4)}$ kW per ton, and $P_{kW} = 1/\text{COP}$ per kW of refrigeration |
> | Suction volume flow | $V_1' = m\,v_1$ |
>
> One ton of refrigeration (TR) is **3.516 kW**. Capote also gives the mass flow per ton as $m' = 211/(h_1 - h_4)$ kg per minute per ton, because 3.516 kW is 211 kJ/min.
>
> *(Capote, pp. V-4 to V-6)*

The throttling line carries a useful fact for quality questions. Because $h_4 = h_3$, the share of liquid that **flashes to vapor** in the expansion valve is $x = (h_3 - h_f)/h_{fg}$ at the evaporator pressure, which the board asks as "quality after expansion" *(ALCO, Refrigeration No. 2, p. 390)*.

> [!example] Worked Example 1. COP and mass flow from enthalpies (ALCO Refrigeration Nos. 1 and 3)
> **(a)** The enthalpy at the condenser entrance is 1660 kJ/kg and at its exit 315 kJ/kg. The compressor suction enthalpy is 1450 kJ/kg. Find the COP. *(ALCO, Refrigeration No. 1, p. 390)*
>
> **(b)** The refrigerating effect of a 100 TR plant is 117 kJ/kg. Find the refrigerant mass flow. *(ALCO, Refrigeration No. 3, p. 391)*
>
> **1. Name the states.** Condenser entrance is $h_2 = 1660$; condenser exit is $h_3 = h_4 = 315$; compressor entrance is $h_1 = 1450$.
>
> **2. COP.** $\text{COP} = \dfrac{h_1 - h_4}{h_2 - h_1} = \dfrac{1450 - 315}{1660 - 1450} = \dfrac{1135}{210} = 5.405$
>
> **3. Mass flow.** $m = \dfrac{100 \times 3.516}{117} = 3.005$ kg/s
>
> > [!success] Answer
> > (a) COP $\approx$ **5.40**. (b) $m \approx$ **3 kg/s**.

> [!example] Worked Example 2. Compressor power, efficiency and heat rejected (ALCO Refrigeration Nos. 5, 6, 7)
> **(a)** A 100 TR system has a COP of 5. Find the compressor power in hp. *(ALCO, Refrigeration No. 5, pp. 391-392)*
>
> **(b)** A 90 TR system has a compressor input of 0.97 kW per ton and a COP of 5. Find the compressor efficiency. *(ALCO, Refrigeration No. 6, p. 392)*
>
> **(c)** The same 90 TR system, with compressor efficiency 75%. Find the heat rejected from the condenser. *(ALCO, Refrigeration No. 7, p. 393)*
>
> **1. (a)** $W = \dfrac{100(3.516)}{5} = 70.32$ kW $= \dfrac{70.32}{0.746} = 94.26$ hp
>
> **2. (b)** Work done on the refrigerant $= \dfrac{90(3.516)}{5} = 63.29$ kW. Power put in $= 0.97(90) = 87.3$ kW. Efficiency $= \dfrac{63.29}{87.3} = 72.5\%$.
>
> **3. (c)** $Q_A = 90(3.516) = 316.44$ kW. Work to the refrigerant $= 0.97(90)(0.75) = 65.475$ kW. $Q_R = Q_A + W_c = 316.44 + 65.475 = 381.9$ kW.
>
> > [!success] Answer
> > (a) **94.26 hp**. (b) **72.49%**. (c) **381.9 kW** (option D, 382 kW).

> [!tip] Quick fact
> Power per ton works as a fast check. For the ammonia plant of *(ALCO, Refrigeration No. 30, p. 405)*, 15 TR with the printed enthalpies $h_1 = 1439.94$, $h_2 = 1665$, $h_3 = h_4 = 312.87$ kJ/kg gives $m = 15(3.516)/(1439.94 - 312.87) = 0.0468$ kg/s, $W_c = 10.53$ kW and **0.702 kW per ton**.

## 3. Water side: chilled water and the condenser

Both the evaporator and the condenser often exchange heat with water, so each gives a heat balance $Q = m_w c_p \Delta t$ with $c_p = 4.187$ kJ/kg-K and $1$ L of water $= 1$ kg *(ALCO, Refrigeration Nos. 9 to 12, pp. 394-395)*.

> [!info] Water-side balances
> - **Evaporator (chilled water):** refrigerating effect $= m_w c_p (t_{in} - t_{out})$.
> - **Condenser:** $Q_R = m_w c_p (t_{out} - t_{in})$, and with $Q_R = Q_A + W_c$ the cooling water follows from the compressor work.
> - **Temperature difference in °F:** a change of 18 °F is a change of **10 °C** (multiply by 5/9, no 32 offset) *(ALCO, Refrigeration No. 16, p. 397)*.
> - **Approach:** "5 °C between the water outlet and the condenser temperature" means $t_{cond} = t_{out} + 5$ *(ALCO, Refrigeration No. 18, p. 398)*.

> [!example] Worked Example 3. Chilled water and cooling water (ALCO Refrigeration Nos. 9, 10, 12)
> **(a)** A 100 TR system chills water from 22 °C to 2 °C. Find the water flow in L/s. *(ALCO, Refrigeration No. 9, p. 394)*
>
> **(b)** A plant must cool 120 gal/min of water from 20 °C to 5 °C. Find the tons of refrigeration. *(ALCO, Refrigeration No. 10, p. 394)*
>
> **(c)** The condenser rejects 300 kW to 5 L/s of water entering at 25 °C. Find the water outlet temperature. *(ALCO, Refrigeration No. 12, p. 395)*
>
> **1. (a)** $m_w = \dfrac{100(3.516)}{4.187(22 - 2)} = 4.199$ kg/s $\approx 4.20$ L/s [^no9]
>
> **2. (b)** $m_w = 120 \times 3.785 / 60 = 7.57$ kg/s. $Q_A = 7.57(4.187)(20 - 5) = 475.4$ kW. TR $= 475.4/3.516 = 135.2$.
>
> **3. (c)** $300 = 5(4.187)(t_2 - 25)$, so $t_2 = 25 + 14.33 = 39.33$ °C.
>
> > [!success] Answer
> > (a) about **4.2 L/s** (option C). (b) **135 TR** (option D). (c) **39.33 °C** (option D).

## 4. The reversed Carnot cycle: refrigerator against heat pump

The reversed Carnot cycle is the best that can be done between two temperatures. In T-s it is a rectangle: heat $Q_L$ enters at $T_L$, heat $Q_H$ leaves at $T_H$, and the work is the area of the rectangle *(ALCO, Refrigeration No. 38, p. 411)*.

![[ref-04-cop-carnot-refrigerator-vs-heat-pump.png|520]]
*Fig. 3. Reversed Carnot cycle on T-s, and the two COP definitions that come from the same cycle. (standard textbook result)*

> [!info] COP of the reversed Carnot cycle (absolute temperatures)
> - **Refrigerator:** $\text{COP}_R = \dfrac{Q_L}{W} = \dfrac{T_L}{T_H - T_L}$, used by every ALCO Carnot item *(ALCO, Refrigeration Nos. 20, 21, p. 399)*.
> - **Heat pump** *(standard textbook result)*: $\text{COP}_{HP} = \dfrac{Q_H}{W} = \dfrac{T_H}{T_H - T_L} = \text{COP}_R + 1$.
> - **Entropy form:** $Q_H = T_H(s_1 - s_4)$, $Q_L = T_L(s_1 - s_4)$, $W = (T_H - T_L)(s_1 - s_4)$ *(ALCO, Refrigeration No. 38, p. 411)*.

> [!example] Worked Example 4. Carnot refrigeration capacity and power (ALCO Refrigeration Nos. 21 and 38)
> **(a)** A Carnot refrigeration plant is driven by 50 hp and works between $-5$ °C and 40 °C. Find the tons of refrigeration. *(ALCO, Refrigeration No. 21, pp. 399-400)*
>
> **(b)** A reversed Carnot system works between $-25$ °C and 72 °C and rejects 6000 kJ/min. Find the power needed. *(ALCO, Refrigeration No. 38, p. 411)*
>
> **1. (a)** $T_L = 268$ K, $T_H = 313$ K. $\text{COP} = \dfrac{268}{313 - 268} = 5.955$. $Q_A = 5.955(50)(0.746) = 222.1$ kW. TR $= 222.1/3.516 = 63.2$. [^k273]
>
> **2. (b)** $T_L = 248$ K, $T_H = 345$ K. $s_1 - s_4 = \dfrac{6000}{345} = 17.39$ kJ/K per min. $W = (345 - 248)(17.39) = 1687$ kJ/min $= 28.12$ kW.
>
> > [!success] Answer
> > (a) **63.2 TR** (option D, 63). (b) **28.12 kW** (option D).

## 5. Compressor displacement, clearance and volumetric efficiency

![[ref-05-compressor-clearance-pv.png|440]]
*Fig. 4. P-V sketch of a reciprocating compressor with clearance. (Sketch after Capote, p. V-6)*

> [!info] Compressor formulas
> - **Piston displacement:** $V_D = \dfrac{\pi D^2}{4} L\,N\,n$, with bore $D$, stroke $L$, speed $N$, cylinders $n$. For a **double-acting** compressor multiply by 2.
> - **Actual volumetric efficiency:** $e_{va} = V_1'/V_D$, where $V_1' = m v_1$ is the suction volume flow.
> - **Clearance volumetric efficiency:** $e_{vc} = 1 + c - c\left(\dfrac{P_2}{P_1}\right)^{1/k}$, or $e_{vc} = 1 + c - c\,\dfrac{v_1}{v_2}$, where $c = V_{clearance}/V_D$.
> - **Compression efficiency:** isentropic work over actual work. **Mechanical efficiency:** indicated power over brake power.
>
> *(Capote, pp. V-6 to V-7)*

The board uses $e_v = 1 + c - c(v_1/v_2)$ with the specific volume at suction ($v_1$) and at discharge ($v_2$) read from the problem, as in the next two examples *(ALCO, Refrigeration Nos. 24, 36, pp. 401, 409)*. The unit trap is the displacement: with $N$ in rpm the result is per minute, so divide by 60 only when you want m³/s.

> [!example] Worked Example 5. Clearance and bore of an ammonia compressor (ALCO Refrigeration Nos. 24 and 35)
> **(a)** A compressor has a specific volume of 0.0482 m³/kg at entrance and 0.017 m³/kg at exit. The volumetric efficiency is 90%. Find the percent clearance. *(ALCO, Refrigeration No. 24, p. 401)*
>
> **(b)** A single-acting, 6-cylinder ammonia compressor runs at 1200 rpm and handles 700 kg/h of vapor at $-15$ °C. Bore equals stroke, the volumetric efficiency is 70% and the suction specific volume is 8.15 ft³/lb (5 °F). Find the bore. *(ALCO, Refrigeration No. 35, pp. 408-409)*
>
> **1. (a)** $0.90 = 1 + c - c(0.0482/0.017) = 1 - 1.835c$, so $c = 0.10/1.835 = 5.45\%$.
>
> **2. (b) Convert.** $v_1 = 8.15 \times 0.062428 = 0.5089$ m³/kg.
>
> **3. Suction volume.** $V_1' = (700/60)(0.5089) = 5.937$ m³/min.
>
> **4. Displacement.** $V_D = V_1'/e_v = 5.937/0.70 = 8.481$ m³/min.
>
> **5. Bore.** $V_D = \dfrac{\pi}{4} D^2 (D)(1200)(6)$, so $D^3 = \dfrac{8.481}{(\pi/4)(7200)} = 0.0015$ and $D = 0.1144$ m.
>
> > [!success] Answer
> > (a) **5.45%** (option A). (b) bore **114 mm** (option C).

> [!example] Worked Example 6. Speed change at the same capacity (ALCO Refrigeration No. 50)
> A 140 mm by 140 mm, single-acting, twin-cylinder Freon-12 compressor gives 40 kW at 600 rpm between 350 kPa suction and 1300 kPa discharge. The discharge pressure rises to 1400 kPa. At what speed must it run for the same capacity, with the volumetric efficiency unchanged? The problem prints $h_1 = 189.023$ kJ/kg (suction vapor), $h_f = 87.796$ kJ/kg at 1300 kPa and $h_f = 91.355$ kJ/kg at 1400 kPa. *(ALCO, Refrigeration No. 50, pp. 418-419)*
>
> **1. Mass flow at 1300 kPa.** $m = \dfrac{40}{189.023 - 87.796} = 0.39515$ kg/s.
>
> **2. Mass flow at 1400 kPa.** The refrigerating effect falls, so $m' = \dfrac{40}{189.023 - 91.355} = 0.40955$ kg/s.
>
> **3. Same suction state and volumetric efficiency:** displacement is proportional to mass flow, and displacement is proportional to speed, so $\dfrac{m}{N} = \dfrac{m'}{N'}$.
>
> **4.** $N' = 600 \times \dfrac{0.40955}{0.39515} = 621.9$ rpm.
>
> > [!success] Answer
> > About **622 rpm** (option C, 620 rpm).

> [!tip] Quick fact
> Higher condensing pressure means a smaller refrigerating effect, so the same capacity needs **more refrigerant mass flow**, and the compressor must turn faster. That is the direction of every "same capacity" item.

## 6. Subcooling and superheating

![[ref-02-p-h-diagram-subcool-superheat.png|480]]
*Fig. 5. p-h diagram of the simple cycle (dashed) with subcooling 3 to 3' and superheat 1 to 1' (solid). (Sketch after Capote, pp. V-7 to V-8)*

> [!info] Cycle modifications and their formulas
> - **Subcooling** (liquid cooled below saturation before the valve): $\text{RE} = h_1 - h_{4'}$, $\text{COP} = \dfrac{h_1 - h_{4'}}{h_2 - h_1}$, $W_c = m'(h_2 - h_1)$ *(Capote, pp. V-7 to V-8)*.
> - **Superheating with useful cooling** (the vapor is superheated inside the cooled space): $\text{RE} = h_{1'} - h_4$, $\text{COP} = \dfrac{h_{1'} - h_4}{h_{2'} - h_{1'}}$.
> - **Superheating without useful cooling** (superheat picked up in the suction line): $\text{RE} = h_1 - h_4$ stays the same *(Capote, p. V-9)*.
>
> In each case the mass flow per ton is $211/\text{RE}$ kg per minute per ton.

> [!info] What each change does *(standard textbook result)*
> - **Subcooling:** raises the refrigerating effect, leaves the compressor work per kg the same, so COP **increases**; it also reduces flashing in the liquid line.
> - **Superheating with useful cooling:** raises refrigerating effect but also raises compressor work and suction volume; a high superheat **reduces capacity** per unit of compressor displacement.
> - **Superheating without useful cooling:** no gain in refrigerating effect, higher suction volume, so capacity and COP fall.

> [!example] Worked Example 7. Subcooled and superheated ammonia cycle (ALCO Refrigeration No. 36)
> An ammonia compressor works between 316 kPa and 1514.2 kPa. The liquid is subcooled 5 °C and the vapor superheated 8 °C. A twin-cylinder compressor with bore to stroke ratio 0.85 runs at 1200 rpm. Find the bore and stroke for an 87.5 kW load. No clearance is given, so assume 5%. The problem prints $h_1 = 1472$, $h_2 = 1715$, $h_3 = h_4 = 361.2$ kJ/kg and $v_1 = 0.41$, $v_2 = 0.12$ m³/kg. *(ALCO, Refrigeration No. 36, pp. 409-410)*
>
> **1. Mass flow.** $m = \dfrac{87.5}{1472 - 361.2} = 0.07877$ kg/s.
>
> **2. Suction volume.** $V_1' = 0.07877(0.41)(60) = 1.938$ m³/min.
>
> **3. Volumetric efficiency.** $e_v = 1 + 0.05 - 0.05(0.41/0.12) = 0.879$.
>
> **4. Displacement.** $V_D = 1.938/0.879 = 2.204$ m³/min.
>
> **5. Bore.** $V_D = \dfrac{\pi}{4} D^2 L\,N\,n$ with $L = D/0.85$, $n = 2$: $D^3 = \dfrac{2.204(0.85)}{(\pi/4)(1200)(2)} = 9.94 \times 10^{-4}$, so $D = 0.0998$ m.
>
> **6. Stroke.** $L = 99.79/0.85 = 117.4$ mm.
>
> **7. Check on the cycle.** Compressor work $= 0.07877(1715 - 1472) = 19.1$ kW, so the COP is $87.5/19.1 = 4.57$.
>
> > [!success] Answer
> > Bore **99.8 mm**, stroke **117.4 mm** (option C).

## 7. Product load, ice plants and cold storage

The total refrigeration load is the product load plus the heat gains from outside *(Capote, p. V-1)*. For a product frozen from $t_1$ to $t_2$ with freezing point $t_f$:

$$Q = m\left[c_1(t_1 - t_f) + L + c_2(t_f - t_2)\right]$$

with $c_1$ the specific heat above freezing, $L$ the latent heat of freezing and $c_2$ the specific heat below freezing. Ice or water ice-making uses the same line with the printed values $c_{ice} = 2.093$ kJ/kg-K (ALCO uses 2.09), $L = 335$ kJ/kg, $144$ Btu/lb *(Capote, p. V-2)*.

> [!info] Ice and load conventions
> - A **ton of ice** per day is the short ton, **2000 lb = 907 kg**, as the ALCO ice-plant solutions use *(ALCO, Refrigeration Nos. 22, 40, 45, pp. 400, 412, 414)*. This is where 1 TR comes from: 2000 lb $\times$ 144 Btu/lb $\div$ 24 h $= 12\,000$ Btu/h $= 3.516$ kW.
> - **Load per second:** divide kJ per day by $24 \times 3600$; kJ per hour by 3600.
> - **Allowances:** "miscellaneous losses are 12% of the load" means multiply by 1.12; "18% heat gain" means 1.18.
> - **Brine or water as the cooling medium:** the same $m c_p \Delta t$ balance as Section 3.

> [!example] Worked Example 8. Ice plant and cold storage (ALCO Refrigeration Nos. 40, 45, 41)
> **(a)** An ice plant makes 20 tons of ice per day at $-15$ °C from water at 25 °C. Losses are 12% of the freezing and chilling load. Find the capacity in TR. *(ALCO, Refrigeration No. 40, p. 412)*
>
> **(b)** A 10-ton ammonia ice plant makes ice at $-12$ °C from water at 30 °C in 24 h, with losses of 18% of the heat absorbed. Evaporator $-20$ °C, condenser 35 °C. The problem prints $h_1 = 1437.23$, $h_2 = 1736$, $h_3 = h_4 = 366.072$ kJ/kg. Find the compressor power. *(ALCO, Refrigeration No. 45, pp. 414-415)*
>
> **(c)** 11 000 kg of fish at 20 °C is cooled to $-10$ °C in 11 h. Freezing point $-3$ °C, $c = 0.7$ kcal/kg-°C above freezing, 0.3 below, latent heat 55.5 kcal/kg. Find the capacity in TR. *(ALCO, Refrigeration No. 41, pp. 412-413)*
>
> **1. (a) Product load.** $\dfrac{20(907)}{24(3600)} = 0.2100$ kg/s of ice. Per kg: $4.187(25) + 335 + 2.09(15) = 471.0$ kJ/kg. Load $= 0.2100 \times 471.0 = 98.9$ kW.
>
> **2. Add 12%.** $98.9 \times 1.12 = 110.8$ kW, and $110.8/3.516 = 31.5$ TR. [^no40]
>
> **3. (b) Load.** $\dfrac{10(907)}{24(3600)} = 0.10498$ kg/s. Per kg: $4.187(30) + 335 + 2.0935(12) = 485.7$ kJ/kg. With 18% extra, $Q_A = 0.10498 \times 485.7 \times 1.18 = 60.17$ kW.
>
> **4.** $m = \dfrac{60.17}{1437.23 - 366.072} = 0.0562$ kg/s, and $W_c = 0.0562(1736 - 1437.23) = 16.79$ kW. [^no45]
>
> **5. (c)** Per kg: $0.7(20 + 3) + 55.5 + 0.3(-3 + 10) = 73.7$ kcal. $Q = \dfrac{11\,000(73.7)}{11(3600)} = 20.47$ kcal/s $= 20.47 \times 4.187 = 85.7$ kW, and $85.7/3.516 = 24.4$ TR.
>
> > [!success] Answer
> > (a) **31.5 TR** (option C). (b) **16.79 kW** (option B). (c) **24.38 TR** (option B).

## 8. Self-checks

> [!question]- 1. Which enthalpy difference is the refrigerating effect, and which is the compressor work?
> > [!success]- Answer
> > Refrigerating effect $h_1 - h_4$ (evaporator exit minus valve exit). Compressor work $h_2 - h_1$. COP is their ratio.

> [!question]- 2. Why is $h_4 = h_3$?
> > [!success]- Answer
> > The expansion valve is an adiabatic throttle with no work, so enthalpy is constant. It is the irreversible step of the cycle, and the liquid that flashes is $x = (h_3 - h_f)/h_{fg}$.

> [!question]- 3. A plant of 80 TR needs 105 kW and the motor-compressor efficiency is 60%. What is the COP?
> > [!success]- Answer
> > Work to the refrigerant $= 105(0.6) = 63$ kW; $\text{COP} = 80(3.516)/63 = 4.46$ *(ALCO, Refrigeration No. 14, p. 396)*.

> [!question]- 4. For the same temperatures, why is the heat pump COP always one more than the refrigerator COP?
> > [!success]- Answer
> > $Q_H = Q_L + W$, so $Q_H/W = Q_L/W + 1$.

> [!question]- 5. Does subcooling change the compressor work per kg?
> > [!success]- Answer
> > No. The suction state is unchanged, so $h_2 - h_1$ is unchanged. Refrigerating effect rises, so COP rises.

> [!question]- 6. A volumetric efficiency question gives only $v_1$ and $v_2$. Which formula?
> > [!success]- Answer
> > $e_v = 1 + c - c(v_1/v_2)$, solved for $c$ or $e_v$ as asked.

> [!question]- 7. Why does 1 TR equal 3.516 kW?
> > [!success]- Answer
> > One short ton of ice per 24 h at 144 Btu/lb is 12 000 Btu/h, and 1 Btu/h is 0.000293 kW.

> [!question]- 8. In an ice-plant item, what does "20 tons per day" mean in kg?
> > [!success]- Answer
> > 20 short tons, $20 \times 907 = 18\,140$ kg per day.

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. Enthalpy cycle items (COP, mass flow, power, heat rejected)**
- **Spot it:** "enthalpy at entrance of the condenser", "refrigerating effect", "COP", "heat rejected".
- **3-Minute Steps:** 1) Name $h_1$ (evaporator exit), $h_2$ (compressor exit), $h_3 = h_4$ (condenser exit). 2) $m = \text{TR}(3.516)/(h_1 - h_4)$. 3) $W_c = m(h_2 - h_1)$. 4) $Q_R = Q_A + W_c$.
- **Traps & conventions:** "entrance of the condenser" is $h_2$; the compressor "enthalpy at entrance" is $h_1$.
- **Sanity check:** $Q_R$ must be larger than $Q_A$; COP of a simple plant is usually 3 to 6.

**Pattern 2. Capacity from power and COP (hp, TR, efficiency)**
- **Spot it:** "COP of 5", "input of 0.97 kW per ton", "motor efficiency".
- **3-Minute Steps:** 1) Work to the refrigerant $= Q_A/\text{COP}$. 2) Efficiency is work to refrigerant over power input. 3) Convert hp with 0.746.
- **Traps & conventions:** apply each efficiency once, in the stated direction (motor, belt, compressor).
- **Sanity check:** every efficiency below 100%.

**Pattern 3. Water-side heat balance**
- **Spot it:** "chilled water", "gpm", "cooling water", "temperature rise".
- **3-Minute Steps:** 1) $m_w$ in kg/s from L/s or gal/min (1 gal = 3.785 L). 2) $Q = m_w(4.187)\Delta t$. 3) TR $= Q/3.516$.
- **Traps & conventions:** a $\Delta t$ in °F becomes $\Delta t \times 5/9$ in °C; condenser $t_{cond}$ is the outlet plus the approach.
- **Sanity check:** 12 000 Btu/h per ton: 1 TR cools 0.084 L/s of water by 10 °C (3.516/(4.187 x 10)).

**Pattern 4. Carnot**
- **Spot it:** "reversed Carnot", "minimum and maximum temperatures".
- **3-Minute Steps:** 1) Kelvin: add 273. 2) $\text{COP}_R = T_L/(T_H - T_L)$. 3) $Q_A = \text{COP} \times W$; or $Q_H = T_H \Delta s$, $W = (T_H - T_L)\Delta s$.
- **Traps & conventions:** "heat rejected" is $Q_H$, not $Q_L$; heat pump COP is one more.
- **Sanity check:** the actual COP never exceeds the Carnot value.

**Pattern 5. Displacement and volumetric efficiency**
- **Spot it:** "bore", "stroke", "rpm", "clearance", "volumetric efficiency".
- **3-Minute Steps:** 1) $V_1' = m v_1$. 2) $V_D = V_1'/e_v$, with $e_v = 1 + c - c(v_1/v_2)$. 3) $V_D = \frac{\pi}{4}D^2 L N n$ (times 2 if double-acting). 4) "Bore equals stroke" or a ratio fixes $L$.
- **Traps & conventions:** kg/h to kg/s before $V_1'$; per-minute against per-second displacement; a given "bore to stroke" ratio $D/L$.
- **Sanity check:** volumetric efficiency between 60% and 95%.

**Pattern 6. Ice plant and cold storage**
- **Spot it:** "tons of ice per day", "cooled from ... to ... in ... hours", "freezing point".
- **3-Minute Steps:** 1) $Q = m[c_1(t_1 - t_f) + L + c_2(t_f - t_2)]$. 2) Divide by the time in seconds. 3) Add the stated loss percentage. 4) TR $= Q/3.516$; compressor power from the cycle mass flow.
- **Traps & conventions:** short ton $= 907$ kg; kcal to kJ with 4.187; ice from water at 0 °C needs the sensible heat of the water first.
- **Sanity check:** the latent term is the largest part of a freezing load.

## Appendix A. Formula sheet

| Quantity | Formula |
|---|---|
| Ton of refrigeration | 1 TR = 3.516 kW = 12 000 Btu/h = 211 kJ/min |
| Refrigerating effect | $h_1 - h_4$; $h_4 = h_3 = h_f + x h_{fg}$ |
| Capacity | $Q_A = m(h_1 - h_4)$; TR $= Q_A/3.516$ |
| Compressor work | $W_c = m(h_2 - h_1)$ |
| Heat rejected | $Q_R = m(h_2 - h_3) = Q_A + W_c$ |
| COP | $\dfrac{h_1 - h_4}{h_2 - h_1}$ |
| Power per ton | $3.516/\text{COP}$ kW per TR |
| Mass flow per ton | $211/(h_1 - h_4)$ kg/min per TR |
| Suction volume | $V_1' = m v_1$ |
| Water balance | $Q = m_w (4.187)\Delta t$ |
| Carnot refrigerator | $\text{COP}_R = T_L/(T_H - T_L)$ |
| Carnot heat pump | $\text{COP}_{HP} = T_H/(T_H - T_L) = \text{COP}_R + 1$ |
| Displacement | $V_D = \frac{\pi}{4}D^2 L N n$ (times 2 double acting) |
| Volumetric efficiency | $e_{va} = V_1'/V_D$; $e_{vc} = 1 + c - c(v_1/v_2)$ |
| Product load | $Q = m[c_1(t_1 - t_f) + L + c_2(t_f - t_2)]$ |
| Subcooled COP | $(h_1 - h_{4'})/(h_2 - h_1)$ |
| Superheated COP (useful cooling) | $(h_{1'} - h_4)/(h_{2'} - h_{1'})$ |

## Appendix B. Board traps

1. **1 TR = 3.516 kW** in the ALCO book; 12 000 Btu/h and 211 kJ/min are the same value rounded differently.
2. **Short ton of ice = 907 kg** (2000 lb), not 1000 kg.
3. **273 against 273.15:** the ALCO Carnot items use 273 and the answer choices tolerate either; do not mix the two in one item.
4. **Refrigerant:** ALCO uses **R-12** (Freon-12), **ammonia** and **R-22** with their own printed enthalpies. R-12 is an ozone-depleting refrigerant that modern books replace with R-134a; the method is the same, only the table values change.
5. **Hp to kW:** 1 hp = 0.746 kW; Btu/min to hp with 42.42 Btu/min per hp as in *(ALCO, Refrigeration No. 25, p. 402)*.
6. **Efficiency chains:** a belt, a motor and a compressor each divide the power. Apply each one once, in the direction the problem states.
7. **"Entrance of the condenser"** is $h_2$, the discharge of the compressor.
8. **Temperature differences in °F** convert with 5/9 only, no 32.
9. **Clearance:** if no clearance is given, ALCO assumes 5% *(ALCO, Refrigeration No. 36, p. 410)*.
10. **Subcooling** leaves compressor work per kg unchanged; **superheating** raises it.

## Appendix C. Source index

| Source and page | Content | Pack section |
|---|---|---|
| Capote pp. V-1 to V-2 | definition, product load, ice refrigeration | 1, 7 |
| Capote p. V-3 | four components, vapor compression cycle | 1 |
| Capote pp. V-4 to V-6 | p-h and T-s diagrams, analysis formulas 1 to 10 | 2, 5 |
| Capote p. V-7 | clearance, compression and mechanical efficiency; subcooled cycle begins | 5, 6 |
| Capote pp. V-7 to V-9 | subcooling and superheating formulas | 6 |
| ALCO Nos. 1-3, pp. 390-391 | COP, quality after expansion, mass flow | 2 |
| ALCO Nos. 5-7, pp. 391-393 | compressor power, efficiency, heat rejected | 2 |
| ALCO Nos. 9-12, pp. 394-395 | chilled water, TR from water flow, condenser water | 3 |
| ALCO Nos. 20-21, pp. 399-400 | Carnot refrigerator | 4 |
| ALCO No. 24, p. 401 | clearance | 5 |
| ALCO No. 30, p. 405 | power per ton, ammonia | 2 |
| ALCO Nos. 35, 36, pp. 408-410 | bore and stroke | 5, 6 |
| ALCO No. 38, p. 411 | reversed Carnot on T-s | 4 |
| ALCO Nos. 40, 41, 45, pp. 412-415 | ice plant and cold storage | 7 |
| ALCO No. 50, pp. 418-419 | speed change at constant capacity | 5 |
| ALCO Nos. 4, 8, 11, 13-19, 22, 23, 25-29, 31-34, 37, 39, 42-44, 46-49, 51, 52 | not worked here (same methods, two-stage and cascade, absorption not covered) | not used |

[^no9]: In No. 9 the book prints $m_w = 4.187$ kg/s, but $100(3.516)/(4.187 \times 20) = 4.199$ kg/s. The printed value is the specific heat repeated by mistake. The choice "4.2" fits the correct number.

[^k273]: The book uses 273 and gets 222.12 kW and 63.17 TR (it rounds the COP to 5.955 first). Exact arithmetic with 273 gives 222.14 kW and 63.18 TR; with 273.15 it is about 63.2 TR. All round to choice D.

[^no40]: The book prints a product load of 98.904 kW. The same inputs give 98.894 kW. The final 31.5 TR is the same.

[^no45]: The book rounds the mass flow to 0.0562 kg/s and prints 16.79 kW. Carrying the full value ($0.056173$) gives 16.78 kW. Both fit choice B.
