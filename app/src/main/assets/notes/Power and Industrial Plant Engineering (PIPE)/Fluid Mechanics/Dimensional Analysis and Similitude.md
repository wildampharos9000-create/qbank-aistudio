---
type: reading-pack
area: "Power and Industrial Plant Engineering"
subject: Fluid Mechanics
topic: "Pipe flow & losses"
subtopic:
  - Reynolds number & flow regimes
  - Dimensionless Groups
concepts:
  - Primary dimensions M, L, T and dimensional homogeneity
  - Buckingham Pi theorem and the method of repeating variables
  - Reynolds, Froude, Euler, Weber, Mach, Strouhal and cavitation numbers
  - Geometric, kinematic and dynamic similarity
  - Reynolds model law and Froude model law, scale ratios
  - Incomplete similarity in ship and hydraulic models
  - Compressibility limit Ma 0.3
  - Pump and fan affinity laws and specific speed
sources:
  - "Hibbeler, Fluid Mechanics in SI Units, 2nd ed. (2021), chapter on dimensional analysis and similitude (page numbers not checked)"
  - "Cengel & Cimbala, Fluid Mechanics: Fundamentals and Applications, Ch. 7 Dimensional Analysis and Modeling (section numbers not checked)"
  - "PIPE Reviewer, Day 5 lesson (Fluid Mechanics and Fuel and Combustion)"
status: unread
board-subject: PIPE
tags:
  - dimensional-analysis
  - similitude
  - model-testing
  - affinity-laws
semester: 3rd Year - 1st Semester
needs:
  - "[[Fluid Properties and Fundamentals]]"
---

# Dimensional Analysis and Similitude

> [!abstract] Overview
> - **Dimensions and homogeneity (Section 1):** M, L, T dimensions of every fluid quantity; an equation is valid only when every term has the same dimensions.
> - **Buckingham Pi theorem (Section 2):** $n$ variables and $j$ dimensions give $n-j$ dimensionless groups; the method of repeating variables with three full derivations.
> - **Dimensionless groups (Section 3):** Re, Fr, Eu, We, Ma, St and the cavitation number as force ratios, with the board values to remember.
> - **Similarity (Section 4):** geometric, kinematic and dynamic similarity, and why the model law is the equality of one group.
> - **Model laws (Sections 5 to 8):** Reynolds law for pipes and submerged bodies, Froude law for free-surface flows with the full scale-ratio table, incomplete similarity for ships and hydraulic models, and the Mach, Weber, Strouhal and cavitation laws.
> - **Pump and fan affinity (Section 9):** the laws as a direct result of the Pi groups, with specific speed; the machine-side use is in the Fluid Machineries packs.
> - **Worked examples:** 17, every number checked in Python. **Section 10** holds the self-checks; the 3-minute guide and appendices follow.

**Sources.** Hibbeler, *Fluid Mechanics in SI Units*, 2nd ed.; Cengel and Cimbala, *Fluid Mechanics*, Ch. 7; PIPE Reviewer, Day 5 lesson. The teaching spine is standard textbook material; page numbers were not checked (Appendix C).
**How to read this pack.** Sections 1 to 4 are theory with short derivations. Sections 5 to 9 are calculation: every model-law problem is the same three steps (pick the governing group, equate it, scale the answer). Sections 10 onward are for board speed.
**Assumed background.** Properties of fluids in [[Fluid Properties and Fundamentals]]; Bernoulli, energy and momentum in [[Fluid Kinematics, Bernoulli, Energy and Momentum]]; Reynolds number and the whole-course problems in [[Fluid Statics, Flow and Pipe Losses]]; physics-level basics in [[Fluid Mechanics (Physics Level)]]. Pipe friction is taken further in [[Pipe Flow, Losses and Networks]], drag and lift in [[External Flow, Boundary Layers, Drag and Lift]], open-channel and weirs in [[Open Channel Flow and Flow Measurement]]. Pumps and fans are in the Fluid Machineries packs ([[Pumps]], [[Fans and Blowers]]).

> [!note] Constants
> $g=9.81$ m/s$^2$ and water at 1000 kg/m$^3$ (9.81 kN/m$^3$) unless a problem fixes other values. Many reviewers use $g=9.807$; the difference is 0.03 % and never changes a choice on a board paper, but it can move the fourth digit of a closely spaced option set. Water at 20 deg C: $\rho=998.2$ kg/m$^3$, $\nu=1.004\times10^{-6}$ m$^2$/s, $\sigma=0.0728$ N/m, $p_v=2.339$ kPa (standard tables).

## 1. Dimensions and dimensional homogeneity

A **dimension** is the physical nature of a quantity (length, time); a **unit** is the arbitrary name given to a measured amount of it. Every quantity in fluid mechanics can be built from three **primary dimensions**: **mass M, length L, time T**. Temperature $\Theta$ is the fourth primary dimension and appears only when heat enters the problem (specific heat, thermal conductivity). Some books use force F instead of M (the F-L-T system); the two systems give the same groups.

![[3.4-01-dimension-chart.png|520]]
*Fig. 1. Dimensions of the common fluid quantities in the M-L-T system. Everything else is built by multiplying these.*

> [!tip] Quick fact
> - Force $=ma$ gives $[F]=MLT^{-2}$. Pressure and stress are force per area, $ML^{-1}T^{-2}$; energy and torque are $ML^2T^{-2}$; power is $ML^2T^{-3}$.
> - **Dynamic viscosity** $\mu$ is $ML^{-1}T^{-1}$ (Pa$\cdot$s); **kinematic viscosity** $\nu=\mu/\rho$ is $L^2T^{-1}$ (m$^2$/s). Surface tension is force per length, $MT^{-2}$.
> - Angles, strains, specific gravity, efficiency and the number of revolutions are **dimensionless**. Angular speed in rad/s has dimension $T^{-1}$ because the radian itself is dimensionless.

### 1.1 Dimensional homogeneity

> [!info] Principle of dimensional homogeneity
> **Dimensional homogeneity** says that every additive term in a physically complete equation must have the same dimensions. An equation that satisfies this is valid in **any consistent system of units**.
>
> Formula check: write the dimensions of each term; they must match term by term.
>
> *(Hibbeler, dimensional analysis chapter; Cengel and Cimbala Ch. 7)*

Bernoulli's equation in head form, $p/\gamma+V^2/2g+z=\text{const}$, has dimension $L$ in every term: $ML^{-1}T^{-2}/(ML^{-2}T^{-2})=L$, $(LT^{-1})^2/(LT^{-2})=L$, and $z$ is $L$. In pressure form, every term has the dimension of pressure.

Homogeneity does two jobs on the board. It **checks** a formula or a derived answer, and it **finds the dimension of an unknown coefficient**. It cannot fix a pure number (the $\tfrac12$ in $\tfrac12\rho V^2$ or the 64 in $64/Re$), and it cannot distinguish between two groups with identical dimensions (energy and torque).

> [!tip] Quick fact
> An **empirical formula that is not dimensionally homogeneous** (Manning, Hazen-Williams, Chezy, the Francis weir formula) carries a unit-dependent constant. The constant changes when the unit system changes, which is why Manning's equation has 1 in SI and 1.486 in US customary units.

> [!example] Worked Example 1. Dimensions of the Chezy and Manning coefficients (standard textbook method)
> The Chezy equation is $V=C\sqrt{R_hS}$ and Manning's is $V=\dfrac{1}{n}R_h^{2/3}S^{1/2}$. $V$ is velocity, $R_h$ the hydraulic radius, and $S$ the slope (dimensionless). Find the dimensions of $C$ and $n$ and the US conversion of Manning's constant.
>
> **Basis:** $[V]=LT^{-1}$, $[R_h]=L$, $[S]=1$.
>
> **Chezy.** $C=V/\sqrt{R_hS}$, so $[C]=LT^{-1}/L^{1/2}=L^{1/2}T^{-1}$. In SI, $C$ has units m$^{1/2}$/s.
>
> **Manning.** $n=R_h^{2/3}S^{1/2}/V$, so $[n]=L^{2/3}/(LT^{-1})=L^{-1/3}T$. In SI, $n$ has units s/m$^{1/3}$ (usually written without units).
>
> **US constant.** Converting $n$ from s/m$^{1/3}$ to s/ft$^{1/3}$ needs the factor $(1/0.3048)^{1/3}=1.486$, which becomes the 1.486 in $V=(1.486/n)R_h^{2/3}S^{1/2}$ for feet and seconds.
>
> > [!success] Answer
> > $[C]=L^{1/2}T^{-1}$, $[n]=TL^{-1/3}$; the factor 1.486 is a unit conversion, not a physical constant.

Because $n$ is not dimensionless, treating it as a "roughness number" with no units is a convention, not physics. This is the principal reason empirical pipe and channel formulas are written with explicit unit systems.

## 2. The Buckingham Pi theorem

### 2.1 Statement

> [!info] Buckingham Pi theorem
> If a physical problem involves $n$ variables and these contain $j$ primary dimensions, the relation among the variables can be rewritten as a relation among $k=n-j$ **independent dimensionless groups** $\Pi_1,\Pi_2,\dots,\Pi_k$:
>
> $$\Pi_1=f(\Pi_2,\Pi_3,\dots,\Pi_{k})$$
>
> Here $j$ is normally 3 (M, L, T) and is, strictly, the **rank of the dimension matrix** of the variables. Units of the groups: none.
>
> *(Hibbeler, dimensional analysis chapter; Cengel and Cimbala Ch. 7)*

The theorem is a statement about **counting**: it tells the minimum number of groups, not their physics. The shape of the function $f$ comes only from experiment or theory. The gain is the reduction of the number of experiments: a drag test with force depending on four variables ($V,D,\rho,\mu$) becomes a plot of one group against one group.

> [!tip] Quick fact
> Choose the $j$ **repeating variables** so that (a) they together contain every primary dimension, (b) no combination of them is dimensionless, and (c) they do not include the dependent variable. The standard choice is **one geometric ($D$ or $L$), one kinematic ($V$ or $N$), one containing mass ($\rho$)**.

### 2.2 The method of repeating variables

![[3.4-02-repeating-variables-flow.png|420]]
*Fig. 2. The seven steps of the method of repeating variables.*

Each non-repeating variable is multiplied by the repeating variables raised to unknown powers, and the powers are found by forcing the exponents of M, L and T to be zero. The dimension matrix is $3\times3$ and the three equations are solved in turn.

> [!example] Worked Example 2. Pressure drop in a pipe, the full derivation (standard textbook problem)
> The pressure drop $\Delta p$ in a straight circular pipe depends on the mean velocity $V$, diameter $D$, length $L$, wall roughness height $\varepsilon$, fluid density $\rho$ and viscosity $\mu$. Find a set of dimensionless groups.
>
> **Basis:** $n=7$ variables ($\Delta p,V,D,L,\varepsilon,\rho,\mu$), $j=3$ dimensions (M, L, T), so $k=7-3=4$ groups. Repeating variables: $\rho$, $V$, $D$.
>
> **Dimensions.**
>
> | Variable | $\Delta p$ | $V$ | $D$ | $L$ | $\varepsilon$ | $\rho$ | $\mu$ |
> |---|---|---|---|---|---|---|---|
> | M | 1 | 0 | 0 | 0 | 0 | 1 | 1 |
> | L | $-1$ | 1 | 1 | 1 | 1 | $-3$ | $-1$ |
> | T | $-2$ | $-1$ | 0 | 0 | 0 | 0 | $-1$ |
>
> **Group with $\Delta p$.** $\Pi_1=\Delta p\,\rho^aV^bD^c$. Setting each exponent to zero:
>
> M: $1+a=0\Rightarrow a=-1$.
> T: $-2-b=0\Rightarrow b=-2$.
> L: $-1-3a+b+c=0\Rightarrow -1+3-2+c=0\Rightarrow c=0$.
>
> $$\Pi_1=\frac{\Delta p}{\rho V^2}\quad(\text{Euler number})$$
>
> **Group with $\mu$.** $\Pi_2=\mu\,\rho^aV^bD^c$. M: $1+a=0\Rightarrow a=-1$. T: $-1-b=0\Rightarrow b=-1$. L: $-1-3a+b+c=0\Rightarrow-1+3-1+c=0\Rightarrow c=-1$.
>
> $$\Pi_2=\frac{\mu}{\rho VD}=\frac{1}{Re}\ \text{(use the reciprocal)}\qquad Re=\frac{\rho VD}{\mu}$$
>
> **Groups with $L$ and $\varepsilon$.** Each is a length, so $\rho$ and $V$ get exponent zero and $D$ exponent $-1$: $\Pi_3=L/D$ and $\Pi_4=\varepsilon/D$.
>
> **Result.**
> $$\frac{\Delta p}{\rho V^2}=f\!\left(Re,\ \frac{L}{D},\ \frac{\varepsilon}{D}\right)$$
>
> **Using the physics.** Experiments show $\Delta p$ proportional to $L$, so $L/D$ can be pulled out: $\dfrac{\Delta p}{\rho V^2}=\dfrac{L}{D}\,\phi(Re,\varepsilon/D)$. Writing $\phi=f/2$ gives the **Darcy-Weisbach equation** $\Delta p=f\dfrac{L}{D}\dfrac{\rho V^2}{2}$, and the friction factor $f=f(Re,\varepsilon/D)$ is the Moody chart. Dimensional analysis proves the Moody chart can be drawn at all; it does not supply its numbers.
>
> > [!success] Answer
> > Four groups: $\Delta p/(\rho V^2)$, $Re$, $L/D$ and $\varepsilon/D$, which lead to $f=f(Re,\varepsilon/D)$.

The same exponent solution is easy to automate: with the repeating dimensions as columns of a $3\times3$ matrix, the exponents solve $A\,x=-b$ where $b$ holds the dimensions of the variable being made dimensionless. The results above were confirmed by solving that system numerically.

> [!example] Worked Example 3. Drag on a sphere, and what the result says (standard textbook problem)
> The drag force $F$ on a smooth sphere depends on the diameter $D$, the speed $V$, the fluid density $\rho$ and the viscosity $\mu$. Find the groups and the form of the drag equation.
>
> **Basis:** $n=5$, $j=3$, $k=2$. Repeating variables: $\rho$, $V$, $D$.
>
> **Group with $F$.** $[F]=MLT^{-2}$. $\Pi_1=F\rho^aV^bD^c$: M: $1+a=0\Rightarrow a=-1$; T: $-2-b=0\Rightarrow b=-2$; L: $1-3a+b+c=0\Rightarrow1+3-2+c=0\Rightarrow c=-2$.
>
> $$\Pi_1=\frac{F}{\rho V^2D^2}$$
>
> **Group with $\mu$.** As in Example 2: $\Pi_2=\mu/(\rho VD)=1/Re$.
>
> **Result.**
> $$\frac{F}{\rho V^2D^2}=f(Re)$$
>
> The frontal area of a sphere is $A=\pi D^2/4$, so multiplying by the constant $\pi/8$ gives the familiar form
> $$F=C_D\,\tfrac12\rho V^2A,\qquad C_D=C_D(Re)$$
> This is the drag equation $F_D=\tfrac12\rho v^2AC_D$ quoted in the PIPE Reviewer. **The drag coefficient depends on Reynolds number alone** for a smooth sphere; roughness, if present, adds a group $\varepsilon/D$, and compressibility adds Mach number.
>
> > [!success] Answer
> > $F/(\rho V^2D^2)=f(Re)$; hence $F=C_D\tfrac12\rho V^2A$ with $C_D=f(Re)$.
>
> *(PIPE Reviewer, Day 5 lesson, slide 61)*

![[3.4-06-sphere-drag-re.png|480]]
*Fig. 3. Typical drag coefficient of a smooth sphere against Reynolds number. For $10^3\lesssim Re\lesssim2\times10^5$, $C_D\approx0.4$ to $0.5$ and the drag is almost independent of $Re$; the sudden fall near $Re\approx3\times10^5$ is the drag crisis (a turbulent boundary layer delays separation). Plotted values are typical textbook figures, not a fit.*

> [!tip] Quick fact
> - Stokes range, $Re\lesssim1$: $C_D=24/Re$, so $F=3\pi\mu VD$.
> - Newton range, $10^3\lesssim Re\lesssim2\times10^5$: $C_D\approx0.4$ to $0.5$; force proportional to $V^2$.
> - Why Re-independence matters for modelling: inside this range, a model can be tested at a different $Re$ and still predict the prototype force (Section 7).

> [!example] Worked Example 4. Groups for a centrifugal pump (standard textbook problem)
> The head $H$ (as $gH$, energy per unit mass), flow rate $Q$ and shaft power $P$ of a pump depend on the impeller diameter $D$, rotational speed $N$ (rad/s), fluid density $\rho$ and viscosity $\mu$. Find the dimensionless groups.
>
> **Basis:** Variables: $gH,Q,P,D,N,\rho,\mu$ ($n=7$), $j=3$, so $k=4$. Repeating variables: $\rho$, $N$, $D$. Dimensions: $[gH]=L^2T^{-2}$, $[Q]=L^3T^{-1}$, $[P]=ML^2T^{-3}$, $[N]=T^{-1}$.
>
> **$gH$.** $\Pi=gH\rho^aN^bD^c$: M: $a=0$; T: $-2-b=0\Rightarrow b=-2$; L: $2-3a+c=0\Rightarrow c=-2$. So $C_H=\dfrac{gH}{N^2D^2}$.
>
> **$Q$.** M: $a=0$; T: $-1-b=0\Rightarrow b=-1$; L: $3+c=0\Rightarrow c=-3$. So $C_Q=\dfrac{Q}{ND^3}$.
>
> **$P$.** M: $1+a=0\Rightarrow a=-1$; T: $-3-b=0\Rightarrow b=-3$; L: $2-3a+c=0\Rightarrow2+3+c=0\Rightarrow c=-5$. So $C_P=\dfrac{P}{\rho N^3D^5}$.
>
> **$\mu$.** M: $1+a=0\Rightarrow a=-1$; T: $-1-b=0\Rightarrow b=-1$; L: $-1-3a+c=0\Rightarrow-1+3+c=0\Rightarrow c=-2$. So $\Pi=\mu/(\rho ND^2)$, a Reynolds number based on tip speed.
>
> **Result.**
> $$C_H=\frac{gH}{N^2D^2},\quad C_Q=\frac{Q}{ND^3},\quad C_P=\frac{P}{\rho N^3D^5},\quad Re=\frac{\rho ND^2}{\mu}$$
> and $C_H$, $C_P$ (and so efficiency $\eta=\rho gQH/P=C_QC_H/C_P$) are each functions of $C_Q$ and $Re$.
>
> > [!success] Answer
> > Head, flow and power coefficients above; for geometrically similar pumps at the same $C_Q$ they are equal. These are the affinity laws (Section 9).

### 2.3 Dimensionless groups by inspection

A group can often be written without algebra. Take the combinations of the physical effects that matter: inertia ($\rho V^2$ pressure scale, $\rho V^2L^2$ force scale), viscosity ($\mu V/L$ stress), gravity ($\rho g L$), surface tension ($\sigma/L$), compressibility ($\rho a^2$), and divide. The result in each case is a classical number (Section 3). Any product or ratio of dimensionless groups is also dimensionless: $Re/Fr^2$ or $We/Re$ are valid but not independent.

> [!note] Counting traps
> - **A group already dimensionless is a group.** Angles, $L/D$, $\varepsilon/D$ and a specific gravity count among the $\Pi$s and are carried over.
> - **$j$ can be 2.** If the variables contain only L and T (for example weir flow with $Q,H,g,L$), $j=2$, not 3.
> - **$n-j$ is a minimum.** The groups are not unique; a different choice of repeating variables gives equivalent groups that are products of the first set.
> - **Dimensionally correct is not physically complete.** If an essential variable is left out ($g$ in a free-surface problem, $\sigma$ in a droplet problem) the groups are right but the law is wrong.

## 3. The dimensionless groups of fluid mechanics

Each group is a **ratio of two forces** acting on a fluid element; when one force dominates the flow, the group that compares it with inertia governs the behaviour.

![[3.4-03-force-ratios.png|520]]
*Fig. 4. The seven numbers, the force ratio each represents, and where each governs.*

| Group | Definition | Force ratio | Dominant when |
|---|---|---|---|
| Reynolds | $Re=\dfrac{\rho VL}{\mu}=\dfrac{VL}{\nu}$ | inertia / viscous | viscous shear matters: pipes, boundary layers, submerged bodies |
| Froude | $Fr=\dfrac{V}{\sqrt{gL}}$ | inertia / gravity | a free surface: ships, weirs, open channels, jets |
| Euler | $Eu=\dfrac{\Delta p}{\rho V^2}$ | pressure / inertia | pressure forces are the unknown: pressure drop, pump head |
| Weber | $We=\dfrac{\rho V^2L}{\sigma}$ | inertia / surface tension | small scales: droplets, bubbles, capillary waves, thin films |
| Mach | $Ma=\dfrac{V}{a}$ | inertia / compressibility | high speed gas flow, $Ma>0.3$ |
| Strouhal | $St=\dfrac{fL}{V}$ | local (unsteady) / convective inertia | periodic flow: vortex shedding, pulsating flow |
| Cavitation | $\sigma_c=\dfrac{p-p_v}{\tfrac12\rho V^2}$ | pressure margin above vapor / dynamic pressure | local pressure approaches vapor pressure |

*(Cengel and Cimbala Ch. 7; Hibbeler dimensional analysis chapter; PIPE Reviewer, Day 5 lesson, slides 35 to 36 for Re and slides 59 to 60 for Ma)*

> [!tip] Quick fact
> - **Reynolds number:** the PIPE Reviewer defines it as the ratio of internal (inertia) forces to viscous forces, $Re=vd/\nu=\rho vd/\mu$, with $d=4R_H$ (hydraulic radius) for non-circular sections. Board bands for pipes: laminar below about 2000, turbulent above about 4000 (the roadmap uses a critical $Re\approx2300$; see [[Pipe Flow, Losses and Networks]]).
> - **Froude number:** for open channels $L$ is the **flow depth** $y$ (or hydraulic depth), $Fr=V/\sqrt{gy}$; for ships $L$ is the waterline length. Same name, different length.
> - **Euler number:** printed both as $\Delta p/(\rho V^2)$ and $\Delta p/(\tfrac12\rho V^2)$ (the second is the pressure coefficient $C_p$). The model law is unaffected by the factor, but the **numeric value** is.
> - **Cavitation number:** $p$ is **absolute** pressure of the undisturbed flow; $p_v$ is vapor pressure at the liquid temperature. Cavitation starts when $\sigma_c$ falls below an **incipient value** $\sigma_i$ set by the shape.
> - **Strouhal number:** $f$ in hertz. With $\omega$ in rad/s the number is $\omega L/V=2\pi St$.

> [!example] Worked Example 5. Four numbers for one flow (own numbers, standard definitions)
> Water at 20 deg C ($\rho=998.2$ kg/m$^3$, $\nu=1.004\times10^{-6}$ m$^2$/s, $\sigma=0.0728$ N/m) flows at 2.5 m/s in a 50 mm pipe. A 2 mm water droplet in air moves at 5 m/s. A 120 m ship moves at 12 m/s. An aircraft flies at 250 m/s where the air temperature is $-56.5$ deg C (216.65 K). Find $Re$ of the pipe, $We$ of the droplet (with $\rho=1000$), $Fr$ of the ship and $Ma$ of the aircraft ($k=1.4$, $R=287$ J/kg$\cdot$K).
>
> **Basis:** $a=\sqrt{kRT}$ for a gas *(PIPE Reviewer, Day 5 lesson, slide 60)*.
>
> **Reynolds number.**
> $Re=\dfrac{VD}{\nu}=\dfrac{2.5\ \text{m/s}\times0.05\ \text{m}}{1.004\times10^{-6}\ \text{m}^2/\text{s}}=1.245\times10^5$ (turbulent).
>
> **Weber number.**
> $We=\dfrac{\rho V^2L}{\sigma}=\dfrac{1000\times5^2\times0.002}{0.0728}=687$.
>
> **Froude number.**
> $Fr=\dfrac{V}{\sqrt{gL}}=\dfrac{12}{\sqrt{9.81\times120}}=0.350$.
>
> **Mach number.**
> $a=\sqrt{1.4\times287\times216.65}=295.0$ m/s; $Ma=250/295.0=0.847$ (transonic).
>
> > [!success] Answer
> > $Re=1.25\times10^5$; $We=687$; $Fr=0.350$; $Ma=0.847$.

### 3.1 Mach number and compressibility

> [!info] Mach number
> **Mach number** is the ratio of the local flow speed to the local speed of sound, $Ma=V/a$. In a gas, $a=\sqrt{kRT}$; in a liquid, $a=\sqrt{E/\rho}$ with $E$ the bulk modulus.
>
> Units: none. Example: air at 15 deg C: $a=\sqrt{1.4\times287\times288.15}=340.3$ m/s.
>
> *(PIPE Reviewer, Day 5 lesson, slides 59 to 60)*

The reviewer lists flow classes: subsonic $Ma<0.8$, transonic 0.8 to 1.3, sonic 1, supersonic 1.3 to 5, hypersonic above 5. Many board items use only the three-class form: subsonic below 1, sonic at 1, supersonic above 1, and the "1 to 5 is supersonic" rule. Both appear; read the choices first.

![[3.4-04-mach-compressibility.png|440]]
*Fig. 5. Density change in isentropic flow against Mach number. Compressibility can be ignored up to about $Ma=0.3$, where the density change is 4.6 %.*

The isentropic stagnation ratio is $\rho_0/\rho=(1+\tfrac{k-1}{2}Ma^2)^{1/(k-1)}$. At $Ma=0.1$ the density change is 0.5 %; at 0.3 it is 4.6 %; at 0.5, 13 %; at 0.8, 35 %. This is why **incompressible-flow equations (Bernoulli) are used for gases below $Ma\approx0.3$**, and why Mach number is dropped from the model law for such flows.

## 4. Geometric, kinematic and dynamic similarity

A **model** is a scaled replica tested in place of the **prototype** (the full-size machine or structure). Test results transfer only if the two flows are **similar**. There are three levels, each depending on the one before.

![[3.4-05-three-similarities.png|560]]
*Fig. 6. The three similarities. Geometric: all lengths in a fixed ratio. Kinematic: velocities at homologous points in a fixed ratio and the same direction. Dynamic: force polygons at homologous points similar, so the force ratios are equal.*

> [!info] Types of similarity
> - **Geometric similarity:** the model is a scaled copy of the prototype; every length ratio $L_r=L_p/L_m$ is the same, **angles are equal**, and so are roughness ratios $\varepsilon/L$.
> - **Kinematic similarity:** the flow patterns are geometrically similar: the velocity ratio $V_r=V_p/V_m$ is the same at all **homologous points** (the time scale is $T_r=L_r/V_r$ and streamlines are similar).
> - **Dynamic similarity:** the ratios of all force types (inertia, viscous, gravity, pressure, surface tension) are the same at homologous points, so the **force ratio** $F_r=F_p/F_m$ is constant.
>
> *(Hibbeler, dimensional analysis chapter; Cengel and Cimbala Ch. 7)*

The scale ratios used throughout are written with subscript $r$ for prototype over model:

$$L_r=\frac{L_p}{L_m},\quad V_r=\frac{V_p}{V_m},\quad T_r=\frac{L_r}{V_r},\quad Q_r=L_r^2V_r,\quad F_r=\rho_rL_r^2V_r^2$$

**Complete similarity** exists when all the independent $\Pi$ groups of the model equal those of the prototype. Because the groups are dimensionless, equality of the groups guarantees that the dimensionless dependent group (drag coefficient, pressure coefficient, efficiency) is also equal, which allows the model results to be scaled up.

> [!tip] Quick fact
> - Geometric similarity does **not** imply the other two; dynamic similarity **requires** the first two.
> - Of the numbers in Section 3, **only the ones that govern the problem need to be matched.** The others are ignored: a ship model matches Froude and is not run at the same Reynolds number.
> - The model results are a **dimensionless coefficient**; scale it back with $\rho$, $V$ and $L$ of the prototype.

## 5. Reynolds model law: pipes and submerged bodies

When viscous forces dominate and there is **no free surface**, the governing group is the Reynolds number. This covers **pipe and duct flow, submarines, torpedoes, aircraft at low speed, airships, pumps, fans, turbines** (all enclosed or submerged flows), and any model that is geometrically similar and has $Re_m=Re_p$.

> [!info] Reynolds model law
> $$\left(\frac{\rho VL}{\mu}\right)_m=\left(\frac{\rho VL}{\mu}\right)_p\ \Longrightarrow\ V_r=\frac{V_p}{V_m}=\frac{\nu_p}{\nu_m}\frac{L_m}{L_p}=\frac{\nu_r}{L_r}$$
>
> With the same fluid ($\nu_r=1$) the model speed is $V_m=V_pL_r$: **a small model needs a high speed.**
>
> Force: equal Euler or drag-type coefficients, $\dfrac{F}{\rho V^2L^2}$ equal, give
> $$F_p=F_m\,\frac{\rho_p}{\rho_m}\left(\frac{V_p}{V_m}\right)^2\left(\frac{L_p}{L_m}\right)^2$$
>
> *(Hibbeler; Cengel and Cimbala Ch. 7; Reynolds number in PIPE Reviewer, Day 5 lesson, slides 35 to 36)*

![[3.4-11-reynolds-model-speed.png|480]]
*Fig. 7a. Model speed demanded by equal Reynolds number (same fluid) against equal Froude number, for a prototype at 30 km/h (8.33 m/s). Reynolds similarity quickly exceeds any practical speed.*

> [!tip] Quick fact
> - Same fluid and equal $Re$: model speed $V_m=V_p\,(L_p/L_m)$, and the model **force equals the prototype force** (the $\rho$, $V^2L^2$ ratio multiplies to 1).
> - Using a **different fluid** shifts the burden onto $\nu$. Water has $\nu\approx\tfrac1{15}\nu_\text{air}$, so a water tunnel model needs only about 1/15 of the speed of an air test; a **pressurized wind tunnel** raises $\rho$ and so lowers $\nu$.
> - Pipe models: equal $Re$, equal $L/D$, equal $\varepsilon/D$ give equal friction factor $f$ and equal $\Delta p/(\rho V^2)$.

> [!example] Worked Example 6. Streamlined body: air prototype, water model (own numbers)
> A streamlined body of length scale 8 times a model moves through air at 30 m/s ($\nu_{air}=1.5\times10^{-5}$ m$^2$/s, $\rho_{air}=1.2$ kg/m$^3$). The model is tested in a water tunnel ($\nu=1.0\times10^{-6}$ m$^2$/s, $\rho=998.2$ kg/m$^3$). Find the water speed and the prototype drag when the model drag is 1.8 kN.
>
> **Basis:** Fully submerged body, no free surface: $Re$ governs. $L_r=L_p/L_m=8$.
>
> **Model speed.** Equal $Re$:
> $V_m=V_p\dfrac{L_p}{L_m}\dfrac{\nu_m}{\nu_p}=30\times8\times\dfrac{1.0\times10^{-6}}{1.5\times10^{-5}}=16.0\ \text{m/s}$
>
> **Prototype force.** Equal $F/(\rho V^2L^2)$:
> $F_p=F_m\dfrac{\rho_p}{\rho_m}\left(\dfrac{V_p}{V_m}\right)^2L_r^2=1800\times\dfrac{1.2}{998.2}\times\left(\dfrac{30}{16}\right)^2\times8^2$
> $=1800\times0.0012021\times3.5156\times64=487\ \text{N}$
>
> > [!success] Answer
> > $V_m=16$ m/s in water; $F_p\approx487$ N.

> [!example] Worked Example 7. Why Reynolds modelling is often impossible (own numbers)
> A submarine is to be studied with a 1:25 scale model in the same seawater. The prototype speed is 30 km/h. What model speed does Reynolds similarity demand?
>
> **Basis:** same fluid, $\nu_r=1$, $L_r=25$.
>
> **Prototype speed:** $30/3.6=8.333$ m/s.
>
> **Model speed:** $V_m=V_pL_r=8.333\times25=208.3$ m/s (750 km/h), far beyond what a towing tank can do and large enough to need compressibility corrections, so equality of $Re$ is not achievable in water.
>
> > [!success] Answer
> > $V_m=208$ m/s (750 km/h). The test must use another fluid, a pressurized tunnel, or accept incomplete similarity.

> [!example] Worked Example 8. Pipeline model: oil prototype, water model (own numbers)
> An oil pipeline of 0.6 m diameter carries oil ($\rho=870$ kg/m$^3$, $\nu=2.0\times10^{-5}$ m$^2$/s) at 1.5 m/s. A 1:6 geometrically similar model, 0.1 m in diameter, is run with water ($\rho=1000$ kg/m$^3$, $\nu=1.0\times10^{-6}$ m$^2$/s). A 2 m length of the model shows a pressure drop of 1.1 kPa at dynamic similarity. Find the model speed and the pressure drop over the corresponding 12 m of prototype.
>
> **Basis:** pipe flow, Reynolds law, equal Euler number.
>
> **Prototype Reynolds number.** $Re=\dfrac{1.5\times0.6}{2.0\times10^{-5}}=4.50\times10^4$.
>
> **Model speed.** $V_m=\dfrac{Re\,\nu_m}{D_m}=\dfrac{4.50\times10^4\times1.0\times10^{-6}}{0.1}=0.45$ m/s.
>
> **Pressure drop.** Equal $\Delta p/(\rho V^2)$:
> $\Delta p_p=\Delta p_m\dfrac{\rho_p}{\rho_m}\left(\dfrac{V_p}{V_m}\right)^2=1.1\times\dfrac{870}{1000}\times\left(\dfrac{1.5}{0.45}\right)^2=1.1\times0.87\times11.11=10.6\ \text{kPa}$
>
> The 12 m prototype length is the model's 2 m scaled by $L_r=6$.
>
> > [!success] Answer
> > $V_m=0.45$ m/s; $\Delta p_p\approx10.6$ kPa over 12 m.

## 6. Froude model law: free-surface flows

When **gravity** controls the flow, as in ships on the surface, **spillways, weirs, open channels, flood and surge waves, jets and the motion of a fluid with a free surface**, the Froude number governs. Viscosity is secondary (valid when both flows are turbulent at high $Re$).

> [!info] Froude model law
> $$\left(\frac{V}{\sqrt{gL}}\right)_m=\left(\frac{V}{\sqrt{gL}}\right)_p\ \Longrightarrow\ V_r=\sqrt{L_r}\quad(g_r=1)$$
>
> The model uses the **same fluid and the same $g$**, so the scale ratios depend only on $L_r$.
>
> *(Hibbeler; Cengel and Cimbala Ch. 7)*

| Quantity | Ratio (prototype / model) | Example, $L_r=36$ |
|---|---|---|
| Length | $L_r$ | 36 |
| Area | $L_r^2$ | 1296 |
| Volume | $L_r^3$ | 46,656 |
| Velocity | $L_r^{1/2}$ | 6 |
| Time | $L_r^{1/2}$ | 6 |
| Acceleration | 1 | 1 |
| Discharge $Q$ | $L_r^{5/2}$ | 7776 |
| Force (same fluid) | $L_r^{3}$ | 46,656 |
| Pressure | $L_r$ | 36 |
| Power | $L_r^{7/2}$ | 279,936 |

Each entry follows by substituting $V_r=L_r^{1/2}$: $Q_r=L_r^2V_r=L_r^{5/2}$; $F_r=\rho_rL_r^2V_r^2=L_r^3$; pressure is force per area, $L_r$; power is force times velocity, $L_r^3L_r^{1/2}=L_r^{7/2}$. If the model fluid differs, multiply forces, pressures and power by the density ratio $\rho_r$.

![[3.4-07-froude-scale-factors.png|480]]
*Fig. 7. Prototype-to-model ratios under the Froude law (same fluid). Time and speed grow as $L_r^{1/2}$, discharge as $L_r^{5/2}$, force as $L_r^3$, power as $L_r^{7/2}$.*

> [!tip] Quick fact
> - Froude similarity applies to: **surface ships, wave motion, flow over weirs and spillways, surge and flood waves, jets, open-channel flow**.
> - It does **not** apply to: closed-pipe turbulent flow (no free surface; use Reynolds), **subsonic airfoils** (Reynolds), submarines far below the surface (Reynolds, although a submarine near the surface also makes waves).
> - Scale-up of discharge: $Q_r=L_r^{5/2}$ (not $L_r^2$).

> [!example] Worked Example 9. Spillway model (own numbers)
> A spillway with a design discharge of 1200 m$^3$/s is modelled at 1:36. (a) Find the model discharge. (b) The model shows a water velocity of 1.5 m/s at a point; find the prototype velocity. (c) A model force of 25 N acts on a gate; find the prototype force. (d) A flood lasts 1 hour in the prototype; find the time in the model.
>
> **Basis:** gravity governs; Froude law, same fluid; $L_r=36$.
>
> **(a) Discharge.** $Q_r=L_r^{5/2}=36^{2.5}=7776$:
> $Q_m=\dfrac{1200}{7776}=0.154\ \text{m}^3/\text{s}$
>
> **(b) Velocity.** $V_r=\sqrt{36}=6$: $V_p=6\times1.5=9.0$ m/s.
>
> **(c) Force.** $F_r=L_r^3=46{,}656$: $F_p=25\times46{,}656=1.166\times10^6\ \text{N}=1.17$ MN.
>
> **(d) Time.** $T_r=\sqrt{36}=6$: model time $=60\text{ min}/6=10$ min.
>
> **Check of viscous effects.** A model flow depth of 0.15 m at 1.2 m/s gives $Re=1.2\times0.15/1.004\times10^{-6}=1.8\times10^5$, high enough that the flow is turbulent and viscous effects are small (the assumption behind the law).
>
> > [!success] Answer
> > (a) 0.154 m$^3$/s; (b) 9.0 m/s; (c) 1.17 MN; (d) 10 min.

> [!example] Worked Example 10. Power and head on a weir model (own numbers)
> A weir model at 1:36 shows a head of 0.15 m and a power dissipated of 4 W in the same fluid. Find the prototype head and power.
>
> **Head.** $H_p=L_rH_m=36\times0.15=5.4$ m.
>
> **Power.** $P_r=L_r^{7/2}=36^{3.5}=279{,}936$, so $P_p=4\times279{,}936=1.12\times10^6\ \text{W}=1120$ kW.
>
> > [!success] Answer
> > $H_p=5.4$ m; $P_p\approx1.12$ MW.

> [!note] Manning roughness and the Froude law
> A Froude-scaled open-channel model needs its **roughness scaled too**. From $V=(1/n)R_h^{2/3}S^{1/2}$ with $V_r=L_r^{1/2}$, $R_{h,r}=L_r$ and $S_r=1$, the roughness ratio is $n_r=L_r^{2/3}/L_r^{1/2}=L_r^{1/6}$. For $L_r=36$, $n_r=1.82$: a prototype concrete lining with $n=0.015$ needs a model surface with $n=0.0083$, which is smoother than usual model materials and is one reason roughness is adjusted in the model.

## 7. Incomplete similarity: ships and hydraulic models

Complete similarity needs every governing group matched. In many real tests **two groups govern at once** and cannot both be matched with one scale model in the same fluid:

- A ship model needs equal **Fr** (waves) and equal **Re** (friction). Equal Fr gives $V_r=L_r^{1/2}$; equal Re needs $V_r=\nu_r/L_r$. Both hold only if $\nu_r=L_r^{3/2}$, which no common fluid provides (for $L_r=36$, $\nu_r$ would be 216).
- A hydraulic model with a free surface needs Fr, but a small model risks being **laminar or surface-tension dominated**.

The test then uses **incomplete (partial) similarity**: match the **dominant** group, and correct or neglect the other.

> [!info] Incomplete similarity
> **Incomplete similarity** is a modelling situation in which not all the governing dimensionless groups can be matched; the test matches the group that controls the quantity of interest and handles the remaining group by correction, by a Reynolds-independence argument, or by distortion of the model.
>
> *(Cengel and Cimbala Ch. 7; Hibbeler)*

### 7.1 Ship models: the Froude method

Total ship resistance has two parts with different laws:

$$C_T=C_F(Re)+C_R(Fr)$$

$C_F$ is the **frictional** coefficient, found from a flat-plate formula at the Reynolds number of the ship; $C_R$ is the **residual (wave-making plus form)** coefficient, which depends on Froude number.

![[3.4-08-ship-resistance-components.png|480]]
*Fig. 8. Ship resistance has a friction part (governed by Reynolds number, nearly flat in $Fr$) and a wave-making part (governed by $Fr$, rising steeply). Shape of the curves is schematic.*

**Froude's method.** (1) Run the model at the Froude-scaled speed and measure the total resistance $R_{Tm}$. (2) Compute $C_{Tm}=R_{Tm}/(\tfrac12\rho_mV_m^2S_m)$ and subtract the flat-plate frictional coefficient at the model Reynolds number to get $C_R$. (3) Keep $C_R$ unchanged for the ship (equal $Fr$), add the frictional coefficient at the ship Reynolds number, and compute the ship resistance. A common flat-plate line is the ITTC-1957 formula $C_F=0.075/(\log_{10}Re-2)^2$.

> [!example] Worked Example 11. Ship resistance from a model (own numbers; ITTC friction line)
> A ship of waterline length 120 m (wetted surface $3370\ \text{m}^2$) moves at 12 m/s in sea water ($\rho=1025$ kg/m$^3$, $\nu=1.19\times10^{-6}$ m$^2$/s). A 1:36 model is towed in fresh water ($\rho=998.2$ kg/m$^3$, $\nu=1.004\times10^{-6}$ m$^2$/s) and the total resistance at the matching speed is 20 N. The model wetted surface is $2.6\ \text{m}^2$. Find the model speed and the ship resistance by Froude's method. (A correlation allowance is not applied.)
>
> **Basis:** $L_r=36$, so $L_m=120/36=3.333$ m; $S_p=2.6\times36^2=3370\ \text{m}^2$.
>
> **Model speed.** $V_m=V_p/\sqrt{L_r}=12/6=2.00$ m/s; check $Fr=12/\sqrt{9.81\times120}=0.350$.
>
> **Reynolds numbers.** $Re_m=\dfrac{2.00\times3.333}{1.004\times10^{-6}}=6.64\times10^6$; $Re_p=\dfrac{12\times120}{1.19\times10^{-6}}=1.21\times10^9$. They differ by a factor of 182, so Reynolds similarity is not met.
>
> **Model coefficients.** $C_{Tm}=\dfrac{20}{\tfrac12(998.2)(2.00)^2(2.6)}=3.853\times10^{-3}$; $C_{Fm}=\dfrac{0.075}{(\log_{10}6.64\times10^6-2)^2}=3.225\times10^{-3}$; $C_R=3.853\times10^{-3}-3.225\times10^{-3}=0.628\times10^{-3}$.
>
> **Ship coefficients.** $C_{Fp}=\dfrac{0.075}{(\log_{10}1.21\times10^9-2)^2}=1.495\times10^{-3}$; $C_{Tp}=0.628\times10^{-3}+1.495\times10^{-3}=2.123\times10^{-3}$.
>
> **Ship resistance.**
> $R_p=C_{Tp}\tfrac12\rho_pV_p^2S_p=2.123\times10^{-3}\times\tfrac12(1025)(12)^2(3370)=5.28\times10^5\ \text{N}=528\ \text{kN}$
>
> **Why not scale all of the force by Froude?** Scaling the whole model force by $\rho_rL_r^3$ gives $20\times36^3\times1025/998.2=958$ kN, which **overestimates** the resistance by 80 %, because the friction share does not scale with Froude. Effective power $=R_pV_p=528\ \text{kN}\times12\ \text{m/s}=6.33$ MW.
>
> > [!success] Answer
> > $V_m=2.00$ m/s; $R_p\approx528$ kN.

### 7.2 Hydraulic models: distortion and minimum size

Open-channel, river and harbour models are **Froude models**, with three practical limits:

- **Reynolds floor.** The model must stay turbulent. A usual rule of thumb is a model channel Reynolds number of at least about 2000 to 3000, which sets a smallest depth.
- **Surface tension floor.** For **weirs and free-surface jets**, model heads below about 5 cm (typical rule of thumb) let surface tension and viscosity distort the discharge coefficient.
- **Distorted models.** A river is very long and shallow; an undistorted $L_r=1000$ model would be a film of water. The vertical scale is made **larger** than the horizontal scale (vertical exaggeration), and the **roughness is adjusted** (Section 6 note) to match slope and energy loss. The velocity scale is set by the vertical scale, $V_r=\sqrt{L_{r,vertical}}$.

### 7.3 Independence of Reynolds number

Incomplete similarity is **harmless** when a coefficient does not change with the group that is not matched:

- **Sphere and bluff body drag** is nearly constant for $10^3\lesssim Re\lesssim2\times10^5$ (Fig. 3). A model in this range predicts the prototype drag without matching $Re$.
- **Fully rough pipe flow** has $f=f(\varepsilon/D)$ only: $Re$ drops out.
- **Compressibility** can be dropped below $Ma=0.3$.
- **Fully turbulent flow** is often insensitive to $Re$ once it is well above transition; the model is run at a Reynolds number high enough to be fully turbulent, not at the full-scale value.

> [!note] What the board asks
> Concept questions ask **which group matches which case**. Fr for ships, weirs, spillways, surface waves, flood and surge waves and jets. Re for submarines, torpedoes, pumps, fans, turbines, aircraft at low speed and pipe flow. We for surface-tension phenomena. Ma for supersonic aircraft. Expect "all of the following **except**" forms.

## 8. Mach, Weber, Strouhal and cavitation models

### 8.1 Mach law

For high-speed gas flow the governing group is Mach number: $Ma_m=Ma_p$ means $V_m/a_m=V_p/a_p$. A cold wind tunnel has a lower speed of sound and so a lower required speed, $V_m=V_p\,a_m/a_p$. The speed of sound depends on $\sqrt T$, so a model in a tunnel at the prototype temperature must use the prototype speed. For aircraft at $Ma>0.3$ both $Ma$ and $Re$ matter; the usual solution is to match $Ma$ and extrapolate in $Re$, or to raise tunnel pressure to raise $Re$ at fixed $Ma$.

> [!example] Worked Example 12. Mach scaling and the compressibility limit (own numbers)
> An aircraft flies at 250 m/s at 216.65 K. (a) Find $Ma$. (b) For which flight speed at sea level (288.15 K) is $Ma=0.3$, and what is the density change there?
>
> **(a)** $a=\sqrt{1.4\times287\times216.65}=295.0$ m/s; $Ma=250/295.0=0.847$.
>
> **(b)** $a=\sqrt{1.4\times287\times288.15}=340.3$ m/s; $V=0.3\times340.3=102.1$ m/s (368 km/h). $\rho_0/\rho=(1+0.2\times0.3^2)^{2.5}=1.0456$, a 4.6 % change.
>
> > [!success] Answer
> > $Ma=0.847$ (transonic, compressibility essential); $Ma=0.3$ at 102 m/s with a 4.6 % density change.

### 8.2 Weber law

When surface tension controls (capillary waves, small droplets and bubbles, thin films, flow over weirs at very low heads), equal Weber number is needed: $(\rho V^2L/\sigma)_m=(\rho V^2L/\sigma)_p$. It conflicts with the Froude law: Fr gives $V_r=L_r^{1/2}$, We (same fluid) gives $V_r=L_r^{-1/2}$. They agree only at $L_r=1$, so a model that must show both is not possible; the model is kept large enough that surface tension is negligible.

The Weber number of Example 5 (687) is large, so surface tension is minor for that droplet compared with inertia; at We of order 1 to 10 it governs the droplet shape and breakup.

### 8.3 Strouhal number and vortex shedding

A bluff body in a stream sheds vortices alternately at a frequency $f$ that follows $St=fD/V$. For a **circular cylinder** $St\approx0.2$ across $300\lesssim Re\lesssim2\times10^5$ (Fig. 9).

![[3.4-09-strouhal-cylinder.png|480]]
*Fig. 9. Strouhal number of a circular cylinder against Reynolds number. The plateau near 0.2 is used for chimneys, cables, pipes and pitot-probe stems. Values are typical textbook figures.*

> [!example] Worked Example 13. Shedding frequency and model frequency (own numbers)
> A cylindrical chimney of diameter 0.5 m is in a 20 m/s wind. (a) Find the shedding frequency. (b) A 1:10 model (diameter 0.05 m) is tested at the same wind speed. Find its frequency and the model speed that would match the prototype Strouhal number at the prototype frequency.
>
> **Basis:** $St=0.2$ (plateau value).
>
> **(a)** $f=St\,V/D=0.2\times20/0.5=8.0$ Hz.
>
> **(b)** At 20 m/s the model sheds at $f_m=0.2\times20/0.05=80$ Hz. The model law is equality of the Strouhal **number**, so the frequency scale is $f_r=f_p/f_m=V_r/L_r$. At the same wind speed ($V_r=1$) the model frequency is $L_r=10$ times higher, as found. To reproduce the prototype's 8 Hz the model would have to run at $V_m=fD_m/St=8\times0.05/0.2=2$ m/s.
>
> **Check.** If shedding frequency approaches a structure's natural frequency, resonance follows; the design test is $f_{shed}\ne f_n$.
>
> > [!success] Answer
> > $f=8$ Hz; $f_m=80$ Hz at 20 m/s.

### 8.4 Cavitation number

A local pressure that falls to the vapor pressure forms vapor bubbles, which collapse and damage surfaces. Pump inlets, valves, orifices, propellers and hydrofoils are the usual places. The cavitation number $\sigma_c=(p-p_v)/(\tfrac12\rho V^2)$ is the ratio of the pressure margin to the dynamic pressure; a **lower $\sigma_c$ means more risk**. For similarity, the model is tested at the **same $\sigma_c$**, which means that the tunnel pressure and vapor pressure must be adjusted (a closed-circuit cavitation tunnel is a pressure-controlled loop).

> [!example] Worked Example 14. Cavitation number and tunnel pressure (own numbers)
> A valve passes 20 deg C water ($\rho=998.2$ kg/m$^3$, $p_v=2.339$ kPa) at 12 m/s with an upstream absolute pressure of 150 kPa. (a) Find $\sigma_c$. (b) A model is tested at 8 m/s in the same water; find the tunnel pressure that gives the same $\sigma_c$.
>
> **(a)** $\sigma_c=\dfrac{(150-2.339)\times10^3}{\tfrac12(998.2)(12)^2}=\dfrac{147{,}661}{71{,}870}=2.05$.
>
> **(b)** $p=p_v+\sigma_c\tfrac12\rho V_m^2=2339+2.0545\times\tfrac12(998.2)(8)^2=2339+65{,}627=67{,}966$ Pa $=68.0$ kPa absolute.
>
> **Note.** Cavitation begins when $\sigma_c$ falls to the **incipient value** of the geometry. At 15 m/s with $\sigma_i=0.5$, the pressure at which cavitation starts is $p=2339+0.5\times\tfrac12(998.2)(15)^2=58.5$ kPa absolute.
>
> > [!success] Answer
> > $\sigma_c=2.05$; tunnel pressure 68.0 kPa absolute.

## 9. Pump and fan affinity laws: the link to Fluid Machineries

Worked Example 4 gave the coefficients $C_Q=Q/(ND^3)$, $C_H=gH/(N^2D^2)$ and $C_P=P/(\rho N^3D^5)$. **Geometrically similar machines at the same $C_Q$** (similar operating points) have equal $C_H$ and $C_P$, so the **affinity laws** follow. They treat a change of speed or size of one machine as a model law with the Reynolds effect (and so efficiency) neglected.

> [!info] Affinity (fan and pump) laws
> For the same machine and fluid with speed change, or for geometrically similar machines of different size:
>
> $$\frac{Q_2}{Q_1}=\frac{N_2}{N_1}\left(\frac{D_2}{D_1}\right)^3\qquad\frac{H_2}{H_1}=\left(\frac{N_2}{N_1}\right)^2\left(\frac{D_2}{D_1}\right)^2\qquad\frac{P_2}{P_1}=\frac{\rho_2}{\rho_1}\left(\frac{N_2}{N_1}\right)^3\left(\frac{D_2}{D_1}\right)^5$$
>
> For fans use pressure rise: $\Delta p_2/\Delta p_1=(\rho_2/\rho_1)(N_2/N_1)^2(D_2/D_1)^2$.
>
> Units: ratios only.
>
> *(Cengel and Cimbala Ch. 14; Hibbeler; machine side in the Fluid Machineries packs)*

![[3.4-10-affinity-curves.png|480]]
*Fig. 10. A pump curve at 1750 rpm and the scaled curve at 1450 rpm. Matching points lie on the parabola $H\propto Q^2$ through the origin, which is the locus of equal $C_Q$.*

> [!tip] Quick fact
> - **Speed change** (same impeller): $Q\propto N$, $H\propto N^2$, $P\propto N^3$. Halving the speed cuts power to one eighth.
> - **Size change** (geometrically similar, same $N$): $Q\propto D^3$, $H\propto D^2$, $P\propto D^5$.
> - **Impeller trimming** (same casing, same $N$), the usual shop rule: $Q\propto D$, $H\propto D^2$, $P\propto D^3$. It is an approximation, since a trimmed impeller is not strictly similar; head matches the strict law and flow and power do not.
> - **Fan with density change** at constant speed and size: $Q$ is unchanged, pressure and power scale with $\rho$.
> - **Efficiency:** affinity laws predict **equal** efficiency at similar points. A larger machine is somewhat more efficient; the **Moody step-up** $\dfrac{1-\eta_p}{1-\eta_m}=\left(\dfrac{D_m}{D_p}\right)^{1/4}$ is the usual correction.

> [!example] Worked Example 15. Pump speed, size and trim (own numbers)
> A pump at 1750 rpm delivers $Q=0.05$ m$^3$/s at $H=30$ m with shaft power 18 kW; impeller diameter 0.30 m. (a) Find $Q$, $H$, $P$ at 1450 rpm. (b) Find the speed for $H=20$ m at the similar point. (c) Find the duty if the impeller is trimmed to 0.27 m at 1750 rpm.
>
> **Basis:** same fluid; similar points; affinity laws.
>
> **(a)** $r=1450/1750=0.8286$: $Q_2=0.05\times0.8286=0.0414$ m$^3$/s; $H_2=30\times0.8286^2=20.6$ m; $P_2=18\times0.8286^3=10.2$ kW.
>
> **(b)** $N_2=N_1\sqrt{H_2/H_1}=1750\sqrt{20/30}=1429$ rpm; $Q_2=0.05\times0.8165=0.0408$ m$^3$/s.
>
> **(c)** $D_2/D_1=0.9$. Head: $H_2=30\times0.9^2=24.3$ m. Using the shop rule, $Q_2=0.05\times0.9=0.045$ m$^3$/s and $P_2=18\times0.9^3=13.1$ kW. (Strict similarity would give $Q=0.0365$ and $P=10.6$ kW, which is the correct law for a **new** smaller impeller of similar shape.)
>
> > [!success] Answer
> > (a) 0.0414 m$^3$/s, 20.6 m, 10.2 kW; (b) 1429 rpm; (c) 24.3 m, 0.045 m$^3$/s, 13.1 kW (trim rule).

> [!example] Worked Example 16. Fan laws (own numbers)
> A fan at 900 rpm delivers 4.0 m$^3$/s at a pressure rise of 600 Pa and needs 3.2 kW. Find the values at 1100 rpm, and the pressure and power for the same fan and speed when the air density falls from 1.2 to 0.9 kg/m$^3$.
>
> **Check of the data.** $\eta=Q\Delta p/P=4.0\times600/3200=0.75$.
>
> **Speed.** $r=1100/900=1.2222$: $Q=4.0\times1.2222=4.89$ m$^3$/s; $\Delta p=600\times1.2222^2=896$ Pa; $P=3.2\times1.2222^3=5.84$ kW.
>
> **Density.** $\Delta p=600\times0.9/1.2=450$ Pa; $P=3.2\times0.75=2.4$ kW; $Q$ unchanged.
>
> > [!success] Answer
> > 4.89 m$^3$/s, 896 Pa, 5.84 kW; at the lower density 450 Pa and 2.4 kW.

### 9.1 Specific speed

Eliminating $D$ between $C_Q$ and $C_H$ gives a group that describes the **shape** of a machine without its size.

> [!info] Specific speed
> $$N_s=\frac{\omega\sqrt Q}{(gH)^{3/4}}\ \ (\text{dimensionless, }\omega\text{ in rad/s})$$
>
> Customary forms keep units: **US** $N_s=N\sqrt{Q_{gpm}}/H_{ft}^{3/4}$ and a metric form with $N$ in rpm, $Q$ in m$^3$/s, $H$ in m. They differ by constant factors, so the form and units must be stated.
>
> *(Cengel and Cimbala Ch. 14)*

For the pump of Example 15 ($N=1750$ rpm, $Q=0.05$ m$^3$/s, $H=30$ m): $\omega=183.3$ rad/s, giving the dimensionless value 0.577; the metric form (rpm, m$^3$/s, m) gives 30.5; the US form ($Q=792.5$ gpm, $H=98.4$ ft) gives 1577. Low specific speed means a radial (centrifugal) pump; high means mixed or axial flow.

> [!example] Worked Example 17. Moody efficiency step-up (own numbers)
> A 0.20 m model pump has an efficiency of 86 %. Estimate the efficiency of the geometrically similar 0.60 m prototype.
>
> $\eta_p=1-(1-\eta_m)(D_m/D_p)^{1/4}=1-0.14\times(0.20/0.60)^{0.25}=1-0.14\times0.7598=0.894$.
>
> > [!success] Answer
> > $\eta_p\approx89.4$ %. The formula is an empirical correction (exponent 1/4 is the most common; other exponents are in use).

## 10. Self-checks

> [!question]- 1. A formula contains $\sqrt{gL}$ and $\rho V^2$. Is it possible to form a dimensionless group from $V$, $g$ and $L$, and what is it called?
> > [!success]- Answer
> > Yes: $V/\sqrt{gL}$, the Froude number. $V^2/(gL)=L^2T^{-2}/(LT^{-2}\cdot L)=1$. It compares inertia with gravity.

> [!question]- 2. Seven variables with three dimensions give how many groups? What if the variables contain only L and T?
> > [!success]- Answer
> > $7-3=4$. With only L and T present, $j=2$ and there are $7-2=5$.

> [!question]- 3. Why is the force on a model in the same fluid, at equal Reynolds number, equal to the force on the prototype?
> > [!success]- Answer
> > $F_r=\rho_rL_r^2V_r^2$ with $\rho_r=1$ and $V_r=1/L_r$ gives $F_r=1$.

> [!question]- 4. A ship model is run at the prototype Reynolds number instead of the Froude number. What goes wrong?
> > [!success]- Answer
> > The speed would be 216 times the Froude speed for $L_r=36$ (same fluid: $V_m=V_pL_r$ against $V_p/L_r^{1/2}$, ratio $L_r^{3/2}$), and the wave pattern, which governs the residual resistance, would not match. Wave-making is a Froude phenomenon.

> [!question]- 5. Which model law applies to (a) a spillway, (b) a torpedo, (c) a supersonic aircraft, (d) a droplet in a spray, (e) a turbulent pipe?
> > [!success]- Answer
> > (a) Froude; (b) Reynolds; (c) Mach; (d) Weber; (e) Reynolds (with $\varepsilon/D$).

> [!question]- 6. A pump is run at 80 % speed. By what fraction do flow, head and power fall?
> > [!success]- Answer
> > $Q$ to 80 % (down 20 %), $H$ to 64 % (down 36 %), $P$ to 51.2 % (down 48.8 %).

> [!question]- 7. Why is a sphere test at one-tenth of the prototype $Re$ still acceptable if both lie between $10^4$ and $10^5$?
> > [!success]- Answer
> > $C_D$ is nearly constant in that range (Fig. 3), so equality of $Re$ is not needed. Below $Re\approx3\times10^5$ the boundary layer stays laminar in both cases; across the drag crisis the test would fail.

> [!question]- 8. For a prototype at $\sigma_c=2.05$ and model speed lower than the prototype's, will the model tunnel pressure be higher or lower than the prototype's?
> > [!success]- Answer
> > Lower. Equal $\sigma_c$ means $p-p_v$ scales as $\rho V^2$; in the same fluid at a lower speed the pressure difference falls with $V^2$ (Example 14: 68 kPa for the model against 150 kPa for the prototype).

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. Which group governs? (concept and "except" questions)**

- **Spot it:** "model and prototype", "similarity", "requires equality of", "all of the following except".
- **3-Minute Steps:**
  1. Free surface (ship, weir, spillway, surge, flood, jet): **Froude**.
  2. Fully submerged or enclosed viscous flow (submarine, torpedo, pipe, pump, fan, turbine, airplane at low speed): **Reynolds**.
  3. Surface tension: **Weber**. Compressible gas: **Mach**. Cavitation: **cavitation number**. Vortex shedding: **Strouhal**. Pressure drop as the unknown: **Euler**.
  4. For an "except" item, pick the case with the other law (seaplane hull is Froude; closed pipe is Reynolds).
- **Traps and conventions:** a surface ship needs both groups; the model law is the **dominant** one (Fr), and friction is corrected. A submarine deep below the surface is Reynolds; near the surface it also makes waves.
- **Sanity check:** exactly one force is the "extra" one beyond inertia in the problem statement; that force names the group.

**Pattern 2. Reynolds model speed and force**

- **Spot it:** "1:20 scale", "wind tunnel", "water tunnel", "dynamically similar", "kinematic viscosity of air and water".
- **3-Minute Steps:**
  1. $V_m=V_p\,(L_p/L_m)(\nu_m/\nu_p)$.
  2. Force: $F_p=F_m(\rho_p/\rho_m)(V_p/V_m)^2(L_p/L_m)^2$.
  3. Pressure drop: $\Delta p_p=\Delta p_m(\rho_p/\rho_m)(V_p/V_m)^2$.
- **Traps and conventions:** the scale is written $1{:}n$ (model:prototype) so $L_r=n$; velocities and viscosities invert (model needs the **higher** speed in the **same** fluid). Convert km/h to m/s before substituting. If the prototype moves in water and the model in air, the model speed is larger by the ratio $\nu_{air}/\nu_{water}$, roughly 11 to 15 for a 1:1 model.
- **Sanity check:** same fluid and equal $Re$ give equal forces; a result that is much larger than the prototype speed is expected, not a mistake.

**Pattern 3. Froude model scaling (spillways, ships, weirs)**

- **Spot it:** "model of the dam/spillway/ship", "discharge in the model", "flood lasts", "force on the prototype".
- **3-Minute Steps:**
  1. Write $L_r$. $V_r=T_r=L_r^{1/2}$; $Q_r=L_r^{5/2}$; $F_r=L_r^3$; $P_r=L_r^{7/2}$ (same fluid).
  2. Divide or multiply: model quantity $=$ prototype $/$ ratio.
  3. Different fluid: multiply force, pressure and power by $\rho_r$.
- **Traps and conventions:** discharge ratio is $L_r^{5/2}$, **not** $L_r^2$; time follows speed, $L_r^{1/2}$; $L_r$ means prototype over model.
- **Sanity check:** the model discharge is a tiny fraction (about 1/7776 at 1:36), and the model time is shorter.

**Pattern 4. Buckingham Pi counting and exponents**

- **Spot it:** "how many dimensionless groups", "dimensions of", "express in terms of", "find the exponent".
- **3-Minute Steps:**
  1. Count variables $n$ and dimensions $j$; groups $=n-j$.
  2. Table of M, L, T exponents; choose $\rho$, $V$, $D$ as repeating variables.
  3. Solve exponents (M first through $\rho$, then T through $V$, then L through $D$).
- **Traps and conventions:** do not use the dependent variable as a repeating variable; $\theta$ (temperature) adds a fourth dimension; angles and $L/D$ are groups already.
- **Sanity check:** substitute dimensions back and see that M, L and T all cancel.

**Pattern 5. Pump and fan scaling (affinity)**

- **Spot it:** "speed is changed from", "impeller is trimmed", "similar pump", "fan at different density".
- **3-Minute Steps:**
  1. Ratios $r=N_2/N_1$ and $d=D_2/D_1$ (take $d=1$ if only the speed changes).
  2. $Q_2/Q_1=rd^3$, $H_2/H_1=r^2d^2$, $P_2/P_1=(\rho_2/\rho_1)r^3d^5$ (speed only: $r$, $r^2$, $r^3$).
  3. For a given target $H$ or $Q$, solve for $r$ first.
- **Traps and conventions:** the laws hold only for **similar points** on the curve; a system with static head does not move along $H\propto Q^2$. Trim rule differs from similarity.
- **Sanity check:** power drops as the cube of speed; 10 % speed reduction gives about 27 % power reduction.

**Pattern 6. Number evaluation (Re, Fr, Ma, St, We)**

- **Spot it:** "find the Reynolds number", "is the flow laminar", "what is the Mach number".
- **3-Minute Steps:**
  1. Convert to SI: $\nu$ in m$^2$/s (1 stoke = $10^{-4}$ m$^2$/s; 1 poise = 0.1 Pa$\cdot$s).
  2. $Re=VD/\nu$; non-circular $D=4R_H$; $a=\sqrt{kRT}$ with $T$ in kelvin.
  3. Classify: pipe laminar below about 2000, turbulent above about 4000; $Ma$ bands as the choices state them.
- **Traps and conventions:** radius against diameter in $Re$ (a "pipe of radius 30 cm" has $D=0.6$ m); temperature in kelvin for $a$.
- **Sanity check:** water in a household pipe has $Re$ of $10^4$ to $10^5$; air at 340 m/s has $Ma=1$.

## Appendix A. Formula sheet

**Dimensions.** $[F]=MLT^{-2}$; $[p]=ML^{-1}T^{-2}$; $[\mu]=ML^{-1}T^{-1}$; $[\nu]=L^2T^{-1}$; $[\sigma]=MT^{-2}$; $[P]=ML^2T^{-3}$.

**Pi theorem.** $k=n-j$; $\Pi_1=f(\Pi_2,\dots,\Pi_k)$.

**Groups.**
$$Re=\frac{\rho VL}{\mu}\quad Fr=\frac{V}{\sqrt{gL}}\quad Eu=\frac{\Delta p}{\rho V^2}\quad We=\frac{\rho V^2L}{\sigma}\quad Ma=\frac{V}{a}\quad St=\frac{fL}{V}\quad \sigma_c=\frac{p-p_v}{\tfrac12\rho V^2}$$
$$a=\sqrt{kRT}\ (\text{gas}),\qquad a=\sqrt{E/\rho}\ (\text{liquid}),\qquad \frac{\rho_0}{\rho}=\left(1+\frac{k-1}{2}Ma^2\right)^{1/(k-1)}$$

**Similarity ratios** (prototype over model): $L_r$, $V_r$, $T_r=L_r/V_r$, $Q_r=L_r^2V_r$, $F_r=\rho_rL_r^2V_r^2$.

**Reynolds law:** $V_r=\nu_r/L_r$; same fluid $V_m=V_pL_r$.

**Froude law** (same fluid): $V_r=T_r=L_r^{1/2}$, $Q_r=L_r^{5/2}$, $F_r=W_r=L_r^3$, $p_r=L_r$, $P_r=L_r^{7/2}$, $n_r=L_r^{1/6}$ (Manning).

**Ship resistance:** $C_T=C_F(Re)+C_R(Fr)$; $C_F=0.075/(\log_{10}Re-2)^2$.

**Affinity:** $Q\propto ND^3$; $H\propto N^2D^2$; $P\propto\rho N^3D^5$; fan $\Delta p\propto\rho N^2D^2$; $N_s=\omega\sqrt Q/(gH)^{3/4}$; Moody step-up $\dfrac{1-\eta_p}{1-\eta_m}=(D_m/D_p)^{1/4}$.

**Drag:** $F_D=C_D\tfrac12\rho V^2A$; Stokes $C_D=24/Re$.

## Appendix B. Board traps

1. **Scale written the wrong way round.** A 1:20 model means model length is 1/20 of the prototype, so $L_r=20$; the Reynolds model speed is **20 times larger** in the same fluid, not smaller.
2. **Using the wrong group for a ship or a submarine.** A surface ship is Froude; a submerged submarine is Reynolds. "Seaplane hulls" is a Froude item, which is why it is the exception in a Reynolds list.
3. **Closed pipe and Froude.** There is no free surface in a closed pipe running full, so Froude similarity is the exception in a Froude list.
4. **$Q_r=L_r^{5/2}$.** Not $L_r^2$ and not $L_r^3$.
5. **Same fluid does not mean same force.** Same fluid with Froude gives $F_r=L_r^3$; same fluid with Reynolds gives $F_r=1$.
6. **Euler number versus pressure coefficient.** The two differ by a factor of 2; the question's own definition decides.
7. **Froude length.** Open channel: flow depth $y$; ship: waterline length; weir: head $H$. Use the length the problem or its formula uses.
8. **Counting groups.** If variables contain only L and T, $j=2$. A variable that is already dimensionless counts as a group on its own.
9. **Dimension of $n$ in Manning.** $TL^{-1/3}$; 1.486 is the unit conversion. Empirical formulas carry units.
10. **Mach class boundaries.** Reviewer: subsonic below 0.8, transonic 0.8 to 1.3, supersonic 1.3 to 5, hypersonic above 5. Many items: subsonic below 1, supersonic 1 to 5. The incompressible limit for gases is 0.3.
11. **Temperature in the speed of sound** is kelvin: $a=\sqrt{kRT}$.
12. **$Re$ uses diameter, not radius**, and $D=4R_H$ for non-circular sections.
13. **Affinity laws are for similar points.** Not for any point on a system curve with static lift, and not when efficiency changes much (large size or speed ratios).
14. **Trim rule.** $Q\propto D$, $P\propto D^3$ for trimming; $Q\propto D^3$, $P\propto D^5$ for a similar machine. Head is $D^2$ in both.
15. **$g$ = 9.81 or 9.807.** Fr and Ma-based answers are hardly changed, but 4-digit options can be.[^g-value]
16. **Fan power with density.** At constant $N$ and size, power and pressure scale with $\rho$; volume flow does not.

## Appendix C. Source index

**Hibbeler, *Fluid Mechanics in SI Units*, 2nd ed. (2021).** The chapter on dimensional analysis and similitude: dimensional homogeneity, Buckingham Pi theorem, similitude and model laws. **Page and section numbers were not checked in the cloud** (the 189 MB PDF is not available there); the pack follows the standard order of the chapter.

**Cengel and Cimbala, *Fluid Mechanics: Fundamentals and Applications*.** Ch. 7 (dimensions and units, dimensional homogeneity, dimensional analysis and similarity, method of repeating variables, experimental testing, modeling and incomplete similarity) and Ch. 14 (turbomachinery, affinity laws, specific speed). Section and page numbers were not checked.

**PIPE Reviewer, Day 5 lesson (Fluid Mechanics and Fuel and Combustion).** Used for: Reynolds number definition, $d=4R_H$, flow bands (slides 35 to 36); Mach number, flow classes and speed of sound (slides 59 to 60); drag equation (slide 61).

| Section | Content | Source |
|---|---|---|
| 1 | Dimensions, homogeneity, Chezy and Manning | Hibbeler; Cengel and Cimbala Ch. 7 |
| 2 | Pi theorem, repeating variables, examples | Hibbeler; Cengel and Cimbala Ch. 7 |
| 3 | Groups; Re, Ma | Cengel and Cimbala; PIPE Reviewer, Day 5 lesson |
| 4 to 8 | Similarity, model laws, incomplete similarity | Hibbeler; Cengel and Cimbala Ch. 7 |
| 9 | Affinity laws, specific speed | Cengel and Cimbala Ch. 14 |

All worked numbers were recomputed in Python (the work file for this pack). Examples 5 to 17 use the author's own numbers on the standard relations; they are not copied from any book.

[^g-value]: Using 9.807 changes $Fr=12/\sqrt{9.807\times120}$ from 0.3497 to 0.3498; the 0.03 % difference does not change a choice unless options differ in the fourth digit.
