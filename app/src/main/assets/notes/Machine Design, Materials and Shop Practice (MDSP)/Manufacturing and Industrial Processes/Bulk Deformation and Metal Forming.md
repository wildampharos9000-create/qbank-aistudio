---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Manufacturing and Industrial Processes
topic: "Forming, forging & other processes"
subtopic:
  - Forging
  - "Rolling, extrusion & drawing"
semester: 4th Year - 2nd Semester
board-subject: MD
status: unread
concepts:
  - cold, warm, and hot working
  - recrystallization temperature
  - instantaneous and average flow stress
  - friction and lubrication in metalworking
  - flat rolling, draft, bite angle, roll force, torque, and power
  - roll-stand configurations
  - shape, ring, and thread rolling
  - open-die, impression-die, and flashless forging
  - heading, drawing out, fullering, edging, swaging, coining, and trimming
  - direct, indirect, hydrostatic, and impact extrusion
  - extrusion ratio and extrusion constant
  - wire, rod, and tube drawing
sources:
  - "Groover, M. P., Fundamentals of Modern Manufacturing, Ch. 18 (Fundamentals of Metal Forming) and Ch. 19 (Bulk Deformation Processes in Metal Working)"
  - "Kalpakjian, S. and Schmid, S. R., Manufacturing Engineering and Technology, Ch. 13 (Flat Rolling), Ch. 14 (Forging), and Ch. 15 (Extrusion and Drawing)"
  - "DeGarmo, E. P., Black, J. T., and Kohser, R. A., Materials and Processes in Manufacturing, Bulk Deformation chapters"
tags:
  - manufacturing-processes
  - bulk-deformation
  - rolling
  - forging
  - extrusion
  - wire-drawing
needs:
  - "[[Mechanical Properties, Dislocations and Strengthening]]"
---

# Bulk deformation and metal forming

> [!abstract] Overview
> - **Section 1** covers forming fundamentals: cold, warm, and hot working relative to recrystallization temperature, instantaneous vs. average flow stress, and friction regimes (Worked Example 1).
> - **Section 2** covers rolling: flat rolling geometry, maximum draft, roll force, torque, power, roll-stand configurations, and shape, ring, and thread rolling (Worked Example 2).
> - **Section 3** covers forging: open-die upsetting and barreling, impression-die forging with flash, flashless forging, secondary forging operations (heading, drawing out, fullering, edging, swaging, coining, trimming), and presses vs. hammers (Worked Example 3).
> - **Section 4** covers extrusion and drawing: direct, indirect, hydrostatic, and impact extrusion, both the extrusion-constant and Johnson pressure models, and wire, rod, and tube drawing mechanics (Worked Examples 4 and 5).
> - **Section 5** and the **Board-Exam Solving Guide** consolidate recurring problem patterns, unit traps, and terminology cues.

**Sources.** Groover, *Fundamentals of Modern Manufacturing*, Chapters 18 and 19, cited as *(Groover Ch. 18)* and *(Groover Ch. 19)*; Kalpakjian and Schmid, *Manufacturing Engineering and Technology*, Chapters 13, 14, and 15, cited as *(Kalpakjian & Schmid Ch. 13–15)*; DeGarmo, Black, and Kohser, *Materials and Processes in Manufacturing*, bulk deformation chapters, cited as *(DeGarmo, Bulk Deformation)*. All three textbooks are cited by chapter rather than page number because editions vary.

**How to read this pack.** Section 1 sets the stress and temperature rules shared by every bulk forming process. Sections 2, 3, and 4 apply those rules to rolling, forging, extrusion, and drawing. If you are short on time for board problem solving, read Section 1.2 (flow stress), Sections 2.2, 3.1, and 4.2–4.4, and the Board-Exam Solving Guide.

**Assumed background.** True stress, true strain, the Hollomon strain-hardening law, slip, percent cold work, and recrystallization from [[Mechanical Properties, Dislocations and Strengthening]], plus axial stress and strain from [[Stress, Strain and Mechanical Properties]]. The topic index for this branch is [[Forming, forging & other processes]].

---

## 1. Forming fundamentals

Bulk deformation processes apply large compressive or combined compressive-tensile forces to plastically reshape starting stock that has a **low surface-area-to-volume ratio** (cylindrical billets, rectangular slabs, blooms, bars, and rods). Unlike sheet metalworking (which bends, shears, or draws thin high-area-to-volume sheets), bulk deformation significantly changes cross-sectional area or thickness throughout the volume of the workpiece *(Groover Ch. 18)*.

> [!info] Bulk deformation
> **Bulk deformation** is plastic metalworking applied to billets, bars, slabs, and rods whose surface-area-to-volume ratio is low, producing large cross-sectional area or thickness changes through rolling, forging, extrusion, or drawing.
>
> *(Groover Ch. 18)*

### 1.1 Working temperature regimes

Metalworking temperature is classified against the workpiece's **recrystallization temperature** $T_R$ and absolute melting temperature $T_m$ (expressed in kelvin or degrees Rankine, never Celsius or Fahrenheit). For most metals, $T_R$ lies near $0.4\,T_m$ (roughly $0.3\,T_m$ for pure metals and $0.4\,T_m$ to $0.5\,T_m$ for alloys) *(Groover Ch. 18; Kalpakjian & Schmid Ch. 13)*.

![[d4b-3-working-regimes.png|540]]
*Homologous temperature scale ($T/T_m$) showing cold, warm, and hot working bands and where common engineering metals sit at room temperature (298 K). (Groover Ch. 18; Kalpakjian & Schmid Ch. 13)*

1. **Cold working ($T < 0.3\,T_m$, usually room temperature).** Dislocation density multiplies during plastic strain, producing **strain hardening** (higher yield and ultimate strength, lower ductility) and elongated, anisotropic grains. Advantages are tight dimensional tolerances, smooth surface finish, zero scale or oxidation, and directional strength when grain flow aligns with service loads. Drawbacks are high forming forces, high tool pressures, and limited ductility before cracking, which often requires intermediate **process annealing** between passes *(Groover Ch. 18; DeGarmo, Bulk Deformation)*.
2. **Warm working ($0.3\,T_m \le T < 0.5\,T_m$).** Performed below $T_R$ or near the lower edge of recovery. Flow stress and forming loads drop compared with cold working, more complex shapes can be formed without annealing, and scaling remains much lighter than in hot working *(Groover Ch. 18)*.
3. **Hot working ($T > 0.5\,T_m$, typically $0.5\,T_m$ to $0.75\,T_m$, above $T_R$).** **Dynamic recrystallization** occurs simultaneously with deformation, so new strain-free equiaxed grains form continuously and strain hardening is cancelled. Large cross-section reductions are possible in a single pass at low tool forces, coarse cast dendritic grains are refined into wrought equiaxed grains, and internal gas porosity welds shut under high hydrostatic pressure. Drawbacks are thermal contraction (poorer dimensional accuracy), surface oxidation (**mill scale**), decarburization at steel surfaces, and faster die wear *(Groover Ch. 18; Kalpakjian & Schmid Ch. 13)*.

> [!note] Philippine board convention on working temperature
> Textbooks divide metalworking into cold ($<0.3\,T_m$), warm ($0.3\text{--}0.5\,T_m$), and hot ($>0.5\,T_m$) regimes. Philippine ME board questions simplify this to a two-way threshold: a process is **hot working** if the metal is deformed **above its recrystallization temperature** $T_R$, and **cold working** if deformed **below $T_R$**. Because $T_R$ scales with $T_m$, room-temperature forming of lead ($T_m = 600\ \text{K}$, $T_R \approx -33\ ^\circ\text{C}$) is hot working, whereas forming tungsten at $1000\ ^\circ\text{C}$ ($T_m = 3695\ \text{K}$, $T_R \approx 1200\ ^\circ\text{C}$) is cold working. *(DeGarmo, Bulk Deformation; Groover Ch. 18)*

> [!tip] Quick fact
> - **Cold working** increases strength and hardness via strain hardening, lowers ductility, gives the best surface finish and dimensional accuracy, and produces no mill scale.
> - **Hot working** occurs **above the recrystallization temperature** ($T_R \approx 0.4\,T_m$ in K), keeps flow stress nearly constant with strain, breaks up cast dendrites into fine equiaxed grains, and permits large reductions per pass.
> - **Warm working** ($0.3\,T_m$ to $0.5\,T_m$) bridges the two regimes: lower forces than cold working with far less scale than hot working.

| Property or effect | Cold working ($T < 0.3\,T_m$) | Warm working ($0.3\text{--}0.5\,T_m$) | Hot working ($T > 0.5\,T_m$, $> T_R$) |
|---|---|---|---|
| Strain hardening | Strong (strength rises, ductility falls) | Moderate to slight | Negligible (cancelled by recrystallization) |
| Forming force and power | High | Moderate | Low |
| Reduction per pass | Limited by cracking | Moderate to large | Very large |
| Dimensional tolerance | Tight | Good | Loose (thermal shrinkage, die wear) |
| Surface finish | Bright, smooth | Good, light oxide | Rough, oxidized mill scale |
| Grain structure | Elongated, directional | Partially recovered | Fine, equiaxed wrought grains |

### 1.2 Instantaneous and average flow stress

In the plastic region, a cold-worked metal follows the Hollomon power-law strain-hardening curve *(Groover Ch. 18)*:

$$Y_f = K \epsilon^n$$

Here $Y_f$ is the **instantaneous flow stress** (MPa or psi) required to continue plastic deformation at true strain $\epsilon$, $K$ is the **strength coefficient** (MPa or psi), and $n$ is the **strain-hardening exponent** (dimensionless, typically $0.05$ to $0.55$). In bulk forming calculations, true strain $\epsilon$ is written as a positive magnitude using the larger-to-smaller thickness or area ratio: $\epsilon = \ln(h_0/h_f) = \ln(A_0/A_f)$.

During a continuous operation such as rolling, extrusion, or drawing, metal enters at $\epsilon = 0$ and exits at final strain $\epsilon$. Computing total forming work or average roll/ram pressure requires the **average flow stress** $\bar{Y}_f$, which is the mean height of the flow-stress curve over $[0, \epsilon]$ *(Groover Ch. 18)*:

$$\bar{Y}_f = \frac{1}{\epsilon}\int_0^\epsilon K (\epsilon')^n \, d\epsilon' = \frac{K \epsilon^n}{1 + n} = \frac{Y_f}{1 + n}$$

![[d4b-3-flow-stress-curve.png|500]]
*Instantaneous flow stress $Y_f = K\epsilon^n$ compared with average flow stress $\bar{Y}_f = K\epsilon^n/(1+n)$. The shaded area equals the ideal plastic work per unit volume $u = \bar{Y}_f \epsilon$. (Groover Ch. 18)*

> [!warning] Which flow stress goes into which formula?
> - **Use average flow stress $\bar{Y}_f = K\epsilon^n/(1+n)$** for **flat rolling**, **extrusion**, and **wire/rod drawing**, where material across the entire deformation zone spans strains from $0$ to $\epsilon$.
> - **Use instantaneous flow stress $Y_f = K\epsilon^n$** for **forging** peak force at the end of the stroke, where the entire workpiece reaches final height $h_f$ and final strain $\epsilon$ simultaneously. *(Groover Ch. 19)*

At hot-working temperatures above $T_R$, strain hardening vanishes ($n \to 0$) and flow stress depends on **strain rate** $\dot{\epsilon}$ rather than strain *(Groover Ch. 18)*:

$$Y_f = C \dot{\epsilon}^m$$

where $C$ is the strength constant (MPa$\cdot\text{s}^m$, dropping exponentially as temperature rises) and $m$ is the **strain-rate sensitivity exponent** (around $0.01$–$0.03$ at room temperature, $0.05$–$0.25$ in hot working, and $0.3$–$0.8$ in superplastic alloys).

> [!tip] Quick fact
> - **Typical Hollomon values (annealed):** low-carbon steel $K \approx 530\ \text{MPa}$, $n \approx 0.26$; annealed 304 stainless steel $K \approx 1275\ \text{MPa}$, $n \approx 0.45$; annealed copper $K \approx 315\ \text{MPa}$, $n \approx 0.54$; 1100 aluminum $K \approx 180\ \text{MPa}$, $n \approx 0.20$ *(Groover Ch. 18)*.
> - **Ideal plastic work per unit volume:** $u = \bar{Y}_f \epsilon$ (in $\text{MJ/m}^3$ when $\bar{Y}_f$ is in MPa).

> [!example] Worked Example 1. Cold-working strain, flow stress, and ideal deformation work
> An annealed copper cylinder of initial height $h_0 = 60\ \text{mm}$ is compressed cold in frictionless dies to $h_f = 38\ \text{mm}$. For annealed copper, $K = 315\ \text{MPa}$ and $n = 0.54$. Find (a) the true strain and percent height reduction, (b) the instantaneous flow stress at $h_f$, (c) the average flow stress, and (d) the ideal plastic work per unit volume. *(Board-style example built on Groover Ch. 18)*
>
> **Basis.** Constant volume; frictionless homogeneous compression; true strain taken positive in magnitude.
>
> **Step 1. True strain and percent reduction**
> $$\epsilon = \ln\left(\frac{h_0}{h_f}\right) = \ln\left(\frac{60\ \text{mm}}{38\ \text{mm}}\right) = 0.4568$$
> $$\%\text{CW} = \frac{h_0 - h_f}{h_0}\times 100 = \frac{60\ \text{mm} - 38\ \text{mm}}{60\ \text{mm}}\times 100 = 36.67\%$$
>
> **Step 2. Instantaneous flow stress at the end of compression**
> $$Y_f = K \epsilon^n = (315\ \text{MPa})(0.4568)^{0.54} = 206.32\ \text{MPa}$$
>
> **Step 3. Average flow stress over the stroke**
> $$\bar{Y}_f = \frac{Y_f}{1 + n} = \frac{206.32\ \text{MPa}}{1 + 0.54} = 133.97\ \text{MPa}$$
>
> **Step 4. Ideal plastic work per unit volume**
> $$u = \bar{Y}_f \epsilon = (133.97\ \text{MPa})(0.4568) = 61.19\ \text{MJ/m}^3$$
>
> > [!success] Answer
> > $\epsilon = 0.457$ ($36.7\%$ reduction), $Y_f = 206.3\ \text{MPa}$, $\bar{Y}_f = 134.0\ \text{MPa}$, and $u = 61.2\ \text{MJ/m}^3$.

### 1.3 Friction and lubrication in metalworking

Die-workpiece friction opposes metal sliding, raises forming forces and power, causes uneven deformation (such as barreling in forging), and wears dies. In **Coulomb friction**, interfacial shear stress scales with normal contact pressure $p$: $\tau_f = \mu p$. At the high pressures of bulk deformation, $\mu p$ can exceed the metal's shear flow strength $k$ ($k = Y_f/2$ by Tresca, or $Y_f/\sqrt{3}$ by von Mises). When $\mu p \ge k$, **sticking friction** occurs: the workpiece surface adheres to the die and shears internally just beneath the interface, capped at $\tau_f = k$ (or $\tau_f = m_f k$, where $m_f \in [0, 1]$ is the constant friction factor) *(Groover Ch. 18; Kalpakjian & Schmid Ch. 13)*.

In forging, extrusion, and drawing, lower friction is always desirable. **Flat rolling is the exception**: entry friction is required to pull the strip into the roll gap *(Groover Ch. 18–19)*.

- **Cold-forming lubricants:** mineral oils, fatty oils and emulsions, soaps (sodium/calcium stearates), and zinc-phosphate conversion coatings combined with soap for severe steel wire drawing and cold extrusion.
- **Hot-forming lubricants:** graphite suspended in water or oil, molybdenum disulfide ($\text{MoS}_2$), and molten glass powder for hot extrusion of steels and superalloys (the Ugine-Sejournet process), which acts as both lubricant and thermal barrier *(Kalpakjian & Schmid Ch. 15)*.

---

## 2. Rolling processes and mechanics

Rolling reduces the thickness or alters the cross-section of a long workpiece by compressive forces exerted by two or more rotating rolls. Roughly $90\%$ of all metals shaped by deformation pass through rolling at some stage *(Kalpakjian & Schmid Ch. 13)*.

### 2.1 Primary breakdown and flat vs. shape rolling

Steel ingots or continuously cast strands start as **hot-rolled** semi-finished shapes before cold finishing *(Groover Ch. 19; DeGarmo, Bulk Deformation)*:

- **Bloom:** square or near-square cross-section larger than $150\ \text{mm} \times 150\ \text{mm}$ ($6\ \text{in.} \times 6\ \text{in.}$); rolled into structural I-beams, channels, and rails.
- **Billet:** rolled from a bloom, square cross-section from $40\ \text{mm} \times 40\ \text{mm}$ up to $150\ \text{mm} \times 150\ \text{mm}$; rolled into round bars, rods, and forging/extrusion stock.
- **Slab:** rectangular cross-section with width at least twice its thickness (typically $>40\ \text{mm}$ thick); rolled into **plate** ($>6\ \text{mm}$ thick) and **sheet** or **strip** ($\le 6\ \text{mm}$ thick).

After hot rolling, steel strip is **pickled** in hydrochloric or sulfuric acid to strip off iron-oxide mill scale before **cold rolling**, which produces tight thickness control, higher yield strength through strain hardening, and a bright finish *(Groover Ch. 19)*.

### 2.2 Flat rolling mechanics

![[d4b-3-flat-rolling.png|540]]
*Flat rolling contact zone showing initial thickness $t_0$, exit thickness $t_f$, draft $d$, bite angle $\alpha$, contact length $L$, and the neutral point where strip speed equals roll surface speed $v_r$. (Groover Ch. 19)*

In flat rolling, a strip of initial thickness $t_0$ and width $w_0$ enters at speed $v_0$ and exits at thickness $t_f$, width $w_f$, and speed $v_f$. By volume conservation, $t_0 w_0 v_0 = t_f w_f v_f$. When $w_0 / t_0$ is large, lateral spread is small ($w_f \approx w_0$), so thickness reduction accelerates the strip: $v_f = v_0 (t_0 / t_f) > v_0$ *(Groover Ch. 19)*.

Because strip speed rises continuously from $v_0 < v_r$ at entry to $v_f > v_r$ at exit, there is one **neutral point** (no-slip point) along the contact arc where strip velocity equals roll surface velocity $v_r$. Ahead of the neutral point ($v < v_r$), friction pulls the strip forward into the bite; past the neutral point ($v > v_r$), friction opposes exit. **Forward slip** measures the exit speed excess: $s = (v_f - v_r)/v_r$ *(Groover Ch. 19; Kalpakjian & Schmid Ch. 13)*.

> [!info] Draft and bite condition
> **Draft** $d$ is the absolute thickness reduction in a single rolling pass, $d = t_0 - t_f$. For the rolls to pinch and pull the strip inward without skidding, the horizontal friction component at entry must balance the horizontal normal force component, which gives $\mu \ge \tan\alpha$ and a maximum draft $d_{\max} = \mu^2 R$.
>
> Formula: $d = t_0 - t_f$, $\quad r = \frac{d}{t_0}$, $\quad d_{\max} = \mu^2 R$
>
> Units: $d, t_0, t_f, R$ in mm or in.; $\mu$ dimensionless.
>
> *(Groover Ch. 19)*

From the circle geometry of a rigid roll of radius $R$ with small bite angle $\alpha$, the exact and standard approximate contact relations are *(Groover Ch. 19)*:

$$\cos\alpha = 1 - \frac{d}{2R}, \qquad L \approx \sqrt{R\,d} = \sqrt{R(t_0 - t_f)}$$

where $L$ is the projected contact length along the rolling direction. Typical friction coefficients are $\mu \approx 0.1$ for cold rolling with lubrication, $0.2$ for warm rolling, and $0.4$ for hot rolling (sticking friction in hot rolling allows much larger drafts per pass) *(Groover Ch. 19)*.

Using true thickness strain $\epsilon = \ln(t_0 / t_f)$ and average flow stress $\bar{Y}_f = K\epsilon^n/(1+n)$, the **roll force** $F$, **torque per roll** $T$, and **total rolling power** $P$ (for two driven rolls) are *(Groover Ch. 19)*:

$$F = \bar{Y}_f w L, \qquad T = 0.5\,F\,L, \qquad P = 2 \omega T = 2\,(2\pi N)\,(0.5 F L) = 2\pi N F L$$

Here $w$ is strip width, $N$ is roll rotational speed ($\text{rev/s}$ for power in W when $F$ is in N and $L$ is in m), and the factor $0.5$ models the resultant roll force acting midway along the contact length $L$. Note the unit conversions: if $N$ is given in rpm, use $N/60$ in SI ($P = 2\pi (N/60) F L$ in W); in US customary units with $N$ in rpm, $F$ in lbf, and $L$ in ft, $P\ (\text{hp}) = 2\pi N F L / 33{,}000$ *(Groover Ch. 19)*.

> [!note] Simplified roll force vs. slab-friction factor
> Groover computes roll force as $F = \bar{Y}_f w L$, which captures the dominant geometry effect ($L = \sqrt{R d}$). Kalpakjian and Schmid include a friction-hill multiplier from slab analysis: $F \approx \bar{Y}_f w L \left(1 + \frac{\mu L}{2\bar{t}}\right)$, where $\bar{t} = (t_0 + t_f)/2$. Unless a problem explicitly supplies $\mu$ for a friction-corrected force or uses Kalpakjian's friction factor, board solutions use $F = \bar{Y}_f w L$ and use $\mu$ only to check the bite limit $d_{\max} = \mu^2 R$. *(Groover Ch. 19; Kalpakjian & Schmid Ch. 13)*

> [!tip] Quick fact
> - **Smaller roll radius $R$ reduces roll force and torque** because $L = \sqrt{R d}$ shrinks; this is why thin cold-rolled strips use small-diameter work rolls backed up by large stiff backup rolls.
> - **Maximum draft $d_{\max} = \mu^2 R$** scales with $\mu^2$: doubling friction quadruples the maximum bite draft.
> - **Power formula trap:** $P = 2\pi N F L$ already includes **both** driven rolls ($2 \times T = F L$); do not multiply by 2 a second time.

> [!example] Worked Example 2. Flat rolling draft, force, torque, and power
> A $300\ \text{mm}$ wide annealed low-carbon steel strip is cold rolled in one pass from $t_0 = 25\ \text{mm}$ down to $t_f = 21\ \text{mm}$ on a mill with roll diameter $D = 500\ \text{mm}$ ($R = 250\ \text{mm}$) turning at $N = 30\ \text{rpm}$. The roll-strip friction coefficient is $\mu = 0.14$, and the steel has $K = 530\ \text{MPa}$, $n = 0.26$. Check whether the pass is feasible, then compute the contact length, roll force, torque per roll, and total power in kW and hp. *(Board-style example built on Groover Ch. 19)*
>
> **Basis.** Rigid rolls; constant strip width $w = 300\ \text{mm}$; small-angle contact length $L = \sqrt{Rd}$; simplified roll force $F = \bar{Y}_f w L$.
>
> **Step 1. Draft and maximum possible draft**
> $$d = t_0 - t_f = 25\ \text{mm} - 21\ \text{mm} = 4.00\ \text{mm}$$
> $$d_{\max} = \mu^2 R = (0.14)^2 (250\ \text{mm}) = 4.90\ \text{mm}$$
> Since $d = 4.00\ \text{mm} \le d_{\max} = 4.90\ \text{mm}$, the rolls bite without skidding.
>
> **Step 2. Contact length and bite angle**
> $$L = \sqrt{R\,d} = \sqrt{(250\ \text{mm})(4.00\ \text{mm})} = 31.62\ \text{mm} = 0.03162\ \text{m}$$
> $$\alpha = \arccos\left(1 - \frac{4.00}{2 \times 250}\right) = 7.25^\circ$$
>
> **Step 3. True strain and average flow stress**
> $$\epsilon = \ln\left(\frac{t_0}{t_f}\right) = \ln\left(\frac{25\ \text{mm}}{21\ \text{mm}}\right) = 0.1744$$
> $$\bar{Y}_f = \frac{K \epsilon^n}{1 + n} = \frac{(530\ \text{MPa})(0.1744)^{0.26}}{1 + 0.26} = \frac{336.55\ \text{MPa}}{1.26} = 267.10\ \text{MPa}$$
>
> **Step 4. Roll force, torque per roll, and total power**
> $$F = \bar{Y}_f w L = (267.10\ \text{N/mm}^2)(300\ \text{mm})(31.62\ \text{mm}) = 2{,}533{,}953\ \text{N} = 2534.0\ \text{kN}$$
> $$T = 0.5\,F\,L = 0.5(2{,}533{,}953\ \text{N})(0.03162\ \text{m}) = 40{,}065\ \text{N}\cdot\text{m} = 40.07\ \text{kN}\cdot\text{m}\ \text{(per roll)}$$
> $$P = 2\pi \left(\frac{N}{60}\right) F L = 2\pi \left(\frac{30}{60}\ \text{rev/s}\right)(2{,}533{,}953\ \text{N})(0.03162\ \text{m}) = 251{,}720\ \text{W} = 251.7\ \text{kW}$$
> $$P_{\text{hp}} = \frac{251.72\ \text{kW}}{0.7457\ \text{kW/hp}} = 337.6\ \text{hp}$$
>
> > [!success] Answer
> > Pass feasible ($d = 4.00\ \text{mm} \le d_{\max} = 4.90\ \text{mm}$); $L = 31.62\ \text{mm}$, $F = 2534\ \text{kN}$, $T = 40.1\ \text{kN}\cdot\text{m}$ per roll, $P = 251.7\ \text{kW}$ ($337.6\ \text{hp}$).

### 2.3 Roll-stand configurations and specialty rolling operations

![[d4b-3-roll-stands.png|560]]
*Four common roll-stand arrangements: 2-high, 3-high, 4-high, and cluster (Sendzimir) mills. (Groover Ch. 19; Kalpakjian & Schmid Ch. 13)*

- **2-high mill:** two opposed rolls; reversing mills switch rotation direction between passes for blooms and slabs. Large roll diameters are needed for stiffness, which increases roll force and causes roll flattening or elastic bending (**crowning** compensation gives rolls a slight barrel camber).
- **3-high mill:** three rolls stacked vertically rotating continuously in fixed alternating directions; elevating tables raise or lower the workpiece to pass it forward between bottom and middle rolls and back between middle and top rolls *(Groover Ch. 19)*.
- **4-high mill:** two small-diameter work rolls backed by two large-diameter backup rolls. The small work rolls cut contact length $L = \sqrt{R d}$ and roll force, while the backup rolls prevent bending deflection across wide sheets *(Kalpakjian & Schmid Ch. 13)*.
- **Cluster (Sendzimir) mill:** tiny work rolls (sometimes under $25\ \text{mm}$ diameter) supported by nested pyramids of intermediate and backup rolls inside a rigid housing; used for cold rolling thin, high-strength stainless steel, titanium, and silicon-steel foil *(Kalpakjian & Schmid Ch. 13)*.
- **Tandem rolling mill:** multiple 4-high stands in series; each stand reduces thickness further while increasing roll speed proportionally so strip volume flow $t_i v_i$ stays constant *(Groover Ch. 19)*.

Beyond flat sheet and plate, four specialized rolling processes appear regularly on board exams *(Groover Ch. 19; Kalpakjian & Schmid Ch. 13)*:

1. **Shape rolling:** passes blooms or billets through contoured grooved rolls in stages to form I-beams, H-beams, channels, angles, rails, and round/hexagonal bars.
2. **Ring rolling:** places a thick-walled hollow ring between a main driven roll and an idler pressure roll (plus axial edging rolls); squeezing the wall thickness causes the ring diameter to grow into seamless bearing races, gear blanks, jet-engine rings, and pipe flanges with circumferential grain flow.
3. **Thread rolling:** cold-forms external screw threads on bolts and studs by rolling blanks between hardened grooved flat reciprocating dies or cylindrical rotary dies. Compared with thread cutting, thread rolling is **chipless** (zero material waste), much faster, leaves compressive residual stresses and continuous grain flow along the thread roots, and produces **higher fatigue strength and tensile strength** *(Groover Ch. 19; DeGarmo, Bulk Deformation)*.
4. **Roll piercing (Mannesmann process):** forces a heated round billet between two skewed, barrel-shaped rolls rotating in the same direction; alternating cyclic radial compression generates tensile stress along the billet axis, opening a central cavity that is smoothed over an internal piercing mandrel to produce **seamless tubing** *(Kalpakjian & Schmid Ch. 13)*.

---

## 3. Forging operations and equipment

Forging shapes metal by localized compressive forces applied between dies, using either sudden impact blows (hammers) or steady squeezing (presses). Most forging is performed hot or warm to reduce flow stress and improve ductility, though cold forging is widely used for small fasteners and precision parts *(Groover Ch. 19; Kalpakjian & Schmid Ch. 14)*.

### 3.1 Forging die configurations

![[d4b-3-forging-dies.png|560]]
*Comparison of (a) open-die forging showing friction barreling, (b) impression-die forging with flash gutter, and (c) flashless precision forging. (Groover Ch. 19; Kalpakjian & Schmid Ch. 14)*

> [!info] Open-die forging and barreling
> **Open-die forging** compresses a workpiece between flat or simple contoured dies without lateral enclosure. Friction at the top and bottom die faces restricts outward radial metal flow at the ends while the mid-height bulges outward, producing **barreling** (amplified in hot forging when cool dies chill the workpiece ends).
>
> *(Groover Ch. 19; Kalpakjian & Schmid Ch. 14)*

For a cylindrical billet of initial diameter $D_0$ and height $h_0$ compressed in open dies to instantaneous height $h$, volume constancy ($V = \frac{\pi}{4}D_0^2 h_0 = A h$) gives the current area $A = V/h$ and diameter $D = \sqrt{4A/\pi}$. Including interfacial friction $\mu$ via the forging shape factor $K_f$, the upsetting force at height $h$ is *(Groover Ch. 19)*:

$$F = K_f Y_f A, \qquad K_f = 1 + \frac{0.4\,\mu\,D}{h}$$

where $Y_f = K\epsilon^n$ is the **instantaneous flow stress** evaluated at $\epsilon = \ln(h_0/h)$ (or hot-working flow stress $Y_f = C\dot{\epsilon}^m$). Because $A$, $Y_f$, and $K_f$ all increase as $h$ decreases, **maximum forging force occurs at the final height $h_f$** at the end of the stroke *(Groover Ch. 19)*.

In **impression-die (closed-die) forging**, the upper and lower dies contain machined cavities that impart complex 3D geometry. Starting billet volume is deliberately slightly larger than the finished cavity volume. As the dies close, excess metal squeezes sideways into a thin **flash** inside a **flash gutter** along the **parting line**. Because the flash is thin, it cools rapidly against the die lands and experiences high frictional resistance, creating intense hydrostatic back-pressure that forces the remaining hot metal into deep ribs, bosses, and tight corners of the die cavity *(Groover Ch. 19; Kalpakjian & Schmid Ch. 14)*.

- **Die design requirements:** **draft angles** (typically $3^\circ$ to $10^\circ$ on vertical walls) allow part ejection; generous **fillet and corner radii** prevent die cracking and **cold shuts** (lapping defects); the **flash** must be removed afterward in a **trimming** press.
- **Impression-die force estimate:** $F = K_f Y_f A$, where $A$ is the **total projected area at the parting line including flash**, and empirical shape factor $K_f$ equals $3$–$5$ for simple shapes without flash, $5$–$8$ for simple shapes with flash, and $8$–$12$ for complex shapes with flash *(Groover Ch. 19)*.

In **flashless (precision or true closed-die) forging**, the billet is completely trapped inside a pot-and-punch die cavity with zero flash gutter. Starting billet volume must be controlled within roughly $\pm 1\%$ of the cavity volume: too little volume leaves an underfilled part, while excess volume spikes die pressure and can fracture the dies *(Groover Ch. 19)*.

> [!tip] Quick fact
> - **Why flash exists in impression-die forging:** flash is not mere waste; its high friction and rapid cooling build back-pressure to fill intricate die cavities completely.
> - **Trimming** is the shearing operation that cuts away flash from an impression-die forging.
> - **Peak open-die forging force** occurs at the **end of the stroke** ($h = h_f$) and uses **instantaneous $Y_f$**, not $\bar{Y}_f$.

> [!example] Worked Example 3. Open-die upsetting force with friction
> A cylindrical steel billet of diameter $D_0 = 50\ \text{mm}$ and height $h_0 = 75\ \text{mm}$ is cold upset in open dies to a final height $h_f = 36\ \text{mm}$. The steel has $K = 600\ \text{MPa}$ and $n = 0.22$, and the die-workpiece friction coefficient is $\mu = 0.15$. Neglecting barreling curvature in the area estimate, find the final diameter, true strain, instantaneous flow stress, forging shape factor, and maximum forging force. *(Board-style example built on Groover Ch. 19)*
>
> **Basis.** Constant volume; open-die cylindrical upsetting formula $F = K_f Y_f A$; peak force at $h = h_f$.
>
> **Step 1. Volume, final area, and final diameter**
> $$V = \frac{\pi}{4} D_0^2 h_0 = \frac{\pi}{4}(50\ \text{mm})^2(75\ \text{mm}) = 147{,}262.2\ \text{mm}^3$$
> $$A_f = \frac{V}{h_f} = \frac{147{,}262.2\ \text{mm}^3}{36\ \text{mm}} = 4090.6\ \text{mm}^2$$
> $$D_f = \sqrt{\frac{4 A_f}{\pi}} = \sqrt{\frac{4(4090.6\ \text{mm}^2)}{\pi}} = 72.17\ \text{mm}$$
>
> **Step 2. True strain and instantaneous flow stress at $h_f$**
> $$\epsilon = \ln\left(\frac{h_0}{h_f}\right) = \ln\left(\frac{75\ \text{mm}}{36\ \text{mm}}\right) = 0.7340$$
> $$Y_f = K \epsilon^n = (600\ \text{MPa})(0.7340)^{0.22} = 560.53\ \text{MPa}$$
>
> **Step 3. Shape factor and peak forging force**
> $$K_f = 1 + \frac{0.4\,\mu\,D_f}{h_f} = 1 + \frac{0.4(0.15)(72.17\ \text{mm})}{36\ \text{mm}} = 1.1203$$
> $$F = K_f Y_f A_f = (1.1203)(560.53\ \text{N/mm}^2)(4090.6\ \text{mm}^2) = 2{,}568{,}716\ \text{N} = 2568.7\ \text{kN} \approx 2.57\ \text{MN}$$
>
> > [!success] Answer
> > $D_f = 72.2\ \text{mm}$, $\epsilon = 0.734$, $Y_f = 560.5\ \text{MPa}$, $K_f = 1.120$, and $F = 2569\ \text{kN}$ ($2.57\ \text{MN}$).

### 3.2 Grain flow and specialized forging operations

![[d4b-3-forging-operations.png|540]]
*Left: grain flow comparison showing cut flow lines in machined bar stock, equiaxed grains in casting, and continuous contoured flow lines in forging. Right: the $L_0 \le 3 D_0$ buckling rule in heading/upsetting. (Kalpakjian & Schmid Ch. 14; Groover Ch. 19)*

Forging aligns elongated grains and inclusions parallel to the part contour, giving wrought forgings higher **fatigue life** and **impact toughness** across critical fillets than cast parts (equiaxed dendritic grains with possible shrinkage porosity) or parts machined from rolled bar (which cut across flow lines at steps and shoulders) *(Kalpakjian & Schmid Ch. 14; DeGarmo, Bulk Deformation)*.

Board exams frequently test the names of specific forging and related bulk-squeezing operations *(Groover Ch. 19; Kalpakjian & Schmid Ch. 14; DeGarmo, Bulk Deformation)*:

| Operation | Mechanism and tooling | Typical application / board cue |
|---|---|---|
| **Heading (upset forging)** | Gathers or upsets the unsupported end of a bar, rod, or wire (most often **cold working**); subject to $L_0 \le 3 D_0$ buckling limit | Bolt heads, rivets, nails, valve stems ("cold-working process where metal is gathered or upset") |
| **Drawing out (cogging)** | Repeated compressive blows along stock length between flat or narrow dies while rotating workpiece | **Lengthening stock while reducing its cross-sectional area** |
| **Fullering** | Uses **convex** die faces to thin a localized section and push metal outward in both directions | Preforming forging blanks (necking down stock) |
| **Edging** | Uses **concave** die faces to gather metal into a localized thicker region | Preforming forging blanks before impression dies |
| **Swaging (rotary swaging)** | Two or four radially reciprocating dies rotate around rod or tube, delivering rapid radial blows | Pointing wire/rods, tapering tubes, rifle barrels, swaged cable fittings |
| **Coining** | Closed-die **cold** squeezing at very high pressure ($5$–$6\,Y_f$) with minimal bulk flow | Coins, medallions, sharp fine surface embossing |
| **Sizing** | Light cold-forging pass in precision dies | Bringing forged or sintered PM parts to close final tolerance |
| **Trimming** | Shearing punch-and-die cut along the parting line | Removing excess **flash** from impression-die forgings |
| **Hubbing (hobbing)** | Pressing a hardened punch into a soft steel block | Sinking cavities to manufacture molds and dies |

> [!tip] Quick fact
> - **Buckling limit in heading / upsetting:** unsupported length must satisfy $L_0 \le 3 D_0$. If $L_0 > 3 D_0$, the rod buckles sideways instead of upsetting cleanly (use conical or progressive dies for $2 < L_0/D_0 \le 3$) *(Groover Ch. 19)*.
> - **Drawing out vs. edging vs. fullering:** **drawing out** lengthens the piece while reducing area; **fullering** (convex dies) spreads metal away from a thin zone; **edging** (concave dies) gathers metal into a thick zone.

### 3.3 Forging hammers and presses

Forging machines split into **energy-limited** impact equipment and **force- or stroke-limited** squeezing equipment *(Groover Ch. 19; Kalpakjian & Schmid Ch. 14)*:

1. **Forging hammers:** gravity drop hammers (kinetic energy from falling ram weight $E = m g H$), power drop hammers (steam or compressed-air cylinder accelerates ram downward), and counterblow hammers (two rams collide horizontally or vertically so little shock reaches the foundation). Hammers deliver **high impact velocity**, deform surface layers rapidly, suit thin or intricate impression dies, and depend on blow energy rather than fixed tonnage *(Groover Ch. 19)*.
2. **Forging presses:** mechanical presses (crank or eccentric drive with fixed stroke and maximum force near bottom dead center), hydraulic presses (slow, steady squeeze with full rated tonnage available at any stroke position, ideal for large open-die cogging and isothermal forging), and screw presses (flywheel-driven screw converting rotational energy into controlled linear squeeze). Presses penetrate deformation deeper into thick billets and transmit far less vibration than hammers *(Kalpakjian & Schmid Ch. 14)*.

---

## 4. Extrusion and drawing

Both extrusion and drawing force metal through a die orifice to produce long products of uniform cross-section, with opposite axial stress states: **extrusion pushes** the billet in compression, while **drawing pulls** the wire, rod, or tube in tension *(Groover Ch. 19)*.

### 4.1 Extrusion processes

![[d4b-3-extrusion-types.png|560]]
*Extrusion configurations and ram pressure curves: (a) direct extrusion with billet-wall friction, (b) indirect extrusion with stationary billet, (c) hydrostatic extrusion, and (d) ram pressure vs. stroke comparing direct and indirect extrusion. (Groover Ch. 19; Kalpakjian & Schmid Ch. 15)*

> [!info] Extrusion
> **Extrusion** is a compression forming process in which high pressure forces a heated or cold metal billet inside a closed chamber through a restricted die orifice to produce continuous solid or hollow cross-sections.
>
> *(Groover Ch. 19; DeGarmo, Bulk Deformation)*

1. **Direct (forward) extrusion:** the ram pushes the billet along a stationary container toward the die. Because the entire billet slides relative to the container wall, **high wall friction** creates a sharp **breakthrough peak pressure** at the start of the stroke, followed by falling pressure as remaining billet length $L$ shortens, and a final pressure spike near the end when only a **butt** (discard) remains *(Groover Ch. 19)*. Hollow tubes and profiles are produced either using a piercing **mandrel** on a hollow billet or, for aluminum, a **spider / porthole die** where metal streams split around bridge legs and solid-state pressure-weld back together in a welding chamber just before the die exit.
2. **Indirect (backward / reverse) extrusion:** the die is mounted on the tip of a hollow ram that plunges into a stationary billet closed at the opposite end. Because **there is no relative motion between billet and container wall**, container friction is eliminated: ram pressure stays roughly $25\%$–$30\%$ lower and nearly constant over the stroke, and scrap is reduced. The main drawback is lower rigidity of the hollow ram, which limits product size and force capacity *(Groover Ch. 19; Kalpakjian & Schmid Ch. 15)*.
3. **Hydrostatic extrusion:** the billet is surrounded inside the container by a pressurized incompressible fluid (castor oil, glycerol, or molten polymer) that pushes the billet through the die without touching the container walls. Zero wall friction plus high triaxial compressive pressure **suppresses cracking in brittle materials** (high-strength alloys, beryllium, cast iron, and metal-matrix composites) *(Kalpakjian & Schmid Ch. 15)*.
4. **Impact extrusion:** usually performed **cold** at high speed on soft ductile metals (aluminum, lead, tin, zinc, copper). A punch strikes a small slug sitting in a die cavity, forcing metal backward up around the punch (collapsible toothpaste tubes, dry-cell battery cans, aerosol cans), forward, or in both directions simultaneously *(Groover Ch. 19)*.

**Common extrusion defects** *(Kalpakjian & Schmid Ch. 15)*:
- **Centerburst (internal chevron cracking):** internal arrowheads caused by hydrostatic tension along the centerline at high die angles, low extrusion ratios, or excessive inclusions.
- **Piping (tailpipe / fishtailing):** surface oxides and scale drawn inward toward the center axis near the end of direct extrusion (prevented by leaving a thicker butt or machining the billet skin).
- **Surface cracking (hot shortness):** transverse surface tears when excessive ram speed and friction heat the surface above the alloy's incipient melting point.

### 4.2 Extrusion mechanics and pressure

The severity of area reduction in extrusion is measured by the **extrusion ratio** $r_x$ *(Groover Ch. 19)*:

$$r_x = \frac{A_0}{A_f}$$

where $A_0$ is the billet cross-sectional area (container bore) and $A_f$ is the extruded product cross-sectional area. For a circular billet of diameter $D_0$ extruded to a round rod of diameter $D_f$, $r_x = (D_0/D_f)^2$.

Under ideal frictionless deformation, true strain is $\epsilon = \ln r_x$ and ideal extrusion pressure is $p_{\text{ideal}} = \bar{Y}_f \ln r_x$. Real extrusion adds redundant shear work inside the conical dead-metal zone and container-wall friction. Textbooks and board problems use **two distinct pressure models**, and you must match the givens in the problem *(Groover Ch. 19; Kalpakjian & Schmid Ch. 15)*:

1. **Extrusion-constant model (Kalpakjian & Schmid Ch. 15 — standard Philippine board hot-extrusion formula):**
   All temperature, strain-rate, and die-geometry effects for a given alloy at a stated hot-working temperature are lumped into an empirical **extrusion constant** $K_e$ (psi or MPa):
   $$p = K_e \ln\left(\frac{A_0}{A_f}\right) = K_e \ln r_x, \qquad F = p A_0 = A_0 K_e \ln\left(\frac{A_0}{A_f}\right)$$
   Representative hot-extrusion constants at normal extrusion temperatures are roughly $K_e \approx 170$–$250\ \text{MPa}$ ($25{,}000$–$36{,}000\ \text{psi}$) for brasses (around $240\ \text{MPa}$ or $35{,}000\ \text{psi}$ for 70-30 brass near $675\ ^\circ\text{C}$) and $150$–$250\ \text{MPa}$ for aluminum alloys depending on alloy and temperature *(Kalpakjian & Schmid Ch. 15)*.

2. **Johnson empirical strain model (Groover Ch. 19 — standard cold/warm extrusion calculation):**
   Redundant work and die friction are captured by an effective extrusion strain $\epsilon_x = a + b \ln r_x$ (typically $a \approx 0.8$ and $b \approx 1.2\text{ to }1.5$).
   - **Indirect extrusion** (no container friction):
     $$p_{\text{indirect}} = \bar{Y}_f \epsilon_x = \bar{Y}_f (a + b \ln r_x)$$
   - **Direct extrusion** (adding sticking wall friction $\tau_f = 0.5\bar{Y}_f$ over remaining billet length $L$):
     $$p_{\text{direct}} = \bar{Y}_f \left(\epsilon_x + \frac{2L}{D_0}\right), \qquad F = p_{\text{direct}} A_0$$

> [!note] Convention split: $K_e \ln r_x$ vs. Johnson $\bar{Y}_f(a + b\ln r_x + 2L/D_0)$
> - If a problem gives an **extrusion constant $K_e$** (usually hot extrusion of brass, aluminum, or steel, often in psi or MPa) plus $D_0$ and $D_f$, use $F = A_0 K_e \ln(A_0/A_f)$ directly.
> - If a problem gives Hollomon constants $K, n$ (or $\bar{Y}_f$), Johnson constants $a, b$, and billet length $L$, use Groover's Johnson equations.
> - **Watch symbol $R$:** some texts write $R = A_0/A_f$ for extrusion ratio; this pack writes $r_x$ so it is not confused with roll radius $R$. *(Kalpakjian & Schmid Ch. 15; Groover Ch. 19)*

> [!example] Worked Example 4. Hot and cold extrusion pressure and force
> **Part A (Hot extrusion via $K_e$).** A round 70-30 brass billet of diameter $D_0 = 125\ \text{mm}$ is hot extruded at $675\ ^\circ\text{C}$ to a round bar of diameter $D_f = 50\ \text{mm}$. Taking the extrusion constant at this temperature as $K_e = 240\ \text{MPa}$ ($\approx 34{,}800\ \text{psi}$), find the extrusion ratio, extrusion pressure, and ram force.
>
> **Part B (Cold extrusion via Johnson formula).** An annealed 1100 aluminum billet ($K = 180\ \text{MPa}$, $n = 0.20$) of diameter $D_0 = 75\ \text{mm}$ and length $L = 150\ \text{mm}$ is extruded to $D_f = 25\ \text{mm}$ using Johnson constants $a = 0.8$ and $b = 1.5$. Compare the breakthrough ram force for direct vs. indirect extrusion. *(Board-style examples built on Kalpakjian & Schmid Ch. 15 and Groover Ch. 19)*
>
> **Basis.** Part A uses $p = K_e \ln(A_0/A_f)$; Part B uses $\bar{Y}_f = K\epsilon^n/(1+n)$ with $\epsilon = \ln r_x$ and Groover's Johnson strain $\epsilon_x = a + b\ln r_x$.
>
> **Part A — Step 1. Billet area and extrusion ratio**
> $$A_0 = \frac{\pi}{4} D_0^2 = \frac{\pi}{4}(125\ \text{mm})^2 = 12{,}271.8\ \text{mm}^2$$
> $$r_x = \frac{A_0}{A_f} = \left(\frac{D_0}{D_f}\right)^2 = \left(\frac{125\ \text{mm}}{50\ \text{mm}}\right)^2 = 6.250$$
>
> **Part A — Step 2. Extrusion pressure and force**
> $$p = K_e \ln r_x = (240\ \text{MPa})\ln(6.250) = (240\ \text{MPa})(1.8326) = 439.82\ \text{MPa}$$
> $$F = p A_0 = (439.82\ \text{N/mm}^2)(12{,}271.8\ \text{mm}^2) = 5{,}397{,}400\ \text{N} = 5.397\ \text{MN}$$
>
> **Part B — Step 1. Ideal strain, average flow stress, and Johnson strain**
> $$r_x = \left(\frac{75\ \text{mm}}{25\ \text{mm}}\right)^2 = 9.00, \qquad \epsilon = \ln(9.00) = 2.1972$$
> $$\bar{Y}_f = \frac{(180\ \text{MPa})(2.1972)^{0.20}}{1 + 0.20} = 175.58\ \text{MPa}$$
> $$\epsilon_x = a + b\ln r_x = 0.8 + 1.5(2.1972) = 4.0958$$
>
> **Part B — Step 2. Direct vs. indirect breakthrough pressure and force**
> $$A_0 = \frac{\pi}{4}(75\ \text{mm})^2 = 4417.9\ \text{mm}^2, \qquad \frac{2L}{D_0} = \frac{2(150\ \text{mm})}{75\ \text{mm}} = 4.00$$
> $$p_{\text{direct}} = \bar{Y}_f \left(\epsilon_x + \frac{2L}{D_0}\right) = (175.58\ \text{MPa})(4.0958 + 4.00) = 1421.44\ \text{MPa}$$
> $$F_{\text{direct}} = (1421.44\ \text{N/mm}^2)(4417.9\ \text{mm}^2) = 6.280\ \text{MN}$$
> $$p_{\text{indirect}} = \bar{Y}_f \epsilon_x = (175.58\ \text{MPa})(4.0958) = 719.13\ \text{MPa}$$
> $$F_{\text{indirect}} = (719.13\ \text{N/mm}^2)(4417.9\ \text{mm}^2) = 3.177\ \text{MN}$$
>
> > [!success] Answer
> > Part A: $r_x = 6.25$, $p = 439.8\ \text{MPa}$, $F = 5.40\ \text{MN}$. Part B: Direct $p = 1421\ \text{MPa}$, $F = 6.28\ \text{MN}$; Indirect $p = 719\ \text{MPa}$, $F = 3.18\ \text{MN}$ (less than half the direct force because wall friction vanishes).

### 4.3 Wire and tube drawing

In **drawing**, the starting rod or wire is pointed (swaged), threaded through a converging conical die (tungsten carbide or polycrystalline diamond), gripped, and pulled in tension. **Bar/rod drawing** handles large straight lengths ($>10\ \text{mm}$) on a single-pass **draw bench**, whereas **wire drawing** runs continuously through multiple dies separated by rotating **capstans (bull blocks)** down to diameters under $0.02\ \text{mm}$ *(Groover Ch. 19; Kalpakjian & Schmid Ch. 15)*.

**Tube drawing** reduces the diameter and/or wall thickness of seamless or welded tubing using four mandrel arrangements *(Kalpakjian & Schmid Ch. 15)*:
- **Tube sinking:** no internal mandrel; reduces outside diameter while wall thickness stays nearly constant or thickens slightly, with poorer ID control.
- **Fixed plug:** cylindrical or tapered mandrel held on a rod controls inner diameter and wall thickness accurately.
- **Floating plug:** self-centering tapered plug held in place by friction and die angle; permits long coiled-tube drawing.
- **Moving mandrel:** long hardened rod moves through the die with the tube; minimizes friction and allows high wall reductions, though the mandrel must be extracted afterward.

![[d4b-3-wire-drawing.png|560]]
*(a) Conical wire-drawing die geometry showing $D_0$, $D_f$, die half-angle $\alpha$, and contact length $L_c$. (b) Drawing stress $\sigma_d$ vs. die half-angle $\alpha$, showing the optimal die angle that balances friction against redundant work. (Groover Ch. 19; Kalpakjian & Schmid Ch. 15)*

### 4.4 Drawing mechanics and pass limits

For a round wire drawn from diameter $D_0$ (area $A_0$) to $D_f$ (area $A_f$), the **area reduction** $r$, **draft** $d$, and **true strain** $\epsilon$ are *(Groover Ch. 19)*:

$$r = \frac{A_0 - A_f}{A_0} = 1 - \frac{A_f}{A_0}, \qquad d = D_0 - D_f, \qquad \epsilon = \ln\left(\frac{A_0}{A_f}\right) = \ln\left(\frac{1}{1 - r}\right)$$

Including die friction $\mu$ along a die of **half-angle** $\alpha$ and inhomogeneous deformation (redundant work factor $\phi$, valid for $\phi \ge 1$), Schey's drawing-stress equation gives *(Groover Ch. 19)*:

$$\sigma_d = \bar{Y}_f \left(1 + \frac{\mu}{\tan\alpha}\right) \phi \ln\left(\frac{A_0}{A_f}\right), \qquad \phi = \max\left(1,\; 0.88 + 0.12\frac{D}{L_c}\right)$$

where $D = (D_0 + D_f)/2$ is the mean diameter and $L_c = (D_0 - D_f)/(2\sin\alpha)$ is the die contact length. As Figure (b) above shows, very small $\alpha$ causes high friction (long $L_c$ and large $\mu/\tan\alpha$), while very large $\alpha$ drives up redundant shear ($\phi$); **optimal die half-angles typically lie around $\alpha = 6^\circ$ to $15^\circ$** ($12^\circ$ to $30^\circ$ included angle) *(Kalpakjian & Schmid Ch. 15)*.

Drawing force $F$ and drawing power $P$ act on the **exiting** cross-section $A_f$ at exit speed $v_f$ *(Groover Ch. 19)*:

$$F = \sigma_d A_f, \qquad P = F v_f$$

Because the pulled wire carries tension at the exit, **the maximum single-pass reduction occurs when drawing stress $\sigma_d$ reaches the exit yield strength $Y_f$ of the drawn wire**; beyond that limit, the wire necks and snaps at the die exit. For an ideal, frictionless, non-strain-hardening (perfectly plastic) metal ($\bar{Y}_f = Y_f = Y$, $\mu = 0$, $\phi = 1$):

$$\sigma_d = Y \ln\left(\frac{A_0}{A_f}\right) = Y \implies \ln\left(\frac{A_0}{A_f}\right)_{\max} = 1 \implies r_{\max} = 1 - e^{-1} = 0.632 = 63.2\%$$

Strain hardening raises the exit yield strength ($Y_f = (1+n)\bar{Y}_f$), pushing the frictionless theoretical limit up to $\epsilon_{\max} = 1+n$, whereas real friction and redundant work lower practical single-pass wire reductions to roughly $20\%$–$45\%$ *(Groover Ch. 19; Kalpakjian & Schmid Ch. 15)*.

> [!tip] Quick fact
> - **Drawing force uses exit area $A_f$** ($F = \sigma_d A_f$), whereas **extrusion force uses billet area $A_0$** ($F = p A_0$).
> - **Ideal frictionless perfectly plastic drawing limit:** $r_{\max} = 1 - 1/e \approx 63.2\%$ area reduction per pass ($\epsilon_{\max} = 1$).
> - **Die angle $\alpha$ in formulas is the half-angle** (half the included cone angle).

> [!example] Worked Example 5. Wire drawing reduction, stress, force, power, and yield check
> Annealed steel wire ($K = 500\ \text{MPa}$, $n = 0.25$) is drawn from $D_0 = 4.0\ \text{mm}$ to $D_f = 3.2\ \text{mm}$ through a tungsten-carbide die with half-angle $\alpha = 8^\circ$ at exit speed $v_f = 2.5\ \text{m/s}$. Take $\mu = 0.08$. Compute (a) the percent area reduction and true strain, (b) the exit flow stress and average flow stress, (c) the drawing stress and verify it does not break the wire, and (d) the drawing force and power. *(Board-style example built on Groover Ch. 19)*
>
> **Basis.** Steady cold wire drawing; Schey's drawing stress with redundant work factor $\phi$.
>
> **Step 1. Areas, area reduction, and true strain**
> $$A_0 = \frac{\pi}{4}(4.0\ \text{mm})^2 = 12.566\ \text{mm}^2, \qquad A_f = \frac{\pi}{4}(3.2\ \text{mm})^2 = 8.042\ \text{mm}^2$$
> $$r = \frac{12.566 - 8.042}{12.566} = 0.3600 = 36.0\%, \qquad \epsilon = \ln\left(\frac{12.566}{8.042}\right) = 0.4463$$
>
> **Step 2. Exit flow stress and average flow stress**
> $$Y_f = K \epsilon^n = (500\ \text{MPa})(0.4463)^{0.25} = 408.67\ \text{MPa}$$
> $$\bar{Y}_f = \frac{Y_f}{1 + n} = \frac{408.67\ \text{MPa}}{1.25} = 326.94\ \text{MPa}$$
>
> **Step 3. Die contact length, redundant factor, and drawing stress**
> $$D = \frac{4.0 + 3.2}{2} = 3.60\ \text{mm}, \qquad L_c = \frac{4.0 - 3.2}{2 \sin 8^\circ} = 2.874\ \text{mm}$$
> $$\phi = 0.88 + 0.12\left(\frac{3.60}{2.874}\right) = 1.0303$$
> $$\sigma_d = (326.94\ \text{MPa})\left(1 + \frac{0.08}{\tan 8^\circ}\right)(1.0303)(0.4463) = 235.90\ \text{MPa}$$
> Since $\sigma_d = 235.9\ \text{MPa} < Y_f = 408.7\ \text{MPa}$, the exiting wire does not yield or break.
>
> **Step 4. Drawing force and power**
> $$F = \sigma_d A_f = (235.90\ \text{N/mm}^2)(8.042\ \text{mm}^2) = 1897\ \text{N} = 1.90\ \text{kN}$$
> $$P = F v_f = (1897\ \text{N})(2.5\ \text{m/s}) = 4743\ \text{W} = 4.74\ \text{kW}$$
>
> > [!success] Answer
> > $r = 36.0\%$, $\sigma_d = 235.9\ \text{MPa} < Y_f = 408.7\ \text{MPa}$ (safe), $F = 1.90\ \text{kN}$, $P = 4.74\ \text{kW}$.

---

## 5. Self-checks

> [!question]- 1. Is rolling pure lead ($T_m = 327\ ^\circ\text{C}$) at $25\ ^\circ\text{C}$ cold working or hot working?
> > [!success]- Answer
> > **Hot working.** Always use the absolute temperature scale: $T_m = 327 + 273 = 600\ \text{K}$, so $T_R \approx 0.4(600) = 240\ \text{K} = -33\ ^\circ\text{C}$. Since $25\ ^\circ\text{C} = 298\ \text{K}$ is above $T_R$ ($T/T_m = 0.50$), lead recrystallizes dynamically at room temperature.

> [!question]- 2. A flat-rolling stand has rolls of diameter $600\ \text{mm}$ ($R = 300\ \text{mm}$) and $\mu = 0.12$. Can it take a single-pass draft of $5.0\ \text{mm}$?
> > [!success]- Answer
> > **No.** $d_{\max} = \mu^2 R = (0.12)^2(300) = 4.32\ \text{mm} < 5.0\ \text{mm}$. The strip will skid at the entry instead of being pulled into the roll gap.

> [!question]- 3. Why do 4-high and Sendzimir mills use small-diameter work rolls backed by large backup rolls?
> > [!success]- Answer
> > Contact length $L = \sqrt{Rd}$ and roll force $F = \bar{Y}_f w L$ both drop when work-roll radius $R$ is small, which lowers roll flattening and required drive power. The large backup rolls provide bending stiffness so the thin work rolls do not bow across the sheet width.

> [!question]- 4. Why does impression-die forging deliberately allow excess metal to escape into a flash gutter?
> > [!success]- Answer
> > The thin flash cools rapidly against the die lands and experiences high friction, choking radial outflow and raising hydrostatic cavity pressure so hot metal fills deep ribs and sharp corners. Afterward, the flash is sheared off by trimming.

> [!question]- 5. In wire drawing, why is the ideal frictionless reduction per pass limited to $63.2\%$ even for a perfectly plastic metal?
> > [!success]- Answer
> > Because the exiting wire is pulled in **tension**. Setting ideal drawing stress $\sigma_d = Y\ln(A_0/A_f)$ equal to the exit yield stress $Y$ gives $\ln(A_0/A_f) = 1$, so $A_f/A_0 = e^{-1}$ and $r_{\max} = 1 - e^{-1} = 63.2\%$. Any larger single-pass reduction breaks the wire at the die exit.

> [!question]- 6. Which forging operation cold-gathers the end of a rod, and what geometric rule prevents column buckling?
> > [!success]- Answer
> > **Heading (upset forging).** The unsupported stock length must satisfy $L_0 \le 3 D_0$ (for $2 < L_0/D_0 \le 3$, progressive or conical dies guide the stock).

> [!question]- 7. Why does direct extrusion require higher ram pressure than indirect extrusion for the same billet and die?
> > [!success]- Answer
> > In direct extrusion, the moving billet slides against the stationary container wall and adds container-wall friction ($\bar{Y}_f \cdot 2L/D_0$ at breakthrough). In indirect extrusion, the billet stays stationary inside the container and has no wall friction.

---

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. Working temperature and flow stress ($T_R$, $Y_f$, $\bar{Y}_f$)**
- **Spot it:** melting point given to classify hot vs. cold working, or $K, n, h_0, h_f$ given to find flow stress or plastic work.
- **3-Minute Steps:** 1) Convert $T$ and $T_m$ to **K**; $T_R \approx 0.4\,T_m$ (hot if $T > T_R$). 2) Compute $\epsilon = \ln(h_0/h_f)$ (or $\ln(A_0/A_f)$). 3) $Y_f = K\epsilon^n$; $\bar{Y}_f = Y_f / (1+n)$; work per unit volume $u = \bar{Y}_f \epsilon$.
- **Traps & conventions:** comparing $^\circ\text{C}$ temperatures directly ($0.4 \times 327^\circ\text{C}$ is wrong; always convert to K); mixing up $Y_f$ (forging end-of-stroke) with $\bar{Y}_f$ (rolling, extrusion, drawing).
- **Sanity check:** $\bar{Y}_f < Y_f$ always (since $1+n > 1$); for steel/copper cold forming, $Y_f$ is in the hundreds of MPa.

**Pattern 2. Flat rolling (draft, $d_{\max}$, force, torque, power)**
- **Spot it:** strip thickness $t_0 \to t_f$, width $w$, roll diameter $D$ (or $R$), speed $N$, $\mu$, $K, n$.
- **3-Minute Steps:** 1) $d = t_0 - t_f$ and check $d \le d_{\max} = \mu^2 R$. 2) $L = \sqrt{R d}$. 3) $\epsilon = \ln(t_0/t_f)$ and $\bar{Y}_f = K\epsilon^n/(1+n)$. 4) $F = \bar{Y}_f w L$ (in N if MPa and mm), $T = 0.5 F L$ (per roll, $L$ in m), $P = 2\pi(N/60) F L$ (total power in W for $N$ in rpm).
- **Traps & conventions:** plugging **diameter $D$** instead of **radius $R = D/2$** into $d_{\max}$ and $L$; doubling $P = 2\pi N F L$ for two rolls (the $2\pi$ formula already accounts for both rolls); forgetting $/60$ when $N$ is in rpm.
- **Sanity check:** $L$ is a few centimetres ($10$–$60\ \text{mm}$); $F$ is typically hundreds of kN to a few MN; total power is tens to hundreds of kW.

**Pattern 3. Open-die forging force**
- **Spot it:** cylindrical billet $D_0, h_0$ compressed/upset to $h_f$, with $\mu$ and $K, n$ (or hot $Y_f$).
- **3-Minute Steps:** 1) Volume $V = \frac{\pi}{4} D_0^2 h_0$, final area $A_f = V/h_f$, final diameter $D_f = \sqrt{4 A_f/\pi}$. 2) $\epsilon = \ln(h_0/h_f)$ and **instantaneous** $Y_f = K\epsilon^n$. 3) Shape factor $K_f = 1 + 0.4\mu D_f / h_f$. 4) $F = K_f Y_f A_f$.
- **Traps & conventions:** using initial area $A_0$ instead of final area $A_f$; using $\bar{Y}_f$ instead of $Y_f$ at peak stroke.
- **Sanity check:** $D_f > D_0$, $K_f > 1$ (typically $1.05$–$1.5$ for open dies, $5$–$12$ for impression dies).

**Pattern 4. Extrusion pressure and force**
- **Spot it:** billet $D_0$ extruded to $D_f$ (or areas $A_0, A_f$); either **extrusion constant $K_e$** is given, or $K, n, a, b, L$ are given.
- **3-Minute Steps:** 1) $A_0 = \frac{\pi}{4}D_0^2$, $r_x = A_0/A_f = (D_0/D_f)^2$. 2) **If $K_e$ is given:** $p = K_e \ln r_x$, $F = p A_0$. 3) **If $K, n, a, b$ are given:** $\epsilon = \ln r_x$, $\bar{Y}_f = K\epsilon^n/(1+n)$, $\epsilon_x = a + b\ln r_x$, $p_{\text{direct}} = \bar{Y}_f(\epsilon_x + 2L/D_0)$, $F = p A_0$.
- **Traps & conventions:** multiplying $p$ by exit area $A_f$ instead of billet area $A_0$ (extrusion pushes on the billet face $A_0$); mixing psi/in.$^2$ with MN without converting $1\ \text{lbf} = 4.4482\ \text{N}$ (or $1\ \text{psi} = 6894.76\ \text{Pa}$).
- **Sanity check:** $r_x > 1$; ram forces for industrial billets are in the MN range.

**Pattern 5. Wire and rod drawing**
- **Spot it:** wire $D_0 \to D_f$, die half-angle $\alpha$, $\mu$, exit speed $v_f$, $K, n$.
- **3-Minute Steps:** 1) $r = 1 - (D_f/D_0)^2$, $\epsilon = \ln(A_0/A_f)$. 2) $\bar{Y}_f = K\epsilon^n/(1+n)$. 3) $D = (D_0+D_f)/2$, $L_c = (D_0-D_f)/(2\sin\alpha)$, $\phi = \max(1,\; 0.88 + 0.12 D/L_c)$. 4) $\sigma_d = \bar{Y}_f (1 + \mu/\tan\alpha)\phi\epsilon$; verify $\sigma_d < Y_f$. 5) $F = \sigma_d A_f$, $P = F v_f$.
- **Traps & conventions:** using billet area $A_0$ instead of **exit area $A_f$** in $F = \sigma_d A_f$; plugging included angle $2\alpha$ instead of half-angle $\alpha$; forgetting $63.2\%$ ($1 - 1/e$) ideal reduction limit.
- **Sanity check:** single-pass wire reduction is normally $15\%$–$45\%$; $\sigma_d$ must stay well below $Y_f$.

**Pattern 6. Identification cues (MCQ)**
- **Spot it:** short shop-practice or manufacturing definitions in MDSP MCQs.
- **Quick triggers:**
  - *Cold-working process where metal is gathered or upset* -> **Heading**
  - *Lengthening stock while reducing cross-sectional area* -> **Drawing out**
  - *Removing flash from a forging* -> **Trimming**
  - *Process above recrystallization temperature* -> **Hot working**
  - *High pressure forces heated billet through restricted orifice* -> **Extrusion**
  - *Chipless external threading with higher fatigue strength* -> **Thread rolling**
  - *Seamless tubing from cross-axis skewed rolls* -> **Mannesmann roll piercing**

---

## Appendix A. Formula sheet

| Group | Relation | Symbols and units |
|---|---|---|
| Recrystallization threshold | $T_R \approx 0.4\,T_m$ (range $0.3\text{--}0.5\,T_m$) | $T_R, T_m$ absolute temperature (K or $^\circ\text{R}$) |
| Flow stress (cold) | $Y_f = K\epsilon^n$, $\quad \bar{Y}_f = \frac{K\epsilon^n}{1+n}$ | $Y_f, \bar{Y}_f, K$ in MPa (psi); $n$ dimensionless |
| Flow stress (hot) | $Y_f = C\dot{\epsilon}^m$ | $C$ in MPa$\cdot\text{s}^m$; $\dot{\epsilon}$ in $\text{s}^{-1}$; $m$ sensitivity |
| Plastic work per volume | $u = \bar{Y}_f \epsilon$ | $u$ in $\text{MJ/m}^3$ when $\bar{Y}_f$ in MPa |
| Flat rolling draft & bite | $d = t_0 - t_f$, $\quad d_{\max} = \mu^2 R$, $\quad L = \sqrt{R d}$ | $d, t_0, t_f, R, L$ in mm (in.); $\mu$ friction coeff. |
| Flat rolling strain & speed | $\epsilon = \ln(t_0/t_f)$, $\quad t_0 v_0 = t_f v_f$, $\quad s = (v_f - v_r)/v_r$ | $v_0, v_f, v_r$ in m/s (ft/min); $s$ forward slip |
| Roll force, torque, power | $F = \bar{Y}_f w L$, $\quad T = 0.5 F L$, $\quad P = 2\pi N F L$ | $F$ in N; $T$ in N$\cdot$m (per roll); $N$ in rev/s; $P$ in W |
| US rolling power | $\text{hp} = \frac{2\pi N F L}{33{,}000}$ | $N$ in rpm; $F$ in lbf; $L$ in ft |
| Open-die forging | $F = K_f Y_f A$, $\quad K_f = 1 + \frac{0.4\mu D}{h}$ | $Y_f$ instantaneous at $h$; $A = V/h$ |
| Extrusion ratio & ideal strain | $r_x = \frac{A_0}{A_f}$, $\quad \epsilon = \ln r_x$ | $A_0$ billet area; $A_f$ extruded area |
| Extrusion pressure (board $K_e$) | $p = K_e \ln\left(\frac{A_0}{A_f}\right)$, $\quad F = p A_0$ | $K_e$ extrusion constant (MPa or psi) |
| Extrusion pressure (Johnson) | $\epsilon_x = a + b\ln r_x$, $\quad p_{\text{dir}} = \bar{Y}_f\left(\epsilon_x + \frac{2L}{D_0}\right)$ | $p_{\text{ind}} = \bar{Y}_f \epsilon_x$; $L$ billet length |
| Drawing reduction & strain | $r = \frac{A_0 - A_f}{A_0}$, $\quad \epsilon = \ln\left(\frac{A_0}{A_f}\right) = \ln\left(\frac{1}{1-r}\right)$ | Ideal limit $r_{\max} = 1 - e^{-1} = 63.2\%$ |
| Drawing stress, force, power | $\sigma_d = \bar{Y}_f\left(1 + \frac{\mu}{\tan\alpha}\right)\phi\epsilon$, $\quad F = \sigma_d A_f$, $\quad P = F v_f$ | $\phi = \max(1,\; 0.88 + 0.12 D/L_c)$; $\alpha$ half-angle |

---

## Appendix B. Board traps

1. **Celsius in homologous temperature.** Using $^\circ\text{C}$ in $T_R \approx 0.4\,T_m$ gives nonsense for low-melting metals; convert both $T$ and $T_m$ to **kelvin** (or Rankine) first.
2. **Instantaneous $Y_f$ vs. average $\bar{Y}_f$.** Rolling, extrusion, and drawing use $\bar{Y}_f = K\epsilon^n/(1+n)$; open-die forging at final height uses instantaneous $Y_f = K\epsilon^n$.
3. **Roll diameter vs. roll radius.** $d_{\max} = \mu^2 R$ and $L = \sqrt{Rd}$ both take **radius $R = D/2$** instead of diameter $D$.
4. **Doubling rolling power.** $P = 2\pi N F L$ already sums torque $0.5 F L$ over **both** driven rolls ($2 \times 0.5 F L = F L$). Never multiply by $2$ again.
5. **RPM vs. rev/s in rolling power.** $P = 2\pi N F L$ requires $N$ in $\text{rev/s}$ to yield watts; divide rpm by $60$ in SI, or divide by $33{,}000$ in US horsepower with $L$ in ft.
6. **Friction in flat rolling.** Friction is harmful in forging, extrusion, and drawing, but **essential** at entry in flat rolling to pull the strip into the rolls.
7. **Extrusion area vs. drawing area.** Extrusion force pushes on the **initial billet area $A_0$** ($F = p A_0$); drawing force pulls on the **exit wire area $A_f$** ($F = \sigma_d A_f$).
8. **Two extrusion pressure conventions.** Use $p = K_e \ln(A_0/A_f)$ when the problem provides an extrusion constant $K_e$; use Johnson's $p = \bar{Y}_f(a + b\ln r_x + 2L/D_0)$ when Hollomon parameters $K, n$ and $a, b$ are given.
9. **Extrusion ratio $r_x$ vs. area reduction $r$.** Extrusion ratio is $A_0/A_f > 1$, whereas drawing/rolling reduction is $(A_0-A_f)/A_0 < 1$.
10. **Die angle in wire drawing.** $\alpha$ in $\mu/\tan\alpha$ and $L_c = (D_0-D_f)/(2\sin\alpha)$ is the **half-angle**; halve an included cone angle before taking $\tan$ or $\sin$.
11. **Upsetting buckling rule.** Heading or open-die upsetting of unsupported stock buckles instead of flattening whenever $L_0 > 3 D_0$.
12. **Flash in impression-die forging.** Flash is not wasted overflow; it creates back-pressure to fill the die cavity, and projected area $A$ in $F = K_f Y_f A$ must include the flash land.

---

## Appendix C. Source index

The pack is built from standard manufacturing textbooks cited by chapter rather than page numbers because printings and SI/US editions differ.

| Source | Chapter / coverage | Pack section |
|---|---|---|
| Groover, *Fundamentals of Modern Manufacturing* | Ch. 18: Bulk vs. sheet deformation, cold/warm/hot working, Hollomon flow stress ($Y_f, \bar{Y}_f$), strain-rate sensitivity, friction and lubrication | 1 |
| Groover, *Fundamentals of Modern Manufacturing* | Ch. 19: Blooms/billets/slabs, flat rolling ($d, d_{\max}, L, F, T, P$), roll stands, shape/ring/thread rolling | 2 |
| Groover, *Fundamentals of Modern Manufacturing* | Ch. 19: Open-die ($K_f$), impression-die, flashless forging, heading ($L_0 \le 3D_0$), swaging, coining, hammers/presses | 3 |
| Groover, *Fundamentals of Modern Manufacturing* | Ch. 19: Direct, indirect, hydrostatic, impact extrusion, Johnson pressure, wire/bar/tube drawing, Schey stress, $63.2\%$ limit | 4 |
| Kalpakjian & Schmid, *Manufacturing Engineering and Technology* | Ch. 13: Flat rolling mechanics, forward slip, slab-friction factor, 4-high/Sendzimir mills, Mannesmann piercing | 1, 2 |
| Kalpakjian & Schmid, *Manufacturing Engineering and Technology* | Ch. 14: Forging grain flow, barreling, flash mechanics, draft/fillets, fullering/edging, presses vs. hammers | 3 |
| Kalpakjian & Schmid, *Manufacturing Engineering and Technology* | Ch. 15: Extrusion constant $K_e \ln(A_0/A_f)$, extrusion defects (centerburst, piping, hot shortness), tube drawing mandrels, optimal die angle | 4 |
| DeGarmo, Black, & Kohser, *Materials and Processes in Manufacturing* | Bulk deformation chapters: Hot vs. cold recrystallization definition, forging operations (drawing out, trimming), thread rolling benefits | 1, 2, 3, 4 |
