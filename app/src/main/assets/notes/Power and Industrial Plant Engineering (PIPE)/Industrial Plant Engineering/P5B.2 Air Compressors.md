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
---

# Air Compressors

> [!abstract] Overview
> - **Section 1** names the compressor families and the sizes and pressures each one covers.
> - **Section 2** follows the single-stage reciprocating compressor: its P-V diagram, displacement, clearance and volumetric efficiency.
> - **Section 3** turns capacity into free air and into power, for polytropic, isentropic and isothermal compression.
> - **Section 4** covers efficiencies, piston speed and mean effective pressure.
> - **Section 5** covers staging: why intercooling saves work, the intercooler pressure, the intercooler heat, and the T-s picture.
> - **Section 6** works eight board problems in full.
> - **Section 7** is the self-check, followed by the Solving Guide and Appendices A to C.

**Sources.** The teaching spine is Capote and Mandawe, *Industrial Plant Engineering*, Chapter 2 *Compressors*, cited as *(Capote & Mandawe, p. II-n)*. The worked problems come from the ALCO board problem book, chapter *Air Compressor*, cited as *(ALCO, Air Compressor No. n, p. n)* with the book's printed page numbers. Derivations and the figures behind the formulas that Capote and Mandawe only state are standard thermodynamics and are marked *(standard textbook result)*.

**How to read this pack.** Nearly every compressor problem reduces to four lines: displacement $V_D = \frac{\pi}{4}D^2LN$, volumetric efficiency $\eta_v = 1 + c - c(P_2/P_1)^{1/n}$, work $W = \frac{nP_1V_1}{n-1}[(P_2/P_1)^{(n-1)/n} - 1]$, and for two stages the intercooler pressure $P_x = \sqrt{P_1P_2}$. Sections 2 to 5 hold those lines and the cases around them.

**Assumed background.** Ideal-gas relations and polytropic processes; the steam and air circuits of a plant ([[P4C.2 Steam Power Plant Layout, Circuits and Components]]); pipes and valves of the air line ([[P5B.1 Piping Systems]]). The question-bank note is [[Compressed air & gas compressors]].

---

## 1. Types of compressors

> [!info] Compressor
> A **compressor** is a machine used to increase the pressure of a gas by decreasing its volume *(Capote & Mandawe, p. II-1)*.

Capote and Mandawe list eight families *(p. II-1)*:

| Type | Size and pressure range given |
|---|---|
| Reciprocating | up to 5000 to 10 000 ft³/min piston displacement; pressures up to 1000 atm; vacuum down to 0.50 in. Hg abs |
| Rotary, without liquid seals | up to 50 000 ft³/min; vacuum not less than 15 in. Hg abs; moderate pressures of 5 to 20 psi |
| Rotary, with liquid seals | up to 5000 ft³/min; vacuum service to 28 in. Hg; positive pressure to 75 psig |
| Centrifugal | 500 to 100 000 ft³/min; up to 150 psi with 10 to 15 stages |
| Axial flow | 2000 to 100 000 ft³/min; 75 psi with a 20 or 25 stage unit |
| Hydraulic jet | vacuum service at 1 to 4 in. Hg abs; 1000 ft³/min at suction conditions |
| Vapor jet | exhauster and blower service, steam as the actuating fluid |

> [!tip] Quick fact
> - **Rotary compressors** deliver **large quantities of air at low pressure**; **reciprocating** machines reach the highest pressures.
> - A **centrifugal** compressor raises static pressure in the impeller (and the diffuser); many stages are needed for high pressure.
> - Portable construction and mining compressors range from about 1 to 2000 ft³/min and from ½ to 500 hp *(board items on portable compressors)*.

Compressed air runs air engines and pneumatic tools, air blast cleaning, spray painting, air lift pumping and many process jobs *(Capote & Mandawe, p. II-1)*. This pack treats the reciprocating air compressor, which is the machine the board problems describe.

---

## 2. Single-stage reciprocating compressor

![[comp-01-reciprocating-pv-clearance.png|620]]
*Fig. 1. P-V diagram of a single-stage reciprocating compressor with clearance. Redrawn after Capote & Mandawe, p. II-2.*

The cycle has four strokes of the diagram *(Capote & Mandawe, p. II-2)*:

1. **1-2 compression** along $PV^n = C$, valves shut.
2. **2-3 delivery** at the constant discharge pressure $P_2$, discharge valve open.
3. **3-4 re-expansion** of the gas trapped in the clearance, along the same kind of curve.
4. **4-1 suction** at the constant intake pressure $P_1$, suction valve open.

> [!info] Polytropic exponent
> For a polytropic process $P_1V_1^n = P_2V_2^n$ and $T_2/T_1 = (P_2/P_1)^{(n-1)/n} = (V_1/V_2)^{n-1}$. The exponent is $n = k = 1.4$ for isentropic compression of air and $n = 1$ for isothermal compression *(Capote & Mandawe, p. II-2)*. A real water-cooled machine sits between them *(standard textbook result)*.

### 2.1 Piston displacement

> [!info] Piston displacement
> **Piston displacement** is the volume swept by the piston from top dead centre to bottom dead centre *(Capote & Mandawe, p. II-2)*:
>
> $V_D = \dfrac{\pi D^2}{4} L N$
>
> with $D$ the bore, $L$ the stroke and $N$ the speed in rev/s (for m³/s) or rev/min (for m³/min).

For several cylinders or double action, multiply by the number of cylinders and the number of working sides *(p. II-3)*. For a **double-acting** cylinder with the rod neglected $V_D = 2\left(\frac{\pi D^2}{4}\right)LN$; with the rod considered the return side loses $\frac{\pi d^2}{4}LN$ *(p. II-5)*. The ALCO problems neglect the rod.

> [!tip] Quick fact
> **Piston speed** $v_p = 2LN$ (length per time). With a stated displacement and piston speed, $LN = v_p/2$ gives the bore directly: ALCO No. 13 finds a diameter of 467.19 mm from 0.2 m³/s and 140 m/min *(ALCO, Air Compressor No. 13, p. 259)*.

### 2.2 Clearance and volumetric efficiency

> [!info] Clearance
> **Clearance** is the ratio of clearance volume to displacement, $c = V_c/V_D$ *(Capote & Mandawe, p. II-3)*. It is usually 3 to 10 percent for air compressors in the ALCO problems.

Without clearance the whole displacement would be filled at every stroke. The clearance gas at pressure $P_2$ re-expands to $V_4$ before the suction valve opens, and the intake volume shrinks from $V_D$ to $V_1' = V_1 - V_4$.

> [!info] Volumetric efficiency
> **Volumetric efficiency** is the actual gas drawn in at intake conditions over the piston displacement *(Capote & Mandawe, p. II-3)*:
>
> $\eta_v = \dfrac{V_1'}{V_D} = 1 + c - c\left(\dfrac{P_2}{P_1}\right)^{1/n}$
>
> The expansion exponent is taken equal to the compression exponent in the board problems.

*Derivation (standard textbook result).* The clearance gas expands from $V_c$ at $P_2$ to $V_4 = V_c(P_2/P_1)^{1/n}$ at $P_1$. The intake is $V_1' = (V_D + V_c) - V_4$. Dividing by $V_D$ gives the formula above.

![[comp-05-volumetric-efficiency.png|560]]
*Fig. 2. Clearance volumetric efficiency against pressure ratio for three clearances, n = 1.3. Computed from the formula of this section.*

> [!tip] Quick fact
> - $\eta_v$ **falls as the pressure ratio rises** and falls faster for larger clearance. At $P_2/P_1 = 1$ it is 100 percent.
> - A **single stage becomes useless** when the clearance gas re-expands to fill the whole stroke, $\eta_v = 0$. That limit is what forces multistage machines at high ratios.

### 2.3 Actual volumetric efficiency

The actual volumetric efficiency is lower than the clearance value because of valve pressure drop, heating of the entering gas by the cylinder walls, and gas left in the cylinder *(Capote & Mandawe, p. II-3)*. Board problems include valve pressure drop by lowering the suction pressure inside the cylinder and raising the discharge pressure inside it. ALCO No. 32 uses $P_1 = 100(1 - 0.05) = 95$ kPa and $P_2 = 1000(1 + 0.05) = 1050$ kPa, giving $\eta_v = 1 + 0.03 - 0.03(1050/95)^{1/1.25} = 82.50$ percent *(ALCO, Air Compressor No. 32, p. 272)*; a clean ratio of 10 would give 84.07 percent.

---

## 3. Capacity, free air and compressor work

> [!info] Capacity
> The **capacity** of a compressor is the volume of gas actually delivered, **measured at intake pressure and temperature**: $V_1' = mRT_1/P_1$ *(Capote & Mandawe, p. II-3)*.

Capacity is $\eta_v V_D$. When the problem asks for **free air capacity** the volume is restated at the surrounding atmosphere: $P_FV_F/T_F = P_1V_1/T_1$ with absolute temperatures (standard ideal-gas relation). ALCO No. 6 does exactly that: 0.2 m³/s at 98 kPa and 27 °C becomes 0.1914 m³/s at 100 kPa and 20 °C *(ALCO, Air Compressor No. 6, p. 256)*.

### 3.1 Work of compression

For a steady flow compressor with $V_1$ the intake volume rate:

| Process | Work per unit time |
|---|---|
| Polytropic | $W = \dfrac{nP_1V_1}{n-1}\left[\left(\dfrac{P_2}{P_1}\right)^{\frac{n-1}{n}} - 1\right] = \dfrac{n\,mRT_1}{n-1}\left[\left(\dfrac{P_2}{P_1}\right)^{\frac{n-1}{n}} - 1\right]$ |
| Isentropic | the same with $n = k$ |
| Isothermal | $W = P_1V_1\ln(P_2/P_1) = mRT_1\ln(P_2/P_1)$ |

*(Capote & Mandawe, pp. II-3, II-4)*. Units: $P$ in kPa and $V$ in m³/s give kW. Clearance does **not** change the work per kilogram of gas delivered, because the re-expanded gas returns its work, so $V_1$ in the formula is the gas actually drawn in, $\eta_v V_D$.

> [!tip] Quick fact
> **Isothermal work is the least** between two pressures; isentropic is the most; polytropic with $1 < n < k$ lies between. That ordering is why every real compressor is cooled.

---

## 4. Efficiencies, piston speed and mean effective pressure

> [!info] Efficiencies *(Capote & Mandawe, p. II-4)*
> - **Compressor efficiency** $e_c$ is compressor power over brake power.
> - **Adiabatic efficiency** is isentropic work over actual fluid work (or over the input power in the board problems).
> - **Isothermal efficiency** is isothermal work over actual input.
> - **Ideal indicated power** is $P_i = P_m V_D$, the mean effective pressure times the displacement.

Mean effective pressure turns a power and a displacement rate into a pressure: ALCO No. 9 gets $P_m = 100/(15/60) = 400$ kPa from 100 kW and 15 m³/min *(ALCO, Air Compressor No. 9, p. 257)*. ALCO No. 3 converts a 10 hp motor at 75 percent compressor efficiency into $0.75 \times 10 \times 0.746 = 5.59$ kW of air work *(ALCO, Air Compressor No. 3, p. 254)*.

---

## 5. Multistage compression and intercooling

Compressing in one cylinder to a high ratio gives a very hot discharge, a low $\eta_v$ and a large work. **Staging** splits the ratio among cylinders, with an intercooler between them that returns the air to nearly the first-stage inlet temperature.

![[comp-02-two-stage-line-diagram.png|700]]
*Fig. 3. Two-stage compressor with one intercooler. Redrawn after Capote & Mandawe, p. II-5.*

### 5.1 Two stages

For **minimum work with perfect intercooling** the stage ratios are equal, so the intermediate pressure is the geometric mean of the end pressures *(Capote & Mandawe, p. II-6)*:

> [!info] Intercooler pressure and work (two stages)
> $P_x = \sqrt{P_1P_2}$
>
> $W = \dfrac{2nP_1V_1}{n-1}\left[\left(\dfrac{P_x}{P_1}\right)^{\frac{n-1}{n}} - 1\right]$

*(Capote & Mandawe, p. II-5)*. Both pressures are **absolute**: ALCO No. 11 turns 14 psi and 130 psig into $P_x = \sqrt{14(144.7)} = 45$ psi = 208.9 kPa gage *(ALCO, Air Compressor No. 11, p. 258)*, and No. 12 gives the discharge pressure $P_2 = P_x^2/P_1 = 9$ kg/cm² for $P_x = 3$ and $P_1 = 1$ *(ALCO, Air Compressor No. 12, p. 258)*.

![[comp-03-two-stage-pv-intercooling.png|620]]
*Fig. 4. Two-stage compression with ideal intercooling against a single stage over the same pressure range; the shaded area is the work saved. Clearance is left out for clarity. The curves are computed for n = 1.3 and a pressure ratio of 9.*

*Why work is saved (standard textbook result).* After stage 1 the air is cooled at constant pressure to $T_1$, so its volume drops from $V_2$ to $V_3$. Stage 2 then compresses a smaller volume through the same pressure rise, and the area between the two curves in Fig. 4 is not repeated.

### 5.2 Intercooler heat

> [!info] Heat rejected in the intercooler *(Capote & Mandawe, p. II-6)*
> $Q = m\,c_p\,(T_x - T_1)$, with $T_x = T_1\left(\dfrac{P_x}{P_1}\right)^{\frac{n-1}{n}}$ and $c_p = 1.0$ kJ/kg·K in the book. The cooling water takes $Q = \dot m_w c_{pw}\Delta T_w$.

![[comp-04-ts-two-stage.png|620]]
*Fig. 5. T-s sketch of an intercooled two-stage compressor, drawn for air with n = 1.3 and a total ratio of 9. 1-2 first stage, 2-3 intercooler, 3-4 second stage. Computed.*

On the T-s plane the intercooler is the constant-pressure line 2-3 back to $T_1$. Stage 4 ends well below the single-stage discharge temperature, and the heat taken in 2-3 is the heat the second stage no longer has to carry. *(Standard textbook result.)*

### 5.3 Three and more stages

For **three stages** *(Capote & Mandawe, p. II-7)*:

- $P_x = \sqrt[3]{P_1^2P_6}$, $P_y = \sqrt[3]{P_1P_6^2}$, which makes $P_x/P_1 = P_y/P_x = P_6/P_y$.
- $W = \dfrac{3nP_1V_1}{n-1}\left[(P_x/P_1)^{\frac{n-1}{n}} - 1\right]$; intercooler heat is $2mc_p(T_x - T_1)$ for two coolers.

For **$s$ stages**: $P_x = \sqrt[s]{P_1^{\,s-1}P_f}$ for the first interstage pressure; the per-stage ratio is $r = (P_f/P_1)^{1/s}$, and $W = \dfrac{s\,nP_1V_1}{n-1}[r^{(n-1)/n} - 1]$. Check: 100 to 1300 kPa in three stages gives $P_x = \sqrt[3]{100^2 \times 1300} = 235.13$ kPa.

> [!tip] Quick fact
> - **Equal pressure ratio per stage** gives minimum work and equal work per stage.
> - The number of stages is set by the discharge temperature and the pressure ratio each cylinder can carry.
> - The **aftercooler** after the last stage condenses the moisture out of the compressed air.

---

## 6. Worked examples

All numbers are re-computed in a Python script; where the book's printed value differs the correct value is shown and the difference is footnoted.

> [!example] Worked Example 1. Volumetric efficiency and suction volume (ALCO Air Compressor No. 4)
> Air at 98 kPa and 27 °C is delivered at 400 kPa. Bore 355 mm, stroke 381 mm, clearance 5 percent, 300 rpm. Find the volume of air at suction. *(ALCO, Air Compressor No. 4, p. 254)*
>
> **1. Volumetric efficiency** ($n = 1.4$)
>
> $\eta_v = 1 + 0.05 - 0.05(400/98)^{1/1.4} = 0.9135$
>
> **2. Displacement**
>
> $V_D = \frac{\pi}{4}(0.355)^2(0.381)(300/60) = 0.18856$ m³/s
>
> **3. Suction volume**
>
> $V_1 = 0.9135(0.18856) = 0.17224$ m³/s $= 620.1$ m³/h
>
> > [!success] Answer
> > About **620 m³/h** (choice C).[^ex4]

> [!example] Worked Example 2. Clearance from measured delivery (ALCO Air Compressor No. 21)
> A double-acting compressor has a displacement of 0.358 m³/s and delivers gas from 101.325 kPa and 300 K to 675 kPa at 0.166 m³/s, at 150 rpm. $n = 1.33$. Find the percent clearance. *(ALCO, Air Compressor No. 21, p. 266)*
>
> **1. Volumetric efficiency from the measured delivery**
>
> $\eta_v = 0.166/0.358 = 0.4637$
>
> **2. Solve the efficiency formula for $c$**
>
> $c = \dfrac{1 - \eta_v}{(P_2/P_1)^{1/n} - 1} = \dfrac{0.5363}{(6.6613)^{1/1.33} - 1} = 0.1696$
>
> > [!success] Answer
> > Clearance **16.96 percent** (choice A). The related item No. 22 uses bore = stroke: $0.358 = 2(\pi/4)D^2D(150/60)$ gives $D = 450$ mm *(p. 265)*.

> [!example] Worked Example 3. Power saved by two stages (ALCO Air Compressor No. 5)
> A compressor takes 0.25 m³/s at 97 kPa and discharges at 650 kPa. $n = 1.4$. How much power is saved with two stages? *(ALCO, Air Compressor No. 5, p. 255)*
>
> **1. Single stage**
>
> $W_1 = \dfrac{1.4(97)(0.25)}{0.4}\left[(650/97)^{0.4/1.4} - 1\right] = 61.28$ kW
>
> **2. Two stages**
>
> $P_x = \sqrt{97 \times 650} = 251.10$ kPa
>
> $W_2 = \dfrac{2(1.4)(97)(0.25)}{0.4}\left[(251.10/97)^{0.4/1.4} - 1\right] = 53.01$ kW
>
> **3. Saving**
>
> $W_1 - W_2 = 8.28$ kW
>
> > [!success] Answer
> > About **8.27 kW** (choice A); the small difference is the book's rounding of $W_2$ to 53 kW. Item No. 26 (8.5 m³/min, 98.56 to 985.6 kPa, $n = 1.3$) saves 5.60 kW by the same method *(p. 268)*.

> [!example] Worked Example 4. Exponent from the intercooler temperature (ALCO Air Compressor No. 15)
> Air at 100 kPa and 22 °C is delivered by a two-stage compressor at 690 kPa. The air enters the intercooler at 105 °C. Find $n$. *(ALCO, Air Compressor No. 15, p. 260)*
>
> **1. Intercooler pressure**
>
> $P_x = \sqrt{100 \times 690} = 262.68$ kPa
>
> **2. Temperature ratio**
>
> $T_x/T_1 = 378/295 = 1.2814 = (262.68/100)^{(n-1)/n}$
>
> **3. Solve for $n$**
>
> $\dfrac{n-1}{n} = \dfrac{\ln 1.2814}{\ln 2.6268} = 0.2564$, so $n = 1/(1 - 0.2564) = 1.345$
>
> > [!success] Answer
> > $n = $ **1.345** (choice C).

> [!example] Worked Example 5. Intercooler heat (ALCO Air Compressor No. 28)
> A two-stage compressor receives 0.50 kg/s of air at 120 kPa and 300 K and delivers it at 7 MPa. Find the heat transferred in the intercooler. Isentropic compression, $c_p = 1.0$ kJ/kg·K, perfect intercooling. *(ALCO, Air Compressor No. 28, pp. 269-270)*
>
> **1. Intercooler pressure**
>
> $P_x = \sqrt{120 \times 7000} = 916.52$ kPa
>
> **2. Temperature entering the intercooler**
>
> $T_x = 300(916.52/120)^{0.4/1.4} = 536.28$ K
>
> **3. Heat**
>
> $Q = 0.5(1.0)(536.28 - 300) = 118.14$ kW
>
> > [!success] Answer
> > **118.14 kW** (choice A). With $c_p = 1.005$ the value is 118.56 kW.

> [!example] Worked Example 6. Adiabatic and isothermal efficiency (ALCO Air Compressor Nos. 29 and 30)
> A motor draws 37.3 kW while the compressor handles 0.189 m³/s at 101.4 kPa and 300 K and discharges at 377.1 kPa. Find the adiabatic and the isothermal efficiency. *(ALCO, Air Compressor No. 29, p. 270; No. 30, pp. 270-271)*
>
> **1. Isentropic work**
>
> $W = \dfrac{1.4(101.4)(0.189)}{0.4}\left[(377.1/101.4)^{0.4/1.4} - 1\right] = 30.54$ kW
>
> $\eta_{ad} = 30.54/37.3 = 81.89$ percent
>
> **2. Isothermal work**
>
> $W = 101.4(0.189)\ln(377.1/101.4) = 25.17$ kW
>
> $\eta_{iso} = 25.17/37.3 = 67.48$ percent
>
> > [!success] Answer
> > Adiabatic **81.89 percent** (choice C); isothermal **67.48 percent** (choice D).

> [!example] Worked Example 7. Two-stage compression efficiency (ALCO Air Compressor No. 25, ME Board Apr. 1991)
> A two-stage compressor, first-stage displacement 94 390 cm³/s, motor output 35 hp, intake 22 °C and 14.5 psia, volumetric efficiency 85 percent, mechanical efficiency 95 percent. Intercooler 30 psig, air in and out of the intercooler 105 °C and 44 °C, final pressure 100 psig. Find the compression efficiency. *(ALCO, Air Compressor No. 25, pp. 266-268)*
>
> **1. Pressures and flow**
>
> $P_1 = 99.95$ kPa, $P_x = 44.7(101.325/14.7) = 308.11$ kPa, $P_2 = 114.7(101.325/14.7) = 790.61$ kPa
>
> $V_1 = 0.85(0.09439) = 0.08023$ m³/s; $\dot m = P_1V_1/RT_1 = 0.09471$ kg/s
>
> **2. Exponent from the first stage**
>
> $\dfrac{378}{295} = (308.11/99.95)^{(n-1)/n}$, so $n = 1.2824$
>
> **3. Work of each stage** (the second stage starts at 44 °C = 317 K)
>
> $W_1 = \dfrac{n\dot mRT_1}{n-1}[(P_x/P_1)^{(n-1)/n} - 1] = 10.25$ kW
>
> $W_2 = \dfrac{n\dot mR(317)}{n-1}[(P_2/P_x)^{(n-1)/n} - 1] = 9.02$ kW
>
> **4. Efficiency**
>
> $\eta = \dfrac{19.27}{35(0.746)(0.95)} = 77.7$ percent
>
> > [!success] Answer
> > About **77.6 percent** (choice A).[^ex25]

> [!example] Worked Example 8. Intercooler water failure (ALCO Air Compressor No. 35, ME Board Apr. 1998)
> A two-stage compressor works between 98.6 kPa and 1.103 MPa. The low-pressure piston sweeps 0.142 m³. When the cooling water to the intercooler fails, the air goes to the high-pressure cylinder without cooling. With $PV^{1.2} = C$, find the percentage increase in power. *(ALCO, Air Compressor No. 35, pp. 274-275)*
>
> **1. With a working intercooler**
>
> $P_x = \sqrt{98.6 \times 1103} = 329.78$ kPa
>
> $W_2 = \dfrac{2(1.2)(98.6)(0.142)}{0.2}\left[(329.78/98.6)^{0.2/1.2} - 1\right] = 37.45$ kJ
>
> **2. Without it, the two cylinders act as one stage**
>
> $W_1 = \dfrac{1.2(98.6)(0.142)}{0.2}\left[(1103/98.6)^{0.2/1.2} - 1\right] = 41.62$ kJ
>
> **3. Increase**
>
> $(41.62 - 37.45)/37.45 = 11.1$ percent
>
> > [!success] Answer
> > About **11 percent** (choice C).

---

## 7. Self-checks

> [!question]- 1. Why does clearance reduce capacity but not the work per kilogram of air delivered?
> > [!success]- Answer
> > The air trapped in the clearance is compressed and then expands back, returning its work. Only the intake volume falls, through $\eta_v$.

> [!question]- 2. Why must $P_1$ and $P_2$ be absolute pressures in $\sqrt{P_1P_2}$?
> > [!success]- Answer
> > The equal-ratio condition holds for absolute pressures. Convert first, then subtract atmospheric pressure from the result (ALCO No. 11).

> [!question]- 3. Why does intercooling save work?
> > [!success]- Answer
> > The air is cooled back to $T_1$ between stages, so the second stage compresses a smaller volume through its pressure rise.

> [!question]- 4. What happens to the power if the intercooler water fails?
> > [!success]- Answer
> > The air enters stage 2 hot and the process behaves like a single stage; the power rises (about 11 percent in ALCO No. 35).

> [!question]- 5. A problem gives a displacement in m³/s and a piston speed in m/min. How do you find the bore?
> > [!success]- Answer
> > $LN = v_p/2$; then $V_D = \frac{\pi}{4}D^2(LN)$. Convert min to s consistently (ALCO No. 13).

> [!question]- 6. What is the difference between the capacity and the free air capacity?
> > [!success]- Answer
> > Capacity is at intake pressure and temperature; free air capacity is the same mass of air restated at atmospheric conditions: $P_FV_F/T_F = P_1V_1/T_1$.

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. Displacement, speed, bore and stroke**
- **Spot it:** "bore and stroke", "rpm", "piston displacement", "piston speed".
- **3-Minute Steps:** 1) $V_D = \frac{\pi}{4}D^2LN$ with $N$ in rev/s for m³/s. 2) Double acting: multiply by 2. 3) Piston speed $2LN$. 4) If "bore = stroke" is stated, $L = D$.
- **Traps & conventions:** single acting unless stated; ft³/min versus m³/hr; cylinders in stages are separate displacements (ALCO No. 23).
- **Sanity check:** a 355 by 381 mm cylinder at 300 rpm sweeps 0.1885 m³/s.

**Pattern 2. Volumetric efficiency, capacity, clearance**
- **Spot it:** "clearance", "volumetric efficiency", "volume of air at suction", "capacity".
- **3-Minute Steps:** 1) $\eta_v = 1 + c - c(P_2/P_1)^{1/n}$. 2) $V_1 = \eta_vV_D$. 3) For clearance from a measured $V_1$: $c = (1 - \eta_v)/[(P_2/P_1)^{1/n} - 1]$. 4) Add valve pressure drop only when the statement gives it.
- **Traps & conventions:** $n$ = 1.4 for the expansion unless told; use percent or fraction consistently.
- **Sanity check:** $\eta_v$ is below 1 and falls as the ratio rises.

**Pattern 3. Compressor power and free air**
- **Spot it:** "compressor power", "kW", "free air capacity".
- **3-Minute Steps:** 1) $W = \frac{nP_1V_1}{n-1}[(P_2/P_1)^{(n-1)/n} - 1]$ with $V_1$ the intake rate. 2) Free air: $P_FV_F/T_F = P_1V_1/T_1$. 3) Isothermal: $P_1V_1\ln(P_2/P_1)$.
- **Traps & conventions:** $V_1$ is the actual intake ($\eta_vV_D$), not the displacement; absolute temperatures.
- **Sanity check:** isothermal work is less than polytropic, which is less than isentropic.

**Pattern 4. Staging and intercooling**
- **Spot it:** "two-stage", "intercooler pressure", "power saved", "heat in the intercooler".
- **3-Minute Steps:** 1) $P_x = \sqrt{P_1P_2}$ (absolute). 2) $W = \frac{2nP_1V_1}{n-1}[(P_x/P_1)^{(n-1)/n} - 1]$. 3) Saving: single-stage minus two-stage. 4) $T_x = T_1(P_x/P_1)^{(n-1)/n}$ and $Q = mc_p(T_x - T_1)$. 5) $s$ stages: $r = (P_f/P_1)^{1/s}$.
- **Traps & conventions:** gage to absolute; psi to kPa (101.325/14.7); $c_p = 1.0$ in the book.
- **Sanity check:** the saving is a modest fraction of the single-stage power (13 percent in ALCO Nos. 5 and 26).

**Pattern 5. Efficiency and heat balance**
- **Spot it:** "adiabatic efficiency", "isothermal efficiency", "motor", "heat loss".
- **3-Minute Steps:** 1) Isentropic or isothermal work from Pattern 3. 2) Divide by the input power (motor kW or brake kW). 3) Heat loss = input power minus the air work.
- **Traps & conventions:** hp to kW with 0.746; mechanical efficiency enters the brake power.
- **Sanity check:** efficiencies are below 100 percent; isothermal efficiency is below adiabatic.

## Appendix A. Formula sheet

| Quantity | Formula |
|---|---|
| Displacement, single acting | $V_D = \frac{\pi}{4}D^2LN$ |
| Displacement, double acting | $V_D = 2\cdot\frac{\pi}{4}D^2LN$ (rod neglected) |
| Piston speed | $v_p = 2LN$ |
| Clearance | $c = V_c/V_D$ |
| Volumetric efficiency | $\eta_v = V_1/V_D = 1 + c - c(P_2/P_1)^{1/n}$ |
| Free air | $P_FV_F/T_F = P_1V_1/T_1$ |
| Polytropic work | $\frac{nP_1V_1}{n-1}[(P_2/P_1)^{(n-1)/n} - 1]$ |
| Isothermal work | $P_1V_1\ln(P_2/P_1)$ |
| Mean effective pressure | $P_m = W/V_D$ |
| Two-stage work | $\frac{2nP_1V_1}{n-1}[(P_x/P_1)^{(n-1)/n} - 1]$, $P_x = \sqrt{P_1P_2}$ |
| Three stages | $P_x = \sqrt[3]{P_1^2P_6}$, $P_y = \sqrt[3]{P_1P_6^2}$ |
| $s$ stages | $r = (P_f/P_1)^{1/s}$, $W = \frac{snP_1V_1}{n-1}[r^{(n-1)/n} - 1]$ |
| Intercooler heat | $Q = mc_p(T_x - T_1)$, $T_x = T_1(P_x/P_1)^{(n-1)/n}$ |
| Exponent from temperatures | $\frac{n-1}{n} = \ln(T_2/T_1)/\ln(P_2/P_1)$ |
| Efficiencies | $e_c = W/\text{BP}$; $\eta_{ad} = W_s/W_{in}$; $\eta_{iso} = W_{iso}/W_{in}$ |

## Appendix B. Board traps

1. **Single or double acting:** unstated means single acting; piston-speed items (ALCO No. 13) use $V_D = \frac{\pi}{4}D^2LN$ with the stroke count in $v_p = 2LN$.
2. **Absolute pressure** in $\sqrt{P_1P_2}$; the answer may be asked in gage (ALCO No. 11).
3. **Exponent for expansion** equals the compression exponent unless stated (ALCO Nos. 19, 20, 21, 24).
4. **Valve pressure drop:** only the problems that state it (ALCO Nos. 19, 32) lower $P_1$ and raise $P_2$.
5. **Free air reference:** the book uses 100 kPa and 20 °C in No. 6 and No. 20, but 101.325 kPa and 21.11 °C (70 °F) in No. 24, and a standard density of 1.2 kg/m³ in No. 14. Foreign books use 101.325 kPa and 15 °C. Read the problem's own surrounding state.
6. **$c_p$ and $k$:** the book uses $c_p$ = 1.0 kJ/kg·K and $k$ = 1.4, against 1.005 and a temperature-variable $k$ in Cengel; differences show in the third digit.
7. **Intercooler heat:** $T_x$ is the first-stage exit temperature; the book assumes air leaves the intercooler at $T_1$.
8. **Jacket heat (ALCO No. 34):** the book adds the jacket water heat (0.076 kW) to the polytropic work to get 26.163 kW. The polytropic work already contains the heat removed through the walls, so the compressor power is arguably the polytropic work, 26.09 kW; the choice list follows the book.
9. **No. 27** calls 0.85 the "volumetric efficiency on an isothermal basis" and divides isothermal work by 0.85 × 0.90; read it as an isothermal efficiency.
10. **No. 36** (isentropic work, 100 to 413 kPa, 16 °C) gives -145 kJ/kg, which matches none of the printed choices; the book says so itself *(p. 275)*.
11. **Units in choices:** No. 24 prints m³/hr where the result is m³/min (5.0); No. 22 asks for bore and stroke with bore = stroke.
12. **Brayton cycle:** intercooling lowers the compressor work, so net work rises, but the heat added rises too.

## Appendix C. Source index

Capote and Mandawe, *Industrial Plant Engineering*, Chapter 2. Printed page numbers are the book's own (II-n); the PDF is two pages per sheet.

| Printed page | Book content | Pack section |
|---|---|---|
| II-1 | Compressor definition, types, air compressor uses | 1 |
| II-2 to II-3 | Single-stage reciprocating compressor: P-V diagram, displacement, volumetric efficiency, capacity | 2 |
| II-3 to II-4 | Compressor work, efficiencies, piston speed, indicated power | 3, 4 |
| II-5 | Double-acting displacement; two-stage compressor | 2, 5 |
| II-6 to II-7 | Intercooler pressure and heat; three-stage and multistage formulas | 5 |

ALCO Air Compressor chapter (printed pages; the PDF sheets 131 to 141 carry two printed pages each).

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

[^ex4]: The book rounds $\eta_v$ to 0.913 and prints 619.75 m³/h; unrounded the value is 620.06 m³/h. Both round to the same choice.
[^ex25]: The book prints 8.956 kW for the second stage and an efficiency of 77.41 percent. With $n$ = 1.2824 the second-stage work is 9.02 kW, and the efficiency is 77.7 percent (77.6 percent with $n$ rounded to 1.28), which is the printed choice A, 77.60 percent.
