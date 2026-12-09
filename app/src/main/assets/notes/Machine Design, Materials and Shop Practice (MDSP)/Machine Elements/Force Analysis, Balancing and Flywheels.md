---
type: reading-pack
area: Machine Design, Materials and Shop Practice
subject: Machine Elements
topic: "Mechanisms & kinematics of machinery"
subtopic:
  - Kinematic fundamentals
concepts:
  - D'Alembert force analysis and slider-crank engine forces
  - Balancing of rotating and reciprocating masses, multi-cylinder engines
  - Flywheels, turning-moment diagram, rim sizing
sources:
  - "Norton, Design of Machinery (force analysis, balancing, engine dynamics; chapter numbers not checked)"
  - "Myszka, Machines and Mechanisms (force analysis and balancing chapters)"
  - "Uicker, Pennock and Shigley, Theory of Machines and Mechanisms (force analysis, flywheels and balancing chapters)"
  - "Khurmi and Gupta, Theory of Machines (dynamic force analysis, balancing of rotating and reciprocating masses, turning moment and flywheel)"
  - "Francis, MDSP Practice Problems 1, No. 34 and 35"
  - "Faires, Solution to Problems on Design of Machine Elements, 4th ed., PDF pp. 43 and 469"
status: unread
board-subject: MD
tags:
  - dynamics-of-machinery
  - balancing
  - flywheel
  - slider-crank
  - engine-forces
semester: 3rd Year - 2nd Semester
needs:
  - "[[Position, Velocity and Acceleration Analysis]]"
  - "[[Rotation & rigid-body dynamics]]"
---

# Force Analysis, Balancing and Flywheels

> [!abstract] Overview
> - **Sections 1 and 2:** static force analysis (two- and three-force members, superposition, virtual work) and D'Alembert's principle (inertia force and torque).
> - **Section 3 and 4:** slider-crank engine forces (piston effort, rod thrust, crank effort, crankpin torque, $n=L/r$) and the shaking force and moment.
> - **Sections 5 to 8:** balancing of rotating masses in one and two planes; reciprocating masses, partial balancing, inline engines with firing order, V-twin.
> - **Sections 9 to 11:** flywheels, the turning-moment diagram, $\Delta E$, $C_s$, $I=\Delta E/(C_s\omega^2)$, rim sizing, rim stress, punch presses (Francis Nos. 34 and 35, Faires Nos. 33 and 479).
> - **Worked examples:** twelve, every number recomputed in Python. **Solving Guide:** eight problem patterns, then Appendix A (formulas), B (traps) and C (sources).

**Sources.** Robert L. Norton, *Design of Machinery*; Robert L. Myszka, *Machines and Mechanisms*; Uicker, Pennock and Shigley, *Theory of Machines and Mechanisms*; Khurmi and Gupta, *Theory of Machines*; each cited by chapter topic, for example *(Norton, force analysis)*. Review items: Engr. Jose R. Francisco, *Machine Design/Shop Practice Trivia*, cited *(Francis, No. n)*. Problem solutions: Faires, *Solution to Problems on Design of Machine Elements*, 4th ed., cited *(Faires, Solutions, PDF p. n)*. Symbols follow [[Position, Velocity and Acceleration Analysis]]: crank $r$, connecting rod $L$, $n=L/r$, crank angle $\theta$ from the **outer dead center** (the head-end dead center), rod angle $\phi$ with $\sin\phi=\sin\theta/n$.

**How to read this pack.** Sections 1 and 2 give the two ideas every force analysis rests on; Section 3 applies them to the engine; Sections 4 to 8 are balancing, the inertia force summed over the machine; Sections 9 to 11 are flywheels, which smooth the torque curve of Section 3. The slider-crank of [[Position, Velocity and Acceleration Analysis]] ($r=60$ mm, $L=240$ mm, $n=4$, $\theta=40^\circ$) runs through Sections 1 to 4.

**Assumed background.** Equilibrium and virtual work ([[Equilibrium of Rigid Bodies]], [[Structural Analysis (Trusses, Frames, and Machines)]], [[Principle of Virtual Work and Stability]]); plane kinetics ([[Dynamics of Rigid Bodies Overview]]); the slider-crank accelerations of [[Position, Velocity and Acceleration Analysis]] Section 11; hoop stress ([[Mechanics of Deformable Bodies Overview]]). Mobility is in [[Mechanisms, Linkages and Mobility]], cams in [[Cams and Followers]], gear forces in [[Gears and Gear Trains]]; the design of the flywheel arms, hub and key and of the crankshaft and rod is in [[Flywheels]] and [[Internal Combustion Engine Parts]].

---

## 1. Static force analysis of mechanisms

> [!info] Static force analysis
> **Static force analysis** finds the pin reactions and the driving torque of a mechanism that is in equilibrium under known external loads, **neglecting the inertia of the moving links**. It is valid when the mechanism moves slowly, or when the loads are so large that $m\mathbf a$ is negligible beside them (presses, jacks, clamps, a slow valve gear).
>
> *(Norton, force analysis; Khurmi and Gupta, static force analysis of mechanisms)*

### 1.1 Free bodies, and the two classes of member

Draw each moving link as a free body with every force acting on it, then write $\sum F_x=0$, $\sum F_y=0$, $\sum M=0$. A planar link gives **three** equations. A pin transmits a force of unknown magnitude and direction (two unknowns); a frictionless slider transmits a force normal to the guide (magnitude and position unknown).

> [!tip] Quick fact
> - **Two-force member:** a link loaded at two points only (pin forces, no load between them, no couple). The forces are **equal, opposite and collinear along the line joining the two pin centers**. The connecting rod of a slow engine and the coupler of most linkages are two-force members.
> - **Three-force member:** a link loaded at three points. In equilibrium the three lines of action are **concurrent** (or all parallel) and the force triangle closes.
> - Start at a **two-force member**: it fixes the direction of one force before any equation is written.

![[8.5-01-two-three-force-members.png|620]]
*Figure 1. Two-force member (left): the pin forces lie along the line through the pins. Three-force member (right): the lines of action meet at one point and the force triangle closes. Source: Norton, force analysis.*

**Counting the unknowns.** A mechanism with $n_m$ moving links and $j_1$ one-degree-of-freedom joints has $3n_m$ equations and $2j_1$ joint-force unknowns, so one more unknown (the driving torque) can be found. Four-bar: $9=8+1$; slider-crank: $9=8+1$. *(Norton, force analysis)*

### 1.2 Superposition

The equations of equilibrium are linear, so with several loads each can be solved alone and the results added. This holds for static loads and for the inertia loads of Section 2. It fails when friction makes a joint force depend on the direction of the total force.

### 1.3 The coupler as a two-force member: a four-bar

For a four-bar whose coupler carries no load, the coupler force $F$ acts along $AB$. The input torque $T_2$ on the crank and the output torque $T_4$ on the rocker are then $F$ times the perpendicular distance from each fixed pivot to the line $AB$:

$$T_2=F\,h_2\qquad T_4=F\,h_4\qquad\frac{T_4}{T_2}=\frac{h_4}{h_2}=\frac{\omega_2}{\omega_4}\qquad(1.1)$$

The last equality is the power balance $T_2\omega_2=T_4\omega_4$ (no friction), so the **mechanical advantage** of the four-bar is the velocity ratio inverted. It becomes infinite at a toggle position where $h_2=0$ ([[Position, Velocity and Acceleration Analysis]], Section 3).

![[8.5-02-fourbar-static-torques.png|560]]
*Figure 2. The four-bar of [[Position, Velocity and Acceleration Analysis]] at $\theta_2=60^\circ$ ($a=40$, $b=90$, $c=70$, $d=100$ mm). The coupler is in tension; $h_2$ and $h_4$ are the moment arms about $O_2$ and $O_4$. Computed from Equation 1.1.*

> [!example] Worked Example 1. Output torque of a four-bar from the coupler force
> The four-bar of [[Position, Velocity and Acceleration Analysis]] ($a=40$, $b=90$, $c=70$, $d=100$ mm), open circuit, $\theta_2=60^\circ$, carries an input torque $T_2=10$ N$\cdot$m. Neglecting inertia and friction, find the coupler force and the output torque. *(Method from Norton, force analysis; dimensions from [[Position, Velocity and Acceleration Analysis]], Worked Example 1.)*
>
> **Basis.** $A=(20.00,\ 34.64)$ mm, $B=(102.79,\ 69.94)$ mm, $\theta_3=23.10^\circ$, $O_4=(100,\ 0)$ mm. The coupler is a two-force member, so $F$ acts along $AB$ with $\hat{\mathbf u}=(0.9199,\ 0.3922)$.
>
> **Step 1, moment arms** $h=|\hat{\mathbf u}\times(P-A)|$.
>
> $h_2=|0.9199(0-34.64)-0.3922(0-20.00)|=24.02$ mm; $h_4=|0.9199(0-34.64)-0.3922(100-20.00)|=63.25$ mm
>
> **Step 2, forces.**
>
> $F=T_2/h_2=10/0.02402=416.3\ \text{N}$
>
> $T_4=F\,h_4=416.3(0.06325)=26.33\ \text{N}\cdot\text{m}$
>
> **Check.** From [[Position, Velocity and Acceleration Analysis]], $\omega_4/\omega_2=0.3798$, so $T_2\omega_2/(T_4\omega_4)=10/(26.33\times0.3798)=1.000$.
>
> > [!success] Answer
> > $F=416.3$ N (tension in the coupler); $T_4=26.33$ N$\cdot$m, in the same sense as $T_2$.

### 1.4 The slider-crank by force balance and by virtual work

Neglect friction and mass. The connecting rod $AB$ is a two-force member carrying $F_q$ along the rod. Resolving at the piston (Section 3, Figure 4) gives $F_q=F_p/\cos\phi$ and a side thrust on the cylinder wall $N=F_p\tan\phi$. At the crankpin the same force $F_q$ has a component $F_t=F_q\sin(\theta+\phi)$ normal to the crank, so

$$T=F_t\,r=F_p\,r\,\frac{\sin(\theta+\phi)}{\cos\phi}\qquad(1.2)$$

**By virtual work** the result is immediate: with no loss, the work of the piston force over a displacement $dx$ equals the work of the crank torque over $d\theta$, so $T\,d\theta=F_p\,|dx|$ and

$$T=F_p\left|\frac{dx}{d\theta}\right|=F_p\,r\left[\sin\theta+\frac{\sin2\theta}{2\sqrt{n^2-\sin^2\theta}}\right]\qquad(1.3)$$

The bracket is the exact piston velocity ratio of [[Position, Velocity and Acceleration Analysis]] (Equation 11.1 divided by $\omega$), and it is identical to $\sin(\theta+\phi)/\cos\phi$. Virtual work needs no free body of the rod, so it is the shortest route when only the torque is wanted. With the approximation $n\gg1$ the bracket becomes $\sin\theta+\sin2\theta/(2n)$.

> [!example] Worked Example 2. Crank torque of the slider-crank by force balance and by virtual work
> $r=60$ mm, $L=240$ mm ($n=4$); a force $F_p=10$ kN acts on the slider toward the crank at $\theta=40^\circ$. Neglecting mass and friction, find the thrusts, the crankpin components and the torque. *(Method from Norton, force analysis, and Khurmi and Gupta, static force analysis; dimensions from [[Position, Velocity and Acceleration Analysis]], Worked Example 12.)*
>
> **Basis.** $\sin\phi=\sin40^\circ/4=0.16070$, $\phi=9.247^\circ$, $\cos\phi=0.98700$, $\theta+\phi=49.247^\circ$.
>
> $F_q=F_p/\cos\phi=10\,000/0.98700=10\,131.7$ N; $N=F_p\tan\phi=1628.1$ N
>
> $F_t=F_q\sin49.247^\circ=7675.1$ N; $F_r=F_q\cos49.247^\circ=6613.9$ N
>
> $T=F_t\,r=7675.1(0.060)=460.5\ \text{N}\cdot\text{m}$
>
> **Virtual work (Equation 1.3).** Lever arm $r[\sin\theta+\sin2\theta/(2\sqrt{n^2-\sin^2\theta})]=60[0.64279+0.98481/7.8964]=46.05$ mm (the $\overline{O_2I_{24}}$ of [[Position, Velocity and Acceleration Analysis]] Worked Example 12), so $T=10\,000(0.04605)=460.5$ N$\cdot$m. With $n\gg1$ the lever arm is $45.95$ mm and $T=459.5$ N$\cdot$m, $0.2\,\%$ low.
>
> > [!success] Answer
> > $F_q=10.13$ kN, $N=1.628$ kN, $F_t=7.675$ kN, $F_r=6.614$ kN, $T=460.5$ N$\cdot$m.

---

## 2. Dynamic force analysis by D'Alembert's principle

> [!info] D'Alembert's principle
> A rigid body in plane motion with acceleration $\mathbf a_G$ of its mass center and angular acceleration $\alpha$ is in **dynamic equilibrium** under its real loads together with an **inertia force** $\mathbf F_I=-m\mathbf a_G$ acting at $G$ and an **inertia torque** $T_I=-I_G\alpha$. Statics then applies, with moments taken about any point.
>
> *(Norton, dynamic force analysis; Khurmi and Gupta, dynamic analysis of reciprocating engines)*

This is Newton's second law written as an equilibrium. The inertia force and torque are **not real forces**; they let the statics of Section 1 solve a dynamics problem.

![[8.5-03-dalembert-inertia-force-torque.png|680]]
*Figure 3. A link with acceleration $\mathbf a_G$ and angular acceleration $\alpha$ (left); the same link with the inertia force and inertia torque added at $G$ (middle); and the single offset force that replaces both (right). Source: Norton, dynamic force analysis.*

**The offset force.** The force $-m\mathbf a_G$ at $G$ together with the torque $-I_G\alpha$ is equivalent to **one force** $-m\mathbf a_G$ whose line of action is displaced from $G$ by

$$h=\frac{I_G\,\alpha}{m\,a_G}\qquad(2.1)$$

to the side that makes its moment about $G$ oppose $\alpha$. The single offset force is the form used in graphical (force-polygon) solutions, because it needs no separate torque.

> [!tip] Quick fact
> - Inertia force opposes the acceleration of $G$; inertia torque opposes $\alpha$. A massless rod has none, so a light connecting rod is a two-force member.
> - Uniform bar: $I_G=ml^2/12$ about the center, $I_O=ml^2/3$ about one end.

> [!example] Worked Example 3. Driving torque and pin reaction of a uniform bar by D'Alembert
> A uniform bar, $l=0.6$ m, $m=4$ kg, pinned at $O$, is **horizontal** at the instant considered with $\omega=8$ rad/s and $\alpha=30$ rad/s$^2$ counterclockwise (vertical plane, $g=9.81$ m/s$^2$). Find the driving torque, the pin reaction and the offset of the inertia force. *(Method from Khurmi and Gupta, dynamic force analysis; numbers chosen for this pack.)*
>
> **Basis.** $I_G=ml^2/12=0.12$ kg$\cdot$m$^2$; $I_O=ml^2/3=0.48$ kg$\cdot$m$^2$; $G$ is $0.3$ m from $O$.
>
> $F_{I,n}=m\omega^2(l/2)=4(64)(0.3)=76.8$ N outward; $F_{I,t}=m\alpha(l/2)=36.0$ N downward; $T_I=I_G\alpha=3.6$ N$\cdot$m clockwise
>
> $T=I_O\alpha+mg(l/2)=0.48(30)+39.24(0.3)=14.40+11.77=26.17$ N$\cdot$m
>
> $R_x=76.8$ N (toward $O$); $R_y=mg+m\alpha(l/2)=39.24+36.0=75.24$ N upward; $R=107.5$ N
>
> Offset (Equation 2.1): $h=I_G\alpha/(m\,a_{G,t})=3.6/36.0=0.100$ m $=l/6$, two thirds of the length from $O$ (the center of percussion).
>
> **Check.** Moments about $G$: $T-R_y(0.3)=26.17-22.57=3.60=I_G\alpha$.
>
> > [!success] Answer
> > $T=26.17$ N$\cdot$m; $R_x=76.8$ N, $R_y=75.24$ N ($R=107.5$ N); offset $0.1$ m from $G$.

---

## 3. Forces in the slider-crank engine

The reciprocating engine is the machine the board asks about. The loads are the **gas force** $F_g=pA$ and the **inertia forces** of the moving parts; the rod and crank are then solved as in Section 1.

### 3.1 Piston effort and its parts

> [!info] Piston effort
> The **piston effort** $F_p$ is the net force along the line of stroke that the piston delivers to the connecting rod: the gas force on the piston **less** the inertia force of the reciprocating parts, both taken positive toward the crank.
>
> Formula: $F_p=F_g-F_I=pA-m_R\,r\omega^2\left(\cos\theta+\dfrac{\cos2\theta}{n}\right)$ , with $m_R$ the reciprocating mass.
>
> *(Norton, engine dynamics; Khurmi and Gupta, force on the piston, crankpin and crank effort)*

By D'Alembert and [[Position, Velocity and Acceleration Analysis]] Equation 11.5, the inertia force of the piston is $F_I=m_Rr\omega^2(\cos\theta+\cos2\theta/n)$, positive away from the crank. Near the outer dead center it takes part of the gas push ($F_p<F_g$); near the inner dead center the sign reverses and it adds to the push.

**The reciprocating mass.** $m_R$ is the piston, rings, pin and the share of the connecting rod that moves with the piston. A rod of mass $m_c$ with its mass center $G$ at distance $l_A$ from the crankpin $A$ and $l_B=L-l_A$ from the piston pin $B$ is replaced by two point masses at $A$ and $B$:

$$m_B=m_c\frac{l_A}{L}\qquad m_A=m_c\frac{l_B}{L}\qquad(3.1)$$

These conditions preserve the total mass and the mass center, which is enough for the force on the frame; the rod's inertia is preserved only if $l_Al_B=k_G^2$, so the inertia couple is slightly wrong. A common shortcut puts one third of the rod mass at the piston and two thirds at the crankpin. *(Norton, engine dynamics; Khurmi and Gupta, equivalent dynamical system)*

### 3.2 Rod thrust, side thrust, crank effort and torque

![[8.5-04-slider-crank-engine-forces.png|760]]
*Figure 4. Forces on the slider-crank at $\theta=40^\circ$, $n=4$ with the piston travelling toward the crank: the piston effort $F_p$, the rod force $F_q$, the side thrust $N$ (right: the force triangle on the piston) and the tangential and radial components $F_t$, $F_r$ at the crankpin. Source: Norton, engine dynamics.*

With the rod as a two-force member, the effort on the piston resolves into the rod thrust and the side thrust:

$$F_q=\frac{F_p}{\cos\phi}\qquad N=F_p\tan\phi\qquad(3.2)$$

At the crankpin the rod thrust resolves along and across the crank:

$$F_t=F_q\sin(\theta+\phi)\qquad F_r=F_q\cos(\theta+\phi)\qquad(3.3)$$

> [!info] Crank effort and crankpin torque
> The **crank effort** is the tangential force $F_t$ at the crankpin that turns the crank. The **crankpin torque** (turning moment, **crank effort times crank radius**) is
>
> $T=F_t\,r=F_p\,r\,\dfrac{\sin(\theta+\phi)}{\cos\phi}\approx F_p\,r\left(\sin\theta+\dfrac{\sin2\theta}{2n}\right)$ .
>
> The radial component $F_r$ loads the crankpin and main bearings but does no work on the crank.
>
> *(Khurmi and Gupta, turning moment on the crankshaft)*

Combining Equations 3.2 and 3.3 with the approximation $\sin\phi=\sin\theta/n$ gives the board-form expression of the **piston-effort factor** of [[Position, Velocity and Acceleration Analysis]] Section 11: the torque depends on the crank angle through $\sin\theta+\sin2\theta/(2n)$ and the inertia force through $\cos\theta+\cos2\theta/n$. For $n=4$ the two factors are:

| $\theta$ (deg) | $\cos\theta+\cos2\theta/n$ | $\sin\theta+\sin2\theta/(2n)$, approx. | exact | $\tan\phi$ |
|---|---|---|---|---|
| 0 | 1.2500 | 0.0000 | 0.0000 | 0.0000 |
| 30 | 0.9910 | 0.6083 | 0.6091 | 0.1260 |
| 60 | 0.3750 | 0.9743 | 0.9769 | 0.2218 |
| 90 | -0.2500 | 1.0000 | 1.0000 | 0.2582 |
| 120 | -0.6250 | 0.7578 | 0.7551 | 0.2218 |
| 150 | -0.7410 | 0.3917 | 0.3909 | 0.1260 |
| 180 | -0.7500 | 0.0000 | 0.0000 | 0.0000 |

*Slider-crank factors for $n=L/r=4$, computed from [[Position, Velocity and Acceleration Analysis]] Equations 11.1 and 11.5. Multiply the first column by $m_Rr\omega^2$ for $F_I$ and the second or third by $F_p\,r$ for $T$.*

> [!tip] Quick fact
> - The inertia force is largest at the outer dead center, $m_Rr\omega^2(1+1/n)$, and $m_Rr\omega^2(1-1/n)$ the other way at the inner; it varies as $\omega^2$.
> - **Crank torque is zero at both dead centers**, so a single cylinder needs a flywheel to carry the crank through.
> - $T=F_p\times$(piston velocity)$/\omega$ exactly, the virtual-work result of Section 1.4.

### 3.3 The torque curve of a single cylinder

Over a four-stroke cycle ($720^\circ$) the crankpin torque is large and positive on the power stroke and small or negative on exhaust, intake and compression. Its mean is $T_{\text{mean}}=P/\omega$; the departures from the mean are what the flywheel of Sections 9 to 11 absorbs.

![[8.5-05-engine-force-and-torque-curves.png|700]]
*Figure 5. Gas force, reversed inertia force, piston effort and crankpin torque against crank angle for the single-cylinder four-stroke of Worked Example 4 (1500 rpm, $r=60$ mm, $n=4$, $m_R=1.2$ kg). The gas pressure curve is an illustrative model (polytropic expansion $pV^{1.3}$ from 7 MPa, compression $pV^{1.35}$), not measured data; the mean torque of this curve is 56.5 N$\cdot$m and the peak is 864 N$\cdot$m.*

> [!example] Worked Example 4. Engine forces at $\theta=40^\circ$
> Bore $D=100$ mm, $r=60$ mm, $L=240$ mm, $1500$ rpm, $m_R=1.2$ kg; at $\theta=40^\circ$ on the power stroke the gas pressure is $2.5$ MPa. Find the inertia force, piston effort, rod thrust, side thrust, crank effort, radial force and torque. *(Method from Norton, engine dynamics, and Khurmi and Gupta, force on the piston, crankpin and crank effort; data chosen for this pack.)*
>
> **Basis.** $n=4$; $\omega=2\pi(1500)/60=157.08$ rad/s; $r\omega^2=0.060(157.08)^2=1480.4$ m/s$^2$. Rod angle from Worked Example 2: $\phi=9.247^\circ$, $\cos\phi=0.98700$, $\theta+\phi=49.247^\circ$. Rod mass and friction are neglected.
>
> **Step 1, gas force.** $A=\frac\pi4(0.100)^2=7.854\times10^{-3}$ m$^2$; $F_g=pA=2.5\times10^6(7.854\times10^{-3})=19\,635$ N.
>
> **Step 2, inertia force** ([[Position, Velocity and Acceleration Analysis]], Equation 11.5). $\cos40^\circ+\cos80^\circ/4=0.76604+0.04341=0.80946$
>
> $F_I=1.2(1480.4)(0.80946)=1438.0$ N (exact acceleration: $1446.0$ N)
>
> **Step 3, piston effort and thrusts.**
>
> $F_p=F_g-F_I=19\,635-1438.0=18\,197$ N; $F_q=18\,197/0.98700=18\,437$ N; $N=18\,197(0.16281)=2963$ N
>
> **Step 4, crankpin components and torque.**
>
> $F_t=18\,437(0.75753)=13\,966$ N; $F_r=18\,437(0.65279)=12\,035$ N; $T=F_t\,r=13\,966(0.060)=838.0$ N$\cdot$m
>
> **Check.** With the exact inertia force, $F_p=18\,189$ N and $T=837.6$ N$\cdot$m, equal to $F_p(v/\omega)=18\,189(0.046051)$; the approximation is $0.05\,\%$ high. Power at this instant: $T\omega=131.6$ kW.
>
> > > [!success] Answer
> > $F_I=1438$ N, $F_p=18.20$ kN, $F_q=18.44$ kN, $N=2.963$ kN, $F_t=13.97$ kN, $F_r=12.04$ kN, $T=838$ N$\cdot$m.

---
## 4. Shaking force and shaking moment

> [!info] Shaking force and shaking moment
> The **shaking force** is the resultant force that the moving parts of a machine exert on the frame (the bearings and mountings); the **shaking moment** is the resultant moment of those forces about a chosen point of the frame. Both are the reactions to the **inertia loads** and the working loads of all the moving links.
>
> *(Norton, balancing and shaking forces; Khurmi and Gupta, balancing of reciprocating masses)*

The forces between the moving parts are internal and cancel pairwise, so for the slider-crank engine:

1. **The gas force is internal.** It acts on the piston and, equal and opposite, on the cylinder head, which belongs to the frame. It does not shake the engine.
2. **The shaking force is the sum of the inertia forces**, $\mathbf F_s=-\sum m_i\mathbf a_{G,i}$: for a single cylinder, the reciprocating force $m_Rr\omega^2(\cos\theta+\cos2\theta/n)$ along the stroke plus the rotating force $m_{\text{rot}}r\omega^2$ of constant magnitude along the crank.
3. **The shaking moment** is the moment of those inertia forces plus the **reaction to the crankpin torque** of Section 3, which fluctuates once per cycle even in a force-balanced engine.

> [!tip] Quick fact
> - **Rotating masses** give a force of constant magnitude that a counter-mass on the crank balances completely.
> - **Reciprocating masses** give a force of fixed direction and varying magnitude, balanced completely only by another reciprocating mass; a rotating counter-mass only trades it for a perpendicular force (Section 7.2).
> - For the engine of Worked Example 4 with $m_R=1.2$ kg, $r\omega^2=1480.4$ m/s$^2$: primary amplitude $m_Rr\omega^2=1776.5$ N, secondary $444.1$ N, and at the outer dead center $1776.5\times1.25=2220.7$ N.

---

## 5. Balancing of rotating masses in one plane

> [!info] Static balance
> A rotor is **statically balanced** when the resultant of the centrifugal forces of its masses is zero, so that it **stays at rest in any angular position** on frictionless knife-edges. The condition is $\sum m\,r\,\boldsymbol\omega^2=0$, or since $\omega$ is common:
>
> $\sum m_i\mathbf r_i=0$ , the vector sum of the products $m r$ about the axis.
>
> A disc with all its masses in **one plane** needs only static balance.
>
> *(Norton, balancing of rotating masses; Khurmi and Gupta, balancing of several masses rotating in the same plane)*

A mass $m$ at radius $r$ on a shaft turning at $\omega$ gives a centrifugal force $mr\omega^2$ outward, a vector that turns with the shaft. A **balancing mass** $m_b$ at radius $r_b$ in the same plane cancels the resultant of the others:

$$m_br_b\,\hat{\mathbf u}_b=-\sum m_i r_i\,\hat{\mathbf u}_i\qquad(5.1)$$

Only the product $mr$ matters. **By components:** $H=\sum mr\cos\theta$, $V=\sum mr\sin\theta$, resultant $\sqrt{H^2+V^2}$ at $\operatorname{atan2}(V,H)$, balancing mass at **$180^\circ$ from it**. **By polygon:** the $m_ir_i$ vectors head to tail; the closing vector reversed is $m_br_b$ (Figure 6).

![[8.5-06-single-plane-balancing.png|660]]
*Figure 6. End view of three masses in one plane (left) and the vector polygon of their $mr$ products (right); the balancing mass closes the polygon. Data of Worked Example 5. Source: Khurmi and Gupta, balancing of rotating masses in the same plane.*

> [!example] Worked Example 5. Balancing three masses in one plane
> Three masses lie in one transverse plane of a shaft: $m_1=4$ kg at $r_1=0.15$ m, angle $0^\circ$; $m_2=3$ kg at $r_2=0.20$ m, angle $70^\circ$; $m_3=2.5$ kg at $r_3=0.12$ m, angle $150^\circ$ (angles counterclockwise from mass 1). A balancing mass is to be placed in the same plane at $r_b=0.10$ m. Find its mass and angle, and the unbalanced force at $600$ rpm if no balancing mass is fitted. *(Method from Khurmi and Gupta, balancing of several masses in the same plane; numbers chosen for this pack.)*
>
> **Step 1, products $mr$ (kg$\cdot$m).**
>
> $m_1r_1=4(0.15)=0.600$; $m_2r_2=3(0.20)=0.600$; $m_3r_3=2.5(0.12)=0.300$
>
> **Step 2, components.**
>
> $H=0.600\cos0^\circ+0.600\cos70^\circ+0.300\cos150^\circ=0.600+0.2052-0.2598=0.5454$ kg$\cdot$m
>
> $V=0.600\sin0^\circ+0.600\sin70^\circ+0.300\sin150^\circ=0+0.5638+0.1500=0.7138$ kg$\cdot$m
>
> **Step 3, resultant and balancing mass.**
>
> $mr_{\text{res}}=\sqrt{0.5454^2+0.7138^2}=0.8983\ \text{kg}\cdot\text{m}$ at $\operatorname{atan2}(0.7138,\,0.5454)=52.62^\circ$
>
> $m_b=\dfrac{0.8983}{0.10}=8.983\ \text{kg}$ at $52.62^\circ+180^\circ=232.62^\circ$
>
> **Step 4, unbalanced force without it.** $\omega=2\pi(600)/60=62.83$ rad/s.
>
> $F=mr_{\text{res}}\,\omega^2=0.8983(62.83)^2=3546\ \text{N}$
>
> > [!success] Answer
> > $m_b=8.98$ kg at $232.6^\circ$ (opposite the resultant at $52.6^\circ$); unbalanced force without it $3.55$ kN at $600$ rpm.

### 5.1 Static and dynamic balance

Masses in **different planes** can have zero resultant force and still form a **couple**: the rotor rests in any position on knife-edges yet rocks on its bearings at speed. A long rotor (crankshaft, armature) needs the **dynamic** balance of Section 6; a thin disc (pulley, flywheel) needs only static balance.

### 5.2 Field balancing with a trial weight

Machines are balanced **in place** from vibration readings. In the influence-coefficient method the vibration vector $\mathbf A_0$ (amplitude and phase) is read; a **trial weight** $W_t$ at a marked position gives $\mathbf A_1$. Then

$$\boldsymbol\alpha=\frac{\mathbf A_1-\mathbf A_0}{W_t}\qquad\mathbf W_c=-\frac{\mathbf A_0}{\boldsymbol\alpha}\qquad(5.2)$$

$\mathbf W_c$ is a complex number whose modulus is the correction mass and whose phase is its angle from the trial position. With $\mathbf A_0=4.0\angle20^\circ$, $\mathbf A_1=6.0\angle80^\circ$ and $W_t=50$ g, $\boldsymbol\alpha=0.1058\angle120.9^\circ$ per g and $\mathbf W_c=37.8$ g at $79.1^\circ$. With amplitudes only (no phase), four runs and a circle construction are used. *(Khurmi and Gupta, balancing of rotating masses; Norton, balancing)*

---

## 6. Balancing of rotating masses in several planes

> [!info] Dynamic balance
> A rotor is **dynamically balanced** when both the resultant force $\sum m\mathbf r\omega^2$ and the resultant **couple** $\sum m\mathbf r\omega^2\,x$ about any point of the axis are zero. For $m$ at radius $r$ in a plane at axial position $x$, the two conditions are
>
> $\sum m_i\mathbf r_i=0$ and $\sum m_i\mathbf r_i\,x_i=0$ .
>
> Two correction masses in **two chosen planes** are enough to satisfy both.
>
> *(Norton, balancing of rotating masses; Khurmi and Gupta, balancing of several masses rotating in different planes)*

Each mass is replaced by a force in a reference plane plus a couple. Choose two **balancing planes** $L$ and $R$ and take moments about $L$ so that the correction in $L$ drops out: (1) tabulate $m$, $r$, $mr$, angle and the axial distance $x$ from $L$ (negative to the left); (2) the **couple equation** gives $m_Rr_R=-\sum mrx/(x_R-x_L)$ as a vector; (3) the **force equation** gives $m_Lr_L=-\sum mr-m_Rr_R$; (4) check by moments about $R$. The couple polygon uses $mrx$, not $mr$.

![[8.5-07-two-plane-balancing.png|760]]
*Figure 7. Two-plane balance of four masses A to D: side view with the balancing planes L and R (left), the couple polygon of $mr\,x$ about plane L (middle), and the force polygon closed by the two corrections (right). Data of Worked Example 6. Source: Khurmi and Gupta, balancing of several masses in different planes.*

> [!example] Worked Example 6. Dynamic balance of four masses in four planes
> A shaft carries four masses $A$ to $D$ in planes $0.20$, $0.40$, $0.60$ and $0.75$ m from the left balancing plane $L$. The right balancing plane $R$ is $0.90$ m from $L$. Both correction masses are to be fitted at radius $0.08$ m. Masses: $A=8$ kg at $r=0.10$ m, $0^\circ$; $B=6$ kg at $0.12$ m, $60^\circ$; $C=10$ kg at $0.09$ m, $135^\circ$; $D=5$ kg at $0.15$ m, $270^\circ$ (angles counterclockwise from $A$). Find the correction in each plane. *(Method from Khurmi and Gupta, balancing of several masses in different planes; data chosen for this pack.)*
>
> **Step 1, table.**
>
> | Mass | $m$ (kg) | $r$ (m) | $mr$ (kg$\cdot$m) | angle | $x$ (m) | $mrx$ (kg$\cdot$m$^2$) |
> |---|---|---|---|---|---|---|
> | A | 8 | 0.10 | 0.800 | $0^\circ$ | 0.20 | 0.160 |
> | B | 6 | 0.12 | 0.720 | $60^\circ$ | 0.40 | 0.288 |
> | C | 10 | 0.09 | 0.900 | $135^\circ$ | 0.60 | 0.540 |
> | D | 5 | 0.15 | 0.750 | $270^\circ$ | 0.75 | 0.5625 |
>
> **Step 2, couple components about $L$** (each $mrx$ at its own angle).
>
> $\sum mrx\cos\theta=0.1600+0.1440-0.3818+0=-0.0778$
>
> $\sum mrx\sin\theta=0+0.2494+0.3818-0.5625=0.0687$
>
> **Step 3, correction in plane $R$.** The vector $m_Rr_R=-\sum mrx/0.90$ has components $(+0.0865,\ -0.0764)$.
>
> $m_Rr_R=\sqrt{0.0865^2+0.0764^2}=0.1154\ \text{kg}\cdot\text{m}$ at $318.5^\circ$, so $m_R=0.1154/0.08=1.442$ kg
>
> **Step 4, force closure and correction in plane $L$.** $\sum mr$ has components $\sum mr\cos\theta=0.8000+0.3600-0.6364+0=0.5236$ and $\sum mr\sin\theta=0+0.6235+0.6364-0.7500=0.5099$. The correction $m_Lr_L=-\sum mr-m_Rr_R$ has components $(-0.6101,\ -0.4335)$.
>
> $m_Lr_L=\sqrt{0.6101^2+0.4335^2}=0.7484\ \text{kg}\cdot\text{m}$ at $215.4^\circ$, so $m_L=0.7484/0.08=9.356$ kg
>
> **Check.** The force sum and the couple sum about plane $R$, with both corrections, are $(0.0000,\ 0.0000)$.
>
> > [!success] Answer
> > Plane $L$: $9.36$ kg at $215.4^\circ$; plane $R$: $1.44$ kg at $318.5^\circ$ (both at $r=0.08$ m).

---

## 7. Balancing of reciprocating masses

### 7.1 Primary and secondary forces

The inertia force of the reciprocating mass of a single cylinder (Section 3) is, along the line of stroke,

$$F_I=m_Rr\omega^2\cos\theta+\frac{m_Rr\omega^2}{n}\cos2\theta\qquad(7.1)$$

The first term is the **primary force** (once per crank turn), the second the **secondary force** (twice per turn, smaller by $1/n$; a quarter for $n=4$). Together they are the force of Figure 8 (left).

### 7.2 Partial balancing and its cost

A **rotating** counter-mass $m_b$ at radius $r_b$ opposite the crank balances the rotating force and, with $m_br_b=c\,m_Rr$, a fraction $c$ of the primary reciprocating force, because its component **along the stroke** is $m_br_b\omega^2\cos\theta$. Its component **perpendicular to the stroke**, $c\,m_Rr\omega^2\sin\theta$, is not cancelled by anything, so a new unbalanced force appears across the engine. The residual primary forces are

$$F_{\parallel}=(1-c)\,m_Rr\omega^2\cos\theta\qquad F_{\perp}=c\,m_Rr\omega^2\sin\theta\qquad(7.2)$$

The two components describe an ellipse (a circle for $c=1/2$, Figure 8, right). Partial balancing **moves the unbalance** from the stroke direction (where it shakes the engine along the cylinder) to the perpendicular direction (where it lifts and drops a locomotive or loads a mounting). The largest resultant falls only to the larger of $c$ and $1-c$ times $m_Rr\omega^2$, and the secondary force is untouched. The usual choice is $c=1/2$ to $2/3$.

![[8.5-08-primary-secondary-and-partial-balance.png|700]]
*Figure 8. Left: primary, secondary and total reciprocating inertia force for $n=4$ in units of $m_Rr\omega^2$. Right: locus of the residual primary force with a rotating counter-mass balancing the fraction $c$; $c=0$ is the unbalanced force along the stroke, $c=1$ puts all of it perpendicular. Computed from Equations 7.1 and 7.2.*

> [!example] Worked Example 7. Partial balancing of a single cylinder
> $m_R=2$ kg, $r=0.08$ m, $n=4$, $1200$ rpm, counter-mass balancing $c=2/3$ of the reciprocating mass. *(Method from Khurmi and Gupta, partial balancing; data chosen for this pack.)* $\omega=125.66$ rad/s, $m_Rr\omega^2=2(0.08)(125.66)^2=2526.6$ N.
>
> $F_{\parallel,\max}=(1-c)(2526.6)=842.2\ \text{N}$; $F_{\perp,\max}=c(2526.6)=1684.4\ \text{N}$; secondary $2526.6/4=631.7$ N, unchanged.
>
> The resultant $\sqrt{F_\parallel^2+F_\perp^2}$ runs from $842.2$ N to $1684.4$ N (a numerical scan agrees), so the worst force on the frame is $1684.4$ N against $2526.6$ N with no counter-mass.
>
> > [!success] Answer
> > Along the stroke $842.2$ N; across it $1684.4$ N; secondary $631.7$ N, not reduced.

---

## 8. Multi-cylinder engines

For several cylinders on one crankshaft the inertia forces add as **vectors**. Write the crank angle of cylinder $k$ as $\theta+\alpha_k$ and its axial position as $z_k$. All cylinders are taken with the same $m_R$, $r$, $n$. The conditions for complete balance of the **reciprocating** forces are the vanishing of four sums:

$$\sum e^{j\alpha_k}=0\quad\sum z_ke^{j\alpha_k}=0\quad\sum e^{2j\alpha_k}=0\quad\sum z_ke^{2j\alpha_k}=0\qquad(8.1)$$

The first two are the **primary force and couple**, the last two the **secondary force and couple** (the secondary terms carry a further factor $1/n$ in the force). The magnitude of each unbalanced quantity is $m_Rr\omega^2$ (primary) or $m_Rr\omega^2/n$ (secondary) times the modulus of the corresponding sum, multiplied by $z$ for a couple. The rotating masses are balanced separately by counterweights; a **symmetrical** crankshaft balances them for free.

![[8.5-09-multicylinder-crank-arrangements.png|780]]
*Figure 9. Crank end views and side views of the two-, three-, four- and six-cylinder inline engines treated in this section, with the firing order used with the geometry. Crank angles are measured in the direction of rotation. Source: Norton, balancing of engines; Khurmi and Gupta, balancing of inline engines.*

### 8.1 Results for the usual inline engines

| Engine (crank angles, deg) | Primary force | Primary couple | Secondary force | Secondary couple |
|---|---|---|---|---|
| Single cylinder | $m_Rr\omega^2$ | none | $m_Rr\omega^2/n$ | none |
| 2-cyl., cranks $0,180$ | $0$ | $m_Rr\omega^2\,a$ | $2m_Rr\omega^2/n$ | $0$ (about the mid-plane) |
| 2-cyl., cranks $0,0$ | $2m_Rr\omega^2$ | $m_Rr\omega^2a$ | $2m_Rr\omega^2/n$ | $m_Rr\omega^2 a/n$ |
| 3-cyl., $120^\circ$ apart | $0$ | $\sqrt3\,m_Rr\omega^2\,a$ | $0$ | $\sqrt3\,m_Rr\omega^2a/n$ |
| 4-cyl., $0,180,180,0$ | $0$ | $0$ | $4m_Rr\omega^2/n$ | $0$ (about the mid-plane) |
| 6-cyl., $0,240,120,120,240,0$ | $0$ | $0$ | $0$ | $0$ |

*$a$ is the cylinder spacing. Couples of a system with a net force depend on the reference plane; the entries with a net force are quoted about the mid-plane of the engine. Computed from Equation 8.1.*

> [!tip] Quick fact
> - **Four-cylinder inline:** primary balanced, **secondary force unbalanced** ($4m_Rr\omega^2/n$, twice crank speed), cancelled by two counter-rotating shafts at twice engine speed (Lanchester).
> - **Six-cylinder inline:** complete primary and secondary balance of forces and couples.
> - **Three-cylinder:** forces balanced, an unbalanced rocking couple remains. **Two-cylinder, $180^\circ$ cranks:** a primary couple remains and the secondary forces add.

### 8.2 Firing order

The **firing order** is the sequence in which the cylinders fire, numbered from the front. In a four-stroke engine each cylinder fires once in $720^\circ$, so with $N_c$ cylinders **even** firing needs an interval of $720^\circ/N_c$: $180^\circ$ for four, $120^\circ$ for six, $240^\circ$ for three. The crank arrangements of the table above allow that spacing if the firing order is chosen to match.

| Cylinders | Crank phases (deg) | Interval | Usual firing order |
|---|---|---|---|
| 3 | $0,240,120$ | $240^\circ$ | 1-3-2 |
| 4 | $0,180,180,0$ | $180^\circ$ | 1-3-4-2 (or 1-2-4-3) |
| 6 | $0,240,120,120,240,0$ | $120^\circ$ | 1-5-3-6-2-4 |

*Firing orders for the inline engines of Figure 9. The phase of each cylinder is its crank angle ahead of cylinder 1 in the direction of rotation, listed in the order of the cylinders along the crankshaft; the order of the dead-center passes then follows from the phases.*

The firing order 1-3-4-2 fires at crank positions $0,180,360,540^\circ$, alternating between an outer and an inner pair; 1-5-3-6-2-4 fires at $0,120,240,360,480,600^\circ$.

### 8.3 The 90 degree V-twin and radial engines

Two cylinders on a **single crank pin** with axes at $90^\circ$ (the common V-twin): each primary force $m_Rr\omega^2\cos(\theta\mp45^\circ)$ acts along its own axis, and the vector sum has **constant magnitude $m_Rr\omega^2$ and turns with the crank**, so one rotating counterweight equal to the reciprocating mass of **one** cylinder balances it completely. The secondary resultant acts along the bisector of the V with amplitude $\sqrt2\,m_Rr\omega^2/n$. Firing intervals for a four-stroke: $270^\circ$ and $450^\circ$.

![[8.5-10-v-twin-shaking-force.png|680]]
*Figure 10. Left: 90 degree V-twin with both rods on one crank pin. Right: resultant of the primary forces (a circle of radius $m_Rr\omega^2$, turning with the crank, so a rotating counterweight balances it) and of the secondary forces (a line of amplitude $\sqrt2m_Rr\omega^2/n$, $n=4$, along the bisector). Computed from the cylinder force components.*

A **radial engine** of $k$ cylinders equally spaced on one crank pin has a primary resultant of constant magnitude $(k/2)m_Rr\omega^2$ turning with the crank (counterweight $(k/2)m_R$); the secondary resultant vanishes for $k=5,7,9$ and remains for three (verified numerically).

---
## 9. Flywheels: energy, the turning-moment diagram and the coefficient of fluctuation

> [!info] Flywheel
> A **flywheel** is a rotating mass that **stores kinetic energy** when the torque supplied exceeds the torque demanded and **returns it** when the demand exceeds the supply, so that the shaft speed varies only within a chosen band. It does not change the energy per cycle; it only smooths the **speed** within the cycle. A flywheel is not a governor: a governor changes the energy supply to hold the **mean** speed.
>
> *(Norton, flywheel design; Khurmi and Gupta, turning moment diagrams and flywheel; Uicker, Pennock and Shigley, flywheels)*

### 9.1 Kinetic energy of a flywheel

A flywheel of moment of inertia $I$ turning at $\omega$ stores $E=\tfrac12I\omega^2$. For a rim of mean radius $R$ and mass $m$, with the thickness small against $R$, **$I=mR^2$**; for a solid disc $I=\tfrac12mR^2$; for a body of radius of gyration $k$, $I=mk^2$. The energy given up as the speed falls from $\omega_1$ to $\omega_2$ is

$$\Delta E=\tfrac12I(\omega_1^2-\omega_2^2)\qquad(9.1)$$

If two flywheels are joined by a clutch, **angular momentum** is conserved but energy is not: $I_1\omega_1+I_2\omega_2=(I_1+I_2)\omega_f$. The missing kinetic energy is heat in the clutch. A flywheel accelerated by a torque $T$ obeys $T=I\alpha$.

> [!example] Worked Example 8. Energy between two speeds and a clutch connection
> (a) A rim-type flywheel of $600$ kg and mean radius $0.50$ m slows from $240$ to $228$ rpm. Find the energy it gives up and its coefficient of fluctuation of speed. (b) A flywheel of $300$ kg with radius of gyration $0.80$ m turns at $600$ rpm and is clutched to a second flywheel of $900$ kg, $k=0.40$ m, at rest. Find the common speed and the energy lost. *(Method from Khurmi and Gupta, flywheel and kinetic energy; data chosen for this pack.)*
>
> **(a) Step 1.** $I=mR^2=600(0.50)^2=150$ kg$\cdot$m$^2$; $\omega_1=2\pi(240)/60=25.133$ rad/s; $\omega_2=2\pi(228)/60=23.876$ rad/s.
>
> **Step 2.**
>
> $\Delta E=\tfrac12(150)(25.133^2-23.876^2)=75(631.65-570.07)=4619\ \text{J}$
>
> $C_s=\dfrac{\omega_1-\omega_2}{\omega_{\text{mean}}}=\dfrac{240-228}{234}=0.0513$
>
> **(b) Step 1.** $I_1=300(0.80)^2=192$ kg$\cdot$m$^2$, $I_2=900(0.40)^2=144$ kg$\cdot$m$^2$, $\omega_1=62.832$ rad/s.
>
> **Step 2.**
>
> $\omega_f=\dfrac{I_1\omega_1}{I_1+I_2}=\dfrac{192(62.832)}{336}=35.904\ \text{rad/s}=342.9\ \text{rpm}$
>
> $E_{\text{lost}}=\tfrac12I_1\omega_1^2-\tfrac12(I_1+I_2)\omega_f^2=378\,993-216\,567=162\,425\ \text{J}$
>
> **Check.** In (a) the identity $\Delta E=I\omega_{\text{mean}}^2C_s=150(24.504)^2(0.05128)=4619$ J holds exactly (Section 9.3). In (b) the energy lost is $I_2/(I_1+I_2)=0.4286$ of the initial energy, $378\,993\times0.4286=162\,425$ J.
>
> > [!success] Answer
> > (a) $4.62$ kJ, $C_s=0.0513$; (b) $342.9$ rpm, $162.4$ kJ lost.

### 9.2 The turning-moment diagram

The **turning-moment (crank-effort) diagram** plots the torque $T$ of the crankshaft against the crank angle over one cycle (Figure 5, lower panel, for the engine of Section 3). Over a complete cycle the work done is $\int T\,d\theta$; the **mean torque** is that work divided by the cycle angle:

$$T_{\text{mean}}=\frac{W_{\text{cycle}}}{\theta_{\text{cycle}}}=\frac{P}{\omega}\qquad\theta_{\text{cycle}}=\begin{cases}2\pi&\text{two-stroke}\\4\pi&\text{four-stroke}\end{cases}\qquad(9.2)$$

with $P$ the power. With a constant load torque $T_{\text{mean}}$ the shaft **accelerates** where $T>T_{\text{mean}}$ and **decelerates** where $T<T_{\text{mean}}$; the energy gained or lost is the **area between the torque curve and the mean line**, and the running energy of the flywheel is the cumulative sum of those areas.

> [!info] Maximum fluctuation of energy
> The **maximum fluctuation of energy** $\Delta E$ is the difference between the greatest and least running energy of the flywheel during one cycle:
>
> $\Delta E=E_{\max}-E_{\min}$ , read from the **cumulative sum of the areas above and below the mean torque line**, **not** the largest single area.
>
> The **coefficient of fluctuation of energy** is $C_E=\Delta E/W_{\text{cycle}}$.
>
> *(Khurmi and Gupta, turning moment diagram and fluctuation of energy)*

To find $\Delta E$: give each area its signed value (positive above the mean line), start at $E_0$, add the areas in order, and take the largest and smallest running totals. The areas sum to zero over a cycle. On a diagram drawn on millimetres the area scale is (torque per mm)$\times$(radians per mm).

![[8.5-11-turning-moment-areas.png|680]]
*Figure 11. A turning-moment diagram as areas above and below the mean line (top) and the running energy of the flywheel (bottom); the largest minus the smallest running energy is $\Delta E$. Data of Worked Example 9. Source: Khurmi and Gupta, turning moment diagram.*

![[8.5-12-cumulative-energy-single-cylinder.png|640]]
*Figure 12. Running energy of the flywheel for the single-cylinder torque curve of Figure 5: $\Delta E=868$ J for that illustrative curve (mean torque $56.5$ N$\cdot$m).*

> [!example] Worked Example 9. Flywheel from the areas of a turning-moment diagram
> The areas between the torque curve and the mean line of an engine, taken in order over one cycle, are $+120$, $-290$, $+350$, $-210$, $+420$ and $-390$ J. The mean speed is $300$ rpm and the speed must stay within $\pm1\,\%$ of the mean. Find $\Delta E$, the moment of inertia, and the mass of a rim of mean radius $0.60$ m. The rim is to be sized with $b=2t$ for cast iron $\rho=7200$ kg/m$^3$. *(Method from Khurmi and Gupta, flywheel; data chosen for this pack.)*
>
> **Step 1, running energy** (start at $E_0=0$).
>
> | After area | $+120$ | $-290$ | $+350$ | $-210$ | $+420$ | $-390$ |
> |---|---|---|---|---|---|---|
> | $E-E_0$ (J) | 120 | $-170$ | 180 | $-30$ | 390 | 0 |
>
> The areas sum to zero, so the diagram closes. $E_{\max}-E_0=+390$ J and $E_{\min}-E_0=-170$ J.
>
> $\Delta E=390-(-170)=560\ \text{J}$ (this is **not** the $420$ J largest area)
>
> **Step 2, coefficient and speed.** $\pm1\,\%$ of the mean means the **total** fluctuation is $2\,\%$, so $C_s=0.02$. $\omega=2\pi(300)/60=31.416$ rad/s.
>
> **Step 3, moment of inertia.**
>
> $I=\dfrac{\Delta E}{C_s\,\omega^2}=\dfrac{560\ \text{J}}{0.02(31.416\ \text{rad/s})^2}=\dfrac{560}{19.739}=28.37\ \text{kg}\cdot\text{m}^2$
>
> **Step 4, rim mass and section.** Neglect the hub and arms, so $I=mR^2$.
>
> $m=\dfrac{I}{R^2}=\dfrac{28.37}{0.60^2}=78.81\ \text{kg}$
>
> $A=\dfrac{m}{\rho\,\pi D}=\dfrac{78.81}{7200\,\pi(1.20)}=2.903\times10^{-3}\ \text{m}^2=2903\ \text{mm}^2$
>
> $b=2t$: $2t^2=2903\ \text{mm}^2$, so $t=38.1$ mm and $b=76.2$ mm
>
> **Check.** Speed limits $\omega_{\max}=31.416(1.01)=31.730$ rad/s ($303$ rpm) and $\omega_{\min}=31.102$ rad/s ($297$ rpm). Then $\tfrac12I(\omega_{\max}^2-\omega_{\min}^2)=14.185(1006.8-967.3)=560$ J. Rim speed $v=\pi(1.20)(300)/60=18.85$ m/s, so the hoop stress is $\rho v^2=2.56$ MPa (Section 10.3).
>
> > [!success] Answer
> > $\Delta E=560$ J; $I=28.37$ kg$\cdot$m$^2$; rim $78.8$ kg, $38.1\times76.2$ mm.

### 9.3 The coefficient of fluctuation of speed and the design equation

> [!info] Coefficient of fluctuation of speed
> The **coefficient of fluctuation of speed** is the ratio of the total speed variation in a cycle to the mean speed:
>
> $C_s=\dfrac{\omega_{\max}-\omega_{\min}}{\omega_{\text{mean}}}=\dfrac{2(\omega_{\max}-\omega_{\min})}{\omega_{\max}+\omega_{\min}}$ , with $\omega_{\text{mean}}=\tfrac12(\omega_{\max}+\omega_{\min})$ (taken arithmetically).
>
> Its reciprocal, $1/C_s$, is the **coefficient of steadiness**. The speeds may be in rpm or rad/s. "$\pm2\,\%$ of the mean" means $C_s=0.04$.
>
> *(Khurmi and Gupta, coefficient of fluctuation of speed)*

Between the speed extremes the flywheel gains $\Delta E$, so from Equation 9.1

$$\Delta E=\tfrac12I(\omega_{\max}^2-\omega_{\min}^2)=\tfrac12I(\omega_{\max}+\omega_{\min})(\omega_{\max}-\omega_{\min})=I\,\omega_{\text{mean}}^2\,C_s$$

$$\boxed{I=\frac{\Delta E}{C_s\,\omega_{\text{mean}}^2}}\qquad(9.3)$$

For a rim ($I=mR^2$, $v=R\omega$) this is $\Delta E=m\,v^2\,C_s$, Khurmi and Gupta's form. **Permissible $C_s$:** $0.002$ to $0.003$ for electrical machinery, about $0.02$ for gear drives, $0.03$ for machine tools, larger for presses and crushers. Punching, shearing and power presses: $0.10$ to $0.15$ in Khurmi and Gupta, $0.05$ to $0.10$ in several review sources, $0.05$ in Francis No. 34[^cs-range]. *(Khurmi and Gupta, permissible fluctuation of speed, as reproduced in [[Flywheels]])*

> [!tip] Quick fact
> - $I=\Delta E/(C_s\omega^2)$ with the **mean** $\omega$ in rad/s; a smaller $C_s$ needs a heavier flywheel, in inverse proportion.
> - $\Delta E$ is **not** the work per cycle; $C_E=\Delta E/W_{\text{cycle}}$ is a separate ratio.
> - A flywheel on a faster shaft needs $I$ in inverse proportion to $\omega^2$; use the flywheel's **own** speed, not the crank speed.

---

## 10. Rim sizing, the hub and arms share, and rim stress

### 10.1 From $I$ to the rim dimensions

The inertia of a well-proportioned flywheel is mostly in the rim, at the mean radius $R$. The rim mass follows from $I$ as

$$m_{\text{rim}}=\frac{f\,I}{R^2}=\rho\,(b\,t)\,\pi D\qquad(10.1)$$

where $f$ is the **fraction of the inertia carried by the rim** ($f=0.95$ if the hub and arms provide $5\,\%$, $f=1$ if they are neglected), $D=2R$, $b$ the width and $t$ the radial thickness. In English units the rim **weight** is $W=\gamma\,\pi D\,b\,t$ with $\gamma=0.26$ lb/in.$^3$ for cast iron.

![[8.5-13-flywheel-rim-and-speed-fluctuation.png|700]]
*Figure 13. Flywheel side view and rim section with the dimensions of Equation 10.1, and the speed within a cycle between $\omega_{\max}$ and $\omega_{\min}$ (schematic).*

Review problems give the hub and arms share in different ways: **Francis No. 34** takes them as $10\,\%$ of the **rim weight** (Worked Example 10), Khurmi and Gupta as a percentage of the **inertia**. Read which quantity carries the share[^hub-share].

### 10.2 Francis Nos. 34 and 35, re-solved

> [!example] Worked Example 10. Rim weight and thickness of a flywheel (Francis Nos. 34 and 35)
> A flywheel has a mean diameter of $4$ ft and is required to handle $2250$ ft-lb of kinetic energy. The width is $8$ in., the mean speed $300$ rpm and the coefficient of fluctuation $0.05$. (No. 34) Find the weight of the rim, assuming the arms and hub are equivalent to $10\,\%$ of the total rim weight; cast iron $0.26$ lb/in.$^3$. (No. 35) Find the thickness of the rim. *(Francis, Nos. 34 and 35; keys: 334 lb and 1.065 in.)*
>
> **Basis.** "Required to handle" $2250$ ft-lb is the **maximum fluctuation of energy** $\Delta E$. $g=32.2$ ft/s$^2$.
>
> **Step 1, inertia.** $\omega=2\pi(300)/60=31.416$ rad/s.
>
> $I=\dfrac{\Delta E}{C_s\,\omega^2}=\dfrac{2250}{0.05(31.416)^2}=45.59\ \text{slug}\cdot\text{ft}^2$
>
> **Step 2, weight at the mean radius.** $R=D/2=2$ ft, and $I=(W/g)R^2$.
>
> $W=\dfrac{I\,g}{R^2}=\dfrac{45.59(32.2)}{2^2}=367.0\ \text{lb}$
>
> **Step 3, rim weight.** This weight is the whole wheel; the rim is $1/1.1$ of it.
>
> $W_{\text{rim}}=\dfrac{367.0}{1.10}=333.7\ \text{lb}$
>
> **Step 4, thickness (No. 35).** In inches, $D=48$ in., $b=8$ in.
>
> $t=\dfrac{W_{\text{rim}}}{\gamma\,\pi D\,b}=\dfrac{333.7}{0.26\,\pi(48)(8)}=\dfrac{333.7}{313.7}=1.064\ \text{in.}$
>
> **Check.** With the printed $334$ lb the thickness is $1.065$ in., the printed key. The rim speed is $v=\pi(4)(300)/60=62.83$ ft/s, so the hoop stress $\gamma v^2/g=0.26(62.83\times12)^2/386.4=383$ psi, a very light stress for cast iron.
>
> > [!success] Answer
> > $W_{\text{rim}}=334$ lb (key a); $t=1.064$ in., printed $1.065$ in. (key b, from the rounded $334$ lb).

### 10.3 Stress in the rim

Cutting the thin rim across a diameter, the hoop tension balances the centrifugal pull of the half-ring:

$$\sigma=\rho\,v^2=\rho\,R^2\omega^2\qquad(10.2)$$

($\rho$ in kg/m$^3$, $v$ in m/s, $\sigma$ in Pa; English $\sigma=\gamma v^2/g$ with $v$ in in./s, $g=386.4$ in./s$^2$.) The stress **depends only on the rim speed**, so an allowable stress fixes $v_{\max}=\sqrt{\sigma_{\text{all}}/\rho}$ and the diameter $D=60v/(\pi N)$. The centrifugal force of a ring of weight $W$ is $F=W\omega^2R/g$. Bending between the arms, shrinkage stress, arms, hub and key are in [[Flywheels]].

> [!tip] Quick fact
> - **Rim hoop stress $\sigma=\rho v^2$.** For cast iron ($\rho\approx7200$ kg/m$^3$) it is $6.5$ MPa at $30$ m/s and $26$ MPa at $60$ m/s. The allowable value is set low (the worked examples of Khurmi and Gupta use $6$ MPa) because bending between arms and shrinkage stress add to it.
> - Rim stress is the **same for any section** of rim at the same speed: a heavier rim does not raise it.
> - **Doubling the speed quadruples the stress.** Bursting is a rim-speed failure.
> - A stronger material (steel) allows a higher rim speed for the same stress ratio.

> [!example] Worked Example 11. Maximum rim speed of a cast-iron flywheel
> Mean rim diameter $1.2$ m, $\rho=7200$ kg/m$^3$, allowable hoop stress $6$ MPa. Find the stress at $600$ rpm and the greatest speed. *(Method from Khurmi and Gupta, stresses in the rim; data chosen for this pack.)*
>
> $v=\pi(1.2)(600)/60=37.70$ m/s; $\sigma=\rho v^2=7200(37.70)^2=10.23$ MPa, above $6$ MPa
>
> $v_{\max}=\sqrt{6\times10^6/7200}=28.87$ m/s; $N_{\max}=60(28.87)/(\pi\cdot1.2)=459.4$ rpm (check: $7200(28.87)^2=6.00$ MPa)
>
> > [!success] Answer
> > $10.23$ MPa at $600$ rpm, too high; limit $28.87$ m/s, $459$ rpm.

---

## 11. Punch presses and shears

A punch press takes its energy in a short part of the stroke while the motor supplies power steadily over the cycle; the flywheel supplies the difference. With $d$ the hole diameter, $t$ the plate thickness and $\tau_u$ the ultimate shear strength: the maximum force is $F_{\max}=\tau_u\pi d\,t$; the force falls to zero as the punch breaks through, so the work per hole is taken as $E=\tfrac12F_{\max}\,t$ (**half** the maximum force times the thickness; $E=Ft$ if the force is stated constant); the flywheel supplies $\Delta E=E-P_mt_c$ (with the motor idle during the cut, $\Delta E=E$); and $I=\Delta E/(C_s\omega^2)$ at the flywheel's own speed.

> [!example] Worked Example 12. Punch-press flywheel and its speed drop (Faires Nos. 33 and 479)
> **(a)** Faires No. 33 *(Solutions, PDF p. 43)*: a punch press shears a $15/16$ in. hole in a $\tfrac12$ in. plate of AISI C1020 as rolled, $s_{us}=49$ ksi. Find the punching force, the energy per hole, and the moment of inertia and weight of a flywheel on a shaft at $250$ rpm that supplies all the energy with $C_s=0.10$ and a radius of gyration of $18$ in.
>
> **(b)** Faires No. 479 *(Solutions, PDF p. 469)*: the punch-press shaft turns at $250$ rpm and carries a $1500$ lb flywheel with a radius of gyration of $18$ in. During punching the flywheel supplies $25$ hp in addition to the $25$ hp from the belt. Find the speed fall if the punching lasts $0.5$ s.[^faires-479]
>
> **Basis.** English units, $g=386.4$ in./s$^2$; $1$ hp $=550$ ft-lb/s $=6600$ in.-lb/s; $\omega=2\pi(250)/60=26.18$ rad/s.
>
> **(a) Step 1, punching force** (Faires No. 33, PDF p. 43).
>
> $F=s_{us}\,\pi\,d\,t=49\,\pi\left(\tfrac{15}{16}\right)\left(\tfrac12\right)=72.16\ \text{kips}$ (Faires prints $72.2$ kips)
>
> **Step 2, energy per hole.**
>
> $E=\tfrac12F\,t=\tfrac12(72.16)(0.5)=18.04\ \text{in.-kips}=18\,040\ \text{in.-lb}=1503\ \text{ft-lb}$
>
> **Step 3, flywheel.** Take $\Delta E=E$ and $C_s=0.10$.
>
> $I=\dfrac{\Delta E}{C_s\,\omega^2}=\dfrac{18\,040}{0.10(26.18)^2}=263.2\ \text{in.-lb-s}^2$
>
> $W=\dfrac{I\,g}{k^2}=\dfrac{263.2(386.4)}{18^2}=313.9\ \text{lb}$
>
> **(b) Step 1, flywheel inertia.**
>
> $I=\dfrac{W\,k^2}{g}=\dfrac{1500(18)^2}{386.4}=1257.8\ \text{in.-lb-s}^2$
>
> **Step 2, energy drawn from the flywheel** ($25$ hp for $0.5$ s).
>
> $\Delta E=25(6600)(0.5)=82\,500\ \text{in.-lb}$
>
> **Step 3, speed fall.**
>
> $C_s=\dfrac{\Delta E}{I\,\omega^2}=\dfrac{82\,500}{1257.8(26.18)^2}=0.0957$
>
> $\omega_{\max}=26.18(1+0.0478)=27.43$ rad/s; $\omega_{\min}=26.18(1-0.0478)=24.93$ rad/s, that is $262.0$ and $238.0$ rpm
>
> **Check.** The wheel holds $\tfrac12(1257.8)(26.18)^2=431\,030$ in.-lb at $250$ rpm, so the punch takes $19\,\%$. Belt torque $63\,000(25)/250=6300$ in.-lb, as Faires uses (PDF p. 469).
>
> > [!success] Answer
> > (a) $F=72.2$ kips, $E=18.04$ in.-kips ($1503$ ft-lb), $I=263.2$ in.-lb-s$^2$, $W\approx314$ lb. (b) $C_s=0.0957$, speed between $262$ and $238$ rpm for a $0.5$ s punch.

---

## 12. Self-checks

> [!question]- 1. At the outer dead center a gas force acts on the piston. Does the piston's inertia raise or lower the force the rod receives? What happens at the inner dead center on the power stroke?
> > [!success]- Answer
> > Lower at the outer dead center: $F_p=F_g-m_Rr\omega^2(1+1/n)$. At the inner dead center the inertia force is $-m_Rr\omega^2(1-1/n)$, toward the crank, so $F_p$ is raised. The effect grows as $\omega^2$.

> [!question]- 2. Why is the gas force absent from the shaking force, and why does a force-balanced engine still shake?
> > [!success]- Answer
> > The gas force acts equally on piston and head, so it is internal. The shaking **moment** still contains the reaction to the fluctuating crankshaft torque, and a multi-cylinder engine may keep a rocking couple (the three-cylinder, the two-cylinder).

> [!question]- 3. A rotor with two equal masses on opposite sides of the shaft in different planes rests in every position on knife-edges. Is it balanced?
> > [!success]- Answer
> > Statically yes, dynamically no: the equal and opposite centrifugal forces are axially separated and form a couple. Two correction planes are needed (Section 6).

> [!question]- 4. A rotating counter-mass balances the whole primary force of a single cylinder. What is the net effect?
> > [!success]- Answer
> > The force along the stroke vanishes but $m_Rr\omega^2\sin\theta$ appears across it. The shaking force changes direction at the same amplitude, and the secondary force is untouched.

> [!question]- 5. In a turning-moment diagram the largest area above the mean is $420$ J. Is $\Delta E=420$ J?
> > [!success]- Answer
> > No. $\Delta E$ is the largest minus the smallest **running total** of the signed areas (Worked Example 9: $560$ J, not $420$ J).

---

## Board-Exam Solving Guide (Under 3 Minutes)

Recurring types: flywheel size from $\Delta E$ and $C_s$ (Francis Nos. 34 and 35, punching and shearing), energy between two speeds, $C_s$ from speeds, speed-up torque, clutching two flywheels, piston force and crank torque, rim stress, balancing. SI and English units are mixed. Every number was recomputed in Python.

### Pattern 1. Flywheel inertia, rim weight and thickness

**Spot it.** "Mean diameter ... handle $x$ ft-lb ... coefficient of fluctuation ... weight of the rim ... thickness".

**3-Minute Steps.**
1. $\omega=2\pi N/60$ at the **mean** speed; "required to handle" is $\Delta E$.
2. $I=\Delta E/(C_s\omega^2)$; $W=Ig/R^2$ ($R=D/2$; English $g=32.2$ ft/s$^2$, $I$ in slug-ft$^2$).
3. Hub and arms "$x\,\%$ of the rim weight": rim $=W/(1+x)$ (Francis). "$x\,\%$ of the inertia": rim $=(1-x)I/R^2$.
4. $t=W_{\text{rim}}/(\gamma\pi D\,b)$ with $D$, $b$ in **inches**, $\gamma=0.26$ lb/in.$^3$.

**Traps & conventions.** The key rounds the rim weight first ($334$ lb gives $1.065$ in., not $1.064$ in.). Feet in $W=Ig/R^2$, inches in the thickness.

**Sanity check.** Francis No. 34: $367.0/1.1=333.7$ lb; rim stress only $383$ psi.

### Pattern 2. Energy between two speeds, and $C_s$

**Spot it.** "Slows from $N_1$ to $N_2$ rpm; energy released", "gives up $x$ ft-lb ... coefficient of fluctuation".

**3-Minute Steps.**
1. Both speeds to rad/s; $I=mR^2$ (ring) or $mk^2$; a disc is $\tfrac12mR^2$.
2. $\Delta E=\tfrac12I(\omega_1^2-\omega_2^2)=I\omega_{\text{mean}}^2C_s$.
3. $C_s=2(N_1-N_2)/(N_1+N_2)$.

**Traps & conventions.** $C_s$ divides by the **mean** speed: $2(300-280)/580=0.0690$, not $20/300$.

**Sanity check.** A $600$ kg, $0.5$ m ring from $240$ to $228$ rpm gives $4.62$ kJ.

### Pattern 3. Speed-up torque and clutching

**Spot it.** "Torque to reach $N$ rpm in $t$ s", "turns before it stops", "clutched to a second flywheel at rest".

**3-Minute Steps.**
1. $I=mk^2$; $\alpha=\omega/t$; $T=I\alpha$; turns $=\tfrac12\alpha t^2/2\pi$.
2. Clutch: $\omega_f=I_1\omega_1/(I_1+I_2)$; energy lost $=\tfrac12I_1\omega_1^2\,I_2/(I_1+I_2)$.

**Traps & conventions.** Torque is in N$\cdot$m, not N. A clutch connection conserves angular momentum, not energy.

**Sanity check.** Equal inertias halve the speed and lose half the energy.

### Pattern 4. Punching or shearing press

**Spot it.** "Punch $d$ holes in plate $t$ thick ... $\tau_u$ ... $N$ strokes per minute ... flywheel weight".

**3-Minute Steps.**
1. $F=\tau_u\pi d\,t$; work per hole $E=\tfrac12Ft$.
2. $\Delta E=E$ (motor assumed idle during the cut) or $E-P_mt_c$.
3. $I=\Delta E/(C_s\omega^2)$ at the **flywheel's own speed**; $m=I/R^2$.

**Traps & conventions.** The force is **ultimate shear**, not tensile. A stated constant force gives $E=Ft$. $C_s$ for presses is $0.05$ to $0.15$ depending on the source (Appendix B).

**Sanity check.** A $20$ mm hole in $16$ mm steel at $\tau_u=300$ MPa takes $2413$ J.

### Pattern 5. Piston effort and crank torque

**Spot it.** "Bore ... pressure ... reciprocating mass ... rpm ... crank angle ... force on the rod, thrust on the wall, turning moment".

**3-Minute Steps.**
1. $F_g=p\pi D^2/4$ (m, Pa); $n=L/r$; $\sin\phi=\sin\theta/n$.
2. $F_I=m_Rr\omega^2(\cos\theta+\cos2\theta/n)$; $F_p=F_g-F_I$.
3. $F_q=F_p/\cos\phi$; $N=F_p\tan\phi$; $T=F_q\sin(\theta+\phi)\,r$.

**Traps & conventions.** $r$ is **half the stroke**; $\theta$ is from the outer dead center (from the inner one the inertia term reverses). $\omega$ in rad/s.

**Sanity check.** $T\le1.0\,F_p r$ for $n\ge4$; at $40^\circ$, $n=4$ the lever arm is $0.767r$.

### Pattern 6. Rim stress and speed

**Spot it.** "Rim stress", "maximum speed for an allowable stress", "centrifugal force of the rim".

**3-Minute Steps.**
1. $v=\pi DN/60$; $\sigma=\rho v^2$ (SI) or $\gamma v^2/g$ (English, $v$ in in./s, $g=386.4$).
2. Limit: $v_{\max}=\sqrt{\sigma_{\text{all}}/\rho}$, $N=60v/(\pi D)$.
3. Ring centrifugal force $F=W\omega^2R/g$ ($14\,712$ lb for $30$ lb at $1$ ft, $1200$ rpm).

**Traps & conventions.** Use the **mean** radius. A tabulated "factor $C$" gives slightly different forces than $W\omega^2R/g$. The rim section does not enter.

**Sanity check.** Cast iron at $30$ m/s: $6.5$ MPa.

### Pattern 7. Balancing masses

**Spot it.** "Masses in the same plane / in different planes ... balancing mass at radius ... planes $L$ and $R$".

**3-Minute Steps.**
1. Table $m$, $r$, $mr$, angle (and $x$, $mrx$ for several planes).
2. One plane: $H=\sum mr\cos\theta$, $V=\sum mr\sin\theta$; $m_b=\sqrt{H^2+V^2}/r_b$ at $180^\circ$ from the resultant.
3. Two planes: $m_Rr_R=-\sum mrx/(x_R-x_L)$ (vector), then $m_Lr_L=-\sum mr-m_Rr_R$.

**Traps & conventions.** The balancing mass is **opposite** the resultant. The couple polygon uses $mrx$. A mass left of $L$ has negative $x$.

**Sanity check.** The polygons close; the force and the couple about $R$ both vanish.

### Pattern 8. Engine unbalance and firing

**Spot it.** "Which engine is completely balanced", "unbalanced force of a four-cylinder", "firing order", "partial balance".

**3-Minute Steps.**
1. Six-cylinder inline: all zero. Four-cylinder inline: secondary force $4m_Rr\omega^2/n$. Three-cylinder: primary couple $\sqrt3\,m_Rr\omega^2a$.
2. Four-stroke firing interval $=720^\circ/N_c$.
3. Partial balance $c$: $F_\parallel=(1-c)m_Rr\omega^2$, $F_\perp=c\,m_Rr\omega^2$.

**Traps & conventions.** Secondary is at **twice** the crank speed with the factor $1/n$. A rotating mass cannot balance a reciprocating force.

**Sanity check.** For $n=4$ each cylinder's secondary is $25\,\%$ of its primary.

---

## Appendix A. Formula sheet

| Relation | Meaning |
|---|---|
| $T_4/T_2=h_4/h_2=\omega_2/\omega_4$ | four-bar torque ratio |
| $T=F_p\,r\sin(\theta+\phi)/\cos\phi=F_p\,|dx/d\theta|$ | crank torque from piston force |
| $\mathbf F_I=-m\mathbf a_G$, $T_I=-I_G\alpha$, $h=I_G\alpha/(ma_G)$ | D'Alembert |
| $F_I=m_Rr\omega^2(\cos\theta+\cos2\theta/n)$, $F_p=F_g-F_I$ | inertia force, piston effort |
| $F_q=F_p/\cos\phi$, $N=F_p\tan\phi$, $F_t=F_q\sin(\theta+\phi)$, $T=F_tr$ | thrusts and torque |
| $m_B=m_cl_A/L$, $m_A=m_cl_B/L$ | two-mass rod |
| $\sum m\mathbf r=0$; $\sum m\mathbf r=0$ and $\sum m\mathbf rx=0$ | static; dynamic balance |
| $m_Rr_R=-\sum mrx/(x_R-x_L)$ | two-plane correction |
| $F_{\text{prim}}=m_Rr\omega^2\cos\theta$, $F_{\text{sec}}=(m_Rr\omega^2/n)\cos2\theta$ | reciprocating forces |
| $F_\parallel=(1-c)m_Rr\omega^2\cos\theta$, $F_\perp=c\,m_Rr\omega^2\sin\theta$ | partial balance |
| $E=\tfrac12I\omega^2$; $I=mR^2$, $\tfrac12mR^2$, $mk^2$ | energy; inertia |
| $C_s=(\omega_{\max}-\omega_{\min})/\omega_{\text{mean}}$; $\Delta E=I\omega^2C_s=mv^2C_s$ | speed coefficient; fluctuation |
| $I=\Delta E/(C_s\omega^2)$; $T_{\text{mean}}=P/\omega=W_{\text{cycle}}/\theta_{\text{cycle}}$ | flywheel; mean torque |
| $m_{\text{rim}}=fI/R^2=\rho\,bt\,\pi D$; $\sigma=\rho v^2$ | rim mass; hoop stress |
| $E=\tfrac12(\tau_u\pi dt)\,t$; $\omega_f=I_1\omega_1/(I_1+I_2)$ | punching; clutching |

---

## Appendix B. Board traps

1. **Static balance is not dynamic balance.** Masses in several planes can sum to zero force and still form a couple.
2. **The balancing mass is opposite the resultant**; the couple polygon uses $mrx$.
3. **A rotating counter-mass cannot cancel a reciprocating force**; it redirects part of it and leaves the secondary.
4. **Primary at crank speed, secondary at twice crank speed**, smaller by $1/n$.
5. **Gas force is internal**; only inertia shakes the engine.
6. **Origin of the crank angle.** From the outer dead center the inertia term is $\cos\theta+\cos2\theta/n$; from the inner it reads $-(\cos\theta-\cos2\theta/n)$.
7. **$\Delta E$ is a difference of running totals**, not the largest area and not the work per cycle.
8. **$C_s$ uses the mean speed.** "$\pm2\,\%$" is $C_s=0.04$.
9. **Hub and arms share.** Francis: $10\,\%$ of the **rim weight** (rim $=W/1.1$); Khurmi: a share of the **inertia**; one review source: about $30\,\%$ of the weight. See footnote [^hub-share].
10. **$C_s$ for presses.** $0.05$ to $0.1$ in several review sources, $0.10$ to $0.15$ in Khurmi and Gupta [^cs-range].
11. **Work per hole is $\tfrac12F_{\max}t$** unless the force is stated constant.
12. **Torque is in N$\cdot$m**, not N; a clutch connection conserves momentum, not energy.
13. **Flywheel $I$ depends on the flywheel's own shaft speed**; $\sigma=\rho v^2$ ignores the rim section.

---

## Appendix C. Source index

| Source | Cited as | Used in |
|---|---|---|
| Norton, *Design of Machinery*, force analysis, balancing, engine dynamics, flywheel design | *(Norton, force analysis)*, *(Norton, engine dynamics)*, *(Norton, balancing of rotating masses)* | Sections 1 to 11 |
| Myszka, *Machines and Mechanisms*, force analysis and balancing | background | Sections 1, 2, 5 to 8 |
| Uicker, Pennock and Shigley, *Theory of Machines and Mechanisms*, force analysis and flywheels | *(Uicker, Pennock and Shigley, flywheels)* | Section 9 |
| Khurmi and Gupta, *Theory of Machines*, dynamic force analysis, balancing, turning moment and flywheel | *(Khurmi and Gupta, ...)* | Sections 2 to 11 |
| Francis, *MDSP Practice Problems 1* (no page numbers) | *(Francis, Nos. 34 and 35)* | Section 10.2 |
| Faires, *Solution to Problems on Design of Machine Elements*, 4th ed. | *(Faires, Solutions, PDF p. 43)*, *(... PDF p. 469)* | Section 11 |
| [[Flywheels]] Flywheels (Khurmi Ch. 22) | link | Sections 9.3 and 10.3 |

The working set has no page-level text of the four textbooks. Citations are by chapter topic; **page and chapter numbers were not checked in the cloud**. The Faires numbers are the PDF page markers of the text layer. Data are chosen for this pack except where a published problem is named. The gas-pressure curve behind Figures 5 and 12 is illustrative, not measured.

[^cs-range]: Khurmi and Gupta's table of permissible $C_s$ (reproduced in [[Flywheels]]) lists $0.10$ to $0.15$ for punching, shearing and power presses. Francis No. 34 uses $0.05$, and several review sources quote $0.05$ to $0.1$. A tighter band needs a heavier flywheel, so these are design choices more than a physical disagreement; use the value the problem gives. *(Khurmi and Gupta, permissible fluctuation of speed; Francis, No. 34)*

[^hub-share]: Francis No. 34 reads "the arms and hub equivalent to 10% of the total rim weight". The key of $334$ lb is reproduced only by taking $W=Ig/R^2$ as the **total** weight and the rim as $W/1.1$: $367.0/1.1=333.7$ lb. The rim alone supplying the inertia gives $367.0$ lb, and adding $10\,\%$ to that gives $403.7$ lb; neither is among the choices. The thickness key $1.065$ in. follows from the rounded $334$ lb; $333.7$ lb gives $1.064$ in. *(Francis, Nos. 34 and 35)*

[^faires-479]: Faires No. 479 gives no duration for the punching stroke. The $0.5$ s here is an assumption of this pack, used only to show the size of the speed fall; Faires uses the problem for the shaft design (power doubled to $50$ hp at gear A, belt force $573$ lb). *(Faires, Solutions, PDF p. 469)*
