---
type: reading-pack
area: "Power and Industrial Plant Engineering"
subject: Fluid Mechanics
topic: "Flow measurement"
subtopic:
  - Meter coefficients
  - Differential-pressure meters
  - Velocity & open-channel measurement
  - Pipe networks & channels
concepts:
  - Open-channel geometry, hydraulic radius, hydraulic depth
  - Uniform flow, Chezy and Manning equations, normal depth
  - Best hydraulic sections, partly full circular pipes
  - Specific energy, critical depth, Froude number, subcritical and supercritical flow
  - Flow over a hump, critical slope, hydraulic jump and energy dissipation
  - Pitot and pitot-static tubes
  - Orifices: Cc, Cv, Cd, Torricelli, jet trajectory, submerged and pressurized orifices
  - Time to empty a tank through an orifice
  - Venturi meters, flow nozzles and orifice plates, expansion factor, permanent loss
  - Rotameters and other flowmeters
  - Sharp-crested rectangular weirs (Francis), V-notch and Cipolletti weirs
sources:
  - "Hibbeler, Fluid Mechanics in SI Units, 2nd ed. (2021), open-channel chapter and the flow-measurement sections of the Bernoulli and internal-flow chapters (cited by chapter and section; page numbers not checked)"
  - "Cengel and Cimbala, Fluid Mechanics: Fundamentals and Applications, chapters on Bernoulli and energy equations, internal flow (flow measurement) and open-channel flow (cited by chapter)"
  - "PIPE Reviewer, Day 5 lesson, Fluid Mechanics (orifice coefficients, venturi, hydraulic radius)"
status: unread
board-subject: PIPE
tags:
  - open-channel
  - manning
  - hydraulic-jump
  - flow-measurement
  - orifice
  - weir
semester: 3rd Year - 1st Semester
needs:
  - "[[Fluid Kinematics, Bernoulli, Energy and Momentum]]"
  - "[[Pipe Flow, Losses and Networks]]"
---

# Open Channel Flow and Flow Measurement

> [!abstract] Overview
> - **Section 1:** what makes a flow "open channel", the geometric quantities (area, wetted perimeter, hydraulic radius, top width, hydraulic depth) and the formulas for the usual shapes.
> - **Section 2:** uniform flow: the force balance, Chezy and Manning, normal depth, and the board's recurring problem forms (find Q, find slope, find depth).
> - **Section 3:** best hydraulic sections (rectangle, trapezoid, triangle, semicircle) and the behavior of a partly full circular pipe.
> - **Sections 4 and 5:** specific energy, critical depth, Froude number, flow over a hump, critical slope, and the hydraulic jump with its energy loss.
> - **Sections 6 and 7:** how flow is measured in general, then pitot and pitot-static tubes, including the compressibility limit.
> - **Sections 8 and 9:** orifices in tanks with Cc, Cv and Cd, jets, submerged and pressurized orifices, and the time to empty a tank of any shape.
> - **Sections 10 and 11:** venturi meters, flow nozzles, orifice plates, expansion factors and permanent losses; rotameters and the other flowmeters the board lists.
> - **Section 12:** sharp-crested rectangular weirs with end contractions (Francis), velocity of approach, V-notch and Cipolletti weirs, and weir error sensitivity.
> - **Worked examples:** 56 examples with every number computed independently. Flow measurement carries the most weight because it is a named board topic of its own.

**Sources.** Russell C. Hibbeler, *Fluid Mechanics in SI Units*, 2nd edition (2021): the open-channel chapter, and the Bernoulli-equation and internal-flow chapters for pitot tubes, venturi meters, orifices and flow measurement, cited *(Hibbeler, Ch. n)* by chapter and section only. Yunus Cengel and John Cimbala, *Fluid Mechanics: Fundamentals and Applications*, cited by chapter. Philippine board style and local answer conventions come from the *PIPE Reviewer, Day 5 lesson* (Fluid Mechanics), cited *(PIPE Reviewer Day 5, Example n)*. Textbook relations that are empirical (Francis weir, Manning roughness, discharge coefficients) are marked as such.

**How to read this pack.** Sections 1 to 5 are open-channel theory with calculation; they depend only on continuity, energy and momentum. Sections 6 to 12 are instrument-by-instrument: each one gives the working equation, the coefficient, the board's usual givens and a worked example. Every flow-measurement equation is the Bernoulli equation plus one coefficient; learn that once (Section 6) and the rest is bookkeeping. The Solving Guide near the end sorts the problems by what the question gives.

**Assumed background.** Continuity, Bernoulli and the energy equation ([[Fluid Kinematics, Bernoulli, Energy and Momentum]]), manometers ([[Fluid Statics]]), Reynolds number and friction factor ([[Pipe Flow, Losses and Networks]]), Froude similitude ([[Dimensional Analysis and Similitude]]), and the short whole-course treatment in [[Fluid Statics, Flow and Pipe Losses]] (its Section 5 covers venturi, orifice and pitot basics; this pack goes deeper). Pumps and turbines are in the Fluid Machineries notes, and the physics-level treatment of fluids is in [[Fluid Mechanics (Physics Level)]].

**Constants.** $g = 9.81\ \text{m/s}^2$, water $\rho = 1000\ \text{kg/m}^3$ ($\gamma = 9.81\ \text{kN/m}^3$), mercury specific gravity 13.6, unless a problem states otherwise. Board keys split between $g=9.81$ and $9.807$; the difference is 0.015 % in a square-root result and never changes a multiple-choice answer. In US customary units $g = 32.2$ or $32.174\ \text{ft/s}^2$ (same remark) and water is 62.4 lbm/ft$^3$.

---

## 1. Open-channel flow and channel geometry

An **open channel** carries a liquid with a free surface at atmospheric pressure. The pressure at the surface is constant along the flow, so the driving force is gravity acting along the slope rather than a pressure drop. Rivers, canals, flumes, culverts and partly full sewers are open channels; a pipe flowing full is not, even when it is "gravity flow". A pipe flowing partly full is an open channel.

> [!info] Terms used for open channels
> A **flume** is an open channel built above the ground on a structure; a **culvert** is a short covered channel under a road or embankment; a **weir** is an obstruction or notch over which the liquid flows with a free surface; a **prismatic channel** has the same cross-section and bed slope along its length. *(Hibbeler, open-channel chapter; Cengel and Cimbala, Ch. 13)*

**Classification of open-channel flow.**

| By | Types | Meaning |
|---|---|---|
| Time | steady, unsteady | depth at a point constant or varying with time |
| Space | uniform, varied | depth and velocity constant along the channel or changing |
| Varied flow | gradually varied (GVF), rapidly varied (RVF) | friction governs GVF; local geometry governs RVF (jump, weir, gate) |
| Froude number | subcritical, critical, supercritical | $Fr<1$, $=1$, $>1$ (Section 4) |
| Reynolds number | laminar, turbulent | on the hydraulic-radius basis, laminar below about 500; channels are practically always turbulent |

> [!tip] Quick fact
> **Uniform flow** needs a prismatic channel with constant roughness and a constant slope. The depth is then the **normal depth** $y_n$, the water surface is parallel to the bed, and the energy grade line, water surface and bed all have the same slope $S$.

### 1.1 Geometric elements

For a section with flow depth $y$ the following quantities enter every equation of the chapter.

- **Flow area** $A$, the cross-section occupied by the liquid.
- **Wetted perimeter** $P$, the length of the section boundary in contact with the liquid. The free surface is not included.
- **Hydraulic radius** $R = A/P$. For a full circular pipe $R = D/4$.
- **Top width** $T$, the width of the free surface.
- **Hydraulic depth** $D_h = A/T$, the mean depth. For a rectangle it equals $y$.

![[3.7-01-channel-geometry.png|640]]
*Channel elements for a trapezoid (side slope $m$ horizontal to 1 vertical) and a partly full circular pipe. Hibbeler, open-channel chapter; Cengel and Cimbala, Ch. 13.*

| Shape | $A$ | $P$ | $T$ | $R$ |
|---|---|---|---|---|
| Rectangle, width $b$ | $by$ | $b+2y$ | $b$ | $by/(b+2y)$ |
| Trapezoid, bottom $b$, slope $m$ | $(b+my)y$ | $b+2y\sqrt{1+m^2}$ | $b+2my$ | $A/P$ |
| Triangle, slope $m$ | $my^2$ | $2y\sqrt{1+m^2}$ | $2my$ | $\dfrac{my}{2\sqrt{1+m^2}}$ |
| Circle, diameter $D$, central angle $\theta$ (rad) | $\dfrac{D^2}{8}(\theta-\sin\theta)$ | $\dfrac{D\theta}{2}$ | $D\sin\dfrac{\theta}{2}$ | $\dfrac{D}{4}\left(1-\dfrac{\sin\theta}{\theta}\right)$ |

For the circle, $\cos(\theta/2) = 1-2y/D$. The angle $\theta$ must be in **radians** inside $\sin\theta$ and in the arc length $P=D\theta/2$.

> [!example] Worked Example 1. Hydraulic radius of a partly full pipe
> **Problem.** A 0.60 m pipe carries water 0.20 m deep. Find $A$, $P$ and $R$.
>
> **Basis.** Circular segment, $\theta$ from $\cos(\theta/2)=1-2y/D$.
>
> **Step 1, angle.** $\cos(\theta/2) = 1 - 2(0.20)/0.60 = 0.3333$, so $\theta/2 = 70.53^\circ$ and $\theta = 141.06^\circ = 2.4619$ rad.
>
> **Step 2, area and perimeter.**
> $A = \dfrac{0.60^2}{8}(2.4619 - \sin 141.06^\circ) = 0.045(2.4619-0.6285) = 0.0825\ \text{m}^2$
> $P = \dfrac{0.60(2.4619)}{2} = 0.7386\ \text{m}$
>
> **Step 3, hydraulic radius.** $R = 0.0825/0.7386 = 0.1117\ \text{m}$.
>
> > [!success] Answer
> > $A = 0.0825\ \text{m}^2$, $P = 0.7386\ \text{m}$, $R = 0.112\ \text{m}$ (less than $D/4 = 0.150\ \text{m}$, because a shallow segment has relatively more wetted perimeter).

> [!example] Worked Example 2. Hydraulic radius of a circular segment, given the central angle
> **Problem.** A circular channel of radius 1.2 ft flows with the wetted arc subtending 140 degrees at the center. Find the hydraulic radius. *(PIPE Reviewer Day 5, Example 14, slide 39)*
>
> **Basis.** $R = A/P$ with $A=\tfrac{r^2}{2}(\theta-\sin\theta)$, $P=r\theta$, so $R=\tfrac{r}{2}\left(1-\dfrac{\sin\theta}{\theta}\right)$.
>
> $\theta = 140^\circ = 2.4435$ rad, $\sin 140^\circ = 0.6428$.
> $R = 0.6\,(1 - 0.6428/2.4435) = 0.6(1-0.2631) = 0.442\ \text{ft}$.
>
> > [!success] Answer
> > $R = 0.44\ \text{ft}$ (the reviewer's key agrees).

> [!warning] Trap
> The hydraulic **radius** is $A/P$; the hydraulic **diameter** used for non-circular ducts in pipe flow is $4A/P = 4R$. Reynolds number for a channel on the $R$ basis is $VR/\nu$; on the $D_h=4R$ basis it is four times larger. Check which one a problem uses before comparing with 2000.

---

## 2. Uniform flow: Chezy and Manning

### 2.1 Force balance

In steady uniform flow the downslope component of the liquid's weight balances the wall shear force. For a length $L$ and slope $S=\sin\theta\approx\tan\theta$:

$$\gamma A L S = \tau_0 P L \quad\Rightarrow\quad \tau_0 = \gamma R S$$

Turbulent wall shear is proportional to $\rho V^2$. Writing $\tau_0 = \rho g V^2/C^2$ gives the **Chezy equation**.

$$V = C\sqrt{RS}, \qquad Q = AC\sqrt{RS}$$

The Chezy coefficient $C$ has units $\text{m}^{1/2}/\text{s}$. Comparing with the Darcy-Weisbach law for a pipe ($\tau_0=f\rho V^2/8$) shows

$$C = \sqrt{\frac{8g}{f}}$$

so Chezy and Darcy are the same law with different names for the roughness coefficient.

### 2.2 Manning equation

The empirical **Manning equation** gives the Chezy coefficient as $C = R^{1/6}/n$, and therefore

$$V = \frac{1}{n}R^{2/3}S^{1/2}, \qquad Q = \frac{1}{n}A R^{2/3}S^{1/2} \quad (\text{SI: } R\text{ in m},\ V\text{ in m/s})$$

In US customary units the constant $1/n$ becomes $1.486/n$ (since $1/0.3048^{1/3} = 1.486$), with $R$ in feet and $V$ in ft/s. The **Manning roughness** $n$ is the same number in both systems and is treated as dimensionally "as it is"; it is an empirical constant, not a physical property.

> [!tip] Quick fact
> The Manning equation is **dimensionally inhomogeneous**: the factor $1/n$ carries units $\text{m}^{-1/3}\text{s}$. That is why the 1.486 appears in US units, and why it must be dropped when SI data are used. A board problem that gives $R$ in feet and asks for Q in ft$^3$/s needs the 1.486.

| Surface | Typical $n$ |
|---|---|
| Finished concrete, smooth steel, planed timber | 0.011 to 0.013 |
| Cast iron, rough concrete, vitrified clay pipe | 0.013 to 0.015 |
| Brickwork, riveted steel, corrugated metal | 0.015 to 0.025 |
| Earth canal, clean and straight | 0.020 to 0.025 |
| Natural stream with some weeds and stones | 0.030 to 0.050 |

*(Typical textbook ranges; Hibbeler, open-channel chapter; Cengel and Cimbala, Ch. 13. Problems always give $n$.)*

> [!info] Conveyance
> The **conveyance** $K = \dfrac{1}{n}AR^{2/3}$ depends only on the section and roughness, so $Q = K\sqrt{S}$. The **section factor** for normal-depth problems is $AR^{2/3} = nQ/\sqrt{S}$, which depends only on the depth and is solved by trial.

### 2.3 Worked examples

> [!example] Worked Example 3. Discharge in a trapezoidal canal (Manning)
> **Problem.** A trapezoidal concrete canal has bottom width 3.0 m, side slopes 2 horizontal to 1 vertical, depth 1.20 m, $n=0.015$ and bed slope 0.0009. Find $Q$, mean velocity and Froude number.
>
> **Step 1, geometry.**
> $A = (3.0 + 2(1.2))(1.2) = 6.48\ \text{m}^2$
> $P = 3.0 + 2(1.2)\sqrt{1+2^2} = 8.367\ \text{m}$, $R = 6.48/8.367 = 0.7745\ \text{m}$
> $T = 3.0 + 2(2)(1.2) = 7.80\ \text{m}$, $D_h = 6.48/7.80 = 0.8308\ \text{m}$
>
> **Step 2, Manning.**
> $Q = \dfrac{1}{0.015}(6.48)(0.7745)^{2/3}(0.0009)^{1/2} = \dfrac{1}{0.015}(6.48)(0.8434)(0.03) = 10.93\ \text{m}^3/\text{s}$
>
> **Step 3, velocity and Froude number.**
> $V = Q/A = 10.93/6.48 = 1.687\ \text{m/s}$
> $Fr = V/\sqrt{gD_h} = 1.687/\sqrt{9.81(0.8308)} = 0.591$
>
> > [!success] Answer
> > $Q = 10.9\ \text{m}^3/\text{s}$, $V = 1.69\ \text{m/s}$, $Fr = 0.59$ (subcritical).

> [!example] Worked Example 4. A circular concrete pipe running full and half full
> **Problem.** A 1.2 m concrete pipe, $n=0.013$, slope 0.002. Find $Q$ and $V$ when it flows full, and $Q$ when it flows half full.
>
> **Basis.** Full: $A=\pi D^2/4$, $R=D/4$. Half full: same $R$ (area and perimeter both halve), half the area.
>
> $A_{full} = \pi(1.2)^2/4 = 1.131\ \text{m}^2$, $R = 0.30\ \text{m}$
> $Q_{full} = \dfrac{1}{0.013}(1.131)(0.30)^{2/3}(0.002)^{1/2} = \dfrac{1}{0.013}(1.131)(0.4481)(0.04472) = 1.744\ \text{m}^3/\text{s}$
> $V_{full} = 1.744/1.131 = 1.542\ \text{m/s}$
> $Q_{half} = 0.5\,Q_{full} = 0.872\ \text{m}^3/\text{s}$, with the same velocity 1.542 m/s.
>
> > [!success] Answer
> > Full: 1.74 m$^3$/s at 1.54 m/s. Half full: 0.872 m$^3$/s at 1.54 m/s.

> [!example] Worked Example 5. Discharge with a Chezy coefficient
> **Problem.** A rectangular channel 4.0 m wide carries water 1.5 m deep on a slope of 0.0004 with $C = 55\ \text{m}^{1/2}/\text{s}$. Find $Q$, the equivalent Manning $n$, and the Darcy friction factor.
>
> $A = 4(1.5) = 6.0\ \text{m}^2$, $P = 4+2(1.5) = 7.0\ \text{m}$, $R = 0.8571\ \text{m}$
> $V = C\sqrt{RS} = 55\sqrt{0.8571(0.0004)} = 55(0.018516) = 1.018\ \text{m/s}$
> $Q = AV = 6.0(1.018) = 6.11\ \text{m}^3/\text{s}$
> $n = R^{1/6}/C = 0.8571^{1/6}/55 = 0.9746/55 = 0.0177$
> $f = 8g/C^2 = 8(9.81)/55^2 = 0.0259$
>
> > [!success] Answer
> > $Q = 6.11\ \text{m}^3/\text{s}$, $n = 0.0177$, $f = 0.0259$.

> [!example] Worked Example 6. Slope required for a given discharge
> **Problem.** A rectangular concrete flume ($n=0.013$) is 2.5 m wide and must carry 5.0 m$^3$/s at a depth of 1.0 m. Find the bed slope.
>
> $A = 2.5\ \text{m}^2$, $P = 4.5\ \text{m}$, $R = 0.5556\ \text{m}$, $V = 5.0/2.5 = 2.0\ \text{m/s}$
> $S = \left(\dfrac{nV}{R^{2/3}}\right)^2 = \left(\dfrac{0.013(2.0)}{0.6758}\right)^2 = (0.03847)^2 = 0.00148$
>
> > [!success] Answer
> > $S = 0.00148$, a fall of about 1.48 m per km.

> [!example] Worked Example 7. Normal depth in a circular pipe from the partial-flow ratios
> **Problem.** A 0.90 m pipe ($n=0.012$, $S=0.003$) must carry 0.45 m$^3$/s. Find the normal depth.
>
> **Step 1, full-pipe capacity.** $A=0.6362\ \text{m}^2$, $R=0.225\ \text{m}$:
> $Q_{full} = \dfrac{1}{0.012}(0.6362)(0.225)^{2/3}(0.003)^{1/2} = 1.074\ \text{m}^3/\text{s}$
>
> **Step 2, ratio.** $Q/Q_{full} = 0.45/1.074 = 0.419$.
>
> **Step 3, chart or table (Section 3.3).** $Q/Q_{full}=0.419$ corresponds to $y/D \approx 0.45$. Solving the Manning relation exactly gives $y/D = 0.4515$.
>
> $y_n = 0.4515(0.90) = 0.406\ \text{m}$
>
> > [!success] Answer
> > Normal depth 0.41 m ($y/D = 0.45$). The pipe is slightly less than half full and runs at about 42 % of its full capacity.

> [!note] Normal depth by trial
> For a trapezoid or any shape other than a circle, compute $nQ/\sqrt{S}$, then guess $y$, evaluate $AR^{2/3}$, and adjust until the two agree. Two or three trials are enough on a calculator. For a wide rectangle ($b\gg y$), $R\approx y$ and $y_n \approx \left(\dfrac{nq}{\sqrt{S}}\right)^{3/5}$ with $q=Q/b$.

---

## 3. Best hydraulic sections

For a given slope, roughness and **area**, the discharge from $Q=\frac{1}{n}AR^{2/3}S^{1/2}$ is greatest when $R=A/P$ is greatest, that is when the wetted perimeter is least. The section that does this is the **best hydraulic section** (also called the most efficient or economical section). It gives the least excavation and lining for a given discharge, but it is not always the cheapest to build, because it is deep and narrow.

> [!tip] Quick fact
> For every best section, the hydraulic radius is **half the depth**: $R = y/2$. The best section is also the one with the least perimeter for its area, so the semicircle is the best of all shapes.

![[3.7-02-best-hydraulic-sections.png|640]]
*Three best sections drawn for the same area (12 m$^2$). Hibbeler, open-channel chapter.*

### 3.1 The shapes

| Section | Optimum | $R$ | $A$ | $P$ |
|---|---|---|---|---|
| Rectangle | $b = 2y$ (half a square) | $y/2$ | $2y^2$ | $4y$ |
| Trapezoid, any given slope $m$ | $b = 2y\left(\sqrt{1+m^2}-m\right)$ | $y/2$ | $y^2(2\sqrt{1+m^2}-m)$ | $2y(2\sqrt{1+m^2}-m)$ |
| Trapezoid, best slope | $m = 1/\sqrt3$ (banks at 60 deg), $b = 2y/\sqrt3$: half a regular hexagon | $y/2$ | $\sqrt3\,y^2$ | $2\sqrt3\,y$ |
| Triangle | banks at 45 deg ($m=1$), the section is a right-angled vee | $y/(2\sqrt2)$ | $y^2$ | $2\sqrt2\,y$ |
| Semicircle | depth equals radius | $r/2 = y/2$ | $\pi r^2/2$ | $\pi r$ |

For a rectangle $b = 2y$ follows from minimizing $P=A/y+2y$: $dP/dy=0$ gives $A=2y^2$. The same method applied to $P = A/y - my + 2y\sqrt{1+m^2}$ gives the trapezoid result.

For the same area (12 m$^2$) the perimeters are: rectangle 9.80 m ($R=1.225$ m), right-angled triangle 9.80 m ($R=1.225$ m), half-hexagon 9.12 m ($R=1.316$ m), semicircle 8.68 m ($R=1.382$ m). The best rectangle and the best 90-degree vee need the same lining; the half-hexagon uses 7 % less.

> [!example] Worked Example 8. Best rectangular section
> **Problem.** A rectangular concrete flume ($n=0.014$, $S=0.0008$) must carry 6.0 m$^3$/s. Design the best section.
>
> **Basis.** $b=2y$, $A=2y^2$, $R=y/2$.
>
> $Q = \dfrac{1}{n}(2y^2)\left(\dfrac{y}{2}\right)^{2/3}S^{1/2} = \dfrac{2}{n\,2^{2/3}}S^{1/2}\,y^{8/3}$
> $y^{8/3} = \dfrac{Qn\,2^{2/3}}{2\sqrt{S}} = \dfrac{6.0(0.014)(1.5874)}{2(0.028284)} = 2.357$
> $y = 2.357^{3/8} = 1.379\ \text{m}$, $b = 2.759\ \text{m}$
>
> **Check.** $A = 3.805\ \text{m}^2$, $R = 0.690\ \text{m}$, $V = 6.0/3.805 = 1.577\ \text{m/s}$, and $\frac{1}{0.014}(3.805)(0.690)^{2/3}(0.028284)=6.00$ m$^3$/s.
>
> > [!success] Answer
> > Depth 1.38 m, width 2.76 m, velocity 1.58 m/s.

> [!example] Worked Example 9. Best trapezoidal section (60-degree banks)
> **Problem.** Same discharge, slope and roughness as Example 8, with the best trapezoid.
>
> **Basis.** $m=1/\sqrt3$, $b=2y/\sqrt3$, $A=\sqrt3\,y^2$, $R=y/2$.
>
> $Q=\dfrac{1}{n}\sqrt3\,y^2\left(\dfrac{y}{2}\right)^{2/3}S^{1/2}$, solved for $y$: $y = 1.456\ \text{m}$.
> $b = 2(1.456)/\sqrt3 = 1.681\ \text{m}$, $T = b+2my = 3.362\ \text{m}$
> $A = 3.670\ \text{m}^2$, $P = 5.043\ \text{m}$, $R = 0.728\ \text{m}$, $V = 1.635\ \text{m/s}$
>
> > [!success] Answer
> > Depth 1.46 m, bottom width 1.68 m, 60-degree banks, $V=1.63$ m/s. The trapezoid needs 4 % less area than the rectangle (3.67 against 3.80 m$^2$) for the same $Q$.

> [!example] Worked Example 10. Best trapezoid when the bank slope is fixed
> **Problem.** The banks must be 1.5 horizontal to 1 vertical (soil limit) and the depth is 1.8 m. Find the best bottom width and hydraulic radius.
>
> $b = 2y\left(\sqrt{1+m^2}-m\right) = 2(1.8)\left(\sqrt{3.25}-1.5\right) = 3.6(0.3028) = 1.090\ \text{m}$
> $A = (1.090+1.5(1.8))(1.8) = 6.822\ \text{m}^2$, $P = 1.090+2(1.8)(1.8028) = 7.580\ \text{m}$
> $R = 6.822/7.580 = 0.900\ \text{m} = y/2$ (the check that the section is the best one).
>
> > [!success] Answer
> > $b = 1.09\ \text{m}$, $R = 0.90\ \text{m}$.

### 3.2 Maximum discharge in a closed conduit

A channel that is closed on top (a circular culvert or sewer) behaves differently when it runs nearly full. As the liquid approaches the crown the wetted perimeter grows quickly while the area barely increases, so $R$ falls. With constant $n$ and $S$:

- The **maximum velocity** occurs at $y = 0.81D$, where $V = 1.14\,V_{full}$.
- The **maximum discharge** occurs at $y = 0.938D$, where $Q = 1.076\,Q_{full}$.
- At half depth, $V = V_{full}$ and $Q = 0.5\,Q_{full}$.

![[3.7-03-circular-pipe-partial-flow.png|520]]
*Manning discharge and velocity ratios for a circular pipe against relative depth. Computed from the Manning equation with constant $n$.*

### 3.3 Partial-flow ratios for a circular pipe

| $y/D$ | $A/A_{full}$ | $R/R_{full}$ | $Q/Q_{full}$ | $V/V_{full}$ |
|---|---|---|---|---|
| 0.2 | 0.142 | 0.482 | 0.088 | 0.615 |
| 0.3 | 0.252 | 0.684 | 0.196 | 0.776 |
| **0.5** | **0.500** | **1.000** | **0.500** | **1.000** |
| 0.7 | 0.748 | 1.185 | 0.837 | 1.120 |
| 0.8 | 0.858 | 1.217 | 0.977 | 1.140 |
| 0.9 | 0.948 | 1.192 | 1.066 | 1.124 |
| 0.938 | 0.974 | 1.160 | 1.076 | 1.104 |

> [!note] What the board tests
> Questions about a partly full pipe usually give the depth ratio and ask for $A$, $P$ or $R$ (use the circle formulas of Section 1), or ask for the full-pipe $Q$ and then a fraction of it. The 0.938 and 0.81 depth ratios appear as "at what depth is the discharge a maximum". The half-full pipe has the same $R$, $V$ and $f$ as the full pipe, which is a standard shortcut.

---

## 4. Specific energy, critical depth and the Froude number

### 4.1 Specific energy

The **specific energy** $E$ is the energy per unit weight of liquid measured from the channel bed. It is the Bernoulli head with the elevation datum placed at the bed:

$$E = y + \frac{V^2}{2g} = y + \frac{Q^2}{2gA^2}$$

For a rectangular channel of width $b$, with discharge per unit width $q = Q/b$:

$$E = y + \frac{q^2}{2gy^2}$$

For a fixed $q$ this is a cubic in $y$. It has **two positive roots** (the alternate depths) for any $E$ above a minimum, one subcritical (large depth, small velocity) and one supercritical (small depth, large velocity).

![[3.7-04-specific-energy-curve.png|640]]
*Left: specific-energy curve for $q=3$ m$^2$/s with the two alternate depths for $E=2.48$ m. Right: for a fixed $E$ the discharge is greatest at $y_c=\tfrac{2}{3}E$. Hibbeler, open-channel chapter.*

### 4.2 Critical depth

Setting $dE/dy=0$ gives the **critical depth**, at which $E$ is a minimum for the given discharge. For a rectangular channel:

$$y_c = \left(\frac{q^2}{g}\right)^{1/3}, \qquad V_c = \sqrt{g\,y_c}, \qquad E_{min} = \frac{3}{2}y_c$$

For any shape the critical condition is

$$\frac{Q^2 T}{g A^3} = 1 \quad\Longleftrightarrow\quad Fr = \frac{V}{\sqrt{gA/T}} = 1$$

For a triangle with side slope $m$: $y_c = \left(\dfrac{2Q^2}{g\,m^2}\right)^{1/5}$ and $E_c=\dfrac{5}{4}y_c$. For other shapes solve $Q^2T/(gA^3)=1$ by trial.

> [!info] Froude number
> The **Froude number** of an open-channel flow is the ratio of the flow velocity to the speed of a small surface wave, $Fr = V/\sqrt{gD_h}$, where $D_h=A/T$ is the hydraulic depth. A small disturbance travels at $c = \sqrt{gy}$ relative to the water in a shallow rectangular channel.
>
> - $Fr<1$: **subcritical** (tranquil) flow. Waves travel upstream; the downstream conditions control the depth.
> - $Fr=1$: **critical** flow. Waves are stationary.
> - $Fr>1$: **supercritical** (rapid) flow. Waves cannot travel upstream; the upstream conditions control the depth.
>
> *(Hibbeler, open-channel chapter; Cengel and Cimbala, Ch. 13; Froude similitude in [[Dimensional Analysis and Similitude]])*

> [!tip] Quick fact
> At critical depth in a rectangular channel the velocity head is **half the depth**: $V_c^2/2g = y_c/2$. So $E_c = y_c + y_c/2 = 1.5\,y_c$, equivalently $y_c = \tfrac{2}{3}E_c$. For a given $E$ the discharge is the largest possible when the depth is critical.

> [!example] Worked Example 11. Regime, critical depth and alternate depth
> **Problem.** A rectangular channel 5.0 m wide carries 15 m$^3$/s at a depth of 2.4 m. Find $E$, $Fr$, $y_c$, and the alternate depth.
>
> **Step 1, flow state.** $q = 15/5 = 3.0\ \text{m}^2/\text{s}$, $V = 3.0/2.4 = 1.25\ \text{m/s}$
> $E = 2.4 + 1.25^2/(2\times9.81) = 2.4 + 0.0796 = 2.480\ \text{m}$
> $Fr = 1.25/\sqrt{9.81(2.4)} = 0.258$, subcritical
>
> **Step 2, critical state.** $y_c = (3.0^2/9.81)^{1/3} = 0.9717\ \text{m}$, $V_c = 3.087\ \text{m/s}$, $E_{min} = 1.458\ \text{m}$.
>
> **Step 3, alternate depth.** Solve $y + \dfrac{9.0}{2(9.81)y^2} = 2.480$ for the root below $y_c$: $y = 0.479\ \text{m}$, with $V = 3.0/0.479 = 6.27\ \text{m/s}$ and $Fr=2.89$.
>
> > [!success] Answer
> > $E = 2.48$ m, $Fr = 0.26$ (subcritical), $y_c = 0.972$ m, $E_{min}=1.46$ m, alternate depth 0.479 m (supercritical).

> [!example] Worked Example 12. Critical depth in a triangular channel
> **Problem.** A triangular channel with side slopes 2 horizontal to 1 vertical carries 3.2 m$^3$/s at critical flow. Find $y_c$, $V_c$ and $E_c$.
>
> $y_c = \left(\dfrac{2(3.2)^2}{9.81(2)^2}\right)^{1/5} = (0.5219)^{1/5} = 0.878\ \text{m}$
> $A = 2(0.878)^2 = 1.542\ \text{m}^2$, $T = 2(2)(0.878) = 3.512\ \text{m}$, $V_c = 3.2/1.542 = 2.075\ \text{m/s}$
> Check: $Q^2T/(gA^3) = 10.24(3.512)/(9.81 \times 3.667) = 1.00$.
> $E_c = 1.25(0.878) = 1.098\ \text{m}$
>
> > [!success] Answer
> > $y_c=0.878$ m, $V_c = 2.08$ m/s, $E_c = 1.10$ m.

> [!example] Worked Example 13. Critical depth in a trapezoidal channel by trial
> **Problem.** A trapezoidal channel has $b=4.0$ m, side slope 1.5:1, and carries 20 m$^3$/s. Find the critical depth.
>
> Solve $f(y) = \dfrac{Q^2T}{gA^3}-1 = 0$ with $A=(4+1.5y)y$ and $T=4+3y$:
>
> | $y$ (m) | $A$ (m$^2$) | $T$ (m) | $Q^2T/(gA^3)$ |
> |---|---|---|---|
> | 1.00 | 5.50 | 7.00 | 1.71 |
> | 1.20 | 6.96 | 7.60 | 0.92 |
> | **1.171** | 6.741 | 7.513 | 1.00 |
>
> At $y_c=1.171$ m: $V_c = 20/6.741 = 2.967\ \text{m/s}$, $D_h=0.897$ m, $E_c = 1.171 + 2.967^2/(2g)=1.620\ \text{m}$.
>
> > [!success] Answer
> > $y_c = 1.17\ \text{m}$, $V_c = 2.97\ \text{m/s}$, $E_c=1.62\ \text{m}$.

### 4.3 Flow over a hump or into a contraction

A raised bed (a hump, sill or step of height $\Delta z$) removes energy available above the bed: $E_2 = E_1-\Delta z$, if friction is neglected. On the specific-energy diagram the state moves left along the same $q$ curve.

- **Subcritical approach:** the depth **falls** over the hump (the surface drops, the water speeds up). The minimum possible $E_2$ is $E_c$, so the hump cannot exceed $\Delta z_{max}=E_1-E_c$ without **choking**: the upstream depth then rises.
- **Supercritical approach:** the depth **rises** over the hump.

A side contraction works the same way on $q=Q/b$: narrowing raises $q$ and raises $y_c$. Both cases are solved with the same equation $E_1 = E_2 + \Delta z$.

![[3.7-05-flow-over-a-hump.png|560]]
*Subcritical flow over a 0.30 m hump. The depth falls from 2.00 m to 1.645 m, and the water surface drops by only 0.055 m. Hibbeler, open-channel chapter.*

> [!example] Worked Example 14. Depth over a hump
> **Problem.** Water flows at $q = 3.0$ m$^2$/s with $y_1=2.0$ m. A smooth hump 0.30 m high is built across the channel. Find the depth over the crest and the greatest hump that will not choke the flow.
>
> **Step 1, upstream.** $V_1 = 1.50\ \text{m/s}$, $Fr_1=0.339$, subcritical.
> $E_1 = 2.0 + 1.5^2/(2g) = 2.115\ \text{m}$. $y_c = 0.972\ \text{m}$, $E_c=1.458\ \text{m}$.
>
> **Step 2, over the crest.** $E_2 = 2.115 - 0.30 = 1.815\ \text{m}$. It exceeds $E_c$, so the flow is not choked. Solve $y_2 + \dfrac{9.0}{2(9.81)y_2^2} = 1.815$ for the subcritical root: $y_2 = 1.645\ \text{m}$ ($V_2 = 1.82$ m/s).
>
> **Step 3, choking limit.** $\Delta z_{max} = E_1 - E_c = 2.115 - 1.458 = 0.657\ \text{m}$.
>
> > [!success] Answer
> > $y_2 = 1.645$ m over the crest (surface elevation drops 0.055 m); the hump can be at most 0.657 m high before it controls the flow.

### 4.4 Critical slope and gradually varied flow

The **critical slope** $S_c$ is the bed slope at which uniform flow occurs at the critical depth. It comes from Manning with the critical state:

$$S_c = \left(\frac{n\,V_c}{R_c^{2/3}}\right)^2$$

If the actual slope $S<S_c$ the slope is **mild** and uniform flow is subcritical ($y_n>y_c$); if $S>S_c$ it is **steep** and uniform flow is supercritical ($y_n<y_c$). A flow that is not at its normal depth changes depth gradually along the channel (gradually varied flow); the classification of those surface profiles is not computed in board problems.

> [!example] Worked Example 15. Critical slope
> **Problem.** A rectangular channel 6.0 m wide, $n=0.014$, carries 18 m$^3$/s. Find the critical depth and the critical slope.
>
> $q = 3.0\ \text{m}^2/\text{s}$, $y_c = 0.9717\ \text{m}$, $V_c=3.087\ \text{m/s}$
> $A = 5.830\ \text{m}^2$, $P = 7.943\ \text{m}$, $R_c = 0.7340\ \text{m}$
> $S_c = \left(\dfrac{0.014(3.087)}{0.7340^{2/3}}\right)^2 = \left(\dfrac{0.04322}{0.8135}\right)^2 = 0.00282$
>
> > [!success] Answer
> > $y_c = 0.972$ m, $S_c = 0.00282$ (0.28 %). A bed flatter than this is mild.

---

## 5. The hydraulic jump

A supercritical stream (fast and shallow) cannot become subcritical gradually: it does so through a **hydraulic jump**, an abrupt rise in depth with a violent, turbulent roller. The jump is a rapidly varied flow with large energy loss, so the energy equation cannot be used across it. **Momentum** is conserved instead, because the forces on the control volume are the two hydrostatic forces and the bed friction over the short length is negligible.

![[3.7-06-hydraulic-jump.png|640]]
*A jump downstream of a sluice gate. The energy line drops by $\Delta E$ across the roller. Hibbeler, open-channel chapter; Cengel and Cimbala, Ch. 13.*

### 5.1 Conjugate depths

For a rectangular channel the momentum balance per unit width is

$$\frac{y_1^2}{2} + \frac{q^2}{g\,y_1} = \frac{y_2^2}{2} + \frac{q^2}{g\,y_2}$$

whose solution (the **Belanger equation**) is

$$\frac{y_2}{y_1} = \frac{1}{2}\left(\sqrt{1+8Fr_1^2}-1\right), \qquad Fr_1 = \frac{V_1}{\sqrt{g y_1}}$$

The pair $y_1,y_2$ are the **conjugate** (sequent) depths. The same relation works in reverse, giving $y_1$ from $y_2$ and $Fr_2$, and $Fr_1$ from the depth ratio: $Fr_1^2 = \tfrac{1}{2}\dfrac{y_2}{y_1}\left(\dfrac{y_2}{y_1}+1\right)$.

### 5.2 Energy loss and power

The energy loss is the difference of the specific energies, which simplifies to

$$\Delta E = E_1 - E_2 = \frac{(y_2-y_1)^3}{4\,y_1 y_2}$$

and the power dissipated is $P = \gamma Q\,\Delta E$ (kW when $\gamma$ is in kN/m$^3$ and $Q$ in m$^3$/s). The roller length is about $L_j \approx 6\,y_2$.

| $Fr_1$ | Jump form | $y_2/y_1$ | $\Delta E/E_1$ |
|---|---|---|---|
| 1 to 1.7 | undular (waves, no roller) | up to 2.0 | under 5 % |
| 1.7 to 2.5 | weak | 2.0 to 3.1 | 5 to 18 % |
| 2.5 to 4.5 | oscillating, unstable | 3.1 to 5.9 | 18 to 45 % |
| 4.5 to 9 | steady, well balanced | 5.9 to 12 | 45 to 70 % |
| above 9 | strong, rough | above 12 | above 70 % |

*The ratios are computed from the Belanger equation; the names and limits are the usual textbook classification.*

> [!tip] Quick fact
> A hydraulic jump is used to **dissipate energy** downstream of spillways, sluice gates and chutes (in a stilling basin), and to mix chemicals or aerate water. It occurs only from supercritical to subcritical flow, never the reverse. The jump needs $Fr_1>1$; the flow after it has $Fr_2<1$.

> [!example] Worked Example 16. Jump below a sluice gate
> **Problem.** The water behind a sluice gate is 3.0 m deep. The jet leaving the gate has depth $y_1 = 0.40$ m. Find $q$, the conjugate depth, the energy loss and the power dissipated per metre width.
>
> **Basis.** Energy conservation from the reservoir (negligible approach velocity) to the contracted jet: $3.0 = y_1 + V_1^2/2g$.
>
> **Step 1, jet.** $V_1 = \sqrt{2(9.81)(3.0-0.40)} = 7.142\ \text{m/s}$, $q = V_1y_1 = 2.857\ \text{m}^2/\text{s}$
> $Fr_1 = 7.142/\sqrt{9.81(0.40)} = 3.606$
>
> **Step 2, conjugate depth.**
> $y_2 = \dfrac{0.40}{2}\left(\sqrt{1+8(3.606)^2}-1\right) = 0.20(10.247-1) = 1.849\ \text{m}$ ($y_2/y_1 = 4.62$)
> $V_2 = q/y_2 = 2.857/1.849 = 1.545\ \text{m/s}$, $Fr_2 = 0.363$ (subcritical, as it must be)
>
> **Step 3, energy loss.**
> $E_1 = 0.40 + 7.142^2/(2g) = 3.000\ \text{m}$, $E_2 = 1.849 + 1.545^2/(2g) = 1.971\ \text{m}$
> $\Delta E = 1.029\ \text{m}$; check $\dfrac{(1.849-0.40)^3}{4(0.40)(1.849)} = 1.029\ \text{m}$ (34 % of $E_1$ is lost)
>
> **Step 4, power and length.** Per metre of width $P = 9.81(2.857)(1.029) = 28.8\ \text{kW}$. Jump length $L_j\approx 6(1.849) = 11.1\ \text{m}$. For a gate 8 m wide, $Q = 22.9\ \text{m}^3/\text{s}$ and $P = 231\ \text{kW}$.
>
> > [!success] Answer
> > $y_2 = 1.85$ m, $\Delta E = 1.03$ m, 28.8 kW per metre width, jump length about 11 m.

> [!example] Worked Example 17. Discharge from a measured jump
> **Problem.** A jump forms with an upstream depth of 0.25 m and a downstream depth of 1.80 m in a rectangular channel. Find the discharge per metre width and the head lost.
>
> $\dfrac{y_2}{y_1} = 7.2$, so $Fr_1^2 = \tfrac{1}{2}(7.2)(8.2) = 29.52$ and $Fr_1 = 5.433$ (a steady jump)
> $V_1 = 5.433\sqrt{9.81(0.25)} = 8.509\ \text{m/s}$, $q = 8.509(0.25) = 2.127\ \text{m}^2/\text{s}$
> $\Delta E = \dfrac{(1.80-0.25)^3}{4(0.25)(1.80)} = \dfrac{3.724}{1.80} = 2.069\ \text{m}$
>
> > [!success] Answer
> > $q = 2.13\ \text{m}^2/\text{s}$, head lost 2.07 m.

> [!note] Which depth is which
> A jump problem usually gives one depth and the discharge or velocity. Always compute $Fr_1$ from the **supercritical** side first. If the given depth is the downstream one, use $Fr_1^2=\tfrac{1}{2}r(r+1)$ with $r=y_2/y_1$, or $y_1=\tfrac{y_2}{2}\left(\sqrt{1+8Fr_2^2}-1\right)$ with $Fr_2$ on the subcritical side.

---

## 6. Flow measurement: classification and the common equation

A flowmeter turns a flow into a signal that can be read. The board classifies them as follows.

| Group | Devices | Principle |
|---|---|---|
| **Obstruction (differential-pressure) meters** | venturi meter, flow nozzle, orifice plate | a restriction raises the velocity and lowers the pressure; the pressure difference gives the flow (Bernoulli plus continuity) |
| **Velocity probes** | pitot tube, pitot-static tube | the stagnation pressure minus the static pressure gives the local velocity |
| **Variable-area meters** | rotameter | a float rises until the annulus area passes the flow at a fixed pressure drop |
| **Open-channel meters** | weirs, notches, flumes | the head over a control gives the discharge |
| **Tank discharge** | orifices, mouthpieces | head in the tank gives the efflux velocity (Torricelli) |
| **Positive displacement** | oval-gear, nutating-disc, piston meters | fixed volumes are counted; they measure volume directly and do not use a pressure difference |
| **Others** | turbine, electromagnetic, ultrasonic, vortex-shedding, Coriolis, hot-wire | rotation rate, induced voltage, transit time, shedding frequency, inertial force, heat loss |

> [!tip] Quick fact
> Venturi meters, pitot-static gauges, orifice meters, flow nozzles and differential manometers **all depend on the relationship between flow velocity and pressure**. Positive-displacement, turbine and electromagnetic meters work on other principles. A pitot tube measures **velocity**; a venturi meter measures **discharge**; an orifice in a tank measures **discharge from a vessel**. Of the obstruction meters the **venturi** is the most accurate and has the lowest permanent loss; the orifice plate is the cheapest and has the largest loss. *(PIPE Reviewer Day 5, slides 52-57; Hibbeler, Bernoulli-equation chapter)*

### 6.1 One equation for every obstruction meter

Apply Bernoulli between an upstream station 1 (area $A_1$) and the restriction 2 (area $A_2$), with continuity $V_1A_1 = V_2A_2$ and equal elevation. The ideal result is

$$V_2 = \frac{1}{\sqrt{1-\beta^4}}\sqrt{\frac{2(p_1-p_2)}{\rho}}, \qquad \beta = \frac{d_2}{D_1}, \qquad \beta^4 = \left(\frac{A_2}{A_1}\right)^2$$

and the real discharge is smaller by the **discharge coefficient** $C_d$, which absorbs friction and the shape of the stream (the contraction of the jet for an orifice):

$$Q = C_d\,A_2\sqrt{\frac{2\,\Delta p}{\rho\,(1-\beta^4)}} = C_d\,E\,A_2\sqrt{\frac{2\,\Delta p}{\rho}}, \qquad E = \frac{1}{\sqrt{1-\beta^4}}$$

> [!info] Discharge coefficient and approach factor
> The **coefficient of discharge** is the ratio of actual to theoretical discharge, $C_d = Q_{actual}/Q_{theoretical}$, always below 1. The factor $E=1/\sqrt{1-\beta^4}$ is the **velocity-of-approach factor**: it corrects for the fact that the approach velocity $V_1$ is not zero. For $\beta\le0.5$, $E<1.033$ (3 %). A "perfect" venturi has $C_d=1$. *(PIPE Reviewer Day 5, slides 54-57)*

The same logic applies to a discharge that needs the pressure difference from a manometer. With a manometer liquid of density $\rho_m$ and reading $h$, for a pipe fluid of density $\rho$ the piezometric pressure difference is

$$\Delta p = (p_1 + \gamma z_1) - (p_2 + \gamma z_2) = (\rho_m - \rho)\,g\,h$$

independent of the tilt of the meter. **The manometer reading gives the change in $p+\gamma z$, not the change in $p$**, so for an inclined or vertical meter the elevation difference does not have to be added separately.

---

## 7. Pitot and pitot-static tubes

A **pitot tube** is a small open tube facing the flow. The liquid is brought to rest at the tube mouth (a **stagnation point**), where Bernoulli's equation gives

$$p_0 = p + \tfrac{1}{2}\rho V^2$$

The first term is the static pressure, the second the **dynamic (velocity) pressure**. A **pitot-static tube** combines the stagnation hole at the nose with a ring of static holes on the side, in concentric tubes, so that a single differential manometer reads the dynamic pressure directly.

![[3.7-07-pitot-static-tube.png|600]]
*A pitot-static tube in a pipe with a differential manometer. Hibbeler, Bernoulli-equation chapter; Cengel and Cimbala, Ch. 8 (flow measurement).*

$$V = \sqrt{\frac{2(p_0-p)}{\rho}}, \qquad p_0 - p = (\rho_m-\rho)\,g\,h \;\Rightarrow\; V = \sqrt{2gh\left(\frac{\rho_m}{\rho}-1\right)} = \sqrt{2gh\left(\frac{SG_m}{SG}-1\right)}$$

For a liquid-filled manometer with a gas flowing, $\rho_m\gg\rho$ and the "$-1$" is negligible, so $V=\sqrt{2gh\rho_m/\rho}$. For a liquid flowing through a mercury manometer, the "$-1$" matters (it is 8 % of 13.6 when the pipe fluid is water).

> [!tip] Quick fact
> A pitot tube measures **velocity**, at one point. A pitot tube open to the air above a stream rises by the **velocity head** $V^2/2g$ above the free surface. A pitot-static tube measures the **dynamic pressure**, $p_0-p = \rho V^2/2$. The pitot tube's accuracy depends on alignment with the flow (within about 15 degrees), and a calibration factor $C_p\approx 0.98$ to 1.00 may be applied. *(Hibbeler, Bernoulli-equation chapter)*

> [!example] Worked Example 18. Air velocity in a duct
> **Problem.** A pitot-static tube in an air duct ($\rho = 1.2\ \text{kg/m}^3$) is connected to a water manometer reading 15 mm. Find the air velocity.
>
> **Basis.** Water is far denser than air, so the dynamic pressure is $\rho_w g h$.
>
> $\Delta p = 1000(9.81)(0.015) = 147.2\ \text{Pa}$
> $V = \sqrt{2(147.2)/1.2} = 15.66\ \text{m/s}$
>
> > [!success] Answer
> > $V = 15.7\ \text{m/s}$.

> [!example] Worked Example 19. Water velocity with a mercury manometer
> **Problem.** In a water pipe the pitot-static tube is connected to a mercury differential manometer with a reading of 100 mm. Find the velocity.
>
> $V = \sqrt{2(9.81)(0.100)(13.6-1)} = \sqrt{24.72} = 4.972\ \text{m/s}$ ($\Delta p = 12.36$ kPa).
> Omitting the "$-1$" gives 5.166 m/s, 3.9 % too high.
>
> With a calibration factor $C_p=0.98$: $V = 0.98(4.972) = 4.873\ \text{m/s}$.
>
> > [!success] Answer
> > $V = 4.97\ \text{m/s}$ (4.87 m/s with $C_p = 0.98$).

> [!example] Worked Example 20. Pitot-static gauge in US units
> **Problem.** Water ($62.4\ \text{lbm/ft}^3$) flows in a pipe. A pitot-static gauge registers 4.0 inches of mercury ($848.6\ \text{lbm/ft}^3$). Find the velocity.
>
> **Basis.** $g = 32.2\ \text{ft/s}^2$ and $\rho_m/\rho = 848.6/62.4 = 13.60$. The units balance when the mass density ratio is used, because $g$ cancels with $g_c$ in the ratio of two densities.
>
> $h = 4.0/12 = 0.3333\ \text{ft}$
> $V = \sqrt{2(32.2)(0.3333)(13.60-1)} = \sqrt{270.5} = 16.45\ \text{ft/s}$
> Without the "$-1$": 17.09 ft/s.
>
> > [!success] Answer
> > $V = 16.4\ \text{ft/s}$.

> [!warning] Trap
> Printed keys for the pitot-static problem in inches of mercury differ by whether they subtract 1 from the density ratio, by the $g$ used, and by rounding. The physically correct form for a liquid pipe fluid includes the $-1$ (the pipe fluid also sits in the manometer legs). Do the problem the correct way and choose the nearest option.[^pitot-keys]

> [!example] Worked Example 21. Stagnation pressure and stream velocity
> **Problem.** Oil ($\rho = 880\ \text{kg/m}^3$) flows at 3.5 m/s where the static pressure is 120 kPa. Find the stagnation pressure at a pitot tube facing the flow. What height does the same pitot tube rise above the surface in an open stream flowing at 1.8 m/s?
>
> $p_0 = 120{,}000 + \tfrac{1}{2}(880)(3.5)^2 = 120{,}000 + 5390 = 125{,}390\ \text{Pa}$
> Stream: $h = V^2/2g = 1.8^2/(2\times9.81) = 0.165\ \text{m}$ above the free surface.
>
> > [!success] Answer
> > $p_0 = 125.4\ \text{kPa}$; rise = 0.165 m (16.5 cm).

### 7.1 Compressible flow

For a gas the incompressible formula **underestimates** the dynamic pressure as the Mach number grows. For isentropic stagnation:

$$\frac{p_0}{p} = \left(1+\frac{k-1}{2}M^2\right)^{k/(k-1)} \approx 1 + \frac{k M^2}{2}\left(1+\frac{M^2}{4}+\cdots\right)$$

so $p_0 - p = \tfrac{1}{2}\rho V^2\left(1+\dfrac{M^2}{4}+\dots\right)$. The incompressible formula is used below $M\approx 0.3$, where the correction is about 2 %.

> [!example] Worked Example 22. Size of the compressibility error
> **Problem.** Air at 300 K and 101.325 kPa flows at 100 m/s. Find the Mach number and the error of the incompressible dynamic-pressure formula.
>
> $a = \sqrt{kRT} = \sqrt{1.4(287)(300)} = 347.2\ \text{m/s}$, $M = 100/347.2 = 0.288$
> $\dfrac{p_0}{p} = (1+0.2(0.288)^2)^{3.5} = 1.0593$, so $p_0-p = 6007\ \text{Pa}$
> Incompressible: $\tfrac{1}{2}\rho V^2 = \tfrac{1}{2}(1.177)(100)^2 = 5884\ \text{Pa}$, where $\rho = 101{,}325/(287\times300)=1.177$ kg/m$^3$.
> Ratio $= 1.0209 \approx 1+M^2/4 = 1.0207$.
>
> > [!success] Answer
> > $M = 0.29$; the incompressible formula is 2 % low in dynamic pressure, which gives a velocity error of about 1 %. Compressibility is safely neglected below $M=0.3$.

---

## 8. Orifices in tanks: Cc, Cv and Cd

An **orifice** is a small opening with a closed perimeter and regular form through which the liquid leaves a tank under a head. It is described as **sharp-edged** when the liquid touches only the edge, and **submerged** when it discharges under the liquid surface of a second tank. An orifice measures the discharge from a vessel; a **weir** is the corresponding open-top opening (a partly full flow, Section 12).

### 8.1 Torricelli and the coefficients

For a large tank and an orifice at depth $h$ below the free surface, Bernoulli from the surface (velocity $\approx 0$) to the jet (pressure atmospheric) gives **Torricelli's theorem**:

$$V_{th} = \sqrt{2gh}$$

The real stream is different from this ideal in two ways, which define two coefficients.

![[3.7-08-orifice-vena-contracta-jet.png|640]]
*Left: orifice, vena contracta and coefficients. Right: jet paths from three depths in the same tank. PIPE Reviewer Day 5, slides 54-57; Hibbeler, Bernoulli-equation chapter.*

> [!info] Coefficient of contraction, $C_c$
> The streamlines still converge after they pass the opening, so the jet narrows to a minimum section, the **vena contracta**, about half an orifice diameter from the wall. $C_c$ is the **ratio of the area of the jet at the vena contracta to the area of the orifice**: $C_c = a_c/a_0 = (d_c/d_0)^2$. Typical value for a sharp-edged circular orifice: 0.61 to 0.64. *(PIPE Reviewer Day 5, slides 54-57)*

> [!info] Coefficient of velocity, $C_v$
> Friction in the boundary layer at the edge slows the jet slightly. $C_v$ is the **ratio of the actual velocity at the vena contracta to the theoretical velocity** $\sqrt{2gh}$. It accounts for the small effect of friction and turbulence. Typical value: 0.97 to 0.99. *(PIPE Reviewer Day 5, slides 54-57)*

> [!info] Coefficient of discharge, $C_d$
> $C_d$ is the **ratio of actual to theoretical discharge**, and it is the product

$$C_d = C_c\,C_v, \qquad Q = C_d\,a_0\sqrt{2gh}$$

> Typical value: about 0.60 to 0.62 for a sharp-edged orifice, which is **less than** $C_v$ (a board "theory" question). *(PIPE Reviewer Day 5, slides 54-57)*

> [!info] Coefficient of resistance, $C_r$
> The **coefficient of resistance** is the ratio of the head lost in the orifice to the head producing the flow, $C_r = h_{lost}/h$, with $C_v = 1/\sqrt{1+C_r}$, so $h_{lost} = (1/C_v^2-1)h$.

| Opening | $C_c$ | $C_v$ | $C_d$ |
|---|---|---|---|
| Sharp-edged orifice | 0.61 to 0.64 | 0.97 to 0.99 | 0.60 to 0.62 |
| Short tube (length 2 to 3 $d$) | about 1 (running full) | about 0.82 | 0.80 to 0.82 |
| Borda (re-entrant) mouthpiece | 0.50 | about 1.0 | about 0.5 |
| Bell-mouth (well-rounded) | about 1.0 | 0.97 to 0.99 | 0.97 to 0.99 |

*(Typical textbook values; problems give the coefficients they want. Hibbeler, Bernoulli-equation chapter.)*

> [!tip] Quick fact
> Actual discharge $Q = C_d\,a_0\sqrt{2gh}$ uses the **orifice** area $a_0$ with $C_d = C_cC_v$; the same discharge can be written with the **jet** area, $Q = a_c\,V_c = (C_c a_0)(C_v\sqrt{2gh})$. When a problem gives $C_c$ and $C_v$ separately, multiply them; when it gives $C_d$ only, there is nothing to multiply. A jet diameter at the vena contracta is $d_c=\sqrt{C_c}\,d_0$.

### 8.2 Worked examples

> [!example] Worked Example 23. Discharge from a sharp-edged orifice
> **Problem.** A 40 mm sharp-edged circular orifice is in the vertical side of a large tank, 6.5 m below the water surface. $C_c = 0.63$, $C_v=0.97$. Find $C_d$, the actual discharge, the jet diameter and the jet velocity.
>
> $C_d = 0.63(0.97) = 0.6111$, $a_0 = \pi(0.040)^2/4 = 1.2566\times10^{-3}\ \text{m}^2$
> $V_{th} = \sqrt{2(9.81)(6.5)} = 11.293\ \text{m/s}$
> $Q = 0.6111(1.2566\times10^{-3})(11.293) = 8.672\times10^{-3}\ \text{m}^3/\text{s}$
> $d_c = 0.040\sqrt{0.63} = 31.75\ \text{mm}$, $V_c = 0.97(11.293) = 10.95\ \text{m/s}$
>
> > [!success] Answer
> > $Q = 8.67\ \text{L/s}$, $d_c = 31.7\ \text{mm}$, $V_c = 10.95\ \text{m/s}$.

> [!example] Worked Example 24. Actual flow from a tank in US units
> **Problem.** What is the actual volumetric flow through an orifice of area 0.5 ft$^2$ under an 8 ft head, with $C_c=0.61$ and $C_v = 0.98$? *(PIPE Reviewer Day 5, Example 18, slide 58)*
>
> $C_d = 0.61(0.98) = 0.5978$
> $Q = 0.5978(0.5)\sqrt{2(32.2)(8)} = 0.2989(22.70) = 6.78\ \text{ft}^3/\text{s}$
>
> > [!success] Answer
> > $Q = 6.78\ \text{ft}^3/\text{s}$ (the reviewer's key agrees; $g=32.174$ gives 6.782 and $g=32.2$ gives 6.784).

> [!example] Worked Example 25. $C_v$ from the jet trajectory
> **Problem.** A jet from a side orifice 2.0 m below the water surface of a large tank falls 1.0 m vertically while travelling 2.75 m horizontally. Find $C_v$ and the jet velocity.
>
> **Basis.** After leaving the orifice the jet is a projectile: $x = V_c t$, $y = \tfrac{1}{2}g t^2$. With $V_c=C_v\sqrt{2gh}$ this is $x = 2C_v\sqrt{y\,h}$.
>
> $C_v = \dfrac{x}{2\sqrt{y h}} = \dfrac{2.75}{2\sqrt{1.0(2.0)}} = 0.9723$
> $V_c = 0.9723\sqrt{2(9.81)(2.0)} = 6.09\ \text{m/s}$, fall time $t = \sqrt{2(1.0)/9.81} = 0.452\ \text{s}$
>
> > [!success] Answer
> > $C_v = 0.972$, $V_c = 6.09\ \text{m/s}$.

> [!note] Greatest range
> For a tank of depth $H$ with an orifice at depth $h$ (so $y = H-h$ above the floor), $x = 2C_v\sqrt{h(H-h)}$ is greatest at $h = H/2$, where $x_{max} = C_vH$. For $H=3.0$ m and $C_v=0.98$: $x_{max} = 2.94\ \text{m}$; an orifice 1.0 m down gives $2(0.98)\sqrt{1(2)} = 2.77\ \text{m}$.

> [!example] Worked Example 26. $C_d$ from a volumetric test
> **Problem.** A 30 mm orifice under a constant head of 3.1 m discharges 0.14 m$^3$ in 40 s. Find $C_d$ and, taking $C_v=0.98$, $C_c$.
>
> $Q = 0.14/40 = 3.50\times10^{-3}\ \text{m}^3/\text{s}$, $a_0 = 7.069\times10^{-4}\ \text{m}^2$
> $C_d = \dfrac{3.50\times10^{-3}}{7.069\times10^{-4}\sqrt{2(9.81)(3.1)}} = \dfrac{3.50\times10^{-3}}{5.513\times10^{-3}} = 0.635$
> $C_c = C_d/C_v = 0.635/0.98 = 0.648$
>
> > [!success] Answer
> > $C_d = 0.635$, $C_c = 0.648$.

> [!example] Worked Example 27. Orifice in a pressurized tank
> **Problem.** A closed tank contains water with air above it at 40 kPa gage. A 25 mm orifice ($C_d = 0.61$, $C_v=0.98$) is 3.0 m below the water surface. Find the discharge and jet velocity.
>
> **Basis.** The surface pressure adds an equivalent head: $H_e = h + p/\gamma = 3.0 + 40/9.81 = 7.077\ \text{m}$.
>
> $Q = 0.61\,\dfrac{\pi(0.025)^2}{4}\sqrt{2(9.81)(7.077)} = 0.61(4.909\times10^{-4})(11.784) = 3.53\times10^{-3}\ \text{m}^3/\text{s}$
> $V_c = 0.98(11.784) = 11.55\ \text{m/s}$
>
> > [!success] Answer
> > $Q = 3.53\ \text{L/s}$, $V_c = 11.5\ \text{m/s}$.

> [!example] Worked Example 28. Submerged orifice
> **Problem.** A 60 mm orifice ($C_d=0.62$) connects two tanks. The water is 4.2 m above its center on one side and 1.5 m on the other. Find the discharge.
>
> **Basis.** For a submerged orifice the head is the **difference** of the two surface levels, $\Delta h = 4.2-1.5 = 2.7\ \text{m}$.
>
> $Q = 0.62\,\dfrac{\pi(0.060)^2}{4}\sqrt{2(9.81)(2.7)} = 0.62(2.827\times10^{-3})(7.278) = 12.76\times10^{-3}\ \text{m}^3/\text{s}$
>
> > [!success] Answer
> > $Q = 12.8\ \text{L/s}$.

> [!example] Worked Example 29. Pressure at the bottom from the jet velocity
> **Problem.** Water leaves an orifice at the bottom of a reservoir at 8.0 m/s. Find the gage pressure at the bottom.
>
> **Basis.** Torricelli with $C_v = 1$ is $V=\sqrt{2gh}$, so $h = V^2/2g$ and the gage pressure at the bottom is $p = \gamma h = \rho V^2/2$.
>
> $p = \tfrac{1}{2}(1000)(8.0)^2 = 32{,}000\ \text{Pa}$
>
> > [!success] Answer
> > $p = 32\ \text{kPa}$ gage (depth 3.26 m). Board keys use the ideal relation, so the pressure is the dynamic pressure of the jet.

> [!warning] Trap
> The jet **velocity** from an orifice is not the flow rate: $Q=a_0V$ with $a_0$ the orifice area gives the *theoretical* discharge only if $C_c = 1$. With $C_c=0.62$ the jet's flow area is $0.62\,a_0$ at its narrowest. Use $C_d\,a_0\sqrt{2gh}$, or $a_c V_c$, never $a_0V_c$.

---

## 9. Time to empty a tank through an orifice

When the level in a tank is changing, the discharge falls as the head falls. In time $dt$ the level drops by $dh$ while the orifice passes $Q\,dt$. Continuity gives

$$A(h)\,(-dh) = C_d\,a\sqrt{2gh}\;dt \quad\Rightarrow\quad t = \int_{h_2}^{h_1}\frac{A(h)\,dh}{C_d\,a\sqrt{2g}\sqrt{h}}$$

where $A(h)$ is the free-surface area at level $h$ and $a$ is the orifice area. The integral is solved for the tank's shape.

![[3.7-09-tank-draining.png|640]]
*Left: level against time for a cylindrical tank and a cone, apex down. Right: two tanks joined by a submerged orifice. Hibbeler, Bernoulli-equation chapter.*

| Tank | $A(h)$ | Time from $h_1$ to $h_2$ |
|---|---|---|
| Vertical cylinder, area $A$ | constant | $t = \dfrac{2A}{C_d a\sqrt{2g}}\left(\sqrt{h_1}-\sqrt{h_2}\right)$ |
| Cone, apex down, $A=k h^2$ with $k=\pi (r_0/H_0)^2$ | $k h^2$ | $t = \dfrac{2k}{5\,C_d a\sqrt{2g}}\left(h_1^{5/2}-h_2^{5/2}\right)$ |
| Horizontal cylinder, diameter $D$, length $L$, orifice at the bottom | $2L\sqrt{h(D-h)}$ | from full to empty, $t=\dfrac{4L\,D^{3/2}}{3\,C_d a\sqrt{2g}}$ |
| Two tanks, areas $A_1,A_2$ | head difference $\Delta h$ | $t = \dfrac{2A_1A_2}{(A_1+A_2)C_da\sqrt{2g}}\left(\sqrt{\Delta h_0}-\sqrt{\Delta h_1}\right)$ |
| Cylinder with constant inflow $Q_{in}$ | constant | see Example 34 |

> [!tip] Quick fact
> To empty a cylinder takes **twice** as long as it takes to discharge the same volume at the *initial* flow rate. The level falls fastest at the start: in Example 30 the top half of the depth drains in 705 s and the bottom half in 1703 s.

> [!example] Worked Example 30. Emptying a cylindrical tank
> **Problem.** A vertical cylindrical tank, diameter 2.0 m, holds water to a depth of 4.0 m. A 50 mm bottom orifice has $C_d=0.60$. Find the time to empty the tank, the time for the level to fall to 1.5 m, and the times for the upper and lower halves of the depth.
>
> $A = \pi(2.0)^2/4 = 3.1416\ \text{m}^2$, $a = \pi(0.050)^2/4 = 1.9635\times10^{-3}\ \text{m}^2$
> $C_da\sqrt{2g} = 0.60(1.9635\times10^{-3})(4.4294) = 5.218\times10^{-3}\ \text{m}^{2.5}/\text{s}$
> Empty: $t = \dfrac{2(3.1416)\sqrt{4}}{5.218\times10^{-3}} = 2408\ \text{s} = 40.1\ \text{min}$
> To 1.5 m: $t = \dfrac{2(3.1416)}{5.218\times10^{-3}}(2 - 1.2247) = 933.5\ \text{s} = 15.6\ \text{min}$
> From 4 to 2 m: $705\ \text{s}$; from 2 m to empty: $1703\ \text{s}$.
>
> > [!success] Answer
> > 40.1 min to empty; 15.6 min to reach 1.5 m depth; the top half takes 11.8 min and the bottom half 28.4 min.

> [!example] Worked Example 31. Finding $C_d$ from a drop test
> **Problem.** A cylindrical tank 1.5 m in diameter falls from 2.4 m to 1.6 m in 295 s through a 40 mm bottom orifice. Find $C_d$.
>
> $A = 1.7671\ \text{m}^2$, $a = 1.2566\times10^{-3}\ \text{m}^2$
> $C_d = \dfrac{2A\left(\sqrt{2.4}-\sqrt{1.6}\right)}{a\sqrt{2g}\,t} = \dfrac{2(1.7671)(1.5492-1.2649)}{1.2566\times10^{-3}(4.4294)(295)} = \dfrac{1.0048}{1.6421} = 0.612$
>
> > [!success] Answer
> > $C_d = 0.612$.

> [!example] Worked Example 32. Conical tank, apex down
> **Problem.** A conical tank has a top radius of 1.5 m and a height of 3.0 m, apex down. A 40 mm orifice ($C_d=0.60$) is at the apex. Find the time to empty from full.
>
> $k = \pi(1.5/3.0)^2 = 0.7854\ \text{m}^2/\text{m}^2$, $a = 1.2566\times10^{-3}\ \text{m}^2$, $C_da\sqrt{2g} = 3.340\times10^{-3}$
> $t = \dfrac{2k}{5\,C_da\sqrt{2g}}H_0^{5/2} = \dfrac{2(0.7854)(15.588)}{5(3.340\times10^{-3})} = 1466\ \text{s} = 24.4\ \text{min}$
>
> For a cylinder of the same top radius and height and the same orifice the time would be 7332 s: the cone empties in one fifth of the time (the factor 2/5 of the cone formula against 2 for the cylinder).
>
> > [!success] Answer
> > $t = 1466\ \text{s} = 24.4\ \text{min}$.

> [!example] Worked Example 33. Horizontal cylindrical tank
> **Problem.** A horizontal cylindrical tank, 2.0 m in diameter and 4.0 m long, is full. A 40 mm orifice ($C_d=0.60$) is at the bottom. Find the time to empty.
>
> $t = \dfrac{4L\,D^{3/2}}{3\,C_d\,a\sqrt{2g}} = \dfrac{4(4.0)(2.828)}{3(3.340\times10^{-3})} = 4517\ \text{s} = 75.3\ \text{min}$
>
> > [!success] Answer
> > $t = 75.3\ \text{min}$.

> [!example] Worked Example 34. Tank with inflow
> **Problem.** A cylinder of diameter 3.0 m is fed at 0.015 m$^3$/s and drains through a 100 mm orifice ($C_d=0.60$). Find the equilibrium level and the time for the level to fall from 3.0 m to 1.5 m.
>
> $A = 7.069\ \text{m}^2$, $a = 7.854\times10^{-3}\ \text{m}^2$, $c = C_da\sqrt{2g} = 0.02087$
> Equilibrium (inflow equals outflow): $h_e = (Q_{in}/c)^2 = (0.015/0.02087)^2 = 0.516\ \text{m}$
> With $u=\sqrt{h}$, $u_e = Q_{in}/c = 0.7186$, $u_1=1.7321$, $u_2=1.2247$:
> $t = \dfrac{2A}{c}\left[(u_1-u_2)+u_e\ln\dfrac{u_1-u_e}{u_2-u_e}\right] = 677.3\,[0.5074+0.7186\ln(2.0023)] = 677.3(1.0063) = 681.5\ \text{s}$
>
> > [!success] Answer
> > Equilibrium level 0.52 m; time 681 s (11.4 min). The level would settle at 0.52 m and never reach empty.

> [!example] Worked Example 35. Two tanks joined by an orifice
> **Problem.** Two tanks ($A_1 = 4\ \text{m}^2$ and $A_2=6\ \text{m}^2$) are joined by an 80 mm orifice ($C_d=0.62$). The level difference is 2.5 m. Find the time for it to fall to 0.5 m, and to zero.
>
> $a = 5.027\times10^{-3}\ \text{m}^2$, $C_da\sqrt{2g} = 0.013806$
> $\dfrac{2A_1A_2}{A_1+A_2} = \dfrac{2(4)(6)}{10} = 4.8\ \text{m}^2$
> To 0.5 m: $t = \dfrac{4.8}{0.013806}(\sqrt{2.5}-\sqrt{0.5}) = 347.7(1.5811-0.7071) = 303.9\ \text{s} = 5.07\ \text{min}$
> To equal levels: $t = 347.7(1.5811) = 549.8\ \text{s}$
>
> > [!success] Answer
> > 5.07 min to a 0.5 m difference; 9.2 min to equalize (in theory; the last part takes the longest).

> [!example] Worked Example 36. Large tank, partial drop
> **Problem.** A cylindrical tank 5.0 m in diameter has a depth of 10 m. A hole 80 mm in diameter ($C_d = 0.97$) is in the bottom. How long for the level to fall from 10 m to 4 m?
>
> $A = 19.635\ \text{m}^2$, $a = 5.027\times10^{-3}\ \text{m}^2$
> $t = \dfrac{2(19.635)(\sqrt{10}-\sqrt{4})}{0.97(5.027\times10^{-3})(4.4294)} = \dfrac{39.27(1.1623)}{0.021599} = 2113\ \text{s}$
>
> > [!success] Answer
> > $t = 2113\ \text{s} = 35.2\ \text{min} = 0.587\ \text{h}$.

> [!note] Setting up any tank-drain problem
> (1) Write $A(h)$ for the tank. (2) Use $a$ as the **orifice** area with $C_d$. (3) Integrate from the initial level $h_1$ to the final level $h_2$ **measured from the orifice** (an orifice not at the floor shifts the datum). (4) The orifice head is $h$ only if the discharge is to the atmosphere; for a submerged outlet use the level difference. Most board versions are the cylinder formula with different units: convert to metres and seconds first.

---

## 10. Venturi meters, flow nozzles and orifice plates

### 10.1 The venturi meter

A **venturi meter** is a short pipe section with a smooth converging cone, a cylindrical throat, and a gradual diverging cone (the diffuser). The smooth shape gives a discharge coefficient close to 1 (0.95 to 0.99) and, because the diffuser recovers most of the pressure, the **lowest permanent head loss** of any obstruction meter. It is the most accurate of the differential-pressure meters and the most expensive.

![[3.7-10-venturi-meter.png|640]]
*Venturi meter with piezometers, and the pressure profile along it. PIPE Reviewer Day 5, slides 54-57; Hibbeler, Bernoulli-equation chapter.*

With $\Delta p = p_1 - p_2$ (in terms of $p+\gamma z$ if the meter is inclined):

$$Q = C_d\,A_2\sqrt{\frac{2\,\Delta p/\rho}{1-(A_2/A_1)^2}} = C_d\,A_2\sqrt{\frac{2g\,h}{1-(A_2/A_1)^2}}$$

where $h=\Delta p/\gamma$ is the pressure difference as a head of the flowing liquid. For a U-tube with manometer liquid $\rho_m$, $h = \left(\dfrac{\rho_m}{\rho}-1\right)h_m$.

> [!tip] Quick fact
> The volume flow through a venturi meter is the **same at the inlet and the throat** (continuity), so the quantity "passing through a venturi meter" is constant along it. The pressure at the throat is the **lowest**, and if it falls to the vapor pressure the liquid cavitates. A venturi meter has a **small permanent loss** (5 to 15 % of $\Delta p$ for a well-designed one). *(Hibbeler, Bernoulli-equation chapter)*

> [!example] Worked Example 37. Venturi meter discharge
> **Problem.** A venturi meter has an inlet diameter of 300 mm and a throat diameter of 150 mm in a horizontal water line. The pressure drop is 60 kPa and $C_d = 0.98$. Find $Q$ and the velocities.
>
> $\beta = 0.5$, $E = 1/\sqrt{1-0.0625} = 1.0328$, $A_2 = \pi(0.150)^2/4 = 0.017671\ \text{m}^2$
> Ideal: $Q = 1.0328(0.017671)\sqrt{2(60{,}000)/1000} = 1.0328(0.017671)(10.954) = 0.19993\ \text{m}^3/\text{s}$
> Actual: $Q = 0.98(0.19993) = 0.1959\ \text{m}^3/\text{s}$
> $V_1 = 0.1959/0.07069 = 2.772\ \text{m/s}$, $V_2 = 0.1959/0.017671 = 11.09\ \text{m/s}$
>
> > [!success] Answer
> > $Q = 196\ \text{L/s}$ (196 kg/s), $V_1 = 2.77\ \text{m/s}$, $V_2 = 11.1\ \text{m/s}$.

> [!example] Worked Example 38. Mass flow from the pressures of a venturi meter
> **Problem.** A venturi meter has an upstream diameter of 0.30 m with $p_A = 200$ kPa and a throat diameter of 0.10 m with $p_B = 150$ kPa. Find the mass flow rate of water, neglecting losses. *(PIPE Reviewer Day 5, Example 16, slide 52)*
>
> **Basis.** "Neglecting losses" means $C_d=1$.
>
> $A_2 = \pi(0.10)^2/4 = 7.854\times10^{-3}\ \text{m}^2$, $\beta^4 = (1/3)^4 = 0.012346$, $E = 1.00623$
> $V_2 = 1.00623\sqrt{2(50{,}000)/1000} = 1.00623(10.0) = 10.062\ \text{m/s}$
> $\dot m = \rho A_2V_2 = 1000(7.854\times10^{-3})(10.062) = 79.0\ \text{kg/s}$
>
> > [!success] Answer
> > $\dot m = 79.0\ \text{kg/s}$ (the reviewer's key agrees).

> [!example] Worked Example 39. Mercury manometer reading for a given flow
> **Problem.** A venturi meter, inlet 200 mm and throat 100 mm, is to measure 45 L/s of water with $C_d=0.97$. What does a mercury-water U-tube read?
>
> $A_2 = 7.854\times10^{-3}\ \text{m}^2$, $E = 1/\sqrt{1-0.0625} = 1.0328$
> $\Delta p = \dfrac{\rho}{2}\left(\dfrac{Q}{C_dEA_2}\right)^2 = 500\left(\dfrac{0.045}{0.97(1.0328)(7.854\times10^{-3})}\right)^2 = 500(5.719)^2 = 16.35\ \text{kPa}$
> $h_m = \dfrac{\Delta p}{(\rho_m-\rho)g} = \dfrac{16{,}355}{(13{,}600-1000)(9.81)} = 0.1323\ \text{m}$
>
> > [!success] Answer
> > $h_m = 132\ \text{mm}$ of mercury ($\Delta p = 16.4$ kPa, equal to 1.67 m of water).

> [!example] Worked Example 40. Perfect venturi, US units, mass flow given
> **Problem.** A perfect venturi has a throat diameter of 2.5 in in a 6 in pipe. Water ($62.4\ \text{lbm/ft}^3$) flows at 60 lbm/s. Find the pressure difference.
>
> **Basis.** "Perfect" means $C_d=1$ and no friction; $\Delta p=\tfrac{\rho}{2g_c}(V_2^2-V_1^2)$.
>
> $Q = 60/62.4 = 0.9615\ \text{ft}^3/\text{s}$, $A_1 = 0.19635\ \text{ft}^2$, $A_2 = 0.03409\ \text{ft}^2$
> $V_1 = 4.897\ \text{ft/s}$, $V_2 = 28.21\ \text{ft/s}$
> $\Delta p = \dfrac{62.4}{2(32.174)}(28.21^2 - 4.897^2) = 0.9697(771.6) = 748\ \text{lbf/ft}^2 = 5.20\ \text{psi}$
>
> > [!success] Answer
> > $\Delta p = 5.2\ \text{psi}$ (35.8 kPa). The "$g_c$" converts lbm to lbf; keep it in a mass-flow problem.

> [!example] Worked Example 41. Throat diameter from a velocity ratio
> **Problem.** The throat velocity of a venturi meter is 6.25 times the inlet velocity and the inlet is 300 mm. Find the throat diameter.
>
> Continuity: $V_2/V_1 = A_1/A_2 = (D_1/d_2)^2 = 6.25$, so $d_2 = D_1/\sqrt{6.25} = 0.300/2.5 = 0.120\ \text{m}$.
>
> > [!success] Answer
> > $d_2 = 120\ \text{mm}$ ($\beta=0.40$). *The velocity ratio is the area ratio, so the diameter ratio is its square root.*

> [!example] Worked Example 42. Inclined meter with a manometer
> **Problem.** A venturi meter inclined in a vertical plane has a 150 mm inlet and a 75 mm throat, with $C_d=0.98$. A mercury manometer connected between the two taps reads 0.32 m. Find the discharge.
>
> **Basis.** A manometer connected across the taps measures the piezometric difference $(p_1+\gamma z_1)-(p_2+\gamma z_2)$ whatever the inclination, so no extra elevation term is needed.
>
> $\Delta p_{piez} = (13{,}600-1000)(9.81)(0.32) = 39.55\ \text{kPa}$, $E=1.0328$, $A_2 = 4.418\times10^{-3}\ \text{m}^2$
> $Q = 0.98(1.0328)(4.418\times10^{-3})\sqrt{2(39{,}554)/1000} = 0.98(1.0328)(4.418\times10^{-3})(8.894) = 0.03977\ \text{m}^3/\text{s}$
>
> > [!success] Answer
> > $Q = 39.8\ \text{L/s}$.

### 10.2 Flow nozzles and orifice plates

A **flow nozzle** is a smooth converging nozzle without a diffuser. A **sharp-edged orifice plate** is a thin plate with a circular hole; the stream contracts to a vena contracta just downstream. The same equation holds with a different $C_d$:

| Meter | Typical $C_d$ | Permanent loss | Cost, space |
|---|---|---|---|
| Venturi | 0.95 to 0.99 | lowest | highest, longest |
| Flow nozzle | 0.95 to 0.99 | moderate | moderate |
| Orifice plate | about 0.60 to 0.62 | highest | lowest, shortest |

*(Typical values from Hibbeler, Bernoulli-equation chapter; Cengel and Cimbala, Ch. 8. Real installations use the ISO 5167 or ASME correlations, which depend on $\beta$ and the Reynolds number.)*

![[3.7-11-venturi-nozzle-orifice-profiles.png|620]]
*Pressure along the three obstruction meters. The orifice's pressure minimum is at the vena contracta, about half a pipe diameter downstream, and its recovery is partial. Hibbeler, Bernoulli-equation chapter.*

> [!note] Where the 0.61 comes from
> An orifice plate's $C_d\approx0.61$ is the same sharp-edge contraction behind $C_d = C_cC_v$ for a tank orifice. Two conventions exist: some texts write $Q=C_d\,A_o\sqrt{2\Delta p/\rho}/\sqrt{1-\beta^4}$ with $C_d\approx0.61$; others fold the approach factor into a single **flow coefficient** $K = C_d E$, so $Q=K A_o\sqrt{2\Delta p/\rho}$. For $\beta=0.5$, $K=0.630$ when $C_d=0.61$. Use the form that goes with the coefficient given.

> [!example] Worked Example 43. Flow nozzle
> **Problem.** A flow nozzle with throat 60 mm is in a 100 mm water pipe; the pressure drop is 45 kPa and $C_d=0.97$. Find $Q$.
>
> $\beta = 0.6$, $\beta^4 = 0.1296$, $E = 1.0719$, $A_2 = 2.827\times10^{-3}\ \text{m}^2$
> $Q = 0.97(1.0719)(2.827\times10^{-3})\sqrt{2(45{,}000)/1000} = 0.97(1.0719)(2.827\times10^{-3})(9.487) = 0.02789\ \text{m}^3/\text{s}$
>
> > [!success] Answer
> > $Q = 27.9\ \text{L/s}$.

> [!example] Worked Example 44. Orifice plate in a water line
> **Problem.** A 75 mm sharp-edged orifice plate is in a 150 mm pipe. The pressure drop across the taps is 30 kPa and $C_d = 0.61$. Find $Q$, and the error if the approach factor is neglected.
>
> $\beta = 0.5$, $E = 1.0328$, $A_o = 4.418\times10^{-3}\ \text{m}^2$
> $Q = 0.61(1.0328)(4.418\times10^{-3})\sqrt{2(30{,}000)/1000} = 0.61(1.0328)(4.418\times10^{-3})(7.746) = 0.02156\ \text{m}^3/\text{s}$
> Without $E$: $Q = 0.02087\ \text{m}^3/\text{s}$ (3.2 % low). Pipe velocity $V_1 = 1.22\ \text{m/s}$.
>
> > [!success] Answer
> > $Q = 21.6\ \text{L/s}$.

### 10.3 Gases: the expansion factor

When a gas is measured, the density falls from the upstream tap to the throat. The **expansion factor** $Y<1$ corrects for this, and the **upstream** density is used:

$$\dot m = C_d\,Y\,E\,A_o\sqrt{2\rho_1\Delta p}, \qquad Y \approx 1-\frac{\left(0.41+0.35\beta^4\right)}{k}\frac{\Delta p}{p_1}\ \ (\text{orifice plate})$$

with $Y=1$ for liquids. The correction is small unless $\Delta p/p_1$ exceeds a few percent.

> [!example] Worked Example 45. Air through an orifice plate
> **Problem.** Air at 200 kPa absolute and 300 K flows through a 50 mm orifice in a 100 mm pipe; the pressure drop is 5 kPa and $C_d = 0.61$. Find the mass flow.
>
> $\rho_1 = 200{,}000/(287\times300) = 2.323\ \text{kg/m}^3$, $\beta = 0.5$, $E=1.0328$, $A_o=1.9635\times10^{-3}\ \text{m}^2$
> $Y = 1 - \dfrac{0.41+0.35(0.0625)}{1.4}\cdot\dfrac{5}{200} = 1-0.3085(0.025) = 0.9923$
> $\dot m = 0.61(0.9923)(1.0328)(1.9635\times10^{-3})\sqrt{2(2.323)(5000)} = 0.18708\ \text{kg/s}$
>
> Ignoring $Y$ gives 0.1885 kg/s, 0.8 % high.
>
> > [!success] Answer
> > $\dot m = 0.187\ \text{kg/s}$.

### 10.4 Permanent loss

The pressure that is not recovered downstream is the **permanent pressure loss**. For an orifice plate it is approximately

$$\frac{\Delta p_{perm}}{\Delta p} \approx \frac{\sqrt{1-\beta^4(1-C_d^2)}-C_d\beta^2}{\sqrt{1-\beta^4(1-C_d^2)}+C_d\beta^2}$$

which gives 90 % of $\Delta p$ at $\beta=0.3$, 73 % at 0.5 and 51 % at 0.7: a larger opening wastes less pressure, but also produces a smaller signal.

![[3.7-15-orifice-loss-and-approach-factor.png|560]]
*Left: permanent loss of an orifice plate with $\beta$. Right: the velocity-of-approach factor. Computed from the relations above.*

> [!tip] Quick fact
> Order of permanent loss, smallest first: **venturi, flow nozzle, orifice plate**. Order of cost, the same. Orifice plates may use flange, vena-contracta or pipe taps (the position changes the value of $C_d$), and a single orifice plate is used both as a flowmeter and, in tanks, as a flow restriction with a loss coefficient (not to be confused with an orifice coefficient).

---

## 11. Rotameters and the other flowmeters

### 11.1 The rotameter

A **rotameter** is a **variable-area meter**: a vertical tube that widens upward, containing a float. Fluid flows up through the annulus between float and tube. The float rises until the upward force of the flow equals the float's net weight. Because that force is constant, the **pressure drop across the float is constant** and the **annulus area** changes with the flow, so the scale is nearly linear in $Q$.

![[3.7-12-rotameter.png|600]]
*Rotameter and the force balance on its float. Hibbeler, Bernoulli-equation chapter; Cengel and Cimbala, Ch. 8.*

Equilibrium: $\Delta p\,A_f = (\rho_f - \rho)\,g\,V_f$. The annulus passes

$$Q = C_d\,A_a\sqrt{\frac{2g\,V_f(\rho_f-\rho)}{\rho\,A_f}}$$

where $A_f$ is the float's cross-section, $V_f$ its volume and $A_a$ the annulus area at the float's reading.

> [!tip] Quick fact
> The float reading is at the float's widest edge. A rotameter has a **constant pressure drop** and a **variable flow area**; an orifice meter has a constant area and a variable pressure drop. A rotameter calibrated for one fluid reads a different fluid with the correction $\sqrt{\dfrac{(\rho_f-\rho_2)\rho_1}{(\rho_f-\rho_1)\rho_2}}$ (same float, same reading, same $C_d$). It must be mounted vertically.

> [!example] Worked Example 46. Rotameter in a different fluid
> **Problem.** A rotameter with a stainless-steel float ($\rho_f = 8000\ \text{kg/m}^3$) is calibrated with water and reads 6.0 L/min of water-equivalent. It is used for an oil of density 850 kg/m$^3$ at the same float position. Find the oil flow.
>
> $\dfrac{Q_{oil}}{Q_{water}} = \sqrt{\dfrac{(8000-850)(1000)}{(8000-1000)(850)}} = \sqrt{1.2017} = 1.0962$
> $Q_{oil} = 1.0962(6.0) = 6.58\ \text{L/min}$
>
> > [!success] Answer
> > $Q_{oil} = 6.58\ \text{L/min}$ (viscosity effects ignored).

> [!example] Worked Example 47. Flow from the float geometry
> **Problem.** A steel float ($\rho_f = 8000\ \text{kg/m}^3$) has a volume of 4.0 cm$^3$ and a diameter of 12 mm. It floats at a height where the tube diameter is 16 mm, with $C_d = 0.8$. Find the water flow.
>
> $A_f = \pi(0.012)^2/4 = 1.131\times10^{-4}\ \text{m}^2$, $A_a = \dfrac{\pi}{4}(0.016^2-0.012^2) = 8.796\times10^{-5}\ \text{m}^2$
> $\Delta p = \dfrac{(8000-1000)(9.81)(4.0\times10^{-6})}{1.131\times10^{-4}} = 2429\ \text{Pa}$
> $Q = 0.8(8.796\times10^{-5})\sqrt{\dfrac{2(9.81)(4.0\times10^{-6})(7000)}{1000(1.131\times10^{-4})}} = 0.8(8.796\times10^{-5})(2.204) = 1.551\times10^{-4}\ \text{m}^3/\text{s}$
>
> > [!success] Answer
> > $Q = 0.155\ \text{L/s} = 9.3\ \text{L/min}$, with a constant pressure drop of 2.43 kPa.

### 11.2 Other flowmeters

| Meter | Measures | Remark |
|---|---|---|
| Positive displacement (oval gear, nutating disc, piston) | volume directly | no $\Delta p$ relation; the **slip** past the clearance makes actual flow differ from the displaced volume; for slip, $C_d=Q_{actual}/Q_{theoretical}$ |
| Turbine | speed of a rotor, proportional to $V$ | needs clean liquid; good for fuel and water |
| Electromagnetic | induced voltage, $e\propto BDV$ | liquid must be electrically conductive; no obstruction |
| Ultrasonic | transit-time difference or Doppler shift | clamp-on, no obstruction |
| Vortex-shedding | shedding frequency of a bluff body, $f = St\,V/d$ | gas, steam and liquid |
| Coriolis | mass flow directly | independent of density |
| Hot-wire | heat loss of a heated wire | gas velocity, turbulence |
| Weir, notch, flume | head over a control | open channels (Section 12) |

> [!note] Direct and indirect
> A **direct** (primary) meter collects and counts volume or mass. An **indirect** (secondary) meter infers the flow from a measured effect of it, as the obstruction, velocity and variable-area meters do. Positive-displacement meters are in the direct group; a question that asks for the exception among "indirect or secondary methods" is looking for it.

---

## 12. Weirs and notches

A **weir** is a notch or barrier across an open channel over which the liquid flows with a free surface. The **head** $H$ is the height of the upstream water surface above the **crest**, measured upstream where the surface is still level (at least $3H$ to $4H$ upstream, beyond the drawdown). A weir is **sharp-crested** when the crest is a thin plate with a bevelled edge so the nappe springs clear of it. The jet over the crest is the **nappe**, and it must be ventilated (air behind it) for the standard coefficients to hold.

![[3.7-13-rectangular-weir.png|640]]
*Sharp-crested rectangular weir in elevation, and in plan with two end contractions. Hibbeler, open-channel chapter; Cengel and Cimbala, Ch. 13.*

### 12.1 Rectangular weir

Treat each strip of the opening at depth $z$ below the surface as an orifice of area $L\,dz$ and integrate, $Q = C_d L\sqrt{2g}\int_0^H z^{1/2}dz$:

$$Q = \frac{2}{3}\,C_d\,L\sqrt{2g}\,H^{3/2}$$

With $C_d\approx0.62$, $\frac{2}{3}C_d\sqrt{2g} = 1.83$. The **Francis formula** is an empirical fit that accounts for **end contractions**: each side contraction of the nappe reduces the effective crest length by $0.1H$.

$$Q = 1.84\,\left(L - 0.1\,n\,H\right)H^{3/2} \quad (\text{SI: } Q\ \text{in m}^3/\text{s},\ L,H\ \text{in m})$$

$$Q = 3.33\,\left(L - 0.1\,n\,H\right)H^{3/2} \quad (\text{US: } Q\ \text{in ft}^3/\text{s},\ L,H\ \text{in ft})$$

where $n$ is the number of end contractions: **$n=2$** for a weir narrower than the channel with a free edge at each side, $n=1$ if one side coincides with the channel wall, and **$n=0$ for a suppressed weir** (crest as wide as the channel).

> [!tip] Quick fact
> $3.33 = 1.84\sqrt{3.281}$ is the same constant in feet. The Francis formula holds for $L>3H$ and heads of about 0.18 to 0.5 m, with the head measured at least $4H$ upstream. The equivalent length $L_e=L-0.1nH$ is the length that would give the same flow with no contractions.

**Velocity of approach.** If the approach velocity $V_a$ in the channel is not negligible, the velocity head $h_a = V_a^2/2g$ adds to the head:

$$Q = 1.84\,L_e\left[\left(H + h_a\right)^{3/2} - h_a^{3/2}\right]$$

where $V_a = Q/\left[b(P+H)\right]$ and $P$ is the height of the crest above the channel floor; it is solved by iteration starting with $h_a=0$.

> [!example] Worked Example 48. Francis weir with end contractions
> **Problem.** A rectangular weir with two end contractions is 2.5 m long. The head is 0.35 m. Find the discharge.
>
> $L_e = 2.5 - 0.1(2)(0.35) = 2.43\ \text{m}$, $H^{3/2} = 0.35^{1.5} = 0.2071$
> $Q = 1.84(2.43)(0.2071) = 0.926\ \text{m}^3/\text{s}$
>
> (A suppressed weir of the same crest length would pass 0.952 m$^3$/s.) This equals the form $\frac{2}{3}C_dL_e\sqrt{2g}H^{3/2}$ with $C_d=0.623$.
>
> > [!success] Answer
> > $Q = 0.926\ \text{m}^3/\text{s}$.

> [!example] Worked Example 49. Head needed for a given discharge
> **Problem.** What head on a rectangular weir 2.0 m long with two end contractions gives 0.90 m$^3$/s?
>
> $0.90 = 1.84(2.0-0.2H)H^{3/2}$. The head appears twice, so iterate: try $H=0.40$: $1.84(1.92)(0.2530) = 0.894$ (slightly low). Try $H=0.402$: $1.84(1.9196)(0.2549) = 0.900$.
>
> > [!success] Answer
> > $H = 0.402\ \text{m}$ ($L_e=1.920$ m).

> [!example] Worked Example 50. Velocity of approach
> **Problem.** A suppressed rectangular weir spans a 3.0 m channel, with the crest 0.90 m above the floor and a head of 0.40 m. Find the discharge, with and without the velocity of approach.
>
> Without: $Q = 1.84(3.0)(0.40)^{1.5} = 1.84(3.0)(0.2530) = 1.396\ \text{m}^3/\text{s}$
> With: $V_a = Q/[3.0(0.90+0.40)]$. Starting at $Q=1.396$, $V_a = 0.358$, $h_a = 0.00653$ m, $Q = 1.84(3.0)\left[(0.40653)^{1.5}-0.00653^{1.5}\right] = 1.428$. Repeating until it settles: $V_a = 0.3665\ \text{m/s}$, $h_a = 0.00685\ \text{m}$, $Q = 1.429\ \text{m}^3/\text{s}$.
>
> > [!success] Answer
> > $Q = 1.43\ \text{m}^3/\text{s}$, 2.4 % more than with the velocity of approach neglected (1.40 m$^3$/s).

> [!example] Worked Example 51. Francis weir in US units
> **Problem.** A rectangular weir 6.0 ft long, with two end contractions, has a head of 0.80 ft. Find the discharge.
>
> $L_e = 6.0 - 0.1(2)(0.80) = 5.84\ \text{ft}$
> $Q = 3.33(5.84)(0.80)^{1.5} = 3.33(5.84)(0.7155) = 13.9\ \text{ft}^3/\text{s}$
>
> > [!success] Answer
> > $Q = 13.9\ \text{ft}^3/\text{s}$ (about 6250 gal/min).

> [!example] Worked Example 52. Rectangular weir with a given coefficient
> **Problem.** A suppressed weir 1.5 m long has a head of 0.25 m and $C_d=0.62$. Find $Q$.
>
> $Q = \tfrac{2}{3}(0.62)(4.4294)(1.5)(0.25)^{1.5} = 1.831(1.5)(0.125) = 0.343\ \text{m}^3/\text{s}$
>
> > [!success] Answer
> > $Q = 0.343\ \text{m}^3/\text{s}$.

### 12.2 V-notch (triangular) weir

For a notch with included angle $\theta$, a strip at depth $z$ has width $2(H-z)\tan(\theta/2)$, and integrating gives

$$Q = \frac{8}{15}\,C_d\,\sqrt{2g}\,\tan\frac{\theta}{2}\,H^{5/2}$$

For a **90-degree notch** with $C_d = 0.60$: $Q = 1.417\,H^{5/2}$ (SI). The head exponent is **5/2**, so the flow rises faster with head than for a rectangular weir ($3/2$), and a V-notch is the better instrument for small and variable flows: a given error in the head reading causes a flow error of $2.5$ times the relative head error, but the head itself is larger at low flow.

![[3.7-14-v-notch-weir.png|600]]
*V-notch weir and the rating curves of a 90 degree notch and a 1 m rectangular weir. Hibbeler, open-channel chapter.*

> [!example] Worked Example 53. 90-degree V-notch
> **Problem.** A 90-degree V-notch with $C_d=0.60$ has a head of 0.25 m. Find $Q$.
>
> $\tfrac{8}{15}(0.60)(4.4294)(\tan45^\circ) = 1.4174$
> $Q = 1.4174(0.25)^{5/2} = 1.4174(0.03125) = 0.0443\ \text{m}^3/\text{s}$
>
> > [!success] Answer
> > $Q = 44.3\ \text{L/s}$.

> [!example] Worked Example 54. Head for a given flow, 60-degree notch
> **Problem.** A 60-degree V-notch ($C_d=0.60$) passes 12 L/s. Find the head.
>
> $K = \tfrac{8}{15}(0.60)(4.4294)\tan30^\circ = 0.8184$
> $H = (Q/K)^{2/5} = (0.012/0.8184)^{0.4} = (0.014663)^{0.4} = 0.1847\ \text{m}$
>
> > [!success] Answer
> > $H = 0.185\ \text{m}$.

> [!example] Worked Example 55. Sensitivity to head error
> **Problem.** The head is read as 0.200 m with a possible error of 5 mm. Find the percent error in the discharge for a rectangular weir and a V-notch.
>
> $dH/H = 0.005/0.200 = 2.5\ \%$. For $Q\propto H^m$, $dQ/Q = m\,dH/H$:
> Rectangular ($m = 3/2$): $3.75\ \%$. V-notch ($m=5/2$): $6.25\ \%$.
>
> > [!success] Answer
> > 3.75 % and 6.25 %. Doubling the head multiplies $Q$ by $2^{1.5}=2.83$ for the rectangle and $2^{2.5}=5.66$ for the notch.

### 12.3 Other notches and weirs

- **Cipolletti (trapezoidal) weir.** The sides slope outward at 1 horizontal to 4 vertical (14 degrees from vertical). The extra area compensates for the end contractions, so $L_e=L$ and $Q = 1.86\,L\,H^{3/2}$ (SI), no end-contraction correction is needed.
- **Broad-crested weir.** A flat crest long enough (about $3H$ to $10H$) for the flow to be parallel. The depth over the crest is critical, and $Q=C\,1.705\,L\,H^{3/2}$ with $C\approx0.85$ to 1; $1.705=\sqrt g\,(2/3)^{3/2}$ is the theoretical coefficient. The flow is controlled by the critical depth of Section 4.
- **Submerged weir.** If the downstream level rises above the crest the flow is reduced and the standard formulas do not apply.

### 12.4 Draining a tank over a weir

If a reservoir of plan area $A_s$ drains over a weir, the head falls as $A_s\,dH = -Q\,dt$. For a rectangular weir $Q = K L H^{3/2}$ and a V-notch $Q = K' H^{5/2}$:

$$t_{rect} = \frac{2A_s}{K L}\left(\frac{1}{\sqrt{H_2}}-\frac{1}{\sqrt{H_1}}\right), \qquad t_{vee} = \frac{2A_s}{3K'}\left(H_2^{-3/2}-H_1^{-3/2}\right)$$

> [!example] Worked Example 56. Time to lower a pond over a notch
> **Problem.** A basin of 12 m$^2$ drains over a 90-degree V-notch with $Q=1.417H^{5/2}$. How long does the head take to fall from 0.40 m to 0.15 m?
>
> $t = \dfrac{2(12)}{3(1.417)}\left(0.15^{-1.5}-0.40^{-1.5}\right) = 5.646(17.213-3.953) = 74.9\ \text{s}$
>
> > [!success] Answer
> > $t = 74.9\ \text{s}$ (1.25 min).

---

## 13. Self-checks

> [!question]- 1. A rectangular channel and a half-full circular pipe have the same hydraulic radius, slope and roughness. Which carries more per unit area?
> > [!success]- Answer
> > Neither: Manning gives the same **velocity** $V=\frac{1}{n}R^{2/3}S^{1/2}$ for the same $R$, $S$ and $n$, so each carries the same discharge per unit flow area. A half-full circular pipe has the same $R=D/4$ as the full pipe, hence the same velocity.

> [!question]- 2. Why does the Manning equation need a different constant in US units, and what is it?
> > [!success]- Answer
> > $n$ is an empirical number with no units, so $1/n$ must carry $\text{m}^{-1/3}\,\text{s}$. Converting $R^{2/3}$ from metres to feet multiplies by $0.3048^{-1/3}=1.486$, so $V = (1.486/n)R^{2/3}S^{1/2}$ in ft/s with $R$ in ft.

> [!question]- 3. A channel with a bed slope smaller than the critical slope carries a flow at its normal depth. Is the flow sub or supercritical, and can a hydraulic jump occur in it?
> > [!success]- Answer
> > Subcritical ($y_n>y_c$ on a mild slope). A jump needs a supercritical inflow, so a jump can only occur if the supercritical flow comes from elsewhere (a sluice gate or a steeper reach). On a mild slope that supercritical flow is brought back to the normal depth by a jump.

> [!question]- 4. Water flows at 3 m$^2$/s per metre width. What depth gives the minimum specific energy, and what is that energy?
> > [!success]- Answer
> > $y_c = (q^2/g)^{1/3} = (9/9.81)^{1/3} = 0.972$ m, and $E_{min}=1.5\,y_c = 1.458$ m.

> [!question]- 5. A jump has $Fr_1 = 1.0$. What are $y_2/y_1$ and the energy loss?
> > [!success]- Answer
> > $y_2/y_1 = \frac{1}{2}(\sqrt{9}-1) = 1$; $\Delta E = 0$. At $Fr=1$ the two conjugate depths coincide and there is no jump.

> [!question]- 6. A pitot-static tube shows the same manometer deflection $h$ in water flowing in a pipe and in air flowing in a duct, both with water in the manometer. In which does the fluid move faster?
> > [!success]- Answer
> > The air. $V=\sqrt{2gh(\rho_m/\rho-1)}$, and $\rho_m/\rho-1 = 999$ for air but 0 when the manometer fluid is the pipe fluid. In air the same deflection means a far higher velocity.

> [!question]- 7. Why is $C_d$ for a sharp orifice smaller than $C_v$?
> > [!success]- Answer
> > $C_d = C_cC_v$, and $C_c\approx0.62<1$: the stream contracts after the opening. $C_v\approx0.98$ only reflects friction, so $C_d$ is about 0.61.

> [!question]- 8. A tank drains through a bottom orifice. At what time is half the **volume** gone, compared with the total emptying time?
> > [!success]- Answer
> > Half the volume means half the head, $h = H/2$: $t_{1/2} = \frac{2A}{C_da\sqrt{2g}}(\sqrt H-\sqrt{H/2}) = 0.293\,t_{total}$ in a cylinder. The first half of the volume empties in 29 % of the time and the second half in 71 %.

> [!question]- 9. If the head over a V-notch is overestimated by 4 %, what is the error in $Q$?
> > [!success]- Answer
> > $Q\propto H^{5/2}$, so about $2.5(4\%) = 10\%$ high (exactly $1.04^{2.5}-1 = 10.3\ \%$).

> [!question]- 10. Why must an orifice plate's pressure taps and the stated $C_d$ go together, and why is its permanent loss large?
> > [!success]- Answer
> > The pressure at the vena contracta (the minimum) depends on where the tap sits, so $C_d$ is tabulated for a tap arrangement. The stream expands abruptly after the vena contracta with no diffuser, turbulent mixing dissipates the kinetic energy, and little of $\Delta p$ is recovered.

---

## Board-Exam Solving Guide (Under 3 Minutes)

The recurring board problems in this topic fall into nine patterns. Each one begins with what the problem gives. Work in metres, seconds and kilopascals, and write the equation before the numbers.

### Pattern 1. Discharge in a channel (Manning or Chezy)

**Spot it.** Channel dimensions, slope and $n$ (or $C$); asks for $Q$, $V$, or depth.

**3-Minute Steps.**
1. Write $A$ and $P$ for the shape (Section 1 table); $R = A/P$.
2. $V = \frac{1}{n}R^{2/3}S^{1/2}$ (SI) or $\frac{1.486}{n}$ (US), or $V=C\sqrt{RS}$.
3. $Q = AV$.
4. For depth or width, rearrange to $AR^{2/3}=nQ/\sqrt S$ and iterate (two trials).

**Traps and conventions.** The 1.486 only for feet; $S$ is a dimensionless drop per length (a "1 in 1000" slope is 0.001); a slope in per cent needs a division by 100; a circular pipe flowing full has $R=D/4$.

**Sanity check.** Velocities in channels are 0.6 to 3 m/s; a pipe flowing half full has the full-pipe velocity.

### Pattern 2. Best hydraulic section

**Spot it.** "Most economical", "best", "least perimeter", "maximum discharge for given area".

**3-Minute Steps.**
1. Rectangle: $b = 2y$, $R=y/2$. Trapezoid: $R = y/2$ and $b=2y(\sqrt{1+m^2}-m)$; half-hexagon has $m=1/\sqrt3$.
2. Put $A$ and $R=y/2$ into Manning and solve for $y$.

**Traps.** $R=y/2$ holds for every best section; the best trapezoid still depends on the given bank slope.

**Sanity check.** $R=y/2$ at the end; $A=2y^2$ for the rectangle.

### Pattern 3. Critical depth, Froude number, regime

**Spot it.** "Critical depth", "specific energy", "subcritical or supercritical", "alternate depth".

**3-Minute Steps.**
1. Rectangle: $q=Q/b$, $y_c=(q^2/g)^{1/3}$, $E_c=1.5y_c$, $V_c=\sqrt{gy_c}$.
2. Other shapes: solve $Q^2T/(gA^3)=1$ (triangle: $y_c=(2Q^2/gm^2)^{1/5}$, $E_c=1.25y_c$).
3. Regime: $Fr=V/\sqrt{gA/T}$ against 1, or $y$ against $y_c$.
4. Alternate depth: solve $y+q^2/(2gy^2)=E$ for the other root.

**Traps.** The Froude number uses the hydraulic depth $A/T$, not the depth, for non-rectangular sections.

**Sanity check.** Deeper than $y_c$ means subcritical.

### Pattern 4. Hydraulic jump

**Spot it.** "Hydraulic jump", "conjugate depth", "energy lost", "power dissipated", gate or spillway.

**3-Minute Steps.**
1. Find $V_1$ and $Fr_1=V_1/\sqrt{gy_1}$ on the **supercritical** side.
2. $y_2=\frac{y_1}{2}\left(\sqrt{1+8Fr_1^2}-1\right)$.
3. $\Delta E=(y_2-y_1)^3/(4y_1y_2)$; power $=\gamma Q\Delta E$.

**Traps.** Never apply Bernoulli across the jump; for a gate, $y_1$ is the vena contracta depth, not the opening.

**Sanity check.** $Fr_2<1$; $\Delta E>0$; $y_2>y_1$.

### Pattern 5. Orifice discharge and coefficients

**Spot it.** Orifice, tank, head, $C_c$, $C_v$ or $C_d$; "jet", "vena contracta".

**3-Minute Steps.**
1. Head $h$ from the orifice centre to the surface (add $p/\gamma$ if the tank is pressurized; use the level difference if submerged).
2. $C_d=C_cC_v$ if both given.
3. $Q = C_d\,a_0\sqrt{2gh}$; jet velocity $C_v\sqrt{2gh}$; jet diameter $\sqrt{C_c}\,d_0$.
4. Pressure at the bottom from a jet velocity: $p=\rho V^2/2$.

**Traps.** $a_0$ is the orifice area, not the jet's. $C_d<C_v$. Units of the head must match $g$.

**Sanity check.** Water at 5 m head leaves at about 9.9 m/s (ideal); $Q=0.6\,a_0\sqrt{2gh}$.

### Pattern 6. Time to empty or to lower a level

**Spot it.** "How long", "drain", "empty", "level drops from ... to ...".

**3-Minute Steps.**
1. Identify the tank shape and write $A(h)$.
2. Cylinder: $t=\frac{2A}{C_da\sqrt{2g}}(\sqrt{h_1}-\sqrt{h_2})$, with heads from the orifice.
3. Convert the units first; the answer is in seconds.

**Traps.** Heads are measured from the **orifice**, not the tank bottom. For two tanks use $A_1A_2/(A_1+A_2)$ and the head difference.

**Sanity check.** Emptying takes twice the time of discharging the same volume at the initial rate.

### Pattern 7. Venturi, nozzle or orifice meter

**Spot it.** Pipe and throat diameters, pressure or manometer reading, asks for $Q$, $\dot m$ or $\Delta p$.

**3-Minute Steps.**
1. $\Delta p$ from pressures, or $(\rho_m/\rho-1)\rho g h_m$.
2. $E=1/\sqrt{1-\beta^4}$ with $\beta=d/D$.
3. $Q=C_dEA_2\sqrt{2\Delta p/\rho}$, with $C_d=1$ for "perfect" or "neglecting losses".
4. Mass flow $\dot m=\rho Q$; for gas include $Y$ and use upstream density.

**Traps.** Mass flow in lb/s needs $g_c$ in the pressure; "most nearly" answers can differ by the neglected $E$ (3 % at $\beta=0.5$).

**Sanity check.** Throat velocity $=V_1(D/d)^2$; pressure drop equals $\frac{\rho}{2}(V_2^2-V_1^2)$.

### Pattern 8. Pitot and pitot-static tube

**Spot it.** Pitot, stagnation, manometer deflection, "velocity of water in the pipe".

**3-Minute Steps.**
1. $\Delta p=p_0-p$ from the manometer: $(\rho_m-\rho)gh$.
2. $V=\sqrt{2\Delta p/\rho}$.
3. Open-stream tube: $V=\sqrt{2gh}$ with $h$ the rise above the free surface.

**Traps.** The $-1$ when the pipe fluid is a liquid. Convert inches of mercury to feet before using $g$ in ft/s$^2$.

**Sanity check.** 10 cm of mercury with water gives about 5 m/s.

### Pattern 9. Weir discharge

**Spot it.** Weir, notch, crest, head $H$, "contractions".

**3-Minute Steps.**
1. Rectangular: $Q=1.84(L-0.1nH)H^{3/2}$ SI, 3.33 US; $n=2$ for both ends free, 0 for suppressed.
2. V-notch: $Q=\frac{8}{15}C_d\sqrt{2g}\tan(\theta/2)H^{5/2}$ ($1.417H^{5/2}$ at 90 degrees, $C_d=0.6$).
3. Head from $Q$: invert the power ($H=(Q/K)^{2/5}$ for the notch; iterate for the rectangle with contractions).

**Traps.** Head measured upstream of the drawdown; Cipolletti has no end correction; the SI and US constants differ.

**Sanity check.** A 90-degree notch at 0.25 m passes about 44 L/s.

---

## Appendix A. Formula sheet

**Geometry.** $R=A/P$; $D_h=A/T$; trapezoid $A=(b+my)y$, $P=b+2y\sqrt{1+m^2}$, $T=b+2my$; circle $A=\frac{D^2}{8}(\theta-\sin\theta)$, $P=\frac{D\theta}{2}$, $\cos\frac\theta2=1-\frac{2y}{D}$ ($\theta$ in rad).

**Uniform flow.** $\tau_0=\gamma RS$; $V=C\sqrt{RS}$; $C=\sqrt{8g/f}$; $C=R^{1/6}/n$; $V=\frac1nR^{2/3}S^{1/2}$ (SI); $V=\frac{1.486}{n}R^{2/3}S^{1/2}$ (US); $Q=AV=KS^{1/2}$; section factor $AR^{2/3}=nQ/\sqrt S$.

**Best sections.** All have $R=y/2$. Rectangle $b=2y$; trapezoid $b=2y(\sqrt{1+m^2}-m)$, best $m=1/\sqrt3$; circular pipe: max $Q$ at $y=0.938D$ ($1.076Q_{full}$), max $V$ at $0.81D$ ($1.14V_{full}$).

**Specific energy.** $E=y+\frac{V^2}{2g}=y+\frac{q^2}{2gy^2}$; $Fr=\frac{V}{\sqrt{gA/T}}$; critical: $\frac{Q^2T}{gA^3}=1$; rectangle $y_c=(q^2/g)^{1/3}$, $V_c=\sqrt{gy_c}$, $E_c=\frac32y_c$; triangle $y_c=(2Q^2/gm^2)^{1/5}$, $E_c=\frac54y_c$; hump $E_2=E_1-\Delta z$, $\Delta z_{max}=E_1-E_c$; $S_c=(nV_c/R_c^{2/3})^2$.

**Jump.** $\frac{y_2}{y_1}=\frac12\left(\sqrt{1+8Fr_1^2}-1\right)$; $Fr_1^2=\frac{r(r+1)}{2}$; $\Delta E=\frac{(y_2-y_1)^3}{4y_1y_2}$; $P=\gamma Q\Delta E$; $L_j\approx6y_2$.

**Pitot.** $p_0=p+\frac12\rho V^2$; $V=\sqrt{2gh(\rho_m/\rho-1)}$; compressible $p_0-p\approx\frac12\rho V^2(1+M^2/4)$.

**Orifice.** $V=C_v\sqrt{2gh}$; $Q=C_da_0\sqrt{2gh}$; $C_d=C_cC_v$; $d_c=\sqrt{C_c}d_0$; $x=2C_v\sqrt{yh}$; $H_e=h+p/\gamma$; submerged $h=\Delta h$; $C_r=1/C_v^2-1$.

**Tank draining.** Cylinder $t=\frac{2A(\sqrt{h_1}-\sqrt{h_2})}{C_da\sqrt{2g}}$; cone apex down $t=\frac{2k(h_1^{5/2}-h_2^{5/2})}{5C_da\sqrt{2g}}$; horizontal cylinder full to empty $t=\frac{4LD^{3/2}}{3C_da\sqrt{2g}}$; two tanks $t=\frac{2A_1A_2(\sqrt{\Delta h_0}-\sqrt{\Delta h_1})}{(A_1+A_2)C_da\sqrt{2g}}$.

**Obstruction meters.** $Q=C_dEA_2\sqrt{2\Delta p/\rho}$; $E=1/\sqrt{1-\beta^4}$; gas $\dot m=C_dYEA_o\sqrt{2\rho_1\Delta p}$; $\Delta p=(\rho_m-\rho)gh$.

**Rotameter.** $\Delta p=\frac{(\rho_f-\rho)gV_f}{A_f}$; $Q=C_dA_a\sqrt{\frac{2gV_f(\rho_f-\rho)}{\rho A_f}}$.

**Weirs.** $Q=\frac23C_dL\sqrt{2g}H^{3/2}$; Francis $Q=1.84(L-0.1nH)H^{3/2}$ (SI), $3.33(\dots)$ (US); approach $Q=1.84L_e[(H+h_a)^{3/2}-h_a^{3/2}]$; V-notch $Q=\frac8{15}C_d\sqrt{2g}\tan\frac\theta2H^{5/2}$, 90 degree $1.417H^{5/2}$; Cipolletti $1.86LH^{3/2}$; broad-crested $1.705CLH^{3/2}$.

---

## Appendix B. Board traps

1. **The hydraulic radius is $A/P$,** and for a full pipe $D/4$. The hydraulic diameter is $4R$.
2. **The Manning constant 1.486 is for US units only.** SI uses 1.
3. **$n$ in Manning and $f$ in Darcy are different roughness measures.** Chezy $C$ in $\text{m}^{1/2}/\text{s}$ depends on units; $C=\sqrt{8g/f}$.
4. **A slope in per cent or per mille** is divided by 100 or 1000 before use.
5. **The best hydraulic section has $R=y/2$,** not $b=y$, and the best trapezoid with a fixed bank slope has a different base from the half-hexagon.
6. **A partly full circular pipe's maximum discharge is at 0.938 of the diameter,** not when it is full.
7. **Froude number for a non-rectangular section uses $A/T$.** The Froude number in a channel is not the Reynolds-number regime test.
8. **A hydraulic jump conserves momentum, not energy,** and happens only from supercritical to subcritical flow.
9. **Bernoulli for a pitot tube in a liquid manometer:** include the $-1$ in $(\rho_m/\rho-1)$.
10. **Orifice area is not the jet area.** $Q=C_da_0\sqrt{2gh}$, and $C_d=C_cC_v<C_v$.
11. **Head for an orifice in a closed tank adds $p/\gamma$;** for a submerged orifice it is the head difference; for a tank-drain time, heads are measured from the orifice.
12. **Perfect or lossless venturi means $C_d=1$.** The approach factor $E$ is needed unless the problem says to neglect it, and a mass flow in lbm/s needs $g_c$.
13. **The manometer across an inclined venturi gives the change in $p+\gamma z$,** so no separate elevation correction.
14. **Francis has $-0.1nH$ for contractions,** with $n=2$ for two free ends; the US constant is 3.33, the SI 1.84; Cipolletti has no correction.
15. **A V-notch is $H^{5/2}$, a rectangular weir $H^{3/2}$.** Head errors grow 2.5 times in $Q$ for a notch.

---

## Appendix C. Source index

**Hibbeler, *Fluid Mechanics in SI Units*, 2nd edition (2021).** Chapter and section references only; page numbers were not checked in the cloud (the 189 MB PDF was not read).

| Chapter (topic) | Section of this pack |
|---|---|
| Open-channel flow: geometry, Chezy and Manning, best sections | 1 to 3 |
| Open-channel flow: specific energy, critical depth, Froude number | 4 |
| Open-channel flow: hydraulic jump | 5 |
| Open-channel flow: weirs | 12 |
| Bernoulli and energy equations: pitot tube, venturi meter, orifices | 6 to 10 |
| Viscous flow in pipes: flow measurement (flow nozzles, orifice plates, rotameters) | 10, 11 |

**Cengel and Cimbala, *Fluid Mechanics: Fundamentals and Applications*.** Chapter references only: Bernoulli and energy equations (pitot, tank orifices), internal flow (flow measurement: obstruction meters, rotameters), open-channel flow (Manning, specific energy, jump, weirs).

**PIPE Reviewer, Day 5 lesson, Fluid Mechanics** (scanned text; slides cited by example).

| Slide or example | Content | Section |
|---|---|---|
| Slide 39, Example 14 | hydraulic radius of a circular segment | 1, Example 2 |
| Slide 52, Example 16 | venturi meter mass flow | 10, Example 38 |
| Slide 58, Example 18 | orifice discharge from a tank | 8, Example 24 |
| Slides 54-57 | $C_c$, $C_v$, $C_d$, $C_r$ definitions | 8 |
| Slide 36 | $R_H=A/P_{wet}$ | 1 |

[^pitot-keys]: Printed keys for the pitot-static problem in inches of mercury differ in whether the density ratio is reduced by 1, in the value of $g$ and in rounding; with water in the pipe the correct form includes the 1, which changes the answer by about 4 %.
