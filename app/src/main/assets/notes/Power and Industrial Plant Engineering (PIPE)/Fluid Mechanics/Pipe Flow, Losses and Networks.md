---
type: reading-pack
area: "Power and Industrial Plant Engineering"
subject: Fluid Mechanics
topic: "Pipe flow & losses"
subtopic:
  - Friction & head losses
  - Reynolds number & flow regimes
  - Pipe networks & channels
concepts:
  - Reynolds number, laminar, transitional and turbulent flow, critical Reynolds number
  - Entrance region and hydrodynamic entrance length
  - Hagen-Poiseuille flow, parabolic profile, f = 64/Re
  - Darcy-Weisbach equation, Darcy and Fanning friction factors, wall shear stress
  - Relative roughness, Moody chart, Colebrook-White, Swamee-Jain and Haaland equations
  - Hazen-Williams and Manning formulas for full pipes
  - Hydraulic radius and hydraulic diameter, non-circular ducts
  - Minor losses, loss coefficient K, equivalent length
  - Three types of single-pipe problem (head loss, flow rate, diameter)
  - Pipes in series and parallel, equivalent pipe
  - Branching pipes and the three-reservoir problem
  - Hardy Cross iteration for pipe loops
  - Pump head, system curve, operating point, hydraulic and shaft power of a pipeline
sources:
  - "Hibbeler, Fluid Mechanics in SI Units, 2nd ed. (2021), chapter on viscous flow within enclosed surfaces (internal flow); chapter and section titles only, page numbers not checked"
  - "Cengel and Cimbala, Fluid Mechanics: Fundamentals and Applications, Ch. 8, Internal Flow, Sections 8-1 to 8-7 (section titles only; page numbers not checked)"
  - "PIPE Reviewer, Day 5 lesson, Fluid Mechanics, slides 35-39, 48-50"
status: unread
board-subject: PIPE
tags:
  - fluid-mechanics
  - reading-pack
  - pipe-flow
  - darcy-weisbach
  - moody-chart
  - pipe-networks
semester: 3rd Year - 1st Semester
needs:
  - "[[Fluid Kinematics, Bernoulli, Energy and Momentum]]"
  - "[[Dimensional Analysis and Similitude]]"
---

# Pipe Flow, Losses and Networks

> [!abstract] Overview
> - **Sections 1 to 3:** the Reynolds number and the three flow regimes, the entrance region, and fully developed laminar flow (Hagen-Poiseuille, parabolic profile, $f=64/Re$).
> - **Sections 4 and 5:** the Darcy-Weisbach equation, wall shear stress, roughness, the Moody chart and the three explicit or iterative formulas for the turbulent friction factor: Colebrook, Swamee-Jain and Haaland. Every turbulent example is solved by iterating Colebrook in Python.
> - **Sections 6 and 7:** the empirical Hazen-Williams and Manning formulas as the board uses them, and hydraulic radius and diameter for non-circular and partly full conduits.
> - **Sections 8 and 9:** minor losses by loss coefficient $K$ and by equivalent length, then the three single-pipe problems (find the loss, the flow, the diameter) with energy and hydraulic grade lines.
> - **Sections 10 to 12:** pipes in series and in parallel, branching pipes and the three-reservoir problem, and the Hardy Cross method for loops.
> - **Section 13:** pump head, system curve, operating point and the hydraulic, shaft and motor power of a pipeline.
> - **Worked examples:** sixteen, each recomputed in Python with $g=9.81$ m/s$^2$ and water at 1000 kg/m$^3$, $\nu=1.004\times10^{-6}$ m$^2$/s (20 deg C) unless the problem states other values.

**Sources.** The internal-flow theory is taken from Cengel and Cimbala, *Fluid Mechanics: Fundamentals and Applications*, Chapter 8, *Internal Flow*, and Hibbeler, *Fluid Mechanics in SI Units*, 2nd edition (2021), the chapter on viscous flow within enclosed surfaces. Both are cited by chapter and section title only, because the page numbers of the printed books were not checked. Philippine board conventions come from the PIPE Reviewer, Day 5 lesson on Fluid Mechanics, cited *(PIPE Reviewer, Day 5 lesson, slide n)*. Examples are built on the relations of the section they sit in; the numbers are original to this pack.

**How to read this pack.** Sections 1 to 3 are the physics of why a pipe loses head. Sections 4 to 9 give the single-pipe toolkit: after Section 9 every one-pipe problem in the board is a routine of three steps (get $V$ and $Re$, get $f$, apply Darcy). Sections 10 to 13 combine pipes. The three-minute procedures sit in the Solving Guide near the end. Pipe losses in the whole-course pack are in [[Fluid Statics, Flow and Pipe Losses]], section 7; this pack goes deeper on that one section and replaces its use of $f$ as a given number by the methods that find $f$.

**Assumed background.** Continuity, the energy equation with head loss and the grade lines ([[Fluid Kinematics, Bernoulli, Energy and Momentum]]), viscosity and units ([[Fluid Properties and Fundamentals]]), Reynolds number as a similarity parameter ([[Dimensional Analysis and Similitude]]). Boundary layers, which explain the entrance region, are taken further in [[External Flow, Boundary Layers, Drag and Lift]]; open-channel use of Manning's formula is in [[Open Channel Flow and Flow Measurement]]. Pumps and their curves are in the Fluid Machineries notes (P3C.*); this pack stops at the pipeline side of the pump.

**Property basis.** Water at 20 deg C: $\rho=1000$ kg/m$^3$ ($\gamma=9.81$ kN/m$^3$), $\nu=1.004\times10^{-6}$ m$^2$/s. Where a problem gives 15 deg C or 1.13 $\times10^{-6}$ m$^2$/s the reviewer's value is used and stated. Air at 20 deg C: $\rho=1.2$ kg/m$^3$, $\mu=1.81\times10^{-5}$ Pa$\cdot$s.

---

## 1. The Reynolds number and the flow regimes

Osborne Reynolds (1883) injected a thread of dye into water flowing through a glass tube. At low speed the dye stayed as a straight filament: the fluid moved in parallel layers that did not mix. Beyond a certain speed the filament wavered, broke up and diffused across the whole tube. The change depends on one dimensionless group, the **Reynolds number**.

![[3.5-01-reynolds-experiment.png|560]]
*Fig. 1. Reynolds' dye experiment. Laminar flow keeps the dye as a filament; turbulent flow mixes it across the pipe. Standard textbook result (Cengel and Cimbala, Ch. 8, Section 8-2).*

> [!info] Reynolds number
> The **Reynolds number** is the ratio of inertial forces to viscous forces in a flow. For flow in a circular pipe it is built on the mean velocity $V$ and the diameter $D$:
>
> $$Re=\frac{\rho VD}{\mu}=\frac{VD}{\nu}=\frac{4\dot m}{\pi D\mu}=\frac{4Q}{\pi D\nu}$$
>
> Units: dimensionless, with $V$ in m/s, $D$ in m, $\nu$ in m$^2$/s (or $\mu$ in Pa$\cdot$s and $\rho$ in kg/m$^3$).
>
> *(PIPE Reviewer, Day 5 lesson, slide 36)*

The mass-flow form $Re=4\dot m/(\pi D\mu)$ needs no density and is the quick route when the problem gives kg/s.

**Regimes in a circular pipe.** Viscosity damps disturbances and inertia amplifies them. At small $Re$ viscosity wins and any disturbance dies out; above a critical value disturbances grow into turbulence.

| Regime | Textbook range | Board (reviewer) habit | Character |
|---|---|---|---|
| Laminar | $Re<2300$ | $Re\le2000$ | Smooth parallel layers, parabolic profile, $f=64/Re$ |
| Transitional (critical zone) | $2300<Re<4000$ | $2000<Re<4000$ | Intermittent bursts of turbulence; $f$ is unpredictable |
| Turbulent | $Re>4000$ | $Re>4000$ | Eddies, flat profile, $f$ from roughness and $Re$ |

> [!tip] Quick fact
> Which number counts as "the" critical Reynolds number is a convention, not a law. Textbooks use **2300** as the practical limit for laminar flow in a pipe and **4000** as the start of fully turbulent flow; the PIPE Reviewer uses **2000**.[^recrit] A board problem that gives a flow with $Re$ between 2000 and 4000 is a trap unless it says which rule to apply; a number such as 1500 or 10 000 is safe under either.

With very careful experiments, laminar flow has been held in a smooth pipe to $Re$ of the order of $10^5$. The **lower** critical value (about 2000 to 2300) governs in practice, because real pipes always carry disturbances.

**Other shapes.** For a non-circular section $D$ is replaced by the hydraulic diameter $D_h=4A/P$ (Section 7); the same critical values are then used as an approximation. For a pipe running part full, or for an open channel, the length scale is again $4R_h$.

> [!example] Worked Example 1. Reynolds number and flow regime (original problem, built on Section 1)
> **(a)** Water at 20 deg C flows at 2.0 m/s in a 50 mm pipe. Is the flow laminar or turbulent?
> **(b)** A heavy oil ($\rho=900$ kg/m$^3$, $\mu=0.29$ Pa$\cdot$s) flows at 0.20 L/s in a 20 mm tube. Find $Re$ and the regime.
> **(c)** What is the largest flow of water at 20 deg C that stays laminar in a 25 mm pipe, taking $Re_{crit}=2000$?
>
> **Basis:** $\nu=1.004\times10^{-6}$ m$^2$/s for water; $Re_{crit}=2000$ as in the reviewer.
>
> **(a)** $Re=\dfrac{VD}{\nu}=\dfrac{2.0(0.050)}{1.004\times10^{-6}}=99{,}602$. This is far above 4000: **turbulent**.
>
> **(b)** $V=\dfrac{Q}{A}=\dfrac{0.20\times10^{-3}}{(\pi/4)(0.020)^2}=0.6366$ m/s
>
> $Re=\dfrac{\rho VD}{\mu}=\dfrac{900(0.6366)(0.020)}{0.29}=39.5$. This is **laminar**, deep in the viscous range; the oil would stay laminar even at ten times the speed.
>
> **(c)** The critical velocity is $V_c=\dfrac{Re_c\,\nu}{D}=\dfrac{2000(1.004\times10^{-6})}{0.025}=0.0803$ m/s.
>
> $Q_c=V_cA=0.0803\times\dfrac{\pi}{4}(0.025)^2=3.94\times10^{-5}$ m$^3$/s $=0.0394$ L/s (2.37 L/min).
>
> > [!success] Answer
> > (a) $Re=9.96\times10^4$, turbulent. (b) $Re=39.5$, laminar. (c) $Q_c=3.94\times10^{-5}$ m$^3$/s = 0.039 L/s.
>
> Water is turbulent in almost every practical pipe: a 25 mm pipe is turbulent above 0.04 L/s.

## 2. The entrance region

Fluid that enters a pipe from a reservoir has an almost uniform velocity over the section. Viscosity holds the fluid at the wall at zero speed and a **boundary layer** grows from the wall inward. Continuity then forces the core to speed up, so the profile keeps changing until the boundary layers from all sides meet on the axis.

![[3.5-02-entrance-region.png|600]]
*Fig. 2. Developing flow in the entrance region of a pipe. Beyond the entrance length the profile no longer changes with distance. Cengel and Cimbala, Ch. 8, Section 8-3 (redrawn).*

> [!info] Hydrodynamic entrance length
> The **entrance length** $L_e$ is the distance from the pipe inlet to the point where the velocity profile has become the fully developed one (within about 1 to 2 percent of the centerline velocity). In the entrance region the wall shear stress and friction factor are higher than the fully developed value, and the pressure gradient is steeper.
>
> Laminar flow: $L_e\approx0.05\,Re\,D$
>
> Turbulent flow: $L_e\approx4.4\,Re^{1/6}D$ (White), or $L_e\approx1.359\,Re^{1/4}D$ (Cengel and Cimbala); a rough working rule is $L_e\approx10D$ to $30D$.
>
> *(Cengel and Cimbala, Ch. 8, Section 8-3; constants quoted from memory of the text, see Appendix C)*

Laminar entrance lengths are long because the layers diffuse slowly into the core; turbulent entrance lengths are short because eddies carry momentum across the pipe quickly and the length depends only weakly on $Re$.

> [!note] What the board does with it
> Board problems assume **fully developed flow** from the start of the pipe. The entrance effect is included in the loss coefficient of the inlet ($K=0.5$ for a sharp-edged entrance, Section 8), and the friction factor is taken as the fully developed value over the whole length. The entrance length matters when the pipe is short (a few diameters) or when a meter, valve or bend must be placed in developed flow: flow meters are installed with about 10 to 50 diameters of straight pipe upstream for that reason.

> [!example] Worked Example 2. Entrance length (original problem, built on Section 2)
> Water at 20 deg C in a 50 mm pipe flows (a) laminar at $Re=1500$ and (b) turbulent at $Re=10^5$. Estimate $L_e$.
>
> **(a)** $L_e=0.05\,Re\,D=0.05(1500)(0.050)=3.75$ m (75 diameters).
>
> **(b)** White: $L_e=4.4\,Re^{1/6}D=4.4(10^5)^{1/6}(0.050)=4.4(6.813)(0.050)=1.50$ m (30 diameters).
> Cengel: $L_e=1.359\,Re^{1/4}D=1.359(17.78)(0.050)=1.21$ m (24 diameters). The 10$D$ rule gives 0.50 m.
>
> > [!success] Answer
> > (a) 3.75 m. (b) 1.2 to 1.5 m by the correlations (0.5 m by the rough 10$D$ rule). Laminar flow takes about 75 diameters to develop at this $Re$; turbulent flow takes 25 to 30.
>
> The three turbulent estimates differ by a factor of three. In a problem the answer key always names one relation; use that one.

## 3. Fully developed laminar flow in a pipe

In fully developed, steady, laminar flow in a horizontal circular pipe of radius $R$ there is no acceleration, so the pressure force on any cylinder of fluid of radius $r$ and length $L$ is balanced by the shear force on its surface.

![[3.5-03-velocity-profiles.png|600]]
*Fig. 3. Fully developed profiles: the laminar parabola ($V=u_{max}/2$) and the flatter turbulent profile (power law with exponent 1/7, $V\approx0.8\,u_{max}$). Cengel and Cimbala, Ch. 8, Sections 8-2 and 8-4 (redrawn).*

**Force balance.** For the cylinder of radius $r$:

$$\Delta p\,\pi r^2=\tau\,(2\pi rL)\quad\Rightarrow\quad\tau=\frac{\Delta p}{2L}\,r$$

The shear stress is **linear in $r$**: zero on the axis and a maximum $\tau_w=\Delta p\,R/2L=\Delta p\,D/4L$ at the wall. This holds for laminar and turbulent flow alike. Newton's law $\tau=-\mu\,du/dr$ then gives, with $u=0$ at $r=R$:

$$u(r)=\frac{\Delta p}{4\mu L}\left(R^2-r^2\right)=u_{max}\left(1-\frac{r^2}{R^2}\right),\qquad u_{max}=\frac{\Delta p\,R^2}{4\mu L}$$

Integrating over the section, $Q=\int_0^R u\,2\pi r\,dr$ gives the **Hagen-Poiseuille equation**:

$$Q=\frac{\pi R^4\,\Delta p}{8\mu L}=\frac{\pi D^4\,\Delta p}{128\,\mu L},\qquad V=\frac{Q}{\pi R^2}=\frac{\Delta p\,D^2}{32\,\mu L}=\frac{u_{max}}{2}$$

Written as a head loss with $\Delta p=\gamma h_f$:

$$h_f=\frac{32\,\mu\,L\,V}{\gamma D^2}=\frac{128\,\mu\,L\,Q}{\pi\gamma D^4}$$

*(PIPE Reviewer, Day 5 lesson, slide 48)*

> [!tip] Quick fact
> In laminar pipe flow: $V=u_{max}/2$; the local velocity equals the mean $V$ at $r=R/\sqrt2=0.707R$; $Q\propto D^4$ for the same $\Delta p$ (double the diameter, 16 times the flow); and $h_f\propto V$, not $V^2$. Roughness has **no effect** on laminar friction.

**Friction factor.** Equating the Hagen-Poiseuille pressure drop to the Darcy form $\Delta p=f\dfrac{L}{D}\dfrac{\rho V^2}{2}$ gives

$$f=\frac{64\,\mu}{\rho VD}=\frac{64}{Re}\qquad(Re<2300)$$

The wall shear stress follows from the force balance: $\tau_w=\Delta p\,D/4L=f\rho V^2/8$.

> [!example] Worked Example 3. Laminar oil flow in a tube (original problem, built on Section 3)
> Oil ($\rho=870$ kg/m$^3$, $\mu=0.10$ Pa$\cdot$s) flows at 0.40 L/s through a horizontal tube 25 mm in diameter and 30 m long. Find (a) the regime, (b) the pressure drop, (c) the friction factor and head loss, (d) the wall shear stress and the maximum velocity, (e) the pumping power, (f) the radius at which the local velocity equals the mean.
>
> **Basis:** fully developed flow over the whole length; $g=9.81$ m/s$^2$.
>
> **(a)** $V=\dfrac{Q}{A}=\dfrac{0.40\times10^{-3}}{(\pi/4)(0.025)^2}=0.8149$ m/s
>
> $Re=\dfrac{\rho VD}{\mu}=\dfrac{870(0.8149)(0.025)}{0.10}=177$, so the flow is **laminar**.
>
> **(b)** $\Delta p=\dfrac{128\,\mu LQ}{\pi D^4}=\dfrac{128(0.10)(30)(0.40\times10^{-3})}{\pi(0.025)^4}=1.252\times10^5$ Pa $=125.2$ kPa
>
> **(c)** $f=\dfrac{64}{Re}=\dfrac{64}{177.2}=0.3611$
>
> $h_f=f\dfrac{L}{D}\dfrac{V^2}{2g}=0.3611\left(\dfrac{30}{0.025}\right)\dfrac{0.8149^2}{2(9.81)}=14.67$ m of oil; check $\Delta p=\rho gh_f=870(9.81)(14.67)=125.2$ kPa.
>
> **(d)** $\tau_w=\dfrac{\Delta p\,D}{4L}=\dfrac{125{,}165(0.025)}{4(30)}=26.1$ Pa; $u_{max}=2V=1.630$ m/s.
>
> **(e)** $P=Q\,\Delta p=(0.40\times10^{-3})(125{,}165)=50.1$ W (hydraulic).
>
> **(f)** $r=R/\sqrt2=12.5/1.414=8.84$ mm from the axis.
>
> > [!success] Answer
> > (a) $Re=177$, laminar. (b) $\Delta p=125$ kPa. (c) $f=0.361$, $h_f=14.7$ m of oil. (d) $\tau_w=26.1$ Pa, $u_{max}=1.63$ m/s. (e) 50 W. (f) $r=8.84$ mm.
>
> Doubling the diameter at the same flow would cut $\Delta p$ to 1/16 of this value (7.8 kPa).

## 4. The Darcy-Weisbach equation and head loss in a pipe

For turbulent flow the force balance of Section 3 still holds, but there is no closed-form velocity profile. The wall shear stress is instead expressed through a dimensionless **friction factor**, defined by

$$\tau_w=\frac{f}{8}\,\rho V^2$$

Substituting into $\Delta p=4\tau_wL/D$ gives the **Darcy-Weisbach equation**:

$$h_f=f\,\frac{L}{D}\,\frac{V^2}{2g},\qquad \Delta p=\rho g\,h_f=f\,\frac{L}{D}\,\frac{\rho V^2}{2}$$

*(PIPE Reviewer, Day 5 lesson, slide 48; Cengel and Cimbala, Ch. 8, Section 8-5)*

With $V=4Q/\pi D^2$ the same equation reads $h_f=\dfrac{8fLQ^2}{\pi^2gD^5}$: **head loss varies as $Q^2$ and as $D^{-5}$** when $f$ is held constant, so a small increase in diameter is very effective.

![[3.5-04-egl-hgl-uniform-pipe.png|560]]
*Fig. 4. In a constant-diameter pipe the energy grade line (EGL) and hydraulic grade line (HGL) are parallel and fall by $h_f$ over the length $L$. The gap between them is the velocity head $V^2/2g$. Standard textbook result.*

> [!info] Friction factors: Darcy, Fanning, hydraulic gradient
> - **Darcy (Moody) friction factor** $f$: the one in $h_f=f(L/D)V^2/2g$ and on the Moody chart. In this pack and on the board $f$ always means Darcy's.
> - **Fanning friction factor** $f_F=f/4=\tau_w/(\tfrac12\rho V^2)$, used in chemical-engineering texts with $h_f=4f_F(L/D)V^2/2g$.
> - **Hydraulic gradient** (slope of the HGL for a uniform pipe) $S=h_f/L=\dfrac{f}{D}\dfrac{V^2}{2g}$.
>
> $f$ is dimensionless and independent of the unit system.

> [!warning] Trap: which friction factor
> The PIPE Reviewer slide for the turbulent losses prints a second form with a factor 2 in front, $2fLV^2/gD$, which is the Fanning form $4f_F\,LV^2/2gD$ with $f_F$ written as $f$.[^morse] If a problem gives "$f=0.0045$" for a pipe of ordinary roughness, it is a Fanning value (Darcy would be 0.018). Check the magnitude: a Darcy $f$ for turbulent flow is between 0.008 and 0.1; a Fanning $f$ is between 0.002 and 0.025.

**Pressure drop and head loss.** The pressure drop in a horizontal pipe is always $\Delta p=\rho g h_f$; for a fluid of specific gravity $s$, $h_f$ in metres of that fluid is $\Delta p/(s\gamma_w)$. For gases the pressure drop is computed directly from the second form of Darcy's equation, with the density at mean conditions.

> [!tip] Quick fact
> In a pipe of fixed size and flow the head loss and the pressure drop are **proportional to length**: 40 kPa over 50 m means 96 kPa over 120 m. Head loss and pressure drop change from one pipe to another by the same factor only when the fluid is the same.

> [!example] Worked Example 4. Board-type quick problems on Darcy-Weisbach (original numbers, built on Section 4)
> **(a)** A 250 mm pipe carries 0.080 m$^3$/s of water with $f=0.025$. Find the hydraulic gradient.
> **(b)** A sharp-edged pipe entrance passes water at 8 m/s with $K=0.5$. Find the entrance loss.
> **(c)** The pressure drops by 180 kPa between two gauges on a horizontal, constant-diameter pipe carrying oil of specific gravity 0.85. Find the head loss.
> **(d)** The pressure drop is 36 kPa per 40 m. What is it over 130 m of the same pipe?
>
> **(a)** $V=\dfrac{0.080}{(\pi/4)(0.25)^2}=1.6297$ m/s. $S=\dfrac{f}{D}\dfrac{V^2}{2g}=\dfrac{0.025}{0.25}\cdot\dfrac{1.6297^2}{2(9.81)}=0.01354$ (13.5 m per km).
>
> **(b)** $h_m=K\dfrac{V^2}{2g}=0.5\,\dfrac{8^2}{2(9.81)}=1.631$ m.
>
> **(c)** The diameter is constant, so the velocity head does not change and the elevation is the same: $h_f=\dfrac{\Delta p}{s\,\gamma_w}=\dfrac{180}{0.85(9.81)}=21.59$ m of oil. Using $\gamma_w=9.807$ gives 21.59 m too (21.593 against 21.587); the habit changes only the fourth figure.
>
> **(d)** $\Delta p=36\left(\dfrac{130}{40}\right)=117$ kPa.
>
> > [!success] Answer
> > (a) 0.0135 (13.5 m/km). (b) 1.63 m. (c) 21.6 m of oil. (d) 117 kPa.

## 5. Turbulent flow: roughness, the Moody chart and the friction factor

### 5.1 Roughness

A real pipe wall is rough. The mean height of the wall projections is the **absolute roughness** $\varepsilon$; what matters is its ratio to the diameter, the **relative roughness** $\varepsilon/D$. A 1 mm roughness is serious in a 25 mm pipe ($\varepsilon/D=0.04$) and negligible in a 1 m pipe ($0.001$).

| Pipe material (new) | $\varepsilon$, mm | Pipe material (new) | $\varepsilon$, mm |
|---|---|---|---|
| Glass, drawn tubing, PVC, plastic | 0 to 0.0015 (smooth) | Galvanized iron | 0.15 |
| Copper and brass tubing | 0.0015 | Cast iron (asphalted 0.12) | 0.26 |
| Stainless steel | 0.002 | Concrete | 0.9 to 9 |
| Commercial and welded steel, wrought iron | 0.045 | Riveted steel | 0.9 to 9 |

*(Typical values as tabulated in Cengel and Cimbala, Ch. 8, Table 8-2; sources differ by 10 to 30 percent, and aged pipe is rougher than new pipe.)*

> [!tip] Quick fact
> Roughness matters only when it pokes through the thin **viscous sublayer** at the wall. At low $Re$ the sublayer is thick and a rough pipe behaves as a smooth one (**hydraulically smooth**); as $Re$ rises the sublayer thins, roughness takes over and $f$ stops depending on $Re$ (**fully rough**, also called fully turbulent). Between the two lies the **transitionally rough** range, where $f$ depends on both. That is the whole shape of the Moody chart.

### 5.2 The Moody chart

L. F. Moody (1944) plotted the friction factor against $Re$ for a family of relative roughnesses. It is the graphical form of the Colebrook equation of Section 5.3.

![[3.5-05-moody-chart.png|620]]
*Fig. 5. Moody chart computed from the Colebrook equation, with the laminar line $f=64/Re$. Curves are labelled by $\varepsilon/D$. The shaded critical zone has no reliable $f$. Standard textbook result (Cengel and Cimbala, Ch. 8, Figure 8-12).*

> [!note] Chart-reading workflow: friction factor from the Moody chart
> | To read $f$ | Move along |
> |---|---|
> | Locate $Re$ | the bottom axis (log scale) |
> | Locate $\varepsilon/D$ | the curve family on the right (interpolate between curves on a log scale) |
> | Read $f$ | the left axis, level with the point where the vertical line from $Re$ meets the curve |
>
> 1. Compute $V$ and $Re=VD/\nu$.
> 2. Compute $\varepsilon/D$ with both in the same unit.
> 3. If $Re<2300$ use $f=64/Re$ and ignore roughness.
> 4. Otherwise go up from $Re$ to the curve of $\varepsilon/D$ and read $f$ across.
> 5. At high $Re$ the curve is horizontal: the fully rough value $f=\left[-2\log_{10}\dfrac{\varepsilon/D}{3.7}\right]^{-2}$ needs no $Re$ at all.
>
> **Accuracy.** A chart read is good to about 5 percent. A choice list that spaces its options 3 percent apart needs the equation; the chart cannot separate them.

Friction factors from the Colebrook equation (Python), for use as a check on a chart reading:

| $\varepsilon/D$ | $Re=10^4$ | $Re=10^5$ | $Re=10^6$ | $Re=10^7$ | fully rough |
|---|---|---|---|---|---|
| 0 (smooth) | 0.0309 | 0.0180 | 0.0116 | 0.0081 | none |
| 0.0001 | 0.0310 | 0.0185 | 0.0134 | 0.0122 | 0.0120 |
| 0.001 | 0.0324 | 0.0222 | 0.0199 | 0.0197 | 0.0196 |
| 0.01 | 0.0431 | 0.0385 | 0.0380 | 0.0379 | 0.0379 |
| 0.05 | 0.0738 | 0.0718 | 0.0716 | 0.0716 | 0.0716 |

### 5.3 The Colebrook equation and its explicit approximations

The Colebrook-White equation (1939) joins the smooth-pipe and fully rough laws into one expression valid for the whole turbulent range, $Re>4000$:

$$\frac{1}{\sqrt f}=-2\log_{10}\left(\frac{\varepsilon/D}{3.7}+\frac{2.51}{Re\sqrt f}\right)$$

It is **implicit** in $f$. Two ways to solve it:

1. **Iterate.** Guess $f_0$ (0.02 is enough), substitute into the right-hand side, take $f_1=\left[\text{RHS}\right]^{-2}$ and repeat. The iteration is a contraction and converges in four or five passes to six figures.
2. **Use an explicit formula** for a first guess or a final answer.

> [!info] Explicit approximations to Colebrook
> - **Swamee-Jain (1976):** $f=\dfrac{0.25}{\left[\log_{10}\left(\dfrac{\varepsilon/D}{3.7}+\dfrac{5.74}{Re^{0.9}}\right)\right]^2}$, for $5000\le Re\le10^8$ and $10^{-6}\le\varepsilon/D\le10^{-2}$. Within 1 to 2 percent of Colebrook.
> - **Haaland (1983):** $\dfrac{1}{\sqrt f}=-1.8\log_{10}\left[\left(\dfrac{\varepsilon/D}{3.7}\right)^{1.11}+\dfrac{6.9}{Re}\right]$. Within about 2 percent.
> - **Blasius (smooth pipe, $Re<10^5$):** $f=0.316\,Re^{-1/4}$.
> - **Fully rough (von Karman):** $\dfrac{1}{\sqrt f}=-2\log_{10}\dfrac{\varepsilon/D}{3.7}$.
>
> *(Cengel and Cimbala, Ch. 8, Section 8-5; Swamee and Jain and Haaland as standard textbook results)*

![[3.5-06-colebrook-iteration.png|480]]
*Fig. 6. Convergence of the Colebrook iteration for Example 5 (start at $f_0=0.02$) compared with the two explicit formulas.*

![[3.5-07-explicit-formula-error.png|500]]
*Fig. 7. Percentage error of the Swamee-Jain and Haaland formulas against Colebrook for three roughnesses.*

Comparison at four conditions (Python):

| $Re$ | $\varepsilon/D$ | Colebrook | Swamee-Jain | Haaland |
|---|---|---|---|---|
| 5000 | 0.001 | 0.0385 | 0.0391 | 0.0386 |
| $10^5$ | 0.0003 | 0.01947 | 0.0195 | 0.0192 |
| $10^6$ | 0.00005 | 0.01265 | 0.01269 | 0.01252 |
| $10^7$ | 0.01 | 0.03791 | 0.03792 | 0.03799 |

> [!warning] Trap: Colebrook against the chart
> When a problem gives a friction factor outright ("$f=0.02$"), use it. When it gives roughness, the answer key was computed either from the chart (3 figures at best) or from Colebrook. Solve with Colebrook; the two agree within the chart's precision.

> [!example] Worked Example 5. Turbulent flow, Colebrook solved by iteration (original problem, built on Section 5)
> Water at 20 deg C flows at 30 L/s through 500 m of commercial steel pipe ($\varepsilon=0.045$ mm) of 150 mm inside diameter. Find the friction factor, the head loss, the pressure drop and the wall shear stress.
>
> **Basis:** horizontal pipe, $\nu=1.004\times10^{-6}$ m$^2$/s, $\rho=1000$ kg/m$^3$, $g=9.81$ m/s$^2$.
>
> **Step 1. Velocity and Reynolds number.**
>
> $V=\dfrac{Q}{A}=\dfrac{0.030}{(\pi/4)(0.150)^2}=1.6977$ m/s
>
> $Re=\dfrac{VD}{\nu}=\dfrac{1.6977(0.150)}{1.004\times10^{-6}}=2.536\times10^5$ (turbulent)
>
> **Step 2. Relative roughness.** $\varepsilon/D=0.045/150=0.00030$
>
> **Step 3. Colebrook iteration** (start $f_0=0.02$; $\varepsilon/3.7D=8.108\times10^{-5}$):
>
> | Pass | $f$ in | $2.51/(Re\sqrt f)$ | $f$ out |
> |---|---|---|---|
> | 1 | 0.020000 | $6.998\times10^{-5}$ | 0.017125 |
> | 2 | 0.017125 | $7.562\times10^{-5}$ | 0.017268 |
> | 3 | 0.017268 | $7.531\times10^{-5}$ | 0.017260 |
> | 4 | 0.017260 | $7.533\times10^{-5}$ | **0.017261** |
>
> Converged: $f=0.01726$. Explicit checks: Swamee-Jain 0.01734 (+0.5 percent), Haaland 0.01707 (-1.1 percent). Moody chart read: about 0.017.
>
> **Step 4. Darcy-Weisbach.**
>
> $h_f=f\dfrac{L}{D}\dfrac{V^2}{2g}=0.017261\left(\dfrac{500}{0.150}\right)\dfrac{1.6977^2}{2(9.81)}=0.017261(3333.3)(0.14689)=8.452$ m
>
> $\Delta p=\rho g h_f=1000(9.81)(8.452)=82.9$ kPa
>
> **Step 5. Wall shear stress.** $\tau_w=\dfrac{f}{8}\rho V^2=\dfrac{0.017261}{8}(1000)(1.6977)^2=6.22$ Pa
>
> **Sanity checks.** The fully rough limit at $\varepsilon/D=0.0003$ is $f=0.01494$; the actual $f$ is 16 percent higher because $Re$ is not yet high enough, so the flow is **transitionally rough**. A smooth pipe at this $Re$ would have $f=0.0148$, so the roughness raises the loss by 17 percent. Using the Swamee-Jain $f$ gives $h_f=8.49$ m, 0.5 percent high.
>
> > [!success] Answer
> > $Re=2.54\times10^5$, $f=0.01726$, $h_f=8.45$ m, $\Delta p=82.9$ kPa, $\tau_w=6.22$ Pa.
>
> With $\gamma=9.807$ kN/m$^3$ instead of 9.81 the pressure drop is 82.88 kPa, a 0.03 percent change that never changes a choice.

## 6. Empirical pipe formulas: Hazen-Williams and Manning

Before Colebrook, engineers fitted power laws to measurements on water mains and sewers. They are still the working equations of waterworks and drainage design and appear in board problems because they need no viscosity, no iteration and no Reynolds number.

> [!info] Hazen-Williams formula (water, full circular pipes)
> $$V=0.849\,C\,R_h^{0.63}\,S^{0.54}\quad(\text{SI: }V\text{ in m/s},\,R_h\text{ in m})$$
>
> For a full circular pipe $R_h=D/4$, $S=h_f/L$ and this is equivalent to
>
> $$h_f=\frac{10.67\,L\,Q^{1.852}}{C^{1.852}\,D^{4.87}}\qquad(Q\text{ in m}^3/\text{s},\,D,L\text{ in m})$$
>
> $C$ is the **Hazen-Williams coefficient**, a roughness index: **higher $C$ means a smoother pipe**. Typical values: new cast iron 130, old cast iron 100, new welded steel 120, concrete 120 to 140, copper 130 to 140, asbestos-cement 140, PVC and plastic 150.
>
> In English units $V=1.318\,C\,R_h^{0.63}S^{0.54}$ with $V$ in ft/s and $R_h$ in ft.
>
> Limits: water near ambient temperature, turbulent flow, $D\ge50$ mm, $V\le3$ m/s. It is dimensionally inhomogeneous, so the constants change with the unit system.

> [!info] Manning formula (pipes and channels)
> $$V=\frac{1}{n}\,R_h^{2/3}\,S^{1/2}\quad(\text{SI})$$
>
> For a full circular pipe $h_f=\dfrac{10.29\,n^2\,Q^2\,L}{D^{16/3}}$. Typical $n$: 0.011 to 0.013 for smooth concrete or clay, 0.013 for ordinary concrete and cast iron, 0.015 to 0.017 for rougher concrete or corrugated metal. Manning is equivalent to the Darcy form with $f=\dfrac{8\,g\,n^2}{R_h^{1/3}}$, so the effective $f$ rises as the pipe gets smaller.
>
> It is the standard formula for **gravity flow** in sewers and open channels ([[Open Channel Flow and Flow Measurement]]); for pressure pipes the Hazen-Williams or Darcy form is used.

> [!tip] Quick fact
> The exponents tell how fast head loss grows: $h_f\propto Q^{1.852}$ in Hazen-Williams, $\propto Q^2$ in Darcy and Manning, and $\propto D^{-4.87}$, $D^{-5}$ and $D^{-5.33}$ respectively. A reviewer problem that gives $C$ or $n$ instructs the formula; one that gives $f$ or $\varepsilon$ instructs Darcy.

![[3.5-08-hazen-williams-vs-darcy.png|520]]
*Fig. 8. The same 300 mm, 1000 m pipe analysed by the three formulas of Example 6. The curves differ because each constant stands for a different assumed condition of the pipe wall.*

> [!example] Worked Example 6. Hazen-Williams, Manning and Darcy compared (original problem, built on Section 6)
> A 300 mm pipe, 1000 m long, carries water. (a) Find the head loss at 0.10 m$^3$/s by Hazen-Williams with $C=120$. (b) Find the flow when the head loss is limited to 10 m. (c) Compare with Darcy-Weisbach (Colebrook, $\varepsilon=0.15$ mm, 20 deg C) and with Manning ($n=0.013$). (d) A full 600 mm concrete pipe with $n=0.013$ runs at slope $S=0.002$: find $Q$.
>
> **(a)** $h_f=\dfrac{10.67(1000)(0.10)^{1.852}}{120^{1.852}(0.30)^{4.87}}=7.446$ m, so $S=0.007446$. The velocity is $V=0.10/[(\pi/4)(0.30)^2]=1.415$ m/s. Check by the velocity form: $V=0.849(120)(0.075)^{0.63}(0.007446)^{0.54}=1.413$ m/s.
>
> **(b)** Solve for $Q$: $Q=\left[\dfrac{h_fC^{1.852}D^{4.87}}{10.67L}\right]^{1/1.852}=\left[\dfrac{10(120)^{1.852}(0.30)^{4.87}}{10.67(1000)}\right]^{0.54}=0.1173$ m$^3$/s.
>
> **(c)** Darcy: $Re=\dfrac{1.4147(0.30)}{1.004\times10^{-6}}=4.23\times10^5$; $\varepsilon/D=0.0005$; Colebrook gives $f=0.01782$; $h_f=0.01782\left(\dfrac{1000}{0.30}\right)\dfrac{1.4147^2}{2(9.81)}=6.06$ m.
>
> Manning: $h_f=\dfrac{10.29(0.013)^2(0.10)^2(1000)}{(0.30)^{5.333}}=10.69$ m.
>
> **(d)** $R_h=D/4=0.15$ m, $A=0.2827$ m$^2$. $Q=\dfrac{1}{n}AR_h^{2/3}S^{1/2}=\dfrac{1}{0.013}(0.2827)(0.15)^{2/3}(0.002)^{1/2}=0.2746$ m$^3$/s, $V=0.971$ m/s. Equivalent Darcy factor $f=8gn^2/R_h^{1/3}=8(9.81)(0.013)^2/0.15^{1/3}=0.0250$.
>
> > [!success] Answer
> > (a) 7.45 m. (b) 0.117 m$^3$/s. (c) Darcy 6.06 m, Manning 10.7 m. (d) 0.275 m$^3$/s.
>
> The spread (6.1, 7.4, 10.7 m) is the difference between a clean steel pipe, an assumed fairly smooth main and a sewer-grade concrete pipe. Changing $C$ from 120 to 100 raises (a) to 10.44 m; changing it to 140 lowers it to 5.60 m.

## 7. Non-circular conduits and partly full pipes

The mechanics of Section 4 apply to any cross-section if the diameter is replaced by a **hydraulic diameter**. The pressure drop over a length $L$ balances the wall shear acting on the wetted perimeter $P$: $\Delta p\,A=\tau_w\,P\,L$, and this gives the same Darcy form with $D_h$ in place of $D$.

> [!info] Hydraulic radius and hydraulic diameter
> **Hydraulic radius:** $R_h=\dfrac{A}{P_{wetted}}$ (flow area divided by wetted perimeter), in m.
>
> **Hydraulic diameter:** $D_h=4R_h=\dfrac{4A}{P_{wetted}}$.
>
> For a circle flowing full, $D_h=D$ and $R_h=D/4$. Then, for any section running full of fluid:
>
> $$h_f=f\frac{L}{D_h}\frac{V^2}{2g},\qquad Re=\frac{VD_h}{\nu}=\frac{4VR_h}{\nu}$$
>
> *(PIPE Reviewer, Day 5 lesson, slide 36; Cengel and Cimbala, Ch. 8, Section 8-5)*

![[3.5-09-hydraulic-diameter-shapes.png|620]]
*Fig. 9. Hydraulic diameter of common sections: circle $D$; rectangle $2ab/(a+b)$; annulus $D_o-D_i$; equilateral triangle of side $a$, $a/\sqrt3$; partly full pipe $4A/P_{wetted}$. For a partly full pipe or an open channel the free surface is **not** part of the wetted perimeter.*

> [!warning] Trap: what "wetted perimeter" includes
> In a **closed** conduit running full, every wall is wetted: a rectangle of $a\times b$ has $P=2(a+b)$. In a **partly full** pipe or an open flume the free surface carries no wall shear and is excluded: a flume of width $b$ with water depth $y$ has $P=b+2y$. A half-full circular pipe has $R_h=D/4$, the same as the full pipe.

> [!tip] Quick fact
> The hydraulic-diameter method is accurate for turbulent flow in compact shapes (square, rectangle up to about 4:1, annulus of moderate ratio) to within a few percent for $f$. For **laminar** flow in non-circular ducts it is only approximate, because the constant in $f=C/Re$ depends on the shape (56.9 for a square duct against 64 for a circle). Boards use $D_h$ with the circular formulas and accept the error.

> [!example] Worked Example 7. Non-circular and partly full conduits (original problem, built on Section 7)
> **(a)** Water at 20 deg C flows at 0.15 m$^3$/s through a horizontal duct of equilateral triangular section, 0.40 m on a side and 50 m long, with $f=0.02$. Find $R_h$, $D_h$, $Re$ and $h_f$.
> **(b)** Air at 20 deg C ($\rho=1.2$ kg/m$^3$, $\mu=1.81\times10^{-5}$ Pa$\cdot$s) moves at 8 m/s in a 0.40 m by 0.25 m galvanized sheet-metal duct ($\varepsilon=0.09$ mm), 20 m long. Find the pressure drop.
> **(c)** A 0.60 m pipe is filled to a depth of 0.20 m. Find the hydraulic radius.
>
> **(a)** $A=\dfrac{\sqrt3}{4}a^2=\dfrac{\sqrt3}{4}(0.40)^2=0.06928$ m$^2$; $P=3a=1.200$ m.
>
> $R_h=\dfrac{A}{P}=0.05774$ m; $D_h=4R_h=0.2309$ m.
>
> $V=\dfrac{Q}{A}=\dfrac{0.15}{0.06928}=2.165$ m/s; $Re=\dfrac{2.165(0.2309)}{1.004\times10^{-6}}=4.98\times10^5$ (turbulent).
>
> $h_f=0.02\left(\dfrac{50}{0.2309}\right)\dfrac{2.165^2}{2(9.81)}=1.035$ m.
>
> **(b)** $A=0.40(0.25)=0.100$ m$^2$; $P=2(0.40+0.25)=1.30$ m; $D_h=\dfrac{4(0.100)}{1.30}=0.3077$ m (equal to $2ab/(a+b)$).
>
> $Re=\dfrac{\rho VD_h}{\mu}=\dfrac{1.2(8)(0.3077)}{1.81\times10^{-5}}=1.63\times10^5$; $\varepsilon/D_h=0.09/307.7=0.000292$.
>
> Colebrook (iterated): $f=0.01813$.
>
> $\Delta p=f\dfrac{L}{D_h}\dfrac{\rho V^2}{2}=0.01813\left(\dfrac{20}{0.3077}\right)\dfrac{1.2(8)^2}{2}=45.2$ Pa. The flow is 0.80 m$^3$/s.
>
> **(c)** The segment of depth $y=0.20$ m in a circle of radius $R=0.30$ m: $\cos(\theta/2)=(R-y)/R=0.3333$, $\theta=141.06$ deg $=2.462$ rad.
>
> $A=\dfrac{R^2}{2}(\theta-\sin\theta)=\dfrac{0.09}{2}(2.462-0.6285)=0.08250$ m$^2$; $P=R\theta=0.7386$ m (arc only).
>
> $R_h=\dfrac{0.08250}{0.7386}=0.1117$ m; $D_h=0.4468$ m.
>
> > [!success] Answer
> > (a) $R_h=0.0577$ m, $D_h=0.231$ m, $Re=4.98\times10^5$, $h_f=1.04$ m. (b) $\Delta p=45.2$ Pa (about 4.6 mm of water). (c) $R_h=0.112$ m.

## 8. Minor losses

Valves, bends, fittings, entrances, exits and changes of section disturb the flow and produce losses concentrated near the fitting. They are called **minor** because in a long pipe they are small against the friction loss; in a short run with many fittings they can dominate.

> [!info] Minor loss and loss coefficient
> The head loss through a fitting is proportional to the velocity head:
>
> $$h_m=K\,\frac{V^2}{2g}\qquad\left(\Delta p_m=K\frac{\rho V^2}{2}\right)$$
>
> $K$ is the **loss coefficient** of the fitting, dimensionless, found by experiment. $V$ is the mean velocity **in the pipe at the fitting** (the smaller section for a contraction or an expansion, unless the chart states otherwise).
>
> *(PIPE Reviewer, Day 5 lesson, slide 49; Cengel and Cimbala, Ch. 8, Section 8-6)*

> [!tip] Quick fact
> The reviewer instructs: **if $K$ is not stated, take $K=0.5$**.[^k05] That is the sharp-edged pipe entrance, the commonest minor loss in a board problem. A pipe discharging into a tank or the atmosphere takes $K=1.0$ at the **exit**: the whole velocity head is lost to the receiving fluid.

![[3.5-10-minor-loss-geometries.png|640]]
*Fig. 10. Loss coefficients of the entrance and exit shapes used most often. Typical textbook values (Cengel and Cimbala, Ch. 8, Table 8-4).*

| Fitting | $K$ (typical) |
|---|---|
| Pipe entrance, sharp-edged | 0.5 |
| Pipe entrance, re-entrant (inward projecting) | 0.8 |
| Pipe entrance, slightly rounded | 0.2 |
| Pipe entrance, well-rounded (bellmouth) | 0.03 to 0.1 |
| Pipe exit into reservoir or atmosphere | 1.0 |
| 90 degree elbow, flanged regular / threaded regular | 0.3 / 1.5 |
| 90 degree elbow, flanged long radius | 0.2 |
| 45 degree elbow, threaded | 0.4 |
| Tee, flow through run (threaded) | 0.9 |
| Tee, flow into branch (threaded) | 2.0 |
| Gate valve, fully open | 0.2 |
| Globe valve, fully open | 10 |
| Angle valve, fully open | 5 |
| Ball valve, fully open | 0.05 |
| Swing check valve, forward flow | 2.0 |

*(Typical values; the K values of a fitting depend on size and make, and the source of the problem governs.)*

**Sudden enlargement.** Applying the momentum equation across a sudden expansion and neglecting wall friction gives the **Borda-Carnot** loss, exact in form:

$$h_m=\frac{(V_1-V_2)^2}{2g}=\left(1-\frac{A_1}{A_2}\right)^2\frac{V_1^2}{2g}$$

with $V_1$ the velocity in the smaller pipe. Because the loss is a drop in energy, the pressure rise across the expansion is less than the Bernoulli prediction.

**Sudden contraction.** The stream contracts to a vena contracta in the smaller pipe and then re-expands; one common correlation is $K_c\approx0.5\left(1-\dfrac{A_2}{A_1}\right)^{0.75}$ on the velocity $V_2$ in the small pipe.[^kcorr]

**Equivalent length.** A minor loss $K$ is equivalent to a length of straight pipe $L_e$ with the same loss:

$$f\,\frac{L_e}{D}\,\frac{V^2}{2g}=K\,\frac{V^2}{2g}\quad\Rightarrow\quad L_e=\frac{K\,D}{f}$$

Total effective length is $L+\sum L_e$, so a pipe with fittings is analysed as a longer straight pipe. The equivalent length depends on the pipe through $D/f$.

> [!example] Worked Example 8. Sudden enlargement, contraction and equivalent length (original problem, built on Section 8)
> **(a)** Water at 4.0 m/s in a 100 mm pipe enters a 200 mm pipe through a sudden enlargement. Find the head loss and the actual pressure rise.
> **(b)** Water leaves a 200 mm pipe through a sudden contraction into a 100 mm pipe at 4.0 m/s (the velocity in the small pipe). Find the head loss.
> **(c)** Find the equivalent length of a regular 90 degree elbow ($K=0.9$) in a 75 mm pipe with $f=0.0191$ and in a 200 mm pipe with $f=0.016$.
>
> **(a)** $V_2=V_1\left(\dfrac{A_1}{A_2}\right)=4.0\left(\dfrac{100}{200}\right)^2=1.0$ m/s.
>
> $K=\left(1-\dfrac{A_1}{A_2}\right)^2=(1-0.25)^2=0.5625$; $h_m=0.5625\dfrac{4.0^2}{2(9.81)}=0.4587$ m. Check by Borda: $\dfrac{(4-1)^2}{2(9.81)}=0.4587$ m.
>
> Ideal (Bernoulli) pressure rise: $\rho\dfrac{V_1^2-V_2^2}{2}=1000\dfrac{16-1}{2}=7.50$ kPa. Actual rise: $7.50-\rho gh_m=7.50-1000(9.81)(0.4587)/1000=7.50-4.50=3.00$ kPa. **The loss absorbs 60 percent of the ideal pressure recovery.**
>
> **(b)** $V_1=4.0(100/200)^2=1.0$ m/s. $K_c=0.5(1-0.25)^{0.75}=0.4030$; $h_m=0.4030\dfrac{4.0^2}{2(9.81)}=0.3286$ m.
>
> **(c)** $L_e=\dfrac{KD}{f}=\dfrac{0.9(0.075)}{0.0191}=3.53$ m in the 75 mm pipe; $\dfrac{0.9(0.200)}{0.016}=11.25$ m in the 200 mm pipe.
>
> > [!success] Answer
> > (a) 0.459 m; actual pressure rise 3.0 kPa against an ideal 7.5 kPa. (b) 0.329 m. (c) 3.5 m and 11.3 m.
>
> The same elbow counts as 47 pipe diameters in the first pipe and 56 in the second. Equivalent-length tables are given in diameters for that reason.

## 9. The single pipe: energy equation and the three problem types

Write the energy equation between the free surfaces (or the two sections) of a pipe system with all the losses on the right:

$$\frac{p_1}{\gamma}+\frac{V_1^2}{2g}+z_1+h_{pump}=\frac{p_2}{\gamma}+\frac{V_2^2}{2g}+z_2+h_f+\sum h_m$$

*(PIPE Reviewer, Day 5 lesson, slides 44-47)*

For two reservoirs open to the atmosphere with negligible surface velocity and no pump, $p_1=p_2=0$ and $V_1\approx V_2\approx0$, so the elevation difference $H$ is entirely spent on losses, and with the exit loss counted as a minor loss ($K=1.0$):

$$H=\left(f\frac{L}{D}+\sum K\right)\frac{V^2}{2g}$$

![[3.5-11-egl-hgl-with-minor-losses.png|620]]
*Fig. 11. Energy and hydraulic grade lines for the system of Example 10. Friction lowers both lines along the pipe; each fitting is a step; the EGL ends at the downstream reservoir surface after the exit loss. Standard textbook construction.*

> [!info] Three types of single-pipe problem
> | Type | Known | Unknown | Method |
> |---|---|---|---|
> | 1 | $Q$ (or $V$), $D$, $L$, $\varepsilon$, fluid | $h_f$ or $\Delta p$ | Direct: $Re$, then $f$, then Darcy |
> | 2 | $h_f$ (or $H$), $D$, $L$, $\varepsilon$, fluid | $Q$ or $V$ | Iterate: guess $f$, get $V$, get $Re$, new $f$ |
> | 3 | $h_f$ (or $H$), $Q$, $L$, $\varepsilon$, fluid | $D$ | Iterate: guess $f$, get $D$, get $Re$, new $f$ |
>
> Type 1 is Example 5. In types 2 and 3 the Reynolds number cannot be found at the start because it depends on the unknown, so the friction factor is **guessed** and the loop is closed. $f$ changes little between passes (the Colebrook curve is flat at high $Re$), so two or three passes give three figures.

**Type 2.** From $h_f=f\dfrac{L}{D}\dfrac{V^2}{2g}$: $V=\sqrt{\dfrac{2gDh_f}{fL}}$. Guess $f$ (0.02), compute $V$, $Re$, a new $f$ from Colebrook, repeat. (With minor losses: $V=\sqrt{2gH/(fL/D+\sum K)}$.)

**Type 3.** From $h_f=\dfrac{8fLQ^2}{\pi^2gD^5}$: $D=\left(\dfrac{8fLQ^2}{\pi^2g\,h_f}\right)^{1/5}$. Guess $f$, compute $D$, $Re=4Q/(\pi D\nu)$, a new $f$, repeat. Because $D$ enters as the fifth root, a poor guess of $f$ hardly matters. The result is then rounded **up** to the next commercial size.

> [!example] Worked Example 9. Flow rate and diameter from the head loss (original problems, built on Section 9)
> **(a)** Type 2. A 100 mm commercial steel pipe ($\varepsilon=0.045$ mm), 200 m long, has a head loss of 15 m of water (20 deg C). Find the flow.
> **(b)** Type 3. What diameter of cast iron pipe ($\varepsilon=0.26$ mm) carries 0.050 m$^3$/s of water at 20 deg C over 300 m with a head loss of 8 m?
>
> **(a)** $\varepsilon/D=0.00045$. Iterate (Colebrook solved at each pass):
>
> | Pass | $f$ used | $V=\sqrt{2gDh_f/fL}$, m/s | $Re$ | $f$ new |
> |---|---|---|---|---|
> | 1 | 0.02000 | 2.7125 | $2.702\times10^5$ | 0.018070 |
> | 2 | 0.018070 | 2.8537 | $2.842\times10^5$ | 0.017997 |
> | 3 | 0.017997 | 2.8595 | $2.848\times10^5$ | 0.017994 |
> | 4 | 0.017994 | 2.8597 | $2.848\times10^5$ | 0.017994 |
>
> $V=2.860$ m/s; $Q=VA=2.860\left[\dfrac{\pi}{4}(0.100)^2\right]=0.02246$ m$^3$/s. The explicit Swamee-Jain flow formula gives 22.46 L/s, the same.
>
> **(b)** Guess $f=0.02$: $D=\left[\dfrac{8(0.02)(300)(0.050)^2}{\pi^2(9.81)(8)}\right]^{1/5}=0.1730$ m.
>
> | Pass | $f$ used | $D$, m | $Re=4Q/\pi D\nu$ | $f$ new |
> |---|---|---|---|---|
> | 1 | 0.02000 | 0.17299 | $3.665\times10^5$ | 0.022345 |
> | 2 | 0.022345 | 0.17687 | $3.585\times10^5$ | 0.022245 |
> | 3 | 0.022245 | 0.17671 | $3.588\times10^5$ | 0.022249 |
>
> $D=0.1767$ m, $V=2.039$ m/s, $\varepsilon/D=0.00147$. The Swamee-Jain explicit diameter formula gives 0.1811 m (2.5 percent high). The **commercial size is 200 mm**; check: $V=1.592$ m/s, $Re=3.17\times10^5$, $f=0.02172$, $h_f=4.21$ m, so the 200 mm pipe has about half the allowed loss.
>
> > [!success] Answer
> > (a) $Q=22.5$ L/s ($V=2.86$ m/s). (b) $D=176.7$ mm, so use the next larger size, 200 mm ($h_f=4.2$ m).
>
> The large drop from 8 m to 4.2 m for a 13 percent larger diameter is the $D^{-5}$ law: $(0.2/0.1767)^5=1.86$.

> [!example] Worked Example 10. Two reservoirs with fittings (original problem, built on Sections 8 and 9)
> Two reservoirs differ in surface level by 12 m. They are joined by 80 m of 75 mm steel pipe ($\varepsilon=0.046$ mm) with a sharp-edged entrance, two regular elbows ($K=0.9$ each), a gate valve ($K=0.2$) and a submerged exit. Find the flow of water at 20 deg C.
>
> **Basis:** $\sum K=0.5+2(0.9)+0.2+1.0=3.5$; $\varepsilon/D=0.000613$.
>
> $12=\left(f\dfrac{80}{0.075}+3.5\right)\dfrac{V^2}{2(9.81)}$, so $V=\sqrt{\dfrac{2(9.81)(12)}{1066.7f+3.5}}$.
>
> | Pass | $f$ used | $V$, m/s | $Re$ | $f$ new |
> |---|---|---|---|---|
> | 1 | 0.02000 | 3.0791 | $2.300\times10^5$ | 0.019167 |
> | 2 | 0.019167 | 3.1357 | $2.342\times10^5$ | 0.019141 |
> | 3 | 0.019141 | 3.1375 | $2.344\times10^5$ | 0.019140 |
>
> $V=3.1376$ m/s, $f=0.01914$, $Q=VA=3.1376\left[\dfrac{\pi}{4}(0.075)^2\right]=0.01386$ m$^3$/s.
>
> **Split of the head.** $V^2/2g=0.5018$ m. Friction: $f\dfrac{L}{D}\dfrac{V^2}{2g}=20.416(0.5018)=10.24$ m. Minor losses: $3.5(0.5018)=1.76$ m. Total 12.00 m. The fittings are equivalent to $L_e=\sum K\,D/f=3.5(0.075)/0.01914=13.7$ m of pipe.
>
> **Ignoring the fittings** would give $V=3.396$ m/s and $Q=15.0$ L/s, **8 percent too high**.
>
> > [!success] Answer
> > $Q=13.9$ L/s ($V=3.14$ m/s, $f=0.0191$); friction 10.24 m, fittings 1.76 m.
>
> The velocity head at the exit (1.0 $V^2/2g$ = 0.50 m) is the largest single minor loss, and it is often forgotten when the problem says only "discharges into a tank".

## 10. Pipes in series and in parallel

![[3.5-12-series-parallel.png|600]]
*Fig. 12. Pipes in series carry one flow and add their losses; pipes in parallel share one head loss and add their flows. Standard textbook result (PIPE Reviewer, Day 5 lesson, slide 50).*

> [!info] Series and parallel rules
> **Series** (pipes end to end): the same $Q$ passes through every pipe, and the losses add:
>
> $$Q_1=Q_2=Q_3,\qquad h_{f,total}=h_{f1}+h_{f2}+h_{f3}\;(+\sum h_m)$$
>
> **Parallel** (pipes between the same two junctions A and B): the head loss from A to B is the same in every branch, and the flows add:
>
> $$h_{f1}=h_{f2}=h_{f3}=h_{f,AB},\qquad Q=Q_1+Q_2+Q_3$$
>
> *(PIPE Reviewer, Day 5 lesson, slide 50)*

**Series: equivalent pipe.** If $f$ is taken equal in all pipes (the board's usual simplification), the series system has the same loss as one pipe of diameter $D_0$ and length

$$L_{eq}=\sum_i L_i\left(\frac{D_0}{D_i}\right)^5$$

because $h_f\propto fLQ^2/D^5$ and $Q$ is common.

**Parallel: flow split.** With $f$ fixed, $h_f=\dfrac{8fL}{\pi^2gD^5}Q^2=k\,Q^2$, so each branch carries $Q_i=\sqrt{h_f/k_i}$. The split is in the proportion $Q_i\propto\sqrt{D_i^5/(f_iL_i)}$. Set $h_f$ so that $\sum Q_i$ equals the supply. With Colebrook the $f$ of each branch depends on its own $Q$, and the head loss is found by trial.

> [!warning] Trap: do not add head losses in parallel, and do not add flows in series
> The classic slips: adding the branch losses of a parallel system (only **one** branch loss applies), or splitting the flow equally by the number of pipes. The larger, shorter pipe carries more.

> [!example] Worked Example 11. Pipes in series (original problem, built on Section 10)
> Three steel pipes ($\varepsilon=0.045$ mm) are joined in series: 400 m of 200 mm, 300 m of 150 mm and 200 m of 100 mm. (a) Find the total head loss at 0.040 m$^3$/s of water at 20 deg C. (b) Find the flow when the available head is 50 m. (c) Find the length of 100 mm pipe equivalent to the whole line when $f$ is taken equal in all pipes.
>
> **(a)** Each pipe, with Colebrook:
>
> | Pipe | $V$, m/s | $Re$ | $\varepsilon/D$ | $f$ | $h_f$, m |
> |---|---|---|---|---|---|
> | 400 m, 200 mm | 1.2732 | $2.536\times10^5$ | 0.000225 | 0.016758 | 2.769 |
> | 300 m, 150 mm | 2.2635 | $3.382\times10^5$ | 0.000300 | 0.016788 | 8.768 |
> | 200 m, 100 mm | 5.0930 | $5.073\times10^5$ | 0.000450 | 0.017331 | 45.824 |
> | Total | | | | | **57.36** |
>
> **(b)** The loss is a function of $Q$ and the $f$ of each pipe changes with $Q$, so solve by trial: at 0.0373 m$^3$/s the three losses add to 50.0 m. (With the loss law $h_f\propto Q^2$ as a first guess, $0.040\sqrt{50/57.36}=0.0373$ m$^3$/s, which is already correct to three figures because the $f$ values hardly move.)
>
> **(c)** With equal $f$: $L_{eq}=400\left(\dfrac{100}{200}\right)^5+300\left(\dfrac{100}{150}\right)^5+200=12.5+39.5+200=252.0$ m of 100 mm pipe. The 100 mm section is only a fifth of the length yet carries **80 percent of the loss**.
>
> > [!success] Answer
> > (a) 57.4 m. (b) $Q=37.3$ L/s. (c) $L_{eq}=252$ m of 100 mm pipe.
>
> The smallest pipe controls a series line: replacing it by a 150 mm pipe would cut the total loss far more than lengthening or enlarging any other.

> [!example] Worked Example 12. Pipes in parallel (original problem, built on Section 10)
> A flow of 0.060 m$^3$/s of water at 20 deg C divides between two steel pipes ($\varepsilon=0.045$ mm) joining the same two junctions: pipe 1 is 600 m of 200 mm, pipe 2 is 900 m of 150 mm. Find the flow in each and the head loss between the junctions, (a) with Colebrook and (b) with $f=0.02$ in both.
>
> **(a)** Trial on the common head loss $h_f$ until $Q_1+Q_2=0.060$ (Colebrook at each branch flow):
>
> | Pipe | $Q$, m$^3$/s | $V$, m/s | $Re$ | $f$ |
> |---|---|---|---|---|
> | 1 | 0.04360 | 1.388 | $2.765\times10^5$ | 0.016591 |
> | 2 | 0.01640 | 0.928 | $1.386\times10^5$ | 0.018565 |
>
> The common head loss is $h_f=4.887$ m. Check pipe 1: $0.016591\left(\dfrac{600}{0.200}\right)\dfrac{1.388^2}{2(9.81)}=4.887$ m.
>
> **(b)** With $f=0.02$: $k_i=\dfrac{8fL_i}{\pi^2gD_i^5}$; $Q_1:Q_2=\sqrt{\dfrac{0.2^5}{600}}:\sqrt{\dfrac{0.15^5}{900}}=2.514:1$, so $Q_1=0.04293$ and $Q_2=0.01707$ m$^3$/s, and $h_f=5.71$ m.
>
> > [!success] Answer
> > (a) $Q_1=43.6$ L/s, $Q_2=16.4$ L/s, $h_f=4.89$ m. (b) $Q_1=42.9$ L/s, $Q_2=17.1$ L/s, $h_f=5.71$ m.
>
> Taking $f$ equal in both branches (when neither $\varepsilon$ nor $\nu$ is given) shifts the split by under 2 percent and the head loss by 17 percent. The split is insensitive to $f$; the absolute head loss is not.

## 11. Branching pipes and the three-reservoir problem

When a pipe divides at a junction and the branches end in different reservoirs, the flows are found from two conditions that must hold at the same time:

1. **Continuity at the junction:** the flow into J equals the flow out, $\sum Q=0$ with inflows positive.
2. **A single piezometric head $h_J$ at the junction** (the HGL elevation at J, $h_J=z_J+p_J/\gamma$), common to every pipe that meets there. Each pipe then has the head loss $h_{fi}=|z_i-h_J|$, from which its flow follows.

![[3.5-13-three-reservoir.png|620]]
*Fig. 13. Three reservoirs joined at a junction J. The right-hand plot shows the net inflow to J against the trial junction head; the root is the answer (Example 13).*

**Procedure (trial of $h_J$).**

1. Assume $h_J$, usually between the highest and lowest reservoir levels.
2. Compute the flow in each pipe from $h_{fi}=|z_i-h_J|$: $Q_i=A_i\sqrt{\dfrac{2gD_i|z_i-h_J|}{f_iL_i}}$. Flow runs **toward** J from a reservoir whose level is above $h_J$, and **away** from J into one whose level is below.
3. Add the signed flows. If more flows into J than out, the assumed $h_J$ is too low; raise it. If more flows out, lower it.
4. Repeat until $\sum Q$ is zero. Interpolate between two trials.

> [!tip] Quick fact
> The middle reservoir B decides the case. First test $h_J=z_B$: if with that head the pipe flows from the top reservoir into J **exceed** the flow out to the bottom one, water must also go into B (so $h_J>z_B$); if they fall **short**, B must feed J (so $h_J<z_B$). Starting with the right direction saves a wrong trial.

> [!example] Worked Example 13. Three-reservoir problem (original problem, built on Section 11)
> Reservoir A (surface 100 m), B (80 m) and C (60 m) are joined at J by pipe 1 (A to J, 2000 m, 300 mm), pipe 2 (J to B, 1500 m, 200 mm) and pipe 3 (J to C, 1000 m, 250 mm). Take $f=0.02$ in all three. Find the flow in each pipe.
>
> **Basis:** minor losses neglected; flow in pipe $i$: $Q_i=A_i\sqrt{2gD_i\,\Delta h/(fL_i)}$.
>
> **Test B first.** At $h_J=80$ m: $Q_1=0.1213$ m$^3$/s from A, $Q_3=0.1087$ m$^3$/s to C, and pipe 2 carries nothing. Inflow exceeds outflow by 0.0126 m$^3$/s, so $h_J$ must rise above 80 m and B receives water.
>
> | Trial $h_J$, m | $Q_1$ (in), L/s | $Q_2$ (in $+$, out $-$), L/s | $Q_3$ (out $-$), L/s | $\sum Q$, L/s |
> |---|---|---|---|---|
> | 75 | $+135.6$ | $+25.4$ | $-94.2$ | $+66.8$ |
> | 80 | $+121.3$ | $0.0$ | $-108.7$ | $+12.5$ |
> | 85 | $+105.0$ | $-25.4$ | $-121.6$ | $-41.9$ |
> | **80.62** | $+119.4$ | $-9.0$ | $-110.4$ | **0.0** |
>
> The root, by interpolation and refinement, is $h_J=80.62$ m.
>
> **Check.** $Q_1=119.4$ L/s $=Q_2+Q_3=9.0+110.4$ L/s.
>
> **Colebrook version** ($\varepsilon=0.26$ mm, 20 deg C, $f$ found separately in each pipe): $h_J=80.87$ m, $Q_1=119.7$ L/s, $Q_2=9.6$ L/s into B, $Q_3=110.1$ L/s into C, with $f_1=0.01962$, $f_2=0.02425$, $f_3=0.02035$. The answer changes by about 0.3 percent.
>
> > [!success] Answer
> > $h_J=80.62$ m. Pipe 1: 119.4 L/s from A. Pipe 2: 9.0 L/s **to** B. Pipe 3: 110.4 L/s to C.
>
> If B were at 95 m (above the junction head of the first case), the same procedure gives $h_J=87.44$ m, and **B feeds the junction**: pipe 1 delivers 96.1 L/s, pipe 2 delivers 31.2 L/s and pipe 3 carries 127.3 L/s to C.

> [!note] Pump and branch systems
> A branch with a pump adds the pump head to $h_J$ at the junction side. For a problem with an unknown reservoir level or an unknown diameter the same two conditions apply; three equations (two pipe heads and continuity) in three unknowns.

## 12. Pipe networks: the Hardy Cross method in brief

A network of loops cannot be solved branch by branch. The **Hardy Cross method** (1936) corrects an assumed set of flows loop by loop until the two network conditions are met:

1. **Continuity at every node:** $\sum Q=0$.
2. **Energy around every loop:** $\sum h_f=0$, taking losses along the clockwise pipes as positive and along the counterclockwise pipes as negative.

Each pipe's loss is written $h_f=rQ^{n}$ with $n=2$ for Darcy-Weisbach (fixed $f$) and $r=\dfrac{8fL}{\pi^2gD^5}$ (or $n=1.852$ and $r=10.67L/C^{1.852}D^{4.87}$ for Hazen-Williams).

![[3.5-14-hardy-cross.png|640]]
*Fig. 14. A single loop with two paths from A to C, and the convergence of the Hardy Cross corrections for Example 14. Standard textbook method (Cengel and Cimbala, Ch. 8, Section 8-7).*

**Procedure.**

1. Choose flows in all pipes that satisfy continuity at the nodes.
2. For each loop compute the loop imbalance $\sum rQ|Q|$ (clockwise flow positive).
3. Compute the correction
$$\Delta Q=-\frac{\sum rQ|Q|}{\,n\sum r|Q|^{\,n-1}\,}\quad\left(n=2:\ \Delta Q=-\frac{\sum rQ|Q|}{2\sum r|Q|}\right)$$
4. Add $\Delta Q$ to every pipe in the loop (clockwise pipes $+\Delta Q$, counterclockwise $-\Delta Q$); a pipe shared by two loops receives the correction of both.
5. Repeat until $\Delta Q$ is small (a fraction of one percent of the pipe flows).

> [!warning] Trap: the sign of the correction
> The correction **reduces the loop imbalance**. If the clockwise pipes lose more head than the counterclockwise ones, $\sum rQ|Q|>0$, $\Delta Q$ is negative, and the clockwise flows decrease while the counterclockwise flows increase. Boards ask for one or two iterations of one loop, and the sign is where candidates slip.

> [!example] Worked Example 14. One loop of the Hardy Cross method (original problem, built on Section 12)
> A flow of 0.100 m$^3$/s enters at A and leaves at C. Two paths join them: A-B-C (pipe 1: 600 m, 200 mm; pipe 2: 400 m, 150 mm) and A-D-C (pipe 3: 500 m, 150 mm; pipe 4: 700 m, 200 mm). Take $f=0.02$. Start with 0.060 m$^3$/s along A-B-C and 0.040 m$^3$/s along A-D-C and apply the method.
>
> **Resistances** $r=\dfrac{8fL}{\pi^2gD^5}$, in s$^2$/m$^5$: $r_1=3098.5$, $r_2=8704.7$, $r_3=10{,}880.9$, $r_4=3614.9$.
>
> Take the clockwise direction as A to B to C, then back from C to D to A: pipes 1 and 2 positive, pipes 3 and 4 negative.
>
> **Iteration 1.**
>
> | Pipe | $Q$, m$^3$/s | $rQ|Q|$, m | $2r|Q|$ |
> |---|---|---|---|
> | 1 | 0.060 | $+11.155$ | 371.8 |
> | 2 | 0.060 | $+31.337$ | 1044.6 |
> | 3 | 0.040 | $-17.409$ | 870.5 |
> | 4 | 0.040 | $-5.784$ | 289.2 |
> | Sum | | $+19.298$ | 2576.1 |
>
> $\Delta Q=-\dfrac{19.298}{2576.1}=-0.007491$ m$^3$/s. New flows: pipes 1 and 2: $0.05251$; pipes 3 and 4: $0.04749$ m$^3$/s.
>
> **Iteration 2.** $rQ|Q|$ = 8.543, 24.000, $-24.541$, $-8.153$; sum $=-0.151$ m; $\sum2r|Q|=2616.4$; $\Delta Q=+0.000058$ m$^3$/s. New flows: 0.05257 (pipes 1 and 2) and 0.04743 m$^3$/s (pipes 3 and 4). Another pass changes nothing at this precision.
>
> **Check.** The exact solution of the loop equation $(r_1+r_2)Q^2=(r_3+r_4)(0.100-Q)^2$ gives $Q=0.052566$ m$^3$/s. The head loss from A to C is $8.56+24.05=32.6$ m.
>
> > [!success] Answer
> > A-B-C carries 52.6 L/s and A-D-C carries 47.4 L/s; the head loss from A to C is 32.6 m. One iteration brought the flows to within 0.1 L/s of the final values.
>
> The path with the lower resistance (pipes 1 and 2, $r_1+r_2=11{,}803$ against $14{,}496$) carries more flow, as the parallel rule of Section 10 predicts.

## 13. Pumping power for a pipeline

A pump in a pipeline raises the energy of the liquid by the **total dynamic head** $H_p$: the static lift plus every loss in the line (and any pressure difference between the end tanks):

$$H_p=\left(z_2-z_1\right)+\frac{p_2-p_1}{\gamma}+h_f+\sum h_m$$

The power to the liquid and the power to the shaft follow:

$$P_{hyd}=\rho g\,Q\,H_p=\gamma QH_p\qquad P_{shaft}=\frac{P_{hyd}}{\eta_{pump}}\qquad P_{motor}=\frac{P_{shaft}}{\eta_{motor}}$$

With $\gamma$ in kN/m$^3$, $Q$ in m$^3$/s and $H_p$ in m, $P$ comes out in kW. 1 hp = 0.746 kW (mechanical).

**System curve.** The head the line **requires** at flow $Q$ is $H_{sys}(Q)=H_{static}+\left(f\dfrac{L}{D}+\sum K\right)\dfrac{V^2}{2g}$, a parabola starting at the static head. The pump's own curve gives the head it **delivers** at each flow. The two meet at the **operating point**, which is where the pump actually runs; it is not necessarily the design flow.

![[3.5-15-system-and-pump-curve.png|540]]
*Fig. 15. System curve of Example 15 against a falling pump curve. The intersection is the operating point. Standard textbook construction (Cengel and Cimbala, Ch. 8, Section 8-7).*

> [!example] Worked Example 15. Pump head and power for a pipeline (original problem, built on Section 13)
> A pump lifts water at 20 deg C at 0.060 m$^3$/s from a lower to an upper reservoir whose surfaces differ by 30 m, through 1200 m of 200 mm steel pipe ($\varepsilon=0.046$ mm). The fittings are a sharp-edged entrance, four elbows ($K=0.9$), a check valve ($K=2.0$), a gate valve ($K=0.2$) and an exit. The pump efficiency is 75 percent and the motor efficiency is 92 percent. Find the required head and the power.
>
> **Basis:** $\sum K=0.5+4(0.9)+2.0+0.2+1.0=7.3$; $\varepsilon/D=0.00023$.
>
> **Step 1. Velocity and Reynolds number.** $V=\dfrac{0.060}{(\pi/4)(0.200)^2}=1.910$ m/s; $\dfrac{V^2}{2g}=0.1859$ m; $Re=\dfrac{1.910(0.200)}{1.004\times10^{-6}}=3.80\times10^5$.
>
> **Step 2. Friction factor.** Colebrook, iterated: $f=0.01608$.
>
> **Step 3. Losses.**
>
> $h_f=0.01608\left(\dfrac{1200}{0.200}\right)(0.1859)=17.94$ m; $\sum h_m=7.3(0.1859)=1.36$ m
>
> $H_p=30+17.94+1.36=49.30$ m. Friction supplies 36 percent of the head, the lift 61 percent.
>
> **Step 4. Power.**
>
> $P_{hyd}=\gamma QH_p=9.81(0.060)(49.30)=29.02$ kW
>
> $P_{shaft}=\dfrac{29.02}{0.75}=38.69$ kW $=51.9$ hp; $\ P_{motor}=\dfrac{38.69}{0.92}=42.05$ kW
>
> > [!success] Answer
> > $H_p=49.3$ m; hydraulic power 29.0 kW; pump shaft power 38.7 kW (51.9 hp); motor input 42.1 kW.
>
> With $g=9.807$ the hydraulic power is 29.01 kW. Running 6000 h a year the motor uses 252 MWh.

> [!example] Worked Example 16. Operating point of a pump and a line (original problem, built on Section 13)
> The line of Example 15 is served by a pump whose curve is $H=60-4000Q^2$ ($H$ in m, $Q$ in m$^3$/s). Find the actual flow and head.
>
> **System curve** $H_{sys}(Q)$ with Colebrook at each flow:
>
> | $Q$, L/s | 0 | 20 | 40 | 60 | 80 | 100 |
> |---|---|---|---|---|---|---|
> | $H_{sys}$, m | 30.0 | 32.4 | 38.9 | 49.3 | 63.5 | 81.5 |
>
> At 60 L/s the pump gives $60-4000(0.060)^2=45.6$ m, which is **below** the 49.3 m the line needs, so the pump cannot deliver the design flow. Solving $60-4000Q^2=H_{sys}(Q)$ by trial gives $Q=0.05652$ m$^3$/s and $H=47.2$ m (pump: $60-4000(0.05652)^2=47.2$ m).
>
> > [!success] Answer
> > Operating point: 56.5 L/s at 47.2 m, 6 percent short of the 60 L/s design duty.
>
> Closing the gate valve partly raises $\sum K$ and moves the operating point **left** along the pump curve; a larger-diameter line lowers the system curve and moves it right.

## 14. Self-checks

> [!question]- 1. A problem gives a flow in a 40 mm pipe with $Re=3000$. Under what rule is it laminar, and what $f$ would you use?
> > [!success]- Answer
> > Under the reviewer's rule ($Re_{crit}=2000$) it is already past the laminar limit and in the critical zone; under the textbook rule (2300 to 4000) it is also in the critical zone. Neither gives a dependable $f$. A board answer would take $f$ from the problem or the turbulent Colebrook value; $64/Re=0.0213$ is the laminar value and would be wrong if the flow is turbulent.

> [!question]- 2. The diameter of a laminar line is doubled at the same flow and fluid. By what factor does the pressure drop change? Repeat for a turbulent line with constant $f$.
> > [!success]- Answer
> > Laminar: $\Delta p\propto Q/D^4$, so it falls to $1/16$. Turbulent with fixed $f$: $h_f\propto Q^2/D^5$, so it falls to $1/32$ (and $f$ itself falls slightly, so a little more).

> [!question]- 3. Why does roughness not affect $f$ in laminar flow but dominate it at very high $Re$?
> > [!success]- Answer
> > In laminar flow viscosity keeps the fluid layered and smooths over the wall projections. In turbulent flow a thin viscous sublayer protects the wall; as $Re$ rises the sublayer thins until the projections stick out of it and form drag on them sets the loss. $f$ then depends on $\varepsilon/D$ alone.

> [!question]- 4. A water pipe has $f=0.0045$ given. A student uses it in $h_f=f(L/D)V^2/2g$ and gets a loss that seems too small. What is the likely cause?
> > [!success]- Answer
> > The value is a Fanning friction factor ($f_F=f/4$). The Darcy value is $4(0.0045)=0.018$, which is typical of turbulent flow in a commercial pipe.

> [!question]- 5. Water flows in a 300 mm pipe with 25 m of straight pipe and ten fittings of total $K=6$ at $f=0.02$. Which loss is larger?
> > [!success]- Answer
> > Friction: $fL/D=0.02(25)/0.30=1.67$ velocity heads. Fittings: 6 velocity heads, 3.6 times the friction loss. In a short run with many fittings the "minor" losses govern.

> [!question]- 6. Two parallel branches are equal in diameter but one is twice as long. What fraction of the flow does the shorter one take (equal $f$)?
> > [!success]- Answer
> > $Q\propto1/\sqrt L$, so $Q_{short}/Q_{long}=\sqrt2=1.414$; the shorter branch takes $1.414/2.414=58.6$ percent.

> [!question]- 7. In the three-reservoir problem the first trial $h_J$ equals the middle reservoir level and the inflow from A exceeds the outflow to C. What happens to B?
> > [!success]- Answer
> > The excess inflow must go somewhere, so $h_J$ rises above the level of B and **B is filled** from the junction. If the outflow to C exceeded the inflow from A, $h_J$ would fall below B and B would feed the junction.

> [!question]- 8. Why must a Hardy Cross correction be applied to a pipe shared by two loops from both loops?
> > [!success]- Answer
> > A correction that fixes one loop changes the flow in the shared pipe and so disturbs the neighbouring loop. The shared pipe therefore receives the correction of both loops, each applied with the sign that matches the pipe's direction in that loop.

> [!question]- 9. What happens to the operating point of a pump when a throttling valve is closed?
> > [!success]- Answer
> > The valve adds a loss $K$, so the system curve steepens and rises. It meets the falling pump curve at a lower flow and a higher head; the pump delivers less water at more head and the valve burns the difference as loss.

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. Reynolds number and flow regime**

- **Spot it:** "type of flow", "Reynolds number", "largest flow that stays laminar", "size of pipe for laminar flow", viscosity in Pa$\cdot$s or stokes.
- **3-Minute Steps:**
  1. $V=4Q/\pi D^2$ (convert gpm, L/s to m$^3$/s).
  2. $Re=VD/\nu$ or $\rho VD/\mu$ or $4\dot m/\pi D\mu$.
  3. Compare: laminar below 2000 (reviewer) or 2300; turbulent above 4000.
  4. For a laminar limit, set $Re=2000$ and solve for $V$ or $D$.
- **Traps & conventions:** radius given instead of diameter (a "pipe with radius of 25 cm" has $D=0.5$ m); centipoise and poise ($1\ \text{Pa}\cdot\text{s}=10$ P); kinematic viscosity in stokes ($1\ \text{St}=10^{-4}$ m$^2$/s); $\nu$ given as a number with the wrong units.
- **Sanity check:** water at ordinary speed in any pipe over 25 mm is turbulent ($Re\sim10^5$); thick oils are laminar.

**Pattern 2. Head loss from a given $f$ (hydraulic gradient, pressure drop)**

- **Spot it:** "friction factor $f=0.03$", "hydraulic gradient", "pressure drop over 100 ft", gpm and feet.
- **3-Minute Steps:**
  1. $V=Q/A$.
  2. $h_f=f(L/D)V^2/2g$; $S=h_f/L$.
  3. $\Delta p=\gamma h_f$.
  4. Pressure drop proportional to length at fixed pipe and flow.
- **Traps & conventions:** gpm to ft$^3$/s (divide by 448.8); $g=32.2$ ft/s$^2$ in English units; $D$ in feet inside the formula; Fanning against Darcy $f$; $\gamma=62.4$ lbf/ft$^3$ (English) or 9.81 kN/m$^3$.
- **Sanity check:** typical water-main gradient is 0.002 to 0.02; a head loss larger than the elevation drop means the flow would stop.

**Pattern 3. Turbulent friction factor from roughness (Colebrook, Moody)**

- **Spot it:** $\varepsilon$ or $\varepsilon/D$ given, "commercial steel", "cast iron", "use the Moody chart".
- **3-Minute Steps:**
  1. $Re$ and $\varepsilon/D$ (same units).
  2. Chart or Swamee-Jain for a first $f$; one or two Colebrook passes if the choices are close.
  3. Darcy-Weisbach.
  4. For type 2 or 3: guess $f=0.02$, solve for $V$ or $D$, update $f$ once or twice.
- **Traps & conventions:** $\varepsilon$ in mm and $D$ in m; using $64/Re$ for turbulent flow; the PIPE Reviewer slide lists $f=64/Re$ beside the turbulent loss formula.[^slide48]
- **Sanity check:** $f$ between 0.008 and 0.1; $f\ge$ the fully rough value for $\varepsilon/D$; $f$ above the smooth-pipe value at the same $Re$.

**Pattern 4. Minor losses and two-reservoir systems**

- **Spot it:** "entrance", "elbow", "gate valve", "pipe discharges into a tank", "equivalent length".
- **3-Minute Steps:**
  1. List $K$ of every fitting: entrance 0.5 (if not stated), exit 1.0.
  2. $H=(fL/D+\sum K)V^2/2g$; solve for $V$ with $f$ from step 3 of Pattern 3.
  3. $Q=VA$.
  4. Equivalent length: $L_e=KD/f$.
- **Traps & conventions:** the exit loss is missing; $K$ refers to the velocity in the pipe at the fitting; minor losses neglected only when the problem says so.
- **Sanity check:** ignoring minor losses overstates $Q$; in a short line with many fittings the fittings can exceed friction.

**Pattern 5. Series, parallel and branching pipes**

- **Spot it:** "pipes in series", "two pipes in parallel", "three reservoirs", "flow divides".
- **3-Minute Steps:**
  1. Series: same $Q$, add $h_f$; equivalent length $L(D_0/D)^5$ if $f$ is the same.
  2. Parallel: same $h_f$, add $Q$; split $Q_i\propto\sqrt{D^5/fL}$.
  3. Three reservoirs: assume $h_J$, compute $Q_i$ from $|z_i-h_J|$, sum signed flows, correct $h_J$.
  4. Test B at $h_J=z_B$ to settle the direction first.
- **Traps & conventions:** adding branch losses in parallel; splitting flow equally; forgetting that a pipe above the junction head feeds it.
- **Sanity check:** in parallel the shorter or wider pipe takes more flow; in series the narrowest pipe takes most of the loss; flows at J sum to zero.

**Pattern 6. Hazen-Williams and Manning**

- **Spot it:** "$C=120$", "$n=0.013$", "hydraulic radius", sewer, water main.
- **3-Minute Steps:**
  1. $R_h=D/4$ for a full pipe.
  2. Hazen-Williams: $h_f=10.67LQ^{1.852}/(C^{1.852}D^{4.87})$; Manning: $V=R_h^{2/3}S^{1/2}/n$.
  3. For $Q$ given $h_f$: invert with exponents 0.54 or 0.5.
- **Traps & conventions:** SI constants (10.67, 0.849) against English (1.318); partly full pipes use the wetted perimeter without the free surface; a higher $C$ is a smoother pipe.
- **Sanity check:** water velocities 0.6 to 3 m/s; $C$ between 80 and 150.

**Pattern 7. Pump power for a pipeline**

- **Spot it:** "pump", "power required", "efficiency", "total dynamic head".
- **3-Minute Steps:**
  1. $H_p=\Delta z+\Delta p/\gamma+h_f+\sum h_m$.
  2. $P_{hyd}=\gamma QH_p$.
  3. $P_{shaft}=P_{hyd}/\eta_p$; motor power $=P_{shaft}/\eta_m$.
  4. hp: divide kW by 0.746.
- **Traps & conventions:** forgetting friction and exit loss in the pump head; two efficiencies applied in the wrong order; mechanical against metric horsepower (0.746 against 0.7355 kW); 9.81 against 9.807 (changes the fourth figure only).
- **Sanity check:** the lift is usually 50 to 80 percent of the pump head in a long line with moderate velocity; a pump head below the static lift is impossible.

## Appendix A. Formula sheet

**Regimes and entrance**

- $Re=\dfrac{VD}{\nu}=\dfrac{\rho VD}{\mu}=\dfrac{4Q}{\pi D\nu}=\dfrac{4\dot m}{\pi D\mu}$; laminar $Re<2300$ (reviewer 2000), turbulent $Re>4000$.
- $L_e\approx0.05\,Re\,D$ (laminar); $L_e\approx4.4\,Re^{1/6}D$ or $1.359\,Re^{1/4}D$ (turbulent).

**Laminar flow**

- $u=u_{max}(1-r^2/R^2)$; $V=u_{max}/2$; $Q=\dfrac{\pi D^4\Delta p}{128\mu L}$; $h_f=\dfrac{32\mu LV}{\gamma D^2}$; $f=\dfrac{64}{Re}$; $\tau_w=\dfrac{\Delta pD}{4L}=\dfrac{f\rho V^2}{8}$.

**Darcy-Weisbach**

- $h_f=f\dfrac{L}{D}\dfrac{V^2}{2g}=\dfrac{8fLQ^2}{\pi^2gD^5}$; $\Delta p=\rho gh_f$; $S=h_f/L$; $f_F=f/4$.

**Friction factor (turbulent)**

- Colebrook: $\dfrac{1}{\sqrt f}=-2\log_{10}\left(\dfrac{\varepsilon/D}{3.7}+\dfrac{2.51}{Re\sqrt f}\right)$.
- Swamee-Jain: $f=0.25\left[\log_{10}\left(\dfrac{\varepsilon/D}{3.7}+\dfrac{5.74}{Re^{0.9}}\right)\right]^{-2}$.
- Haaland: $\dfrac{1}{\sqrt f}=-1.8\log_{10}\left[\left(\dfrac{\varepsilon/D}{3.7}\right)^{1.11}+\dfrac{6.9}{Re}\right]$.
- Fully rough: $f=\left[-2\log_{10}\dfrac{\varepsilon/D}{3.7}\right]^{-2}$; Blasius: $f=0.316Re^{-0.25}$.

**Empirical formulas**

- Hazen-Williams (SI): $V=0.849CR_h^{0.63}S^{0.54}$; $h_f=\dfrac{10.67LQ^{1.852}}{C^{1.852}D^{4.87}}$.
- Manning (SI): $V=\dfrac{1}{n}R_h^{2/3}S^{1/2}$; $h_f=\dfrac{10.29n^2Q^2L}{D^{16/3}}$; $f=\dfrac{8gn^2}{R_h^{1/3}}$.

**Non-circular**

- $R_h=A/P_{wetted}$; $D_h=4R_h$; rectangle $D_h=\dfrac{2ab}{a+b}$; annulus $D_o-D_i$; equilateral triangle $a/\sqrt3$.

**Minor losses**

- $h_m=K\dfrac{V^2}{2g}$; $L_e=\dfrac{KD}{f}$; sudden enlargement $h_m=\dfrac{(V_1-V_2)^2}{2g}$; sudden contraction $K_c\approx0.5(1-A_2/A_1)^{0.75}$.

**Systems**

- Energy: $H=\left(f\dfrac{L}{D}+\sum K\right)\dfrac{V^2}{2g}$.
- Series: $Q$ common, $h_f$ add; $L_{eq}=\sum L_i(D_0/D_i)^5$ for equal $f$.
- Parallel: $h_f$ common, $Q$ add; $Q_i\propto\sqrt{D_i^5/(f_iL_i)}$.
- Junction: $\sum Q=0$, one $h_J$.
- Hardy Cross: $\Delta Q=-\dfrac{\sum rQ|Q|}{2\sum r|Q|}$, $r=\dfrac{8fL}{\pi^2gD^5}$.
- Pump: $P_{hyd}=\gamma QH_p$; $P_{shaft}=P_{hyd}/\eta$.

## Appendix B. Board traps

1. **Critical Reynolds number.** The reviewer uses 2000; textbooks use 2300 (laminar) and 4000 (turbulent); the zone between is not predictable.
2. **Darcy against Fanning.** A "friction factor" of 0.002 to 0.01 for a turbulent flow is probably Fanning; multiply by 4.
3. **$f=64/Re$ is for laminar flow only.** It does not depend on roughness; applying it above $Re=2300$ gives a loss several times too small.
4. **Radius against diameter.** Several reviewer problems give the pipe radius; $Re=VD/\nu$ needs the diameter.
5. **Entrance loss $K=0.5$ if not stated.** The exit loss $K=1.0$ is not announced and is often forgotten.[^k05]
6. **$K$ is on the velocity in the pipe at the fitting**, with the small-pipe velocity for contractions and enlargements stated in the problem.
7. **Hydraulic radius of a partly full pipe** uses the wetted arc only; a half-full pipe has $R_h=D/4$.
8. **$D_h$ against $R_h$.** $D_h=4R_h$; Reynolds number and Darcy use $D_h$, Manning uses $R_h$.
9. **Hazen-Williams $C$ is the opposite of roughness.** A higher $C$ is a smoother pipe; constants differ between SI and English.
10. **Parallel pipes share the head loss; series pipes share the flow.** Adding the wrong quantity is the most common network error.
11. **Three reservoirs: find the direction in the middle pipe by calculation.** Check the sign of $Q_2$ at the end.
12. **Hardy Cross: the sign of $\Delta Q$ and the shared pipe.**
13. **System curve against design flow.** A pump runs where its curve meets the system curve, which can differ from the flow the designer wrote down.
14. **9.81 against 9.807, 62.4 against 62.43 lbf/ft$^3$.** The difference is in the fourth figure; do not choose between close options on that basis.
15. **gpm and mixed units.** 1 gal/min = $6.309\times10^{-5}$ m$^3$/s; check each unit before $Re$ and $V^2/2g$.

## Appendix C. Source index

**Hibbeler, *Fluid Mechanics in SI Units*, 2nd edition (2021)**

| Chapter, section (titles) | Content | Section of this pack |
|---|---|---|
| Viscous flow within enclosed surfaces: laminar flow in pipes | Hagen-Poiseuille, $f=64/Re$ | 3 |
| Viscous flow within enclosed surfaces: turbulent flow, Moody chart | Darcy-Weisbach, roughness, Colebrook | 4, 5 |
| Viscous flow within enclosed surfaces: minor losses, pipe systems | $K$, series, parallel, branching, networks | 8 to 12 |

The chapter number and the page numbers of Hibbeler were not checked in the cloud thread (the 189 MB PDF is unavailable there). Cited by chapter title only.

**Cengel and Cimbala, *Fluid Mechanics: Fundamentals and Applications*, Chapter 8, Internal Flow**

| Section | Content | Section of this pack |
|---|---|---|
| 8-1, 8-2 | Introduction; laminar and turbulent flows, Reynolds number | 1 |
| 8-3 | Entrance region | 2 |
| 8-4 | Laminar flow in pipes | 3 |
| 8-5 | Turbulent flow in pipes; Moody chart; Colebrook; hydraulic diameter | 4, 5, 7 |
| 8-6 | Minor losses | 8 |
| 8-7 | Piping networks and pump selection | 10 to 13 |

Section numbers and table titles quoted from memory of the text; page numbers not checked in the cloud. Entrance-length constants ($4.4Re^{1/6}$, $1.359Re^{1/4}$), the Swamee-Jain, Haaland and Hazen-Williams constants and the typical $K$ and $\varepsilon$ values are standard published values and were not re-read in the book here. The Hazen-Williams, Manning and Hardy Cross sections follow standard hydraulics texts.

**PIPE Reviewer, Day 5 lesson, Fluid Mechanics (slide numbers)**

| Slides | Content | Section of this pack |
|---|---|---|
| 35 to 37 | Reynolds number, regimes, hydraulic radius | 1, 7 |
| 38 to 39 | Example flows; hydraulic radius of a segment | 1, 7 |
| 44 to 47 | Energy equations with pump and turbine | 9, 13 |
| 48 | Major losses: Hagen-Poiseuille, Darcy-Weisbach | 3, 4 |
| 49 | Minor losses, $K=0.5$ when not stated | 8 |
| 50 | Series and parallel pipes | 10 |
| 1 to 34, 40 to 43, 51 to 68, 69 onward | Other lesson topics (properties, statics, Bernoulli, orifices, drag, buoyancy, fuels) | not used (covered in other packs) |

[^recrit]: The PIPE Reviewer slide gives laminar as $Re\le2000$, transition printed as "2000 < Re $\le$ 2000" (a misprint for 2000 to 4000) and turbulent as $Re\ge2000$, with the critical velocity at $Re=2000$. Textbooks use about 2300 and 4000. *(PIPE Reviewer, Day 5 lesson, slide 35)*

[^morse]: The slide prints the loss as $h_{loss}=2fLV^2/(gD)$ under the name "Morse". That is $4f_F\,LV^2/(2gD)$ with a Fanning factor $f_F$; with the Darcy $f$ of the same slide the factor 2 is wrong by a factor of 4. *(PIPE Reviewer, Day 5 lesson, slide 48)*

[^k05]: "If $k$ is not stated, $k=0.5$." This is a reviewer rule for the sharp-edged entrance, not a universal value. *(PIPE Reviewer, Day 5 lesson, slide 49)*

[^kcorr]: Published contraction coefficients are given as charts or tables against the area ratio. The power-law form is one common fit and agrees with the charts within about 10 percent; where a problem gives $K$ or a table, use it.

[^slide48]: The reviewer slide lists $f=64/Re$ under the turbulent heading. The relation holds for laminar flow only; the turbulent $f$ comes from the Moody chart or Colebrook. *(PIPE Reviewer, Day 5 lesson, slide 48)*
