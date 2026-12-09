---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Machine Design 2
topic: "Clutches & brakes"
subtopic:
  - Clutches & brakes
  - Clutches fundamentals
concepts:
  - positive (jaw) clutches and friction clutches
  - hydraulic and electromagnetic clutches
  - lining materials, friction coefficients, maximum pressure and temperature
  - single plate clutch construction and release clearance
  - uniform pressure and uniform wear theories
  - mean radius, number of pairs of surfaces, T = nμWR
  - multiple disc clutch, n = n1 + n2 - 1
  - pressure limits, spring load and wear take-up
  - slip, engagement time and heat dissipated per engagement
  - cone clutch torque, engaging and disengaging force
  - centrifugal clutch, shoe mass and shoe size
sources:
  - "Khurmi and Gupta, A Textbook of Machine Design, Ch. 24 Clutches, pp. 885-916"
  - "Llovido, Machine Design Reviewer (2012), Section Q Clutches, pp. 73-75"
  - "Machine Design Formula Summary (MDSP), p. 17"
status: unread
board-subject: MD
tags:
  - machine-design-2
  - reading-pack
  - clutches
semester: 4th Year - 2nd Semester
needs:
  - "[[Dry Friction and Applications]]"
  - "[[Shaft Design]]"
---
# Clutches

> [!abstract] Overview
> - **Section 1** separates positive (jaw) clutches from friction clutches, notes hydraulic and electromagnetic variants, and covers lining materials and operating limits.
> - **Section 2** walks through the physical parts, spline mounting, release levers, and operating clearance of a single plate clutch.
> - **Section 3** derives plate-clutch torque under **uniform pressure** and **uniform wear** and compares their pressure distributions (Examples 24.1 to 24.3).
> - **Section 4** extends the plate equation to multiple disc clutches, $n = n_1 + n_2 - 1$, including wear take-up and spring-load loss (Examples 24.9, 24.10).
> - **Section 5** analyses slip period, engagement time, and frictional heat dissipated during engagement (Example 24.6).
> - **Section 6** derives cone-clutch torque, wedging action, engaging force, and free-disengagement limits (Examples 24.11, 24.12).
> - **Section 7** covers centrifugal clutches, shoe mass, engagement speed, and lining width (Example 24.14).
> - **Section 8, Solving Guide, and Appendices A to C** provide eight folded self-checks, six under-three-minute board problem patterns, a consolidated formula sheet, twelve board traps, and the full source and figure index.

**Sources.** Khurmi and Gupta, *A Textbook of Machine Design*, Chapter 24 (pp. 885–916), cited as *(Khurmi Ch. 24, p. n)* with printed page numbers and original example numbers; Agerico U. Llovido, *Machine Design Reviewer* (2012), Section Q (pp. 73–75), cited as *(Llovido Sec. Q, p. n)*; and *Machine Design Formula Summary* (MDSP), p. 17, cited as *(MD Formula Summary, p. 17)*.

**How to read this pack.** Nearly every clutch calculation reduces to one master relation, $T = n\mu W R$, paired with the right choice of mean radius $R$. Section 3 establishes both theories for $R$; Sections 4, 6, and 7 adapt that same friction balance to stacked discs, conical faces, and radial centrifugal shoes. Design on **uniform wear** unless the problem explicitly specifies uniform pressure.

**Assumed background.** Coulomb dry friction and annular thrust-collar integration come from [[Dry Friction and Applications]]; watch the radius subscript swap, because Hibbeler writes $R_2$ for outer radius and $R_1$ for inner radius under axial load $P$, whereas Khurmi writes $r_1$ for outer radius and $r_2$ for inner radius under axial thrust $W$ (and Llovido writes outer and inner diameters $D$ and $d$ with friction coefficient $f$, axial force $P$, and pairs $N_p$). Power-torque conversion $T = 60P/(2\pi N)$ (and $\text{hp} = TN/63,000$ in IP units) comes from [[Shaft Design]], sunk keys and feather keys from [[Keys and Couplings]], and helical spring stiffness from [[Mechanical Springs]]. Sister pack: [[Brakes]] applies the same friction and thermal limits to retarding and stopping.

## 1. Clutch types and lining materials

Picture an engine flywheel spinning at 1,500 rpm directly in front of a stationary gearbox input shaft. If you bolted those two shafts together with a rigid coupling, you could never shift gears or stop the vehicle without stalling the engine. A **clutch** sits between the driving shaft and the driven shaft as a controlled mechanical disconnect: two mating hubs or friction discs that can be pressed together to accelerate the driven load smoothly, or separated to let the prime mover keep spinning. When a clutch fails in service, it either slips continuously under load, overheats and glazes its friction lining, or grabs violently and shocks the drivetrain.

> [!info] Clutch
> A **clutch** is a machine member used to connect a driving shaft to a driven shaft so that the driven shaft can be started or stopped at will while the driving shaft keeps running *(Khurmi Ch. 24, p. 885; Llovido Sec. Q, p. 73)*.
>
> **Two main mechanical families:**
> 1. **Positive clutches**: transmit torque by direct mechanical interlocking of jaws or teeth with **zero slip**. The simplest form is the **jaw (claw) clutch**.
> 2. **Friction clutches**: transmit torque by tangential friction between pressed surfaces. Used where shafts and machines must be started and stopped frequently or loaded gradually without shock *(Khurmi Ch. 24, pp. 885–886; Llovido Sec. Q, p. 73)*.

Beyond mechanical positive and friction clutches, board summaries also group **hydraulic (fluid) clutches**, which transmit torque through circulating oil between an impeller and runner, and **electromagnetic clutches**, which clamp friction plates or couple rotors using a magnetic field *(MD Formula Summary, p. 17)*.

![[15.8-01-jaw-clutches.webp|460]]
*Fig. 24.1. Positive jaw clutches showing (a) square jaws and (b) spiral jaws. (Khurmi Ch. 24, p. 886)*

A jaw clutch consists of two mating cast-iron or steel hubs facing each other on collinear shafts. One half is locked permanently to the driving shaft with a **sunk key** so it cannot slide axially; the mating half rides on a **feather key** on the driven shaft so it can slide axially into and out of mesh while still transmitting full shaft torque *(Khurmi Ch. 24, p. 886; Llovido Sec. Q, p. 73)*.

> [!info] Jaw clutch geometry
> - **Square jaws**: vertical driving faces transmit power in **either direction of rotation**, but the shafts must be stationary (or nearly stopped) to engage without impact damage.
> - **Spiral jaws**: sloped teeth are cut either left-hand or right-hand, so they transmit power in **one direction only** and can occasionally be engaged or disengaged **while in motion** *(Khurmi Ch. 24, p. 886)*.

> [!tip] Quick fact
> Positive jaw clutches give **zero slip** but cannot absorb starting shock. **Square jaws** drive in both directions (engage at rest); **spiral jaws** drive in one direction only (can engage at low speed) *(Khurmi Ch. 24, p. 886)*.

For a friction clutch to pick up a heavy stationary load without chattering or burning out, its mating surfaces must satisfy three physical requirements *(Khurmi Ch. 24, p. 886)*:
1. The lining must generate enough tangential friction to pick up and hold the load at **reasonably low normal pressure** so pedal and actuator forces stay manageable.
2. **Frictional heat must dissipate rapidly** with minimal tendency to grab or seize.
3. The backing plate must be stiff enough to distribute contact pressure evenly across the face.

Nearly all mechanical work lost to slip during engagement converts directly into heat at the interface. At microscopic contact peaks, flash temperatures can reach roughly **1,000 °C for about 0.0001 s**, which chars organic linings and warps steel plates if heat removal is poor *(Khurmi Ch. 24, p. 886)*.

> [!info] Desirable properties of clutch lining materials
> 1. **High and uniform** coefficient of friction across operating speeds and temperatures.
> 2. Resistance to degradation by **moisture and oil**.
> 3. Ability to withstand **high slip temperatures** without glazing or fading.
> 4. **High thermal conductivity** to carry interface heat into the metal backing.
> 5. High resistance to **wear and scoring** *(Khurmi Ch. 24, p. 887)*.

**Table 24.1. Properties of clutch friction lining materials** *(Khurmi Ch. 24, p. 887)*

| Friction surfaces | Condition | Coefficient of friction $\mu$ | Max temperature (°C) | Max pressure $p$ (N/mm²) |
|---|---|---|---|---|
| Cast iron on cast iron or steel | dry | 0.15 to 0.20 | 250 to 300 | 0.25 to 0.4 |
| Cast iron on cast iron or steel | in oil | 0.06 | 250 to 300 | 0.6 to 0.8 |
| Hardened steel on hardened steel | in oil | 0.08 | 250 | 0.8 (printed "0.8 to 0.8") |
| Bronze on cast iron or steel | in oil | 0.05 | 150 | 0.4 |
| Pressed asbestos on cast iron or steel | dry | 0.3 | 150 to 250 | 0.2 to 0.3 |
| Powder metal on cast iron or steel | dry | 0.4 | 550 | 0.3 |
| Powder metal on cast iron or steel | in oil | 0.1 | 550 | 0.8 |

Submerging a clutch in oil drops the friction coefficient to roughly one-third to one-half of its dry value, because the lubricant shears more easily than dry asperities. Designers accept that lower $\mu$ in wet clutches because circulating oil carries heat away continuously and prevents scoring, which permits **two to three times higher contact pressure** and allows a compact stack of small discs to carry heavy torque.

> [!tip] Quick fact
> Oil lowers $\mu$ by half to two-thirds but permits higher allowable contact pressure. Typical board values: **$\mu = 0.25$ to $0.30$** for dry molded/asbestos linings (Ferrodo) and **$\mu = 0.10$** for steel on bronze in oil *(Khurmi Ch. 24, pp. 887, 900)*.

> [!info] Design considerations for any friction clutch
> Select a stable lining material; keep moving parts **lightweight** to minimize rotational inertia at high speed; require **no external thrust** to hold the clutch engaged during steady running; provide **wear take-up** adjustment; allow easy lining replacement; ensure rapid **heat dissipation**; and guard projecting rotating parts *(Khurmi Ch. 24, p. 887)*.

Friction clutches split into two geometric groups by the direction of the clamping force *(Khurmi Ch. 24, p. 887; Llovido Sec. Q, pp. 73–74)*:
- **Axial friction clutches** (clamping force parallel to the shaft axis): **single plate**, **multiple disc**, and **cone clutches**.
- **Radial friction clutches** (clamping force perpendicular to the shaft axis): **centrifugal clutches** (and expanding-shoe clutches).

## 2. Single plate clutch

Look inside the bell housing between an automotive engine and its manual transmission. A flat circular steel **clutch plate**, riveted on both faces with friction lining (historically Ferrodo or molded composite), sits sandwiched between the heavy cast-iron **flywheel** on the crankshaft and a spring-loaded **pressure plate** housed inside a stamped cover bolted to the flywheel. The clutch plate hub slides along external **splines** on the driven (gearbox input) shaft, so it turns the gearbox shaft whenever it is clamped. When the lining wears too thin or the clamping springs lose preload, the plate slips under full throttle. That slip burns the facing and drops power delivery.

![[15.8-02-single-plate-clutch.webp|480]]
*Fig. 24.2. Cross-section of a single disc or plate clutch showing flywheel, clutch plate, pressure plate, clamping springs, release levers, and thrust bearing. (Khurmi Ch. 24, p. 888)*

> [!info] Construction and disengagement action
> - **Engaged (normal running):** A ring of helical compression **springs** pushes the pressure plate axially toward the flywheel so both cast-iron faces clamp the lined clutch plate. Because both faces of the clutch plate transmit friction torque simultaneously, a single plate clutch has **$n = 2$ active pairs of friction surfaces**. No external pedal force is needed to keep it engaged.
> - **Disengaged (pedal pressed):** Pressing the clutch pedal pushes the **thrust (release) bearing** axially inward against the inner ends of three **release levers (withdrawal fingers)**. Each lever pivots on a knife-edge fulcrum and pulls the pressure plate back away from the flywheel against the springs, freeing the clutch plate so the engine runs independently of the gearbox *(Khurmi Ch. 24, pp. 888–889)*.

Why keep a small air gap between the thrust bearing and the release fingers when the pedal is up? If the thrust bearing stayed pressed against the spinning release levers during normal driving, it would run continuously under load and partially unload the clamping springs. That preload causes premature bearing failure and clutch slip.

> [!tip] Quick fact
> Standard clearance between the **release (thrust) bearing** and the **release collar/fingers** in an automotive single plate clutch is **2 to 3 mm** *(MD Formula Summary, p. 17)*. A single plate clutch with both faces lined always has **$n = 2$** pairs of contact surfaces *(Khurmi Ch. 24, p. 891)*.

## 3. Torque of a plate clutch: uniform pressure and uniform wear

To size a plate clutch, we must translate the axial spring force $W$ into the maximum torque $T$ the lining can transmit before slipping. Imagine slicing the annular friction facing (outer radius $r_1$, inner radius $r_2$) into thin concentric rings of radius $r$ and radial width $dr$, each having area $dA = 2\pi r\,dr$. Every ring carries an axial force $\delta W = p\,(2\pi r\,dr)$ and produces a tangential friction force $\delta F = \mu\,\delta W$ acting at lever arm $r$, giving an elemental torque:

$$\delta T = r\,\mu\,\delta W = 2\pi\mu\,p\,r^2\,dr$$

![[15.8-03-disc-clutch-forces.webp|440]]
*Fig. 24.3. Forces on a disc clutch showing (a) axial thrust $W$ and contact pressure $p$ and (b) elementary ring of radius $r$ and width $dr$. (Khurmi Ch. 24, p. 889)*

Integrating $\delta W$ and $\delta T$ from $r_2$ to $r_1$ requires knowing how contact pressure $p$ varies with radius $r$. That physical question yields two classic design theories *(Khurmi Ch. 24, pp. 889–891)*.

### 3.1 Uniform pressure theory (new clutch)

When a clutch is brand new and its backing plates are completely flat and rigid, the clamping springs press the entire annular face evenly so that $p$ is constant at every radius:

$$p = \frac{W}{\pi(r_1^2 - r_2^2)}$$

Integrating $\delta T = 2\pi\mu p r^2\,dr$ from $r_2$ to $r_1$ and substituting $p$ gives the exact same annular thrust-collar integral derived in [[Dry Friction and Applications]] (Hibbeler p. 448):

$$T = \frac{2}{3}\pi\mu p\,(r_1^3 - r_2^3) = \mu W R, \qquad R = \frac{2}{3}\,\frac{r_1^3 - r_2^3}{r_1^2 - r_2^2}$$

In Llovido's diameter notation ($D = 2r_1$, $d = 2r_2$, friction coefficient $f$, axial force $P$, pairs $N_p$), this reads $T = N_p f P r_f$ with friction radius $r_f = \dfrac{1}{3}\dfrac{D^3 - d^3}{D^2 - d^2}$ *(Llovido Sec. Q, p. 75)*.

> [!info] Uniform pressure (new clutch)
> Contact pressure is constant across the face:
>
> $$p = \frac{W}{\pi(r_1^2 - r_2^2)} \qquad R = \frac{2}{3}\,\frac{r_1^3 - r_2^3}{r_1^2 - r_2^2} = \frac{1}{3}\,\frac{D^3 - d^3}{D^2 - d^2}$$
>
> *(Khurmi Ch. 24, pp. 889–890; Llovido Sec. Q, p. 75)*

### 3.2 Uniform wear theory (worn-in clutch)

Why does uniform pressure disappear after a few dozen engagements? Because the outer edge of the clutch plate travels faster than the inner edge ($V = \omega r$). Since abrasive wear rate is proportional to friction power per unit area ($p\,V$), uniform pressure wears away the outer rim faster than the inner rim. As the outer rim thins, the rigid pressure plate shifts load inward until the pressure drops at large radii and rises at small radii, reaching a steady state where axial wear is uniform across the face: $p\,V = \text{constant}$, which means $p\,r = C$ *(Khurmi Ch. 24, pp. 890–891)*.

![[15.8-04-uniform-wear.webp|300]]
*Fig. 24.4. Uniform axial wear geometry: the faster outer rim wears first until pressure redistributes to $p\,r = C$. (Khurmi Ch. 24, p. 890)*

Substituting $p = C/r$ into $\delta W = 2\pi p r\,dr = 2\pi C\,dr$ and $\delta T = 2\pi\mu C r\,dr$ and integrating from $r_2$ to $r_1$ yields simple linear formulas:

$$W = 2\pi C\,(r_1 - r_2) \qquad T = \pi\mu C\,(r_1^2 - r_2^2) = \mu W R, \qquad R = \frac{r_1 + r_2}{2} = \frac{D + d}{4}$$

Because $p = C/r$, contact pressure is **highest at the inner radius $r_2$** and **lowest at the outer radius $r_1$**:

$$p_{\max} = \frac{C}{r_2} \qquad p_{\min} = \frac{C}{r_1} \qquad p_{\text{av}} = \frac{W}{\pi(r_1^2 - r_2^2)}$$

![[15.8-11-pressure-distribution.webp|520]]
*Comparison of contact pressure profiles for uniform pressure ($p = 0.170\text{ N/mm}^2$, $R = 77.78\text{ mm}$) versus uniform wear ($p_{\max} = 0.255\text{ N/mm}^2$ at $r_2$, $R = 75.00\text{ mm}$) at $W = 4\text{ kN}$, $r_2 = 50\text{ mm}$, $r_1 = 100\text{ mm}$ (Khurmi Example 24.1 data).*

> [!info] General plate-clutch torque and design rule
> $$T = n\,\mu\,W\,R$$
>
> where $n$ is the number of **pairs of active friction surfaces** ($n = 2$ for a single plate clutch effective on both sides; $N_p$ in Llovido).
> - For the same axial thrust $W$, uniform pressure always gives a **larger** mean radius $R$ and higher torque than uniform wear, because more load sits near the outer rim.
> - **Design default:** Always design on **uniform wear** unless the problem explicitly states uniform pressure, because uniform wear gives the lower, conservative torque capacity and exposes the higher peak pressure $p_{\max}$ at the inner edge *(Khurmi Ch. 24, p. 891)*.

> [!tip] Quick fact
> Under uniform wear, $p\,r = C$ gives $p_{\max} = C/r_2$ at the **inner** radius, $p_{\min} = C/r_1$ at the **outer** radius, and $p_{\max}/p_{\min} = r_1/r_2$. Mean radius is simply the arithmetic mean $R = (r_1 + r_2)/2$, and radial face width is $b = r_1 - r_2$ *(Khurmi Ch. 24, p. 891)*.

> [!example] Worked Example 1. Pressures in a plate clutch (Khurmi Example 24.1)
> Determine the maximum, minimum, and average pressure in a plate clutch when the axial force is 4 kN. The inside radius of the contact surface is 50 mm and the outside radius is 100 mm. Assume uniform wear. *(Khurmi Ch. 24, pp. 892–893)*
>
> **Basis:** Uniform wear ($p\,r = C$); $W = 4,000\text{ N}$, $r_2 = 50\text{ mm}$, $r_1 = 100\text{ mm}$.
>
> **1. Wear constant $C$ and pressure extremes**
>
> $$W = 2\pi C(r_1 - r_2) \implies 4,000 = 2\pi C(100 - 50)$$
>
> $$C = \frac{4,000}{100\pi} = 12.73\text{ N/mm}$$
>
> $$p_{\max} = \frac{C}{r_2} = \frac{12.73}{50} = 0.2546\text{ N/mm}^2$$
>
> $$p_{\min} = \frac{C}{r_1} = \frac{12.73}{100} = 0.1273\text{ N/mm}^2$$
>
> **2. Average pressure**
>
> $$p_{\text{av}} = \frac{W}{\pi(r_1^2 - r_2^2)} = \frac{4,000}{\pi(100^2 - 50^2)} = 0.1698 \approx 0.17\text{ N/mm}^2$$
>
> > [!success] Answer
> > $p_{\max} = 0.2546\text{ N/mm}^2$ (inner edge), $p_{\min} = 0.1273\text{ N/mm}^2$ (outer edge), and $p_{\text{av}} = 0.17\text{ N/mm}^2$. Note that $p_{\max}/p_{\min} = r_1/r_2 = 2$.

> [!example] Worked Example 2. Uniform pressure, then uniform wear (Khurmi Example 24.2)
> A single driving plate with contact on each side transmits 110 kW at 1,250 rpm. The outer diameter of the contact surface is 300 mm and $\mu = 0.4$. (a) Assuming uniform pressure of $0.17\text{ N/mm}^2$, find the inner diameter. (b) With the same dimensions and axial thrust, find the maximum torque and maximum pressure once uniform wear is established. *(Khurmi Ch. 24, pp. 894–895)*
>
> **Basis:** Single plate clutch effective on both sides ($n = 2$); $P = 110\text{ kW}$, $N = 1,250\text{ rpm}$, $r_1 = 150\text{ mm}$, $\mu = 0.4$.
>
> **1. Transmitted torque and inner diameter (uniform pressure)**
>
> $$T = \frac{60 P}{2\pi N} = \frac{60 \times 110,000}{2\pi \times 1,250} = 840.3\text{ N}\cdot\text{m} \approx 840 \times 10^3\text{ N}\cdot\text{mm}$$
>
> $$W = p\pi(r_1^2 - r_2^2) = 0.17\pi(150^2 - r_2^2) = 0.5341(150^2 - r_2^2)$$
>
> $$T = n\mu W R = 2(0.4)\bigl[0.5341(150^2 - r_2^2)\bigr]\left[\frac{2}{3}\,\frac{150^3 - r_2^3}{150^2 - r_2^2}\right] = 0.2848(150^3 - r_2^3)$$
>
> $$840 \times 10^3 = 0.2848(3.375 \times 10^6 - r_2^3) \implies r_2^3 = 425.6 \times 10^3 \implies r_2 = 75.2\text{ mm}$$
>
> Rounding to $r_2 = 75\text{ mm}$ (matching Khurmi), $d_2 = 2r_2 = \mathbf{150\text{ mm}}$.
>
> **2. Torque at uniform wear with the same thrust**
>
> $$W = 0.17\pi(150^2 - 75^2) = 9,012\text{ N} \quad (\text{book: } 9,011\text{ N})$$
>
> $$R = \frac{r_1 + r_2}{2} = \frac{150 + 75}{2} = 112.5\text{ mm}$$
>
> $$T = n\mu W R = 2(0.4)(9,012)(112.5) = 811.1 \times 10^3\text{ N}\cdot\text{mm} = 811.1\text{ N}\cdot\text{m}$$
>
> **3. Maximum pressure at uniform wear**
>
> $$W = 2\pi p_{\max} r_2 (r_1 - r_2) \implies 9,012 = 2\pi p_{\max}(75)(150 - 75) = 35,343\,p_{\max}$$
>
> $$p_{\max} = \frac{9,012}{35,343} = 0.255\text{ N/mm}^2$$
>
> > [!success] Answer
> > Inner diameter $d_2 = 150\text{ mm}$; under uniform wear $T = 811\text{ N}\cdot\text{m}$ and $p_{\max} = 0.255\text{ N/mm}^2$.

> [!example] Worked Example 3. Sizing a plate from a pressure limit (Khurmi Example 24.3)
> A single plate clutch, effective on both sides, transmits 25 kW at 3,000 rpm. Determine the outer and inner diameters of the frictional surface and the required axial spring thrust if $\mu = 0.255$, the diameter ratio $d_1/d_2 = 1.25$, and the maximum pressure does not exceed $0.1\text{ N/mm}^2$. Assume uniform wear. *(Khurmi Ch. 24, pp. 895–896)*
>
> **Basis:** Uniform wear, $n = 2$, $r_1 = 1.25\,r_2$, $p_{\max} = 0.1\text{ N/mm}^2$.
>
> **1. Transmitted torque**
>
> $$T = \frac{60 \times 25,000}{2\pi \times 3,000} = 79.58\text{ N}\cdot\text{m} = 79,580\text{ N}\cdot\text{mm}$$
>
> **2. Express $W$ and $R$ in terms of $r_2$**
>
> $$C = p_{\max} r_2 = 0.1\,r_2$$
>
> $$W = 2\pi C(r_1 - r_2) = 2\pi(0.1\,r_2)(1.25\,r_2 - r_2) = 0.1571\,r_2^2$$
>
> $$R = \frac{r_1 + r_2}{2} = \frac{1.25\,r_2 + r_2}{2} = 1.125\,r_2$$
>
> **3. Solve the torque equation for $r_2$**
>
> $$79,580 = 2(0.255)(0.1571\,r_2^2)(1.125\,r_2) = 0.09014\,r_2^3$$
>
> $$r_2 = \left(\frac{79,580}{0.09014}\right)^{1/3} = 95.94 \approx 96\text{ mm}, \qquad r_1 = 1.25(96) = 120\text{ mm}$$
>
> **4. Axial spring thrust**
>
> $$W = 0.1571(96)^2 = 1,448\text{ N} \quad (\text{book: } 1,447\text{ N})$$
>
> > [!success] Answer
> > $d_1 = 240\text{ mm}$, $d_2 = 192\text{ mm}$, and axial spring thrust $W \approx 1,447\text{ N}$.

## 4. Multiple disc clutch

When a motorcycle engine, automatic transmission, or machine-tool headstock must transmit high torque inside a tight radial envelope, a single large plate will not fit. A **multiple disc clutch** solves the space constraint by stacking several alternating friction discs along the shaft axis inside an oil-bathed drum. Thin **inside discs** (typically hardened steel) ride on splines on the driven shaft, while **outside discs** (typically bronze or lined steel) engage axial grooves or bolts inside the outer housing keyed to the driving shaft. Because the same axial clamping force $W$ passes straight through the entire stack in series, every mating interface between an inside disc and an outside disc transmits $\mu W R$. If the discs warp from overheating or oil circulation fails, the pack drags when disengaged and loses spring preload rapidly as wear accumulates across every surface.

![[15.8-05-multiple-disc-clutch.webp|480]]
*Fig. 24.5. Multiple disc clutch showing alternating steel discs on the driven shaft and bronze discs in the outer driving housing. (Khurmi Ch. 24, p. 892)*

Why alternate steel and bronze discs in oil? Dissimilar metals resist galling and adhesive seizing under high bearing pressure, and the oil film carries friction heat out of the tightly packed stack *(Khurmi Ch. 24, pp. 891–892)*.

> [!info] Active pairs of surfaces and torque
> If there are $n_1$ discs on the driving shaft and $n_2$ discs on the driven shaft, arranged alternately, the number of **pairs of contact surfaces** is one less than the total disc count:
>
> $$n = n_1 + n_2 - 1 \qquad T = n\,\mu\,W\,R$$
>
> The mean radius $R$ uses the exact same uniform-pressure or uniform-wear formula from Section 3 *(Khurmi Ch. 24, p. 892)*.

> [!tip] Quick fact
> Total contact pairs $n = n_1 + n_2 - 1$ is always **one less than the total number of discs** (for example, 3 steel + 2 bronze = 5 discs gives $n = 4$ pairs). When a calculation produces a fractional $n$, round **up** to the next whole even pair count to keep the discs alternating symmetrically, then recompute the actual axial force $W'$ and actual pressures *(Khurmi Ch. 24, pp. 892, 900)*.

Watch how wear affects a multiple disc clutch: if each friction **surface** wears by thickness $\delta$, a stack with $n$ pairs of mating surfaces has $2n$ individual wearing faces. Total axial travel of the pressure plate is $2n\delta$, which lets the clamping springs expand by $2n\delta$ and drop their axial load by $\Delta W = (\text{total spring stiffness}) \times 2n\delta$ *(Khurmi Ch. 24, p. 902)*.

> [!example] Worked Example 4. Number of discs and actual pressures (Khurmi Example 24.9)
> A multiple disc clutch has steel on bronze plates running in oil ($\mu = 0.1$) and transmits 4.5 kW at 750 rpm. The inner and outer radii of contact are 40 mm and 70 mm, and the allowable average pressure is $0.35\text{ N/mm}^2$. Find the number of discs, the actual axial force, and the actual average and maximum pressures. *(Khurmi Ch. 24, pp. 900–901)*
>
> **Basis:** Uniform wear for torque ($R = (r_1 + r_2)/2$); limiting axial force based on allowable average pressure $p_{\text{av}} = 0.35\text{ N/mm}^2$.
>
> **1. Required torque and trial number of pairs**
>
> $$T = \frac{60 \times 4,500}{2\pi \times 750} = 57.30\text{ N}\cdot\text{m} = 57,300\text{ N}\cdot\text{mm}$$
>
> $$R = \frac{r_1 + r_2}{2} = \frac{70 + 40}{2} = 55\text{ mm}$$
>
> $$W = p_{\text{av}}\,\pi(r_1^2 - r_2^2) = 0.35\,\pi(70^2 - 40^2) = 3,629\text{ N} \quad (\text{book: } 3,630\text{ N})$$
>
> $$57,300 = n(0.1)(3,629)(55) = 19,957\,n \implies n = 2.87$$
>
> Round up to an even pair count: **$n = 4$ pairs**, which requires $n + 1 = 5$ discs (**3 steel and 2 bronze**).
>
> **2. Actual axial force for $n = 4$ pairs**
>
> $$T' = \frac{57,300}{4} = 14,325\text{ N}\cdot\text{mm per pair}$$
>
> $$14,325 = \mu W' R = 0.1\,W'\,(55) \implies W' = \frac{14,325}{5.5} = 2,604.5\text{ N}$$
>
> **3. Actual average and maximum pressures**
>
> $$p'_{\text{av}} = \frac{W'}{\pi(r_1^2 - r_2^2)} = \frac{2,604.5}{\pi(70^2 - 40^2)} = 0.251\text{ N/mm}^2$$
>
> $$W' = 2\pi p_{\max} r_2 (r_1 - r_2) \implies 2,604.5 = 2\pi p_{\max}(40)(70 - 40) = 7,540\,p_{\max}$$
>
> $$p_{\max} = \frac{2,604.5}{7,540} = 0.345\text{ N/mm}^2$$
>
> > [!success] Answer
> > 5 discs (3 steel, 2 bronze; $n = 4$ pairs); actual axial force $W' \approx 2,605\text{ N}$; $p'_{\text{av}} = 0.25\text{ N/mm}^2$; $p_{\max} = 0.345\text{ N/mm}^2$. Both actual pressures sit safely below the $0.35\text{ N/mm}^2$ limit.

> [!example] Worked Example 5. Spring load when new, then power after wear (Khurmi Example 24.10)
> A multiple disc clutch has three discs on the driving shaft and two on the driven shaft ($n = 4$). Outer and inner contact diameters are 240 mm and 120 mm, $\mu = 0.3$, and it transmits 25 kW at 1,575 rpm. (a) Find the spring load assuming uniform pressure when new. (b) If six springs each of stiffness 13 kN/m supply the load and each contact surface wears by 1.25 mm, find the maximum power after wear assuming uniform wear. *(Khurmi Ch. 24, pp. 901–902)*
>
> **Basis:** $n = 3 + 2 - 1 = 4$ pairs (8 individual wearing surfaces); $r_1 = 120\text{ mm}$, $r_2 = 60\text{ mm}$.
>
> **1. Axial spring load when new (uniform pressure)**
>
> $$T = \frac{60 \times 25,000}{2\pi \times 1,575} = 151.6\text{ N}\cdot\text{m} = 151.6 \times 10^3\text{ N}\cdot\text{mm}$$
>
> $$R = \frac{2}{3}\,\frac{120^3 - 60^3}{120^2 - 60^2} = 93.33\text{ mm}$$
>
> $$151.6 \times 10^3 = 4(0.3)\,W\,(93.33) = 112.0\,W \implies W = 1,353\text{ N}$$
>
> **2. Spring force lost due to wear**
>
> Eight individual wearing surfaces each lose 1.25 mm:
>
> $$\text{Total wear} = 8 \times 1.25\text{ mm} = 10\text{ mm} = 0.010\text{ m}$$
>
> $$\Delta W = 6 \times (13,000\text{ N/m}) \times 0.010\text{ m} = 780\text{ N}$$
>
> $$W_{\text{worn}} = 1,353 - 780 = 573\text{ N}$$
>
> **3. Maximum power after wear (uniform wear)**
>
> $$R_{\text{wear}} = \frac{120 + 60}{2} = 90\text{ mm} = 0.090\text{ m}$$
>
> $$T_{\text{worn}} = n\mu W_{\text{worn}} R_{\text{wear}} = 4(0.3)(573)(0.090) = 61.9\text{ N}\cdot\text{m} \quad (\text{book: } 62\text{ N}\cdot\text{m})$$
>
> $$P_{\text{worn}} = \frac{2\pi N T_{\text{worn}}}{60} = \frac{2\pi(1,575)(61.9)}{60} = 10,213\text{ W} \approx 10.2\text{ kW}$$
>
> > [!success] Answer
> > New spring load $W = 1,353\text{ N}$; after wear the spring force drops to $573\text{ N}$ and maximum transmitted power falls to $10.2\text{ kW}$ (book prints $10.227\text{ kW}$ using the rounded $62\text{ N}\cdot\text{m}$).

## 5. Slip and heat during engagement

Every time a driver releases the clutch pedal to launch a car or engage a heavy flywheel, the driving and driven shafts spin at different angular velocities until friction brings them to a common speed. While the two faces slide relative to each other over a **slip period $\Delta t$**, the constant clutch torque $T$ acts through the relative slip angle $\theta_{\text{slip}}$. That work converts mechanical energy directly into heat at the lining. If frequent engagements dump heat faster than the housing can radiate and convect it away, the facing overheats, loses friction (thermal fade), and burns.

![[15.8-12-slip-engagement-speed.webp|520]]
*Speed-time profile during engagement of a constant-speed motor ($\omega_e$) with a stationary inertia load ($\omega_0$ accelerating at $\alpha = T/I$). The shaded area equals the relative slip angle $\theta_{\text{slip}} = \frac{1}{2}\omega\Delta t$ (data from Khurmi Example 24.11).*

> [!info] Slip period, slip angle, and frictional heat
> Let $\omega_e, \alpha_e$ be the initial angular velocity and angular acceleration of the driving (engine) side, and $\omega_0, \alpha_0$ those of the driven (output) side:
> 1. **Slip period:** $\Delta t = \left|\dfrac{\omega_0 - \omega_e}{\alpha_e - \alpha_0}\right|$
> 2. **Angle turned by each side during slip:** $\theta = \omega\,\Delta t + \dfrac{1}{2}\alpha\,(\Delta t)^2$
> 3. **Relative slip angle:** $\theta_{\text{slip}} = |\theta_0 - \theta_e|$, and revolutions of slip $= \theta_{\text{slip}} / (2\pi)$.
> 4. **Heat dissipated per engagement:**
>
> $$Q = T\,\theta_{\text{slip}}$$
>
> *(Khurmi Ch. 24, pp. 898–899)*

> [!tip] Quick fact
> When a constant-speed motor accelerates a stationary flywheel of inertia $I$ from rest to angular speed $\omega$ under constant clutch torque $T$, the slip time is $t = I\omega/T$, the slip angle is $\theta_{\text{slip}} = \frac{1}{2}\omega t$, and the **heat lost in slipping equals exactly the final kinetic energy stored**, $Q = \frac{1}{2}I\omega^2$ regardless of $T$ or $\mu$ *(Khurmi Ch. 24, p. 908)*.

> [!example] Worked Example 6. Revolutions of slip and heat per engagement (Khurmi Example 24.6)
> A single plate clutch with maximum torque 250 N·m at 2,000 rpm and outside diameter 250 mm is engaged at a car speed of 55 km/h. During engagement the engine torque is 100 N·m, car mass is 1,500 kg, wheel diameter is 0.7 m, engine-side moment of inertia is $1\text{ kg}\cdot\text{m}^2$, differential gear ratio is 5, and the torque at the rear wheels accelerating the car is 175 N·m. Find the revolutions of slip and the heat dissipated per engagement. *(Khurmi Ch. 24, pp. 898–899)*
>
> **Basis:** Rigid driveline with gear ratio 5 between clutch output shaft and rear wheels; follow Khurmi's intermediate rounding to match textbook benchmark values (see footnote for exact precision).
>
> **1. Initial angular speeds**
>
> $$\omega_e = \frac{2\pi(2,000)}{60} = 210\text{ rad/s}$$
>
> $$V = \frac{55 \times 1,000}{3,600} = 15.3\text{ m/s}, \qquad \omega_W = \frac{V}{r_W} = \frac{15.3}{0.35} = 43.7\text{ rad/s}$$
>
> $$\omega_0 = 5 \times 43.7 = 218.5\text{ rad/s}$$
>
> **2. Angular accelerations of both sides**
>
> $$\alpha_e = \frac{T_e - T}{I} = \frac{100 - 250}{1} = -150\text{ rad/s}^2$$
>
> $$F_a = \frac{175}{0.35} = 500\text{ N}, \qquad a = \frac{500}{1,500} = 0.33\text{ m/s}^2$$
>
> $$\alpha_0 = \frac{a \times 5}{r_W} = \frac{0.33 \times 5}{0.35} = 4.7\text{ rad/s}^2$$
>
> **3. Slip period and relative slip angle**
>
> $$\Delta t = \frac{218.5 - 210}{4.7 + 150} = 0.055\text{ s}$$
>
> $$\theta_e = 210(0.055) - \frac{1}{2}(150)(0.055)^2 = 11.32\text{ rad}$$
>
> $$\theta_0 = 218.5(0.055) + \frac{1}{2}(4.7)(0.055)^2 = 12.0\text{ rad}$$
>
> $$\theta_{\text{slip}} = 12.0 - 11.32 = 0.68\text{ rad} = \frac{0.68}{2\pi} = 0.11\text{ rev}$$
>
> **4. Heat dissipated**
>
> $$Q = T\,\theta_{\text{slip}} = 250 \times 0.68 = 170\text{ J}\text{[^ex246]}$$
>
> > [!success] Answer
> > About $0.11\text{ rev}$ of slip and $170\text{ J}$ of heat dissipated per engagement.

## 6. Cone clutch

Picture two matching tapered cups nesting into each other along the shaft axis: a hollow cast-iron female cone keyed to the driving shaft, and a solid lined male cone sliding on a feather key along the driven shaft. Because the friction face sits at a shallow **semi-cone angle $\alpha$** relative to the shaft axis, pushing the male cone in with a modest axial spring force $W$ wedges the cones together and generates a much larger normal force $W_n = W/\sin\alpha$. That mechanical wedging lets a single pair of surfaces transmit high torque with a small axial spring, which is why cone clutches appear in synchronizer rings inside manual gearboxes, winches, and older heavy machinery (even though disc clutches replaced them as primary automotive clutches). Their main failure mode is **seizing (wedging tight)** if $\alpha$ is made too small. The operator must then pull the cone back out by force.

![[15.8-06-cone-clutch.webp|460]]
*Fig. 24.6. Cone clutch assembly with outer driving cone, sliding inner driven cone on a feather key, axial spring, and disengaging fork. (Khurmi Ch. 24, p. 903)*

A cone clutch has **one pair of contact surfaces** ($n = 1$), with the driven cone typically lined with leather, wood, cork, or asbestos *(Khurmi Ch. 24, pp. 902–903; Llovido Sec. Q, p. 74)*.

![[15.8-07-cone-frustum.webp|440]]
*Fig. 24.7. Geometry of the conical friction frustum showing semi-cone angle $\alpha$, slant face width $b$, outer radius $r_1$, and inner radius $r_2$. (Khurmi Ch. 24, p. 904)*

On an elementary frustum ring of radius $r$ and slant width $dl = dr\,\operatorname{cosec}\alpha$, the ring area is $dA = 2\pi r\,dr\,\operatorname{cosec}\alpha$. Normal force on the ring is $\delta W_n = p_n\,dA$, while its axial component is $\delta W = \delta W_n\sin\alpha = 2\pi p_n r\,dr$. Notice that $\sin\alpha$ cancels in the axial force integral, so $W$ keeps the exact same formula as a flat plate clutch, while the torque gains the wedging multiplier $\operatorname{cosec}\alpha = 1/\sin\alpha$ *(Khurmi Ch. 24, pp. 904–906)*.

> [!info] Torque of a cone clutch
> **Uniform pressure:**
>
> $$W = \pi p_n(r_1^2 - r_2^2) \qquad T = \mu W\operatorname{cosec}\alpha \cdot \frac{2}{3}\,\frac{r_1^3 - r_2^3}{r_1^2 - r_2^2}$$
>
> **Uniform wear** ($p_n\,r = C$):
>
> $$W = 2\pi C(r_1 - r_2) \qquad T = \mu W R\operatorname{cosec}\alpha = \mu W_n R, \qquad R = \frac{r_1 + r_2}{2} = \frac{D + d}{4}$$
>
> Using slant face width $b = (r_1 - r_2)/\sin\alpha$ and total normal force $W_n = p_n(2\pi R b)$:
>
> $$W = W_n\sin\alpha \qquad T = 2\pi\mu\,p_n R^2 b$$
>
> *(Khurmi Ch. 24, pp. 905–907; Llovido Sec. Q, p. 75)*

![[15.8-08-cone-forces.webp|440]]
*Fig. 24.8. Force equilibrium on a cone face during (a) steady running and (b) sliding engagement with axial friction resistance $\mu W_n\cos\alpha$. (Khurmi Ch. 24, p. 906)*

During steady operation after the cones lock, no axial sliding occurs, so only the normal-force component $W = W_n\sin\alpha$ acts axially. During engagement, however, the male cone slides axially into the female cone. That axial motion creates a friction component $\mu W_n\cos\alpha$ opposing entry. Experimental tests show that vibration and rotational slip make this axial friction only **25% effective** during engagement *(Khurmi Ch. 24, p. 907)*:

> [!info] Engaging force and free-disengagement condition
> - **Steady running axial force:** $W = W_n\sin\alpha$
> - **Axial force required to engage (Khurmi 25% rule):**
>
> $$W_e = W_n(\sin\alpha + 0.25\,\mu\cos\alpha)$$
>
> - **Free disengagement:** The cone releases on its own when the spring is unloaded only if the axial wedging pushback exceeds friction: **$\tan\alpha > \mu$**.
> - **Forced disengagement** (if $\tan\alpha < \mu$, the cone is self-locking): pulling it out requires axial force
>
> $$W_d = W_n(\mu\cos\alpha - \sin\alpha)$$
>
> *(Khurmi Ch. 24, p. 907; MD Formula Summary, p. 17)*

> [!tip] Quick fact
> Standard semi-cone angle $\alpha$ is **$12.5^\circ$** under SAE practice for leather, asbestos, or cork-insert linings (board summaries also list $7.5^\circ$ to $30^\circ$ across all cone clutches, and Khurmi uses $12^\circ$ to $15^\circ$). Below about $8^\circ$, $\tan\alpha < \mu$ and the cone wedges shut *(Khurmi Ch. 24, p. 907; MD Formula Summary, p. 17)*.

> [!example] Worked Example 7. Cone torque, run-up time, and energy lost (Khurmi Example 24.11)
> An engine developing power at 900 rpm drives a stationary flywheel (mass 14 kg, radius of gyration 160 mm) through a cone clutch of effective diameter 80 mm, semi-cone angle $15^\circ$, $\mu = 0.3$, and axial force 200 N. Find the slipping torque, the time for the flywheel to reach full speed, and the energy lost in slipping. *(Khurmi Ch. 24, pp. 907–908)*
>
> **Basis:** Uniform wear with mean radius $R = 40\text{ mm}$; constant-speed motor accelerating a stationary inertia load.
>
> **1. Slipping torque**
>
> $$T = \mu W R\operatorname{cosec}\alpha = 0.3(200\text{ N})(0.040\text{ m})\,\operatorname{cosec}15^\circ = 9.273\text{ N}\cdot\text{m}$$
>
> **2. Time to reach full speed**
>
> $$I = m k^2 = 14\text{ kg} \times (0.16\text{ m})^2 = 0.3584\text{ kg}\cdot\text{m}^2$$
>
> $$\alpha_{\text{acc}} = \frac{T}{I} = \frac{9.273}{0.3584} = 25.87\text{ rad/s}^2$$
>
> $$\omega = \frac{2\pi(900)}{60} = 94.25\text{ rad/s} \quad (\text{book: } 94.26\text{ rad/s})$$
>
> $$t = \frac{\omega}{\alpha_{\text{acc}}} = \frac{94.25}{25.87} = 3.64\text{ s}$$
>
> **3. Energy lost in slipping**
>
> $$\theta_{\text{slip}} = \frac{0 + 94.25}{2} \times 3.643 = 171.7\text{ rad}$$
>
> $$E_{\text{lost}} = T\,\theta_{\text{slip}} = 9.273 \times 171.7 = 1,592\text{ J} \quad (\text{book: } 1,591\text{ N}\cdot\text{m})$$
>
> > [!success] Answer
> > $T = 9.273\text{ N}\cdot\text{m}$, run-up time $t = 3.64\text{ s}$, and energy lost $E_{\text{lost}} \approx 1,591\text{ J}$. Final flywheel kinetic energy is $\frac{1}{2}I\omega^2 = 1,592\text{ J}$. Slip heat therefore equals stored kinetic energy.

> [!example] Worked Example 8. Face width and engaging spring force (Khurmi Example 24.12)
> A cone clutch built inside an engine flywheel transmits 45 kW at 1,000 rpm. The face angle is $12.5^\circ$, mean diameter is 500 mm, $\mu = 0.2$, and normal pressure must not exceed $0.1\text{ N/mm}^2$. Find the face width and the axial spring force required to engage the clutch. *(Khurmi Ch. 24, p. 908)*
>
> **Basis:** Uniform wear; $R = 250\text{ mm}$, $\alpha = 12.5^\circ$, $p_n = 0.1\text{ N/mm}^2$.
>
> **1. Transmitted torque and face width**
>
> $$T = \frac{60 \times 45,000}{2\pi \times 1,000} = 429.7\text{ N}\cdot\text{m} \approx 430 \times 10^3\text{ N}\cdot\text{mm}$$
>
> $$T = 2\pi\mu p_n R^2 b \implies 430 \times 10^3 = 2\pi(0.2)(0.1)(250)^2 b = 7,854\,b$$
>
> $$b = \frac{430 \times 10^3}{7,854} = 54.7\text{ mm} \implies \text{use } \mathbf{55\text{ mm}}$$
>
> **2. Normal force and engaging spring force**
>
> $$W_n = p_n(2\pi R b) = 0.1 \times 2\pi(250)(55) = 8,639\text{ N} \quad (\text{book: } 8,640\text{ N})$$
>
> $$W_e = W_n(\sin\alpha + 0.25\mu\cos\alpha) = 8,639(\sin 12.5^\circ + 0.25 \times 0.2\cos 12.5^\circ) = 2,292\text{ N} \quad (\text{book: } 2,290\text{ N})$$
>
> > [!success] Answer
> > Face width $b = 55\text{ mm}$ and axial engaging spring force $W_e \approx 2,290\text{ N}$.

## 7. Centrifugal clutch

Walk up to a small petrol-powered concrete mixer, go-kart, chainsaw, or electric-motor belt pulley that starts heavy fans without tripping the breaker. Built straight inside the driven pulley drum is a **centrifugal clutch**: a central driving **spider** carrying four or more heavy friction-lined **shoes** that slide radially outward in guides, pulled inward by tension springs. At idle or low startup speed, the springs hold the shoes clear of the drum so the motor accelerates freely under zero load. Once speed crosses the engagement threshold, outward centrifugal force overcomes the spring tension and presses the shoes radially against the inner drum rim. The drive picks up the load automatically without a pedal or lever. If a spring breaks or stretches, the shoe drags at idle and overheats the drum.

![[15.8-09-centrifugal-clutch.webp|460]]
*Fig. 24.10. Centrifugal clutch showing four friction-lined shoes sliding radially on a driving spider inside a driven pulley drum. (Khurmi Ch. 24, p. 910)*

Why set engagement to begin at roughly **three-quarters of full running speed** ($\omega_1 = \frac{3}{4}\omega$)? An electric motor draws peak starting current near zero speed and a small internal combustion engine stalls if loaded at idle; delaying engagement until $0.75\omega$ lets the prime mover reach its stable torque band before picking up the driven load *(Khurmi Ch. 24, pp. 910–911)*.

![[15.8-10-centrifugal-shoe-forces.webp|300]]
*Fig. 24.11. Free-body force balance on one shoe: outward centrifugal force $P_c$, inward spring force $P_s$, normal rim reaction $P_c - P_s$, and tangential friction force $F$. (Khurmi Ch. 24, p. 911)*

> [!info] Design equations for a centrifugal clutch
> Let $m$ = mass of each shoe (kg), $n$ = number of shoes, $r$ = radial distance from shaft axis to the shoe center of gravity (m), $R$ = inside radius of the pulley drum (m), $\omega = 2\pi N/60$ = running angular speed (rad/s), and $\omega_1$ = angular speed at which engagement begins (typically $\omega_1 = \frac{3}{4}\omega$).
>
> **1. Net radial pressing force and torque:**
>
> $$P_c = m\omega^2 r \qquad P_s = m\omega_1^2 r = \frac{9}{16}\,m\omega^2 r \qquad P_c - P_s = \frac{7}{16}\,m\omega^2 r$$
>
> $$F = \mu(P_c - P_s) \qquad T = n\,F\,R = n\,\mu\,(P_c - P_s)\,R$$
>
> **2. Shoe contact dimensions** (contact arc $\theta$ usually $60^\circ = \pi/3\text{ rad}$, contact length $l = \theta R$, allowable pressure $p \approx 0.1\text{ N/mm}^2$):
>
> $$l\,b\,p = P_c - P_s$$
>
> **3. Spring load:** Each spring carries $P_s = m\omega_1^2 r$ at engagement *(Khurmi Ch. 24, pp. 910–912)*.

> [!tip] Quick fact
> Keep **$r$** (radius to the shoe center of gravity, used in $P_c = m\omega^2 r$ and $P_s = m\omega_1^2 r$) separate from **$R$** (inside drum radius, used in $T = n\mu(P_c - P_s)R$ and arc length $l = \theta R$). Radial clearance between shoe and drum (about 1.5 mm) is normally neglected; if clearance $c$ is specified, replace $r$ with $r_1 = r + c$ in both $P_c$ and $P_s$ *(Khurmi Ch. 24, p. 911 footnote)*.

> [!example] Worked Example 9. Shoe mass and shoe width (Khurmi Example 24.14)
> A centrifugal clutch transmits 15 kW at 900 rpm using four shoes. Engagement begins at 3/4 of the running speed. Inside radius of the pulley rim is 150 mm, center of gravity of each shoe lies at $r = 120\text{ mm}$, and $\mu = 0.25$ (Ferrodo). Determine the mass and size of each shoe. *(Khurmi Ch. 24, pp. 912–913)*
>
> **Basis:** $n = 4$ shoes, $\omega_1 = 0.75\,\omega$, shoe arc $\theta = 60^\circ = \pi/3\text{ rad}$, allowable lining pressure $p = 0.1\text{ N/mm}^2$.
>
> **1. Angular speeds and radial forces per unit mass**
>
> $$\omega = \frac{2\pi(900)}{60} = 94.25\text{ rad/s}, \qquad \omega_1 = 0.75(94.25) = 70.69\text{ rad/s}$$
>
> $$P_c = m\omega^2 r = m(94.25)^2(0.12) = 1,066\,m\text{ N}$$
>
> $$P_s = m\omega_1^2 r = m(70.69)^2(0.12) = 599.6\,m \approx 600\,m\text{ N}$$
>
> $$P_c - P_s = 466.3\,m\text{ N}$$
>
> **2. Mass of each shoe**
>
> $$T = \frac{60 \times 15,000}{2\pi \times 900} = 159.2\text{ N}\cdot\text{m}$$
>
> $$159.2 = n\mu(P_c - P_s)R = 4(0.25)(466.3\,m)(0.15) = 69.95\,m$$
>
> $$m = \frac{159.2}{69.95} = \mathbf{2.275\text{ kg}} \quad (\text{book: } 2.27\text{ kg})$$
>
> **3. Shoe contact length and width**
>
> $$l = \theta R = \frac{\pi}{3}(150\text{ mm}) = 157.1\text{ mm}$$
>
> $$P_c - P_s = 466.3(2.275) = 1,061\text{ N} \quad (\text{book using } 2.27\text{ kg: } 1,058\text{ N})$$
>
> $$l\,b\,p = P_c - P_s \implies (157.1\text{ mm})(b)(0.1\text{ N/mm}^2) = 1,061\text{ N} \implies b = 67.5\text{ mm} \quad (\text{book: } 67.4\text{ mm})$$
>
> > [!success] Answer
> > Each shoe has mass $m \approx 2.27\text{ kg}$, contact arc length $l = 157\text{ mm}$, and face width $b \approx 67.4\text{ mm}$.

## 8. Self-checks

> [!question]- 1. Why is uniform wear used as the design default unless uniform pressure is stated?
> > [!success]- Answer
> > For the same axial clamping thrust $W$, uniform pressure (a new, flat clutch) yields a larger mean friction radius and higher torque than uniform wear. Once the faster-moving outer rim wears down, the clutch settles to uniform wear ($p\,r = C$), giving the lower, safer torque capacity and the higher peak pressure at the inner radius.

> [!question]- 2. Where does peak pressure occur under uniform wear, and how does $p_{\max}/p_{\min}$ depend on the radii?
> > [!success]- Answer
> > Peak pressure occurs at the **inner radius $r_2$**, since $p = C/r$. The ratio is $p_{\max}/p_{\min} = r_1/r_2$.

> [!question]- 3. How many active pairs of contact surfaces exist in a multiple disc clutch with 4 discs on the driving shaft and 3 on the driven shaft?
> > [!success]- Answer
> > $n = n_1 + n_2 - 1 = 4 + 3 - 1 = 6$ pairs of contact surfaces.

> [!question]- 4. A multiple disc clutch with $n = 4$ pairs loses 1.0 mm of thickness on every individual wearing surface. How far does the pressure plate move axially?
> > [!success]- Answer
> > Four pairs of mating surfaces contain $2n = 8$ individual wearing faces, so the pressure plate moves $8 \times 1.0 = 8.0\text{ mm}$. The springs therefore expand by 8.0 mm and lose clamping thrust.

> [!question]- 5. Why is the axial force needed to engage a cone clutch larger than the axial force holding it during steady running?
> > [!success]- Answer
> > During engagement the male cone slides axially into the female cone and sets up an axial friction component $\mu W_n\cos\alpha$ opposing entry. Khurmi takes that axial friction as 25% effective: $W_e = W_n(\sin\alpha + 0.25\mu\cos\alpha)$, whereas steady running requires only $W = W_n\sin\alpha$.

> [!question]- 6. What geometric inequality guarantees free disengagement of a cone clutch?
> > [!success]- Answer
> > $\tan\alpha > \mu$. If $\tan\alpha < \mu$, the cone wedges shut and requires an axial pulling force $W_d = W_n(\mu\cos\alpha - \sin\alpha)$ to release.

> [!question]- 7. In a centrifugal clutch engaging at 3/4 of full speed, what fraction of $P_c$ presses the shoe against the drum rim?
> > [!success]- Answer
> > Since $P_s = m(0.75\omega)^2 r = \frac{9}{16}P_c$, the net pressing force is $P_c - P_s = \frac{7}{16}P_c$.

> [!question]- 8. How much heat is dissipated when a constant-speed motor accelerates a stationary flywheel of inertia $I$ from rest to speed $\omega$?
> > [!success]- Answer
> > $Q = T\theta_{\text{slip}} = \frac{1}{2}I\omega^2$, which equals the final kinetic energy stored in the flywheel regardless of clutch torque $T$ or $\mu$.

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. Single plate clutch torque, power, or diameter sizing**
- **Spot it:** "single plate clutch", "both sides effective", "uniform wear", "$d_1/d_2$ ratio", "maximum pressure".
- **3-Minute Steps:** 1) Compute $T = 60P/(2\pi N)$ in N·mm (or $T = 63,000\,\text{hp}/N$ in in·lb). 2) Set $n = 2$. 3) Under uniform wear, write $W = 2\pi p_{\max} r_2(r_1 - r_2)$ and $R = (r_1 + r_2)/2$ in terms of $r_2$. 4) Substitute into $T = n\mu W R$ and take the cube root for $r_2$. 5) Compute $W$ from $r_2$.
- **Traps & conventions:** Maximum pressure acts at the **inner** radius $r_2$; average pressure is $W/[\pi(r_1^2 - r_2^2)]$; keep all lengths in mm when $p$ is in N/mm² (MPa).
- **Sanity check:** $r_2/r_1$ typically falls between 0.55 and 0.80 ($d_1/d_2$ from 1.25 to 1.8), and $W$ is typically a few thousand newtons.

**Pattern 2. Uniform pressure versus uniform wear comparison**
- **Spot it:** "assuming uniform pressure", "same axial thrust", "after uniform wear is reached".
- **3-Minute Steps:** 1) Uniform pressure: $W = p\pi(r_1^2 - r_2^2)$ and $R_p = \frac{2}{3}(r_1^3 - r_2^3)/(r_1^2 - r_2^2)$. 2) Uniform wear with the same $W$: $R_w = (r_1 + r_2)/2$ and $T_w = n\mu W R_w$. 3) Peak worn pressure: $p_{\max} = W/[2\pi r_2(r_1 - r_2)]$.
- **Traps & conventions:** Uniform pressure always gives a slightly higher torque (typically 2% to 6% higher) than uniform wear for the same thrust $W$.
- **Sanity check:** Verify $R_p > R_w$ and $p_{\max} > p_{\text{av}}$.

**Pattern 3. Multiple disc clutch (disc count and wear loss)**
- **Spot it:** "steel and bronze discs", "plates on driving shaft", "pairs of contact surfaces", "each surface wears".
- **3-Minute Steps:** 1) Set $n = n_1 + n_2 - 1$. 2) Solve $T = n\mu W R$ for $n$ and round **up** to the next whole even pair count so discs alternate. 3) Recompute actual thrust $W' = T/(n\mu R)$, then actual $p'_{\text{av}}$ and $p_{\max}$. 4) For wear problems, multiply wear per surface by $2n$ individual faces to get spring expansion $\Delta x$.
- **Traps & conventions:** Pairs equal total discs minus one; check whether the given allowable pressure is **average** or **maximum**.
- **Sanity check:** Rounding $n$ up forces actual pressure below the allowable limit.

**Pattern 4. Cone clutch sizing and engaging force**
- **Spot it:** "semi-cone angle", "face angle", "mean diameter", "face width", "axial force to engage".
- **3-Minute Steps:** 1) Find $T$ in N·mm and mean radius $R = D_m/2$. 2) Use $T = 2\pi\mu p_n R^2 b$ to get face width $b$. 3) Compute $W_n = 2\pi R b p_n$. 4) Compute steady axial force $W = W_n\sin\alpha$ or engaging force $W_e = W_n(\sin\alpha + 0.25\mu\cos\alpha)$.
- **Traps & conventions:** $\alpha$ is the **semi**-angle (half of the included cone angle); the 0.25 friction factor applies only during engagement, while $W = W_n\sin\alpha$ applies during steady running.
- **Sanity check:** For $\alpha \approx 12^\circ$ to $15^\circ$, $W_e$ is roughly 25% to 35% of $W_n$.

**Pattern 5. Engagement time, slip, and heat dissipated**
- **Spot it:** "time to reach full speed", "energy lost in slipping", "heat per engagement", "revolutions of slip".
- **3-Minute Steps:** 1) Compute clutch torque $T$ (N·m) and load inertia $I = mk^2$ (kg·m²). 2) Find $\alpha_{\text{acc}} = T/I$ and lock-up time $t = \omega/\alpha_{\text{acc}}$. 3) Find slip angle $\theta_{\text{slip}} = \frac{1}{2}\omega t$ (or $|\theta_0 - \theta_e|$ if both sides accelerate) and heat $Q = T\theta_{\text{slip}}$.
- **Traps & conventions:** Convert radius of gyration $k$ to meters and torque $T$ to N·m so $I$ is in kg·m² and $Q$ is in joules.
- **Sanity check:** For a constant-speed driver starting a stationary flywheel from rest, $Q$ must equal $\frac{1}{2}I\omega^2$.

**Pattern 6. Centrifugal clutch shoe mass and width**
- **Spot it:** "four shoes", "engagement begins at 3/4 of running speed", "mass of each shoe", "shoe width".
- **3-Minute Steps:** 1) Compute $\omega = 2\pi N/60$ and $\omega_1 = 0.75\omega$. 2) Express $P_c - P_s = m(\omega^2 - \omega_1^2)r = \frac{7}{16}m\omega^2 r$. 3) Solve $T = n\mu(P_c - P_s)R$ for $m$. 4) Compute arc length $l = \theta R$ (default $\theta = 60^\circ = \pi/3$) and width $b = (P_c - P_s)/(l\,p)$.
- **Traps & conventions:** Use shoe CG radius $r$ in $P_c$ and $P_s$, and inside drum radius $R$ in torque $T$ and arc length $l$.
- **Sanity check:** Confirm $r < R$ and $P_c - P_s = \frac{7}{16}P_c$ whenever $\omega_1 = \frac{3}{4}\omega$.

## Appendix A. Formula sheet

| Quantity | Formula | Symbols and units |
|---|---|---|
| Power and torque (SI) | $T = \dfrac{60P}{2\pi N}$ | $P$ in W, $N$ in rpm, $T$ in N·m |
| Power and torque (IP) | $\text{hp} = \dfrac{T N}{63,000}$ | $T$ in in·lb, $N$ in rpm (Llovido Sec. Q, p. 75) |
| General plate-clutch torque | $T = n\,\mu\,W\,R$ (or $N_p f P r_f$) | $n$ = active pairs, $\mu$ = friction coeff., $W$ = axial thrust (N) |
| Active contact pairs | Single plate: $n = 2$; Multiple disc: $n = n_1 + n_2 - 1$ | $n_1, n_2$ = discs on driving and driven shafts |
| Uniform pressure (new) | $p = \dfrac{W}{\pi(r_1^2 - r_2^2)}$; $R = \dfrac{2}{3}\,\dfrac{r_1^3 - r_2^3}{r_1^2 - r_2^2} = \dfrac{1}{3}\,\dfrac{D^3 - d^3}{D^2 - d^2}$ | $r_1, r_2$ = outer, inner radii; $D, d$ = outer, inner diameters |
| Uniform wear (worn-in) | $p\,r = C$; $W = 2\pi C(r_1 - r_2)$; $R = \dfrac{r_1 + r_2}{2} = \dfrac{D + d}{4}$ | $C$ in N/mm when $p$ in N/mm² and $r$ in mm |
| Uniform-wear pressures | $p_{\max} = \dfrac{C}{r_2}$; $p_{\min} = \dfrac{C}{r_1}$; $p_{\text{av}} = \dfrac{W}{\pi(r_1^2 - r_2^2)}$ | $p_{\max}$ at inner radius $r_2$; $p_{\max}/p_{\min} = r_1/r_2$ |
| Multiple-disc wear travel | $\Delta x = 2n\,\delta_{\text{surface}}$; $\Delta W = k_{\text{total}}\,\Delta x$ | $2n$ individual wearing faces |
| Cone clutch (uniform wear) | $T = \mu W R\operatorname{cosec}\alpha = \mu W_n R = 2\pi\mu p_n R^2 b$ | $\alpha$ = semi-cone angle, $b$ = slant face width |
| Cone clutch (uniform pressure) | $T = \mu W\operatorname{cosec}\alpha \cdot \dfrac{2}{3}\,\dfrac{r_1^3 - r_2^3}{r_1^2 - r_2^2}$ | $W = \pi p_n(r_1^2 - r_2^2)$ |
| Cone geometry & forces | $r_1 - r_2 = b\sin\alpha$; $W_n = 2\pi R b p_n$; $W = W_n\sin\alpha$ | Steady axial force $W$ |
| Cone engage & disengage | $W_e = W_n(\sin\alpha + 0.25\mu\cos\alpha)$; $W_d = W_n(\mu\cos\alpha - \sin\alpha)$ | Free release requires $\tan\alpha > \mu$ |
| Slip and heat | $\Delta t = \left|\dfrac{\omega_0 - \omega_e}{\alpha_e - \alpha_0}\right|$; $Q = T\,\theta_{\text{slip}}$ | $\theta_{\text{slip}} = |\theta_0 - \theta_e|$ (rad), $Q$ in J |
| Flywheel run-up from rest | $\alpha_{\text{acc}} = \dfrac{T}{I}$; $t = \dfrac{\omega}{\alpha_{\text{acc}}}$; $Q = \dfrac{1}{2}T\omega t = \dfrac{1}{2}I\omega^2$ | Constant-speed driver, $I = mk^2$ (kg·m²) |
| Centrifugal clutch forces | $P_c = m\omega^2 r$; $P_s = m\omega_1^2 r = \dfrac{9}{16}m\omega^2 r$ (at $\omega_1 = \frac{3}{4}\omega$) | $r$ = shoe CG radius (m) |
| Centrifugal torque & shoe size | $T = n\mu(P_c - P_s)R$; $l\,b\,p = P_c - P_s$; $l = \theta R$ | $R$ = drum inside radius; default $\theta = 60^\circ = \pi/3$ |

## Appendix B. Board traps

1. **Uniform wear is the design default.** Uniform pressure applies only to a brand-new, rigid clutch and always overestimates worn torque capacity.
2. **Peak pressure sits at the inner radius $r_2$.** Under uniform wear ($p\,r = C$), writing $p_{\max} = C/r_1$ instead of $C/r_2$ underestimates the peak stress by the ratio $r_1/r_2$.
3. **Subscript swap against Statics.** [[Dry Friction and Applications]] (Hibbeler) uses $R_2$ for outer radius and $R_1$ for inner radius; Khurmi reverses them ($r_1$ outer, $r_2$ inner). Check which radius is larger before substituting.
4. **Contact pair count $n$.** A single plate clutch effective on both sides has $n = 2$ (Llovido notes $N_p = 1$ only if a single face is active, so read the wording carefully); a multiple disc clutch has $n = n_1 + n_2 - 1$ pairs.
5. **Wearing surfaces versus contact pairs.** A multiple disc clutch with $n$ pairs has $2n$ individual wearing surfaces, not $n$.
6. **Jaw clutch rotation direction.** Square jaws transmit torque in both directions (engaged at rest); spiral jaws drive in one direction only and can engage at low speed.
7. **Cone clutch semi-angle $\alpha$.** If a problem states the *included* cone angle (e.g., $25^\circ$), divide by 2 to get the semi-cone angle $\alpha = 12.5^\circ$.
8. **Cone engaging versus running force.** The $0.25\mu\cos\alpha$ friction term enters only the engaging force $W_e$; steady running uses $W = W_n\sin\alpha$.
9. **Cone free disengagement.** A cone clutch releases freely only when $\tan\alpha > \mu$; if $\tan\alpha \le \mu$, it locks and needs $W_d = W_n(\mu\cos\alpha - \sin\alpha)$.
10. **Standard SAE cone angle.** Philippine ME board convention and SAE practice cite **$12.5^\circ$** as the standard semi-cone angle for leather, asbestos, or cork-insert linings; Khurmi uses $12^\circ$ to $15^\circ$ in its examples.
11. **Centrifugal clutch radii $r$ versus $R$.** Centrifugal and spring forces use the shoe center-of-gravity radius $r$; torque $T$ and contact arc length $l = \theta R$ use the inside drum radius $R$.
12. **Radial versus axial clutches, and oil effect.** Disc and cone clutches are **axial** friction clutches; centrifugal clutches are **radial** friction clutches. Submerging linings in oil lowers $\mu$ by half to two-thirds while allowing higher contact pressure.

## Appendix C. Source index

### 1. Khurmi and Gupta, *A Textbook of Machine Design*, Chapter 24

Printed page numbers are the book's own (PDF page is 21 higher).

| Printed page | Book content | Pack section |
|---|---|---|
| 885–886 | 24.1 to 24.4 introduction, positive and friction clutches; Fig. 24.1 | 1 |
| 886–887 | 24.5 to 24.7 lining materials, design considerations, types; Table 24.1 | 1 |
| 888–889 | 24.8 single plate clutch construction and release action; Fig. 24.2 | 2 |
| 889–892 | 24.9 plate clutch design, uniform pressure and uniform wear; Figs. 24.3, 24.4 | 3 |
| 892–896 | Examples 24.1 to 24.3 | 3 |
| 891–892 | 24.10 multiple disc clutch; Fig. 24.5 | 4 |
| 896–898 | Examples 24.4, 24.5 (spring design, shaft and lining sizing) | not worked (same method) |
| 898–899 | Example 24.6 slip period and heat dissipated | 5 |
| 899–902 | Examples 24.7 to 24.10 | 4 (24.7, 24.8 same method) |
| 902–907 | 24.11, 24.12 cone clutch geometry, torque, engaging force; Figs. 24.6 to 24.8 | 6 |
| 907–909 | Examples 24.11, 24.12 | 6 |
| 909–910 | Example 24.13 (leather cone clutch design) | not worked (same method) |
| 910–912 | 24.13, 24.14 centrifugal clutch design; Figs. 24.10, 24.11 | 7 |
| 912–913 | Example 24.14 | 7 |
| 913–916 | Chapter exercises and objective questions | not used |

### 2. Llovido, *Machine Design Reviewer* (2012), Section Q

| Page | Content | Pack section |
|---|---|---|
| 73–74 | Definitions, positive (jaw) vs. friction clutches, disc, cone, and centrifugal clutches | 1, 6, 7 |
| 75 | SI and IP horsepower ($\text{hp} = TN/63,000$), diameter-form friction radius $r_f$, cone clutch torque | 3, 6, Appendix A |

### 3. Machine Design Formula Summary (MDSP)

| Page | Content | Pack section |
|---|---|---|
| 17 | Hydraulic and electromagnetic clutches, cone semi-angle range ($7.5^\circ$–$30^\circ$), disengagement force, release bearing clearance (2–3 mm) | 1, 2, 6, Appendix A |

### 4. Figure manifest (`.webp` in `Images/`)

| File | Source / basis | Pack section |
|---|---|---|
| `15.8-01-jaw-clutches.webp` | Khurmi Ch. 24, Fig. 24.1 (p. 886) | 1 |
| `15.8-02-single-plate-clutch.webp` | Khurmi Ch. 24, Fig. 24.2 (p. 888) | 2 |
| `15.8-03-disc-clutch-forces.webp` | Khurmi Ch. 24, Fig. 24.3 (p. 889) | 3 |
| `15.8-04-uniform-wear.webp` | Khurmi Ch. 24, Fig. 24.4 (p. 890) | 3.2 |
| `15.8-11-pressure-distribution.webp` | Generated schematic from Khurmi Example 24.1 data | 3.2 |
| `15.8-05-multiple-disc-clutch.webp` | Khurmi Ch. 24, Fig. 24.5 (p. 892) | 4 |
| `15.8-12-slip-engagement-speed.webp` | Generated schematic from Khurmi Example 24.11 data | 5 |
| `15.8-06-cone-clutch.webp` | Khurmi Ch. 24, Fig. 24.6 (p. 903) | 6 |
| `15.8-07-cone-frustum.webp` | Khurmi Ch. 24, Fig. 24.7 (p. 904) | 6 |
| `15.8-08-cone-forces.webp` | Khurmi Ch. 24, Fig. 24.8 (p. 906) | 6 |
| `15.8-09-centrifugal-clutch.webp` | Khurmi Ch. 24, Fig. 24.10 (p. 910) | 7 |
| `15.8-10-centrifugal-shoe-forces.webp` | Khurmi Ch. 24, Fig. 24.11 (p. 911) | 7 |

[^ex246]: Example 24.6 has three book quirks. (1) The inner radius is found by "hit and trial" as 70 mm; solving $T = n\mu W R$ exactly gives $r_2 = 72.9\text{ mm}$, though $r_2$ is not used in the slip and heat steps. (2) By the book's own numbers the output side is already faster (218.5 rad/s) than the engine side (210 rad/s) while the engine is decelerating, so the two speeds diverge rather than meeting at a positive time; the book takes the **magnitude** $\Delta t = 0.055\text{ s}$ and proceeds. (3) The slip angle is a small difference of two large angles and is sensitive to rounding: carrying full precision (without rounding 15.3 m/s, 43.7 rad/s, and 4.7 rad/s²) gives about 0.75 rad and 188 J instead of 0.68 rad and 170 J. Quote 0.11 rev and 170 J (the printed book answer) on an exam while showing the full method.
