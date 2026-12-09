---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Fluid Mechanics
topic: Fluid flow & energy equations
subtopic:
  - Continuity & Bernoulli
  - Jets, momentum & forces
concepts:
  - Lagrangian and Eulerian descriptions, material derivative
  - Local and convective acceleration
  - Streamlines, pathlines, streaklines
  - Steady, uniform, laminar, turbulent, compressible and incompressible flow
  - Reynolds transport theorem and control volumes
  - Continuity equation for steady and unsteady flow
  - Bernoulli equation along a streamline and its restrictions
  - Torricelli's theorem, siphon, stagnation pressure
  - General energy equation with pump head, turbine head and head loss
  - Kinetic energy correction factor
  - Hydraulic grade line and energy grade line
  - Linear momentum equation, forces on bends, nozzles and reducers
  - Stationary and moving vanes, jet force and jet power
  - Jet propulsion, thrust and propulsive efficiency
  - Moment of momentum, sprinklers, Euler turbomachine equation
sources:
  - "Hibbeler, Fluid Mechanics in SI Units, 2nd ed. (2021), Ch. 3 Fluid Kinematics, Ch. 4 Conservation of Mass and Energy, Ch. 5 Fluid Momentum (cited by chapter; page numbers not checked)"
  - "Cengel and Cimbala, Fluid Mechanics: Fundamentals and Applications, Ch. 4 Fluid Kinematics, Ch. 5 Bernoulli and Energy Equations, Ch. 6 Momentum Analysis of Flow Systems (cited by chapter)"
  - "PIPE Reviewer, Day 5 lesson, Fluid Mechanics (continuity, Bernoulli, energy equation with pump and turbine, orifice coefficients)"
status: unread
board-subject: PIPE
tags:
  - fluid-kinematics
  - bernoulli
  - energy-equation
  - momentum
  - jets
semester: 2nd Year - 2nd Semester
needs:
  - "[[Fluid Statics]]"
  - "[[First Law for Open Systems (Control Volumes)]]"
  - "[[Partial Differentiation]]"
---

# Fluid Kinematics, Bernoulli, Energy and Momentum

> [!abstract] Overview
> - **Section 1:** how fluid motion is described: Lagrangian and Eulerian views, the material derivative, local and convective acceleration, streamlines, pathlines and streaklines, and the standard classification of flows.
> - **Section 2:** systems, control volumes and the Reynolds transport theorem in brief, the single statement from which continuity, energy and momentum follow.
> - **Section 3:** the continuity equation for steady, unsteady, incompressible and compressible flow, with junctions, tank filling and unit conversion.
> - **Section 4:** Bernoulli's equation along a streamline: derivation, the four restrictions, pressure, energy and head forms, Torricelli's theorem, the siphon, the converging channel, stagnation pressure and the limit of incompressibility.
> - **Section 5:** the general energy equation with pump head, turbine head, head loss and the kinetic energy correction factor, and the hydraulic grade line and energy grade line.
> - **Section 6:** the linear momentum equation: forces on bends, reducers and nozzles, stationary and moving vanes, jet force and jet power, jet propulsion.
> - **Section 7:** the moment-of-momentum equation: the rotating sprinkler and the Euler turbomachine equation.
> - **Worked examples:** twenty-five examples with every number recomputed in Python, followed by self-checks, a Board-Exam Solving Guide, a formula sheet and board traps.
> - **Left to other packs:** flow meters (venturi, orifice, pitot-static calibration, weirs) are in [[Open Channel Flow and Flow Measurement]]; pipe friction, minor-loss coefficients and networks are in [[Pipe Flow, Losses and Networks]].

**Sources.** Hibbeler, *Fluid Mechanics in SI Units*, 2nd edition (2021), Chapters 3 to 5, and Cengel and Cimbala, *Fluid Mechanics: Fundamentals and Applications*, Chapters 4 to 6, cited by chapter *(Hibbeler Ch. 4)*. Philippine board conventions come from the PIPE Reviewer Day 5 lesson, cited *(PIPE Reviewer, Day 5 lesson, p. n)* with the slide number. The derivations and board-style examples follow the standard textbook treatment of these chapters and are marked as such; every worked number is original and recomputed.

**How to read this pack.** Sections 1 and 2 are description and set the vocabulary. Sections 3 to 5 are the scalar balances (mass and energy) and carry most of the arithmetic on the board. Sections 6 and 7 are the vector balances (momentum and moment of momentum) and are where sign and direction errors occur. Every problem in the chapter reduces to one of three control-volume statements: **what mass comes in and goes out**, **what energy per unit weight is added, lost or removed**, and **what force is needed to change the momentum**. Section 4 is a special case of Section 5 with no pump, no turbine and no loss, and the Solving Guide at the end sorts board problems into those three questions.

**Assumed background.** Density, specific weight and specific gravity ([[Fluid Properties and Fundamentals]]), gauge and absolute pressure ([[Fluid Statics]]), and the first-law energy balance for open systems ([[First Law for Open Systems (Control Volumes)]]). The short whole-course treatment in [[Fluid Statics, Flow and Pipe Losses]] covers the same ground with fewer derivations. Physics-level fluids are in [[Fluid Mechanics (Physics Level)]], and machines that use the turbine and pump equations are in the Fluid Machineries notes (P3C).

**Constants.** $g=9.81$ m/s$^2$, water $\rho=1000$ kg/m$^3$, $\gamma=9.81$ kN/m$^3$, atmospheric pressure 101.325 kPa unless a problem states otherwise. One horsepower is 746 W in the board convention.

---

## 1. Describing fluid motion

A fluid is a continuum whose every point can move differently from its neighbours, so the first task is to decide how to keep track of it. Two descriptions exist and the choice decides what an "acceleration" means *(Hibbeler Ch. 3; Cengel and Cimbala Ch. 4)*.

> [!info] Lagrangian and Eulerian descriptions
> The **Lagrangian description** follows an individual fluid particle (or a fixed mass of fluid, a *system*) and records its position $\vec r(t)$, velocity $\vec V=d\vec r/dt$ and acceleration $\vec a=d\vec V/dt$ along its path. It is Newton's second law as used for solids.
>
> The **Eulerian description** watches fixed points in space and records the **velocity field** $\vec V(x,y,z,t)=u\,\hat i+v\,\hat j+w\,\hat k$ there, together with the pressure field $p(x,y,z,t)$. The set of fields is a **flow field**.
>
> Fluid mechanics uses the Eulerian description almost always, because a pipe, nozzle or pump is a fixed region through which fluid passes and no instrument rides with a particle.
>
> *(standard textbook treatment: Hibbeler Ch. 3, Cengel and Cimbala Ch. 4)*

![[3.3-01-lagrangian-eulerian.png|560]]
*Fig. 1. Lagrangian view (one particle followed through time) and Eulerian view (the velocity read at fixed points). The Eulerian acceleration needs more than the time derivative of the velocity at a point.*

### 1.1 Acceleration of a fluid particle: the material derivative

A particle moving through the Eulerian field has velocity $\vec V(x(t),y(t),z(t),t)$. Differentiating with the chain rule, with $dx/dt=u$, $dy/dt=v$ and $dz/dt=w$, gives the acceleration of the particle written in field variables:

$$\vec a=\frac{D\vec V}{Dt}=\underbrace{\frac{\partial\vec V}{\partial t}}_{\text{local}}+\underbrace{u\frac{\partial\vec V}{\partial x}+v\frac{\partial\vec V}{\partial y}+w\frac{\partial\vec V}{\partial z}}_{\text{convective}}=\frac{\partial\vec V}{\partial t}+(\vec V\cdot\nabla)\vec V$$

In components, for the $x$ direction:

$$a_x=\frac{\partial u}{\partial t}+u\frac{\partial u}{\partial x}+v\frac{\partial u}{\partial y}+w\frac{\partial u}{\partial z}$$

and likewise for $a_y$ and $a_z$. The operator $D/Dt=\partial/\partial t+\vec V\cdot\nabla$ is the **material (substantial) derivative**; it gives the rate of change of any property of a particle, including velocity.

> [!info] Local and convective acceleration
> **Local acceleration** $\partial\vec V/\partial t$ is the change of velocity with time at a fixed point. It is zero in a **steady** flow.
>
> **Convective acceleration** $(\vec V\cdot\nabla)\vec V$ is the change of velocity of the particle because it is carried to a place where the velocity is different. It is zero in a **uniform** flow (velocity the same everywhere along the path).
>
> A particle can accelerate in a steady flow: water speeds up in a nozzle although the discharge is constant. Units: m/s$^2$.
>
> *(Cengel and Cimbala Ch. 4)*

> [!tip] Quick fact
> - **Steady** means $\partial/\partial t=0$ at every point: no local acceleration. **Uniform** means no change along the streamline: no convective acceleration.
> - In one-dimensional flow along a streamline, $a_s=\partial V/\partial t+V\,\partial V/\partial s$. For steady flow $a_s=V\,dV/ds=d(V^2/2)/ds$, the term that becomes the velocity head in Bernoulli's equation.

![[3.3-15-convective-acceleration-taper.png|520]]
*Fig. 2. Steady flow in a tapering pipe: the velocity at each point does not change with time, but each particle accelerates as it moves into the narrower section.*

### 1.2 Worked examples

> [!example] Worked Example 1. Acceleration from a velocity field
> A two-dimensional unsteady incompressible flow has $u=2xt$ and $v=-2yt$ (velocity in m/s, $x$ and $y$ in m, $t$ in s). Find the acceleration of the particle at $(x,y)=(1.5,0.5)$ m at $t=2$ s, and show how much is local.
>
> **Basis.** Eulerian field, material derivative, no $z$ component.
>
> **Step 1. Check continuity.** $\partial u/\partial x+\partial v/\partial y=2t-2t=0$, so the field is a possible incompressible flow.
>
> **Step 2. $a_x$.**
> $a_x=\partial u/\partial t+u\,\partial u/\partial x+v\,\partial u/\partial y=2x+(2xt)(2t)+0=2x+4xt^2$
> At the point: $a_x=2(1.5)+4(1.5)(2)^2=3+24=27\ \text{m/s}^2$, of which the local part is $2x=3$ m/s$^2$.
>
> **Step 3. $a_y$.**
> $a_y=\partial v/\partial t+u\,\partial v/\partial x+v\,\partial v/\partial y=-2y+(-2yt)(-2t)=-2y+4yt^2$
> At the point: $a_y=-2(0.5)+4(0.5)(4)=-1+8=7\ \text{m/s}^2$, local part $-2y=-1$ m/s$^2$.
>
> **Step 4. Magnitude.** $|\vec a|=\sqrt{27^2+7^2}=27.89\ \text{m/s}^2$, directed 14.5 degrees above the $x$ axis.
>
> > [!success] Answer
> > $a_x=27$ m/s$^2$, $a_y=7$ m/s$^2$, $|\vec a|=27.9$ m/s$^2$. Only 3 m/s$^2$ of $a_x$ is local; the convective part dominates.

> [!example] Worked Example 2. Local and convective acceleration in a tapering pipe
> Water flows through a conical pipe whose diameter falls linearly from 0.30 m at $x=0$ to 0.15 m at $x=2$ m, $D(x)=0.30-0.075x$ m. (a) For a steady discharge of 0.060 m$^3$/s find the acceleration of a particle at $x=1$ m. (b) If the discharge is also rising at 0.030 m$^3$/s per second, find the total acceleration at $x=1$ m at the instant $Q=0.060$ m$^3$/s.
>
> **Basis.** One-dimensional flow, mean velocity $V=Q/A$ over each section.
>
> **Step 1. Velocity field.** $V(x)=Q/[\tfrac{\pi}{4}D^2]$. At $x=0$, $V=0.849$ m/s; at $x=2$ m, $V=3.395$ m/s; at $x=1$ m, $D=0.225$ m and $V=0.06/0.03976=1.509$ m/s.
>
> **Step 2. Convective term.** $A=\tfrac{\pi}{4}D^2$ so $V=4Q/(\pi D^2)$ and
> $\dfrac{dV}{dx}=-\dfrac{8Q}{\pi D^3}\dfrac{dD}{dx}=-\dfrac{8(0.06)}{\pi(0.225)^3}(-0.075)=1.006\ \text{s}^{-1}$
> $a_{conv}=V\,dV/dx=1.509(1.006)=1.518\ \text{m/s}^2$
>
> **Step 3. Part (b), local term.** $\partial V/\partial t=(dQ/dt)/A=0.030/0.03976=0.754$ m/s$^2$, so $a=0.754+1.518=2.27$ m/s$^2$.
>
> > [!success] Answer
> > (a) 1.52 m/s$^2$, all convective. (b) 2.27 m/s$^2$ (0.75 local plus 1.52 convective). The Reynolds number at the inlet is $0.849(0.30)/1.004\times10^{-6}=2.5\times10^5$, turbulent, so the one-dimensional mean-velocity treatment describes the average flow only.

### 1.3 Streamlines, pathlines and streaklines

Three families of curves describe the same flow and coincide only in steady flow *(Hibbeler Ch. 3; Cengel and Cimbala Ch. 4)*.

| Line | Definition | How it is found |
|---|---|---|
| **Streamline** | Curve tangent to the velocity vector at every point **at one instant** | $dx/u=dy/v=dz/w$ with $t$ held constant |
| **Pathline** | Track of **one particle** over time | integrate $dx/dt=u$, $dy/dt=v$ |
| **Streakline** | Locus at one instant of **all particles that have passed through a fixed point** (smoke from a chimney, dye from a nozzle) | join the present positions of particles released from the point at all earlier times |

> [!tip] Quick fact
> - In **steady** flow the three lines are identical.
> - **No fluid crosses a streamline**; the velocity is tangent to it. A stream tube bounded by streamlines acts as a pipe with impermeable walls, which is what lets continuity and Bernoulli be applied along it.
> - Streamlines never intersect except at a stagnation point, where the velocity is zero.

![[3.3-02-streamline-pathline-streakline.png|520]]
*Fig. 3. A flow with $u=1$ m/s and $v=0.8\sin(\pi t)$ m/s. At $t=2$ s the streamlines are straight (the transverse velocity depends only on time), the pathline of the particle released at the origin at $t=0$ is a wave, and the streakline from the same point is a different wave.*

For a steady two-dimensional field with $u=2x$ and $v=-2y$, $dy/dx=v/u=-y/x$, so $x\,y=C$: streamlines are rectangular hyperbolas. The streamline through $(2,1)$ has $C=2$ and reaches $y=0.5$ m at $x=4$ m. Because the flow is steady this is also the pathline of every particle on it.

### 1.4 Natural coordinates: acceleration along and across a streamline

Along a streamline, in natural coordinates, the acceleration has a **tangential** component $a_s$ and a **normal** component $a_n$ pointing to the centre of curvature:

$$a_s=\frac{\partial V}{\partial t}+V\frac{\partial V}{\partial s}\qquad a_n=\frac{V^2}{R}+\frac{\partial V_n}{\partial t}$$

where $R$ is the radius of curvature of the streamline. The tangential term gives Bernoulli's equation along the streamline; the normal term gives the pressure change **across** streamlines. Applying Newton's law across a curved steady flow of density $\rho$:

$$\frac{\partial p}{\partial n}=\rho\frac{V^2}{R}\qquad(\text{pressure rises away from the centre of curvature, ignoring gravity})$$

> [!example] Worked Example 3. Pressure gradient across a bend
> Water flows steadily at 3.0 m/s around a bend whose streamlines have a radius of curvature of 2.0 m. Find the normal acceleration and the pressure gradient across the streamlines (gravity ignored).
>
> **Step 1.** $a_n=V^2/R=3.0^2/2.0=4.5\ \text{m/s}^2$ toward the centre of curvature.
>
> **Step 2.** $\partial p/\partial n=\rho V^2/R=1000(4.5)=4500\ \text{Pa/m}=4.5$ kPa/m, with the higher pressure on the outer wall.
>
> > [!success] Answer
> > $a_n=4.5$ m/s$^2$; pressure increases by 4.5 kPa per metre toward the outside of the bend. Bernoulli's equation therefore holds **along** a streamline but not **across** streamlines in a curved flow.

### 1.5 Classification of flows

| Pair | Definition | Typical board consequence |
|---|---|---|
| **Steady / unsteady** | Properties at a point do not / do change with time | steady is assumed unless a tank level changes or a valve closes |
| **Uniform / non-uniform** | Velocity the same / different at all points along the path | pipe of constant diameter is uniform; a nozzle is non-uniform |
| **Laminar / turbulent** | Smooth layers / chaotic mixing; decided by the Reynolds number $Re=\rho VD/\mu$ | board limit $Re\le2000$ laminar; textbooks put the transition at about 2300 to 4000 |
| **Compressible / incompressible** | Density varies / is constant | liquids are incompressible; a gas below about Mach 0.3 is treated as incompressible |
| **Rotational / irrotational** | Particles rotate / do not rotate about their own axes | ideal-fluid Bernoulli between streamlines needs irrotational flow |
| **One-, two-, three-dimensional** | Number of space coordinates the velocity depends on | pipe flow is treated as one-dimensional with the mean velocity |
| **Internal / external** | Bounded by walls / around a body | pipes and nozzles are internal; drag is external ([[External Flow, Boundary Layers, Drag and Lift]]) |

> [!tip] Quick fact
> - **Reynolds number** $Re=\rho VD/\mu=VD/\nu$: the ratio of inertia to viscous forces. For circular pipes: laminar below about 2300 in textbooks, and the reviewer takes **laminar at $Re\le2000$** *(PIPE Reviewer, Day 5 lesson, p. 35)*;[^re-limits] turbulent flow is fully established above about 4000.
> - For a non-circular section the reviewer replaces $D$ by $4R_H$ with the **hydraulic radius** $R_H=A/P_{wet}$ *(PIPE Reviewer, Day 5 lesson, p. 36)*; $D_h=4R_H=4A/P_{wet}$. The pipe-flow treatment is in [[Pipe Flow, Losses and Networks]].
> - **Mach number** $Ma=V/a$ with $a=\sqrt{kRT}$ in a gas or $a=\sqrt{E/\rho}$ in a liquid *(PIPE Reviewer, Day 5 lesson, p. 60)*. Below $Ma=0.3$ density changes are under 5 % and the gas is treated as incompressible. At 15 degrees C, $a=340$ m/s in air, so 0.3 is 102 m/s.

> [!note] Ideal fluid
> The reviewer defines a perfect (ideal) fluid as one with **no friction and no viscosity, incompressible** *(PIPE Reviewer, Day 5 lesson, p. 3)*. Bernoulli's equation is the energy equation of an ideal fluid; Section 5 restores friction through the head loss $h_L$.

---

## 2. Systems, control volumes and the Reynolds transport theorem

Newton's laws and the first law are stated for a **system**: a fixed collection of fluid particles. A system deforms and moves continuously, so it is awkward to follow. Fluid machines are analysed instead with a **control volume** (CV): a region fixed in space (or moving at a known velocity) with a **control surface** (CS) through which fluid crosses *(Hibbeler Ch. 4; Cengel and Cimbala Ch. 4 and 5)*.

> [!info] Reynolds transport theorem (RTT)
> Let $B$ be any extensive property of the system (mass $m$, momentum $m\vec V$, energy $E$, angular momentum $\vec H$) and $b=B/m$ its intensive value per unit mass. For a **fixed** control volume that coincides with the system at time $t$:
>
> $$\frac{dB}{dt}\bigg|_{system}=\frac{d}{dt}\int_{CV}\rho\,b\,dV+\int_{CS}\rho\,b\,(\vec V\cdot\hat n)\,dA$$
>
> The first term is the **storage** of $B$ inside the CV. The second is the **net flux** of $B$ out of the CS; $\vec V\cdot\hat n$ is positive on outflow and negative on inflow, with $\hat n$ the outward normal. For a moving CV replace $\vec V$ by the velocity **relative to the CV**, $\vec V_r$.
>
> *(Cengel and Cimbala Ch. 4; Hibbeler Ch. 4)*

![[3.3-03-reynolds-transport-control-volume.png|560]]
*Fig. 4. System and fixed control volume. At $t$ the two coincide; at $t+\Delta t$ the system has moved. The rate of change of the system property equals the rate of change inside the CV plus outflow minus inflow across the control surface.*

The RTT is not a new law; it converts the system form of a law into a control-volume form. Setting $B$ equal to each property in turn:

| $B$ | $b$ | Law for the system | Control-volume equation | Section |
|---|---|---|---|---|
| mass $m$ | 1 | $dm/dt=0$ | continuity | 3 |
| momentum $m\vec V$ | $\vec V$ | $d(m\vec V)/dt=\sum\vec F$ | linear momentum | 6 |
| angular momentum $\vec H$ | $\vec r\times\vec V$ | $d\vec H/dt=\sum\vec M$ | moment of momentum | 7 |
| energy $E$ | $e$ | $dE/dt=\dot Q-\dot W$ | energy equation | 5 |

> [!tip] Quick fact
> - For **steady** flow the storage term is zero, and the balance reduces to **flux out minus flux in** across the control surface.
> - For **one-dimensional uniform** inlets and outlets the surface integral becomes a sum over the openings: $\sum \dot m\,b_{out}-\sum\dot m\,b_{in}$ with $\dot m=\rho VA$.
> - Choose the control surface where the pressure and velocity are known: across a pipe section, at a free jet, around a bend.

---

## 3. Conservation of mass: the continuity equation

Setting $B=m$ and $b=1$ in the RTT, with $dm/dt=0$ for a system:

$$0=\frac{d}{dt}\int_{CV}\rho\,dV+\int_{CS}\rho\,(\vec V\cdot\hat n)\,dA$$

For uniform flow through $N$ openings this is

$$\frac{dm_{CV}}{dt}=\sum\dot m_{in}-\sum\dot m_{out},\qquad \dot m=\rho VA=\rho Q$$

> [!info] Continuity equation
> **Steady flow, one inlet and one outlet:** $\dot m=\rho_1A_1V_1=\rho_2A_2V_2=\text{constant}$ (kg/s).
>
> **Incompressible flow** ($\rho$ constant): $Q=A_1V_1=A_2V_2=\text{constant}$ (m$^3$/s), and for circular sections $D_1^2V_1=D_2^2V_2$ *(PIPE Reviewer, Day 5 lesson, pp. 32 to 34)*.
>
> **Branching flow:** $\sum Q_{in}=\sum Q_{out}$ (incompressible).
>
> **Unsteady, tank or reservoir:** $dm/dt=\dot m_{in}-\dot m_{out}$; with constant density, $A_{surface}\,dh/dt=Q_{in}-Q_{out}$.
>
> **Differential form** (any flow): $\partial\rho/\partial t+\nabla\cdot(\rho\vec V)=0$. For incompressible flow this reduces to $\nabla\cdot\vec V=\partial u/\partial x+\partial v/\partial y+\partial w/\partial z=0$, the test used in Example 1.
>
> *(Hibbeler Ch. 4; Cengel and Cimbala Ch. 5)*

![[3.3-04-continuity-branch.png|520]]
*Fig. 5. A junction: with constant density the volume flow into the junction equals the sum of the volume flows out.*

> [!tip] Quick fact
> - Doubling the diameter divides the velocity by four (equal $Q$): $V_2=V_1(D_1/D_2)^2$.
> - The reviewer writes the volume flow as $Q=Av=\dot m\,v_s$ with $v_s$ the **specific volume**, and the mass flow as $\dot m=Q/v_s=Av\rho$ *(PIPE Reviewer, Day 5 lesson, p. 34)*. For a gas the mass flow stays constant while the volume flow changes with density.
> - **Unit traps:** 1 m$^3$ = 1000 L; 1 US gal = 3.785 L; 1 ft$^3$ = 7.48 gal; $\dot m$ in kg/s needs $\rho$ in kg/m$^3$.

### 3.1 Worked examples

> [!example] Worked Example 4. Tank filling and draining
> A cylindrical tank 2.0 m in diameter is filled by a 0.080 m$^3$/s pump while water leaves through a 75-mm pipe at 4.0 m/s. At what rate does the level rise, in m/s and in m/h?
>
> **Basis.** Incompressible flow; the control volume is the tank, whose surface area is constant.
>
> **Step 1. Outflow.** $Q_{out}=\tfrac{\pi}{4}(0.075)^2(4.0)=0.01767$ m$^3$/s.
>
> **Step 2. Net inflow.** $Q_{in}-Q_{out}=0.080-0.01767=0.06233$ m$^3$/s.
>
> **Step 3. Level.** $A_{tank}=\tfrac{\pi}{4}(2.0)^2=3.1416$ m$^2$ and $dh/dt=0.06233/3.1416=0.01984$ m/s.
>
> > [!success] Answer
> > $dh/dt=0.0198$ m/s, which is 71.4 m/h. The level rises because inflow exceeds outflow; if the outflow equalled 0.080 m$^3$/s the level would stay constant.

> [!example] Worked Example 5. Junction with an unknown branch
> A 300-mm main carries 0.150 m$^3$/s and splits into a 200-mm branch flowing at 2.5 m/s and a 150-mm branch. Find the velocity in the main and in the 150-mm branch.
>
> **Step 1. Main.** $V_1=Q_1/A_1=0.150/0.07069=2.122$ m/s.
>
> **Step 2. 200-mm branch.** $Q_2=\tfrac{\pi}{4}(0.20)^2(2.5)=0.07854$ m$^3$/s.
>
> **Step 3. 150-mm branch.** $Q_3=Q_1-Q_2=0.150-0.07854=0.07146$ m$^3$/s and $V_3=0.07146/0.017671=4.044$ m/s.
>
> > [!success] Answer
> > $V_1=2.12$ m/s and $V_3=4.04$ m/s. Check: $Q_2+Q_3=0.07854+0.07146=0.150$ m$^3$/s.

> [!example] Worked Example 6. Compressible flow: mass flow is the invariant
> Air flows steadily through a duct whose section narrows from 0.20 m diameter to 0.12 m diameter. At the larger section $\rho_1=1.8$ kg/m$^3$ and $V_1=25$ m/s; at the smaller section $\rho_2=1.2$ kg/m$^3$. Find $\dot m$, $V_2$ and the two volume flows.
>
> **Step 1. Mass flow.** $\dot m=\rho_1A_1V_1=1.8(0.031416)(25)=1.414$ kg/s.
>
> **Step 2. Exit velocity.** $V_2=\dot m/(\rho_2A_2)=1.414/(1.2\times0.011310)=104.2$ m/s.
>
> **Step 3. Volume flows.** $Q_1=0.7854$ m$^3$/s and $Q_2=1.178$ m$^3$/s.
>
> > [!success] Answer
> > $\dot m=1.41$ kg/s, $V_2=104$ m/s, $Q_1=0.785$ m$^3$/s, $Q_2=1.18$ m$^3$/s. The **mass** flow is conserved; the volume flow changes because the density changes. At 104 m/s the flow is at about Mach 0.3 in air at room temperature, the limit where treating the gas as incompressible starts to fail.

> [!example] Worked Example 7. Tube bank: volume flow, mass flow and gpm
> A heat exchanger has 12 tubes of 25 mm inside diameter, each carrying oil of $\rho=850$ kg/m$^3$ at 3.0 m/s. Find the total volume flow in L/s and in US gpm, and the mass flow.
>
> **Step 1.** One tube: $A=\tfrac{\pi}{4}(0.025)^2=4.909\times10^{-4}$ m$^2$; $Q_1=1.4726\times10^{-3}$ m$^3$/s.
>
> **Step 2.** Twelve tubes: $Q=12(1.4726\times10^{-3})=0.017671$ m$^3$/s $=17.67$ L/s.
>
> **Step 3. Unit conversion.** $17.67\ \text{L/s}\times60\ \text{s/min}\div3.785\ \text{L/gal}=280.1$ gpm.
>
> **Step 4. Mass flow.** $\dot m=850(0.017671)=15.02$ kg/s.
>
> > [!success] Answer
> > $Q=17.7$ L/s $=280$ gpm, $\dot m=15.0$ kg/s. The number of tubes multiplies **one** tube's flow; a common slip is to use the tube count as the velocity multiplier.

---

## 4. Bernoulli's equation

### 4.1 Derivation along a streamline

Apply Newton's second law to a small fluid particle of length $ds$ and cross-section $dA$ moving along a streamline that makes angle $\theta$ with the horizontal, with $z$ measured upward. The forces along the streamline are the pressure difference and the component of weight; viscous forces are neglected *(Hibbeler Ch. 4; Cengel and Cimbala Ch. 5)*:

$$-\,dp\,dA-\gamma\,dA\,ds\sin\theta=\rho\,dA\,ds\,a_s,\qquad \sin\theta=\frac{dz}{ds},\quad a_s=V\frac{dV}{ds}\ \text{(steady)}$$

Dividing by $\rho\,dA\,ds$ gives **Euler's equation along a streamline**:

$$\frac{dp}{\rho}+V\,dV+g\,dz=0$$

For constant density, integration along the streamline gives Bernoulli's equation.

> [!info] Bernoulli equation
> Along a streamline, for **steady, incompressible, frictionless** flow with no work or heat exchange:
>
> $$\frac{p_1}{\rho}+\frac{V_1^2}{2}+gz_1=\frac{p_2}{\rho}+\frac{V_2^2}{2}+gz_2\qquad\text{(energy per unit mass, J/kg)}$$
>
> $$p_1+\tfrac12\rho V_1^2+\rho gz_1=p_2+\tfrac12\rho V_2^2+\rho gz_2\qquad\text{(pressure form, Pa)}$$
>
> $$\frac{p_1}{\gamma}+\frac{V_1^2}{2g}+z_1=\frac{p_2}{\gamma}+\frac{V_2^2}{2g}+z_2\qquad\text{(head form, m)}$$
>
> The three terms are the **pressure head** $p/\gamma$, **velocity head** $V^2/2g$ and **elevation head** $z$; their sum is the **total head** $H$. In pressure form they are the static, dynamic and hydrostatic pressures *(PIPE Reviewer, Day 5 lesson, pp. 40 to 45)*.
>
> *(Hibbeler Ch. 4; Cengel and Cimbala Ch. 5)*

> [!warning] The four restrictions
> The equation is valid only when **all four** hold; a board problem usually signals which one is violated.
> 1. **Steady** flow (otherwise add the unsteady term $\int\partial V/\partial t\,ds$).
> 2. **Incompressible** flow (a gas below about Mach 0.3 qualifies).
> 3. **Frictionless** flow along the streamline (no losses, no shear work). With losses, use the energy equation of Section 5.
> 4. **Along a single streamline** (or between any two points of an irrotational flow). Do not apply it across streamlines in a curved flow (Section 1.4), and do not apply it through a pump, a turbine, a sudden expansion or a hydraulic jump, where energy is added or dissipated.

> [!tip] Quick fact
> - Total head is **constant** along the streamline; head can change form (pressure into velocity) but is not lost.
> - Where the velocity rises the pressure falls (**Bernoulli effect**), the principle of the venturi, the carburettor and the atomiser *(PIPE Reviewer, Day 5 lesson, p. 40)*.
> - Pressure terms must all be **gauge** or all **absolute**. Gauge is easiest because a free jet or open surface has $p=0$ gauge.
> - The reviewer adds that the equation is "energy per unit volume before = energy per unit volume after", and the head form carries the same three terms divided by $\gamma$ *(PIPE Reviewer, Day 5 lesson, p. 45)*.

![[3.3-05-bernoulli-egl-hgl-taper.png|520]]
*Fig. 6. Frictionless flow through a contraction. The total head (EGL) stays level; as the pipe narrows, velocity head rises and pressure head, shown by the HGL, falls by the same amount.*

### 4.2 Torricelli's theorem and the siphon

For a large tank with a small opening a depth $h$ below the free surface, take point 1 on the surface ($p_1=0$ gauge, $V_1\approx0$) and point 2 in the free jet ($p_2=0$ gauge):

$$V_2=\sqrt{2gh}\qquad\text{(Torricelli)}$$

If the tank surface carries gauge pressure $p_s$ the head becomes $h+p_s/\gamma$, so $V=\sqrt{2(gh+p_s/\rho)}$. The jet is **independent of the density of the liquid** (the same speed for water or oil at the same head) and equals the speed of a body falling freely through $h$. A jet aimed upward would rise to the original level in the ideal case, which is the test of the equation. The real jet is slower and narrower; the contraction and velocity coefficients are handled in the orifice treatment of [[Open Channel Flow and Flow Measurement]]. The reviewer's orifice section defines $C_v=V_{actual}/\sqrt{2gh}$, $C_c=A_{jet}/A_o$ and $C_d=C_cC_v$ *(PIPE Reviewer, Day 5 lesson, pp. 54 to 57)*.

![[3.3-06-torricelli-siphon.png|560]]
*Fig. 7. Left: Torricelli's jet from a tank. Right: a siphon; the outlet is 3 m below the upstream surface, the summit 1.5 m above it, and the lowest pressure occurs at the summit.*

> [!tip] Quick fact
> - **Siphon.** Discharge speed is $V=\sqrt{2gh_2}$ with $h_2$ the drop from the upstream free surface to the **outlet**, not to the summit. The summit height limits the pressure: $p_{summit}/\gamma=-(h_{summit}+V^2/2g)$.
> - A siphon fails when the summit pressure falls to the vapor pressure (about 2.34 kPa abs for water at 20 degrees C) and the liquid boils; a practical limit at sea level is a summit about 6 to 7 m above the supply surface.
> - A free jet is at **atmospheric** pressure all along its length, so its speed changes only through elevation: $V^2=V_0^2-2g\,\Delta z$.

### 4.3 Stagnation pressure

Where a streamline ends on a blunt body the fluid decelerates to rest at the **stagnation point**. Applying Bernoulli between the undisturbed stream (1) and the stagnation point (0), at the same elevation:

$$p_0=p+\tfrac12\rho V^2$$

> [!info] Static, dynamic and stagnation pressure
> **Static pressure** $p$ is the pressure of the moving fluid, measured by a gauge that moves with it or a tap flush with the wall. **Dynamic pressure** $q=\tfrac12\rho V^2$ is the pressure equivalent of the kinetic energy. **Stagnation (total) pressure** $p_0=p+q+\rho gz$ is the pressure at a point where the flow is brought to rest isentropically.
>
> Equivalent head form: stagnation head minus static head $=V^2/2g$, so $V=\sqrt{2g\,\Delta h}$ where $\Delta h$ is the rise of the pitot liquid column above the static head.
>
> *(Hibbeler Ch. 4; Cengel and Cimbala Ch. 5)*

![[3.3-07-stagnation-point.png|520]]
*Fig. 8. A streamline ending on a blunt body. At the stagnation point the velocity is zero and the pressure is the static pressure plus the dynamic pressure.*

A **Pitot tube** with an open end facing the flow measures $p_0$ and a static tap measures $p$; the difference gives $V$. The calibration, the pitot-static tube coefficients and traversing a duct are in [[Open Channel Flow and Flow Measurement]].

> [!note] Compressibility limit
> For gases the exact isentropic result is $p_0/p=(1+\tfrac{k-1}{2}Ma^2)^{k/(k-1)}$ with $k=1.4$. The incompressible value $p_0-p=\tfrac12\rho V^2$ understates $p_0-p$ by about 2 % at $Ma=0.3$ and by 6 % at $Ma=0.5$. The incompressible equation is therefore acceptable up to $Ma\approx0.3$ and not beyond.

### 4.4 Worked examples

> [!example] Worked Example 8. Torricelli jet from a pressurized tank
> A closed tank holds water 2.5 m deep above a 40-mm sharp opening in the side wall. The air above the water is at 150 kPa gauge. Find the jet speed and the discharge (frictionless, no contraction).
>
> **Basis.** Point 1 at the free surface, $V_1\approx0$; point 2 in the jet at the orifice level, $p_2=0$ gauge.
>
> **Step 1. Bernoulli.** $p_1/\rho+gh=V_2^2/2$, so $V_2=\sqrt{2(p_1/\rho+gh)}$.
>
> **Step 2. Substitute.** $V_2=\sqrt{2(150\,000/1000+9.81\times2.5)}=\sqrt{2(150+24.525)}=18.68$ m/s.
>
> **Step 3. Discharge.** $Q=\tfrac{\pi}{4}(0.040)^2(18.68)=0.02348$ m$^3$/s $=23.5$ L/s.
>
> > [!success] Answer
> > $V=18.7$ m/s, $Q=23.5$ L/s. The 150 kPa air is equivalent to 15.29 m of water, six times the elevation head, so the elevation term barely matters.

> [!example] Worked Example 9. Siphon: speed, flow and summit pressure
> A siphon of 50-mm diameter draws water from a large tank. The outlet is 3.0 m below the tank surface and the summit of the pipe is 1.5 m above the surface. Find the discharge speed, the flow and the pressure at the summit. Is cavitation a risk?
>
> **Basis.** Frictionless; $V_{summit}=V_{outlet}$ by continuity (constant diameter); $p_{atm}=101.325$ kPa.
>
> **Step 1. Outlet speed.** Surface to outlet: $V=\sqrt{2gh_2}=\sqrt{2(9.81)(3.0)}=7.672$ m/s, so $V^2/2g=3.0$ m.
>
> **Step 2. Flow.** $Q=\tfrac{\pi}{4}(0.050)^2(7.672)=0.01506$ m$^3$/s $=15.1$ L/s.
>
> **Step 3. Summit.** From the surface to the summit: $0=p_s/\gamma+V^2/2g+z_s$, so $p_s/\gamma=-(1.5+3.0)=-4.5$ m and $p_s=-4.5(9.81)=-44.15$ kPa gauge.
>
> **Step 4. Absolute pressure.** $101.325-44.145=57.18$ kPa abs, above the vapor pressure of water at 20 degrees C (2.34 kPa), so there is no cavitation.
>
> > [!success] Answer
> > $V=7.67$ m/s, $Q=15.1$ L/s, summit pressure $-44.1$ kPa gauge (57.2 kPa abs). The pressure at the summit does not depend on the outlet drop alone; it depends on the **sum** of the summit height and the velocity head.

> [!example] Worked Example 10. Converging channel: gauge pressure at the inlet
> Water flows horizontally at 0.050 m$^3$/s through a conical reducer from 200 mm to 100 mm diameter and discharges freely to the atmosphere from the 100-mm end. Neglect friction and find the gauge pressure at the 200-mm end.
>
> **Basis.** Pattern of the reviewer's converging-channel example (PIPE Reviewer, Day 5 lesson, p. 51), with different numbers.
>
> **Step 1. Velocities.** $V_1=0.050/0.031416=1.592$ m/s and $V_2=0.050/0.007854=6.366$ m/s.
>
> **Step 2. Bernoulli** (same elevation, $p_2=0$ gauge): $p_1=\tfrac12\rho(V_2^2-V_1^2)$.
>
> **Step 3. Substitute.** $p_1=\tfrac12(1000)(40.53-2.53)=19\,000$ Pa.
>
> > [!success] Answer
> > $p_1=19.0$ kPa gauge. The pressure rise at the inlet equals the loss of dynamic pressure, which is why a constriction **lowers** pressure and a diffuser **raises** it.

> [!example] Worked Example 11. Stagnation pressure and pitot reading
> (a) A car travels at 100 km/h in still air of density 1.20 kg/m$^3$. Find the gauge pressure at the stagnation point on the front. (b) A pitot tube in a water pipe shows the stagnation column 0.45 m above the static column. Find the velocity.
>
> **Step 1. (a)** $V=100/3.6=27.78$ m/s. $p_0-p=\tfrac12(1.20)(27.78)^2=463$ Pa.
>
> **Step 2. (b)** $V^2/2g=0.45$ m, $V=\sqrt{2(9.81)(0.45)}=2.971$ m/s.
>
> > [!success] Answer
> > (a) 463 Pa above ambient at the nose, about 0.46 % of atmospheric. (b) 2.97 m/s. At 100 km/h the Mach number is 0.08, well inside the incompressible range.

> [!tip] Quick fact
> - The reviewer's jet example gives the **power in the jet** as $P=\tfrac12\rho QV^2$: a 75-mm hose at 0.5 m/s ending in a 25-mm nozzle gives $V=0.5(75/25)^2=4.5$ m/s and $P=\tfrac12(1000)(2.209\times10^{-3})(4.5)^2=22.4$ W *(PIPE Reviewer, Day 5 lesson, p. 53)*.
> - **9.81 or 9.807.** $\sqrt{2gh}$ at $h=20$ m is 19.809 m/s with 9.81 and 19.806 m/s with 9.807: the two agree to three figures, so the choice only matters when answer options differ in the fourth digit.

---

## 5. The general energy equation

### 5.1 Derivation and form

Applying the first law to a control volume, steady and with a single inlet and outlet, then using the mechanical-energy form for an incompressible fluid *(Cengel and Cimbala Ch. 5; Hibbeler Ch. 4)*:

$$\frac{p_1}{\gamma}+\alpha_1\frac{V_1^2}{2g}+z_1+h_p=\frac{p_2}{\gamma}+\alpha_2\frac{V_2^2}{2g}+z_2+h_t+h_L$$

> [!info] Terms of the energy equation
> **Pump head** $h_p$ (m): energy added to the fluid per unit weight by a pump.
>
> **Turbine head** $h_t$ (m): energy extracted per unit weight by a turbine.
>
> **Head loss** $h_L$ (m): mechanical energy converted irreversibly into internal energy (a small temperature rise) by friction, fittings, turbulence, sudden expansions.
>
> **Kinetic energy correction factor** $\alpha$: the ratio of the true kinetic energy flux through a section to that computed with the mean velocity, $\alpha=\frac{1}{A}\int(u/V)^3dA$. It is 2.0 for laminar pipe flow, about 1.05 for turbulent pipe flow, and is taken as **1.0** unless the problem gives it.
>
> The reviewer writes the equation with the pump on the **inlet** side and the turbine and $H_{loss}$ on the **outlet** side, exactly as above *(PIPE Reviewer, Day 5 lesson, pp. 46 to 47)*.
>
> *(Cengel and Cimbala Ch. 5)*

> [!tip] Quick fact
> - **Power** delivered to the water by a pump: $P_w=\gamma Qh_p=\rho gQh_p$. The shaft (brake) power is $P_w/\eta_p$.
> - **Power** extracted by a turbine: $P_w=\gamma Qh_t$; the shaft output is $\eta_tP_w$.
> - A pump **adds** head ($h_p$ on the inlet side). A turbine **removes** head ($h_t$ on the outlet side). A common slip is to reverse the sign.
> - **Pipe friction** $h_f=f\frac{L}{D}\frac{V^2}{2g}$ and **minor loss** $h_m=K\frac{V^2}{2g}$ *(PIPE Reviewer, Day 5 lesson, pp. 48 to 49)*; the coefficients and the Moody chart are in [[Pipe Flow, Losses and Networks]]. The reviewer states "if $k$ is not stated, $k=0.5$" for a minor loss; that default is the sharp-edged entrance coefficient and applies only to an entrance. Do not assume it for a valve or an exit.
> - A **sudden exit** into a reservoir has $K=1.0$: all the velocity head is lost.
> - $h_L\ge0$ always. A negative $h_L$ from the numbers means the data are inconsistent or the flow is in the other direction.

### 5.2 Hydraulic grade line and energy grade line

> [!info] HGL and EGL
> The **energy grade line** (EGL) is a line drawn at the **total head** above a datum, $H=p/\gamma+V^2/2g+z$.
>
> The **hydraulic grade line** (HGL) is a line drawn at the **piezometric head** $p/\gamma+z$; it is the level to which water rises in a piezometer tube. The board also calls the HGL the **hydraulic gradient line**, and its slope the hydraulic gradient.
>
> The EGL is always $V^2/2g$ above the HGL. In an open channel the HGL is the water surface. Where the HGL falls **below** the pipe centreline the gauge pressure is negative.
>
> *(Hibbeler Ch. 4; Cengel and Cimbala Ch. 5; PIPE Reviewer, Day 5 lesson, p. 44)*

Rules for drawing them:

1. In a pipe of constant diameter both lines slope **downward in the flow direction** by the friction loss per unit length, the same slope ($S=h_L/L$).
2. The EGL **never rises** except at a pump, where it jumps up by $h_p$, and **drops** at a turbine by $h_t$.
3. A minor loss (valve, bend, entrance) produces a **sudden drop** in the EGL of $K\,V^2/2g$.
4. At a free outlet to the atmosphere the HGL lies at the pipe centreline (gauge $p=0$). At a reservoir surface both lines start at the water surface (zero velocity head).
5. A change in diameter leaves the EGL continuous (apart from losses) and moves the HGL by the change in velocity head: the HGL drops at a contraction and rises at an expansion.

![[3.3-08-energy-equation-pump-hgl-egl.png|560]]
*Fig. 9. Reservoir A to reservoir B with a pump. The EGL falls by the friction loss before the pump, jumps up by $h_p$ at the pump, and falls again to the level of reservoir B. The HGL lies one velocity head below the EGL.*

![[3.3-14-velocity-profile-correction-factors.png|480]]
*Fig. 10. Laminar and turbulent velocity profiles in a pipe with the same mean velocity. The correction factors $\alpha$ and $\beta$ are the cube and square averages of $u/V$; they are 1.0 for uniform flow, which is why the turbulent profile is nearly equal to the mean.*

### 5.3 Worked examples

> [!example] Worked Example 12. Pump between two reservoirs
> Water is pumped from reservoir A (surface 40 m above the datum) to reservoir B (surface 55 m) through a 300-mm pipe carrying 0.120 m$^3$/s. The head loss is 2.0 m between A and the pump and 3.5 m between the pump and B. Find the pump head, the water power, and the HGL and EGL elevations just after the pump.
>
> **Basis.** Both surfaces at atmospheric pressure with $V\approx0$; the exit loss into B is included in the 3.5 m.
>
> **Step 1. Energy equation A to B.** $0+0+40+h_p=0+0+55+(2.0+3.5)$, so $h_p=55-40+5.5=20.5$ m.
>
> **Step 2. Water power.** $P_w=\gamma Qh_p=9.81(0.120)(20.5)=24.13$ kW.
>
> **Step 3. Pipe velocity head.** $V=0.120/0.07069=1.698$ m/s and $V^2/2g=0.147$ m.
>
> **Step 4. Grade lines.** EGL at the pump suction $=40-2.0=38.0$ m. Just after the pump EGL $=38.0+20.5=58.5$ m and HGL $=58.5-0.147=58.35$ m. At the pump suction HGL $=37.85$ m.
>
> > [!success] Answer
> > $h_p=20.5$ m, $P_w=24.1$ kW; EGL 58.5 m and HGL 58.35 m after the pump. Fig. 9 shows these profiles.

> [!example] Worked Example 13. Pump head and power from gauge readings
> A pump delivers 0.030 m$^3$/s of water. The suction gauge reads $-30$ kPa and the discharge gauge reads 250 kPa, the discharge gauge being 0.80 m higher than the suction gauge. Suction diameter 150 mm, discharge diameter 100 mm. Find the pump head, the water power, and the motor power at 70 % overall efficiency.
>
> **Basis.** Gauge taps at the flanges; $\alpha=1$.
>
> **Step 1. Velocities.** $V_s=0.030/0.017671=1.698$ m/s and $V_d=0.030/0.007854=3.820$ m/s.
>
> **Step 2. Pump head.** $h_p=\dfrac{p_d-p_s}{\gamma}+\dfrac{V_d^2-V_s^2}{2g}+(z_d-z_s)$
> $=\dfrac{250-(-30)}{9.81}+\dfrac{3.820^2-1.698^2}{2(9.81)}+0.80=28.54+0.60+0.80=29.94$ m.
>
> **Step 3. Water power.** $P_w=9.81(0.030)(29.94)=8.811$ kW.
>
> **Step 4. Motor power.** $8.811/0.70=12.59$ kW $=16.9$ hp (746 W per hp).
>
> > [!success] Answer
> > $h_p=29.9$ m, $P_w=8.81$ kW, motor input 12.6 kW (16.9 hp). The suction reading is **negative**, so the pressure **difference** is 280 kPa, not 220 kPa.

> [!example] Worked Example 14. Turbine head and power
> A hydroelectric turbine passes 2.0 m$^3$/s from a headwater 60 m above the tailwater. Friction and fitting losses total 3.5 m. Find the turbine head, the water power extracted, and the shaft power at 88 % efficiency.
>
> **Step 1. Energy equation** (both surfaces at atmospheric pressure, $V\approx0$): $60=h_t+3.5$, so $h_t=56.5$ m.
>
> **Step 2. Water power.** $P_w=\gamma Qh_t=9.81(2.0)(56.5)=1108.5$ kW.
>
> **Step 3. Shaft power.** $0.88(1108.5)=975.5$ kW.
>
> > [!success] Answer
> > $h_t=56.5$ m, $P_w=1.11$ MW, shaft power 976 kW. Head loss reduces the **net** head available to the runner; the efficiency of the turbine itself is a separate factor.

> [!example] Worked Example 15. Head loss between two pressure gauges
> A 200-mm pipe carrying 0.040 m$^3$/s of water reduces to 100 mm. Section 1 reads 350 kPa gauge, section 2 reads 300 kPa gauge, and section 2 is 2.0 m higher than section 1. Find the head loss between them and the power dissipated.
>
> **Step 1. Velocities.** $V_1=0.040/0.031416=1.273$ m/s and $V_2=0.040/0.007854=5.093$ m/s.
>
> **Step 2. Energy equation** (no pump, no turbine): $h_L=\dfrac{p_1-p_2}{\gamma}+\dfrac{V_1^2-V_2^2}{2g}+(z_1-z_2)$
> $=\dfrac{50}{9.81}+\dfrac{1.273^2-5.093^2}{2(9.81)}-2.0=5.097-1.239-2.0=1.857$ m.
>
> **Step 3. Power lost.** $\gamma Qh_L=9.81(0.040)(1.857)=0.729$ kW.
>
> > [!success] Answer
> > $h_L=1.86$ m of water, $0.73$ kW converted to heat. The velocity head **rises** by 1.24 m in the contraction, so the apparent pressure loss of 5.10 m overstates the energy loss.

> [!example] Worked Example 16. Effect of the kinetic energy correction factor
> Laminar flow of oil at a mean velocity of 0.80 m/s enters a section. Find the velocity head with $\alpha=1$ and with the laminar value $\alpha=2$, and the error made by ignoring $\alpha$.
>
> **Step 1.** Uncorrected: $V^2/2g=0.80^2/19.62=0.0326$ m.
>
> **Step 2.** Corrected: $\alpha V^2/2g=2(0.0326)=0.0652$ m.
>
> > [!success] Answer
> > 0.0326 m against 0.0652 m, a difference of 0.0326 m. For turbulent pipe flow $\alpha\approx1.06$ and the error is 6 %, which is why the board sets $\alpha=1$.

---

## 6. The linear momentum equation

### 6.1 Control-volume form

Newton's second law for a system is $\sum\vec F=d(m\vec V)/dt$. With $B=m\vec V$ and $b=\vec V$ in the RTT:

$$\sum\vec F=\frac{d}{dt}\int_{CV}\rho\vec V\,dV+\int_{CS}\rho\vec V(\vec V\cdot\hat n)\,dA$$

For **steady** flow through openings with uniform velocity:

$$\sum\vec F=\sum\dot m_{out}\vec V_{out}-\sum\dot m_{in}\vec V_{in}\qquad\text{(one inlet, one outlet: }\sum\vec F=\dot m(\vec V_2-\vec V_1))$$

> [!info] Momentum equation, rules of use
> $\sum\vec F$ is the **vector sum of all external forces on the fluid in the control volume**: pressure forces on the control surface, the force $\vec R$ of the solid walls on the fluid, and body force (weight). The right-hand side is the **net outflow of momentum** per second.
>
> 1. Write the equation **by components** along chosen axes; the result is a force **on the fluid**.
> 2. The **force of the fluid on the solid** is the equal and opposite reaction, $-\vec R$.
> 3. Pressure forces use **gauge** pressure when the surrounding atmosphere acts on the outside of the object as well. Atmospheric pressure acts over the whole closed surface and cancels.
> 4. A pressure force acts **inward** over the control surface: $p_1A_1$ in the direction of flow at an inlet and $-p_2A_2$ at an outlet.
> 5. The correction factor $\beta=\frac1A\int(u/V)^2dA$ multiplies $\dot mV$ for a non-uniform profile; it is 1.33 laminar, about 1.02 turbulent, and is taken as 1.0.
>
> *(Hibbeler Ch. 5; Cengel and Cimbala Ch. 6)*

> [!tip] Quick fact
> - Use the **continuity** equation and Bernoulli (or the energy equation) first to find the unknown velocity and pressure at the outlet, then the momentum equation for the force.
> - The **jet** leaving to the atmosphere has $p=0$ gauge, so the exit pressure term vanishes.
> - **Mass flow** across the surface of a moving vane is the mass flow **relative** to the vane (Section 6.4).
> - A diagram of the control volume with all forces drawn is half the problem.

### 6.2 Forces on bends, reducers and nozzles

For a pipe section changing size and direction, with inlet 1 and outlet 2, the force of the pipe wall on the fluid has components

$$R_x=\dot m(V_{2x}-V_{1x})-p_1A_1\cos\theta_1+p_2A_2\cos\theta_2\qquad(\text{and similarly in }y)$$

where the angle $\theta$ is measured from the axis. For a horizontal pipe turning through a right angle (Example 17) this takes its simplest form. The force on the **pipe** is the opposite of $R$; it must be resisted by the supports (thrust blocks) or by the pipe joints.

![[3.3-09-bend-control-volume.png|520]]
*Fig. 11. Control volume for a reducing 90-degree bend. The unknown force is the wall reaction; pressure forces act on the two cut sections.*

> [!tip] Quick fact
> - The force on a bend has **two** parts: the pressure-area term $pA$, usually the larger, and the momentum term $\dot mV$.
> - A **nozzle** at the end of a hose is pulled **forward** by the water, because the pressure upstream of the nozzle acts on the larger area; the flange bolts carry this tension.
> - Gauge pressures can be used when the bend is surrounded by air at the same atmospheric pressure.
> - Weight of the fluid in the bend adds a vertical term for a vertical bend, ignored here.

### 6.3 Stationary vanes and jets

A free jet of area $A$ and speed $V$ strikes a vane that deflects it through angle $\theta$ and leaves with the same speed $V$ in a direction of turn $\theta$ (frictionless, atmospheric pressure all around, so no change in jet speed). The force along the jet axis on the vane is

$$F_x=\rho QV(1-\cos\theta),\qquad F_y=\rho QV\sin\theta$$

with $Q=AV$ and $\dot m=\rho AV$ *(Hibbeler Ch. 5)*. Special cases:

| Vane | Turning angle $\theta$ | Force along the jet |
|---|---|---|
| **Flat plate, normal to the jet** | 90 degrees | $F=\rho QV=\rho AV^2$ |
| **Inclined flat plate** (angle $\phi$ to the jet), frictionless | flow leaves along the plate | $F_n=\rho QV\sin\phi$ normal to the plate |
| **Hemispherical or 180-degree vane** | 180 degrees | $F=2\rho QV$ |
| **Turning through 60 degrees** | 60 degrees | $F_x=0.5\rho QV$ along the jet and $F_y=0.866\rho QV$ across it; the resultant is $\rho QV$ |

![[3.3-10-stationary-vanes.png|560]]
*Fig. 12. Stationary vanes: normal plate, 180-degree vane and an inclined plate. The vane takes the change in jet momentum; a 180-degree vane takes twice the force of a normal plate.*

> [!tip] Quick fact
> - **Jet on a wall (flat plate normal to the jet):** $F=\rho AV^2=\rho QV$. The water leaves sideways with no component along the original direction, so all the axial momentum is destroyed.
> - A **180-degree** vane doubles the force because the momentum is reversed, from $+\rho QV$ to $-\rho QV$.
> - **Inclined plate**, frictionless: the force is **normal** to the plate, $F_n=\rho QV\sin\phi$, and the jet splits in the ratio $Q_2/Q_3=(1+\cos\phi)/(1-\cos\phi)$ along the plate.
> - **Power in a jet** is its kinetic energy rate, $P=\tfrac12\rho QV^2=\tfrac12\rho AV^3$ *(PIPE Reviewer, Day 5 lesson, p. 53)*; the force and the power share the factor $\rho QV$.

### 6.4 Moving vanes

If the vane moves at velocity $u$ in the direction of the jet, the speed of the jet **relative to the vane** is $V-u$. The relative jet leaves the frictionless vane at the same relative speed, turned through $\theta$.

**Single vane (isolated, moving away).** The mass of water that strikes the vane per second is **less** than the nozzle flow, because the vane recedes from the stream, so $\dot m=\rho A(V-u)$. The force is

$$F=\rho A(V-u)^2(1-\cos\theta),\qquad P=Fu$$

**Series of vanes (a Pelton wheel).** There is always a vane in the jet path, so the **whole** nozzle flow is used: $\dot m=\rho AV$ and

$$F=\rho AV(V-u)(1-\cos\theta),\qquad P=Fu,\qquad \eta=\frac{P}{\tfrac12\rho AV^3}=\frac{2u(V-u)(1-\cos\theta)}{V^2}$$

> [!tip] Quick fact
> - **Power is maximum at $u=V/2$** for a series of vanes ($\eta=1$ at 180 degrees, ideal; $\eta=(1-\cos\theta)/2$ for turn $\theta$). At 165 degrees, the practical Pelton turning angle, $\eta=0.983$.
> - For a **single** moving vane the optimum is $u=V/3$, with $\eta=\tfrac{16}{27}=59$ % of the jet power at $\theta=180$ degrees.
> - Absolute exit velocity of the water leaving a 180-degree vane at $u=V/2$ is **zero**: all the jet energy has been delivered.
> - The jet force on a vane **moving away** falls to zero when $u=V$.

![[3.3-11-moving-vane-power.png|560]]
*Fig. 13. Left: output power as a fraction of the jet power against the speed ratio. The series-of-vanes (Pelton) curve peaks at $u/V=0.5$; the single-vane curve peaks at $1/3$. Right: relative velocity and the moving vane.*

### 6.5 Jet propulsion

For a vehicle or engine, take the control volume around the engine and use the velocities **relative to the vehicle**. For a steady stream entering at relative speed $V_i$ and leaving at $V_e$ through an exit of area $A_e$, with exit pressure $p_e$ and ambient pressure $p_a$ (gauge), the **thrust** is

$$T=\dot m(V_e-V_i)+(p_e-p_a)A_e$$

For a jet that expands fully to ambient pressure the second term vanishes. The useful power is the **thrust power** $P_T=TV_b$ with $V_b$ the vehicle speed, and the **propulsive efficiency** is

$$\eta_p=\frac{TV_b}{TV_b+\tfrac12\dot m(V_e-V_b)^2}=\frac{2V_b}{V_b+V_e}\qquad(\text{when }V_i=V_b)$$

since the kinetic energy left behind in the wake, $\tfrac12\dot m(V_e-V_b)^2$, is wasted.

![[3.3-12-jet-propulsion.png|520]]
*Fig. 14. A water-jet boat: the pump draws water in from the surroundings (at rest in the ground frame) and accelerates it astern. The thrust is the momentum flux difference.*

> [!tip] Quick fact
> - **Rocket:** $V_i=0$ (no intake), so $T=\dot m_pV_e+(p_e-p_a)A_e$, where $\dot m_p$ is the propellant flow.
> - **High propulsive efficiency** needs a jet speed close to the vehicle speed and a large mass flow: a propeller or fan moves a lot of air slowly, a jet little air fast.
> - A boat running at the speed of its jet ($V_e=V_b$) has $\eta_p=1$ but no thrust.
> - **Moving jet reaction:** a nozzle of area $A$ discharging at relative speed $V_r$ exerts a reaction $F=\rho AV_r^2$ on its support.

### 6.6 Worked examples

> [!example] Worked Example 17. Force on a reducing 90-degree bend
> Water flows at 0.200 m$^3$/s through a horizontal 90-degree reducing bend from 300 mm to 150 mm diameter. The inlet gauge pressure is 200 kPa. Find the outlet pressure (neglect losses) and the force of the fluid on the bend.
>
> **Basis.** Control volume between the two sections; inlet flow in $+x$, outlet flow in $+y$; weight ignored (horizontal bend, small volume); gauge pressures.
>
> **Step 1. Velocities.** $A_1=0.07069$ m$^2$, $A_2=0.017671$ m$^2$; $V_1=0.200/0.07069=2.829$ m/s and $V_2=0.200/0.017671=11.318$ m/s.
>
> **Step 2. Outlet pressure (Bernoulli).** $p_2=p_1+\tfrac12\rho(V_1^2-V_2^2)=200+\tfrac12(1000)(8.004-128.10)/1000=200-60.05=139.96$ kPa gauge.
>
> **Step 3. Pressure forces.** $p_1A_1=200\,000(0.07069)=14.137$ kN; $p_2A_2=139\,958(0.017671)=2.473$ kN.
>
> **Step 4. Mass flow.** $\dot m=1000(0.200)=200$ kg/s; $\dot mV_1=565.9$ N and $\dot mV_2=2263.5$ N.
>
> **Step 5. $x$ momentum** (wall force on the fluid $R_x$): $R_x+p_1A_1=\dot m(0-V_1)$, so $R_x=-565.9-14\,137=-14\,703$ N.
>
> **Step 6. $y$ momentum:** $R_y-p_2A_2=\dot m(V_2-0)$, so $R_y=2263.5+2473.3=4736.8$ N.
>
> **Step 7. Force on the bend** is the opposite: $F_x=+14\,703$ N and $F_y=-4737$ N, with resultant $\sqrt{14\,703^2+4737^2}=15\,447$ N at 17.9 degrees below the $x$ axis.
>
> > [!success] Answer
> > $p_2=140$ kPa gauge; the fluid pushes the bend with $F_x=14.70$ kN (in the direction of the inlet flow) and $F_y=4.74$ kN downward (opposite the outlet flow), resultant 15.4 kN. The thrust block must resist this force. The pressure terms (14.1 and 2.5 kN) are far larger than the momentum terms (0.6 and 2.3 kN).

> [!example] Worked Example 18. Force on a hose nozzle
> A fire hose of 65 mm inside diameter carries 12.0 L/s of water to a nozzle with a 25-mm outlet that discharges to the atmosphere. Neglect friction and find the gauge pressure at the nozzle inlet and the tension in the coupling bolts.
>
> **Step 1. Velocities.** $V_1=0.012/0.003318=3.616$ m/s and $V_2=0.012/0.0004909=24.446$ m/s.
>
> **Step 2. Inlet pressure.** $p_1=\tfrac12\rho(V_2^2-V_1^2)=\tfrac12(1000)(597.6-13.08)=292\,269$ Pa $=292.3$ kPa gauge.
>
> **Step 3. Momentum** (force $F$ of the nozzle on the fluid, taken positive upstream): $p_1A_1-F=\dot m(V_2-V_1)$.
> $F=292\,269(0.003318)-12.0(24.446-3.616)=969.8-249.9=719.9$ N.
>
> > [!success] Answer
> > $p_1=292$ kPa gauge and the coupling carries about 720 N in tension. The nozzle is pulled forward by the water, so the firefighter holds it back with this force.

> [!example] Worked Example 19. Horizontal conical reducer
> Water at 0.300 m$^3$/s flows through a horizontal reducer from 400 mm to 200 mm diameter. The upstream gauge pressure is 300 kPa. Find the force the water exerts on the reducer (neglect losses).
>
> **Step 1. Velocities.** $V_1=0.300/0.12566=2.387$ m/s and $V_2=0.300/0.031416=9.549$ m/s.
>
> **Step 2. Outlet pressure.** $p_2=300+\tfrac12(1000)(5.70-91.19)/1000=300-42.74=257.26$ kPa gauge.
>
> **Step 3. Momentum.** $p_1A_1-p_2A_2+R_x=\dot m(V_2-V_1)$, with $p_1A_1=37.70$ kN, $p_2A_2=8.082$ kN and $\dot m(V_2-V_1)=300(7.162)=2.149$ kN.
> $R_x=2.149-37.70+8.082=-27.47$ kN.
>
> > [!success] Answer
> > The water pushes the reducer downstream with **27.5 kN**. The reducer must be anchored against this thrust.

> [!example] Worked Example 20. Jet on stationary vanes
> A jet of water 50 mm in diameter at 20 m/s strikes (a) a flat plate normal to the jet, (b) a 180-degree hemispherical vane, (c) a plate inclined at 30 degrees to the jet (frictionless). Find the force on each along or normal to the vane.
>
> **Step 1. Flow.** $Q=\tfrac{\pi}{4}(0.050)^2(20)=0.03927$ m$^3$/s; $\dot m=39.27$ kg/s; $\rho QV=785.4$ N.
>
> **Step 2. (a)** $F=\rho QV=785$ N.
>
> **Step 3. (b)** $F=2\rho QV=1571$ N.
>
> **Step 4. (c)** Normal force $F_n=\rho QV\sin30^\circ=393$ N. The jet splits $Q_2=Q(1+\cos30^\circ)/2=0.0366$ m$^3$/s up the plate and $Q_3=Q(1-\cos30^\circ)/2=0.0026$ m$^3$/s down.
>
> > [!success] Answer
> > (a) 785 N, (b) 1571 N, (c) 393 N normal to the plate. Doubling the turning angle from 90 to 180 degrees doubles the force. A jet turned through 60 degrees gives 393 N along the jet and 680 N across it, a resultant of 785 N.

> [!example] Worked Example 21. Moving vane and a series of vanes
> A 40-mm jet of water at 25 m/s strikes a vane that turns it through 150 degrees and moves away from the nozzle at 10 m/s. Find the force and power for (a) a single vane and (b) a series of vanes on a wheel, and the efficiency of each.
>
> **Basis.** Frictionless vane, relative speed unchanged; $A=\tfrac{\pi}{4}(0.040)^2=1.2566\times10^{-3}$ m$^2$; $1-\cos150^\circ=1.866$; jet power $\tfrac12\rho AV^3=9.817$ kW.
>
> **Step 1. (a) Single vane.** $F=\rho A(V-u)^2(1-\cos\theta)=1000(1.2566\times10^{-3})(15)^2(1.866)=527.6$ N. Power $=527.6(10)=5.276$ kW.
>
> **Step 2. (b) Series.** $F=\rho AV(V-u)(1-\cos\theta)=1000(1.2566\times10^{-3})(25)(15)(1.866)=879.3$ N. Power $=8.793$ kW.
>
> **Step 3. Efficiencies.** (a) $5.276/9.817=53.7$ %; (b) $8.793/9.817=89.6$ %.
>
> > [!success] Answer
> > Single vane 528 N and 5.28 kW (54 %); series of vanes 879 N and 8.79 kW (90 %). The series uses all the jet flow; the single vane intercepts only $(V-u)/V=0.6$ of it. At $u=V/2=12.5$ m/s the series efficiency at this angle would be 93.3 %.

> [!example] Worked Example 22. Jet-propelled boat
> A water-jet boat travels at 8.0 m/s. The pump takes in 0.40 m$^3$/s from the surroundings and discharges it astern at 18.0 m/s relative to the boat. Find the thrust, the thrust power and the propulsive efficiency.
>
> **Basis.** The intake water is at rest in the ground frame, so it enters at $V_b=8.0$ m/s relative to the boat; exit pressure is ambient.
>
> **Step 1. Mass flow.** $\dot m=1000(0.40)=400$ kg/s.
>
> **Step 2. Thrust.** $T=\dot m(V_e-V_b)=400(18.0-8.0)=4000$ N.
>
> **Step 3. Thrust power.** $TV_b=4000(8.0)=32.0$ kW.
>
> **Step 4. Wake loss.** Absolute exit speed $18-8=10$ m/s: $\tfrac12\dot m(10)^2=20.0$ kW.
>
> **Step 5. Efficiency.** $\eta_p=32/(32+20)=0.615$; also $2V_b/(V_b+V_e)=16/26=0.615$.
>
> > [!success] Answer
> > $T=4.00$ kN, thrust power 32.0 kW, $\eta_p=61.5$ %. A larger mass flow at a lower jet speed would give the same thrust with less wasted energy.

> [!example] Worked Example 23. Jet engine thrust
> An engine on an aircraft flying at 200 m/s takes in 50 kg/s of air and discharges it at 600 m/s relative to the aircraft with the exit pressure equal to ambient. Neglecting fuel mass, find the thrust, the thrust power and the propulsive efficiency.
>
> **Step 1.** $T=\dot m(V_e-V_i)=50(600-200)=20\,000$ N.
>
> **Step 2.** $TV_b=20\,000(200)=4.0$ MW.
>
> **Step 3.** $\eta_p=2V_b/(V_b+V_e)=400/800=0.50$.
>
> > [!success] Answer
> > $T=20.0$ kN, thrust power 4.0 MW, $\eta_p=50$ %. Adding the fuel mass flow ($\sim2$ % of the air flow) increases the thrust slightly; it is ignored when the problem does not give it.

---

## 7. The moment-of-momentum equation

The angular-momentum form of the RTT ($B=\vec H$, $b=\vec r\times\vec V$) gives for steady flow through uniform openings

$$\sum M_{axis}=\dot m\left(r_2V_{t2}-r_1V_{t1}\right)\qquad(\text{torque on the fluid})$$

where $V_t$ is the **tangential** (swirl) component of the **absolute** velocity at radius $r$, and the torque is the torque exerted by the solid on the fluid about the axis *(Hibbeler Ch. 5; Cengel and Cimbala Ch. 6)*. The torque on the machine is the opposite. The power is $P=T\omega$.

> [!info] Euler turbomachine equation
> For a pump or turbine impeller, the head exchanged between the fluid and the rotor, per unit weight, is
>
> $$h=\frac{U_2V_{t2}-U_1V_{t1}}{g}\qquad(U=\omega r\text{, the blade speed})$$
>
> with positive $h$ for a pump (fluid gains swirl) and negative for a turbine. With no inlet swirl ($V_{t1}=0$), $h=U_2V_{t2}/g$. The theory is the moment-of-momentum equation divided by the weight flow; blade angles, slip and efficiencies are in the Fluid Machineries notes (P3C).
>
> *(Hibbeler Ch. 5; Cengel and Cimbala Ch. 6)*

![[3.3-13-sprinkler-moment-of-momentum.png|480]]
*Fig. 15. Two-arm rotating sprinkler. The reaction of the two jets provides a torque on the arms; the water enters at the axis with no swirl.*

> [!tip] Quick fact
> - For a **rotating sprinkler** each jet leaves at the relative speed $V_r=Q_{arm}/A_{nozzle}$, but its **absolute** tangential speed is $V_r-\omega r$ because the nozzle moves the other way.
> - **Torque** $T=\rho Qr(V_r-\omega r)$ (for jets perpendicular to the arm); **free-running speed** is $\omega=V_r/r$ at $T=0$; **power** $P=T\omega$ is maximum at $\omega=V_r/2r$.
> - **Held stationary**, the torque is largest, $T=\rho QrV_r$ (the "starting torque").
> - If the nozzle jets are inclined at an angle to the arm, only the tangential component $V_r\cos\alpha$ enters.

### 7.1 Worked examples

> [!example] Worked Example 24. Two-arm lawn sprinkler
> A sprinkler has two arms of radius 0.20 m, each ending in an 8.0-mm nozzle whose jet is perpendicular to the arm. The total flow is 0.60 L/s. Find (a) the relative jet speed, (b) the torque needed to hold the sprinkler fixed, (c) the free-running speed, and (d) the torque and power at 10 rad/s.
>
> **Basis.** Water enters at the axis with no swirl; friction in the bearing ignored; jets in the plane.
>
> **Step 1. Relative speed.** Flow per nozzle $=0.30$ L/s $=3.0\times10^{-4}$ m$^3$/s; $A_n=\tfrac{\pi}{4}(0.008)^2=5.027\times10^{-5}$ m$^2$; $V_r=5.968$ m/s.
>
> **Step 2. Held fixed.** $T=\rho Qr V_r=1000(6.0\times10^{-4})(0.20)(5.968)=0.716$ N$\cdot$m.
>
> **Step 3. Free running ($T=0$).** $\omega=V_r/r=5.968/0.20=29.84$ rad/s $=285$ rpm.
>
> **Step 4. At 10 rad/s.** $T=\rho Qr(V_r-\omega r)=1000(6.0\times10^{-4})(0.20)(5.968-2.0)=0.476$ N$\cdot$m and $P=T\omega=4.76$ W.
>
> **Step 5. Maximum power.** At $\omega=V_r/2r=14.92$ rad/s (142.5 rpm), $P_{max}=5.34$ W.
>
> > [!success] Answer
> > $V_r=5.97$ m/s; stalled torque 0.716 N$\cdot$m; free-running speed 29.8 rad/s (285 rpm); at 10 rad/s torque 0.476 N$\cdot$m and 4.76 W; maximum power 5.34 W at 142 rpm. The torque falls linearly with speed, so power is a parabola.

> [!example] Worked Example 25. Pump head by the Euler equation
> A centrifugal pump runs at 1450 rpm; the impeller outer radius is 0.150 m. At the outlet the absolute tangential component of the water velocity is 70 % of the blade speed. There is no inlet swirl. Find the theoretical head, the torque and the power at 0.030 m$^3$/s.
>
> **Step 1. Blade speed.** $\omega=1450(2\pi)/60=151.84$ rad/s and $U_2=151.84(0.150)=22.78$ m/s.
>
> **Step 2. Swirl.** $V_{t2}=0.70(22.78)=15.94$ m/s.
>
> **Step 3. Head.** $h=U_2V_{t2}/g=22.78(15.94)/9.81=37.0$ m.
>
> **Step 4. Torque.** $T=\rho Q r_2V_{t2}=1000(0.030)(0.150)(15.94)=71.7$ N$\cdot$m, and $P=T\omega=10.9$ kW.
>
> > [!success] Answer
> > Theoretical head 37.0 m, torque 71.7 N$\cdot$m, power 10.9 kW. Check: $\gamma Qh=9.81(0.030)(37.0)=10.9$ kW. This is the ideal (Euler) head; losses and slip lower it in a real pump.

---

## 8. Self-checks

> [!question]- 1. A particle accelerates in a steady flow. Is this a contradiction?
> > [!success]- Answer
> > No. Steady means $\partial\vec V/\partial t=0$ at a fixed point. The particle still changes velocity because it moves to places where the velocity is different (convective acceleration, $V\,dV/dx$). Water speeds up in a nozzle with constant discharge.

> [!question]- 2. Smoke from a chimney in a changing wind shows which line: streamline, pathline or streakline? When do all three coincide?
> > [!success]- Answer
> > A **streakline**: it joins all particles that have passed through one point (the chimney top). In **steady** flow the three are identical; in unsteady flow they differ (Fig. 3).

> [!question]- 3. A pipe of 100 mm diameter carries water at 2 m/s. The diameter is reduced to 50 mm. What are the new velocity and the change in velocity head?
> > [!success]- Answer
> > $V_2=2(100/50)^2=8$ m/s. Velocity head rises from $2^2/19.62=0.204$ m to $8^2/19.62=3.262$ m, a rise of 3.058 m; in a frictionless flow the pressure head falls by the same amount.

> [!question]- 4. Water flows out of a tank through an opening 5 m below the surface and rises in a vertical jet. How high does the ideal jet rise, and why is a real jet lower?
> > [!success]- Answer
> > Ideal: 5 m, the level of the surface, because $V^2/2g=h$. A real jet is lower because of friction at the orifice (the velocity coefficient $C_v<1$) and air drag; the height is $C_v^2h$.

> [!question]- 5. A 20-m head and a 20-m pressure head are applied to the same orifice. Which gives the higher jet speed?
> > [!success]- Answer
> > They are the same, $V=\sqrt{2g(20)}=19.81$ m/s. Torricelli's speed depends only on the **head**, not the fluid density. A pressure head of 20 m of oil is a different pressure from 20 m of water, but the speed is identical.

> [!question]- 6. In a siphon, which controls the discharge: the height of the summit or the drop to the outlet? Which limits the summit?
> > [!success]- Answer
> > The **drop from the upstream surface to the outlet** sets $V=\sqrt{2gh_2}$. The **summit** height limits how low the pressure falls there; it must stay above the vapor pressure to avoid cavitation and air release.

> [!question]- 7. A pump is installed in a pipe of constant diameter. What happens to the HGL and EGL across it?
> > [!success]- Answer
> > Both jump up by the pump head $h_p$; the vertical gap between them (velocity head) is unchanged because the velocity is the same on both sides. Both then slope down by friction after the pump.

> [!question]- 8. Why does the force on a pipe bend depend mainly on pressure, not on flow rate?
> > [!success]- Answer
> > The force is $pA$ plus $\dot mV$. In water pipes at normal pressures the $pA$ term is typically several times the momentum term (Example 17: 14.1 and 2.5 kN against 0.57 and 2.3 kN). In low-pressure, high-velocity gas ducts the momentum term dominates.

> [!question]- 9. For a single vane moving away from the nozzle, why is the force proportional to $(V-u)^2$ and not $(V-u)V$?
> > [!success]- Answer
> > Two factors of $(V-u)$: the **mass flow** that strikes the receding vane is $\rho A(V-u)$ (the vane outruns part of the jet) and the momentum change per unit mass is proportional to the relative speed $(V-u)$. A wheel with many vanes intercepts the **whole** flow, so only one factor $(V-u)$ remains and the mass flow is $\rho AV$.

> [!question]- 10. A sprinkler is free to turn. The torque on it is zero at one speed. What speed, and what is the power there?
> > [!success]- Answer
> > At $\omega=V_r/r$, where the absolute tangential speed of the jet is zero: torque zero, and so **power zero**. Maximum power occurs at half that speed.

> [!question]- 11. A turbine in a pipeline is added to the energy equation. On which side does $h_t$ appear, and why?
> > [!success]- Answer
> > On the **downstream** (outlet) side with $h_L$: energy at the inlet equals energy at the outlet plus what the turbine removes plus what friction destroys. A pump adds energy and appears on the inlet side.

> [!question]- 12. Why can Bernoulli not be applied across a sudden expansion?
> > [!success]- Answer
> > Turbulent eddies dissipate mechanical energy, so total head falls and the "frictionless" restriction fails. The head loss of a sudden expansion is $(V_1-V_2)^2/2g$ from combined energy and momentum equations; see [[Pipe Flow, Losses and Networks]].

---

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. Continuity: velocity, flow rate or diameter, with unit conversion**

- **Spot it:** "find the velocity (flow rate, diameter)", a pipe that changes size, a number of tubes, gallons or cubic feet in the data, mass flow of a liquid of given specific gravity.
- **3-Minute Steps:**
  1. Convert every length to metres and every flow to m$^3$/s (or to kg/s).
  2. Area $A=\tfrac{\pi}{4}D^2$; $Q=AV$ per pipe; multiply by the **number of tubes** for the total.
  3. Mass flow $\dot m=\rho Q$ with $\rho=\mathrm{SG}\times1000$ kg/m$^3$.
  4. For two sections, $V_2=V_1(D_1/D_2)^2$.
  5. For a tank, $dh/dt=(Q_{in}-Q_{out})/A_{tank}$.
- **Traps and conventions:** US gallons (3.785 L) against imperial; $\dot m$ and $Q$ equal only for $\rho$ in kg/m$^3$ with $\mathrm{SG}=1$; diameters in mm or inches.
- **Sanity check:** a doubling of diameter quarters the velocity; water pipes run at 1 to 3 m/s.

**Pattern 2. Bernoulli between two points (velocity or pressure unknown)**

- **Spot it:** "neglect friction", "discharges freely to the atmosphere", a converging channel, a jet from a tank, a siphon, a stagnation point.
- **3-Minute Steps:**
  1. Mark the two points; put $p=0$ gauge at free surfaces and free jets, and $V\approx0$ at the surface of a large tank.
  2. Use **continuity** to relate the two velocities when both are in a pipe.
  3. Write $p_1/\gamma+V_1^2/2g+z_1=p_2/\gamma+V_2^2/2g+z_2$ in **head** form; solve for the unknown.
  4. Convert the answer: $p=\gamma\times$head.
- **Traps and conventions:** **gauge against absolute**; elevation sign; the velocity head $V^2/2g$ is not $V^2/g$; Torricelli speed is from the **free surface**, not from the orifice centreline to the pipe outlet in a siphon.
- **Sanity check:** the pressure is lower where the velocity is higher; $\sqrt{2gh}\approx4.43\sqrt h$ m/s (10 m head gives 14 m/s).

**Pattern 3. Energy equation with pump or turbine (power, head loss)**

- **Spot it:** "pump", "turbine", "power", "efficiency", "head loss", two reservoirs, two gauges at different elevations.
- **3-Minute Steps:**
  1. Write the energy equation from point 1 to point 2: **pump head on the inlet side, turbine head and $h_L$ on the outlet side**.
  2. Use the gauge or reservoir condition at each point and eliminate the velocity heads that cancel.
  3. Solve for the head: $h_p=\Delta z+\Delta p/\gamma+\Delta V^2/2g+h_L$.
  4. Water power $\gamma Qh$; divide by the pump efficiency for shaft power, multiply by the turbine efficiency for output.
  5. Convert: kW $\div\ 0.746=$ hp.
- **Traps and conventions:** the reviewer's default minor-loss coefficient is 0.5 when not stated (a sharp entrance only);[^reviewer-k] a negative suction gauge adds to the pressure difference; the **head** of the pump is in metres of the pumped fluid, which is not always water.
- **Sanity check:** pump head is always at least the static lift; $h_L$ is positive.

**Pattern 4. Jet force and jet power**

- **Spot it:** "water jet strikes a wall (plate)", "force to hold the nozzle", "power available in the jet", "horsepower of the jet".
- **3-Minute Steps:**
  1. $A=\tfrac{\pi}{4}d^2$, $Q=AV$, $\dot m=\rho Q$.
  2. **Normal plate or wall:** $F=\rho AV^2$; **180-degree vane:** $2\rho AV^2$; **turning angle $\theta$:** $F_x=\rho AV^2(1-\cos\theta)$.
  3. **Nozzle holding force:** momentum balance $p_1A_1-F=\dot m(V_2-V_1)$.
  4. **Jet power:** $\tfrac12\rho AV^3=\tfrac12\dot mV^2$; hp = W/746.
- **Traps and conventions:** the jet force is $\rho AV^2$ and the jet power is $\tfrac12\rho AV^3$, so power is **not** force times velocity; for a **moving** vane use the **relative** speed $V-u$.
- **Sanity check:** a 50-mm jet at 20 m/s pushes a wall with about 0.8 kN.

**Pattern 5. Force on a bend or reducer**

- **Spot it:** "force on the pipe bend", "thrust block", gauge pressure at the inlet.
- **3-Minute Steps:**
  1. Velocities from continuity, outlet pressure from Bernoulli or the data.
  2. Draw the control volume with $p_1A_1$ (into the volume) and $p_2A_2$ (into the volume).
  3. Momentum in $x$ and $y$ separately: $R+pA\ \text{terms}=\dot m\,\Delta V$.
  4. The force on the pipe is $-R$; give resultant and angle if asked.
- **Traps and conventions:** gauge pressures only if the outside of the pipe is at atmospheric; the **pressure force at the outlet opposes the flow**; the force on the pipe has the opposite sign to the force on the fluid.
- **Sanity check:** pressure terms dominate in water; the force on a 90-degree bend points roughly along the bisector of the inlet and the reversed outlet directions.

**Pattern 6. Conceptual definitions**

- **Spot it:** "which of the following", "the equation of continuity applies", "Bernoulli's equation is a statement of".
- **3-Minute Steps:** recall the one-line definitions: Bernoulli = conservation of energy along a streamline; EGL = pressure head + velocity head + elevation; HGL = EGL minus $V^2/2g$; EGL slopes down in the flow direction except at a pump; Torricelli: $V=\sqrt{2gh}$; stagnation pressure = static + dynamic.
- **Traps and conventions:** pitot tube measures **stagnation** pressure; a piezometer measures **static**; Bernoulli head is constant only for **frictionless** flow.
- **Sanity check:** the units of every term in the head form are metres.

---

## Appendix A. Formula sheet

**A.1 Kinematics**

| Quantity | Formula | Units |
|---|---|---|
| Material derivative | $\vec a=\partial\vec V/\partial t+(\vec V\cdot\nabla)\vec V$ | m/s$^2$ |
| $a_x$ | $\partial u/\partial t+u\,\partial u/\partial x+v\,\partial u/\partial y+w\,\partial u/\partial z$ | m/s$^2$ |
| Streamline | $dx/u=dy/v=dz/w$ at fixed $t$ | |
| Normal acceleration | $a_n=V^2/R$ | m/s$^2$ |
| Pressure across streamlines | $\partial p/\partial n=\rho V^2/R$ | Pa/m |
| Reynolds number | $Re=\rho VD/\mu=VD/\nu$ | dimensionless |
| Hydraulic diameter | $D_h=4A/P_{wet}=4R_H$ | m |
| Mach number | $Ma=V/a$, $a=\sqrt{kRT}$ | |

**A.2 Mass and Bernoulli**

| Quantity | Formula | Units |
|---|---|---|
| Mass flow | $\dot m=\rho AV=\rho Q$ | kg/s |
| Continuity (incompressible) | $A_1V_1=A_2V_2$; $D_1^2V_1=D_2^2V_2$ | m$^3$/s |
| Continuity (compressible) | $\rho_1A_1V_1=\rho_2A_2V_2$ | kg/s |
| Tank | $A\,dh/dt=Q_{in}-Q_{out}$ | m/s |
| Bernoulli (head) | $p/\gamma+V^2/2g+z=\text{const}$ | m |
| Bernoulli (pressure) | $p+\tfrac12\rho V^2+\rho gz=\text{const}$ | Pa |
| Torricelli | $V=\sqrt{2gh}$; with surface pressure $V=\sqrt{2(gh+p/\rho)}$ | m/s |
| Stagnation pressure | $p_0=p+\tfrac12\rho V^2$ | Pa |
| Pitot speed | $V=\sqrt{2g\,\Delta h}=\sqrt{2\Delta p/\rho}$ | m/s |
| Compressible stagnation | $p_0/p=(1+0.2Ma^2)^{3.5}$ ($k=1.4$) | |

**A.3 Energy equation**

| Quantity | Formula | Units |
|---|---|---|
| General energy equation | $\dfrac{p_1}{\gamma}+\alpha_1\dfrac{V_1^2}{2g}+z_1+h_p=\dfrac{p_2}{\gamma}+\alpha_2\dfrac{V_2^2}{2g}+z_2+h_t+h_L$ | m |
| Pump power | $P_w=\gamma Qh_p$; shaft $=P_w/\eta_p$ | kW |
| Turbine power | $P_w=\gamma Qh_t$; shaft $=\eta_tP_w$ | kW |
| Friction and minor loss | $h_f=f\frac{L}{D}\frac{V^2}{2g}$, $h_m=K\frac{V^2}{2g}$ | m |
| Head from gauges | $h_p=\frac{p_d-p_s}{\gamma}+\frac{V_d^2-V_s^2}{2g}+(z_d-z_s)$ | m |
| Kinetic energy factor | $\alpha=2.0$ (laminar), $\approx1.05$ (turbulent) | |
| EGL, HGL | $\text{EGL}=p/\gamma+V^2/2g+z$; $\text{HGL}=p/\gamma+z$ | m |
| Hydraulic gradient | $S=h_L/L$ | |

**A.4 Momentum and moment of momentum**

| Quantity | Formula | Units |
|---|---|---|
| Linear momentum | $\sum\vec F=\sum\dot m\vec V_{out}-\sum\dot m\vec V_{in}$ | N |
| Normal plate | $F=\rho QV=\rho AV^2$ | N |
| Vane turning through $\theta$ | $F_x=\rho QV(1-\cos\theta)$, $F_y=\rho QV\sin\theta$ | N |
| Inclined plate, frictionless | $F_n=\rho QV\sin\phi$ | N |
| Single moving vane | $F=\rho A(V-u)^2(1-\cos\theta)$, $P=Fu$ | N, W |
| Series of vanes | $F=\rho AV(V-u)(1-\cos\theta)$; $\eta=2x(1-x)(1-\cos\theta)$, $x=u/V$ | N |
| Jet power | $P=\tfrac12\rho QV^2=\tfrac12\rho AV^3$ | W |
| Thrust | $T=\dot m(V_e-V_i)+(p_e-p_a)A_e$ | N |
| Propulsive efficiency | $\eta_p=2V_b/(V_b+V_e)$ | |
| Moment of momentum | $T=\dot m(r_2V_{t2}-r_1V_{t1})$ | N$\cdot$m |
| Sprinkler | $T=\rho Qr(V_r-\omega r)$; $\omega_{free}=V_r/r$ | N$\cdot$m, rad/s |
| Euler head | $h=(U_2V_{t2}-U_1V_{t1})/g$ | m |

**A.5 Constants and conversions:** $g=9.81$ m/s$^2$; $\gamma_w=9.81$ kN/m$^3$; $\rho_w=1000$ kg/m$^3$; 1 hp = 746 W; 1 US gal = 3.785 L; 1 ft$^3$ = 7.48 gal = 28.32 L; 1 m$^3$/s = 15 850 US gpm; 1 bar = 100 kPa.

---

## Appendix B. Board traps

1. **Gauge against absolute pressure.** Use gauge for free jets and open surfaces; mixing the two in one equation gives an error of 101 kPa (10.3 m of water).
2. **Velocity head is $V^2/2g$**, not $V^2/g$ or $V^2/2$; the energy per unit mass form uses $V^2/2$.
3. **Bernoulli with friction.** Where the problem says "neglect friction" use Bernoulli; where it gives a head loss, use the energy equation with $h_L$.
4. **Pump and turbine on opposite sides.** $h_p$ is added on the inlet side; $h_t$ and $h_L$ are subtracted on the outlet side.
5. **Power in a jet** is $\tfrac12\rho AV^3$; the force on a plate is $\rho AV^2$; forgetting the half is the commonest jet-power error.
6. **Moving vane mass flow.** A single moving vane receives $\rho A(V-u)$; a wheel of many vanes receives the whole $\rho AV$.
7. **Force on a bend.** The force on the pipe is the reaction to the force on the fluid; the pressure force at the **outlet** acts against the flow. Gauge pressure is correct only if the atmosphere also acts on the outside.
8. **Torricelli in a siphon.** The drop is measured from the upstream surface to the **outlet**; the summit sets the pressure and has no effect on the speed.
9. **Convective acceleration** exists in steady non-uniform flow; do not set acceleration to zero because the flow is steady.
10. **Hydraulic radius against diameter.** $R_H=D/4$ for a full circular pipe; $D_h=4R_H$ for $Re$ in a non-circular duct.
11. **Reynolds limit.** The reviewer uses $Re\le2000$ for laminar flow; textbooks put the start of transition between 2000 and 2300; the transition zone ends near 4000.[^re-limits]
12. **Reviewer's minor-loss default.** $k=0.5$ when unspecified applies to a sharp entrance only; a submerged exit is 1.0.[^reviewer-k]
13. **Horsepower and units.** 1 hp = 746 W; one US gal = 3.785 L; mixed ft/lb/gal data need a consistent set before $\gamma Qh$ is used.
14. **g = 9.81 against 9.807.** The difference is in the fourth digit; use 9.81 unless the problem says otherwise.
15. **Compressible flow.** The incompressible equations hold only below about Mach 0.3; above that use stagnation-state relations.

---

## Appendix C. Source index

**Hibbeler, *Fluid Mechanics in SI Units*, 2nd edition (2021)** (page numbers were not checked in the cloud thread, chapter citations only)

| Chapter | Content | Section |
|---|---|---|
| Ch. 3 | Fluid kinematics: Lagrangian and Eulerian description, acceleration, streamlines, flow classification | 1 |
| Ch. 4 | Conservation of mass and energy: control volume, continuity, Bernoulli, energy equation, grade lines | 2 to 5 |
| Ch. 5 | Fluid momentum: linear momentum, vanes, jets, propulsion, moment of momentum | 6, 7 |

**Cengel and Cimbala, *Fluid Mechanics: Fundamentals and Applications*** (edition and page numbers not checked)

| Chapter | Content | Section |
|---|---|---|
| Ch. 4 | Fluid kinematics, material derivative, RTT | 1, 2 |
| Ch. 5 | Mass, Bernoulli and energy equations, HGL and EGL | 3 to 5 |
| Ch. 6 | Momentum analysis of flow systems; angular momentum | 6, 7 |

**PIPE Reviewer, Day 5 lesson, Fluid Mechanics (Drive text)**

| Pages | Content | Section |
|---|---|---|
| 2 to 4 | Definitions of fluid, ideal fluid, kinematics and dynamics | 1.5 |
| 32 to 34 | Continuity, volume and mass flow | 3 |
| 35 to 39 | Reynolds number, hydraulic radius | 1.5 |
| 40 to 45 | Bernoulli equation, energy forms | 4 |
| 46 to 47 | Energy equation with pump and with turbine | 5 |
| 48 to 49 | Major and minor head losses | 5 (coefficients in [[Pipe Flow, Losses and Networks]]) |
| 50 | Pipes in series and parallel | not used (see [[Pipe Flow, Losses and Networks]]) |
| 51 to 53 | Converging channel, venturi, hose and jet power | 4.4 (venturi in [[Open Channel Flow and Flow Measurement]]) |
| 54 to 58 | Orifice and hydraulic coefficients | 4.2 (further in [[Open Channel Flow and Flow Measurement]]) |
| 59 to 64 | Mach number, drag force | 1.5 (drag in [[External Flow, Boundary Layers, Drag and Lift]]) |
| 1, 5 to 31, 65 to 68 | Properties, statics, buoyancy | not used (see [[Fluid Properties and Fundamentals]], [[Fluid Statics]]) |

[^reviewer-k]: The reviewer states that for a minor loss "if $k$ is not stated, $k=0.5$". The value 0.5 is the textbook coefficient for a sharp-edged (square) pipe entrance from a reservoir; other fittings have different values (a submerged or reservoir exit is 1.0). The default is a board convention, not a physical law. *(PIPE Reviewer, Day 5 lesson, p. 49)*

[^re-limits]: The reviewer's table lists laminar flow at $Re\le2000$ and turbulent at $Re\ge2000$ with a transition row printed with the same bounds, which cannot be right; textbooks give about 2300 for the end of the laminar range and about 4000 for the start of fully turbulent flow. The course roadmap takes 2300 as the critical Reynolds number. *(PIPE Reviewer, Day 5 lesson, p. 35)*
