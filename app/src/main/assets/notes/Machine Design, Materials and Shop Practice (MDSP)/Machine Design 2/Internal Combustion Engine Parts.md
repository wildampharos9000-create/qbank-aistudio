---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Machine Design 2
topic: "Levers, crankshafts & engine parts"
subtopic:
  - Levers, crankshafts & engine parts
concepts:
  - principal parts of an I.C. engine
  - dry and wet cylinder liners
  - cylinder wall thickness, bore and length, flange and studs
  - cylinder head thickness
  - piston head thickness by strength and by heat flow
  - piston rings, barrel, skirt and gudgeon pin
  - connecting rod, I-section, Rankine buckling
  - whipping stress, big end and small end bearings, cap bolts, cap thickness
  - centre crankshaft at dead centre and at maximum twisting moment
  - side (overhung) crankshaft
  - valve port, valve disc thickness, stem and lift
  - rocker arm, fulcrum pin, roller pin, tappet
  - valve spring load
sources:
  - "Khurmi and Gupta, A Textbook of Machine Design, Ch. 32 Internal Combustion Engine Parts, pp. 1125-1214"
status: unread
board-subject: MD
tags:
  - machine-design-2
  - reading-pack
  - engine-parts
  - crankshaft
semester: 4th Year - 2nd Semester
needs:
  - "[[Shaft Design]]"
  - "[[Gas Power Cycles]]"
  - "[[Sliding Contact Bearings]]"
---
# Internal Combustion Engine Parts

> [!abstract] Overview
> - **Section 1** identifies the principal engine parts and designs the cylinder wall, liner, bore, length, flange studs and cylinder head (Worked Example 1).
> - **Section 2** designs the trunk piston: crown thickness by strength and heat flow, compression and oil rings, barrel, skirt and gudgeon pin (Worked Example 2).
> - **Section 3** designs the connecting rod: gas and inertia forces, Rankine buckling of the standard I-section, small-end and big-end bearings, cap bolts, cap thickness and transverse whipping stress (Worked Example 3).
> - **Section 4** designs both the centre crankshaft (Worked Example 4) and the side or overhung crankshaft (Worked Example 5) at dead centre and at maximum twisting moment.
> - **Section 5** designs the poppet valve gear: port diameter, valve disc thickness, stem, lift (Worked Example 6), exhaust rocker arm, pins, tappet screw and helical valve spring (Worked Examples 7 and 8).

**Sources.** Khurmi and Gupta, *A Textbook of Machine Design*, Chapter 32, cited as *(Khurmi Ch. 32, p. n)* using the book's printed page numbers. Example numbers match the book's own numbering.

**How to read this pack.** Each engine component is governed by one primary failure mechanism. The cylinder follows the thin-wall pressure vessel equation plus a reboring allowance. The piston head takes the larger of a flat-plate strength thickness and a radial heat-conduction thickness. The connecting rod is a compression strut sized by Rankine's formula, then checked separately for high-speed whipping. The crankshaft is analyzed at two crank positions: pure bending at dead centre, followed by combined bending and torsion at the angle of maximum torque. The exhaust rocker arm carries gas back pressure, spring force and inertia force together, with every pin sized first by bearing pressure.

**Assumed background.** Reciprocating engine nomenclature, indicated mean effective pressure $p_m$, indicated power $IP$, mechanical efficiency $\eta_m$ and two-stroke versus four-stroke cycle rates come from [[Gas Power Cycles]]. Combined bending and torsion ($T_e = \sqrt{M^2 + T^2}$) comes from [[Shaft Design]]. Projected-area bearing pressure ($p = W/(l\,d)$) and hydrodynamic oil films come from [[Sliding Contact Bearings]]. Thin-walled hoop stress comes from [[Pressure Vessels]], first-class lever statics from [[Levers]], thread core diameter ($d_c = 0.84d$) from [[Screws and Fasteners]], and helical spring stress with the Wahl factor $K$ from [[Mechanical Springs]].

## 1. Engine parts and the cylinder

An internal combustion engine burns fuel directly inside a closed metal barrel, trapping gas at pressures up to several megapascals and temperatures above 1500 °C while a sliding piston converts that pressure into work. The cylinder sits stationary in the engine block, enclosed at the top by a bolted cylinder head and surrounded on the outside by cooling fins or a water jacket. Four physical failure modes limit the cylinder: longitudinal splitting from hoop tension, abrasive bore wear from thousands of ring reversals per minute, thermal cracking in the head, or combustion-gas blow-by past a loosened head gasket.

> [!info] Principal parts and engine types
> The principal parts of an internal combustion engine are the **cylinder and liner**, the **piston with rings and piston (gudgeon) pin**, the **connecting rod** with small-end and big-end bearings, the **crank, crankshaft and crankpin**, and the **valve gear**.
>
> A **four-stroke** engine completes one power cycle in two crank revolutions ($n = N/2$ power strokes per minute); a **two-stroke** engine completes one power cycle in every crank revolution ($n = N$). Petrol (spark-ignition) engines mix air and fuel before compression, whereas diesel (compression-ignition) engines compress air alone to about 600 to 1000 °C and inject fuel near top dead centre.
>
> *(Khurmi Ch. 32, pp. 1125-1126)*

> [!tip] Quick fact
> Four-stroke engines fire once every two revolutions ($n = N/2$), and their camshaft runs at half crankshaft speed ($N_{\text{cam}} = N/2$). Two-stroke engines fire once every revolution ($n = N$).

Cylinders are cast from close-grained grey cast iron or cast steel because cast iron machines cleanly, damps vibration and carries graphite flakes that aid boundary lubrication during cold starts. Small single-cylinder engines use external fins for air cooling, whereas multi-cylinder and stationary engines cast a **water jacket** around the barrel. Because reboring a worn integral block eventually weakens the wall, medium and large engines fit a replaceable **cylinder liner** *(Khurmi Ch. 32, pp. 1126-1127)*.

![[15.14-01-dry-wet-liner.webp|440]]
*Fig. 32.2. (a) Dry liner pressed inside the cylinder barrel; (b) wet liner contacting cooling water directly with elastomer sealing rings at the bottom. (Khurmi Ch. 32, p. 1127)*

> [!info] Cylinder liners
> - **Dry liner:** pressed into a finished cylinder barrel with no direct contact with the cooling water. It needs no water-tight seals at the bottom, and its wall thickness is kept thin ($0.03D$ to $0.035D$).
> - **Wet liner:** forms the entire cylinder wall so its outer surface contacts the cooling water directly. It cools the bore more evenly and is easier to replace, but it requires precision flange seating at the top and rubber sealing rings at the bottom to stop coolant leaking into the crankcase.
> - **Materials:** close-grained (pearlitic) cast iron, nickel cast iron, nickel-chromium cast iron, or nickel-chromium cast steel with molybdenum. The inner bore surface is heat-treated hard for wear resistance.
>
> *(Khurmi Ch. 32, p. 1127)*

### 1.1 Cylinder wall thickness, bore and length

Peak combustion pressure pushes radially outward on the cylinder wall, creating circumferential (hoop) tension $\sigma_c = pD/(2t)$ and longitudinal tension $\sigma_l = pD/(4t)$ just as in [[Pressure Vessels]]. Piston side thrust bends the wall slightly, but that stress is small and neglected. Since the bore wears oval over years of service and must be rebored oversize without falling below safe wall thickness, the thin-cylinder formula adds a **reboring allowance** $C$ that grows with bore diameter $D$.

> [!info] Cylinder wall thickness
> $$t = \frac{pD}{2\sigma_c} + C \qquad \sigma_c = 35 \text{ to } 100 \text{ MPa}$$
>
> **Table 32.1. Reboring allowance $C$ for IC engine cylinders**
>
> | Bore $D$ (mm) | 75 | 100 | 150 | 200 | 250 | 300 | 350 | 400 | 450 | 500 |
> |---|---|---|---|---|---|---|---|---|---|---|
> | Allowance $C$ (mm) | 1.5 | 2.4 | 4.0 | 6.3 | 8.0 | 9.5 | 11.0 | 12.5 | 12.5 | 12.5 |
>
> Empirical proportions *(Khurmi Ch. 32, pp. 1128-1129)*:
> - Cylinder wall thickness: $t = 0.045D + 1.6\text{ mm}$
> - Dry liner thickness: $0.03D$ to $0.035D$
> - Water jacket outer wall thickness: $0.032D + 1.6\text{ mm}$ (or $t/3$ for large cylinders and $3t/4$ for small cylinders)
> - Water space width: $0.08D + 6.5\text{ mm}$
>
> *(Khurmi Ch. 32, pp. 1128-1129)*

To find the bore $D$ and stroke $l$ from rated brake power $BP$ and speed $N$, convert $BP$ to indicated power $IP = BP/\eta_m$ and equate it to the work rate of the indicated mean effective pressure $p_m$ acting over the piston area $A = \frac{\pi}{4}D^2$ through stroke $l$ (see [[Gas Power Cycles]]). The cylinder barrel itself must be longer than the stroke so the piston skirt stays guided at bottom dead centre and clearance remains at the top; standard practice adds **15% clearance** to the stroke.

> [!info] Bore and cylinder length
> $$IP = \frac{p_m\,l\,A\,n}{60} \ \text{(W)} \qquad A = \frac{\pi}{4}D^2,\quad l \text{ in m},\quad n = N \text{ (two-stroke) or } \frac{N}{2} \text{ (four-stroke)}$$
>
> - Stroke-to-bore ratio: $l = 1.25D$ to $2D$.
> - Total cylinder length: $L = 1.15\,l$ (allows clearance at both ends).
> - Peak gas pressure (when not given): $p = 9\,p_m$ to $10\,p_m$.
>
> *(Khurmi Ch. 32, p. 1129)*

### 1.2 Cylinder head, flange and studs

The cylinder head caps the combustion chamber and resists the full upward gas force $\frac{\pi}{4}D^2p$ like a flat circular plate clamped around its perimeter. Studs screwed into the cylinder flange hold the head tight against a gasket. If the studs are spaced too far apart, the head lifts slightly between adjacent studs and blows the gasket; if spaced too closely, a wrench cannot fit around the nuts and the flange weakens.

![[15.14-11-cylinder-head-studs.webp|500]]
*Cylinder cross-section and stud pitch circle showing wall thickness $t$, head thickness $t_h$, flange thickness $t_f$, total cylinder length $L = 1.15\,l$ and leak-proof stud pitch range. (Drawn from Khurmi Ch. 32, pp. 1128-1130)*

> [!info] Cylinder head, flange and studs
> **Cylinder head thickness** (flat circular plate):
>
> $$t_h = D\sqrt{\frac{C\,p}{\sigma_c}} \qquad C = 0.1,\quad \sigma_c = 30 \text{ to } 50 \text{ MPa}$$
>
> **Flange and studs:** Flange thickness $t_f = 1.2t$ to $1.4t$. Equating upward gas load to total stud tensile capacity gives:
>
> $$\frac{\pi}{4}D^2p = n_s\frac{\pi}{4}d_c^2\,\sigma_t$$
>
> - Number of studs: $n_s = 0.01D + 4$ to $0.02D + 4$ ($D$ in mm).
> - Allowable stud tensile stress: $\sigma_t = 35$ to $70\text{ MPa}$ (low values account for tightening preload and thermal shock).
> - Core-to-nominal diameter relation (from [[Screws and Fasteners]]): $d_c = 0.84d$, so $d = d_c/0.84$.
> - Nominal stud diameter $d$ lies between $0.75t_f$ and $t_f$, and is generally not below **16 mm** (smaller engines may use 14 mm when space restricts flange width).
> - Stud pitch circle diameter: $D_p = D + 3d$; edge distance $d + 6\text{ mm}$ to $1.5d$.
> - Leak-proof circumferential pitch $p_s = \pi D_p/n_s$ must satisfy **$19\sqrt{d} \le p_s \le 28.5\sqrt{d}$** (all dimensions in mm).
>
> *(Khurmi Ch. 32, pp. 1129-1130)*

> [!tip] Quick fact
> Cylinder length is always $L = 1.15\,l$. Head thickness uses $C = 0.1$ in $t_h = D\sqrt{Cp/\sigma_c}$. Stud pitch on the pitch circle $D_p = D + 3d$ must stay between $19\sqrt{d}$ and $28.5\sqrt{d}$ mm to keep the gasket leak-proof.

> [!example] Worked Example 1. Bore, length, head and studs (Khurmi Example 32.1)
> A four-stroke diesel engine develops brake power $BP = 5\text{ kW}$ at $1200\text{ r.p.m.}$, with indicated mean effective pressure $p_m = 0.35\text{ N/mm}^2$ and mechanical efficiency $\eta_m = 80\%$. Determine the cylinder bore and length, cylinder head thickness and stud size. Take stroke $l = 1.5D$, maximum gas pressure $p = 9p_m$, allowable head stress $\sigma_c = 42\text{ MPa}$ and allowable stud tensile stress $\sigma_t = 65\text{ MPa}$. *(Khurmi Ch. 32, pp. 1130-1132)*
>
> **Basis.** Four-stroke cycle ($n = N/2$), $d_c = 0.84d$, head constant $C = 0.1$, cylinder length $L = 1.15\,l$.
>
> **1. Indicated power, bore and length**
>
> $$IP = \frac{BP}{\eta_m} = \frac{5000\text{ W}}{0.80} = 6250\text{ W}$$
>
> $$n = \frac{N}{2} = \frac{1200}{2} = 600\text{ power strokes/min}$$
>
> Substituting $l = 1.5D/1000\text{ m}$ and $A = \frac{\pi}{4}D^2\text{ mm}^2$ into $IP = p_m\,l\,A\,n/60$:
>
> $$6250 = \frac{0.35\text{ N/mm}^2 \times (1.5D/1000)\text{ m} \times \frac{\pi}{4}D^2\text{ mm}^2 \times 600}{60} = 4.123\times 10^{-3}\,D^3$$
>
> $$D^3 = \frac{6250}{4.123\times 10^{-3}} = 1.516\times 10^6\text{ mm}^3 \implies D = 114.9 \rightarrow \mathbf{115\text{ mm}}$$
>
> $$l = 1.5 \times 115 = 172.5\text{ mm}$$
>
> $$L = 1.15 \times 172.5 = 198.4 \rightarrow \mathbf{200\text{ mm}}$$
>
> **2. Cylinder head thickness**
>
> $$p = 9\,p_m = 9 \times 0.35 = 3.15\text{ N/mm}^2$$
>
> $$t_h = D\sqrt{\frac{C\,p}{\sigma_c}} = 115\sqrt{\frac{0.1 \times 3.15}{42}} = 9.96 \rightarrow \mathbf{10\text{ mm}}$$
>
> **3. Stud size and pitch check**
>
> $$\text{Gas load} = \frac{\pi}{4}D^2p = \frac{\pi}{4}(115\text{ mm})^2(3.15\text{ N/mm}^2) = 32\,719\text{ N} \text{ (book prints } 32\,702\text{ N)}$$
>
> Number of studs lies between $0.01(115) + 4 = 5.15$ and $0.02(115) + 4 = 6.30$; adopt $n_s = \mathbf{6}$.
>
> $$32\,702 = 6 \times \frac{\pi}{4}(0.84d)^2 \times 65 = 216.1\,d^2 \implies d = 12.30 \rightarrow \mathbf{14\text{ mm}}$$
>
> $$D_p = D + 3d = 115 + 3(14) = 157\text{ mm}$$
>
> $$p_s = \frac{\pi D_p}{n_s} = \frac{\pi(157)}{6} = 82.2\text{ mm}$$
>
> Leak-proof limits: $19\sqrt{14} = 71.1\text{ mm}$ and $28.5\sqrt{14} = 106.6\text{ mm}$. Since $71.1 \le 82.2 \le 106.6$, the pitch is satisfactory.
>
> > [!success] Answer
> > Bore $D = 115\text{ mm}$, cylinder length $L = 200\text{ mm}$, cylinder head thickness $t_h = 10\text{ mm}$, six 14 mm studs on a 157 mm pitch circle.

## 2. Piston

The piston is a hollow, closed-top cylindrical cup (a **trunk piston**) that slides back and forth inside the cylinder bore, directly facing the burning gas on its top crown while transferring force down through a horizontal **gudgeon pin** to the connecting rod. It performs three jobs at once: it seals high-pressure gas with split spring rings, conducts combustion heat outward to the cooled cylinder wall, and guides the small end of the connecting rod against lateral side thrust. Pistons fail by crown cracking from bending or overheating, ring blow-by, scuffing or seizure if clearance is too small, or loud **piston slap** when cold if clearance is too large.

![[15.14-02-piston.webp|440]]
*Fig. 32.3. Trunk piston nomenclature: head thickness $t_H$, top land $b_1$, ring lands $b_2$, ring section, barrel thickness $t_3$, open-end thickness $t_4$, skirt length $L$ and piston pin diameter $d_0$. (Khurmi Ch. 32, p. 1132)*

### 2.1 Piston materials

Material choice balances reciprocating mass, heat rejection and thermal expansion. Cast iron runs well at low piston speeds (below 6 m/s) because it matches the thermal expansion of a cast-iron cylinder and keeps its strength when hot. High-speed engines switch to aluminium alloy to slash reciprocating inertia forces, even though aluminium expands much more and loses strength above 325 °C.

> [!info] Piston materials: cast iron versus aluminium alloy
> Compared with cast iron, aluminium alloy:
> - expands about **2.5 times** as much, so it needs larger cold clearance (too little clearance causes seizure when hot; too much causes **piston slap** when cold);
> - conducts heat about **4 times** better ($k = 174.75$ versus $46.6\text{ W/m}\cdot{}^\circ\text{C}$), keeping the centre-to-edge temperature drop small;
> - is about **3 times lighter** ($\rho = 2700$ versus $7200\text{ kg/m}^3$) and lowers inertia forces, though it loses roughly 50% of its strength above 325 °C.
>
> Full-load crown temperatures: cast iron centre 425 to 450 °C, edge 200 to 225 °C; aluminium centre 260 to 290 °C, edge 185 to 215 °C.
>
> *(Khurmi Ch. 32, pp. 1133-1134)*

> [!tip] Quick fact
> Cast iron pistons are limited to piston speeds below **6 m/s**. For heat-flow sizing, take $T_C - T_E = 220\ ^\circ\text{C}$ for cast iron ($k = 46.6\text{ W/m}\cdot{}^\circ\text{C}$) and $T_C - T_E = 75\ ^\circ\text{C}$ for aluminium ($k = 174.75\text{ W/m}\cdot{}^\circ\text{C}$).

### 2.2 Piston head (crown) thickness

A piston crown faces two independent threats: peak gas pressure trying to dish it downward like a clamped circular plate, and steady heat flux trying to overheat its centre. A thin crown passes less heat radially to the cool skirt wall and overheats at the centre, while a thicker crown provides a wider radial conduction path. Because both failure modes must be prevented simultaneously, **compute $t_H$ by strength and by heat flow, then adopt the larger value**.

> [!info] Piston head thickness (two checks, adopt the larger)
> **1. By strength** (Grashoff's formula for a flat circular plate fixed at the edge):
>
> $$t_H = \sqrt{\frac{3pD^2}{16\,\sigma_t}}$$
>
> Allowable tensile stress $\sigma_t$: 35 to 40 MPa (grey cast iron), 50 to 90 MPa (nickel cast iron or aluminium alloy), 60 to 100 MPa (forged steel).
>
> **2. By heat dissipation:**
>
> $$t_H = \frac{H}{12.56\,k\,(T_C - T_E)} \qquad H = C \times HCV \times m \times BP$$
>
> - $H$ = heat conducted through the crown (W); $C = 0.05$ (fraction of fuel heat absorbed by the piston).
> - $HCV$ = higher calorific value of fuel: $45\times 10^3\text{ kJ/kg}$ (diesel) or $47\times 10^3\text{ kJ/kg}$ (petrol), converted to J/kg (or $H$ in kW then multiplied by 1000 for W).
> - $m$ = specific fuel consumption in **kg per BP per second** (divide kg/BP·h by 3600).
> - $k$ = thermal conductivity: 46.6 (cast iron), 51.25 (steel), 174.75 (aluminium) $\text{W/m}\cdot{}^\circ\text{C}$.
> - $T_C - T_E$ = centre-to-edge temperature difference: 220 °C (cast iron), 75 °C (aluminium).
>
> **Ribs and cup:** If $t_H > 6\text{ mm}$, cast 4 to 6 radial **ribs** under the crown (rib thickness $t_H/3$ to $t_H/2$) to stiffen the head and carry heat down to the pin bosses. If $l/D \le 1.5$, a spherical cup of radius $0.7D$ is cut into the top face to shape the combustion chamber.
>
> *(Khurmi Ch. 32, pp. 1134-1135)*

### 2.3 Piston rings, barrel, skirt and gudgeon pin

Piston rings are split spring rings of grey or alloy cast iron that press radially outward against the cylinder wall with a light uniform pressure $p_w$. **Compression rings** (3 to 7 at the top) seal combustion gas and conduct most of the crown's heat into the cooled liner; **oil control rings** below scrape excess lubricating oil back to the sump. The ring groove is cut deeper than the ring's radial thickness ($b = t_1 + 0.4\text{ mm}$) so the piston barrel, not the fragile ring, absorbs the side thrust against the cylinder wall.

> [!info] Piston rings
> | Quantity | Formula or range |
> |---|---|
> | Radial thickness $t_1$ | $t_1 = D\sqrt{3p_w/\sigma_t}$; $p_w = 0.025$ to $0.042\text{ N/mm}^2$, $\sigma_t = 85$ to $110\text{ MPa}$ |
> | Axial thickness $t_2$ | $t_2 = 0.7t_1$ to $t_1$; minimum $t_2 = D/(10\,n_R)$ |
> | Top land width $b_1$ | $b_1 = t_H$ to $1.2t_H$ |
> | Other ring lands $b_2$ | $b_2 = 0.75t_2$ to $t_2$ |
> | Free end gap $G_1$ | $3.5t_1$ to $4t_1$ |
> | Installed gap in cylinder $G_2$ | $0.002D$ to $0.004D$ |
>
> *(Khurmi Ch. 32, pp. 1135-1136)*

Below the rings sits the **piston skirt**, which serves as a crosshead guide carrying the lateral side thrust $R$ caused by the inclination of the connecting rod. Standard design takes maximum side thrust as **one-tenth of the peak gas load** ($R = P/10$) and spreads it over the projected skirt area $D\,l$.

> [!info] Barrel, skirt and total piston length
> - **Barrel wall at ring section:** $t_3 = 0.03D + b + 4.5\text{ mm}$, where groove depth $b = t_1 + 0.4\text{ mm}$ (so $t_3 = 0.03D + t_1 + 4.9\text{ mm}$).
> - **Wall at open end:** $t_4 = 0.25t_3$ to $0.35t_3$.
> - **Skirt length $l$:** $R = 0.1P = 0.1\left(\frac{\pi}{4}D^2p\right) = p_b\,D\,l$, with allowable bearing pressure $p_b = 0.25\text{ N/mm}^2$ (low-speed engines) to $0.5\text{ N/mm}^2$ (high-speed engines). In practice $l = 0.65D$ to $0.8D$.
> - **Total piston length:** $L = l + (\text{length of ring section}) + b_1$, usually $D$ to $1.5D$.
>
> *(Khurmi Ch. 32, pp. 1136-1138)*

The **piston (gudgeon) pin** links the piston bosses to the connecting-rod small end. It is made **hollow** ($d_i = 0.6d_0$) from case-hardened alloy steel (UTS 710 to 910 MPa) to cut reciprocating mass while losing very little bending stiffness, since the removed core material sits near the neutral axis. Its centre is placed $0.02D$ to $0.04D$ above the skirt centre to balance tipping moments during the power stroke.

> [!info] Piston (gudgeon) pin
> - **Mountings:** **full-floating** (free to turn in both the piston bosses and the rod small end, retained by circlips) or **semi-floating** (clamped in either the bosses or the small end). Boss mean diameter is $1.4d_0$ (cast iron) or $1.5d_0$ (aluminium).
> - **Bearing check** (sizes $d_0$): The bore length is split roughly equally between the two bosses and the connecting-rod small-end bush, so bush length $l_1 = 0.45D$:
>
> $$\frac{\pi}{4}D^2p = p_{b1}\,d_0\,l_1 \qquad p_{b1} = 25\text{ N/mm}^2 \text{ (bronze bush)}$$
>
> - **Bending check:** Treating the pin as a beam supported at the boss centres under a distributed load over $l_1$ reduces to $M = \dfrac{P\,D}{8}$ (used directly in Khurmi Example 32.2). Check $\sigma_b = M/Z$ with $Z = \dfrac{\pi}{32}\dfrac{d_0^4 - d_i^4}{d_0}$ against allowable $\sigma_b = 84\text{ MPa}$ (case-hardened carbon steel) or $140\text{ MPa}$ (heat-treated alloy steel).
>
> *(Khurmi Ch. 32, pp. 1138-1140)*

> [!tip] Quick fact
> Piston side thrust is taken as $R = P/10$. Gudgeon pin bush length is $l_1 = 0.45D$, inside diameter is $d_i = 0.6d_0$, and maximum bending moment is $M = PD/8$.

> [!example] Worked Example 2. Cast iron piston (Khurmi Example 32.2)
> Design a cast-iron piston for a single-acting four-stroke engine with bore $D = 100\text{ mm}$, stroke $l = 125\text{ mm}$, maximum gas pressure $p = 5\text{ N/mm}^2$, indicated mean effective pressure $p_m = 0.75\text{ N/mm}^2$, mechanical efficiency $\eta_m = 80\%$, fuel consumption $0.15\text{ kg/BP}\cdot\text{h}$, $HCV = 42\,000\text{ kJ/kg}$ and speed $N = 2000\text{ r.p.m.}$ *(Khurmi Ch. 32, pp. 1140-1143)*
>
> **Basis.** Grey cast iron: $\sigma_t = 38\text{ MPa}$ (crown), $k = 46.6\text{ W/m}\cdot{}^\circ\text{C}$, $T_C - T_E = 220\ ^\circ\text{C}$, $C = 0.05$. Four rings (3 compression, 1 oil) with $p_w = 0.035\text{ N/mm}^2$ and $\sigma_t = 90\text{ MPa}$. Skirt $p_b = 0.45\text{ N/mm}^2$; pin bush $p_{b1} = 25\text{ N/mm}^2$, heat-treated alloy steel pin ($\sigma_b = 140\text{ MPa}$).
>
> **1. Piston head thickness**
>
> By strength:
>
> $$t_H = \sqrt{\frac{3pD^2}{16\,\sigma_t}} = \sqrt{\frac{3(5)(100)^2}{16(38)}} = 15.71 \rightarrow 16\text{ mm}$$
>
> By heat flow: $n = 2000/2 = 1000\text{ min}^{-1}$, $A = \frac{\pi}{4}(100)^2 = 7854\text{ mm}^2$ (book uses $7855\text{ mm}^2$).
>
> $$IP = \frac{0.75 \times 0.125 \times 7855 \times 1000}{60} = 12\,273\text{ W} = 12.27\text{ kW}$$
>
> $$BP = 0.80 \times 12.27 = 9.82\text{ kW} \text{ (book uses } 9.8\text{ kW)}$$
>
> $$H = 0.05 \times 42\,000\text{ kJ/kg} \times \frac{0.15}{3600}\text{ kg/kW}\cdot\text{s} \times 9.8\text{ kW} = 0.858\text{ kW} \approx 860\text{ W}$$
>
> $$t_H = \frac{860}{12.56 \times 46.6 \times 220} = 0.00668\text{ m} = 6.7\text{ mm}$$
>
> Adopt the larger value: **$t_H = 16\text{ mm}$**. Since $t_H > 6\text{ mm}$, provide 4 ribs of thickness $7\text{ mm}$ (between $16/3$ and $16/2$). Since $l/D = 1.25 \le 1.5$, cut a spherical cup of radius $0.7(100) = 70\text{ mm}$.
>
> **2. Piston rings**
>
> $$t_1 = D\sqrt{\frac{3p_w}{\sigma_t}} = 100\sqrt{\frac{3(0.035)}{90}} = 3.42 \rightarrow \mathbf{3.4\text{ mm}}$$
>
> $t_2 = 0.7(3.4)$ to $3.4 = 2.4$ to $3.4\text{ mm}$; take **$3\text{ mm}$**. Minimum check: $D/(10\,n_R) = 100/(10 \times 4) = 2.5\text{ mm} < 3\text{ mm}$, satisfactory.
>
> Top land $b_1 = 16$ to $19.2\text{ mm}$, take **18 mm**. Other lands $b_2 = 0.75(3)$ to $3 = 2.25$ to $3\text{ mm}$, take **2.5 mm** (book carries 3 mm in total length). Free gap $G_1 = 12.8\text{ mm}$; installed gap $G_2 = 0.3\text{ mm}$.
>
> **3. Barrel**
>
> $$b = t_1 + 0.4 = 3.4 + 0.4 = 3.8\text{ mm}$$
>
> $$t_3 = 0.03(100) + 3.8 + 4.5 = \mathbf{11.3\text{ mm}}$$
>
> Open-end wall $t_4 = 0.25(11.3)$ to $0.35(11.3) = 2.8$ to $3.9\text{ mm}$; take **3.4 mm**.
>
> **4. Skirt and total length**
>
> $$P = \frac{\pi}{4}(100)^2(5) = 39\,270\text{ N} \text{ (book prints } 39\,275\text{ N)};\qquad R = 0.1P = 3928\text{ N}$$
>
> $$3928 = 0.45 \times 100 \times l \implies l = 87.3 \rightarrow \mathbf{90\text{ mm}}$$
>
> $$L = 90 + (4 \times 3 + 3 \times 3) + 18 = 129 \rightarrow \mathbf{130\text{ mm}}$$
>
> **5. Piston pin**
>
> $$l_1 = 0.45D = 45\text{ mm};\qquad 39\,275 = 25 \times d_0 \times 45 \implies d_0 = 34.9 \rightarrow \mathbf{35\text{ mm}}$$
>
> $$d_i = 0.6d_0 = 0.6(35) = \mathbf{21\text{ mm}}$$
>
> $$M = \frac{P\,D}{8} = \frac{39\,275 \times 100}{8} = 491\times 10^3\text{ N}\cdot\text{mm}$$
>
> $$Z = \frac{\pi}{32}\frac{35^4 - 21^4}{35} = 3664\text{ mm}^3 \implies \sigma_b = \frac{491\times 10^3}{3664} = 134\text{ MPa} < 140\text{ MPa, safe.}$$
>
> > [!success] Answer
> > Head thickness $t_H = 16\text{ mm}$ (strength governs), 4 ribs of 7 mm, ring $t_1 = 3.4\text{ mm}$ and $t_2 = 3\text{ mm}$, barrel $t_3 = 11.3\text{ mm}$, skirt $l = 90\text{ mm}$, total piston length $L = 130\text{ mm}$, hollow pin $d_0 = 35\text{ mm}$ and $d_i = 21\text{ mm}$.

## 3. Connecting rod

The connecting rod is a drop-forged steel link bridging the reciprocating piston pin at its **small end** to the rotating crankpin at its split **big end**. During the power stroke it slams downward under heavy axial compression from combustion gas; at top dead centre on the exhaust stroke it pulls upward in tension as it decelerates the piston; and throughout every revolution its own shank whips sideways as the big end swings in a circle. Consequently, a connecting rod can fail by column buckling under peak gas compression, transverse whipping fatigue at high speed, tensile fracture of the big-end cap bolts at TDC exhaust, or bearing seizure at either pin.

![[15.14-03-connecting-rod.webp|460]]
*Fig. 32.9. Connecting rod assembly: tapered I-section shank ($B = 4t$, $H = 5t$, depth $H_1$ at big end and $H_2$ at small end), phosphor-bronze bush at the small end, and split big end with two cap bolts. (Khurmi Ch. 32, p. 1144)*

> [!info] Form, length ratio and material
> The rod consists of a tapered shank, a solid small-end eye fitted with a **phosphor-bronze bush**, and a split big end held by **two cap bolts**. Cross-sections may be circular (slow engines), rectangular, tubular, or **I-section (high-speed engines)**, which puts material away from the neutral axis for high buckling stiffness at low weight.
>
> - **Length-to-crank-radius ratio:** $l/r = 4$ to $5$. Making the rod shorter increases angularity $\phi$, piston side thrust and liner wear; making it longer increases overall engine height and reciprocating mass.
> - **Big-end shells:** steel, brass or bronze shells lined with about 0.75 mm of white metal (babbit); thin **shims** (about 0.04 mm) between the cap and rod permit wear take-up.
> - **Materials:** drop-forged mild carbon steel (0.35 to 0.45% C, UTS 650 to 750 MPa) or alloy steel (UTS about 1050 MPa for automotive and aero engines).
> - **Lubrication:** big end is splash or pressure lubricated; small end receives oil by splash through chamfered holes or a drilled oil passage along the shank.
>
> *(Khurmi Ch. 32, pp. 1143-1145)*

### 3.1 Forces on the connecting rod and whipping

Four forces act on a connecting rod: (1) axial gas load combined with reciprocating inertia, (2) transverse inertia of the rod's own mass (**whipping**), (3) piston-ring friction (small, neglected), and (4) pin friction. While the big end moves in a circle of radius $r$ at angular speed $\omega$ while the small end moves along a straight line, the transverse acceleration of the rod varies linearly from zero at the small end to $\omega^2 r$ at the big end. Treating the rod as a simply supported beam under that triangular inertia load yields the maximum whipping bending moment.

> [!info] Axial and transverse (whipping) forces
> **1. Axial gas and reciprocating inertia forces:**
>
> $$F_L = \frac{\pi}{4}D^2p \qquad F_I = m_R\omega^2 r\left(\cos\theta + \frac{\cos 2\theta}{n}\right),\quad n = \frac{l}{r}$$
>
> Net piston force $F_P = F_L \mp F_I$ (minus moving from TDC to BDC, plus on the return); axial rod force $F_C = F_P/\cos\phi$.
>
> **2. Transverse whipping inertia of the rod itself** (uniform rod of total mass $m = m_1 l$):
>
> $$F_{I,\text{rod}} = \frac{1}{2}m\omega^2 r \quad\text{acting at } \frac{2}{3}l;\qquad M_{\max} = \frac{m\,\omega^2 r\,l}{9\sqrt{3}}\quad\text{at } x = \frac{l}{\sqrt{3}}$$
>
> Because $M_{\max}$ is proportional to $\omega^2$, whipping stress grows with the **square of engine speed** and matters most in high-speed engines.
>
> **Separation of peaks:** Peak axial gas force occurs near TDC ($\theta \approx 0^\circ$), whereas peak whipping moment occurs near **65° to 70°** past TDC when cylinder pressure has already fallen sharply. Therefore, **size the shank for peak gas load $F_C = F_L$ (neglecting inertia), then check whipping stress separately**.
>
> *(Khurmi Ch. 32, pp. 1145-1150)*

### 3.2 Rankine buckling and the standard I-section

Because compressive gas thrust far exceeds tensile inertia load, the connecting rod is designed as a **strut** using **Rankine's formula**. Look closely at the two planes in which the rod can buckle:

- **About the X-X axis (buckling in the plane of motion):** Both the piston pin and crankpin are free to turn in this plane, so the rod behaves as a column with **both ends hinged** (equivalent length $L = l$).
- **About the Y-Y axis (buckling perpendicular to the plane of motion):** The long cylindrical pin bearings clamp the rod ends against tilting sideways, so the rod behaves as a column with **both ends fixed** (equivalent length $L = l/2$).

For equal buckling resistance about both axes, $(L/k_{xx})^2 = (L/k_{yy})^2$, which means $(l/k_{xx})^2 = ((l/2)/k_{yy})^2$, so $k_{xx}^2 = 4k_{yy}^2$ and **$I_{xx} = 4I_{yy}$**. If $I_{xx} > 4I_{yy}$, the rod buckles about Y-Y; if $I_{xx} < 4I_{yy}$, it buckles about X-X. In practice, designers keep **$I_{xx} = 3$ to $3.5\,I_{yy}$** and size the rod for buckling about X-X, which automatically leaves the Y-Y plane safe and gives a slightly wider, more stable flange.

![[15.14-12-rod-buckling-whipping.webp|520]]
*Buckling end conditions of a connecting rod about X-X (hinged, $L = l$) versus Y-Y (fixed, $L = l/2$), and the triangular transverse whipping inertia load with peak bending moment $M_{\max}$ at $x = l/\sqrt{3}$. (Drawn from Khurmi Ch. 32, pp. 1147-1152)*

> [!info] Rankine buckling formula
> $$W_B = \frac{\sigma_c\,A}{1 + a\left(\dfrac{L}{k_{xx}}\right)^2} \qquad W_B = F_L \times FS \quad (FS = 5 \text{ to } 6)$$
>
> Rankine constant $a$: $\dfrac{1}{7500}$ (mild steel), $\dfrac{1}{9000}$ (wrought iron), $\dfrac{1}{1600}$ (cast iron).
>
> *(Khurmi Ch. 32, pp. 1151-1152)*

![[15.14-04-i-section.webp|360]]
*Fig. 32.13. Standard connecting-rod I-section: flange and web thickness $t$, width $B = 4t$, depth $H = 5t$; (b) filleted corners for drop-forging dies. (Khurmi Ch. 32, p. 1152)*

> [!info] Standard I-section proportions
> With uniform flange and web thickness $t$, width $B = 4t$ and mid-length depth $H = 5t$:
>
> $$A = 11t^2 \qquad I_{xx} = \frac{419}{12}t^4 \qquad I_{yy} = \frac{131}{12}t^4 \qquad \frac{I_{xx}}{I_{yy}} = 3.20 \qquad k_{xx} = \sqrt{\frac{I_{xx}}{A}} = 1.78t$$
>
> The ratio $I_{xx}/I_{yy} = 3.20$ sits right inside the 3 to 3.5 target window. Width $B$ stays constant along the shank, while depth tapers to match the triangular whipping moment: **$H_1 = 1.1H$ to $1.25H$ at the big end** and **$H_2 = 0.75H$ to $0.9H$ at the small end**.
>
> *(Khurmi Ch. 32, pp. 1152-1153)*

> [!tip] Quick fact
> Board exam favorites on connecting rods: designed as a **strut** by **Rankine's formula**; most suitable section is an **I-section** ($B = 4t$, $H = 5t$, $A = 11t^2$, $k_{xx} = 1.78t$); hinged about X-X ($L = l$) and fixed about Y-Y ($L = l/2$); equal strength requires $I_{xx} = 4I_{yy}$, practical design uses $I_{xx} = 3$ to $3.5\,I_{yy}$.

### 3.3 Bearings, big-end cap bolts and cap thickness

Both end bearings are sized by projected-area bearing pressure (from [[Sliding Contact Bearings]]) using the peak gas load $F_L$. By contrast, the **big-end cap bolts** never carry combustion compression because the rod pushes directly onto the crankpin during firing. Their worst tensile pull occurs at **TDC on the exhaust stroke** ($\theta = 0^\circ$), when there is no gas pressure pushing down on the piston and the cap must yank the reciprocating mass $m_R$ back downward.

> [!info] Bearings, cap bolts and big-end cap
> **End bearings** (sized for $F_L$, inertia neglected):
> - **Crankpin (big end):** $F_L = d_c\,l_c\,p_{bc}$, with $p_{bc} = 7$ to $12.5\text{ N/mm}^2$ and $l_c = 1.25d_c$ to $1.5d_c$.
> - **Piston pin (small end):** $F_L = d_p\,l_p\,p_{bp}$, with phosphor-bronze bush about 3 mm thick, $p_{bp} = 10.5$ to $15\text{ N/mm}^2$ and $l_p = 1.5d_p$ to $2d_p$.
>
> **Big-end cap bolts** (tensile inertia load at TDC exhaust, $\theta = 0^\circ$, $n_b = 2$ bolts, $FS = 6$):
>
> $$F_I = m_R\,\omega^2 r\left(1 + \frac{r}{l}\right) = n_b\frac{\pi}{4}d_{cb}^2\,\sigma_t \qquad d_b = \frac{d_{cb}}{0.84}$$
>
> **Big-end cap thickness:** Modeled as a beam freely supported at the bolt centres (span $x$) with load intermediate between uniform and central ($M_C = F_I x/6$):
>
> $$x = d_c + 2(\text{liner } 3\text{ mm}) + d_b + (\text{clearance } 3\text{ mm}) \qquad M_C = \frac{F_I\,x}{6} \qquad \sigma_b = \frac{6M_C}{b_c\,t_c^2}$$
>
> where cap width $b_c = l_c$. Finally, verify that the whipping stress $\sigma = M_{\max}/Z_{xx}$ stays well below the allowable bending stress.
>
> *(Khurmi Ch. 32, pp. 1153-1155)*

> [!example] Worked Example 3. I-section connecting rod (Khurmi Example 32.3)
> Design a connecting rod for a petrol engine running at $1800\text{ r.p.m.}$ with peak gas pressure $p = 3.15\text{ N/mm}^2$, piston diameter $D = 100\text{ mm}$, reciprocating mass $m_R = 2.25\text{ kg}$, rod length $l = 380\text{ mm}$, stroke $190\text{ mm}$ ($r = 95\text{ mm}$) and $FS = 6$. Big end: $l_c/d_c = 1.3$ at $p_{bc} = 10\text{ N/mm}^2$. Small end: $l_p/d_p = 2$ at $p_{bp} = 15\text{ N/mm}^2$. Steel density $\rho = 8000\text{ kg/m}^3$, allowable bolt tensile stress $60\text{ MPa}$, allowable cap bending stress $80\text{ MPa}$, Rankine $\sigma_c = 320\text{ MPa}$ and $a = 1/7500$. *(Khurmi Ch. 32, pp. 1155-1160)*
>
> **Basis.** Standard I-section ($B = 4t$, $H = 5t$, $A = 11t^2$, $k_{xx} = 1.78t$); X-X buckling ($L = l = 380\text{ mm}$); $n_b = 2$ cap bolts with $d_{cb} = 0.84d_b$.
>
> **1. I-section shank**
>
> $$F_L = \frac{\pi}{4}(100\text{ mm})^2(3.15\text{ N/mm}^2) = 24\,740\text{ N}$$
>
> $$W_B = F_L \times FS = 24\,740 \times 6 = 148\,440\text{ N}$$
>
> $$148\,440 = \frac{320 \times 11t^2}{1 + \dfrac{1}{7500}\left(\dfrac{380}{1.78t}\right)^2} \implies t^4 - 42.17t^2 - 256.3 = 0$$
>
> Solving the quadratic in $t^2$ gives $t^2 = 47.57$, so $t = 6.90 \rightarrow \mathbf{7\text{ mm}}$.
>
> Mid-section: $B = 4(7) = \mathbf{28\text{ mm}}$, $H = 5(7) = \mathbf{35\text{ mm}}$.
> Big-end depth: $H_1 = 1.2H = \mathbf{42\text{ mm}}$. Small-end depth: $H_2 = 0.85H \approx \mathbf{30\text{ mm}}$.
>
> **2. Big-end and small-end bearings**
>
> Big end: $F_L = d_c(1.3d_c)(10) = 13d_c^2 = 24\,740 \implies d_c = 43.62 \rightarrow \mathbf{44\text{ mm}}$; $l_c = 1.3(44) = 57.2 \rightarrow \mathbf{58\text{ mm}}$.
>
> Small end: $F_L = d_p(2d_p)(15) = 30d_p^2 = 24\,740 \implies d_p = 28.72 \rightarrow \mathbf{29\text{ mm}}$; $l_p = 2(29) = \mathbf{58\text{ mm}}$.
>
> **3. Big-end cap bolts**
>
> $$\omega = \frac{2\pi(1800)}{60} = 188.5\text{ rad/s}$$
>
> $$F_I = 2.25\text{ kg} \times (188.5\text{ rad/s})^2(0.095\text{ m})\left(1 + \frac{0.095}{0.38}\right) = 9493\text{ N} \text{ (book uses } 9490\text{ N)}$$
>
> $$9490 = 2 \times \frac{\pi}{4}d_{cb}^2 \times 60 = 94.25\,d_{cb}^2 \implies d_{cb} = 10.03\text{ mm}$$
>
> $$d_b = \frac{10.03}{0.84} = 11.95 \rightarrow \mathbf{12\text{ mm}}$$
>
> **4. Big-end cap thickness**
>
> $$x = 44 + 2(3) + 12 + 3 = 65\text{ mm}$$
>
> $$M_C = \frac{9490 \times 65}{6} = 102\,810\text{ N}\cdot\text{mm};\qquad Z_C = \frac{58\,t_c^2}{6} = 9.67\,t_c^2$$
>
> $$80 = \frac{102\,810}{9.67\,t_c^2} \implies t_c = \mathbf{11.5\text{ mm}}$$
>
> **5. Whipping stress check**
>
> $$m = A\,l\,\rho = 11(0.007\text{ m})^2(0.38\text{ m})(8000\text{ kg/m}^3) = 1.64\text{ kg}$$
>
> $$M_{\max} = \frac{m\omega^2 r\,l}{9\sqrt{3}} = \frac{1.64(188.5)^2(0.095)(0.38)}{9\sqrt{3}} = 134.8\text{ N}\cdot\text{m}$$
>
> $$Z_{xx} = \frac{I_{xx}}{H/2} = \frac{(419/12)t^4}{2.5t} = 13.97t^3 = 13.97(7)^3 = 4792\text{ mm}^3$$
>
> $$\sigma = \frac{134\,800\text{ N}\cdot\text{mm}}{4792\text{ mm}^3} = 28.1\text{ MPa} < 80\text{ MPa, safe.}$$ [^ex323]
>
> > [!success] Answer
> > I-section $t = 7\text{ mm}$ ($B = 28\text{ mm}$, $H = 35\text{ mm}$, $H_1 = 42\text{ mm}$, $H_2 = 30\text{ mm}$); crankpin $44 \times 58\text{ mm}$; piston pin $29 \times 58\text{ mm}$; two 12 mm cap bolts; cap thickness $t_c = 11.5\text{ mm}$; whipping stress $28.1\text{ MPa}$ (safe).

## 4. Crankshaft

The crankshaft is the main rotating machine shaft at the bottom of the engine that accepts linear thrust from the connecting rod at the offset **crankpin**, channels it through two flat **crank webs (cheeks)** into the **main journals**, and delivers smooth rotary torque to the flywheel and driven load. With the crankpin offset by the crank radius $r$ from the main bearing axis, every firing stroke twists the shaft while simultaneously bending the crankpin and webs like a cranked beam. Crankshafts fail mainly by **fatigue cracking** at the sharp transition fillets between the crankpin, webs and main journals.

![[15.14-05-centre-crankshaft-dead-centre.webp|440]]
*Fig. 32.16. Centre crankshaft at dead centre: three main bearings (1, 2, 3), gas load $F_P$ producing horizontal reactions $H_1$ and $H_2$, flywheel weight $W$ producing vertical reactions $V_2$ and $V_3$, and belt pull $T_1 + T_2$ producing horizontal reactions $H_2'$ and $H_3'$. (Khurmi Ch. 32, p. 1163)*

> [!info] Crankshaft types, materials and allowable stresses
> - **Centre crankshaft:** crank sits between two main bearings (with a third outboard bearing for the flywheel). **Single-throw** engines have one crank; **multi-throw** engines have two or more.
> - **Side (overhung) crankshaft:** crank sits cantilevered at one end with only two main bearings; used in medium and large horizontal stationary engines.
> - **Materials:** carbon steels 40C8, 55C8, 60C4 (industrial); manganese steels 20Mn2, 27Mn2, 37Mn2 (transport); nickel-chromium steels 35Ni1Cr60, 40Ni2Cr1Mo28 (aero). Usually drop-forged (sometimes cast), with crankpin journals case-carburised, nitrided or induction-hardened for wear resistance.
> - **Fatigue basis:** loads reverse every revolution, so design is based on the **endurance limit with a factor of safety of 3 to 4**.
>
> **Table 32.2. Allowable stresses for crankshafts**
>
> | Material | Allowable bending stress $\sigma_b$ (MPa) | Allowable shear stress $\tau$ (MPa) |
> |---|---|---|
> | Chrome-nickel steel | 130 to 175 | 72.5 to 97 |
> | Carbon steel and cast steel | 56 to 75 | 31 to 42 |
> | Alloy cast iron | 35 to 47 | 35 to 47 |
>
> *(Khurmi Ch. 32, pp. 1160-1162)*

Because gas pressure peaks at top dead centre (when the lever arm for torque is zero) and drops as the crank swings outward (when the lever arm for torque grows), no single crank angle produces both maximum bending and maximum torsion at the same instant. Every crankshaft design therefore checks **two critical crank positions** and keeps the **larger diameter** at each section *(Khurmi Ch. 32, p. 1162)*:

1. **Position 1 (Dead centre):** Maximum gas pressure acts straight along the crank web. Twisting moment is zero; bending moment on the crankpin and webs is maximum.
2. **Position 2 (Maximum twisting moment):** Crank is at **25° to 30°** past TDC for petrol engines, or **30° to 40°** past TDC for diesel engines. Pressure has dropped to a lower value $p'$, but the tangential force creates maximum torque combined with bending, sized using the equivalent twisting moment $T_e = \sqrt{M^2 + T^2}$ from [[Shaft Design]].

> [!tip] Quick fact
> Always check a crankshaft at **two positions**: (1) dead centre (pure bending, full peak pressure $p$) and (2) maximum twisting moment at 25°–30° (petrol) or 30°–40° (diesel) using the reduced pressure $p'$. Base the allowable stresses on the **endurance limit with FS = 3 to 4**.

### 4.1 Centre crankshaft at dead centre

At dead centre, the gas load $F_P = \frac{\pi}{4}D^2p$ acts purely in the horizontal (or cylinder-axis) plane between bearings 1 and 2 (span $b = b_1 + b_2$), while the flywheel weight $W$ (vertical) and belt pull $T_1 + T_2$ (horizontal) act between bearings 2 and 3 (span $c = c_1 + c_2$). Treating each span as a simply supported beam gives the bearing reactions:

$$H_1 = \frac{F_P\,b_2}{b},\quad H_2 = \frac{F_P\,b_1}{b};\qquad V_2 = \frac{W\,c_2}{c},\quad V_3 = \frac{W\,c_1}{c};\qquad H_2' = \frac{(T_1 + T_2)c_2}{c},\quad H_3' = \frac{(T_1 + T_2)c_1}{c}$$

> [!info] Centre crankshaft design equations at dead centre
> - **Crankpin:** $M_C = H_1 b_2 = \dfrac{\pi}{32}d_c^3\sigma_b$ gives $d_c$; bearing length $l_c = \dfrac{F_P}{d_c\,p_b}$.
> - **Left crank web (eccentric compression + bending):** Empirical web thickness $t = 0.4d_s$ to $0.6d_s = 0.22D$ to $0.32D = 0.65d_c + 6.35\text{ mm}$; web width $w = 1.125d_c + 12.7\text{ mm}$.
>
> $$M = H_1\left(b_2 - \frac{l_c}{2} - \frac{t}{2}\right),\qquad Z = \frac{wt^2}{6},\qquad \sigma_{\text{total}} = \frac{M}{Z} + \frac{H_1}{wt} \le \sigma_b$$
>
> The right-hand web is made identical to the left for dynamic balance.
> - **Shaft under the flywheel:** Vertical bending $M_W = V_3 c_1$ and horizontal bending $M_T = H_3' c_1$ act at right angles, so $M_S = \sqrt{M_W^2 + M_T^2} = \dfrac{\pi}{32}d_s^3\sigma_b$.
>
> *(Khurmi Ch. 32, pp. 1162-1166)*

### 4.2 Centre crankshaft at maximum twisting moment

When the crank rotates through angle $\theta$ past TDC, the connecting rod inclines by angle $\phi$ given by $\sin\phi = \dfrac{\sin\theta}{l/r}$. The thrust along the connecting rod $F_Q = F_P/\cos\phi$ resolves at the crankpin into a **tangential component $F_T$** that twists the shaft and a **radial component $F_R$** that bends the crankpin and pushes directly along the web.

![[15.14-06-crank-max-twisting-moment.webp|440]]
*Fig. 32.17. (a) Centre crankshaft at the angle of maximum twisting moment; (b) resolution of connecting-rod thrust $F_Q$ into tangential force $F_T$ and radial force $F_R$. (Khurmi Ch. 32, p. 1166)*

> [!info] Centre crankshaft equations at maximum twisting moment
> With cylinder pressure $p'$ at crank angle $\theta$, $F_P = \frac{\pi}{4}D^2p'$ and $\sin\phi = \sin\theta/(l/r)$:
>
> $$F_Q = \frac{F_P}{\cos\phi} \qquad F_T = F_Q\sin(\theta + \phi) \qquad F_R = F_Q\cos(\theta + \phi)$$
>
> Bearing reactions on span $b$: $H_{T1} = F_T b_2/b$, $H_{R1} = F_R b_2/b$, $H_{T2} = F_T b_1/b$, $H_{R2} = F_R b_1/b$, with resultant $R_1 = \sqrt{H_{T1}^2 + H_{R1}^2}$.
>
> - **Crankpin:** $M_C = H_{R1}b_2$, $T_C = H_{T1}r$, $T_e = \sqrt{M_C^2 + T_C^2} = \dfrac{\pi}{16}d_c^3\tau$.
> - **Shaft under the flywheel:** $M_S = R_3 c_1$, $T_S = F_T r$, $T_e = \sqrt{M_S^2 + T_S^2} = \dfrac{\pi}{16}d_s^3\tau$.
> - **Shaft at the right crank-web junction:** $M_{S1} = R_1\left(b_2 + \dfrac{l_c}{2} + \dfrac{t}{2}\right) - F_Q\left(\dfrac{l_c}{2} + \dfrac{t}{2}\right)$, $T_{S1} = F_T r$, then size $d_{s1}$ from $T_e = \sqrt{M_{S1}^2 + T_{S1}^2} = \dfrac{\pi}{16}d_{s1}^3\tau$.
> - **Right-hand web:** Combines radial bending $\sigma_{bR}$ from $M_R = H_{R2}(b_1 - l_c/2 - t/2)$ ($Z = wt^2/6$), tangential bending $\sigma_{bT}$ from $M_T = F_T(r - d_{s1}/2)$ ($Z = tw^2/6$), direct compression $\sigma_d = F_R/(2wt)$, and rectangular-section torsion $\tau = 4.5T/(wt^2)$ with $T = H_{T2}(b_1 - l_c/2)$. Total compressive stress $\sigma_c = \sigma_{bR} + \sigma_{bT} + \sigma_d$; principal stress $\sigma_{\max} = \frac{1}{2}\sigma_c + \frac{1}{2}\sqrt{\sigma_c^2 + 4\tau^2}$.
> - **Main bearing 2** (most heavily loaded): $R_2 = \dfrac{F_P}{2} + \dfrac{T_1 + T_2}{2} + \dfrac{W}{2}$; bearing pressure $R_2/(l_2 d_s)$ must stay within **5 to 8 N/mm²**.
>
> Keep the **larger diameter** between dead centre and maximum twisting moment for every section.
>
> *(Khurmi Ch. 32, pp. 1166-1171)*

> [!example] Worked Example 4. Plain carbon steel centre crankshaft (Khurmi Example 32.4)
> Design a plain carbon steel centre crankshaft for a single-cylinder four-stroke engine: bore $D = 400\text{ mm}$, stroke $600\text{ mm}$ ($r = 300\text{ mm}$), $N = 200\text{ r.p.m.}$, $p_m = 0.5\text{ N/mm}^2$, peak pressure $p = 2.5\text{ N/mm}^2$, flywheel weight $W = 50\text{ kN}$, total belt pull $T_1 + T_2 = 6.5\text{ kN}$, $l/r = 5$. At $\theta = 35^\circ$ from TDC the gas pressure is $p' = 1\text{ N/mm}^2$ and twisting moment is maximum. *(Khurmi Ch. 32, pp. 1175-1183)*
>
> **Basis.** Bearing spans $b = 2D = 800\text{ mm}$ ($b_1 = b_2 = 400\text{ mm}$) and $c = 800\text{ mm}$ ($c_1 = c_2 = 400\text{ mm}$). Carbon steel allowables: crankpin $\sigma_b = 75\text{ MPa}$, $\tau = 35\text{ MPa}$, $p_b = 10\text{ N/mm}^2$; flywheel shaft $\sigma_b = 42\text{ MPa}$, $\tau = 35\text{ MPa}$; junction shaft $\tau = 42\text{ MPa}$.
>
> **1. Crank at dead centre**
>
> $$F_P = \frac{\pi}{4}(400)^2(2.5) = 314.16\text{ kN} \implies H_1 = H_2 = \frac{314.2}{2} = 157.1\text{ kN}$$
>
> $$V_2 = V_3 = \frac{50}{2} = 25\text{ kN};\qquad H_2' = H_3' = \frac{6.5}{2} = 3.25\text{ kN}$$
>
> **Crankpin:**
>
> $$M_C = H_1 b_2 = 157.1 \times 400 = 62\,840\text{ kN}\cdot\text{mm} = \frac{\pi}{32}(75)d_c^3 \implies d_c = 204.35 \rightarrow \mathbf{205\text{ mm}}$$
>
> $$l_c = \frac{314\,200}{205 \times 10} = 153.3 \rightarrow \mathbf{155\text{ mm}}$$
>
> **Left crank web:**
>
> $$t = 0.65(205) + 6.35 = 139.6 \rightarrow \mathbf{140\text{ mm}};\qquad w = 1.125(205) + 12.7 = 243.3 \rightarrow \mathbf{245\text{ mm}}$$
>
> $$M = 157.1\left(400 - \frac{155}{2} - \frac{140}{2}\right) = 39\,668\text{ kN}\cdot\text{mm};\qquad Z = \frac{245(140)^2}{6} = 800.3\times 10^3\text{ mm}^3$$
>
> $$\sigma_b = \frac{39.668\times 10^6}{800.3\times 10^3} = 49.6\text{ MPa};\qquad \sigma_d = \frac{157\,100}{245 \times 140} = 4.58\text{ MPa}$$
>
> $$\sigma_{\text{total}} = 49.6 + 4.58 = \mathbf{54.2\text{ MPa}} < 75\text{ MPa, safe.}$$
>
> **Shaft under the flywheel:**
>
> $$M_W = 25 \times 400 = 10\times 10^6\text{ N}\cdot\text{mm};\qquad M_T = 3.25 \times 400 = 1.3\times 10^6\text{ N}\cdot\text{mm}$$
>
> $$M_S = \sqrt{10^2 + 1.3^2}\times 10^6 = 10.08\times 10^6\text{ N}\cdot\text{mm} = \frac{\pi}{32}(42)d_s^3 \implies d_s = 134.7 \rightarrow 135\text{ mm}$$
>
> **2. Crank at maximum twisting moment ($\theta = 35^\circ$, $p' = 1\text{ N/mm}^2$)**
>
> $$F_P = \frac{\pi}{4}(400)^2(1) = 125.66\text{ kN} \text{ (book uses } 125.68\text{ kN)}$$
>
> $$\sin\phi = \frac{\sin 35^\circ}{5} = 0.1147 \implies \phi = 6.58^\circ$$
>
> $$F_Q = \frac{125.68}{\cos 6.58^\circ} = 126.5\text{ kN};\qquad F_T = 126.5\sin 41.58^\circ = 84.0\text{ kN};\qquad F_R = 126.5\cos 41.58^\circ = 94.6\text{ kN}$$
>
> $$H_{T1} = H_{T2} = 42.0\text{ kN};\qquad H_{R1} = H_{R2} = 47.3\text{ kN}$$
>
> **Crankpin:** $M_C = 47.3 \times 400 = 18\,920\text{ kN}\cdot\text{mm}$; $T_C = 42.0 \times 300 = 12\,600\text{ kN}\cdot\text{mm}$; $T_e = \sqrt{18.92^2 + 12.60^2}\times 10^6 = 22.74\times 10^6\text{ N}\cdot\text{mm}$, which yields $d_c = 149\text{ mm} < 205\text{ mm}$. Keep **$d_c = 205\text{ mm}$**.
>
> **Shaft under the flywheel:** $T_S = 84.0 \times 300 = 25.2\times 10^6\text{ N}\cdot\text{mm}$; $T_e = \sqrt{10.08^2 + 25.2^2}\times 10^6 = 27.14\times 10^6\text{ N}\cdot\text{mm}$.
>
> Checking $d_s = 135\text{ mm}$ gives $\tau = 56.2\text{ MPa}$ (above the 31 to 42 MPa limit). Resizing at $\tau = 35\text{ MPa}$:
>
> $$27.14\times 10^6 = \frac{\pi}{16}(35)d_s^3 \implies d_s = 158.1 \rightarrow \mathbf{160\text{ mm}}$$
>
> **Shaft at right crank junction** ($\tau = 42\text{ MPa}$): $R_1 = \sqrt{42^2 + 47.3^2} = 63.3\text{ kN}$.
>
> $$M_{S1} = 63.3(400 + 77.5 + 70) - 126.5(77.5 + 70) = 16.0\times 10^6\text{ N}\cdot\text{mm}$$
>
> $$T_e = \sqrt{16.0^2 + 25.2^2}\times 10^6 = 29.85\times 10^6\text{ N}\cdot\text{mm} \implies d_{s1} = 153.5 \rightarrow \mathbf{155\text{ mm}}$$
>
> **Right web:** $\sigma_{bR} = 14.9\text{ MPa}$, $\sigma_{bT} = 13.35\text{ MPa}$, $\sigma_d = 1.38\text{ MPa}$, so $\sigma_c = 29.63\text{ MPa}$. Torsion $T = 42(400 - 77.5) = 13\,545\text{ kN}\cdot\text{mm}$, $\tau = 4.5T/(wt^2) = 12.7\text{ MPa}$, so $\sigma_{\max} = 14.8 + 19.5 = \mathbf{34.3\text{ MPa}}$, which is safe.
>
> **Bearing 2:** $R_2 = 314.2/2 + 50/2 + 6.5/2 = 185.35\text{ kN}$. With bearing length $365\text{ mm}$ and diameter $155\text{ mm}$, $p_b = 185\,350/(365 \times 155) = \mathbf{3.28\text{ N/mm}^2} < 5\text{ to } 8\text{ N/mm}^2$, safe.
>
> > [!success] Answer
> > Crankpin $205 \times 155\text{ mm}$; crank webs $140 \times 245\text{ mm}$; shaft under the flywheel $160\text{ mm}$; shaft at the crank junction $155\text{ mm}$; bearing 2 pressure $3.28\text{ N/mm}^2$. Maximum twisting moment sets the shaft diameters.

### 4.3 Side (overhung) crankshaft

In a side (overhung) crankshaft, the crankpin projects out past the front main bearing like a cantilever beam on a two-bearing shaft. With no outboard bearing supporting the crankpin, its bending moment acts at the web face with an effective lever arm of $0.75l_c$ (midway between a uniform load at $0.5l_c$ and a tip load at $1.0l_c$).

![[15.14-07-side-crankshaft.webp|440]]
*Fig. 32.18. Side (overhung) crankshaft at dead centre showing cantilever crankpin ($d_c$, $l_c$), web ($t$, $w$), main bearing 1 ($l_1$), overhang distance $a$ and main bearing span $b$. (Khurmi Ch. 32, p. 1170)*

> [!info] Side crankshaft equations at dead centre and maximum twisting moment
> **At dead centre:** Bearing reactions are $H_1 = F_P(a + b)/b$, $H_2 = F_P a/b$; flywheel reactions $V_1 = Wb_2/b$, $V_2 = Wb_1/b$; belt pull reactions $H_1'$, $H_2'$.
> - **Crankpin:** Size from $F_P = d_c l_c p_b$ ($p_b = 9.8$ to $12.6\text{ N/mm}^2$, $l_c = 0.6d_c$ to $1.5d_c$). Check cantilever bending $M = 0.75F_P l_c$ against $\sigma_b = M/(\frac{\pi}{32}d_c^3)$.
> - **Bearing 1:** $M = F_P(0.75l_c + t + 0.5l_1) = \dfrac{\pi}{32}d_1^3\sigma_b$, with $t = 0.45d_c$ to $0.75d_c$ and $l_1 = 1.5d_c$ to $2d_c$. Bearing 2 takes the same diameter.
> - **Crank web:** $M = F_P(0.75l_c + 0.5t)$, $Z = wt^2/6$, total stress $\sigma_T = M/Z + F_P/(wt)$.
> - **Shaft under the flywheel:** Horizontal $M_H = M_1 + M_2$ where $M_1 = F_P(a + b_2) - H_1 b_2$ and $M_2 = (T_1 + T_2)b_1 b_2/b$; vertical $M_V = Wb_1 b_2/b$; resultant $M_R = \sqrt{M_H^2 + M_V^2}$.
>
> **At maximum twisting moment** ($F_Q$, $F_T$, $F_R$ as in Section 4.2):
> - **Web at shaft junction:** $\sigma_{bT} = \dfrac{F_T(r - d_1/2)}{tw^2/6}$, $\sigma_{bR} = \dfrac{F_R(0.75l_c + 0.5t)}{wt^2/6}$, $\sigma_d = \dfrac{F_R}{wt}$, torsion $\tau = \dfrac{4.5F_T(0.75l_c + 0.5t)}{wt^2}$, then principal stress $\sigma_{\max} = \frac{1}{2}\sigma_c + \frac{1}{2}\sqrt{\sigma_c^2 + 4\tau^2}$.
> - **Shaft at crank junction:** $M = F_Q(0.75l_c + t)$, $T = F_T r$, $T_e = \sqrt{M^2 + T^2} = \dfrac{\pi}{16}d_{s1}^3\tau$.
> - **Shaft under the flywheel:** Combine $M_R$ with $T = F_T r$ via $T_e = \sqrt{M_R^2 + T^2}$.
>
> *(Khurmi Ch. 32, pp. 1170-1175)*

> [!example] Worked Example 5. Side crankshaft (Khurmi Example 32.5)
> Design a side crankshaft for a $250\text{ mm} \times 300\text{ mm}$ gas engine ($r = 150\text{ mm}$) with flywheel weight $W = 30\text{ kN}$, explosion pressure $p = 2.1\text{ N/mm}^2$, pressure at maximum torque $p' = 0.9\text{ N/mm}^2$ at $\theta = 35^\circ$ from inner dead centre, and $l = 4.5r$. *(Khurmi Ch. 32, pp. 1183-1189)*
>
> **Basis.** Crankpin $l_c = 0.8d_c$, $p_b = 10\text{ N/mm}^2$, $\sigma_b = 60\text{ MPa}$; web $t = 0.6d_c$, $l_1 = 1.7d_c$; flywheel width $250\text{ mm}$, bearings $200\text{ mm}$, clearance $20\text{ mm}$ giving $a = 239\text{ mm}$ and $b = 470\text{ mm}$.
>
> **1. Dead centre**
>
> $$F_P = \frac{\pi}{4}(250)^2(2.1) = 103.1\text{ kN} \text{ (book uses } 103\text{ kN)}$$
>
> **Crankpin:** $103\times 10^3 = d_c(0.8d_c)(10) = 8d_c^2 \implies d_c = 113.5 \rightarrow \mathbf{115\text{ mm}}$; $l_c = 0.8(115) = \mathbf{92\text{ mm}}$.
>
> $$M = 0.75(103\times 10^3)(92) = 7.107\times 10^6\text{ N}\cdot\text{mm};\qquad Z = \frac{\pi}{32}(115)^3 = 149.3\times 10^3\text{ mm}^3$$
>
> $$\sigma_b = \frac{7.107\times 10^6}{149.3\times 10^3} = 47.6\text{ MPa} < 60\text{ MPa, safe.}$$
>
> **Bearing 1:** $t = 0.6(115) = 69 \rightarrow \mathbf{70\text{ mm}}$; $l_1 = 1.7(115) = 195.5 \rightarrow \mathbf{200\text{ mm}}$.
>
> $$M = 103\times 10^3(0.75 \times 92 + 70 + 100) = 24.62\times 10^6\text{ N}\cdot\text{mm} = \frac{\pi}{32}(60)d_1^3 \implies d_1 = 161.1 \rightarrow 162\text{ mm}$$
>
> **Web:** $M = 103\times 10^3(69 + 35) = 10.71\times 10^6\text{ N}\cdot\text{mm}$.
>
> $$\sigma = \frac{6(10.71\times 10^6)}{w(70)^2} + \frac{103\times 10^3}{70w} = \frac{14.59\times 10^3}{w} = 60 \implies w = 243 \rightarrow \mathbf{245\text{ mm}}$$
>
> **Shaft under the flywheel:** $H_1 = 103(239 + 470)/470 = 155.4\text{ kN}$; $H_2 = 52.4\text{ kN}$; $M_1 = 12.3\times 10^6\text{ N}\cdot\text{mm}$; $M_V = Wb/4 = 3.525\times 10^6\text{ N}\cdot\text{mm}$; $M_R = 12.8\times 10^6\text{ N}\cdot\text{mm}$, which gives $d_s = 129\text{ mm}$. Since the flywheel shaft must be larger than bearing 1 for stiffness and shoulder seating, the book adopts **$d_s = 200\text{ mm}$**.
>
> **2. Maximum twisting moment ($\theta = 35^\circ$, $p' = 0.9\text{ N/mm}^2$)**
>
> $$F_P = \frac{\pi}{4}(250)^2(0.9) = 44\,180\text{ N} \text{ (book uses } 44\,200\text{ N)};\qquad \sin\phi = \frac{\sin 35^\circ}{4.5} \implies \phi = 7.32^\circ$$
>
> $$F_Q = \frac{44\,200}{\cos 7.32^\circ} = 44\,565\text{ N};\qquad F_T = 44\,565\sin 42.32^\circ = 30.0\text{ kN};\qquad F_R = 44\,565\cos 42.32^\circ = 33.0\text{ kN}$$
>
> **Web:** $\sigma_{bT} = 2.6\text{ MPa}$, $\sigma_{bR} = 17.1\text{ MPa}$, $\sigma_d = 1.9\text{ MPa}$, so $\sigma_c = 21.6\text{ MPa}$; $T = 3.12\times 10^6\text{ N}\cdot\text{mm}$, $\tau = 11.7\text{ MPa}$; $\sigma_{\max} = 10.8 + 15.9 = \mathbf{26.7\text{ MPa}} < 60\text{ MPa}$, safe.[^ex325]
>
> **Shaft at junction:** $M = 44\,565(69 + 70) = 6.2\times 10^6\text{ N}\cdot\text{mm}$; $T = 30\,000(150) = 4.5\times 10^6\text{ N}\cdot\text{mm}$; $T_e = 7.66\times 10^6\text{ N}\cdot\text{mm}$, which gives $\tau = \mathbf{6.7\text{ MPa}}$ (far below 30 to 40 MPa).
>
> **Shaft under the flywheel:** $M_R = 6.27\times 10^6\text{ N}\cdot\text{mm}$, $T_e = 7.72\times 10^6\text{ N}\cdot\text{mm}$ gives $109\text{ mm}$, well below the $200\text{ mm}$ shaft adopted.
>
> > [!success] Answer
> > Crankpin $115 \times 92\text{ mm}$; web $70 \times 245\text{ mm}$; bearing 1 diameter $162\text{ mm}$ (book carries $180\text{ mm}$ into the torque check); shaft under the flywheel $200\text{ mm}$. Dead centre sets the crankpin and web dimensions.

## 5. Valve gear

A four-stroke engine breathes through **poppet (mushroom) valves** seated in the cylinder head, opened at exact crank angles by a **camshaft** turning at half crankshaft speed and snapped shut by helical **valve springs**. Between the cam and the valve stem sits a **rocker arm**, which operates as a **first-class lever** (from [[Levers]]) pivoting on a central fulcrum pin to reverse the push-rod lift into a downward push on the valve stem. Valve trains fail by exhaust-valve head burning or warping in 700 °C exhaust gas, valve float when the return spring cannot keep up with cam acceleration at high speed, or wear on the rocker fulcrum and roller pins.

![[15.14-08-valve-gear.webp|440]]
*Fig. 32.20. Valve gear layouts: (a) vertical engine with camshaft, follower, push rod, rocker arm, valve and spring; (b) horizontal engine with the roller follower integrated into the rocker arm. (Khurmi Ch. 32, p. 1189)*

> [!info] Valve gear mechanism
> The cam lobe lifts the follower and push rod, the **rocker arm** pivots on its fulcrum pin to depress the valve stem and open the port, and the **valve spring** closes the valve once the cam returns to its base circle. A small cold tappet clearance ensures the valve seats tightly even after the hot stem expands. In engines with a head-level camshaft, the push rod is omitted and the roller follower mounts directly on the rocker arm.
>
> *(Khurmi Ch. 32, pp. 1189-1190)*

### 5.1 Poppet valve design

The valve port must be wide enough that gas velocity stays low enough for good volumetric efficiency; continuity equates the piston swept flow $a\,v$ to the port flow $a_p\,v_p$. Because intake charging relies on a modest suction vacuum whereas exhaust blowdown is pushed by high residual cylinder pressure, the **inlet port is made 20 to 40% larger** than the exhaust port. To seal cleanly without sticking, the seat angle in the head is ground $\frac{1}{2}^\circ$ to $1^\circ$ wider than the valve face angle, which produces an initial line contact that beds in during running.

![[15.14-09-poppet-valve.webp|440]]
*Fig. 32.21 and 32.22. Poppet valve anatomy (head, margin, face, seat, stem and spring-retainer groove) and conical valve seated at angle $\alpha$ in port diameter $d_p$. (Khurmi Ch. 32, p. 1191)*

> [!info] Poppet valve design equations
> Valve types include **poppet (mushroom)**, sleeve and rotary; the poppet valve is standard in modern IC engines. Face angle $\alpha$ is 30° to 45°. **Inlet valves** use nickel-chromium alloy steel; **exhaust valves** (exposed to hot corrosive gas) use **silchrome** (silicon-chromium) steel.
>
> | Quantity | Formula or range |
> |---|---|
> | **Port area and diameter** | $a_p v_p = a\,v$, where $a = \frac{\pi}{4}D^2$ and mean piston speed $v = 2LN/60$ |
> | **Valve disc thickness** | $t = k\,d_p\sqrt{p/\sigma_b}$; $k = 0.42$ (steel), $0.54$ (cast iron); $\sigma_b = 50$ to $60\text{ MPa}$ (carbon steel), $100$ to $120\text{ MPa}$ (alloy steel) |
> | **Maximum valve lift** | $h = \dfrac{d_p}{4\cos\alpha}$ (conical seat, $\alpha = 30^\circ$ to $45^\circ$); $h = d_p/4$ (flat valve) |
> | **Valve stem diameter** | $d_s = \dfrac{d_p}{8} + 6.35\text{ mm}$ to $\dfrac{d_p}{8} + 11\text{ mm}$ |
> | **Seat width and head dia.** | Seat width $w = 0.05d_p$ to $0.07d_p$ (45° seat); valve head diameter $d_v = d_p + 2w$ |
>
> **Table 32.3. Mean gas velocity $v_p$ through valve ports (m/s)**
>
> | Engine speed class | Inlet port | Exhaust port |
> |---|---|---|
> | Low speed | 33 to 40 | 40 to 50 |
> | High speed | 80 to 90 | 90 to 100 |
>
> *(Khurmi Ch. 32, pp. 1190-1192)*

> [!tip] Quick fact
> Engine valves are shut by the **valve spring**. Inlet ports are **20 to 40% larger** than exhaust ports. Exhaust valves use **silchrome steel**; inlet valves use nickel-chromium alloy steel.

> [!example] Worked Example 6. Conical poppet valve (Khurmi Example 32.6)
> Find the head thickness, stem diameter and maximum lift of a conical steel valve for a $d_p = 60\text{ mm}$ port with peak gas pressure $p = 4\text{ N/mm}^2$, allowable bending stress $\sigma_b = 46\text{ MPa}$ and seat angle $\alpha = 30^\circ$. *(Khurmi Ch. 32, p. 1192)*
>
> **Basis.** Steel valve constant $k = 0.42$; standard stem allowance $6.35\text{ mm}$.
>
> **1. Disc thickness**
>
> $$t = k\,d_p\sqrt{\frac{p}{\sigma_b}} = 0.42(60)\sqrt{\frac{4}{46}} = 7.43 \rightarrow \mathbf{7.5\text{ mm}}$$
>
> **2. Stem diameter**
>
> $$d_s = \frac{d_p}{8} + 6.35 = \frac{60}{8} + 6.35 = 13.85 \rightarrow \mathbf{14\text{ mm}}$$
>
> **3. Maximum lift**
>
> $$h = \frac{d_p}{4\cos\alpha} = \frac{60}{4\cos 30^\circ} = 17.32 \rightarrow \mathbf{17.4\text{ mm}}$$
>
> > [!success] Answer
> > Head thickness $t = 7.5\text{ mm}$, stem diameter $d_s = 14\text{ mm}$, maximum lift $h = 17.4\text{ mm}$.

### 5.2 Rocker arm, pins, tappet and valve spring

When the exhaust valve cracks open near the end of the power stroke, cylinder gas is still at roughly 0.35 to 0.4 N/mm² back pressure pushing the valve shut. The **exhaust rocker arm** must overcome three simultaneous loads: this gas back-pressure load $P$, the initial valve-spring preload $F_s$ (which holds the valve shut against intake suction), and the inertia force $F_a$ needed to accelerate the valve mass rapidly off its seat. Because the inlet valve opens against negligible gas pressure, **the exhaust rocker arm carries the heaviest load**, and the inlet rocker arm is simply made the same size for parts standardization.

![[15.14-10-rocker-arm.webp|440]]
*Fig. 32.24. Exhaust valve rocker arm (first-class lever) with I-section arm (Section A-A), fulcrum boss, forked roller end and tappet-screw end. (Khurmi Ch. 32, p. 1193)*

> [!info] Rocker arm, pins, tappet and valve spring
> Forged from cast iron, cast steel or malleable iron; **I-section** for high-speed engines, rectangular for low-speed engines. Lever ratio $a/b = 1$ (low/moderate speed) or $1/1.3$ (high speed).
>
> **Total exhaust valve force:**
>
> $$F_e = P + F_s + F_a \qquad P = \frac{\pi}{4}d_v^2 p_c,\quad F_s = \frac{\pi}{4}d_v^2 p_s,\quad F_a = m_v a$$
>
> When the valve weight $w = m_v g$ acts downward (opening direction), it assists suction seating and opposes lifting: $P = P_1 + w$, $F_s = \frac{\pi}{4}d_v^2 p_s - w$, and $F_a = m_v a + w$. For the inlet rocker, $F_i = F_s + F_a$.
>
> - **Fulcrum pin** (sized by bearing pressure, checked in double shear and bending): With equal arms ($F_c = F_e$) inclined at angle $\theta$, $R_F = \sqrt{F_e^2 + F_c^2 - 2F_e F_c \cos\theta}$. Size $d_1$ from $R_F = d_1 l_1 p_b$ with **$l_1/d_1 = 1.25$** and $p_b = 3.5$ to $6\text{ N/mm}^2$ (up to 10.5 with forced lubrication). Bush thickness 2 to 4 mm; boss outer diameter $D_1 = 2d_1$.
> - **Forked end and roller pin:** Size $d_2$ from $F_c = d_2 l_2 p_b$ with **$l_2/d_2 = 1.25$**. Each fork eye has thickness $l_2/2$ and outer diameter $D_2 = 2d_2$; roller diameter is at least 3 mm larger than $D_2$ with 1.5 mm side clearance. Check pin bending at the eye junction using $M = \dfrac{5}{24}F_c l_2$.
> - **Arm section:** Bending moment at the boss edge is $M = F_e \times (\text{arm length} - D_1/2) = \sigma_b Z$. The standard rocker I-section in Example 32.7 has flange width $2.5t$, web depth $4t$, total depth $6t$ and $Z = 12.33t^3$.
> - **Tappet screw:** Compression on core area $F_e = \frac{\pi}{4}d_c^2\sigma_c$ ($\sigma_c = 50\text{ MPa}$), nominal $d_n = d_c/0.84$; circular boss $D_3 = t_4 = 2d_n$.
> - **Valve spring** (from [[Mechanical Springs]]): Total spring load at full lift is $W = W_1 + W_2$, where initial load $W_1 = F_s$ and lift load $W_2 = h \times s$ ($s$ = spring stiffness). Size wire diameter $d$ using Wahl factor $K = \dfrac{4C - 1}{4C - 4} + \dfrac{0.615}{C}$ and $\tau = K\dfrac{8WC}{\pi d^2}$.
>
> *(Khurmi Ch. 32, pp. 1192-1195)*

> [!tip] Quick fact
> Board exam favorites on rocker arms: a rocker arm is a **first-class lever**; **I-section** is preferred for high-speed engines; fulcrum and roller pins use **$l/d = 1.25$** and are designed against **bearing, shearing and bending failure**.

> [!example] Worked Example 7. Exhaust valve rocker arm (Khurmi Example 32.7)
> Design an exhaust rocker arm and valve spring for a four-stroke engine running at $1500\text{ r.p.m.}$ crankshaft speed: valve head $d_v = 80\text{ mm}$, lift $h = 25\text{ mm}$, moving mass $m_v = 0.4\text{ kg}$, cam action $110^\circ$, exhaust back pressure $p_c = 0.4\text{ N/mm}^2$, suction pressure $p_s = 0.02\text{ N/mm}^2$, equal arms $180\text{ mm}$ inclined at $135^\circ$, simple harmonic valve motion. *(Khurmi Ch. 32, pp. 1195-1201)*
>
> **Basis.** Fulcrum pin $p_b = 5\text{ N/mm}^2$, roller pin $p_b = 7\text{ N/mm}^2$, $l/d = 1.25$, rocker I-section $\sigma_b = 70\text{ MPa}$ ($Z = 12.33t^3$), tappet $\sigma_c = 50\text{ MPa}$, spring $s = 10\text{ N/mm}$, $C = 8$, $\tau = 420\text{ MPa}$, $G = 84\,000\text{ MPa}$.
>
> **1. Valve loads and fulcrum reaction**
>
> $$P_1 = \frac{\pi}{4}(80)^2(0.4) = 2011\text{ N};\qquad w = 0.4 \times 9.8 = 3.92\text{ N};\qquad P = 2011 + 3.92 = 2014.92\text{ N}$$
>
> $$F_s = \frac{\pi}{4}(80)^2(0.02) - 3.92 = 100.53 - 3.92 = 96.6\text{ N}$$
>
> Camshaft speed $= 1500/2 = 750\text{ r.p.m.} = 4500^\circ/\text{s}$. Time for opening and closing $t = 110/4500 = 0.0244\text{ s}$ (book rounds to $0.024\text{ s}$). For SHM with amplitude $r = h/2 = 0.0125\text{ m}$:
>
> $$a = \left(\frac{2\pi}{t}\right)^2 r = \left(\frac{2\pi}{0.024}\right)^2(0.0125) = 857\text{ m/s}^2;\qquad F_a = 0.4(857) + 3.92 = 346.7\text{ N}$$
>
> $$F_e = 2014.92 + 96.6 + 346.7 = 2458 \rightarrow \mathbf{2460\text{ N}} = F_c$$
>
> $$R_F = \sqrt{2(2460)^2(1 - \cos 135^\circ)} = \mathbf{4545\text{ N}}$$ [^ex327]
>
> **2. Fulcrum pin and boss**
>
> $$4545 = d_1(1.25d_1)(5) \implies d_1 = 26.97 \rightarrow \mathbf{30\text{ mm}};\qquad l_1 = 1.25(30) = \mathbf{37.5\text{ mm}}$$
>
> Double shear check: $\tau = 4545/\left(2 \times \frac{\pi}{4}(30)^2\right) = 3.2\text{ MPa}$, safe. Boss $D_1 = 2(30) = 60\text{ mm}$; bore with 3 mm bush $= 36\text{ mm}$. Boss bending: $M = 2460 \times 180 = 443\times 10^3\text{ N}\cdot\text{mm}$, $Z = 17\,640\text{ mm}^3$, $\sigma_b = 25.1\text{ MPa}$, safe.
>
> **3. Roller pin and forked end**
>
> $$2460 = d_2(1.25d_2)(7) \implies d_2 = 16.76 \rightarrow \mathbf{18\text{ mm}};\qquad l_2 = 1.25(18) = 22.5 \rightarrow \mathbf{24\text{ mm}}$$
>
> Double shear $\tau = 4.83\text{ MPa}$; bending $M = \frac{5}{24}(2460)(24) = 12\,300\text{ N}\cdot\text{mm}$, $Z = 573\text{ mm}^3$, $\sigma_b = 21.5\text{ MPa}$, safe. Eye $D_2 = 36\text{ mm}$; roller diameter $42\text{ mm}$; total pin length $l_3 = 39\text{ mm}$.
>
> **4. Rocker arm I-section**
>
> $$M = 2460(180 - 30) = 369\times 10^3\text{ N}\cdot\text{mm} = 70(12.33t^3) \implies t = 7.53 \rightarrow \mathbf{8\text{ mm}}$$
>
> Flange width $2.5(8) = 20\text{ mm}$, web depth $4(8) = 32\text{ mm}$, overall depth $6(8) = 48\text{ mm}$.
>
> **5. Tappet screw**
>
> $$2460 = \frac{\pi}{4}d_c^2(50) \implies d_c = 7.91 \rightarrow 8\text{ mm};\qquad d_n = \frac{8}{0.84} = 9.52 \rightarrow \mathbf{10\text{ mm}}$$
>
> Circular end $D_3 = t_4 = 2(10) = 20\text{ mm}$.
>
> **6. Valve spring**
>
> $$W = 96.6 + 25(10) = 346.6\text{ N};\qquad K = \frac{4(8) - 1}{4(8) - 4} + \frac{0.615}{8} = 1.184$$
>
> $$420 = 1.184 \times \frac{8(346.6)(8)}{\pi d^2} \implies d = 4.46 \rightarrow \text{SWG 7, }\mathbf{4.47\text{ mm}}$$
>
> Mean coil diameter $D = 8(4.47) = 35.76\text{ mm}$, outside diameter $D_o = 40.23\text{ mm}$.
>
> $$\frac{\delta}{W} = \frac{1}{10} = \frac{8C^3 n}{G d} \implies n = 9.17 \rightarrow 10\text{ active turns},\quad n' = 12\text{ total (squared and ground)}$$
>
> $$\delta_{\max} = 25 \times \frac{346.6}{250} = 34.66\text{ mm};\qquad L_F = 12(4.47) + 34.66 + 0.15(34.66) = \mathbf{93.5\text{ mm}};\qquad \text{pitch} = \frac{93.5}{11} = 8.5\text{ mm}$$
>
> > [!success] Answer
> > $F_e = 2460\text{ N}$; fulcrum pin $30 \times 37.5\text{ mm}$; roller pin $18 \times 24\text{ mm}$; I-section arm $t = 8\text{ mm}$ ($20 \times 48\text{ mm}$); tappet screw $10\text{ mm}$; valve spring wire $4.47\text{ mm}$, 12 total turns, free length $93.5\text{ mm}$.

> [!example] Worked Example 8. Valve gear for a horizontal diesel engine (Khurmi Example 32.8)
> Design the exhaust valve gear for a horizontal four-stroke diesel engine: bore $D = 140\text{ mm}$, stroke $270\text{ mm}$, $8.25\text{ kW}$ at $475\text{ r.p.m.}$, peak pressure $p = 3.5\text{ N/mm}^2$. The exhaust valve opens $33^\circ$ before outer dead centre and closes $1^\circ$ after inner dead centre, with constant acceleration for the first half of lift and constant deceleration for the second half. Rocker arms are $150\text{ mm}$ long at $160^\circ$; valve weight $w = 3\text{ N}$. *(Khurmi Ch. 32, pp. 1201-1209)*
>
> **Basis.** Low-speed exhaust port gas velocity $v_p = 40\text{ m/s}$ (Table 32.3), 45° steel valve ($k = 0.42$, $\sigma_b = 56\text{ MPa}$), back pressure $0.4\text{ N/mm}^2$, suction $0.025\text{ N/mm}^2$, rectangular arm ($\sigma_b = 70\text{ MPa}$), spring $s = 8\text{ N/mm}$, $C = 6$.
>
> **1. Valve port, lift, head and stem**
>
> $$a = \frac{\pi}{4}(0.14)^2 = 0.0154\text{ m}^2;\qquad v = \frac{2(0.27)(475)}{60} = 4.275\text{ m/s}$$
>
> $$\frac{\pi}{4}d_p^2(40) = 0.0154 \times 4.275 \implies d_p = 0.0458\text{ m}$$
>
> The book rounds to **$d_p = 45\text{ mm}$** and carries 45 mm through the rest of the problem.[^ex328]
>
> $$h = \frac{45}{4\cos 45^\circ} = 15.9 \rightarrow \mathbf{16\text{ mm}};\qquad t = 0.42(45)\sqrt{\frac{3.5}{56}} = \mathbf{4.72\text{ mm}};\qquad d_s = \frac{45}{8} + 6.35 = \mathbf{12\text{ mm}}$$
>
> Seat width $0.06(45) = 2.7\text{ mm}$, so valve head diameter is $d_v = 45 + 2(2.7) = 50.4 \rightarrow \mathbf{51\text{ mm}}$.
>
> **2. Rocker arm loads**
>
> $$P = \frac{\pi}{4}(51)^2(0.4) + 3 = 820\text{ N};\qquad F_s = \frac{\pi}{4}(51)^2(0.025) - 3 = 48\text{ N}$$
>
> Crank open angle $= 33^\circ + 180^\circ + 1^\circ = 214^\circ$, so camshaft angle $= 107^\circ$. Full lift takes $53.5^\circ$, and constant acceleration over the first half ($8\text{ mm}$) takes $26.75^\circ$. Camshaft speed $= 475/2 = 237.5\text{ r.p.m.} = 1425^\circ/\text{s}$, so $t = 26.75/1425 = 0.0188\text{ s}$.
>
> $$0.008\text{ m} = \frac{1}{2}a(0.0188\text{ s})^2 \implies a = 45.3\text{ m/s}^2;\qquad F_a = \frac{3}{9.81}(45.3) + 3 = 16.84\text{ N}$$
>
> $$F_e = 820 + 48 + 16.84 = \mathbf{885\text{ N}} = F_c;\qquad R_F = \sqrt{2(885)^2(1 - \cos 160^\circ)} = \mathbf{1743\text{ N}}$$
>
> **3. Pins, rectangular arm and tappet**
>
> Fulcrum pin: $1743 = 6.25d_1^2 \implies d_1 = 16.7 \rightarrow \mathbf{17\text{ mm}}$, $l_1 = 22\text{ mm}$, boss $34\text{ mm}$, bore $23\text{ mm}$ ($\sigma_b = 45.3\text{ MPa}$).
>
> Roller pin: $885 = 8.75d_2^2 \implies d_2 = 10.06 \rightarrow \mathbf{11\text{ mm}}$, $l_2 = 14\text{ mm}$ ($\sigma_b = 19.7\text{ MPa}$).
>
> Because this is a low-speed engine, use a **rectangular arm** of uniform thickness $t_1$ and depth $34\text{ mm}$:
>
> $$M = 885(150 - 17) = 117\,705\text{ N}\cdot\text{mm};\qquad Z = \frac{t_1(34)^2}{6} = 192.7\,t_1 \implies t_1 = \frac{117\,705}{70 \times 192.7} = 8.73 \rightarrow \mathbf{10\text{ mm}}$$
>
> Tappet screw: $d_c = 4.74 \rightarrow 5\text{ mm}$, nominal $d = 6.5\text{ mm}$, boss $D_3 = t_4 = 13\text{ mm}$.
>
> **4. Valve spring and cam dimensions**
>
> $W = 48 + 16(8) = 176\text{ N}$; $K = 1.2525$; wire $d = 2.83 \rightarrow$ SWG 11 (**2.946 mm**); $D = 17.7\text{ mm}$; $n = 17.9 \rightarrow 18$ active ($n' = 20$ total); $\delta_{\max} = 22\text{ mm}$; $L_F = 84.2 \rightarrow \mathbf{85\text{ mm}}$; pitch $4.47\text{ mm}$.
>
> Camshaft diameter $D' = 0.16D + 12.7 = 36\text{ mm}$; base circle $40\text{ mm}$; cam width $0.09D + 6 = 18\text{ mm}$.
>
> > [!success] Answer
> > Port $45\text{ mm}$, lift $16\text{ mm}$, head $4.72\text{ mm}$, stem $12\text{ mm}$, $F_e = 885\text{ N}$; fulcrum pin $17\text{ mm}$, roller pin $11\text{ mm}$, rectangular arm $10\text{ mm}$ thick, tappet $6.5\text{ mm}$, spring wire $2.946\text{ mm}$ with 20 total turns and $85\text{ mm}$ free length.

## 6. Self-checks

> [!question]- 1. Why does the cylinder wall thickness formula add a reboring allowance $C$, and how is cylinder length found from stroke?
> > [!success]- Answer
> > The reboring allowance $C$ ensures that after the worn bore is machined oversize during overhaul, enough wall thickness remains to carry the hoop stress safely. Cylinder length is $L = 1.15\,l$ (15% clearance on the stroke, where $l = 1.25D$ to $2D$).

> [!question]- 2. Which value of piston head thickness governs, and what failure mode does each check prevent?
> > [!success]- Answer
> > Always adopt the larger of the two values. The strength check ($t_H = \sqrt{3pD^2/(16\sigma_t)}$) prevents flat-plate bending failure under peak gas pressure; the heat-flow check ($t_H = H/[12.56k(T_C - T_E)]$) ensures enough radial cross-section to conduct combustion heat away so the crown centre does not overheat.

> [!question]- 3. Why is the piston ring groove cut deeper than the ring's radial thickness?
> > [!success]- Answer
> > A deeper groove ($b = t_1 + 0.4\text{ mm}$) keeps the ring free to expand radially for gas sealing while ensuring the piston barrel and skirt, rather than the brittle cast-iron rings, carry the lateral side thrust against the cylinder wall.

> [!question]- 4. Why is a connecting rod designed as a strut about the X-X axis with $I_{xx}$ kept between $3I_{yy}$ and $3.5I_{yy}$?
> > [!success]- Answer
> > Peak compression during firing is much larger than tension, so Rankine's strut formula applies. About the X-X axis (plane of motion) both ends are hinged ($L = l$), whereas about Y-Y both ends are fixed ($L = l/2$). Equal buckling strength requires $I_{xx} = 4I_{yy}$; keeping $I_{xx} = 3$ to $3.5\,I_{yy}$ ensures buckling is governed by X-X while Y-Y stays automatically safe.

> [!question]- 5. Why is connecting-rod whipping stress checked separately from peak gas load, and what load sizes the big-end cap bolts?
> > [!success]- Answer
> > Peak gas compression occurs near TDC, whereas peak transverse whipping occurs at 65° to 70° crank angle after cylinder pressure has already fallen. Big-end cap bolts are sized for the tensile inertia force of the reciprocating parts at TDC on the **exhaust** stroke ($F_I = m_R\omega^2 r(1 + r/l)$) rather than combustion gas compression.

> [!question]- 6. At which two crank positions is a crankshaft designed, and what stresses act in each?
> > [!success]- Answer
> > Position 1 is dead centre (peak gas pressure $p$, pure bending, zero torque). Position 2 is the angle of maximum twisting moment at 25° to 30° (petrol) or 30° to 40° (diesel) using the reduced pressure $p'$, where bending and torsion act together and are combined via the equivalent twisting moment $T_e = \sqrt{M^2 + T^2}$.

> [!question]- 7. Why is the exhaust rocker arm more heavily loaded than the inlet rocker arm, and what class of lever is it?
> > [!success]- Answer
> > A rocker arm is a **first-class lever** (fulcrum between effort and load). The exhaust valve must open against residual cylinder gas back pressure $P$ in addition to spring preload $F_s$ and inertia $F_a$ ($F_e = P + F_s + F_a$), whereas the inlet valve opens against negligible pressure ($F_i = F_s + F_a$).

> [!question]- 8. Why are inlet valve ports made 20 to 40% larger than exhaust ports, and why are exhaust valves made of silchrome steel?
> > [!success]- Answer
> > Intake charging is driven only by a small suction pressure drop, so a wider port is needed to fill the cylinder efficiently, whereas exhaust blowdown is driven by high residual pressure. Exhaust valves use **silchrome** (silicon-chromium) steel to resist oxidation, scaling and loss of strength in hot exhaust gas.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1. Bore, stroke, cylinder length, head and studs
- **Spot it:** Problem gives brake power $BP$, speed $N$, $p_m$, $\eta_m$ and asks for bore, length, head thickness or head studs.
- **3-Minute Steps:** (1) $IP = BP/\eta_m$. (2) Solve $IP = p_m\,l\,A\,n/60$ with $n = N/2$ (four-stroke) and $l = 1.5D$ (or given ratio) for $D^3$. (3) $L = 1.15\,l$. (4) $p = 9p_m$; $t_h = D\sqrt{0.1p/\sigma_c}$. (5) Studs: $\frac{\pi}{4}D^2p = n_s\frac{\pi}{4}(0.84d)^2\sigma_t$, then check pitch $p_s = \pi(D + 3d)/n_s$.
- **Traps & conventions:** Use $n = N/2$ for four-stroke engines; enter stroke $l$ in **metres** in the power equation; thin cylinder wall adds reboring allowance $C$.
- **Sanity check:** Stud pitch must sit inside $19\sqrt{d}$ to $28.5\sqrt{d}$ mm.

### Pattern 2. Trunk piston sizing
- **Spot it:** Problem gives bore, peak pressure, fuel rate per BP·h, $HCV$ and asks for crown thickness, rings, skirt or gudgeon pin.
- **3-Minute Steps:** (1) Compute $t_H$ by strength and by heat flow; pick the larger. (2) Ring radial thickness $t_1 = D\sqrt{3p_w/\sigma_t}$. (3) Barrel $t_3 = 0.03D + t_1 + 4.9$. (4) Skirt $R = 0.1(\frac{\pi}{4}D^2p) = p_b D l$. (5) Pin $\frac{\pi}{4}D^2p = p_{b1}d_0(0.45D)$ and check bending $M = PD/8$ with $d_i = 0.6d_0$.
- **Traps & conventions:** Convert fuel consumption to kg/BP·**s** (divide by 3600); enter $H$ in **watts** in the heat formula; $T_C - T_E = 220\ ^\circ\text{C}$ for cast iron and $75\ ^\circ\text{C}$ for aluminium.
- **Sanity check:** For cast-iron pistons, strength thickness almost always exceeds heat-flow thickness.

### Pattern 3. Connecting rod I-section, bearings and cap bolts
- **Spot it:** Problem gives bore, peak pressure, $FS$, speed, rod length and reciprocating mass $m_R$.
- **3-Minute Steps:** (1) $F_L = \frac{\pi}{4}D^2p$ and $W_B = F_L \times FS$. (2) Substitute $A = 11t^2$ and $k_{xx} = 1.78t$ into Rankine's formula and solve the quadratic in $t^2$. (3) Size crankpin and piston pin from $F_L = d\,l\,p_b$. (4) Size cap bolts from $F_I = m_R\omega^2 r(1 + r/l)$. (5) Size cap from $M_C = F_I x/6$. (6) Check whipping $\sigma = M_{\max}/Z_{xx}$.
- **Traps & conventions:** Crank radius $r$ is half the stroke; cap bolts take TDC **exhaust** inertia tension, not gas load; whipping uses **total** rod mass $m$.
- **Sanity check:** Whipping stress should be much smaller than allowable bending stress.

### Pattern 4. Crankshaft at dead centre and maximum twisting moment
- **Spot it:** Problem names a centre or side crankshaft with peak pressure $p$, pressure $p'$ at angle $\theta$, flywheel weight $W$ and belt pull.
- **3-Minute Steps:** (1) Dead centre: compute $F_P = \frac{\pi}{4}D^2p$, reactions, crankpin $d_c$ in bending, web $t = 0.65d_c + 6.35$ and $w = 1.125d_c + 12.7$, and flywheel shaft from $\sqrt{M_W^2 + M_T^2}$. (2) Torque position: find $\sin\phi = \sin\theta/(l/r)$, then $F_Q$, $F_T$, $F_R$, and size pin and shafts from $T_e = \sqrt{M^2 + T^2} = \frac{\pi}{16}d^3\tau$. (3) Keep the larger diameter at every section.
- **Traps & conventions:** Use the lower pressure $p'$ at the torque angle, not peak explosion pressure $p$; combined bending and torsion usually sets the flywheel shaft diameter.
- **Sanity check:** Main bearing pressure stays within 5 to 8 N/mm²; web principal stress stays below allowable $\sigma_b$.

### Pattern 5. Poppet valve, rocker arm and valve spring
- **Spot it:** Problem gives port diameter or engine speed, seat angle, back pressure, suction pressure, cam angle and arm length.
- **3-Minute Steps:** (1) $a_p v_p = a\,v$ gives $d_p$. (2) $h = d_p/(4\cos\alpha)$, $t = kd_p\sqrt{p/\sigma_b}$, $d_s = d_p/8 + 6.35$. (3) Exhaust rocker: find $P$, $F_s$, $F_a$, $F_e = P + F_s + F_a$, and $R_F = \sqrt{F_e^2 + F_c^2 - 2F_e F_c\cos\theta}$. (4) Size fulcrum and roller pins by bearing pressure ($l = 1.25d$), check double shear, and size arm at boss edge $M = F_e(L_{\text{arm}} - D_1/2)$. (5) Size valve spring for total load $W = F_s + h\,s$.
- **Traps & conventions:** Camshaft speed is $N/2$; subtract valve weight $w$ from $F_s$ but add $w$ to $P$ and $F_a$.
- **Sanity check:** Pin shear stress is only a few MPa; bearing pressure governs pin diameter.

## Appendix A. Formula sheet

| Group | Quantity | Formula | Key units and notes |
|---|---|---|---|
| **Cylinder** | Wall thickness | $t = \dfrac{pD}{2\sigma_c} + C$ or $0.045D + 1.6$ | mm; $C$ from Table 32.1 |
| **Cylinder** | Indicated power | $IP = \dfrac{p_m\,l\,A\,n}{60}$ | W; $l$ in m, $n = N/2$ (4-stroke) |
| **Cylinder** | Cylinder length | $L = 1.15\,l$ | $l = 1.25D$ to $2D$ |
| **Cylinder** | Head thickness | $t_h = D\sqrt{\dfrac{0.1\,p}{\sigma_c}}$ | mm; $\sigma_c = 30$ to $50\text{ MPa}$ |
| **Cylinder** | Head studs | $\dfrac{\pi}{4}D^2p = n_s\dfrac{\pi}{4}d_c^2\sigma_t$ | $d_c = 0.84d$; $D_p = D + 3d$; pitch $19\sqrt{d}$ to $28.5\sqrt{d}$ |
| **Piston** | Head (strength) | $t_H = \sqrt{\dfrac{3pD^2}{16\sigma_t}}$ | mm; use larger of strength and heat |
| **Piston** | Head (heat flow) | $t_H = \dfrac{H}{12.56\,k(T_C - T_E)}$ | m; $H = 0.05\times HCV \times m \times BP$ (W) |
| **Piston** | Rings | $t_1 = D\sqrt{\dfrac{3p_w}{\sigma_t}}$ | $t_2 = 0.7t_1$ to $t_1$; $t_2 \ge D/(10n_R)$ |
| **Piston** | Barrel and skirt | $t_3 = 0.03D + t_1 + 4.9$; $R = 0.1P = p_b D l$ | $t_4 = 0.25t_3$ to $0.35t_3$; $l = 0.65D$ to $0.8D$ |
| **Piston** | Gudgeon pin | $\dfrac{\pi}{4}D^2p = p_{b1}d_0(0.45D)$; $M = \dfrac{PD}{8}$ | $d_i = 0.6d_0$; $p_{b1} = 25\text{ N/mm}^2$ |
| **Connecting rod** | Rankine buckling | $W_B = \dfrac{\sigma_c A}{1 + a(L/k_{xx})^2} = F_L \times FS$ | $a = 1/7500$ (mild steel), $FS = 5$ to $6$ |
| **Connecting rod** | Standard I-section | $B = 4t$, $H = 5t$, $A = 11t^2$, $k_{xx} = 1.78t$ | $I_{xx} = \frac{419}{12}t^4$, $I_{yy} = \frac{131}{12}t^4$ |
| **Connecting rod** | Tapered depths | $H_1 = 1.1H$ to $1.25H$; $H_2 = 0.75H$ to $0.9H$ | Big end ($H_1$), small end ($H_2$) |
| **Connecting rod** | Whipping moment | $M_{\max} = \dfrac{m\omega^2 r\,l}{9\sqrt{3}}$ at $x = \dfrac{l}{\sqrt{3}}$ | $m$ = total rod mass (kg) |
| **Connecting rod** | Cap bolts and cap | $F_I = m_R\omega^2 r(1 + r/l)$; $M_C = \dfrac{F_I x}{6}$ | $n_b = 2$, $d_b = d_{cb}/0.84$; $t_c = \sqrt{6M_C/(b_c\sigma_b)}$ |
| **Crankshaft** | Centre crank (DC) | $M_C = H_1 b_2 = \dfrac{\pi}{32}d_c^3\sigma_b$ | $t = 0.65d_c + 6.35$; $w = 1.125d_c + 12.7$ |
| **Crankshaft** | Max torque forces | $F_Q = \dfrac{F_P}{\cos\phi}$; $F_T = F_Q\sin(\theta+\phi)$; $F_R = F_Q\cos(\theta+\phi)$ | $\sin\phi = \sin\theta/(l/r)$ |
| **Crankshaft** | Combined loading | $T_e = \sqrt{M^2 + T^2} = \dfrac{\pi}{16}d^3\tau$ | Also check web $\tau = 4.5T/(wt^2)$ |
| **Valve gear** | Port, lift, disc, stem | $a_p v_p = a\,v$; $h = \dfrac{d_p}{4\cos\alpha}$; $t = k d_p\sqrt{\dfrac{p}{\sigma_b}}$ | $d_s = d_p/8 + 6.35\text{ mm}$ |
| **Valve gear** | Rocker arm | $F_e = P + F_s + F_a$; $R_F = \sqrt{F_e^2 + F_c^2 - 2F_e F_c\cos\theta}$ | Pins $l = 1.25d$; roller $M = 5F_c l_2/24$ |
| **Valve gear** | Valve spring | $W = W_1 + W_2$; $K = \dfrac{4C-1}{4C-4} + \dfrac{0.615}{C}$ | $\tau = K\dfrac{8WC}{\pi d^2}$ |

## Appendix B. Board traps

1. **Cylinder length** includes 15% clearance on the stroke ($L = 1.15\,l$).
2. **Four-stroke power strokes** are $n = N/2$, and **camshaft speed** is $N/2$; forgetting the factor of 2 doubles indicated power and quadruples valve acceleration.
3. **Piston head thickness** requires both strength and heat-flow checks; always adopt the larger value, and convert fuel rate from kg/BP·h to kg/BP·s by dividing by 3600.
4. **Piston side thrust** is taken as one-tenth of the peak gas load ($R = P/10$), with skirt length $0.65D$ to $0.8D$.
5. **Connecting rod** is designed as a **strut** using **Rankine's formula** hinged about the X-X axis ($L = l$) and fixed about Y-Y ($L = l/2$); an **I-section** with $I_{xx} = 3$ to $3.5\,I_{yy}$ is standard.
6. **Rod length-to-crank ratio** $l/r$ is kept between 4 and 5.
7. **Big-end cap bolts** are sized for the tensile inertia force at TDC on the **exhaust** stroke, never the combustion gas load.
8. **Whipping stress** peaks at 65° to 70° crank angle and scales with $\omega^2$; check it separately from peak TDC gas compression, using the **total** rod mass $m$.
9. **Crankshaft design** requires two crank positions: dead centre (pure bending at peak pressure $p$) and 25°–30° (petrol) or 30°–40° (diesel) for maximum twisting moment using the lower pressure $p'$.
10. **Crankshaft factor of safety** is 3 to 4 based on the **endurance limit**.
11. **Rocker arm** is a **first-class lever**; the exhaust arm governs over the inlet arm, and both fulcrum and roller pins use $l/d = 1.25$ and are checked for bearing, shearing and bending failure.
12. **Valve weight $w$** is subtracted from the suction force $F_s$ but added to both gas back pressure $P$ and acceleration force $F_a$.
13. **Inlet ports** are 20 to 40% larger than exhaust ports; **engine valves** are closed by the **valve spring**.
14. **Valve materials:** exhaust valves use **silchrome** (silicon-chromium) steel; inlet valves use nickel-chromium alloy steel.

## Appendix C. Source index

Primary textbook: Khurmi and Gupta, *A Textbook of Machine Design*, Chapter 32 (*Internal Combustion Engine Parts*). Printed page numbers are the book's own (PDF page is 21 higher).

| Printed page | Book content | Pack section |
|---|---|---|
| 1125-1127 | 32.1 to 32.3 introduction, principal parts, cylinder and liners; Fig. 32.2 | 1 |
| 1127-1130 | 32.4 cylinder wall, bore and length, flange, studs and head; Table 32.1 | 1.1, 1.2 |
| 1130-1132 | Example 32.1 | 1.2 |
| 1132-1134 | 32.5 to 32.7 piston construction, design considerations, materials; Fig. 32.3 | 2, 2.1 |
| 1134-1138 | 32.8 to 32.11 piston head, rings, barrel and skirt | 2.2, 2.3 |
| 1138-1143 | 32.12 piston pin; Example 32.2 | 2.3 |
| 1143-1150 | 32.13, 32.14 connecting rod form and forces; Figs. 32.9 to 32.11 | 3, 3.1 |
| 1150-1160 | 32.15 connecting rod design; Fig. 32.13; Example 32.3 | 3.2, 3.3 |
| 1160-1162 | 32.16 to 32.19 crankshaft types, materials, stresses, procedure; Table 32.2 | 4 |
| 1162-1171 | 32.20 centre crankshaft; Figs. 32.16, 32.17 | 4.1, 4.2 |
| 1170-1175 | 32.21 side crankshaft; Fig. 32.18 | 4.3 |
| 1175-1189 | Examples 32.4 and 32.5 | 4.2, 4.3 |
| 1189-1192 | 32.22, 32.23 valve gear and poppet valves; Table 32.3; Figs. 32.20 to 32.22 | 5, 5.1 |
| 1192 | Example 32.6 | 5.1 |
| 1192-1195 | 32.24 rocker arm, pins, tappet and spring; Fig. 32.24 | 5.2 |
| 1195-1209 | Examples 32.7 and 32.8 (valve spring and cam dimensions) | 5.2 |
| 1209-1211 | Graphical cam profile construction | not used (drawing exercise) |
| 1211-1214 | Chapter-end exercises, theory questions, objective questions | not used (exercises) |

### Figure manifest

| File | Source / basis | Pack section |
|---|---|---|
| `15.14-01-dry-wet-liner.webp` | Khurmi Ch. 32, Fig. 32.2 (p. 1127) | 1 |
| `15.14-11-cylinder-head-studs.webp` | Redrawn schematic from Khurmi Ch. 32 (pp. 1128-1130) | 1.2 |
| `15.14-02-piston.webp` | Khurmi Ch. 32, Fig. 32.3 (p. 1132) | 2 |
| `15.14-03-connecting-rod.webp` | Khurmi Ch. 32, Fig. 32.9 (p. 1144) | 3 |
| `15.14-12-rod-buckling-whipping.webp` | Redrawn schematic from Khurmi Ch. 32 (pp. 1147-1152) | 3.2 |
| `15.14-04-i-section.webp` | Khurmi Ch. 32, Fig. 32.13 (p. 1152) | 3.2 |
| `15.14-05-centre-crankshaft-dead-centre.webp` | Khurmi Ch. 32, Fig. 32.16 (p. 1163) | 4 |
| `15.14-06-crank-max-twisting-moment.webp` | Khurmi Ch. 32, Fig. 32.17 (p. 1166) | 4.2 |
| `15.14-07-side-crankshaft.webp` | Khurmi Ch. 32, Fig. 32.18 (p. 1170) | 4.3 |
| `15.14-08-valve-gear.webp` | Khurmi Ch. 32, Fig. 32.20 (p. 1189) | 5 |
| `15.14-09-poppet-valve.webp` | Khurmi Ch. 32, Figs. 32.21 and 32.22 (p. 1191) | 5.1 |
| `15.14-10-rocker-arm.webp` | Khurmi Ch. 32, Fig. 32.24 (p. 1193) | 5.2 |

[^ex323]: In Example 32.3 the book calls $m_1 = 11t^2 l\rho = 1.64\text{ kg}$ "the mass per metre length", then substitutes it as the total rod mass $m$ in $M_{\max} = m\omega^2 r\,l/(9\sqrt{3})$ while writing $l^2$ in the working, so it prints $M_{\max} = 51.3\text{ N}\cdot\text{m}$ and $\sigma = 10.7\text{ MPa}$. With $m = 1.64\text{ kg}$ (total rod mass), the formula gives $134.8\text{ N}\cdot\text{m}$ and $28.1\text{ MPa}$, which is used here. Both values are well below $80\text{ MPa}$.

[^ex325]: In Example 32.5 the book finds bearing diameter $d_1 = 162\text{ mm}$ at dead centre, then uses $d_1 = d_{s1} = 180\text{ mm}$ in the torque check (with the $200\text{ mm}$ shaft chosen larger than $d_1$). The printed stresses ($2.6$, $17.1$, $1.9$, $21.6$, $26.7\text{ MPa}$ and $6.7\text{ MPa}$ at the junction) correspond to $d_1 = 180\text{ mm}$, which is carried here. Every check stays far below $60\text{ MPa}$.

[^ex327]: The book rounds $t = 110/4500 = 0.0244\text{ s}$ to $0.024\text{ s}$, which yields $a = 857\text{ m/s}^2$ and $F_e = 2458\text{ N}$ (rounded to $2460\text{ N}$). Using unrounded $t$ gives $a = 826\text{ m/s}^2$ and $F_e = 2445\text{ N}$. The difference is under 1% and leaves all pin sizes unchanged.

[^ex328]: In Example 32.8 the book's own equation $31.42d_p^2 = 0.0658$ yields $d_p = 0.0458\text{ m}$ ($45.8\text{ mm}$), but the text prints $0.045\text{ m}$ and carries $45\text{ mm}$ into the remaining steps (lift $16\text{ mm}$, head $4.72\text{ mm}$, stem $12\text{ mm}$). If an exam question asks only for port diameter, answer $45.8\text{ mm}$ (or $46\text{ mm}$).
