---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Machine Design 2
topic: "Bearings & lubrication"
subtopic:
  - Rolling-element bearings
  - Bearing types & selection
concepts:
  - rolling against sliding contact bearings
  - radial and thrust ball bearings, roller bearings
  - deep groove, filling notch, angular contact, double row, self-aligning
  - cylindrical, spherical, needle and tapered rollers
  - bearing numbers, bore code, extra light, light, medium and heavy series
  - basic static load rating, static equivalent load
  - rating life, median life, life in hours
  - basic dynamic load rating, dynamic equivalent load, X, Y and V factors
  - L = (C/W)^k, k = 3 for balls and 10/3 for rollers
  - service factor and selection from the catalogue
  - cyclic loads and speeds, cubic mean load
  - Weibull reliability, system reliability
  - materials, mounting fits, and lubrication of rolling bearings
sources:
  - "Khurmi and Gupta, A Textbook of Machine Design, Ch. 27 Rolling Contact Bearings, pp. 996-1020"
  - "Faires, Design of Machine Elements (4th ed.), Section 10 Ball and Roller Bearings (Solution Manual pp. 618-621)"
  - "Llovido (2012), Machine Design Reviewer, Section R Bearings, pp. 76-80"
  - "AERC Day 34 Handout, Section IV Bearings, pp. 5-6"
status: unread
board-subject: MD
tags:
  - machine-design-2
  - reading-pack
  - bearings
  - rolling-bearings
semester: 4th Year - 2nd Semester
needs:
  - "[[Variable Stresses and Fatigue]]"
  - "[[Shaft Design]]"
---
# Rolling Contact Bearings

> [!abstract] Overview
> - **Section 1** compares rolling and sliding contact bearings in starting friction and service trade-offs.
> - **Section 2** classifies radial ball, thrust ball, and roller bearing types by geometry and load path.
> - **Section 3** decodes international bearing numbers, bore codes, and load series.
> - **Section 4** defines basic static load rating $C_0$ and static equivalent load $W_{0R}$ against brinelling.
> - **Section 5** explains fatigue scatter, rating life $L_{10}$, median life $L_{50}$, and design life tables.
> - **Section 6** covers basic dynamic load rating $C$, the load-life law $L = (C/W)^k$, equivalent load $W = XVW_R + YW_A$, and the Faires board symbol bridge (Example 1).
> - **Section 7** walks through two-pass radial ball bearing selection with service factors $K_S$ (Examples 2 and 3).
> - **Section 8** treats variable loads and speeds through Miner's rule and cubic mean load (Examples 4 and 5).
> - **Section 9** extends life sizing to reliabilities above 90% and multi-bearing systems (Examples 6 to 8).
> - **Section 10** covers bearing steel, fixed-versus-fixed-versus-floating shaft mounting and lubrication limits.

**Sources.** The primary text is Khurmi and Gupta, *A Textbook of Machine Design*, Chapter 27, cited as *(Khurmi Ch. 27, p. n)* using the book's printed page numbers. Example numbers match the book, with two end-of-chapter exercises worked and marked. Cross-referenced Philippine board conventions come from Faires, *Design of Machine Elements* (4th ed., Section 10), Llovido's *Machine Design Reviewer* (Section R), and AERC Day 34 (Section IV).

**How to read this pack.** Nearly every rolling bearing calculation follows one chain: compute the **equivalent dynamic load** $W$, apply the **service factor** $K_S$, convert the required life into **millions of revolutions** ($L = 60\,N\,L_H$), evaluate $C = W\,(L/10^6)^{1/k}$, and pick a catalogue bearing whose dynamic rating equals or exceeds $C$. Sections 6 through 9 build that chain; Sections 1 through 5 and Section 10 supply the hardware and failure physics behind it.

**Assumed background.** Radial and axial shaft reactions come from [[Shaft Design]]; cyclic stress, fatigue life scatter, and Palmgren-Miner cumulative damage build on [[Variable Stresses and Fatigue]]; hydrodynamic film behavior and journal bearings are covered in [[Sliding Contact Bearings]]. The companion question-bank notes are [[Rolling-element bearings]] and [[Bearing types & selection]].

## 1. Rolling against sliding contact bearings

Every rotating shaft in a gearbox, electric motor, or centrifugal pump must transfer its radial and axial reactions into a stationary frame without seizing. A **rolling contact bearing** places hardened steel balls or rollers between an inner ring pressed onto the shaft and an outer ring seated in the housing, so the contact surfaces roll rather than slide. In a plain hydrodynamic journal bearing ([[Sliding Contact Bearings]]), the shaft sits directly on the bushing at rest and drags across metal-to-metal contact until speed builds an oil wedge. Because rolling elements separate the rings even at zero speed, a rolling bearing starts with very low breakaway torque, which is why engineers call it an **antifriction bearing** *(Khurmi Ch. 27, p. 996)*.

![[15.11-09-rolling-vs-sliding-friction.webp|520]]
*Illustrative starting versus running friction of a rolling contact bearing compared with a hydrodynamic journal bearing. Rolling contact removes the high breakaway spike at startup.*

> [!info] Advantages and disadvantages over sliding bearings
> **Advantages:** low starting and running friction (except at very high speeds); ability to carry momentary shock loads; accurate shaft alignment; low maintenance cost because sealed or grease-packed units need little service lubrication; compact axial dimensions; reliable service; simple mounting; clean operation.
>
> **Disadvantages:** higher noise at very high speeds; lower resistance to sustained shock loading (Khurmi lists both momentary shock capability and shock sensitivity); higher initial purchase cost; more intricate housing bore and shoulder machining.
>
> *(Khurmi Ch. 27, p. 997)*

> [!tip] Quick fact
> Rolling bearings win on **low starting friction**, **compact axial width**, and **easy replacement**. Sliding bearings win on **quiet high-speed running**, **heavy shock damping**, and **low initial cost** on large shafts. *(Khurmi Ch. 27, pp. 996-997)*

## 2. Types of rolling contact bearings

Open any electric motor end-bell or automotive wheel hub and you see the same four parts inside a rolling bearing: an **inner race** fitted to the shaft, an **outer race** seated in the housing, **balls or rollers** carrying the load between the races, and a **retainer** (cage) that spaces the rolling elements so adjacent balls do not rub against each other in opposite directions. **Ball bearings** meet the race at a tiny elastic point (Hertzian ellipse), which keeps friction low for light to moderate loads and high speeds. **Roller bearings** meet the race along a line, spreading the force over a wider contact footprint so the same size bearing carries much heavier radial loads *(Khurmi Ch. 27, p. 997; Llovido Sec. R, p. 79)*.

![[15.11-01-ball-and-roller-bearing.webp|440]]
*Fig. 27.1. Ball and roller bearings: inner race, outer race, rolling elements, and retainer. (Khurmi Ch. 27, p. 997)*

By load direction, bearings divide into **radial bearings** (carrying force $W_R$ perpendicular to the shaft axis) and **thrust bearings** (carrying force $W_A$ along the shaft axis). Under pure radial load, a radial ball bearing's plane of ball rotation stays perpendicular to the shaft centerline. Adding an axial thrust pushes the balls slightly up the curved race shoulders, and that shift in contact angle lets a single bearing resist combined loading.

![[15.11-02-radial-thrust-loading.webp|380]]
*Fig. 27.2. (a) Radial ball bearing carrying $W_R$; (b) thrust ball bearing carrying $W_A$. (Khurmi Ch. 27, p. 997)*

### 2.1 Radial ball bearings

On a standard industrial pump or motor shaft, deep-groove and angular-contact ball bearings do most of the radial support work while also locating the shaft axially. If a long, slender shaft bends under belt pull or gear loads, a rigid single-row race binds at the groove edges and fails early, which is where self-aligning geometries step in.

![[15.11-03-radial-ball-types.webp|640]]
*Fig. 27.3. Types of radial ball bearings: (a) single row deep groove, (b) filling notch, (c) angular contact, (d) double row, (e) self-aligning. (Khurmi Ch. 27, p. 998)*

> [!info] The five radial ball bearing types
> 1. **Single row deep groove.** The most common general-purpose bearing; it carries high loads and runs well at **high speed**. The factory assembles it by offsetting the inner and outer races, inserting the balls into the crescent gap, then centering the races and spacing the balls with a cage. Capacity depends on ball diameter and count.
> 2. **Filling notch (filling slot).** Small notches cut into both races allow **more balls** to be loaded, which increases **radial capacity** at the expense of axial thrust capacity.
> 3. **Angular contact.** One shoulder of the outer race is cut away so more balls fit and the contact line tilts at an angle to the radial plane. It supports a large **axial load in one direction** together with a large radial load, and is mounted **in pairs** to handle reversing thrust.
> 4. **Double row.** Built in radial or angular-contact form, it is **narrower than two separate single-row bearings** and carries slightly **less than twice** the load of one single-row unit.
> 5. **Self-aligning.** Accommodates **shaft deflection of 2 to 3 degrees**. An **externally** self-aligning unit has a spherical outer surface sitting in a matching housing seat; an **internally** self-aligning unit has a spherical inner track on the outer race and stays dimensionally interchangeable with ordinary ball bearings.
>
> *(Khurmi Ch. 27, pp. 997-999)*

Normal ball bearing internal clearances are far too tight to absorb noticeable shaft tilt. A misaligned standard bearing concentrates the load on the race edges, raises contact stress above its rated level, and flakes early, which explains why long line shafts use self-aligning units *(Khurmi Ch. 27, p. 998)*.

> [!tip] Quick fact
> **Deep-groove** is the default for high speed and combined loads; **filling-notch** maximizes radial capacity; **angular-contact** takes heavy one-way thrust (mount in pairs for two-way thrust); **self-aligning ball** tolerates **2 to 3 degrees** of misalignment. *(Khurmi Ch. 27, pp. 997-999)*

### 2.2 Thrust ball bearings

Vertical crane hooks, heavy valve stems, and low-speed vertical pump shafts push straight along the shaft axis with almost no radial force. A thrust ball bearing sandwiches a ring of balls between two grooved washer-like races so the axial load passes straight through the balls into the housing seat.

![[15.11-05-thrust-ball-bearings.webp|520]]
*Fig. 27.5. Thrust ball bearing: (a) single direction, flat face; (b) double direction, flat face. (Khurmi Ch. 27, p. 1001)*

> [!tip] Quick fact
> Thrust ball bearings carry **axial thrust only** and are restricted to speeds **below 2000 r.p.m.** At higher speeds, centrifugal force flings the balls outward against the race shoulders and causes severe skidding, so **angular contact** bearings replace them. *(Khurmi Ch. 27, p. 1001)*

### 2.3 Roller bearings

When gearboxes, rolling mills, diesel connecting rods, or automotive axles carry radial forces that would flatten or spall a ball bearing of reasonable diameter, designers switch to **roller bearings**. Replacing point contact with line contact multiplies the loaded steel area, though cylindrical and tapered rollers require stricter alignment to avoid edge loading.

![[15.11-06-roller-bearing-types.webp|520]]
*Fig. 27.6. Types of roller bearings: (a) cylindrical, (b) spherical, (c) needle, (d) tapered. (Khurmi Ch. 27, p. 1002)*

> [!info] The four roller bearing types
> - **Cylindrical roller:** short rollers guided in a cage, rigid against radial deflection, with the **lowest coefficient of friction** of any heavy-duty rolling bearing; suited to **high-speed** heavy radial service.
> - **Spherical roller:** **self-aligning** because the outer raceway is ground spherical; tolerates about $\pm 1\tfrac12°$ of misalignment, and in double-row form carries **thrust in either direction** along with heavy radial load.
> - **Needle roller:** long, slender rollers packed full around the circumference so **no cage** is needed; built for heavy radial loads in tight radial spaces with **oscillating motion**, such as **piston pin bearings in heavy-duty diesel engines**.
> - **Tapered roller:** rollers and races are truncated cones whose apexes meet at a common point on the shaft centerline (giving true rolling without skidding); carries **both heavy radial and thrust** loads and is offered in single-row, double-row, and steep-angle versions.
>
> *(Khurmi Ch. 27, pp. 1001-1002)*

> [!tip] Quick fact
> **Cylindrical roller** has the lowest friction among heavy-duty rolling bearings; **spherical roller** handles $\pm 1.5°$ misalignment; **needle roller** uses no cage and suits diesel piston pins; **tapered roller** carries combined heavy radial and axial loads. *(Khurmi Ch. 27, pp. 1001-1002)*

## 3. Standard dimensions and designation

When a motor bearing fails in a plant, the maintenance technician reads a three- or four-digit code stamped on the face of the outer ring and pulls an exact drop-in replacement off the shelf. International standards fix the **bore ($d$), outside diameter ($D$), and width ($B$)** (Fig. 27.4) purely as a function of the bore code and load series, so bearings from different manufacturers fit the same shaft and housing. There is **no international standard** for internal ball size or ball count, which is why two brands with the same bearing number can have slightly different dynamic ratings *(Khurmi Ch. 27, p. 999)*.

![[15.11-04-bearing-designation-dims.webp|300]]
*Fig. 27.4. Standard boundary dimensions of a ball bearing: bore, outside diameter, and width. (Khurmi Ch. 27, p. 999)*

> [!info] Reading a bearing number
> - The **last two digits**, from **04 onward**, multiplied by **5** give the **bore in mm**. The four special codes **00, 01, 02, and 03** correspond to bores of **10, 12, 15, and 17 mm**.
> - The **third digit from the right** identifies the **load series**: **1** extra light (100), **2** light (200), **3** medium (300), **4** heavy (400).
> - Leading digits or suffix letters denote bearing type and features such as deep groove, filling notch, seals, or shields.
> - **Worked reading:** bearing **305** is **medium series** (3) with bore $05 \times 5 = 25$ mm; bearing **202** is **light series** (2) with bore **15 mm**.
>
> *(Khurmi Ch. 27, p. 999; AERC Day 34, p. 6)*

> [!tip] Quick fact
> For the same shaft bore, the **medium series** carries **30 to 40%** more load than the light series, and the **heavy series** carries **20 to 30%** more than the medium series (though the heavy series is seldom used in industry). Extra-light and light series fit moderate loads, large shafts, and tight radial spaces. *(Khurmi Ch. 27, p. 999)*

**Table 27.1 (selected rows). Principal dimensions of radial ball bearings, mm** *(Khurmi Ch. 27, pp. 1000-1001)*

| Bore code | Bore | Light (200): OD, width | Medium (300): OD, width | Heavy (400): OD, width |
|---|---|---|---|---|
| 04 | 20 | 47, 14 | 52, 14 | 72, 19 |
| 05 | 25 | 52, 15 | 62, 17 | 80, 21 |
| 06 | 30 | 62, 16 | 72, 19 | 90, 23 |
| 08 | 40 | 80, 18 | 90, 23 | 110, 27 |
| 10 | 50 | 90, 20 | 110, 27 | 130, 31 |
| 12 | 60 | 110, 22 | 130, 31 | 150, 35 |
| 15 | 75 | 130, 25 | 160, 37 | 190, 45 |

Holding the bore fixed while stepping up from a 200 to a 300 or 400 series enlarges both the outside diameter and the width so larger balls can fit inside. That lets a designer increase load capacity on an existing shaft diameter simply by boring a larger housing seat.

## 4. Static load rating and static equivalent load

A crane slewing ring, a slow-oscillating linkage, or a parked electric motor subjected to a heavy shock load carries force while the bearing is **stationary or turning very slowly**. Under a static load, the bearing does not fail by high-cycle fatigue; instead, the hardened steel balls press permanent micro-dents into the raceway, a failure mode called **brinelling**. Once a dent forms, every ball that later rolls over it produces noise and rapid spalling *(Khurmi Ch. 27, p. 1003)*.

![[15.11-10-static-brinelling-contact.webp|600]]
*(a) Point contact in ball bearings versus line contact in roller bearings; (b) exaggerated permanent indentation of $0.0001\,D$ defining the basic static load rating $C_0$.*

> [!info] Basic static load rating $C_0$
> The **static radial load** (for radial bearings) or **static axial load** (for thrust bearings) that causes a **total permanent deformation of ball (or roller) and race, at the most heavily stressed contact, equal to 0.0001 times the ball or roller diameter**.
>
> *(Khurmi Ch. 27, p. 1003)*

IS 3823 expresses $C_0$ in newtons *(Khurmi Ch. 27, pp. 1003-1004)*, where $i$ is the number of rows, $Z$ is the number of balls or rollers per row, $D$ is the ball or roller diameter in mm, $l_e$ is the effective roller contact length in mm, and $\alpha$ is the nominal contact angle:

| Bearing | $C_0$ | $f_0$ (hardened steel) |
|---|---|---|
| Radial ball | $f_0\,i\,Z\,D^2\cos\alpha$ | 3.33 self-aligning; 12.3 radial and angular contact groove |
| Radial roller | $f_0\,i\,Z\,l_e\,D\cos\alpha$ | 21.6 |
| Thrust ball | $f_0\,Z\,D^2\sin\alpha$ | 49 |
| Thrust roller | $f_0\,Z\,l_e\,D\sin\alpha$ | 98.1 |

Notice why $C_0$ scales with $D^2$ for balls and with $l_e D$ for rollers: Hertzian contact area grows as the square of ball diameter for point contact and linearly with both length and diameter for line contact.

> [!info] Static equivalent load
> The **static equivalent load** is the pure static radial (or axial) load that produces the **same permanent deformation** as the actual combined radial and thrust loads. For radial bearings it is the **larger** of:
>
> $$W_{0R} = X_0 W_R + Y_0 W_A \qquad \text{and} \qquad W_{0R} = W_R$$
>
> *(Khurmi Ch. 27, p. 1004)*

**Table 27.2 (selected). Static factors $X_0$ and $Y_0$** *(Khurmi Ch. 27, p. 1005)*

| Bearing | Single row $X_0$, $Y_0$ | Double row $X_0$, $Y_0$ |
|---|---|---|
| Radial contact groove ball | 0.60, 0.50 | 0.60, 0.50 |
| Angular contact, $\alpha$ = 15° | 0.50, 0.46 | 1, 0.92 |
| $\alpha$ = 20° | 0.50, 0.42 | 1, 0.84 |
| $\alpha$ = 25° | 0.50, 0.38 | 1, 0.76 |
| $\alpha$ = 30° | 0.50, 0.33 | 1, 0.66 |
| $\alpha$ = 35° | 0.50, 0.29 | 1, 0.58 |
| $\alpha$ = 40° | 0.50, 0.26 | 1, 0.52 |
| $\alpha$ = 45° | 0.50, 0.22 | 1, 0.44 |
| Self-aligning ball or roller, tapered roller | 0.50, $0.22\cot\theta$ | 1, $0.44\cot\theta$ |

> [!tip] Quick fact
> $W_{0R}$ is **never less than $W_R$**. For **all cylindrical roller bearings**, $W_{0R} = W_R$. Two single-row angular-contact bearings mounted **face to face or back to back** take the **double-row** factors; mounted **in tandem** they take the **single-row** factors. Thrust bearings use $W_{0A} = 2.3\,W_R\tan\alpha + W_A$ for $\alpha \neq 90°$ and $W_{0A} = W_A$ for $\alpha = 90°$. *(Khurmi Ch. 27, p. 1005)*

For example, a radial deep-groove ball bearing carrying $W_R = 4000$ N and $W_A = 3000$ N gives $X_0 W_R + Y_0 W_A = 0.6(4000) + 0.5(3000) = 3900$ N. Because 3900 N falls below $W_R = 4000$ N, the static equivalent load is taken as $W_{0R} = 4000$ N. Static ratings govern stationary or slow-oscillating bearings; for continuously rotating shafts, **dynamic fatigue ratings** govern.

## 5. Life of a bearing

Even when a rolling bearing is clean, properly aligned, and well lubricated, it still wears out eventually. Each time a ball or roller passes through the loaded zone, subsurface Hertzian shear stresses cycle just below the raceway surface (as in contact fatigue from [[Variable Stresses and Fatigue]]). Eventually a microscopic crack starts at a tiny non-metallic inclusion in the steel, grows to the surface, and pops out a metal flake (**spalling** or **pitting**). Because inclusion locations vary randomly from one bearing to the next, a batch of 100 identical bearings running under identical loads fails over a wide spread of hours. That scatter is why bearing life is always stated as a **statistical survival level** rather than a single deterministic endurance limit.

![[15.11-11-weibull-life-distribution.webp|520]]
*Fatigue survival curve of identical bearings showing the 90% rating life ($L_{10}$) and the 50% median or average life ($L_{50} \approx 5\,L_{10}$).*

> [!info] Individual life and rating life
> - The **life of an individual bearing** is the number of revolutions (or operating hours at constant speed) completed before the **first evidence of fatigue** appears in any ring or rolling element.
> - The **rating life** (also called **minimum life**, **$L_{10}$ life**, or **$B_{10}$ life** in Faires) of a group of apparently identical bearings is the life that **90% of the group will complete or exceed** before fatigue appears (so **10% fail**).
> - The **median (or average) life** ($L_{50}$), completed or exceeded by **50%** of the group, is about **5 times the rating life**.
> - The longest life of a single bearing rarely exceeds **4 times the average life**, and the maximum life is roughly **30 to 50 times the minimum life**.
>
> *(Khurmi Ch. 27, p. 1005)*

> [!tip] Quick fact
> Catalogue ratings always specify the **90% reliability (rating / $L_{10}$ / $B_{10}$) life**. Average (median) life is **$L_{50} \approx 5\,L_{10}$**. *(Khurmi Ch. 27, pp. 1005, 1020)*

**Table 27.3. Recommended bearing life by machine** *(Khurmi Ch. 27, p. 1006)*

| Application | Life, hours |
|---|---|
| Rarely used instruments and apparatus (demonstration apparatus, sliding door gear) | 500 |
| Aircraft engines | 1000 to 2000 |
| Short or intermittent use, breakdown not serious (hand tools, workshop lifting tackle, agricultural machines, domestic machines) | 4000 to 8000 |
| Intermittent, breakdown serious (power station auxiliaries, conveyors, lifts, machine tools used often) | 8000 to 12 000 |
| 8 hours per day, not fully used (stationary motors, general purpose gear units) | 12 000 to 20 000 |
| 8 hours per day, fully used (engineering industry machines, ventilating fans, counter shafts) | 20 000 to 30 000 |
| 24 hours per day (separators, compressors, pumps, mine hoists, naval vessels) | 40 000 to 60 000 |
| 24 hours per day, high reliability (paper machinery, public power plants, mine pumps, water works) | 100 000 to 200 000 |

## 6. Dynamic load rating and dynamic equivalent load

To compare bearings from a catalogue without running a new fatigue test for every machine speed and load, manufacturers rate every bearing at one standard benchmark: the constant load it can survive for **one million revolutions** at 90% reliability. In service, a shaft rarely carries a pure radial load at one million revolutions, so we translate the real combined load $(W_R, W_A)$ into a single **dynamic equivalent load** $W$ and scale life through the empirical power law.

> [!info] Basic dynamic load rating $C$
> The **constant stationary radial load** (for radial bearings) or **axial load** (for thrust bearings) that a group of apparently identical bearings with a **stationary outer ring** can endure for a rating life of **one million revolutions** (equivalent to **500 hours at 33.3 r.p.m.**) with **10% failures** (90% survival).
>
> *(Khurmi Ch. 27, p. 1006)*

In design problems, $C$ is read directly from the catalogue (Table 27.6). The IS formulas express $C$ from internal geometry *(Khurmi Ch. 27, pp. 1006-1007)*, with $f_c$ capturing geometry, manufacturing accuracy, and material quality:

| Bearing | $C$ |
|---|---|
| Radial ball, $D \le 25.4$ mm | $f_c\,(i\cos\alpha)^{0.7}\,Z^{2/3}\,D^{1.8}$ |
| Radial ball, $D > 25.4$ mm | $3.647\,f_c\,(i\cos\alpha)^{0.7}\,Z^{2/3}\,D^{1.4}$ |
| Radial roller | $f_c\,(i\,l_e\cos\alpha)^{7/9}\,Z^{3/4}\,D^{29/27}$ |
| Thrust ball, $\alpha = 90°$, $D \le 25.4$ mm | $f_c\,Z^{2/3}\,D^{1.8}$ |

> [!info] The load-life equation
> With $W$ as the equivalent dynamic load and $C$ as the basic dynamic load rating:
>
> $$L = \left(\frac{C}{W}\right)^{k} \times 10^{6}\ \text{rev} \qquad C = W\left(\frac{L}{10^6}\right)^{1/k}$$
>
> Here **$k = 3$ for ball bearings** (point contact) and **$k = 10/3$ for roller bearings** (line contact). At constant speed $N$ (in r.p.m.), total revolutions relate to operating hours $L_H$ by **$L = 60\,N\,L_H$**.
>
> *(Khurmi Ch. 27, p. 1009)*

![[15.11-07-load-life-curve.webp|420]]
*Load-life curve from $L = (C/W)^k \times 10^6$: at $W = C$ the rating life equals one million revolutions; a 10% load increase cuts ball bearing life by roughly 25%.*

Because fatigue life varies inversely with the $k$-th power of load, bearing life is extraordinarily sensitive to overloading. Halving the load on a ball bearing ($k = 3$) multiplies its life by **$2^3 = 8$ times**, while halving the load on a roller bearing ($k = 10/3$) multiplies its life by **$2^{10/3} \approx 10.1$ times**. When comparing two loads on the same bearing, $C$ cancels out cleanly:

$$\frac{L_2}{L_1} = \left(\frac{W_1}{W_2}\right)^k$$

> [!info] Dynamic equivalent load
> The **constant radial load** (or axial load for thrust bearings) that, applied to a bearing with a **rotating inner ring and stationary outer ring**, yields the **same fatigue life** as the actual combined load and rotation condition. For radial and angular contact bearings (excluding filling-slot types):
>
> $$W = X\,V\,W_R + Y\,W_A$$
>
> The **rotation factor** is **$V = 1.0$** when the **inner ring rotates** (all bearing types), $V = 1.0$ for self-aligning bearings with the inner ring stationary, and **$V = 1.2$** when the **outer ring rotates** (all types except self-aligning).
>
> *(Khurmi Ch. 27, p. 1008)*

Why does a rotating outer ring incur a 20% load penalty ($V = 1.2$)? When the inner ring rotates under a fixed radial load, the load sweeps around the inner race while staying parked on one spot of the larger outer race. When the outer ring rotates instead, the load stays parked on a fixed spot of the smaller, tighter-curved inner race, concentrating more stress cycles per revolution onto the highest-stress contact zone.

> [!tip] Quick fact
> **PRC board symbol bridge (Khurmi vs. Faires / Llovido):** Many Philippine ME board problems use Faires's notation: $B_{10}$ (in "mr", millions of rev) = $L_{10}$; $F_r$ = basic dynamic rating $C$; $F_s$ = static rating $C_0$; $F_e$ = equivalent load $W$; $F_x$ = radial load $W_R$; $F_z$ = thrust load $W_A$; $C_r$ = rotation factor $V$; $C_t$ = thrust factor $Y$; and $Q$ = threshold $e$. The formulas $F_e = 0.56\,C_r F_x + C_t F_z$ and $F_r = F_e (B_{10})^{1/3}$ are identical to Khurmi's. *(Faires Sec. 10, pp. 618-621; Llovido Sec. R, p. 80)*

**Table 27.4 (condensed). Dynamic factors $X$ and $Y$** *(Khurmi Ch. 27, p. 1008)*. Read the left pair when $W_A/(VW_R) \le e$ and the right pair when $W_A/(VW_R) > e$.

| Bearing | Condition | $\le e$: $X$, $Y$ | $> e$: $X$, $Y$ | $e$ |
|---|---|---|---|---|
| Deep groove ball | $W_A/C_0 = 0.025$ | 1, 0 | 0.56, 2.0 | 0.22 |
| | 0.04 | 1, 0 | 0.56, 1.8 | 0.24 |
| | 0.07 | 1, 0 | 0.56, 1.6 | 0.27 |
| | 0.13 | 1, 0 | 0.56, 1.4 | 0.31 |
| | 0.25 | 1, 0 | 0.56, 1.2 | 0.37 |
| | 0.50 | 1, 0 | 0.56, 1.0 | 0.44 |
| Angular contact ball | single row | 1, 0 | 0.35, 0.57 | 1.14 |
| | two rows in tandem | 1, 0 | 0.35, 0.57 | 1.14 |
| | two rows back to back | 1, 0.55 | 0.57, 0.93 | 1.14 |
| | double row | 1, 0.73 | 0.62, 1.17 | 0.86 |
| Self-aligning ball, light series | bore 10 to 20 mm | 1, 1.3 | 0.65, 2.0 | 0.50 |
| | 25 to 35 | 1, 1.7 | 0.65, 2.6 | 0.37 |
| | 40 to 45 | 1, 2.0 | 0.65, 3.1 | 0.31 |
| | 50 to 65 | 1, 2.3 | 0.65, 3.5 | 0.28 |
| | 70 to 100 | 1, 2.4 | 0.65, 3.8 | 0.26 |
| | 105 to 110 | 1, 2.3 | 0.65, 3.5 | 0.28 |
| Self-aligning ball, medium series | bore 12 mm | 1, 1.0 | 0.65, 1.6 | 0.63 |
| | 15 to 20 | 1, 1.2 | 0.65, 1.9 | 0.52 |
| | 25 to 50 | 1, 1.5 | 0.65, 2.3 | 0.43 |
| | 55 to 90 | 1, 1.6 | 0.65, 2.5 | 0.39 |
| Spherical roller | bore 25 to 35 mm | 1, 2.1 | 0.67, 3.1 | 0.32 |
| | 40 to 45 | 1, 2.5 | 0.67, 3.7 | 0.27 |
| | 50 to 100 | 1, 2.9 | 0.67, 4.4 | 0.23 |
| | 100 to 200 | 1, 2.6 | 0.67, 3.9 | 0.26 |
| Tapered roller | bore 30 to 40 mm | 1, 0 | 0.4, 1.60 | 0.37 |
| | 45 to 110 | 1, 0 | 0.4, 1.45 | 0.44 |
| | 120 to 150 | 1, 0 | 0.4, 1.35 | 0.41 |

For a deep-groove ball bearing, both $Y$ and the threshold $e$ depend on $W_A/C_0$, and $C_0$ is known only **after** a bearing size is picked. That coupling is why deep-groove selection in Section 7 uses a **trial pick followed by a recheck pass**.

> [!example] Worked Example 1. Life of an angular contact bearing (Khurmi Example 27.4)
> A single row angular contact ball bearing No. 310 in an axial flow compressor carries $W_R = 2500$ N and $W_A = 1500$ N under a light shock load. Find the rating life. *(Khurmi Ch. 27, pp. 1015-1016)*
>
> **1. Equivalent load**
>
> $W_A / W_R = 1500 / 2500 = 0.6$, which is below $e = 1.14$, so $X = 1$ and $Y = 0$ (Table 27.4), with $V = 1$.
>
> $W = 1(1)(2500) + 0(1500) = 2500$ N
>
> **2. Service factor**
>
> Light shock gives $K_S = 1.5$ (Table 27.5), so the design load is $W_{\text{des}} = 2500 \times 1.5 = 3750$ N.
>
> **3. Rating life**
>
> From Table 27.6, $C = 53$ kN for a No. 310 single-row angular-contact bearing.
>
> $L = \left(\dfrac{53\,000}{3750}\right)^3 \times 10^6 = 2823 \times 10^6$ rev
>
> > [!success] Answer
> > Rating life $\approx$ **2823 million revolutions**.

## 7. Selection of radial ball bearings

When sizing a bearing for a new shaft from [[Shaft Design]], you already know the radial and axial reactions, shaft speed, required operating hours, and shock environment, and you need a catalogue bearing number that will survive the target life. Because shock loads from gear teeth, belt slap, or reciprocating pistons spike contact stress above the nominal steady reaction, a **service factor** $K_S$ scales the equivalent load before computing the required rating $C$. For deep-groove bearings, the selection loops back once to verify $W_A/C_0$ against the chosen bearing's actual static rating.

![[15.11-12-bearing-selection-flowchart.webp|600]]
*Two-pass selection workflow for radial deep-groove ball bearings: assume $W_A/C_0$ on pass 1, pick a trial bearing, and recheck with its true $C_0$ on pass 2.*

The step-by-step procedure *(Khurmi Ch. 27, p. 1012)*:

1. Compute the **equivalent dynamic load** $W = XVW_R + YW_A$.
2. Multiply by the **service factor** $K_S$ to obtain the **design load** $K_S W$.
3. Convert desired hours to revolutions: $L = 60\,N\,L_H$.
4. Evaluate the required dynamic rating $C = K_S\,W\,(L/10^6)^{1/3}$ (or exponent $1/k$ with $k = 10/3$ for rollers).
5. Select a bearing from the catalogue (Table 27.6) with **$C_{\text{cat}} \ge C_{\text{req}}$**, then recheck $X$ and $Y$ using that bearing's actual $C_0$.

**Table 27.5. Service factor $K_S$ for radial ball bearings** *(Khurmi Ch. 27, p. 1012)*

| Type of service | $K_S$ |
|---|---|
| Uniform and steady load | 1.0 |
| Light shock load | 1.5 |
| Moderate shock load | 2.0 |
| Heavy shock load | 2.5 |
| Extreme shock load | 3.0 |

**Table 27.6 (selected rows). Basic capacities in kN** *(Khurmi Ch. 27, pp. 1013-1014)*. Static $C_0$ and dynamic $C$.

| No. | Deep groove $C_0$ | $C$ | Single row angular $C_0$ | $C$ | Double row angular $C_0$ | $C$ | Self-aligning $C_0$ | $C$ |
|---|---|---|---|---|---|---|---|---|
| 205 | 7.1 | 11 | 7.8 | 11.6 | 13.7 | 17.3 | 4.25 | 9.8 |
| 206 | 10 | 15.3 | 11.2 | 16 | 20.4 | 25 | 5.6 | 12 |
| 207 | 13.7 | 20 | 15.3 | 21.2 | 28 | 34 | 8 | 17 |
| 208 | 16 | 22.8 | 19 | 25 | 32.5 | 39 | 9.15 | 17.6 |
| 212 | 32 | 40.5 | 36.5 | 44 | 63 | 65.5 | 16 | 26.5 |
| 215 | 42.5 | 52 | 50 | 56 | 80 | 76.5 | 22.4 | 34.5 |
| 219 | 72 | 85 | 88 | 95 | 150 | 137 | 43 | 65.5 |
| 305 | 10.4 | 16.6 | 12.5 | 19.3 | 20 | 26.5 | 7.65 | 19 |
| 310 | 35.5 | 48 | 40.5 | 53 | 73.5 | 81.5 | 24 | 50 |
| 312 | 48 | 64 | 55 | 71 | 96.5 | 102 | 33.5 | 68 |
| 315 | 72 | 90 | 81.5 | 98 | 140 | 143 | 52 | 95 |
| 319 | 112 | 120 | 125 | 132 | n/a | n/a | n/a | n/a |

> [!tip] Quick fact
> At any bore size, capacity rises with the series digit (compare 210, 310, and 410), and **double-row angular contact** gives the highest $C$ for a given bearing number. For deep-groove bearings carrying thrust, always run the **second-pass $W_A/C_0$ check** after the first trial pick. *(Khurmi Ch. 27, pp. 1012-1014)*

> [!example] Worked Example 2. Deep groove ball bearing for radial and axial load (Khurmi Example 27.3)
> Select a single row deep groove ball bearing for $W_R = 4000$ N, $W_A = 5000$ N, 1600 r.p.m., life 5 years at 10 hours per day, uniform steady load. *(Khurmi Ch. 27, pp. 1014-1015)*
>
> **1. Target life**
>
> $L_H = 5 \times 300 \times 10 = 15\,000$ h (taking 300 working days per year); $L = 60(1600)(15\,000) = 1440 \times 10^6$ rev
>
> **2. First trial ($W_A/C_0$ assumed 0.5)**
>
> $W_A/W_R = 1.25 > e = 0.44$, so $X = 0.56$ and $Y = 1.0$, with $V = 1$ and $K_S = 1$.
>
> $W = 0.56(4000) + 1.0(5000) = 7240$ N; $C = 7240\,(1440)^{1/3} = 81.76$ kN
>
> **3. Trial pick: No. 315** ($C_0 = 72$ kN, $C = 90$ kN) and recompute
>
> $W_A/C_0 = 5000/72\,000 = 0.07$, which updates $Y = 1.6$.
>
> $W = 0.56(4000) + 1.6(5000) = 10\,240$ N; $C = 10\,240\,(1440)^{1/3} = 115.63$ kN
>
> **4. Revised pick.** Because 115.6 kN exceeds the 90 kN rating of No. 315, step up to **No. 319** ($C = 120$ kN).[^ex273]
>
> > [!success] Answer
> > Bearing **No. 319** ($C = 120$ kN).

> [!example] Worked Example 3. Self-aligning ball bearing (Khurmi Example 27.5)
> Select a self-aligning ball bearing for $W_R = 7000$ N and $W_A = 2100$ N, life 160 million revolutions at 300 r.p.m., uniform steady load. *(Khurmi Ch. 27, p. 1016)*
>
> **1. Equivalent load**
>
> $W_A/W_R = 0.3$, which exceeds $e$ for the series, so $X = 0.65$ and $Y = 3.5$, with $V = 1$ and $K_S = 1$.
>
> $W = 0.65(7000) + 3.5(2100) = 11\,900$ N
>
> **2. Required rating**
>
> $C = 11\,900\,(160)^{1/3} = 64\,600$ N $= 64.6$ kN
>
> **3. Catalogue pick**
>
> Select self-aligning bearing No. 219 ($C = 65.5$ kN).
>
> > [!success] Answer
> > Self-aligning bearing **No. 219**.

## 8. Variable loads and speeds

A machine-tool spindle, elevator winch, or vehicle transmission rarely runs at one load and one speed all day; it alternates between light cruising steps and brief heavy-cut or startup-shock steps. Each step consumes a fraction of the bearing's total fatigue budget according to Palmgren-Miner's linear damage rule from [[Variable Stresses and Fatigue]]: if load $W_i$ acts for $n_i$ revolutions where the bearing's life at that load is $L_i = (C/W_i)^k \times 10^6$, fatigue failure occurs when $\sum n_i/L_i = 1$. Solving for the single constant load $W$ that uses up the same total life over $N_{\text{tot}} = \sum n_i$ revolutions gives the weighted power mean *(Khurmi Ch. 27, pp. 1009-1010)*:

> [!info] Equivalent load for variable loading
> $$W = \left[\frac{n_1 W_1^k + n_2 W_2^k + n_3 W_3^k + \dots}{n_1 + n_2 + n_3 + \dots}\right]^{1/k}$$
>
> For ball bearings ($k = 3$), this expression is the **cubic mean load**. Because fatigue damage counts stress cycles, the weights $n_i$ must be **revolutions** rather than raw time. When speed is constant, time fractions can substitute directly for $n_i$. When speeds differ across steps, weight each step by $n_i = N_i \times (\text{time fraction})$.
>
> *(Khurmi Ch. 27, p. 1010)*

![[15.11-13-cyclic-load-cubic-mean.webp|540]]
*Stepped duty cycle from Worked Example 4 plotted against cumulative revolutions. Cubing the load makes the short 11.4 kN heavy-shock step pull the cubic mean (5.77 kN) well above the simple revolution average (5.04 kN).*

> [!tip] Quick fact
> Always weight cyclic loads by **revolutions** ($n_i = N_i t_i$) whenever speed changes between steps. The cubic mean always sits between the minimum and maximum step loads, pulled sharply toward the heaviest step because of the $W_i^3$ exponent. *(Khurmi Ch. 27, pp. 1009-1010)*

> [!example] Worked Example 4. Ball bearing under a work cycle with service factors (Khurmi Example 27.6)
> A deep groove bearing must last 15 000 h under this cycle. The inner ring rotates, with $X = 1$ and $Y = 1.5$. *(Khurmi Ch. 27, pp. 1016-1017)*
>
> | Fraction | Load type | $W_R$, N | $W_A$, N | $N$, r.p.m. | $K_S$ |
> |---|---|---|---|---|---|
> | 1/10 | Heavy shocks | 2000 | 1200 | 400 | 3.0 |
> | 1/10 | Light shocks | 1500 | 1000 | 500 | 1.5 |
> | 1/5 | Moderate shocks | 1000 | 1500 | 600 | 2.0 |
> | 3/5 | No shock | 1200 | 2000 | 800 | 1.0 |
>
> **1. Design load of each step**, $W_i = (W_R + 1.5\,W_A)K_S$
>
> $W_1 = (2000 + 1800)3 = 11\,400$ N; $W_2 = 4500$ N; $W_3 = 6500$ N; $W_4 = 4200$ N
>
> **2. Revolutions in each step**, $L_i = (\text{fraction})(60 \times 15\,000)N_i$
>
> $L_1 = 36$, $L_2 = 45$, $L_3 = 108$, $L_4 = 432$ (million rev); total $L = 621 \times 10^6$ rev[^ex276]
>
> **3. Cubic mean load**
>
> $W = \left[\dfrac{36(11\,400)^3 + 45(4500)^3 + 108(6500)^3 + 432(4200)^3}{621}\right]^{1/3} = 5767$ N
>
> **4. Required rating**
>
> $C = 5767\,(621)^{1/3} = 49.19$ kN
>
> **5. Catalogue pick**
>
> Pick deep groove bearing No. 215 ($C = 52$ kN).
>
> > [!success] Answer
> > $W = 5767$ N; required $C = 49.2$ kN; select **No. 215**.

> [!example] Worked Example 5. Average speed, equivalent load and life (Khurmi Exercise 6)
> A ball bearing with $C = 16\,600$ N runs under this cycle: 3000 N at 720 r.p.m. for 30% of the time, 7000 N at 1440 r.p.m. for 40%, and 5000 N at 900 r.p.m. for 30%. Find the average speed, equivalent radial load, and rating life. *(Khurmi Ch. 27, p. 1019)*
>
> **1. Average speed**
>
> $N_m = 0.3(720) + 0.4(1440) + 0.3(900) = 1062$ r.p.m.
>
> **2. Equivalent load** (weighted by revolutions per minute, $N_i \times \text{time fraction}$)
>
> $W = \left[\dfrac{216(3000)^3 + 576(7000)^3 + 270(5000)^3}{1062}\right]^{1/3} = 6067$ N
>
> **3. Rating life**
>
> $L = (16\,600/6067)^3 \times 10^6 = 20.5 \times 10^6$ rev
>
> > [!success] Answer
> > 1062 r.p.m.; 6.067 kN; 20.5 million revolutions.

## 9. Reliability of a bearing

A 10% failure rate ($R = 90\%$) is acceptable for a replaceable conveyor pillow block, yet it is far too risky for an aircraft turbine shaft, a hospital backup generator, or a four-bearing gearbox where losing any single bearing shuts down the entire machine. To guarantee a higher survival probability $R$, the designer must derate the allowable life $L$ below $L_{90}$, which means buying a larger bearing with a higher catalogue rating $C$. **Reliability** $R$ follows the Weibull distribution *(Khurmi Ch. 27, p. 1010)*:

$$\ln\frac{1}{R} = \left(\frac{L}{a}\right)^{b} \qquad a = 6.84,\ b = 1.17$$

> [!info] Life at a reliability other than 90%
> $$\frac{L}{L_{90}} = \left[\frac{\ln(1/R)}{\ln(1/0.90)}\right]^{1/b} \approx 6.85\,\left[\ln\frac{1}{R}\right]^{1/1.17}$$
>
> At **$R = 95\%$**, $L_{95}/L_{90} = 0.54$; at **$R = 99\%$**, $L_{99}/L_{90} = 0.134$. For a machine supported by $p$ independent bearings each having reliability $R$, the **system reliability** that **all** bearings survive is **$R_S = R^p$**.
>
> *(Khurmi Ch. 27, p. 1010)*

![[15.11-08-reliability-life.webp|420]]
*Life ratio $L/L_{90}$ versus reliability from the Weibull relation with $b = 1.17$. Moving from 90% to 99% reliability shrinks the allowable life to about 13.4% of $L_{90}$.*

> [!warning] Board constant for the Weibull slope
> Khurmi uses **$b = 1.17$** (giving $L_{50} \approx 5\,L_{90}$). Many PRC board problems drawn from Faires specify **"taking Weibull slope $b = 1.125$"** (or occasionally $b = 1.34$) inside the same ratio $L/L_{90} = [\ln(1/R)/\ln(1/0.9)]^{1/b}$. Always use the slope printed in the problem; default to $1.17$ when none is given. *(Faires Sec. 10, pp. 619-621)*

> [!tip] Quick fact
> To find the **survival probability $R$** of a bearing asked to run for life $L$ when its rated life is $L_{90}$, invert the Weibull ratio directly: $R = 0.9^{(L/L_{90})^b}$. If $L > L_{90}$, survival drops below 90%; if $L < L_{90}$, survival rises above 90%. *(Faires Sec. 10, p. 621)*

> [!example] Worked Example 6. Variable load at 95% reliability (Khurmi Example 27.1)
> A shaft bearing carries a stationary equivalent radial load of 3 kN for 10% of the time, 2 kN for 20%, 1 kN for 30%, and zero load for the remaining 40%. Required life is $20 \times 10^6$ rev at **95%** reliability. Find the dynamic load rating of the ball bearing. *(Khurmi Ch. 27, p. 1011)*
>
> **1. Equivalent life at 90% reliability**
>
> $L_{95}/L_{90} = \left[\dfrac{\ln(1/0.95)}{\ln(1/0.90)}\right]^{1/1.17} = (0.0513/0.1054)^{0.8547} = 0.54$
>
> $L_{90} = 20 \times 10^6 / 0.54 = 37 \times 10^6$ rev
>
> **2. Cubic mean load**
>
> $W = \left[0.1(3)^3 + 0.2(2)^3 + 0.3(1)^3 + 0.4(0)\right]^{1/3} = (4.6)^{1/3} = 1.663$ kN
>
> **3. Required dynamic rating**
>
> $C = 1.663\,(37)^{1/3} = 5.54$ kN
>
> > [!success] Answer
> > $C \approx$ **5.54 kN** (at 90% reliability).

> [!example] Worked Example 7. Catalogue rating for 99% reliability (Khurmi Example 27.2)
> A countershaft bearing runs at 720 r.p.m. for 24 000 h at **99%** reliability under an equivalent radial load of 1 kN. Life adjustment factors for operating condition and material are 0.9 and 0.85. Find the catalogue $C$ (rated at 90% reliability). *(Khurmi Ch. 27, pp. 1011-1012)*
>
> **1. Required life**
>
> $L_{99} = 60(720)(24\,000) = 1036.8 \times 10^6$ rev
>
> **2. Adjusted life ratio**
>
> $\dfrac{L_{99}}{L_{90}} = \left[\dfrac{\ln(1/0.99)}{\ln(1/0.9)}\right]^{1/1.17}(0.9)(0.85) = (0.0954)^{0.8547}(0.765) = 0.1026$
>
> $L_{90} = 1036.8 \times 10^6 / 0.1026 \approx 10\,100 \times 10^6$ rev
>
> **3. Required dynamic rating**
>
> $C = 1\,(10\,100)^{1/3} = 21.6$ kN
>
> > [!success] Answer
> > Catalogue $C \approx$ **21.6 kN**.

> [!example] Worked Example 8. Rating and system reliability (Khurmi Exercise 3)
> A ball bearing carries 4000 N at 720 r.p.m. for 12 000 h at **95%** reliability. Find $C$ at 90% reliability and the reliability of a system containing **four** such bearings. *(Khurmi Ch. 27, p. 1019)*
>
> **1. Equivalent 90% life**
>
> $L_{95} = 60(720)(12\,000) = 518.4 \times 10^6$ rev; $L_{90} = 518.4 / 0.5405 = 959 \times 10^6$ rev
>
> **2. Required dynamic rating**
>
> $C = 4000\,(959)^{1/3} = 39.5$ kN
>
> **3. System of four bearings**
>
> $R_S = 0.95^4 = 0.8145$
>
> > [!success] Answer
> > $C = 39.5$ kN; system reliability = **81.45%**.

## 10. Materials and lubrication

Inside a loaded rolling bearing, contact pressures easily exceed 1500 to 3000 MPa on a pinhead-sized patch of steel. Those stresses cycle millions of times while the shaft warms up and expands lengthwise. Ordinary structural carbon steel would flatten and flake within minutes. To survive those repeated Hertzian stresses, balls and races are made from clean, **high-carbon chromium steel** (such as AISI 52100) that is forged, heat-treated to high hardness and subsurface toughness, and precision-ground and polished *(Khurmi Ch. 27, p. 1018)*.

Equally important is how the bearing sits on the shaft and in the housing. The **rotating ring** (normally the inner race on a rotating shaft) gets a tight **interference fit** so radial load cannot cause the ring to creep and fret against the shaft journal. On a two-bearing shaft, only **one bearing is fixed (locating)** in the housing to take axial thrust in both directions; the **second bearing floats (non-locating)** in a smooth housing bore so the shaft can grow thermally without jamming the balls sideways.

![[15.11-14-mounting-lubrication-temp.webp|600]]
*(a) Fixed-end versus floating-end shaft mounting with interference fit on the rotating inner race; (b) operating temperature bands for lubricated rolling bearings.*

> [!info] Materials and manufacture
> Because rolling elements and races carry high, repeated local contact stresses, the alloy must be clean and uniform. **Balls** are normally **high-carbon chromium steel**, hot-forged from rods, heat-treated for hardness and toughness, and then ground and polished. **Races** are similarly forged, heat-treated, ground, and polished.
>
> *(Khurmi Ch. 27, p. 1018)*

> [!info] Lubrication of ball and roller bearings
> Lubricant performs four jobs: **reducing friction and wear**, **preventing rust and corrosion**, **sealing out water and dirt**, and **carrying away heat**. Use **oil or light grease**, specifically **pure mineral oil** or **calcium-base grease** for standard dry service. Where moisture can enter the housing, switch to **potassium- or sodium-base grease** (water-resistant soap bases vary by modern spec, and Khurmi explicitly pairs calcium-base with dry service and potassium/sodium-base with moisture). Grease also forms a labyrinth barrier against dust. Over-filling a housing with oil or grease raises temperature sharply through **churning**.
>
> Keep operating temperature **below 90 °C** and **never above 150 °C** (above 150 °C, standard through-hardened bearing steel begins to temper and soften while mineral oil oxidizes rapidly).
>
> *(Khurmi Ch. 27, p. 1018)*

> [!tip] Quick fact
> Keep lubricated rolling bearings **below 90 °C** and **never above 150 °C**. Over-greasing causes **churning heat**. Press-fit the **rotating ring** to prevent creep, and let one bearing **float axially** so thermal expansion does not bind the shaft. *(Khurmi Ch. 27, p. 1018)*

## 11. Self-checks

> [!question]- 1. What does the bearing number 405 tell you?
> > [!success]- Answer
> > Heavy series (4), bore $05 \times 5 = 25$ mm.

> [!question]- 2. Why is the thrust ball bearing limited to speeds below 2000 r.p.m.?
> > [!success]- Answer
> > At high speed, centrifugal force pushes the balls outward against the race shoulders and causes skidding; an angular contact bearing replaces it.

> [!question]- 3. Define the rating life.
> > [!success]- Answer
> > The life (in revolutions or hours at constant speed) that 90% of a group of identical bearings complete or exceed before fatigue appears. Median life is about 5 times as long.

> [!question]- 4. By what factor does life change if the load on a ball bearing is halved?
> > [!success]- Answer
> > Eight times longer, since life varies as $W^{-3}$. A roller bearing gives $2^{10/3} \approx 10.1$ times longer life.

> [!question]- 5. When is $V = 1.2$?
> > [!success]- Answer
> > When the outer ring rotates while the inner ring is stationary, for all bearing types except self-aligning bearings.

> [!question]- 6. Why is deep-groove ball bearing selection performed in two passes?
> > [!success]- Answer
> > Both $e$ and $Y$ depend on $W_A/C_0$, and $C_0$ is unknown until a trial bearing is picked. Assume a starting $W_A/C_0$, pick a trial bearing, and then recompute with its real $C_0$.

> [!question]- 7. Which bearing type is used for the piston pin of a heavy-duty diesel engine?
> > [!success]- Answer
> > The needle roller bearing, which fits tight radial spaces under oscillating motion without a cage.

> [!question]- 8. What does the 90% in "catalogue rating" mean?
> > [!success]- Answer
> > The catalogue dynamic rating $C$ corresponds to 90% survival reliability ($L_{10}$). For a higher target reliability, divide the required life by $L/L_{90}$ from the Weibull relation before solving for $C$.

> [!question]- 9. Why is only one bearing on a two-bearing shaft clamped axially in the housing?
> > [!success]- Answer
> > Clamping one bearing locates the shaft and takes thrust in both directions, while letting the second bearing float axially absorbs thermal expansion of the shaft without inducing heavy internal axial preload.

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. Life from load**
- **Spot it:** "rated 90% life", "how many hours", "$C = \dots$", "load ...".
- **3-Minute Steps:** 1) Compute $L = (C/W)^k$ million rev, with $k = 3$ (ball) or $10/3$ (roller). 2) Convert to hours via $L_H = L \times 10^6/(60N)$. 3) Convert to years by dividing by $(\text{hours per day} \times \text{days})$.
- **Traps & conventions:** Keep $C$ and $W$ in identical force units. The 90% life is the rating (minimum) life, while median or average life equals $5 \times L_{10}$. Board check: $C = 12\,400$ lb and $W = 1500$ lb at 500 r.p.m. give 564.9 million rev, 18 830 h, and a median life near 94 150 h.
- **Sanity check:** A bearing loaded to $W = C$ lasts exactly 1 million rev (500 h at 33.3 r.p.m.).

**Pattern 2. Load change on the same bearing**
- **Spot it:** "life when the load is increased/decreased".
- **3-Minute Steps:** Apply $L_2 = L_1(W_1/W_2)^k$ directly because $C$ cancels out and catalogue data is unnecessary.
- **Traps & conventions:** Use $k = 10/3$ for roller bearings and $k = 3$ for ball bearings.
- **Sanity check:** A heavier load always shortens life. Board checks: 17.2 days at 1540 lb drops to 9.3 days at 1890 lb (ball); 15 days at 56 kN drops to 3.1 days at 90 kN (roller).

**Pattern 3. Selection with combined radial and axial load**
- **Spot it:** "select a bearing", "radial and thrust load", "service factor".
- **3-Minute Steps:** 1) Compare $W_A/(VW_R)$ against $e$. 2) Compute $W = XVW_R + YW_A$. 3) Multiply by $K_S$. 4) Find $L = 60NL_H$. 5) Solve $C = K_SW(L/10^6)^{1/3}$. 6) Pick the next larger $C$ in Table 27.6 and recheck $Y$ with the chosen $C_0$.
- **Traps & conventions:** Set $V = 1.2$ for a rotating outer ring. When $W_A/(VW_R) \le e$ in a deep-groove bearing, $X = 1$ and $Y = 0$. Apply $K_S$ only once.
- **Sanity check:** The chosen catalogue $C$ must equal or exceed the recomputed $C$, and the true $W_A/C_0$ should match the $Y$ row used.

**Pattern 4. Cyclic load and speed (cubic mean)**
- **Spot it:** "work cycle", "% of the time", "load at ... r.p.m.".
- **3-Minute Steps:** 1) Compute revolution weights $n_i = N_i \times (\text{time fraction})$. 2) Evaluate $W = [\sum n_i W_i^3 / \sum n_i]^{1/3}$. 3) Find average speed $N_m = \sum N_i t_i$. 4) Compute $L = (C/W)^3$ million rev.
- **Traps & conventions:** Weight by revolutions whenever speeds differ across steps, because time weighting miscounts stress cycles. Board check: 10 kips at 10 r.p.m. (20%), 8 kips at 50 r.p.m. (50%), and 5 kips at 100 r.p.m. (30%) give a cubic mean of **6.88 kips**.
- **Sanity check:** The cubic mean lies between the smallest and largest step loads and leans toward the largest.

**Pattern 5. Reliability above 90%**
- **Spot it:** "99% reliability", "probability of surviving", "0.5% failure".
- **3-Minute Steps:** 1) Evaluate $L/L_{90} = [\ln(1/R)/\ln(1/0.9)]^{1/b}$. 2) Divide the required life by that ratio to get $L_{90}$. 3) Solve $C = K_SW(L_{90}/10^6)^{1/3}$. 4) For survival probability over a given life $L$, use $R = 0.9^{(L/L_{90})^b}$.
- **Traps & conventions:** Use the stated slope $b$ (1.125 on many Faires board problems, 1.17 in Khurmi). For $p$ bearings in series, $R_S = R^p$. Board checks: a ball bearing with 200 lb radial load, 4000 r.p.m., $K_S = 1.2$, 20 h, 99.5% reliability, and $b = 1.125$ requires $C \approx 998$ lb; a ratio $L/L_{90} = 3285/3119$ with $b = 1.125$ gives 89.43% survival.
- **Sanity check:** Higher reliability always demands a larger $C$, and survival drops below 90% whenever demanded life exceeds $L_{90}$.

## Appendix A. Formula sheet

| Quantity | Formula |
|---|---|
| Life in revolutions | $L = 60\,N\,L_H$ |
| Load-life equation | $L = (C/W)^k \times 10^6$ rev; $C = W(L/10^6)^{1/k}$ |
| Exponent $k$ | $3$ for ball bearings, $10/3$ for roller bearings |
| Load change on same bearing | $L_2/L_1 = (W_1/W_2)^k$ |
| Median (average) life | $L_{50} \approx 5\,L_{10}$ |
| Dynamic equivalent load | $W = XVW_R + YW_A$; $V = 1$ inner ring rotating, $1.2$ outer ring rotating |
| Faires / PRC board notation | $F_e = 0.56\,C_r F_x + C_t F_z$ (when $F_z/(C_r F_x) > Q$); $F_r = F_e (B_{10})^{1/3}$ |
| Design load | $W_{\text{design}} = K_S\,W$ ($K_S = 1.0, 1.5, 2.0, 2.5, 3.0$) |
| Static equivalent load | $W_{0R} = \max(X_0 W_R + Y_0 W_A,\ W_R)$ |
| Static rating, radial ball | $C_0 = f_0\,i\,Z\,D^2\cos\alpha$ ($f_0 = 12.3$; $3.33$ self-aligning) |
| Dynamic rating, radial ball, $D \le 25.4$ mm | $C = f_c(i\cos\alpha)^{0.7}Z^{2/3}D^{1.8}$ |
| Variable load (cubic mean) | $W = [\sum n_i W_i^k / \sum n_i]^{1/k}$ |
| Average speed | $N_m = \sum N_i\,t_i$ |
| Weibull life ratio | $L/L_{90} = [\ln(1/R)/\ln(1/0.9)]^{1/b}$, $b = 1.17$ (Khurmi) or $1.125$ (Faires) |
| Survival of a given life | $R = 0.9^{(L/L_{90})^{b}}$ |
| System reliability | $R_S = R^p$ |
| Bore from bearing number | last two digits $\times 5$ (from 04); 00, 01, 02, 03 = 10, 12, 15, 17 mm |
| Load series | 1xx extra light, 2xx light, 3xx medium, 4xx heavy |

## Appendix B. Board traps

1. **Bore code:** Multiply the last two digits by 5 starting at **04**; codes 00, 01, 02, and 03 are 10, 12, 15, and 17 mm.
2. **Series digit:** Read the **third digit from the right** (2 light, 3 medium, 4 heavy). Medium carries 30 to 40% more load than light, and heavy carries 20 to 30% more than medium.
3. **Life exponent:** Use $k = 3$ for ball bearings and $k = 10/3$ for roller bearings. Using 3 on a roller bearing understates load sensitivity.
4. **Rating versus median life:** Rating life ($L_{10}$ or $B_{10}$) is the 90% survival life; median (average) life is roughly 5 times as long.
5. **Rotation factor $V = 1.2$:** Apply 1.2 only when the **outer ring** rotates on a non-self-aligning bearing.
6. **Cyclic loads with changing speeds:** Weight the cubic mean by **revolutions** ($N_i t_i$) whenever step speeds differ; raw time weighting skews the result.
7. **Weibull slope:** Khurmi uses $b = 1.17$ while Faires board problems often specify $b = 1.125$; follow the problem statement.
8. **System reliability:** $R_S = R^p$ is the survival probability that all $p$ bearings last the target life; the failure probability is $1 - R^p$.
9. **Thrust ball bearing speed limit:** Restrict thrust ball bearings to speeds below 2000 r.p.m. and pure axial loads.
10. **Temperature ceiling:** Keep lubricated rolling bearings below 90 °C and never above 150 °C.
11. **$C$ versus $C_0$:** $C$ is the dynamic rating for 1 million revolutions at 90% reliability; $C_0$ is the static load producing a permanent deformation of $0.0001\,D$.
12. **Bearing specialties:** Self-aligning ball bearings tolerate 2 to 3 degrees and spherical roller bearings tolerate about $\pm 1\tfrac12°$; cylindrical roller bearings have the lowest friction among heavy-duty types; needle roller bearings run without a cage.

## Appendix C. Source index

Primary textbook: Khurmi and Gupta, *A Textbook of Machine Design*, Chapter 27 (printed page numbers listed; PDF page is 21 higher). Secondary PRC board cross-references: Faires *Design of Machine Elements* (4th ed., Solution Manual Section 10, pp. 618-621), Llovido *Machine Design Reviewer* (Section R, pp. 76-80), and AERC Day 34 (Section IV, pp. 5-6).

| Printed page / source | Source content | Pack section |
|---|---|---|
| Khurmi 996-997 | 27.1, 27.2 introduction, advantages and disadvantages | 1 |
| Khurmi 997-999 | 27.3, 27.4 radial ball types; Figs. 27.1 to 27.3 | 2 |
| Khurmi 999-1001; AERC p. 6 | 27.5 standard dimensions and designation; Fig. 27.4; Table 27.1 | 3 |
| Khurmi 1001-1002; Llovido p. 79 | 27.6, 27.7 thrust ball and roller bearings; Figs. 27.5, 27.6 | 2 |
| Khurmi 1003-1005 | 27.8, 27.9 static load rating and equivalent load; Table 27.2 | 4 |
| Khurmi 1005-1006 | 27.10 life of a bearing; Table 27.3 | 5 |
| Khurmi 1006-1009; Llovido p. 80; Faires p. 618 | 27.11, 27.12 dynamic rating, equivalent load, Faires notation bridge; Table 27.4 | 6 |
| Khurmi 1009-1010 | 27.13 variable loads and cubic mean | 8 |
| Khurmi 1010; Faires pp. 619-621 | 27.14 Weibull reliability ($b = 1.17$ and $1.125$) | 9 |
| Khurmi 1011-1012 | Examples 27.1, 27.2 | 9 (Examples 6, 7) |
| Khurmi 1012-1014 | 27.15 selection procedure; Tables 27.5, 27.6 | 7 |
| Khurmi 1014-1017 | Examples 27.3 to 27.6 | 6 to 8 (Examples 1 to 4) |
| Khurmi 1018 | 27.16 materials, 27.17 lubrication, temperature limits | 10 |
| Khurmi 1018-1019 | Exercises 3 and 6 worked (Examples 8, 5); 1, 2, 4, 5 omitted | 8, 9 |

**Figures in `Images/`:** `15.11-01` through `15.11-08` (converted to `.webp` from the original pack diagrams) and `15.11-09` through `15.11-14` (generated `.webp` schematics and plots for Sections 1, 4, 5, 7, 8, and 10).

[^ex273]: In Example 27.3 the book selects No. 319 using $Y = 1.6$ (the row for $W_A/C_0 = 0.07$, taken from the first pick, No. 315). For No. 319 itself, $W_A/C_0 = 5000/112\,000 = 0.045$, which interpolates to $Y \approx 1.77$, $W \approx 11\,085$ N, and $C \approx 125$ kN. Because 125 kN exceeds 120 kN, a strict second iteration steps up to No. 320 ($C = 137$ kN). No. 319 remains the printed textbook answer and is what a board answer key normally matches.

[^ex276]: In Example 27.6 the printed denominator of the cubic mean writes $36 + 45 + 108 + 423$ (million rev). The fourth step is actually 432 million rev, and the book itself uses the correct total $L = 621 \times 10^6$ rev in the next line. Using 621 yields the book's reported $W = 5767$ N and $C = 49.2$ kN.
