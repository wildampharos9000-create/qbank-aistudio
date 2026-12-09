---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Machine Design 2
topic: "Gears"
subtopic:
  - Gear types & terminology
  - Gear strength & dynamics
  - Gear geometry & tooth proportions
concepts:
  - helix angle, axial pitch, normal pitch
  - face width and overlap of helical gears
  - crossed helical gears
  - formative number of teeth, helical and bevel
  - modified Lewis equation, helical, bevel and worm
  - mitre, angular, crown, internal, spiral, zerol and hypoid bevel gears
  - pitch angle, cone distance, face and root angles
  - Tredgold's approximation
  - forces on helical, bevel and worm gears
  - worm types, lead, lead angle, starts, velocity ratio
  - efficiency and self-locking of worm gearing
  - wear load and load stress factor
  - heat dissipation of worm gear boxes
  - design of a worm drive
  - English-unit PRC board gear equations
sources:
  - "Khurmi and Gupta, A Textbook of Machine Design, Ch. 29 Helical Gears, pp. 1066-1079"
  - "Khurmi and Gupta, A Textbook of Machine Design, Ch. 30 Bevel Gears, pp. 1080-1099"
  - "Khurmi and Gupta, A Textbook of Machine Design, Ch. 31 Worm Gears, pp. 1101-1124"
  - "Llovido, Machine Design Reviewer (Lecture), Sections M-O: Helical, Bevel and Worm Gears, pp. 61-69"
status: unread
board-subject: MD
tags:
  - machine-design-2
  - reading-pack
  - gears
  - helical-gears
  - bevel-gears
  - worm-gears
semester: 4th Year - 2nd Semester
needs:
  - "[[Spur Gears]]"
---
# Helical, Bevel and Worm Gears

> [!abstract] Overview
> - **Section 1** covers helical gears: physical engagement, helix angle, pitches, face width, formative teeth, strength, wear, crossed helical drives and English-unit board equations (Worked Examples 1 to 3; Khurmi Examples 29.1 to 29.3).
> - **Section 2** classifies bevel gears (including spiral, Zerol and hypoid gears) and defines their geometric terms.
> - **Section 3** finds bevel pitch angles, standard tooth proportions and the formative number of teeth by Tredgold's approximation.
> - **Section 4** develops the bevel Lewis equation, wear load, tooth forces and shaft sizing (Worked Examples 4 to 6; Khurmi Examples 30.1, 30.3 and 30.4).
> - **Section 5** introduces worm drives: worm and wheel types, thread geometry, lead angle, starts and velocity ratio.
> - **Section 6** gives standard worm and concave-face worm wheel proportions.
> - **Section 7** derives worm efficiency, rubbing-speed friction relations and the self-locking condition (Worked Example 7; Khurmi Example 31.1).
> - **Section 8** covers worm gear tooth strength, wear load, thermal rating, tooth forces and full drive design (Worked Examples 8 to 10; Khurmi Examples 31.2 to 31.4).

**Sources.** Khurmi and Gupta, *A Textbook of Machine Design*, Chapters 29, 30 and 31, cited as *(Khurmi Ch. N, p. n)* with printed page numbers; and Agerico U. Llovido, *Machine Design Reviewer*, Sections M, N and O, cited as *(Llovido, p. n)* for crossed helical drives, hypoid/Zerol bevel definitions and English-unit PRC board equations. Worked Example numbers follow Khurmi.

**How to read this pack.** All three gear families reuse the Lewis beam-strength and Buckingham wear-load framework from [[Spur Gears]]. Two geometric bridges carry the entire pack: replacing a helical or bevel wheel with an equivalent **virtual spur gear** (formative number of teeth $T_E$), and modelling a worm drive as an **inclined-plane power screw** that sets lead angle, efficiency and axial thrust. Learn the spur-gear load checks first in [[Spur Gears]] and treat each section here as what changes when the teeth twist onto a helix, tilt onto a cone or wrap around a screw.

**Assumed background.** Module, pitches, pressure angle, Lewis form factor $y'$, Barth velocity factor $C_v$, Buckingham dynamic load and wear load from [[Spur Gears]]; combined bending and torsion shaft sizing by equivalent twisting moment from [[Shaft Design]]; gear-train kinematics from [[Gears and Gear Trains]]; and endurance stress limits from [[Variable Stresses and Fatigue]]. Notation follows Khurmi in SI examples ($\alpha$ helix angle, $\theta_P$ bevel pitch angle, $T$ tooth count, $D$ pitch diameter, $W_T$ tangential load) and notes Llovido's US-unit board symbols ($\psi$ helix angle, $\gamma$ bevel pitch angle, $N_t$, $P_d$, $F_t$, $f$) wherever English-unit equations appear.

## 1. Helical gears

### 1.1 Helical gear geometry

Inside an automotive transmission or a high-speed turbine reduction box, you rarely see straight-cut spur teeth. Instead, the steel wheels carry teeth twisted at an angle across the rim like sections of a multi-start screw. Because each tooth enters mesh at one corner and sweeps diagonally across the face width before leaving at the opposite corner, load builds gradually rather than slamming across the full face width at once; this cuts noise and vibration at high pitch-line speeds. The trade-off is that the slanted tooth flank pushes the wheel sideways along its shaft, creating an **axial thrust** that forces the designer to fit thrust bearings or pair two opposite helices together.

Two helical gears on **parallel shafts** maintain **line contact** like spur gears, but gradual engagement makes the drive smoother and capable of higher loads and speeds. A single helical gear generates axial end thrust; a **double helical (herringbone)** gear places a right-hand helix and a left-hand helix back to back on the same wheel so the two axial thrusts cancel internally and leave zero net thrust on the shaft bearings. On parallel shafts, a right-hand helical pinion always meshes with a **left-hand** helical gear of the same helix angle *(Khurmi Ch. 29, pp. 1066-1067)*.

![[15.13-01-helical-gear-nomenclature.webp|320]]
*Helical gear nomenclature showing helix angle $\alpha$, transverse circular pitch $p_c$ and normal pitch $p_N$ (Khurmi Ch. 29, Fig. 29.1, p. 1067).*

> [!info] Terms used in helical gears
> - **Helix angle** $\alpha$ (or $\psi$ in US practice): the constant angle between a tangent to the pitch helix and an axial element of the pitch cylinder.
> - **Circular pitch** $p_c$ (transverse pitch): distance in the plane of rotation between corresponding points on adjacent teeth, $p_c = \pi m = \pi D / T$. (Khurmi Ch. 29 also calls this the axial pitch $p_c$ in his diagram; see the convention note below.)
> - **Normal pitch** $p_N$: distance between corresponding points on adjacent teeth measured perpendicular to the tooth helices, $p_N = p_c\cos\alpha$.
> - **Axial pitch** $P_a$ (US/AGMA convention): distance parallel to the shaft axis between corresponding points on adjacent teeth, $P_a = p_c / \tan\alpha = \pi m / \tan\alpha$ *(Llovido, p. 61)*.
> - **Normal pressure angle** $\phi_N$ and transverse pressure angle $\phi$: related by $\tan\phi_N = \tan\phi\cos\alpha$.
>
> A gear cut with a standard **hob** takes its standard module and pressure angle in the **normal plane** ($m_N = m\cos\alpha$, $\phi_N$ standard); a gear cut on a **Fellows gear shaper** takes them in the **plane of rotation** ($m$ and $\phi$ standard).
>
> *(Khurmi Ch. 29, p. 1067; Llovido, pp. 61-62)*

> [!warning] Convention split on "axial pitch"
> Khurmi (Ch. 29, p. 1067) writes $p_c$ for the circular pitch in the plane of rotation and labels the same symbol "axial pitch" in Art. 29.2, which is why his minimum face-width formula reads $b = 1.15\,p_c/\tan\alpha$. Llovido and AGMA (p. 61) define **axial pitch** strictly along the shaft axis as $P_a = P_c / \tan\psi$, so the same overlap rule reads $b_{\min} = 1.15\,P_a$. Both formulas yield the exact same physical face width.

> [!tip] Quick fact
> For parallel-shaft helical gears, mating wheels must have **equal helix angles** and **opposite hands** (right-hand meshes with left-hand). A **herringbone** (double helical) gear cancels axial thrust internally, allowing helix angles up to $45^\circ$ without heavy thrust bearings *(Khurmi Ch. 29, pp. 1066-1068)*.

### 1.2 Face width and end thrust

Because a helical tooth slopes across the rim, one end of the tooth leads the other end around the pitch circle by the circumferential advance (**overlap**) equal to $b\tan\alpha$. If the face width $b$ were too narrow, one tooth pair would leave contact before the next pair reached the same phase, losing the smooth multi-tooth load sharing that justifies cutting a helix in the first place. Requiring the overlap to exceed the circular pitch $p_c$ by at least **15 percent** guarantees continuous helical action *(Khurmi Ch. 29, p. 1067)*.

At the pitch surface, the total load normal to the tooth helix $W_N$ resolves into the torque-producing **tangential load** $W_T$ and an **axial end thrust** $W_A$ pushing parallel to the shaft:

$$W_A = W_N\sin\alpha = W_T\tan\alpha$$

Increasing the helix angle $\alpha$ increases overlap (allowing a narrower face width) but increases $W_A$ proportionally to $\tan\alpha$. Single helical gears therefore keep $\alpha$ moderate so thrust bearings stay compact and efficient.

![[15.13-02-helical-face-width.webp|280]]
*Helical gear face width, overlap advance and resolution of normal tooth load $W_N$ into tangential load $W_T$ and axial thrust $W_A$ (Khurmi Ch. 29, Fig. 29.2, p. 1067).*

> [!info] Face width and helix angle limits
> $$b_{\min} = \frac{1.15\,p_c}{\tan\alpha} = \frac{1.15\,\pi m}{\tan\alpha} \qquad \text{herringbone: } b_{\min} = \frac{2.3\,\pi m}{\tan\alpha}$$
>
> - **Maximum face width:** $12.5m$ to $20m$ for single helical gears (or $1.5$ to $2$ pinion pitch diameters, up to $2.5$); $20m$ to $30m$ for herringbone gears.
> - **Typical helix angle:** $20^\circ$ to $35^\circ$ for single helical gears; up to $45^\circ$ for double helical gears (wide-face single helical gears sometimes use $\alpha < 15^\circ$ to limit end thrust).
> - **Face contact ratio** (overlap ratio): advance of the tooth across the face width divided by circular pitch, $m_F = (b\tan\alpha)/p_c = b/P_a \ge 1.15$ *(Llovido, p. 61)*.
>
> *(Khurmi Ch. 29, pp. 1067-1068)*

### 1.3 Formative number of teeth and proportions

Slicing a pitch cylinder of radius $R$ with a plane perpendicular to the helical teeth cuts an **ellipse** whose semi-minor axis is $R$ and semi-major axis is $R/\cos\alpha$. Near the pitch point (at the end of the minor axis), the radius of curvature of that ellipse is $R_E = R/\cos^2\alpha$. Dividing the circumference of this virtual pitch circle by the normal pitch $p_N = p_c\cos\alpha$ gives the **formative (equivalent or virtual) number of teeth** $T_E$, which is the tooth count of a straight spur gear that has the exact same tooth profile as the helical gear in its normal section *(Khurmi Ch. 29, p. 1068)*:

$$T_E = \frac{2\pi R_E}{p_N} = \frac{2\pi (R/\cos^2\alpha)}{p_c\cos\alpha} = \frac{T}{\cos^3\alpha}$$

Because $\cos^3\alpha < 1$, $T_E$ is always larger than the actual tooth count $T$. A larger virtual tooth count means less undercutting and a thicker root fillet, so helical teeth have a larger Lewis form factor $y'$ and higher beam strength than spur teeth with the same actual tooth count.

> [!info] AGMA helical tooth proportions (not standardized)
> - Pressure angle in the plane of rotation $\phi$: **$15^\circ$ to $25^\circ$**
> - Helix angle $\alpha$: **$20^\circ$ to $45^\circ$**
> - Maximum addendum: **$0.8m$**; minimum dedendum: **$1.0m$**
> - Minimum total depth: **$1.8m$**; minimum clearance: **$0.2m$**
> - Tooth thickness on pitch circle: **$1.5708m$**
>
> *(Khurmi Ch. 29, p. 1068)*

> [!tip] Quick fact
> Helical formative teeth use the **cube** of the cosine: $T_E = T / \cos^3\alpha$. For $\alpha = 30^\circ$, $\cos^3 30^\circ = 0.6495$, so a 24-tooth helical pinion behaves in bending like a 37-tooth spur pinion.

### 1.4 Strength and crossed helical gears

Because contact starts at one end of the tooth and sweeps diagonally across the face width, the load does not strike the entire tooth tip simultaneously. Khurmi applies the **modified Lewis equation** from [[Spur Gears]] directly to the helical gear, evaluating the form factor $y'$ at the formative tooth count $T_E = T/\cos^3\alpha$ *(Khurmi Ch. 29, p. 1069)*:

$$W_T = (\sigma_o C_v)\,b\,\pi m\,y'$$

> [!info] Velocity factor $C_v$, dynamic load and wear load (SI)
> - **Velocity factor** $C_v$ ($v$ in m/s):
>   - $v = 5$ to $10\ \text{m/s}$: $C_v = \dfrac{6}{6 + v}$
>   - $v = 10$ to $20\ \text{m/s}$: $C_v = \dfrac{15}{15 + v}$
>   - $v > 20\ \text{m/s}$: $C_v = \dfrac{0.75}{0.75 + \sqrt{v}}$ (note the square root; used in Example 29.1)
>   - Non-metallic gears: $C_v = \dfrac{0.75}{1 + v} + 0.25$
> - **Static (endurance) load:** $W_S = \sigma_e\,b\,\pi m\,y'$
> - **Wear load:** $W_w = \dfrac{D_P\,b\,Q\,K}{\cos^2\alpha}$, where $Q = \dfrac{2\,V.R.}{V.R. + 1}$ and $K = \dfrac{\sigma_{es}^2\sin\phi_N}{1.4}\left(\dfrac{1}{E_P} + \dfrac{1}{E_G}\right)$ (note $\phi_N$ in $K$ and $\cos^2\alpha$ in the denominator)
> - **Dynamic load:** $W_D = W_T + \dfrac{21v\,(bC\cos^2\alpha + W_T)\cos\alpha}{21v + \sqrt{bC\cos^2\alpha + W_T}}$, with $v$ in m/s, $b$ in mm and $C$ as in [[Spur Gears]]
>
> *(Khurmi Ch. 29, p. 1069)*

> [!info] English-unit PRC board equations and crossed helical gears (Llovido)
> In US-unit PRC board problems ($\psi$ = helix angle, $P_{dn} = P_d / \cos\psi$, $v_m$ in fpm, $b$ and $D_p$ in inches):
> - **Beam strength:** $F_s = \dfrac{\sigma\,b\,Y}{K_f\,P_{dn}}$ (lb), with $Y$ taken at $N_e = N / \cos^3\psi$
> - **Dynamic load** ($v_m < 5000\ \text{fpm}$): $F_d = F_t + \dfrac{0.05\,v_m\,(F_t + C b\cos^2\psi)\cos\psi}{0.05\,v_m + \sqrt{F_t + C b\cos^2\psi}}$ (lb)
> - **Wear load:** $F_w = \dfrac{b\,D_p\,Q\,K_g}{\cos^2\psi}$ (lb), with $K_g = \dfrac{\sigma_{es}^2\sin\phi_n}{1.4}\left(\dfrac{1}{E_p} + \dfrac{1}{E_g}\right)$
> - **Crossed helical gears** (non-parallel, non-intersecting shafts at shaft angle $\Sigma$):
>   - Same hand: $\Sigma = \psi_1 + \psi_2$; opposite hand: $\Sigma = |\psi_1 - \psi_2|$
>   - Velocity ratio: $m_w = \dfrac{\omega_1}{\omega_2} = \dfrac{N_2}{N_1} = \dfrac{D_2\cos\psi_2}{D_1\cos\psi_1}$. For $\Sigma = 90^\circ$, $\cos\psi_2 = \sin\psi_1$, so $m_w = \dfrac{D_2\tan\psi_1}{D_1} = \dfrac{D_2}{D_1\tan\psi_2}$.
>   - Efficiency for $\Sigma = 90^\circ$: $e = \dfrac{\cos\phi_n - f\cot\psi_1}{\cos\phi_n + f\tan\psi_1}$ (point contact limits crossed helical drives to light loads).
>
> *(Llovido, pp. 61-62)*

> [!tip] Quick fact
> When solving for the module $m$, both $W_T$ (via $D = mT$) and $b$ (via $b = k\,m$) depend on $m$. This turns the Lewis equation into a cubic in $m$. Solve by **hit and trial** and round up to a preferred standard module. When both wheels share the same material, the **pinion** governs because it has fewer teeth and therefore a smaller $y'$.

> [!example] Worked Example 1. Static strength and wear of a high-speed helical pair (Khurmi Example 29.1)
> A pair of helical gears transmits 15 kW with $20^\circ$ stub teeth in the diametral plane and a helix angle of $45^\circ$. The pinion runs at 10 000 r.p.m. with 80 mm pitch diameter; the gear has 320 mm pitch diameter. Both gears are cast steel with $\sigma_o = 100\ \text{MPa}$ and $\sigma_{es} = 618\ \text{MPa}$ ($E = 200\ \text{GPa}$). Determine a suitable module and face width, and check the gears for wear. *(Khurmi Ch. 29, pp. 1069-1071)*
>
> **Basis.** Same material for both wheels, so the pinion governs; take minimum practical face width $b = 12.5m$; high-speed velocity factor $C_v = 0.75/(0.75 + \sqrt{v})$ for $v > 20\ \text{m/s}$.
>
> **1. Torque, tangential load and pitch-line speed**
> $$T = \frac{P \times 60}{2\pi N_P} = \frac{15\,000 \times 60}{2\pi \times 10\,000} = 14.32\ \text{N}\cdot\text{m}$$
> $$W_T = \frac{2T}{D_P} = \frac{14.32 \times 1000}{40} = 358\ \text{N}$$
> $$v = \frac{\pi D_P N_P}{60} = \frac{\pi (0.08)(10\,000)}{60} = 41.9\ \text{m/s}$$
> $$C_v = \frac{0.75}{0.75 + \sqrt{42}} = 0.104$$
>
> **2. Module and face width from Lewis equation**
> $$T_E = \frac{T_P}{\cos^3 45^\circ} = \frac{80/m}{0.3536} = \frac{226.4}{m}$$
> $$y' = 0.175 - \frac{0.841}{T_E} = 0.175 - 0.0037\,m$$
> $$W_T = (\sigma_o C_v)\,b\,\pi m\,y' \implies 358 = (100 \times 0.104)(12.5m)\,\pi m\,(0.175 - 0.0037m)$$
> Solving by hit and trial gives $m = 2.3\ \text{mm}$; take standard **$m = 2.5\ \text{mm}$**.
> $$b = 12.5m = 12.5(2.5) = 31.25\ \text{mm} \rightarrow \mathbf{32\ \text{mm}}$$
>
> **3. Wear load check**
> $$V.R. = \frac{D_G}{D_P} = \frac{320}{80} = 4 \qquad Q = \frac{2\,V.R.}{V.R. + 1} = \frac{2 \times 4}{5} = 1.6$$
> $$\tan\phi_N = \tan 20^\circ\cos 45^\circ = 0.2573 \implies \phi_N = 14.4^\circ$$
> $$K = \frac{\sigma_{es}^2\sin\phi_N}{1.4}\left(\frac{1}{E_P} + \frac{1}{E_G}\right) = \frac{618^2\sin 14.4^\circ}{1.4}\left(\frac{2}{200 \times 10^3}\right) = 0.678\ \text{N/mm}^2$$
> $$W_w = \frac{D_P\,b\,Q\,K}{\cos^2\alpha} = \frac{80 \times 32 \times 1.6 \times 0.678}{\cos^2 45^\circ} = 5554\ \text{N}$$
> Since $W_w = 5554\ \text{N} \gg W_T = 358\ \text{N}$, the pair is safe against wear.
>
> > [!success] Answer
> > $m = 2.5\ \text{mm}$, $b = 32\ \text{mm}$; $W_w = 5554\ \text{N} \gg W_T = 358\ \text{N}$ (safe in wear).

> [!example] Worked Example 2. Module, face width and end thrust (Khurmi Example 29.2)
> A helical cast steel gear with $30^\circ$ helix angle transmits 35 kW at 1500 r.p.m. It has 24 teeth of $20^\circ$ full-depth profile, allowable static stress $\sigma_o = 56\ \text{MPa}$, face width equal to 3 normal pitches and $y' = 0.154 - 0.912/T_E$. Find the module, pitch diameter, face width and end thrust. *(Khurmi Ch. 29, pp. 1071-1072)*
>
> **Basis.** Medium-to-high speed Barth factor $C_v = 15/(15 + v)$ ($v$ in m/s); face width $b = 3p_N = 3\pi m\cos 30^\circ$.
>
> **1. Torque and form factor**
> $$T = \frac{35\,000 \times 60}{2\pi \times 1500} = 223\ \text{N}\cdot\text{m}$$
> $$T_E = \frac{24}{\cos^3 30^\circ} = 37 \qquad y' = 0.154 - \frac{0.912}{37} = 0.129$$
>
> **2. Module from Lewis equation**
> $$W_T = \frac{2T}{m T_G} = \frac{2(223\,000)}{24m} = \frac{18\,600}{m}\ \text{N}$$
> $$v = \frac{\pi (24m/1000)(1500)}{60} = 1.885\,m\ \text{m/s} \qquad C_v = \frac{15}{15 + 1.885m}$$
> $$b = 3p_N = 3\pi m\cos 30^\circ = 8.16\,m$$
> Substituting into $W_T = (\sigma_o C_v)\,b\,\pi m\,y'$ and solving by hit and trial gives $m = 5.5\ \text{mm}$; take standard **$m = 6\ \text{mm}$**.
>
> **3. Pitch diameter, face width and end thrust**
> $$D_G = m T_G = 6 \times 24 = 144\ \text{mm}$$
> $$b = 3\pi(6)\cos 30^\circ = 48.98\ \text{mm} \rightarrow \mathbf{50\ \text{mm}}$$
> $$W_A = W_T\tan 30^\circ = \frac{18\,600}{6} \times 0.577 = 1790\ \text{N}$$
>
> > [!success] Answer
> > $m = 6\ \text{mm}$, $D_G = 144\ \text{mm}$, $b = 50\ \text{mm}$, end thrust $W_A \approx 1790\ \text{N}$.

> [!example] Worked Example 3. Pinion module and shaft diameter (Khurmi Example 29.3)
> A helical gear drive transmits 22 kW from a driver at 1800 r.p.m. to a driven shaft at 600 r.p.m. Helix angle is $30^\circ$, $20^\circ$ full-depth teeth, driver has 24 teeth, both gears cast steel with $\sigma_o = 50\ \text{MPa}$, face width $b = 4p_c$, pinion overhang 150 mm, shaft allowable shear stress $\tau = 50\ \text{MPa}$, velocity factor $C_v = 350/(350 + v)$ ($v$ in m/min). Design for bending strength and find the pinion shaft diameter. *(Khurmi Ch. 29, pp. 1073-1076)*
>
> **Basis.** Same material for pinion and gear, so the pinion governs; shaft sized by equivalent twisting moment $T_e = \sqrt{M^2 + T^2}$ from [[Shaft Design]].
>
> **1. Module and gear dimensions**
> $$T = \frac{22\,000 \times 60}{2\pi \times 1800} = 116.7\ \text{N}\cdot\text{m}$$
> $$T_E = \frac{24}{\cos^3 30^\circ} = 37 \qquad y' = 0.154 - \frac{0.912}{37} = 0.129$$
> $$W_T = \frac{2(116\,700)}{24m} = \frac{9725}{m}\ \text{N} \qquad v = \pi\left(\frac{24m}{1000}\right)(1800) = 135.7\,m\ \text{m/min} \qquad b = 4\pi m$$
> Solving $W_T = (\sigma_o C_v)\,b\,\pi m\,y'$ gives $m = 4.75\ \text{mm}$; the book selects **$m = 6\ \text{mm}$**.[^ex293]
> $$b = 4\pi(6) = 75.4\ \text{mm} \rightarrow \mathbf{76\ \text{mm}}$$
> $$D_P = 6 \times 24 = 144\ \text{mm} \qquad T_G = 3 \times 24 = 72 \qquad D_G = 6 \times 72 = 432\ \text{mm}$$
>
> **2. Forces and bending moments on the pinion shaft**
> $$W_T = \frac{9725}{6} = 1621\ \text{N} \qquad W_A = 1621\tan 30^\circ = 935\ \text{N}$$
> $$M_1 = W_T \times 150 = 1621 \times 150 = 243\,150\ \text{N}\cdot\text{mm}$$
> $$M_2 = W_A \times \frac{D_P}{2} = 935 \times 72 = 67\,320\ \text{N}\cdot\text{mm}$$
> $$M = \sqrt{M_1^2 + M_2^2} = \sqrt{243\,150^2 + 67\,320^2} = 252\,300\ \text{N}\cdot\text{mm}$$
> $$T_e = \sqrt{M^2 + T^2} = \sqrt{252\,300^2 + 116\,700^2} = 278\,000\ \text{N}\cdot\text{mm}$$
>
> **3. Pinion shaft diameter**
> $$T_e = \frac{\pi}{16}\tau d_P^3 \implies 278\,000 = \frac{\pi}{16}(50)\,d_P^3 \implies d_P^3 = 28\,307 \implies d_P = 30.5\ \text{mm} \rightarrow \mathbf{35\ \text{mm}}$$
> Checking combined shear and direct axial stress at $d_P = 35\ \text{mm}$ gives $\tau = 33\ \text{MPa}$ and axial compressive stress $0.97\ \text{MPa}$, so the principal shear stress stays near $33\ \text{MPa} < 50\ \text{MPa}$.
>
> > [!success] Answer
> > $m = 6\ \text{mm}$, $b = 76\ \text{mm}$, $D_P = 144\ \text{mm}$, $D_G = 432\ \text{mm}$, pinion shaft diameter $d_P = 35\ \text{mm}$ (Khurmi also sizes the gear shaft at $40\ \text{mm}$ and hub diameter at $63\ \text{mm}$).

## 2. Bevel gears: classification and terms

Look inside a right-angle drill head, a cooling-tower fan gearbox or the differential of a rear-wheel-drive truck, and you see two tapered conical wheels turning power around a $90^\circ$ corner. Bevel gears transmit motion between **intersecting shafts** by rolling two pitch cones against each other without slip. For pure rolling to occur along the entire tooth face, the apexes of both pitch cones must meet at a single point called the **cone centre**; if axial mounting shims shift either wheel off that apex, the teeth bind at one end and lose contact at the other *(Khurmi Ch. 30, pp. 1080-1081)*.

> [!info] Types of bevel gear
> 1. **Mitre gears:** equal bevel gears (same tooth count, same $45^\circ$ pitch angle, $V.R. = 1$) connecting shafts at **$90^\circ$**.
> 2. **Angular bevel gears:** bevel gears connecting intersecting shafts at any angle other than $90^\circ$.
> 3. **Crown bevel gears:** the larger gear has a pitch angle of **$90^\circ$**, flattening its pitch cone into a plane disk; it is the bevel equivalent of a rack in spur gearing.
> 4. **Internal bevel gears:** teeth cut on the inside of the pitch cone (rare, used where compactness is critical).
> 5. **Straight, spiral, Zerol and hypoid bevel gears** *(Llovido, p. 64)*:
>    - **Straight bevel:** straight tooth elements converging to the cone centre (default for board calculations; typically limited to pitch-line speeds below about 1000 fpm).
>    - **Spiral bevel:** curved oblique teeth giving gradual, quiet engagement at higher speeds.
>    - **Zerol bevel:** curved teeth with **zero spiral angle** at the mid-face, so they lie in the same general direction as straight bevel teeth and produce the same bearing thrust.
>    - **Hypoid gears:** resemble spiral bevel gears except the shaft axes are **offset** (non-intersecting), turning the pitch surfaces into **hyperboloids**; used in automotive rear axles to lower the driveshaft tunnel.
>
> Unless stated otherwise, assume **straight teeth and shafts at right angles ($90^\circ$)**.
>
> *(Khurmi Ch. 30, pp. 1081-1082; Llovido, p. 64)*

![[15.13-03-bevel-classification.webp|440]]
*Mitre gears on $90^\circ$ shafts and a crown bevel gear whose pitch angle $\theta_{P2}$ equals $90^\circ$ (Khurmi Ch. 30, Fig. 30.2, p. 1082).*

![[15.13-04-bevel-terms.webp|460]]
*Bevel gear geometry showing pitch cone, cone centre $O$, cone distance $L$, back cone and mounting dimensions (Khurmi Ch. 30, Fig. 30.3, p. 1082).*

> [!info] Terms used in bevel gears
> - **Pitch cone:** cone containing the pitch elements of the teeth; **cone centre** $O$ is its apex where the two shaft axes intersect.
> - **Pitch angle** $\theta_P$ (or $\gamma$ in US practice): angle between the pitch-cone element and the shaft axis.
> - **Cone distance** (slant height or pitch cone radius) $L$: length of the pitch cone element from apex $O$ to the large end of the tooth:
>   $$L = \frac{D_P/2}{\sin\theta_{P1}} = \frac{D_G/2}{\sin\theta_{P2}} = \sqrt{\left(\frac{D_G}{2}\right)^2 + \left(\frac{D_P}{2}\right)^2} \quad (\text{at } 90^\circ)$$
> - **Addendum angle** $\alpha = \tan^{-1}(a/L)$; **dedendum angle** $\beta = \tan^{-1}(d/L)$ (Llovido writes $\delta$ for dedendum angle).
> - **Face angle** $= \theta_P + \alpha$ (pitch angle **plus** addendum angle). **Root angle** $= \theta_P - \beta$ (pitch angle **minus** dedendum angle).
> - **Back (normal) cone:** imaginary cone perpendicular to the pitch cone at the large end of the tooth; its slant height is the **back cone distance** $R_B$.
> - **Crown height** $H_C$, **mounting height** $H_M$ and **backing** $B$: axial dimensions locating the hub back face relative to the cone centre $O$.
> - **Outside (addendum cone) diameter:** $D_O = D_P + 2a\cos\theta_P$ (equals the blank diameter before cutting); **inside diameter:** $D_d = D_P - 2d\cos\theta_P$.
>
> *(Khurmi Ch. 30, pp. 1082-1083; Llovido, pp. 63-64)*

> [!tip] Quick fact
> **Mitre gears** have $V.R. = 1$ and $\theta_{P1} = \theta_{P2} = 45^\circ$ on $90^\circ$ shafts. **Zerol bevel gears** have curved teeth with **zero spiral angle**, whereas **hypoid gears** connect **non-intersecting, offset** shafts on hyperboloid pitch surfaces *(Khurmi Ch. 30, p. 1081; Llovido, p. 64)*.

## 3. Pitch angle and formative teeth

Because both pitch cones share the same slant height $L$ from the cone centre $O$ to the pitch point, their pitch radii satisfy $R_P = L\sin\theta_{P1}$ and $R_G = L\sin\theta_{P2}$. Dividing the two gives $\sin\theta_{P2} = V.R.\sin\theta_{P1}$, where $V.R. = D_G/D_P = T_G/T_P = N_P/N_G$. With shaft angle $\theta_S = \theta_{P1} + \theta_{P2}$ (Llovido writes $\Sigma = \gamma_p + \gamma_g$), expanding $\sin(\theta_S - \theta_{P1})$ yields the general pitch-angle equations *(Khurmi Ch. 30, p. 1084)*:

$$\tan\theta_{P1} = \frac{\sin\theta_S}{V.R. + \cos\theta_S} \qquad \tan\theta_{P2} = \frac{\sin\theta_S}{\dfrac{1}{V.R.} + \cos\theta_S}$$

> [!info] Shafts at $90^\circ$
> Setting $\theta_S = 90^\circ$ ($\sin 90^\circ = 1$, $\cos 90^\circ = 0$) simplifies the pitch angles to:
> $$\theta_{P1} = \tan^{-1}\frac{1}{V.R.} = \tan^{-1}\frac{D_P}{D_G} = \tan^{-1}\frac{T_P}{T_G} = \tan^{-1}\frac{N_G}{N_P}$$
> $$\theta_{P2} = 90^\circ - \theta_{P1} = \tan^{-1}(V.R.)$$
>
> The **smaller gear (pinion) always has the smaller pitch angle**.
>
> *(Khurmi Ch. 30, p. 1084)*

> [!info] Proportions of bevel gear teeth
> Standard proportions measured at the **large end** of the tooth:
> - Addendum $a = 1.0m$ ($1/P_d$); dedendum $d = 1.2m$ ($1.2/P_d$)
> - Clearance $c = 0.2m$ ($0.2/P_d$); working depth $= 2.0m$ ($2/P_d$)
> - Tooth thickness on pitch circle $= 1.5708m$ ($1.5708/P_d$)
>
> Because each gear's cone angles depend on the exact mating ratio, bevel gears are **not interchangeable**; they must be designed and replaced in matched pairs.
>
> *(Khurmi Ch. 30, pp. 1084-1085; Llovido, p. 64)*

The exact tooth profile of a bevel gear lies on the surface of a sphere centred at $O$, which cannot be flattened onto a drawing board without distortion. **Tredgold's approximation** replaces the narrow spherical zone around the pitch circle with the tangent **back cone**, which unrolls cleanly into a flat circular sector of radius $R_B = R\sec\theta_P$. Treating that flat sector as a spur gear of module $m$ gives the **formative (equivalent) number of teeth** *(Khurmi Ch. 30, p. 1085)*:

$$T_E = \frac{2R_B}{m} = T\sec\theta_P = \frac{T}{\cos\theta_P}$$

![[15.13-05-formative-back-cone.webp|440]]
*Tredgold's approximation replacing the spherical tooth zone with the tangent back cone developed into an equivalent spur gear of radius $R_B$ (Khurmi Ch. 30, Fig. 30.4, p. 1085).*

> [!tip] Quick fact
> Because $\cos\theta_P < 1$, $T_E$ is always larger than $T$, giving bevel pairs a higher contact ratio and smoother action than spur gears with the same tooth counts *(Khurmi Ch. 30, p. 1086)*. Do not mix the exponents: **bevel** uses $T/\cos\theta_P$ (first power), whereas **helical** uses $T/\cos^3\alpha$ (cube).

## 4. Strength and forces of bevel gears

### 4.1 Bevel Lewis equation and wear load

Every bevel tooth tapers steadily from its full size at the large end down toward zero at the cone centre $O$. A slice of face width at the small end carries less bending load than an equal slice at the large end because its module and thickness are smaller. Integrating the beam strength across the tapered face width multiplies the standard spur Lewis equation by the **bevel factor** $(L - b)/L$ *(Khurmi Ch. 30, p. 1086)*:

$$W_T = (\sigma_o C_v)\,b\,\pi m\,y'\left(\frac{L - b}{L}\right)$$

Limiting the face width to $b \le L/3$ prevents the small end of the tooth from becoming excessively thin and prone to corner breakage. (Llovido p. 65 notes the exact integrated factor $\left[1 - \frac{b}{L} + \frac{b^2}{3L^2}\right]$, which reduces closely to $\frac{L - b}{L}$ whenever $b \le L/3$.)

> [!info] Bevel gear design data (SI and US board forms)
> - **Velocity factor** $C_v$ ($v$ in m/s at the large end): $C_v = \dfrac{3}{3 + v}$ for form-cut teeth; $C_v = \dfrac{6}{6 + v}$ for generated precision teeth.
> - **Form factor** $y'$: evaluated at the **formative** tooth count $T_E = T\sec\theta_P$ (check $\sigma_o y'$ for both pinion and gear when materials differ; the smaller product governs).
> - **Face width limits:** $b = 6.3m$ to $9.5m$, and $L/b$ must **not exceed 3** (i.e., $b \le L/3$); meeting both requires at least $48/\sqrt{1 + (V.R.)^2}$ pinion teeth.
> - **Static (endurance) load:** $W_S = \sigma_e\,b\,\pi m\,y'\left(\dfrac{L - b}{L}\right)$. Dynamic load $W_D$ uses the spur-gear Buckingham equation from [[Spur Gears]].
> - **Wear load:** $W_w = \dfrac{D_P\,b\,Q\,K}{\cos\theta_{P1}}$, with $Q = \dfrac{2T_{EG}}{T_{EG} + T_{EP}}$ (from **formative** teeth) and $K$ as for spur gears.
> - **US-unit AGMA dynamic load (Llovido, pp. 65-66):** $F_d = (VF)\,N_{sf}\,K_m\,F_t$ with $VF = \dfrac{50 + \sqrt{v_m}}{50}$ (straight bevel) or $VF = \sqrt{\dfrac{78 + \sqrt{v_m}}{78}}$ (generated/spiral bevel), $v_m$ in fpm; rated strength $F_s = \dfrac{\sigma_d b J K_l}{P_d K_s K_t K_r}$ and rated wear $F_w = D_p b I \dfrac{\sigma_{cd}^2}{C_e^2}\left(\dfrac{C_l}{K_t C_r}\right)^2$.
>
> *(Khurmi Ch. 30, pp. 1086-1087; Llovido, pp. 65-66)*

### 4.2 Forces on a bevel gear

Because the tooth load is distributed along the tapered face width, the resultant contact force is taken to act at the **mean radius** $R_m$ (midpoint of the face width), not at the large-end pitch radius $D_P/2$ *(Khurmi Ch. 30, pp. 1087-1088)*:

$$R_m = \frac{D_P}{2} - \frac{b}{2}\sin\theta_{P1} = \frac{D_P}{2}\left(\frac{L - b/2}{L}\right)$$

At the mean pitch point, the normal tooth load $W_N$ acts at pressure angle $\phi$ to the pitch tangent, producing tangential load $W_T = W_N\cos\phi$ and a separating force $W_R = W_T\tan\phi$ perpendicular to the pitch cone surface. Because the pitch cone tilts at $\theta_{P1}$ to the pinion shaft, $W_R$ splits into an **axial thrust** $W_{RH}$ pushing the pinion out of mesh and a **radial load** $W_{RV}$ bending the pinion shaft.

![[15.13-06-bevel-forces.webp|450]]
*Resolution of bevel pinion tooth load into tangential force $W_T$, axial thrust $W_{RH}$ and radial load $W_{RV}$ at the mean radius (Khurmi Ch. 30, Fig. 30.5, p. 1088).*

> [!info] Force components and shaft design procedure
> $$W_T = \frac{T}{R_m} \qquad W_{RH} = W_T\tan\phi\,\sin\theta_{P1}\ \text{(axial)} \qquad W_{RV} = W_T\tan\phi\,\cos\theta_{P1}\ \text{(radial)}$$
>
> For shafts at $90^\circ$, the **axial thrust on the pinion shaft equals the radial force on the gear shaft** (in the opposite direction), and the **radial force on the pinion shaft equals the axial thrust on the gear shaft**.
>
> **Shaft sizing sequence** (overhung bevel pinion):
> 1. Torque $T = P \times 60 / (2\pi N_P)$.
> 2. $W_T = T / R_m$, then $W_{RH}$ and $W_{RV}$.
> 3. Vertical-plane bending moment $M_1 = W_{RV}\times\text{overhang} - W_{RH}\times R_m$ (axial thrust opposes the overhang bending moment); horizontal-plane moment $M_2 = W_T\times\text{overhang}$; resultant $M = \sqrt{M_1^2 + M_2^2}$.
> 4. Equivalent twisting moment $T_e = \sqrt{M^2 + T^2} = \dfrac{\pi}{16}\tau d^3$.
>
> *(Khurmi Ch. 30, pp. 1088-1089)*

> [!tip] Quick fact
> Always compute bevel shaft forces at the **mean radius** $R_m = (D_P/2)(L - b/2)/L$, never the large-end radius. Because the pinion is smaller ($\theta_{P1} < 45^\circ$), its radial load $W_{RV}$ is larger than its axial thrust $W_{RH}$; on the mating gear ($\theta_{P2} > 45^\circ$), the axial thrust is larger.

> [!example] Worked Example 4. Pinion module and blank diameter (Khurmi Example 30.1)
> A 35 kW motor running at 1200 r.p.m. drives a compressor at 780 r.p.m. through a $90^\circ$ bevel gear pair. The pinion has 30 teeth of $14.5^\circ$ involute form. Allowable dynamic stress is $\sigma_w = 140\dfrac{280}{280 + v}\ \text{MPa}$ ($v$ in m/min), $y' = 0.124 - 0.686/T_E$ and face width $b = L/4$. Determine the module, face width, addendum, dedendum, outside diameter and slant height of the pinion. *(Khurmi Ch. 30, pp. 1089-1091)*
>
> **Basis.** Same material for pinion and gear, so the wheel with smaller $y'$ governs; shafts at $90^\circ$.
>
> **1. Gear ratio and pitch angles**
> $$V.R. = \frac{1200}{780} = 1.538 \qquad T_G = 1.538 \times 30 = 46$$
> $$\theta_{P1} = \tan^{-1}\left(\frac{1}{1.538}\right) = 33^\circ \qquad \theta_{P2} = 90^\circ - 33^\circ = 57^\circ$$
>
> **2. Formative teeth and weaker wheel**
> $$T_{EP} = 30\sec 33^\circ = 35.8 \qquad y'_P = 0.124 - \frac{0.686}{35.8} = 0.105$$
> $$T_{EG} = 46\sec 57^\circ = 84.4 \qquad y'_G = 0.124 - \frac{0.686}{84.4} = 0.116$$
> Same material and smaller $y'$, so the **pinion** governs.
>
> **3. Module from bevel Lewis equation**
> $$T = \frac{35\,000 \times 60}{2\pi \times 1200} = 278.5\ \text{N}\cdot\text{m} \qquad W_T = \frac{2T}{D_P} = \frac{2(278\,500)}{30m} = \frac{18\,567}{m}\ \text{N}$$
> $$L = \frac{30m}{2\sin 33^\circ} = 27.54\,m \qquad b = \frac{L}{4} = 6.885\,m \qquad v = \pi\left(\frac{30m}{1000}\right)(1200) = 113.1\,m\ \text{m/min}$$
> $$\frac{18\,567}{m} = 140\left(\frac{280}{280 + 113.1m}\right)(6.885m)\,\pi m\,(0.105)\left(\frac{27.54m - 6.885m}{27.54m}\right)$$
> Solving by hit and trial gives $m = 6.6\ \text{mm}$; take standard **$m = 8\ \text{mm}$**.
>
> **4. Pinion dimensions**
> $$b = 6.885(8) = 55\ \text{mm} \qquad a = 1.0(8) = 8\ \text{mm} \qquad d = 1.2(8) = 9.6\ \text{mm}$$
> $$D_O = 30(8) + 2(8)\cos 33^\circ = 253.4\ \text{mm} \qquad L = 27.54(8) = 220.3\ \text{mm}$$
>
> > [!success] Answer
> > $m = 8\ \text{mm}$, $b = 55\ \text{mm}$, $a = 8\ \text{mm}$, $d = 9.6\ \text{mm}$, $D_O = 253.4\ \text{mm}$, $L = 220.3\ \text{mm}$.

> [!example] Worked Example 5. Dissimilar materials with dynamic and wear checks (Khurmi Example 30.3)
> A $90^\circ$ bevel pair transmits 9 kW. The semi-steel pinion has 21 teeth, $\sigma_o = 85\ \text{MPa}$ and runs at 1200 r.p.m.; the grey cast-iron gear (160 B.H.N.) has 60 teeth, $\sigma_o = 55\ \text{MPa}$ and runs at 420 r.p.m. Teeth are $14.5^\circ$ composite with $y' = 0.124 - 0.684/T_E$, $C_v = 6/(6 + v)$ and $b = L/3$. Find the module and pitch diameters, then check dynamic and wear loads. *(Khurmi Ch. 30, pp. 1093-1096)*
>
> **Basis.** Dissimilar materials require comparing $\sigma_o y'$ for both wheels; Buckingham dynamic and wear equations use $E_P = 210\ \text{GPa}$, $E_G = 84\ \text{GPa}$, $\sigma_e = 84\ \text{MPa}$ (cast iron) and $\sigma_{es} = 630\ \text{MPa}$.
>
> **1. Identifying the weaker wheel**
> $$\theta_{P1} = \tan^{-1}\left(\frac{21}{60}\right) = 19.3^\circ \qquad \theta_{P2} = 70.7^\circ$$
> $$T_{EP} = 21\sec 19.3^\circ = 22.26 \qquad T_{EG} = 60\sec 70.7^\circ = 181.5$$
> $$y'_P = 0.124 - \frac{0.684}{22.26} = 0.093 \qquad y'_G = 0.124 - \frac{0.684}{181.5} = 0.120$$
> $$\sigma_{OP}y'_P = 85 \times 0.093 = 7.90 \qquad \sigma_{OG}y'_G = 55 \times 0.120 = 6.60$$
> Since $6.60 < 7.90$, the **gear** is weaker and controls the module.
>
> **2. Module and dimensions**
> $$T_G = \frac{9000 \times 60}{2\pi \times 420} = 204.6\ \text{N}\cdot\text{m} \qquad W_T = \frac{2(204\,600)}{60m} = \frac{6820}{m}\ \text{N}$$
> $$v = \frac{\pi(60m/1000)(420)}{60} = 1.32\,m\ \text{m/s} \qquad L = 32\,m \qquad b = \frac{L}{3} = 10.67\,m$$
> Solving the bevel Lewis equation gives $m = 4.52\ \text{mm}$; take standard **$m = 5\ \text{mm}$**.
> $$b = 54\ \text{mm} \qquad D_P = 5 \times 21 = 105\ \text{mm} \qquad D_G = 5 \times 60 = 300\ \text{mm}$$
>
> **3. Dynamic load check (commercial grade, $e = 0.055\ \text{mm}$)**
> $$W_T = \frac{6820}{5} = 1364\ \text{N} \qquad v = 1.32(5) = 6.6\ \text{m/s}$$
> $$C = \frac{Ke}{1/E_P + 1/E_G} = \frac{0.107(0.055)}{1/210\,000 + 1/84\,000} = 353\ \text{N/mm}$$
> $$W_D = W_T + \frac{21v(bC + W_T)}{21v + \sqrt{bC + W_T}} = 11\,418\ \text{N}$$
> $$W_S = \sigma_e b\pi m y'_G = 84(54)\pi(5)(0.120) = 8552\ \text{N}$$
> Because $W_S < W_D$, first-class commercial gears fail the dynamic check.
>
> **4. Dynamic check with precision gears ($e = 0.015\ \text{mm}$)**
> $$C = 96\ \text{N/mm} \implies W_D = 5498\ \text{N} < W_S = 8552\ \text{N} \quad (\text{safe})$$
>
> **5. Wear load check**
> $$K = \frac{630^2\sin 14.5^\circ}{1.4}\left(\frac{1}{210\,000} + \frac{1}{84\,000}\right) = 1.18\ \text{N/mm}^2 \qquad Q = \frac{2(181.5)}{181.5 + 22.26} = 1.78$$
> $$W_w = D_P\,b\,Q\,K = 105 \times 54 \times 1.78 \times 1.18 = 11\,910\ \text{N}$$
> Dividing by $\cos 19.3^\circ$ raises $W_w$ to about $12\,660\ \text{N}$; both exceed $W_D = 5498\ \text{N}$.[^ex303]
>
> > [!success] Answer
> > $m = 5\ \text{mm}$, $b = 54\ \text{mm}$, $D_P = 105\ \text{mm}$, $D_G = 300\ \text{mm}$. Commercial gears fail dynamically ($W_D = 11\,418\ \text{N} > W_S = 8552\ \text{N}$); precision gears pass ($W_D = 5498\ \text{N}$) and satisfy wear ($W_w > W_D$).

> [!example] Worked Example 6. Forces and pinion shaft of a 3 : 1 bevel pair (Khurmi Example 30.4)
> A $20^\circ$ full-depth $90^\circ$ bevel pair has $V.R. = 3$. The cast steel gear has $\sigma_o = 70\ \text{MPa}$ and the steel pinion has $\sigma_o = 100\ \text{MPa}$. The pinion transmits 37.5 kW at 750 r.p.m., has 20 teeth, overhang 150 mm, $y' = 0.154 - 0.912/T_E$, $b = L/3$ and shaft allowable shear stress $\tau = 45\ \text{MPa}$. Find the module, face width, pitch diameters and pinion shaft diameter. *(Khurmi Ch. 30, pp. 1096-1099)*
>
> **Basis.** Form-cut velocity factor $C_v = 3/(3 + v)$; forces evaluated at mean radius $R_m$; shaft sized by equivalent twisting moment.
>
> **1. Weaker wheel**
> $$\theta_{P1} = \tan^{-1}(1/3) = 18.43^\circ \qquad \theta_{P2} = 71.57^\circ \qquad T_G = 3 \times 20 = 60$$
> $$T_{EP} = 20\sec 18.43^\circ = 21.08 \implies y'_P = 0.111 \qquad T_{EG} = 60\sec 71.57^\circ = 189.8 \implies y'_G = 0.149$$
> $$\sigma_{OP}y'_P = 100(0.111) = 11.10 \qquad \sigma_{OG}y'_G = 70(0.149) = 10.43$$
> The **gear** governs because $10.43 < 11.10$.
>
> **2. Module and dimensions**
> $$T_{\text{gear}} = 3 \times \frac{37\,500 \times 60}{2\pi \times 750} = 1432\ \text{N}\cdot\text{m} \qquad W_T = \frac{2(1\,432\,000)}{60m} = \frac{47\,700}{m}\ \text{N}$$
> $$v = 0.7855\,m\ \text{m/s} \qquad C_v = \frac{3}{3 + v} \qquad L = 31.62\,m \qquad b = 10.54\,m$$
> Solving the bevel Lewis equation gives $m = 8.8\ \text{mm}$; take standard **$m = 10\ \text{mm}$**.
> $$b = 105.4\ \text{mm} \qquad D_G = 600\ \text{mm} \qquad D_P = 200\ \text{mm}$$
>
> **3. Forces on the pinion shaft at mean radius**
> $$T_P = 477.4\ \text{N}\cdot\text{m} \qquad L = 316.2\ \text{mm} \qquad R_m = 100\left(\frac{316.2 - 52.7}{316.2}\right) = 83.3\ \text{mm}$$
> $$W_T = \frac{477\,400}{83.3} = 5731\ \text{N}$$
> $$W_{RH} = 5731\tan 20^\circ\sin 18.43^\circ = 659\ \text{N} \qquad W_{RV} = 5731\tan 20^\circ\cos 18.43^\circ = 1979\ \text{N}$$
>
> **4. Pinion shaft diameter**
> $$M_1 = 1979(150) - 659(83.3) = 241\,920\ \text{N}\cdot\text{mm} \qquad M_2 = 5731(150) = 859\,650\ \text{N}\cdot\text{mm}$$
> $$M = \sqrt{241\,920^2 + 859\,650^2} = 893\,000\ \text{N}\cdot\text{mm}$$
> $$T_e = \sqrt{893\,000^2 + 477\,400^2} = 1013 \times 10^3\ \text{N}\cdot\text{mm} = \frac{\pi}{16}(45)\,d_P^3$$
> $$d_P = 48.6\ \text{mm} \rightarrow \mathbf{50\ \text{mm}}$$
>
> > [!success] Answer
> > $m = 10\ \text{mm}$, $b = 105.4\ \text{mm}$, $D_G = 600\ \text{mm}$, $D_P = 200\ \text{mm}$, pinion shaft diameter $d_P = 50\ \text{mm}$.

## 5. Worm gear types and velocity ratio

Open a freight-hoist reducer, a conveyor-belt drive or an industrial valve actuator, and you see a compact steel screw (the **worm**) turning against the concave rim of a bronze wheel (the **worm gear** or worm wheel) on shafts crossing at $90^\circ$ without intersecting. One full turn of a single-start worm advances the wheel by only a single tooth, so a single compact stage can achieve velocity ratios up to **300 : 1**. Unlike spur or helical gears that roll across each other near the pitch point, a worm thread slides continuously across the wheel flank. Pairing a **hardened steel worm** with a **phosphor-bronze wheel** (or cast iron for light intermittent duty) lowers sliding friction, prevents steel-on-steel galling and restricts wear to the replaceable bronze rim. Because the wheel rim is hobbed to wrap around a specific worm pitch diameter, worm sets are **non-interchangeable** *(Khurmi Ch. 31, pp. 1101-1102)*.

![[15.13-07-worm-types.webp|440]]
*Cylindrical (straight) single- and double-threaded worms compared with a cone (double-enveloping) worm (Khurmi Ch. 31, Fig. 31.1, p. 1102).*

> [!info] Types of worm and worm gear
> - **Cylindrical (straight) worm:** the standard industrial form; thread profile is an involute helicoid with pressure angle **$14.5^\circ$** for single and double starts and **$20^\circ$** for triple and quadruple starts.
> - **Cone (double-enveloping) worm:** hourglass profile wrapping around the wheel to share load across more teeth, but requiring very accurate axial and centre alignment.
> - **Straight-face worm gear:** helical-type wheel cut with a form cutter; gives only **point contact**, so limited to **light service**.
> - **Hobbed straight-face worm gear:** teeth generated by a hob, then the outer diameter turned straight; light service.
> - **Concave-face worm gear:** the **standard industrial form** for medium and heavy service; hobbed with a hob matching the worm's pitch diameter so the rim wraps around the worm and spreads load across line contact.
>
> *(Khurmi Ch. 31, pp. 1102-1103)*

![[15.13-08-worm-gear-types.webp|440]]
*Worm gear rim profiles: straight face, hobbed straight face and standard concave face (Khurmi Ch. 31, Fig. 31.2, p. 1102).*

![[15.13-09-worm-and-gear-terms.webp|460]]
*Nomenclature of a worm and worm gear assembly including face length $L_W$, pitch diameters $D_W$ and $D_G$, throat diameter $D_T$ and helix angle $\alpha_W$ (Khurmi Ch. 31, Fig. 31.3, p. 1103).*

> [!info] Terms used in worm gearing
> - **Axial pitch** $p_a$: distance parallel to the worm axis between corresponding points on adjacent threads; for $90^\circ$ shafts it equals the **circular pitch** $p_c = \pi m$ of the worm gear.
> - **Lead** $l = p_a\,n$: axial advance of a thread in one full revolution of the worm, where $n$ is the number of starts (threads). For a single-start worm, $l = p_a$.
> - **Lead angle** $\lambda$: angle between the thread tangent on the pitch cylinder and a plane perpendicular to the worm axis.
> - **Helix angle of the worm** $\alpha_W = 90^\circ - \lambda$ (Llovido writes $\psi_w$). For $90^\circ$ shafts, the wheel's helix angle $\alpha_G$ equals the worm's lead angle $\lambda$.
> - **Tooth pressure angle** $\phi$: measured in the axial plane of the worm (half the thread profile angle); related to the normal pressure angle by $\tan\phi_n = \tan\phi\cos\lambda$ *(Llovido, p. 68)*.
> - **Normal pitch** $p_N = p_a\cos\lambda$ (single start); for multiple starts, **normal lead** $l_N = l\cos\lambda$.
> - **Velocity ratio:** $V.R. = N_W/N_G$.
>
> *(Khurmi Ch. 31, pp. 1103-1106)*

Unwinding one full revolution of the worm pitch helix flattens it into a right triangle of base $\pi D_W$ and height equal to the lead $l = p_a n$ *(Khurmi Ch. 31, p. 1104)*:

$$\tan\lambda = \frac{l}{\pi D_W} = \frac{p_a\,n}{\pi D_W} = \frac{m\,n}{D_W}$$

![[15.13-10-lead-triangle.webp|340]]
*Development of one worm thread turn into an inclined plane of base $\pi D_W$, height $l = p_a n$ and lead angle $\lambda$ (Khurmi Ch. 31, Fig. 31.4, p. 1104).*

> [!info] Lead angle limits and velocity ratio
> Practical lead angles run from **$9^\circ$ to $45^\circ$**. Below $9^\circ$, sliding wear becomes rapid (F.A. Halsey), with **$12.5^\circ$** taken as a safe lower bound for continuous drives. For a compact gearbox, $\tan\lambda = (N_G/N_W)^{1/3}$.
>
> **Table 31.1.** Lead angle and recommended pressure angle
>
> | Lead angle $\lambda$ | $0^\circ$ to $16^\circ$ | $16^\circ$ to $25^\circ$ | $25^\circ$ to $35^\circ$ | $35^\circ$ to $45^\circ$ |
> |---|---|---|---|---|
> | Pressure angle $\phi$ | $14.5^\circ$ | $20^\circ$ | $25^\circ$ | $30^\circ$ |
>
> Automotive worm axles commonly use **$30^\circ$** pressure angle for higher efficiency and smooth overhauling.
>
> Matching the worm's axial advance per minute ($l N_W$) to the wheel's pitch-circle rim travel ($\pi D_G N_G$) gives:
> $$V.R. = \frac{N_W}{N_G} = \frac{\pi D_G}{l} = \frac{T_G}{n} = \frac{D_G}{D_W\tan\lambda}$$
>
> **Table 31.2.** Recommended number of worm starts by velocity ratio
>
> | $V.R.$ | $36$ and above | $12$ to $36$ | $8$ to $12$ | $6$ to $12$ | $4$ to $10$ |
> |---|---|---|---|---|---|
> | Starts on worm ($n$) | Single (1) | Double (2) | Triple (3) | Quadruple (4) | Sextuple (6) |
>
> *(Khurmi Ch. 31, pp. 1104-1106; Llovido, p. 68)*

> [!tip] Quick fact
> In a worm drive, velocity ratio equals $V.R. = T_G / n = D_G / (D_W\tan\lambda)$ rather than $D_G/D_W$. Changing the worm diameter $D_W$ changes the lead angle and efficiency without changing the speed ratio for fixed $T_G$ and $n$.

## 6. Proportions of the worm and the worm gear

A worm wheel's rim is dished into a concave arc concentric with the worm axis so the teeth wrap partly around the worm threads and share contact load. That curved rim creates three distinct wheel diameters that a machinist must hold: the **pitch diameter** $D_G$ (which sets the speed ratio and centre distance), the **throat diameter** $D_T$ at the narrowest centre of the concave dish, and the larger **outside diameter** $D_{OG}$ at the outer edges of the face. On the worm itself, the threaded length $L_W$ must be long enough to span the full arc of engagement plus **25 to 30 mm** of extra length so the thread-grinding wheel can clear the end threads without leaving feed marks in the active contact zone *(Khurmi Ch. 31, pp. 1106-1107)*.

![[15.13-14-worm-gear-proportions.webp|540]]
*Standard worm axial proportions (Table 31.3) and concave-face worm wheel cross-section showing pitch diameter $D_G$, throat diameter $D_T$, outside diameter $D_{OG}$, face radius $R_f$ and rim radius $R_r$ (from Khurmi Ch. 31, pp. 1106-1107).*

> [!info] Proportions for worms (Table 31.3, $p_c$ in mm)
> | Particular | Single and double start | Triple and quadruple start |
> |---|---|---|
> | Normal pressure angle $\phi$ | $14.5^\circ$ | $20^\circ$ |
> | Pitch diameter, worm integral with shaft | $2.35p_c + 10$ | $2.35p_c + 10$ |
> | Pitch diameter, worm bored to fit shaft | $2.4p_c + 28$ | $2.4p_c + 28$ |
> | Hub diameter | $1.66p_c + 25$ | $1.726p_c + 25$ |
> | Face length $L_W$ | $p_c(4.5 + 0.02T_W)$ | $p_c(4.5 + 0.02T_W)$ |
> | Depth of tooth $h$ | $0.686p_c$ | $0.623p_c$ |
> | Addendum $a$ | $0.318p_c$ | $0.286p_c$ |
>
> Empirical worm pitch diameter shortcuts: $D_W = \dfrac{x^{0.875}}{1.416}$ (with centre distance $x$ in mm) or $D_W \approx 3p_c$. Add **25 to 30 mm** to $L_W$ for grinding-wheel feed-mark allowance. *(Khurmi Ch. 31, pp. 1106-1107)*

> [!info] Proportions for worm gears (Table 31.4, $p_c$ in mm)
> | Particular | Single and double start | Triple and quadruple start |
> |---|---|---|
> | Outside diameter $D_{OG}$ | $D_G + 1.0135p_c$ | $D_G + 0.8903p_c$ |
> | Throat diameter $D_T$ | $D_G + 0.636p_c$ | $D_G + 0.572p_c$ |
> | Face width $b$ | $2.38p_c + 6.5$ | $2.15p_c + 5$ |
> | Radius of gear face $R_f$ | $0.882p_c + 14$ | $0.914p_c + 14$ |
> | Radius of gear rim $R_r$ | $2.2p_c + 14$ | $2.1p_c + 14$ |
>
> *(Khurmi Ch. 31, p. 1107)*

> [!tip] Quick fact
> An integral worm (machined directly on the shaft) has a smaller minimum pitch diameter ($2.35p_c + 10\ \text{mm}$) than a bored worm keyed onto a separate shaft ($2.4p_c + 28\ \text{mm}$) because a bored hub needs wall thickness around the keyway. A smaller $D_W$ raises the lead angle $\lambda$ and improves efficiency.

## 7. Efficiency and self-locking

Because the worm thread pushes the wheel tooth along an inclined helix, a worm drive obeys the exact same friction mechanics as a power screw turning under load. Every fraction of a degree added to the lead angle $\lambda$ turns more of the input torque into useful wheel rotation and less into sliding friction heat, up to a broad efficiency peak near $\lambda = 45^\circ - \phi_1/2$. Conversely, if the lead angle is very small (as on a single-start worm), sliding friction consumes more than half the input power, and reversing the torque from the wheel side wedges the thread tight so the load cannot fall backward.

Efficiency is the useful work delivered by the wheel divided by the work supplied to the worm *(Khurmi Ch. 31, p. 1107)*:

$$\eta = \frac{\tan\lambda\,(\cos\phi - \mu\tan\lambda)}{\cos\phi\tan\lambda + \mu}$$

![[15.13-15-worm-efficiency-curve.webp|520]]
*Worm gear efficiency against lead angle $\lambda$ for $\phi = 20^\circ$ across four friction coefficients with the $50\%$ self-locking boundary and Khurmi Example 31.1 marked.*

> [!info] Friction coefficient and square-thread shortcut
> - **Square-thread approximation** ($\phi = 0^\circ$):
>   $$\eta = \frac{\tan\lambda\,(1 - \mu\tan\lambda)}{\tan\lambda + \mu} = \frac{1 - \mu\tan\lambda}{1 + \mu/\tan\lambda} = \frac{\tan\lambda}{\tan(\lambda + \phi_1)}$$
>   where $\phi_1 = \tan^{-1}\mu$ is the friction angle.
> - **Rubbing (sliding) velocity** along the worm thread:
>   $$v_r = \frac{\pi D_W N_W}{\cos\lambda}\ \text{(m/min, with } D_W \text{ in m)} \qquad \text{US units: } v_r = \frac{\pi D_w n_w}{12\cos\lambda}\ \text{(fpm, with } D_w \text{ in in.)}$$
> - **Friction coefficient $\mu$ (Khurmi SI, $v_r$ in m/min):**
>   - $v_r < 10\ \text{m/min}$: take $\mu = 0.015$ (minimum $\mu \approx 0.015$ also occurs near $100$ to $165\ \text{m/min}$).
>   - $12$ to $180\ \text{m/min}$: $\mu = \dfrac{0.275}{v_r^{0.25}}$
>   - Above $180\ \text{m/min}$: $\mu = 0.025 + \dfrac{v_r}{18\,000}$
> - **Friction coefficient $f$ for bronze gear (Llovido US, $v_r$ in fpm):**
>   - $3 < v_r < 70\ \text{fpm}$: $f = \dfrac{0.155}{v_r^{0.2}}$
>   - $70 < v_r < 3000\ \text{fpm}$: $f = \dfrac{0.32}{v_r^{0.36}}$
> - **Convention note:** Llovido (p. 69) writes the normal pressure angle $\phi_n$ inside the efficiency formula, whereas Khurmi writes $\phi$ directly; at small-to-moderate $\lambda$ the two differ by less than $0.5\%$.
>
> *(Khurmi Ch. 31, pp. 1107-1108; Llovido, pp. 68-69)*

> [!tip] Quick fact
> A worm drive is **self-locking** (irreversible, meaning the wheel cannot back-drive the worm) whenever its efficiency is **below $50\%$** (equivalently $\lambda < \phi_1$). Self-locking is desirable in chain hoists and jacks to hold suspended loads, but dangerous in vehicle axles where engine braking requires smooth overhauling *(Khurmi Ch. 31, p. 1108)*.

> [!example] Worked Example 7. Lead angle, ratio and efficiency (Khurmi Example 31.1)
> A triple-threaded worm has a module of 6 mm and a pitch diameter of 50 mm. It drives a 30-tooth worm wheel with $14.5^\circ$ pressure angle and friction coefficient $\mu = 0.05$. Find the lead angle, velocity ratio, centre distance and efficiency. *(Khurmi Ch. 31, p. 1108)*
>
> **Basis.** $90^\circ$ shaft angle; triple start gives $n = 3$.
>
> **1. Lead angle**
> $$\tan\lambda = \frac{m\,n}{D_W} = \frac{6 \times 3}{50} = 0.36 \implies \lambda = 19.8^\circ$$
>
> **2. Velocity ratio and centre distance**
> $$V.R. = \frac{T_G}{n} = \frac{30}{3} = 10$$
> $$D_G = m T_G = 6 \times 30 = 180\ \text{mm} \qquad x = \frac{D_W + D_G}{2} = \frac{50 + 180}{2} = 115\ \text{mm}$$
>
> **3. Efficiency**
> $$\eta = \frac{0.36(\cos 14.5^\circ - 0.05 \times 0.36)}{\cos 14.5^\circ \times 0.36 + 0.05} = \frac{0.36(0.9501)}{0.3985} = 0.858 = 85.8\%$$
> Square-thread check: $\eta = \dfrac{1 - 0.05(0.36)}{1 + 0.05/0.36} = 0.862 \approx 86\%$.
>
> > [!success] Answer
> > $\lambda = 19.8^\circ$, $V.R. = 10$, $x = 115\ \text{mm}$, $\eta = 85.8\%$ (about $86\%$).

## 8. Strength and thermal rating of worm gears

### 8.1 Tooth strength and wear load

In a worm reducer, the hardened steel worm thread is backed by a continuous solid cylinder and is far stronger than the curved bronze teeth of the wheel. Tooth bending and surface pitting therefore always govern on the **worm wheel**, and Khurmi conservatively assumes that **one wheel tooth** carries the full tangential load *(Khurmi Ch. 31, p. 1109)*:

$$W_T = (\sigma_o C_v)\,b\,\pi m\,y \qquad C_v = \frac{6}{6 + v}$$

> [!info] Worm gear strength and wear checks
> - **Form factor** $y$ (evaluated at actual wheel teeth $T_G$): $y = 0.124 - \dfrac{0.684}{T_G}$ ($14.5^\circ$); $y = 0.154 - \dfrac{0.912}{T_G}$ ($20^\circ$).
> - **Dynamic load:** $W_D = W_T / C_v$ (sliding contact damps impact, so dynamic shock is milder than in spur gears; in US units, Llovido p. 68 uses $F_d = \dfrac{1200 + v_{mg}}{1200} F_t$ with wheel rim speed $v_{mg}$ in fpm).
> - **Static (endurance) load:** $W_S = \sigma_e\,b\,\pi m\,y$, with $\sigma_e = 84\ \text{MPa}$ (cast iron) or $168\ \text{MPa}$ (phosphor bronze).
> - **Wear load:** $W_w = D_G\,b\,K$ (no $\cos$ or ratio factor $Q$; US form $F_w = D_g b K_w$).
>
> **Table 31.5.** Load stress factor $K$ ($\text{N/mm}^2$) for lead angles up to $10^\circ$
>
> | Worm material | Worm gear material | $K$ ($\text{N/mm}^2$) |
> |---|---|---|
> | Steel (250 B.H.N.) | Phosphor bronze | $0.415$ |
> | Hardened steel | Cast iron | $0.345$ |
> | Hardened steel | Phosphor bronze | $0.550$ |
> | Hardened steel | Chilled phosphor bronze | $0.830$ |
> | Hardened steel | Antimony bronze | $0.830$ |
> | Cast iron | Phosphor bronze | $1.035$ |
>
> Increase $K$ by **$25\%$** for lead angles from $10^\circ$ to $25^\circ$, and by **$50\%$** for lead angles above $25^\circ$.
>
> *(Khurmi Ch. 31, pp. 1109-1110; Llovido, pp. 68-69)*

### 8.2 Heat dissipation

Because continuous sliding turns $(1 - \eta)$ of the input power into heat inside a compact oil-filled housing, many continuous-duty worm reducers hit their **thermal limit** before their teeth reach their bending or wear limit. If sump oil rises past $60^\circ\text{C}$, oil viscosity drops, the lubricating film breaks down and the bronze wheel scores rapidly. Steady-state temperature rise follows from balancing heat generated against heat dissipated through the housing *(Khurmi Ch. 31, p. 1110)*:

$$Q_g = P(1 - \eta) \qquad Q_d = A\,(t_2 - t_1)\,K$$

> [!info] Thermal rating and AGMA power limit
> - Setting $Q_g = Q_d$ gives the temperature rise $(t_2 - t_1)$, with average heat transfer coefficient $K = 378\ \text{W/(m}^2\cdot{}^\circ\text{C)}$ and combined projected area $A = \dfrac{\pi}{4}(D_W^2 + D_G^2)$ in $\text{m}^2$.
> - **Temperature limits:** rise $(t_2 - t_1)$ should stay within **$27$ to $38^\circ\text{C}$**; oil sump temperature must not exceed **$60^\circ\text{C}$**.
> - **AGMA continuous input power limit** (wheel speeds up to 2000 r.p.m.):
>   $$P = \frac{3650\,x^{1.7}}{V.R. + 5}\ \text{kW} \quad (x \text{ in metres})$$
>
> *(Khurmi Ch. 31, p. 1110)*

> [!tip] Quick fact
> Always check the units in the AGMA thermal formula: centre distance $x$ must be in **metres** (e.g., $x = 100\ \text{mm} = 0.1\ \text{m}$), and the result $P$ comes out directly in **kW**.

### 8.3 Forces on a worm and worm gear

Because the worm and wheel shafts sit at $90^\circ$, Newton's third law swaps the axial and tangential force labels between the two shafts: the force pushing the worm sideways along its axis is the exact same force turning the bronze wheel rim *(Khurmi Ch. 31, p. 1111)*.

![[15.13-11-worm-forces.webp|440]]
*Three orthogonal tooth forces acting on a worm: tangential $W_T$, axial thrust $W_A$ and radial separating force $W_R$ (Khurmi Ch. 31, Fig. 31.5, p. 1111).*

> [!info] Worm and gear force components
> - **Tangential force on the worm:** $W_T = \dfrac{2 T_W}{D_W}$, equal in magnitude to the **axial thrust on the worm gear**.
> - **Axial thrust on the worm:** $W_A = \dfrac{W_T}{\tan\lambda}$, equal in magnitude to the **tangential force on the worm gear** $\left(= \dfrac{2 T_G}{D_G}\right)$.
> - **Radial (separating) force:** $W_R = W_A\tan\phi$, identical in magnitude on both shafts and trying to push the worm and wheel apart.
> - **Friction-included US board forms (Llovido, p. 69):** given wheel driving force $F_t = 33\,000\,\text{hp}/v_{mg}$, worm tangential force is $W_t = F_t\dfrac{\cos\phi_n\sin\lambda + f\cos\lambda}{\cos\phi_n\cos\lambda - f\sin\lambda}$ and separating force is $S = \dfrac{F_t\sin\phi_n}{\cos\phi_n\cos\lambda - f\sin\lambda}$.
>
> On the worm shaft, $W_A$ and $W_R$ produce bending in the vertical plane while $W_T$ produces bending in the horizontal plane.
>
> *(Khurmi Ch. 31, p. 1111; Llovido, p. 69)*

> [!example] Worked Example 8. Forces and efficiency of a worm drive (Khurmi Example 31.2)
> A worm drive transmits 15 kW from 2000 r.p.m. to 75 r.p.m. The triple-threaded worm has 65 mm pitch diameter; the wheel has 90 teeth of 6 mm module and $20^\circ$ full-depth profile; friction coefficient $\mu = 0.10$. Find the tangential force on the worm, axial thrust, separating force and efficiency. *(Khurmi Ch. 31, pp. 1111-1112)*
>
> **Basis.** Idealized frictionless force-ratio relations $W_A = W_T/\tan\lambda$ and $W_R = W_A\tan\phi$ per Khurmi Art. 31.11.
>
> **1. Tangential force on the worm**
> $$T_W = \frac{15\,000 \times 60}{2\pi \times 2000} = 71.6\ \text{N}\cdot\text{m}$$
> $$W_T = \frac{2 T_W}{D_W} = \frac{71\,600}{32.5} = 2203\ \text{N}$$
>
> **2. Lead angle, axial thrust and separating force**
> $$\tan\lambda = \frac{m\,n}{D_W} = \frac{6 \times 3}{65} = 0.277 \implies \lambda = 15.5^\circ$$
> $$W_A = \frac{W_T}{\tan\lambda} = \frac{2203}{0.277} = 7953\ \text{N}$$
> $$W_R = W_A\tan 20^\circ = 7953(0.364) = 2895\ \text{N}$$
>
> **3. Efficiency**
> $$\eta = \frac{0.277(\cos 20^\circ - 0.10 \times 0.277)}{\cos 20^\circ \times 0.277 + 0.10} = \frac{0.2526}{0.3603} = 0.701 = 70.1\%$$
>
> > [!success] Answer
> > $W_T = 2203\ \text{N}$, $W_A = 7953\ \text{N}$, $W_R = 2895\ \text{N}$, $\eta = 70.1\%$.

### 8.4 Designing a worm drive

When power, shaft speeds, velocity ratio and **centre distance** $x$ are specified, the designer must select the lead angle $\lambda$, normal lead $l_N$ and number of starts $n$ so the worm and wheel fit cleanly inside the housing without wasting space. Expressing $D_W = l/(\pi\tan\lambda)$ and $D_G = (V.R.\,l)/\pi$ writes the centre distance directly in terms of lead and lead angle *(Khurmi Ch. 31, pp. 1112-1113)*:

$$x = \frac{D_W + D_G}{2} = \frac{l}{2\pi}\left(\cot\lambda + V.R.\right) \qquad \frac{x}{l_N} = \frac{1}{2\pi}\left(\frac{1}{\sin\lambda} + \frac{V.R.}{\cos\lambda}\right)$$

![[15.13-12-worm-centre-distance.webp|320]]
*Centre distance $x$ of a worm and worm gear pair in terms of pitch diameters $D_W$, $D_G$, lead $l$ and lead angle $\lambda$ (Khurmi Ch. 31, Fig. 31.6, p. 1112).*

![[15.13-13-worm-design-curves.webp|440]]
*Worm gear design curves plotting $x/l_N$ against lead angle $\lambda$ across velocity ratios, where each curve minimum marks the optimal lead angle (Khurmi Ch. 31, Fig. 31.7, p. 1113).*

> [!info] Optimal lead angle for minimum centre distance
> Differentiating $x/l_N$ with respect to $\lambda$ and setting $d(x/l_N)/d\lambda = 0$ locates the lowest point of each curve in Fig. 31.7, which gives the **minimum centre distance for a given normal lead** (or the strongest maximum lead for a fixed centre distance):
> $$V.R. = \cot^3\lambda$$
>
> *(Khurmi Ch. 31, p. 1113)*

> [!example] Worked Example 9. Full design of a 12 : 1 worm drive (Khurmi Example 31.3)
> Design a $20^\circ$ involute worm and wheel to transmit 10 kW with the worm at 1400 r.p.m., speed reduction 12 : 1 and centre distance 225 mm. *(Khurmi Ch. 31, pp. 1113-1119)*
>
> **Basis.** Hardened steel worm on phosphor-bronze wheel ($\sigma_o = 84\ \text{MPa}$, $\sigma_e = 168\ \text{MPa}$, $K = 0.55\ \text{N/mm}^2$); 25% overload factor for thermal and shaft checks; allowable shaft shear stress $\tau = 50\ \text{MPa}$.
>
> **1. Optimal lead angle, lead and standard module**
> $$\cot^3\lambda = 12 \implies \cot\lambda = 2.29 \implies \lambda = 23.6^\circ$$
> $$\frac{x}{l_N} = \frac{1}{2\pi}\left(\frac{1}{\sin 23.6^\circ} + \frac{12}{\cos 23.6^\circ}\right) = 2.5$$
> $$l_N = \frac{225}{2.5} = 90\ \text{mm} \qquad l = \frac{90}{\cos 23.6^\circ} = 98.2\ \text{mm}$$
> From Table 31.2, $V.R. = 12$ uses **$n = 4$ starts**.
> $$p_a = \frac{98.2}{4} = 24.55\ \text{mm} \qquad m = \frac{24.55}{\pi} = 7.8\ \text{mm} \rightarrow \mathbf{8\ \text{mm}}$$
> Recalculating at $m = 8\ \text{mm}$: $p_a = 25.13\ \text{mm}$, $l = 100.5\ \text{mm}$, $l_N = 92\ \text{mm}$, actual centre distance $x = 229\ \text{mm}$.[^ex313]
>
> **2. Worm and wheel proportions (Tables 31.3 and 31.4)**
> $$D_W = \frac{l}{\pi\tan 23.6^\circ} = 73.24\ \text{mm} \qquad L_W = 25.136(4.5 + 0.02 \times 4) = 115\ \text{mm} \rightarrow 140\ \text{mm}\ (\text{with grinding allowance})$$
> $$h = 0.623p_c = 15.66\ \text{mm} \qquad a = 0.286p_c = 7.2\ \text{mm} \qquad D_{OW} = 73.24 + 2(7.2) = 87.64\ \text{mm}$$
> $$T_G = 12 \times 4 = 48 \qquad D_G = 8 \times 48 = 384\ \text{mm}$$
> $$D_{OG} = 384 + 0.8903p_c = 406.4\ \text{mm} \qquad D_T = 384 + 0.572p_c = 398.4\ \text{mm} \qquad b = 2.15p_c + 5 = 59\ \text{mm}$$
>
> **3. Strength and wear checks on the bronze wheel**
> $$N_G = \frac{1400}{12} = 116.7\ \text{r.p.m.} \qquad T_G = \frac{10\,000 \times 60}{2\pi(116.7)} = 818.2\ \text{N}\cdot\text{m}$$
> $$W_T = \frac{2(818.2)}{0.384} = 4260\ \text{N} \qquad v = \frac{\pi(0.384)(116.7)}{60} = 2.35\ \text{m/s} \qquad C_v = \frac{6}{6 + 2.35} = 0.72$$
> $$y = 0.154 - \frac{0.912}{48} = 0.135$$
> $$\text{Design } W_T = (84 \times 0.72)(59)\pi(8)(0.135) = 12\,110\ \text{N} \qquad W_D = \frac{12\,110}{0.72} = 16\,820\ \text{N}$$
> $$W_S = 168(59)\pi(8)(0.135) = 33\,635\ \text{N} \qquad W_w = 384 \times 59 \times 0.55 = 12\,461\ \text{N}$$
> All allowable loads exceed the transmitted load of $4260\ \text{N}$.
>
> **4. Thermal check (with 25% overload)**
> $$v_r = \frac{\pi(0.07324)(1400)}{\cos 23.6^\circ} = 351.6\ \text{m/min} \qquad \mu = 0.025 + \frac{351.6}{18\,000} = 0.0445 \implies \phi_1 = 2.55^\circ$$
> $$\eta = \frac{\tan 23.6^\circ}{\tan(23.6^\circ + 2.55^\circ)} = 0.89 \qquad Q_g = 1.25(10\,000)(1 - 0.89) = 1375\ \text{W}$$
> $$A = \frac{\pi}{4}(73.24^2 + 384^2) = 120\,041\ \text{mm}^2 = 0.12\ \text{m}^2 \qquad Q_d = 0.12 \times 378\,(t_2 - t_1) = 45.4\,(t_2 - t_1)$$
> $$t_2 - t_1 = \frac{1375}{45.4} = 30.3^\circ\text{C} \quad (\text{within } 27 \text{ to } 38^\circ\text{C})$$
>
> **5. Shafts** (Khurmi results with 25% overload, $\tau = 50\ \text{MPa}$): worm shaft **$35\ \text{mm}$** ($W_T = 2622\ \text{N}$, $W_A = 5328\ \text{N}$, $W_R = 1940\ \text{N}$); gear shaft **$50\ \text{mm}$**.
>
> > [!success] Answer
> > $\lambda = 23.6^\circ$, $n = 4$ starts, $m = 8\ \text{mm}$, $D_W = 73.24\ \text{mm}$, $D_G = 384\ \text{mm}$, $b = 59\ \text{mm}$, $L_W = 140\ \text{mm}$, $\eta = 89\%$, temperature rise $30.3^\circ\text{C}$, worm shaft $35\ \text{mm}$, gear shaft $50\ \text{mm}$.

> [!example] Worked Example 10. Small worm reducer checked by power rating (Khurmi Example 31.4)
> Design a worm speed reducer for 1.1 kW with velocity ratio 27, hardened steel worm running at 1440 r.p.m., phosphor-bronze wheel and $20^\circ$ involute teeth. *(Khurmi Ch. 31, pp. 1120-1122)*
>
> **Basis.** Trial centre distance $x = 100\ \text{mm}$; $D_W = x^{0.875}/1.416$; face width $b = 0.73 D_W$; compare each load check converted to power $P = W v$.
>
> **1. Trial geometry**
> $$D_W = \frac{100^{0.875}}{1.416} = 39.7\ \text{mm} \rightarrow 40\ \text{mm} \qquad D_G = 2x - D_W = 160\ \text{mm}$$
> Ratio 27 uses **double start** ($n = 2$), so $T_G = 2 \times 27 = 54$.
> $$p_c = \frac{\pi(160)}{54} = 9.3\ \text{mm} \qquad m = \frac{9.3}{\pi} = 2.96\ \text{mm} \rightarrow \mathbf{3\ \text{mm}}$$
> $$D_G = 3 \times 54 = 162\ \text{mm} \qquad D_W = 200 - 162 = 38\ \text{mm} \qquad b = 0.73(38) = 27.7\ \text{mm} \rightarrow \mathbf{28\ \text{mm}}$$
>
> **2. Power capacity checks**
> $$N_G = \frac{1440}{27} = 53.3\ \text{r.p.m.} \qquad v = \frac{\pi(0.162)(53.3)}{60} = 0.452\ \text{m/s} \qquad C_v = \frac{6}{6.452} = 0.93$$
> $$y = 0.154 - \frac{0.912}{54} = 0.137$$
>
> | Check | Load (N) | Power $= W \times v$ (kW) |
> |---|---|---|
> | Tangential, $(84)(0.93)(28)\pi(3)(0.137)$ | $2825$ | $1.277$ |
> | Dynamic, $W_T/C_v$ | $3038$ | $1.373$ |
> | Static, $168(28)\pi(3)(0.137)$ | $6075$ | $2.746$ |
> | Wear, $162 \times 28 \times 0.55$ | $2495$ | $1.128$ |
> | Heat, AGMA $P = 3650(0.1)^{1.7}/(27 + 5)$ | N/A | $2.27$ |
>
> > [!success] Answer
> > Every check exceeds the required $1.1\ \text{kW}$, so the reducer is safe; the **wear load ($1.128\ \text{kW}$)** is the tightest constraint.

## 9. Self-checks

> [!question]- 1. Write the formative number of teeth for a helical gear and for a bevel gear, and explain why both are larger than the actual tooth count.
> > [!success]- Answer
> > Helical: $T_E = T/\cos^3\alpha$ ($\alpha$ = helix angle), from the normal-plane elliptical curvature radius. Bevel: $T_E = T\sec\theta_P = T/\cos\theta_P$ ($\theta_P$ = pitch angle), from developing Tredgold's back cone. Because cosine is less than 1, both virtual gears have more teeth and stronger root profiles than the real tooth count.

> [!question]- 2. Why is herringbone gearing used, and what limits the helix angle of a single helical gear?
> > [!success]- Answer
> > Two opposite helices on one wheel cancel axial thrust internally. On a single helical gear, axial thrust $W_A = W_T\tan\alpha$ grows rapidly with $\alpha$, so single helical angles are kept to $20^\circ$ to $35^\circ$ (up to $45^\circ$ for double helical).

> [!question]- 3. What is the minimum face width of a helical gear, and why is the 15 percent margin required?
> > [!success]- Answer
> > $b_{\min} = 1.15\pi m/\tan\alpha$ (herringbone: $2.3\pi m/\tan\alpha$). The 15 percent overlap margin ensures the circumferential tooth advance exceeds one circular pitch so more than one tooth pair stays in contact continuously.

> [!question]- 4. Distinguish mitre, angular, crown, Zerol and hypoid bevel gears.
> > [!success]- Answer
> > Mitre: equal bevel gears on $90^\circ$ shafts. Angular: intersecting shafts at an angle other than $90^\circ$. Crown: pitch angle of $90^\circ$ (bevel equivalent of a rack). Zerol: curved teeth with zero spiral angle. Hypoid: spiral-like curved teeth on offset, non-intersecting shafts with hyperboloid pitch surfaces.

> [!question]- 5. What are the face angle and root angle of a bevel gear?
> > [!success]- Answer
> > Face angle equals pitch angle plus addendum angle ($\theta_P + \alpha$). Root angle equals pitch angle minus dedendum angle ($\theta_P - \beta$).

> [!question]- 6. On a $90^\circ$ bevel pinion, which force is axial and which is radial, and where do they act?
> > [!success]- Answer
> > Axial thrust $W_{RH} = W_T\tan\phi\sin\theta_{P1}$; radial load $W_{RV} = W_T\tan\phi\cos\theta_{P1}$. Both act at the mean radius $R_m = (D_P/2)(L - b/2)/L$, and they swap roles on the mating gear shaft.

> [!question]- 7. How are velocity ratio, worm starts and wheel teeth related, and why does changing $D_W$ not change $V.R.$?
> > [!success]- Answer
> > $V.R. = N_W/N_G = T_G/n$. One revolution of the worm advances the wheel by $n$ teeth regardless of worm diameter; changing $D_W$ alters lead angle $\lambda$ and efficiency instead.

> [!question]- 8. When is a worm drive self-locking, and why is phosphor bronze paired with hardened steel?
> > [!success]- Answer
> > A worm drive is self-locking when efficiency drops below $50\%$ ($\lambda < \phi_1$). Under that condition the wheel cannot back-drive the worm. Hardened steel against phosphor bronze lowers sliding friction, prevents galling under continuous sliding and concentrates wear on the replaceable bronze rim.

> [!question]- 9. A worm reducer runs too hot in continuous service. What thermal limit does the book check?
> > [!success]- Answer
> > Balance heat generated $Q_g = P(1 - \eta)$ against heat dissipated $Q_d = A(t_2 - t_1)K$ with $K = 378\ \text{W/(m}^2\cdot{}^\circ\text{C)}$. Temperature rise must stay within $27$ to $38^\circ\text{C}$ and sump oil temperature below $60^\circ\text{C}$.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1. Helical gear geometry and thrust
- **Spot it:** "helix angle", "normal module", "end thrust", "axial load", "formative teeth", "crossed helical".
- **3-Minute Steps:** 1) $p_N = p_c\cos\alpha$; $\tan\phi_N = \tan\phi\cos\alpha$. 2) $T_E = T/\cos^3\alpha$. 3) $W_T = 2T/D$; $W_A = W_T\tan\alpha$. 4) $b_{\min} = 1.15\pi m/\tan\alpha$ if not given. 5) For $90^\circ$ crossed helical: $m_w = D_2\tan\psi_1/D_1$.
- **Traps & conventions:** Cube on cosine for helical ($T/\cos^3\alpha$), first power for bevel ($T/\cos\theta_P$); a hob fixes the normal module, whereas a Fellows shaper fixes the transverse module.
- **Sanity check:** For $\alpha < 45^\circ$, axial thrust $W_A$ must be smaller than tangential load $W_T$.

### Pattern 2. Helical or bevel module by Lewis equation
- **Spot it:** "determine a suitable module", "face width as a multiple of pitch", "design the gear pair".
- **3-Minute Steps:** 1) Compare $\sigma_o y'$ for pinion and gear to find the weaker wheel. 2) Express $W_T$, $b$ and $v$ in terms of $m$. 3) Write $W_T = (\sigma_o C_v)b\pi m y'$ (multiply by $(L - b)/L$ for bevel). 4) Solve by hit and trial and round up to a standard module. 5) Check wear load.
- **Traps & conventions:** Always design the weaker wheel (smaller $\sigma_o y'$); match $v$ units (m/s vs m/min) to the given $C_v$ formula; $b = 3p_N$ means $3\pi m\cos\alpha$.
- **Sanity check:** Industrial gear modules typically land between $2$ and $12\ \text{mm}$.

### Pattern 3. Bevel gear angles and blank dimensions
- **Spot it:** "pitch angle", "cone distance", "outside diameter", "face angle", "mitre".
- **3-Minute Steps:** 1) At $90^\circ$: $\tan\theta_{P1} = T_P/T_G$, $\theta_{P2} = 90^\circ - \theta_{P1}$. 2) $L = D_P/(2\sin\theta_{P1})$. 3) $D_O = D_P + 2a\cos\theta_P$. 4) Face angle $= \theta_P + \tan^{-1}(a/L)$.
- **Traps & conventions:** The pinion always gets the smaller pitch angle; standard bevel proportions are $a = 1.0m$ and $d = 1.2m$.
- **Sanity check:** $\theta_{P1} + \theta_{P2}$ must equal the shaft angle $\theta_S$.

### Pattern 4. Bevel gear forces and shaft sizing
- **Spot it:** "axial thrust on the pinion shaft", "bearing loads", "overhang", "shaft diameter".
- **3-Minute Steps:** 1) $R_m = (D_P/2)(L - b/2)/L$. 2) $W_T = T/R_m$. 3) $W_{RH} = W_T\tan\phi\sin\theta_{P1}$; $W_{RV} = W_T\tan\phi\cos\theta_{P1}$. 4) $M_1 = W_{RV}\times\text{overhang} - W_{RH}R_m$; $M_2 = W_T\times\text{overhang}$; $T_e = \sqrt{M^2 + T^2}$; solve $d$.
- **Traps & conventions:** Forces act at the mean radius $R_m$; the axial moment $W_{RH}R_m$ subtracts from $W_{RV}\times\text{overhang}$.
- **Sanity check:** When $\theta_{P1} < 45^\circ$, pinion axial thrust $W_{RH}$ is smaller than radial load $W_{RV}$.

### Pattern 5. Worm lead angle and velocity ratio
- **Spot it:** "lead angle", "starts", "triple-threaded", "velocity ratio", "centre distance".
- **3-Minute Steps:** 1) $\tan\lambda = mn/D_W = l/(\pi D_W)$. 2) $V.R. = T_G/n = N_W/N_G$. 3) $D_G = mT_G$; $x = (D_W + D_G)/2$.
- **Traps & conventions:** Lead is $l = p_a n$, not $p_a$; worm helix angle is $90^\circ - \lambda$; $V.R.$ is $T_G/n$, never $D_G/D_W$.
- **Sanity check:** Practical lead angles sit between $9^\circ$ and $45^\circ$.

### Pattern 6. Worm efficiency and self-locking
- **Spot it:** "efficiency of worm gearing", "overhauling", "self-locking", "rubbing speed".
- **3-Minute Steps:** 1) Compute $v_r = \pi D_W N_W/\cos\lambda$ to get $\mu$ if not given. 2) $\eta = \tan\lambda(\cos\phi - \mu\tan\lambda)/(\cos\phi\tan\lambda + \mu)$. 3) Self-locking holds if $\eta < 50\%$.
- **Traps & conventions:** Square-thread shortcut is $\eta = \tan\lambda/\tan(\lambda + \phi_1)$; check whether the problem uses Khurmi's $\phi$ or Llovido's normal pressure angle $\phi_n$.
- **Sanity check:** Efficiency rises sharply with lead angle (roughly $70\%$ at $15^\circ$, $86\%$ at $20^\circ$, $89\%$ at $24^\circ$).

### Pattern 7. Worm tooth forces
- **Spot it:** "axial thrust on the worm", "separating force", "tangential force on the worm".
- **3-Minute Steps:** 1) $W_T = 2T_W/D_W$. 2) $W_A = W_T/\tan\lambda$. 3) $W_R = W_A\tan\phi$.
- **Traps & conventions:** Worm axial thrust equals wheel tangential force, and worm tangential force equals wheel axial thrust.
- **Sanity check:** Because $\tan\lambda$ is small, axial thrust $W_A$ on the worm is much larger than tangential force $W_T$.

### Pattern 8. Worm heat dissipation and wear load
- **Spot it:** "temperature rise", "wear load", "check for heat", "AGMA thermal power".
- **3-Minute Steps:** 1) $W_w = D_G b K$ (adjust $K$ by $+25\%$ or $+50\%$ for $\lambda > 10^\circ$). 2) $Q_g = P(1 - \eta)$. 3) $Q_d = A\,\Delta t\,(378)$ with $A = \frac{\pi}{4}(D_W^2 + D_G^2)$ in $\text{m}^2$; $\Delta t = Q_g/Q_d$. 4) Or AGMA limit $P = 3650x^{1.7}/(V.R. + 5)$ with $x$ in metres.
- **Traps & conventions:** $A$ includes both worm and wheel projected areas; $x$ in AGMA power must be entered in metres.
- **Sanity check:** Safe steady-state temperature rise $\Delta t$ sits near $27$ to $38^\circ\text{C}$.

## Appendix A. Formula sheet

| Quantity | Formula |
|---|---|
| Normal pitch and pressure angle (helical) | $p_N = p_c\cos\alpha$, $p_c = \pi m$; $\tan\phi_N = \tan\phi\cos\alpha$ |
| Axial pitch (US/AGMA helical) | $P_a = p_c/\tan\alpha = \pi/(P_d\tan\psi)$ |
| Helical axial thrust | $W_A = W_T\tan\alpha$ |
| Helical minimum face width | $b_{\min} = 1.15\pi m/\tan\alpha$ (herringbone $2.3\pi m/\tan\alpha$) |
| Crossed helical ($90^\circ$) | $m_w = D_2\tan\psi_1/D_1$; $e = (\cos\phi_n - f\cot\psi_1)/(\cos\phi_n + f\tan\psi_1)$ |
| Formative teeth | Helical: $T_E = T/\cos^3\alpha$; Bevel: $T_E = T\sec\theta_P = T/\cos\theta_P$ |
| Helical Lewis and wear | $W_T = (\sigma_o C_v)b\pi m y'$; $W_w = D_P b Q K/\cos^2\alpha$ |
| Bevel pitch angle | $\tan\theta_{P1} = \sin\theta_S/(V.R. + \cos\theta_S)$; at $90^\circ$, $\tan\theta_{P1} = 1/V.R. = T_P/T_G$ |
| Bevel cone distance and outside dia. | $L = D_P/(2\sin\theta_{P1})$; $D_O = D_P + 2a\cos\theta_P$ |
| Bevel Lewis and wear | $W_T = (\sigma_o C_v)b\pi m y'(L - b)/L$; $W_w = D_P b Q K/\cos\theta_{P1}$ |
| Bevel mean radius and forces | $R_m = (D_P/2)(L - b/2)/L$; $W_{RH} = W_T\tan\phi\sin\theta_{P1}$; $W_{RV} = W_T\tan\phi\cos\theta_{P1}$ |
| Worm lead, lead angle and ratio | $l = p_a n$; $\tan\lambda = l/(\pi D_W) = mn/D_W$; $V.R. = N_W/N_G = T_G/n$ |
| Worm efficiency | $\eta = \tan\lambda(\cos\phi - \mu\tan\lambda)/(\cos\phi\tan\lambda + \mu)$; square thread $\tan\lambda/\tan(\lambda + \phi_1)$ |
| Worm rubbing speed and friction (SI) | $v_r = \pi D_W N_W/\cos\lambda$; $\mu = 0.275/v_r^{0.25}$ ($12$-$180$ m/min); $\mu = 0.025 + v_r/18\,000$ ($>180$) |
| Worm friction (US bronze) | $f = 0.155/v_r^{0.2}$ ($3$-$70$ fpm); $f = 0.32/v_r^{0.36}$ ($70$-$3000$ fpm) |
| Worm tooth forces | $W_T = 2T_W/D_W$; $W_A = W_T/\tan\lambda$; $W_R = W_A\tan\phi$ |
| Worm gear strength and wear | $W_T = (\sigma_o C_v)b\pi m y$; $W_S = \sigma_e b\pi m y$; $W_w = D_G b K$ |
| Worm heat balance and AGMA power | $Q_g = P(1 - \eta)$; $Q_d = A\,\Delta t\,K$ ($K = 378\ \text{W/(m}^2\cdot{}^\circ\text{C)}$); $P = 3650x^{1.7}/(V.R. + 5)$ |
| Optimal worm lead angle and centre dist. | $V.R. = \cot^3\lambda$; $x = \dfrac{l}{2\pi}(\cot\lambda + V.R.)$ |

## Appendix B. Board traps

1. **Formative-teeth exponent:** helical gears use $\cos^3\alpha$ in the denominator, whereas bevel gears use $\cos\theta_P$ to the first power.
2. **Helical hand and thrust:** single helical gears generate axial thrust and need thrust bearings; herringbone gears cancel thrust internally. Parallel-shaft helical pairs always mesh right-hand with left-hand.
3. **Hob vs. shaper module:** a standard hob cuts the standard module and pressure angle in the **normal plane**; a Fellows gear shaper cuts them in the **transverse plane**.
4. **Axial pitch convention split:** Khurmi labels transverse circular pitch as $p_c$ (calling it axial pitch in Ch. 29), while Llovido/AGMA defines axial pitch as $P_a = P_c/\tan\psi$. Both yield the same minimum face width $b_{\min} = 1.15\pi m/\tan\alpha$.
5. **Bevel face and root angles:** face angle is pitch angle **plus** addendum angle; root angle is pitch angle **minus** dedendum angle.
6. **Bevel face width and force location:** keep $b$ within $6.3m$ to $9.5m$ and $b \le L/3$; always apply bevel tooth forces at the **mean radius** $R_m$ rather than at the large end.
7. **Bevel force swap at $90^\circ$:** pinion axial thrust equals gear radial load, and pinion radial load equals gear axial thrust.
8. **Zerol vs. hypoid:** Zerol bevel gears still connect intersecting shafts (curved teeth with zero spiral angle), whereas hypoid gears connect **offset, non-intersecting** shafts.
9. **Worm lead vs. axial pitch:** lead is $l = p_a n$, not $p_a$; worm helix angle and lead angle sum to $90^\circ$ ($\alpha_W + \lambda = 90^\circ$).
10. **Worm velocity ratio:** $V.R. = T_G/n$, not $D_G/D_W$.
11. **Self-locking threshold:** worm efficiency below **$50\%$** means self-locking; efficiency increases as lead angle increases up toward $45^\circ$.
12. **Worm force swap:** worm tangential force equals wheel axial thrust, and worm axial thrust equals wheel tangential force.
13. **Worm wear factor $K$ adjustment:** Table 31.5 values apply up to $\lambda = 10^\circ$; raise $K$ by $25\%$ for $10^\circ$ to $25^\circ$ and by $50\%$ above $25^\circ$.
14. **Weakest element and thermal ceiling:** the bronze worm wheel always governs tooth strength; keep oil temperature rise within $27$ to $38^\circ\text{C}$ and sump oil under $60^\circ\text{C}$.

## Appendix C. Source index

### 1. Khurmi and Gupta (Chapters 29 to 31)

Printed pages are the book's own; the PDF page is 21 higher.

| Printed page | Book content | Pack section |
|---|---|---|
| 1066-1068 | Arts. 29.1 to 29.5: introduction, terms, face width, formative teeth, proportions; Figs. 29.1, 29.2 | 1 |
| 1069 | Art. 29.6: strength, dynamic load and wear of helical gears | 1 |
| 1069-1078 | Examples 29.1 to 29.3 | 1 (Examples 1 to 3) |
| 1078-1079 | Exercises and objective questions | not used |
| 1080-1083 | Arts. 30.1 to 30.3: introduction, classification, terms; Figs. 30.1 to 30.3 | 2 |
| 1084-1086 | Arts. 30.4 to 30.6: pitch angle, proportions, Tredgold's approximation; Fig. 30.4 | 3 |
| 1086-1089 | Arts. 30.7 to 30.9: strength, forces, shaft design; Fig. 30.5 | 4 |
| 1089-1091 | Example 30.1 | 4 (Example 4) |
| 1091-1093 | Example 30.2 | 4 (not worked; same method as 30.3) |
| 1093-1099 | Examples 30.3 and 30.4 | 4 (Examples 5 and 6) |
| 1099 | Exercises and questions | not used |
| 1101-1103 | Arts. 31.1 to 31.3: introduction, worm and wheel types; Figs. 31.1, 31.2 | 5 |
| 1103-1106 | Art. 31.4: worm terms, lead angle, starts; Figs. 31.3, 31.4; Tables 31.1, 31.2 | 5 |
| 1106-1107 | Arts. 31.5 and 31.6: worm and worm gear proportions; Tables 31.3, 31.4 | 6 |
| 1107-1109 | Art. 31.7: efficiency and self-locking; Example 31.1 | 7 (Example 7) |
| 1109-1110 | Arts. 31.8 and 31.9: tooth strength and wear; Table 31.5 | 8 |
| 1110-1112 | Arts. 31.10 and 31.11: heat dissipation and forces; Fig. 31.5; Example 31.2 | 8 (Example 8) |
| 1112-1120 | Art. 31.12: worm drive design; Figs. 31.6, 31.7; Example 31.3 | 8 (Example 9) |
| 1120-1122 | Example 31.4 | 8 (Example 10) |
| 1123-1124 | Exercises and objective questions | not used |

### 2. Agerico U. Llovido (Sections M to O)

| Reviewer page | Content | Pack section |
|---|---|---|
| 61-62 | Section M: helical definitions, axial pitch $P_a$, face contact ratio, US dynamic/wear equations, crossed helical gears and $90^\circ$ efficiency | 1 |
| 63-66 | Section N: bevel terms, spiral/Zerol/hypoid definitions, US proportions, exact bevel factor, AGMA dynamic/strength/wear equations | 2, 3, 4 |
| 67-69 | Section O: worm terms, normal pressure angle relation, US dynamic load, bronze friction formulas and friction-included tooth forces | 5, 7, 8 |

### 3. Figure inventory (`.webp` in `Images/`)

| Figure file | Pack section | Source / basis |
|---|---|---|
| `15.13-01-helical-gear-nomenclature.webp` | 1.1 | Khurmi Ch. 29, Fig. 29.1, p. 1067 |
| `15.13-02-helical-face-width.webp` | 1.2 | Khurmi Ch. 29, Fig. 29.2, p. 1067 |
| `15.13-03-bevel-classification.webp` | 2 | Khurmi Ch. 30, Fig. 30.2, p. 1082 |
| `15.13-04-bevel-terms.webp` | 2 | Khurmi Ch. 30, Fig. 30.3, p. 1082 |
| `15.13-05-formative-back-cone.webp` | 3 | Khurmi Ch. 30, Fig. 30.4, p. 1085 |
| `15.13-06-bevel-forces.webp` | 4.2 | Khurmi Ch. 30, Fig. 30.5, p. 1088 |
| `15.13-07-worm-types.webp` | 5 | Khurmi Ch. 31, Fig. 31.1, p. 1102 |
| `15.13-08-worm-gear-types.webp` | 5 | Khurmi Ch. 31, Fig. 31.2, p. 1102 |
| `15.13-09-worm-and-gear-terms.webp` | 5 | Khurmi Ch. 31, Fig. 31.3, p. 1103 |
| `15.13-10-lead-triangle.webp` | 5 | Khurmi Ch. 31, Fig. 31.4, p. 1104 |
| `15.13-11-worm-forces.webp` | 8.3 | Khurmi Ch. 31, Fig. 31.5, p. 1111 |
| `15.13-12-worm-centre-distance.webp` | 8.4 | Khurmi Ch. 31, Fig. 31.6, p. 1112 |
| `15.13-13-worm-design-curves.webp` | 8.4 | Khurmi Ch. 31, Fig. 31.7, p. 1113 |
| `15.13-14-worm-gear-proportions.webp` | 6 | Generated schematic from Khurmi Ch. 31, Tables 31.3 and 31.4, pp. 1106-1107 |
| `15.13-15-worm-efficiency-curve.webp` | 7 | Computed matplotlib plot from Khurmi Ch. 31, Art. 31.7 and Example 31.1, pp. 1107-1108 |

[^ex293]: In Example 29.3 the book's own equation gives $m = 4.75\ \text{mm}$, which would round to the standard $5\ \text{mm}$, but Khurmi takes $6\ \text{mm}$ and carries that value through the rest of the design. The pack follows the book's $6\ \text{mm}$ so the later numbers (loads of $1621\ \text{N}$ and $935\ \text{N}$, shaft $35\ \text{mm}$) match. A board answer with $5\ \text{mm}$ would also be defensible.

[^ex303]: In Example 30.3 the book computes the wear load as $D_P b Q K = 11\,910\ \text{N}$ and omits the division by $\cos\theta_{P1}$, which its own formula (Art. 30.7, note 5) and Example 30.2 both include. Dividing by $\cos 19.3^\circ = 0.944$ gives about $12\,660\ \text{N}$. The safety conclusion ($W_w > W_D$) does not change.

[^ex313]: In Example 31.3 the book rounds $x/l_N = 2.48$ up to $2.5$, which yields $l_N = 90\ \text{mm}$ against the exact $90.7\ \text{mm}$. At the standard module of $8\ \text{mm}$, the resulting centre distance is about $229\ \text{mm}$ (the book prints $230\ \text{mm}$) versus the $225\ \text{mm}$ specified, which is the normal consequence of rounding up to a standard module.
