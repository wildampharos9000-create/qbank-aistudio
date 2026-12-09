---
type: reading-pack
area: "Power and Industrial Plant Engineering"
subject: Fluid Mechanics
topic: "Fluid flow & energy equations"
subtopic:
  - Drag, lift & compressible flow
concepts:
  - Navier-Stokes equations, physical meaning of each term
  - Couette flow and Poiseuille flow (plates and pipe) as exact solutions
  - Stream function, velocity potential, irrotational flow
  - Uniform flow, source, vortex, doublet, flow past a cylinder
  - Prandtl boundary layer, Blasius solution
  - Displacement thickness, momentum thickness, shape factor
  - Laminar and turbulent boundary layer on a flat plate
  - Flow separation, adverse pressure gradient
  - Friction drag and pressure drag, drag coefficient
  - Cylinders and spheres, drag crisis, vortex shedding
  - Stokes law and terminal velocity
  - Lift coefficient, airfoils, stall, induced drag
  - Magnus effect and circulation
  - Wind load on structures
sources:
  - "Hibbeler, Fluid Mechanics in SI Units, 2nd ed. (2021), Ch. 6 differential fluid flow; Ch. 9 viscous flow over exterior surfaces (chapter and section only)"
  - "Cengel and Cimbala, Fluid Mechanics: Fundamentals and Applications, Ch. 9 differential analysis; Ch. 10 approximate solutions and boundary layers; Ch. 11 flow over bodies, drag and lift (chapter and section only)"
  - "PIPE Reviewer, Day 5 lesson, Fluid Mechanics (drag force, Examples 20 and 21)"
status: unread
board-subject: PIPE
tags:
  - boundary-layer
  - drag
  - lift
  - terminal-velocity
  - wind-load
semester: 3rd Year - 1st Semester
needs:
  - "[[Fluid Kinematics, Bernoulli, Energy and Momentum]]"
  - "[[Dimensional Analysis and Similitude]]"
---

# External Flow, Boundary Layers, Drag and Lift

> [!abstract] Overview
> - **Section 1:** the Navier-Stokes equations read term by term, and the two exact solutions the board draws on: Couette flow between a moving and a fixed plate, and Poiseuille flow in a channel and a pipe.
> - **Section 2:** stream function and velocity potential, what each one gives, and potential flow past a cylinder (zero drag, the pressure pattern that real flow departs from).
> - **Section 3:** Prandtl's boundary layer, the Blasius laminar solution, displacement and momentum thickness, the momentum-integral method and the turbulent boundary layer.
> - **Section 4:** drag as friction plus pressure, the drag coefficient and the flat plate (laminar, turbulent and mixed).
> - **Section 5:** separation and bluff bodies, cylinders and spheres, the drag crisis, vortex shedding and streamlining.
> - **Section 6:** Stokes law and terminal velocity, with and without a drag-coefficient chart.
> - **Section 7:** lift, airfoils, stall, finite-wing drag and the Magnus effect.
> - **Section 8:** wind load on structures as the board states it.
> - **Worked examples:** sixteen, every number recomputed in Python; Section 9 holds the self-checks.

**Sources.** Textbook theory follows the standard presentations in Hibbeler, *Fluid Mechanics in SI Units* (Ch. 6 and Ch. 9) and Cengel and Cimbala, *Fluid Mechanics: Fundamentals and Applications* (Ch. 9 to 11), cited by chapter and section only. Board conventions follow the PIPE Reviewer Day 5 lesson, cited *(PIPE Reviewer, Day 5 lesson)*. Typical coefficients (drag of common shapes, lift-curve slopes, stall angles) are standard textbook values and are marked as typical where a problem normally supplies the number.

**How to read this pack.** Sections 1 and 2 are theory that the board tests mainly in words; the numerical content is the shear stress of a moving plate and the pressure drop of a laminar pipe. Sections 3 and 4 give the flat-plate formulas, with the one decision that matters, laminar or turbulent, made by the Reynolds number. Sections 5 to 8 carry most of the arithmetic: **drag force = $C_D\,\tfrac12\rho V^2A$**, terminal velocity, lift and wind load. Every external-flow problem reduces to three questions: which area, which velocity (relative to the fluid), and which $C_D$ for this Reynolds number. The Solving Guide near the end sets these out.

**Assumed background.** Viscosity, shear stress and Newton's law of viscosity ([[Fluid Properties and Fundamentals]]); Bernoulli's equation and the momentum equation ([[Fluid Kinematics, Bernoulli, Energy and Momentum]]); the Reynolds number and the idea of similarity ([[Dimensional Analysis and Similitude]]); laminar and turbulent flow in pipes ([[Pipe Flow, Losses and Networks]]). The whole-course summary is [[Fluid Statics, Flow and Pipe Losses]]; the physics-level treatment is [[Fluid Mechanics (Physics Level)]].

**Property basis.** $g=9.81$ m/s$^2$ and water at 1000 kg/m$^3$ unless a problem says otherwise. Air near 20 deg C is taken as $\rho=1.2$ kg/m$^3$, $\mu=1.8\times10^{-5}$ Pa$\cdot$s, $\nu=1.5\times10^{-5}$ m$^2$/s; the board also uses 1.225 kg/m$^3$ (standard sea-level air) and, in English units, 0.00234 or 0.002377 slug/ft$^3$. Use the value the problem gives; the choice moves an answer by 2 %.

---

## 1. The Navier-Stokes equations and two exact solutions

### 1.1 What the equations say

For an incompressible Newtonian fluid with constant viscosity, Newton's second law applied to a fluid particle gives the **Navier-Stokes equation**:

$$\rho\left(\frac{\partial\mathbf V}{\partial t}+(\mathbf V\cdot\nabla)\mathbf V\right)=-\nabla p+\rho\mathbf g+\mu\nabla^2\mathbf V$$

together with continuity, $\nabla\cdot\mathbf V=0$. In the $x$ direction, with velocity components $(u,v,w)$:

$$\rho\left(\frac{\partial u}{\partial t}+u\frac{\partial u}{\partial x}+v\frac{\partial u}{\partial y}+w\frac{\partial u}{\partial z}\right)=-\frac{\partial p}{\partial x}+\rho g_x+\mu\left(\frac{\partial^2u}{\partial x^2}+\frac{\partial^2u}{\partial y^2}+\frac{\partial^2u}{\partial z^2}\right)$$

Each group of terms is a force or an acceleration per unit volume:

| Term | Meaning |
|---|---|
| $\rho\,\partial\mathbf V/\partial t$ | local (unsteady) inertia |
| $\rho(\mathbf V\cdot\nabla)\mathbf V$ | convective inertia: the fluid is accelerated by moving to a place where the velocity differs. This is the nonlinear term that makes the equations hard |
| $-\nabla p$ | net pressure force |
| $\rho\mathbf g$ | body force (weight) |
| $\mu\nabla^2\mathbf V$ | net viscous force: momentum diffusing from fast layers to slow layers |

> [!info] Euler equation
> Dropping the viscous term ($\mu=0$) leaves the **Euler equation** for frictionless flow. Integrated along a streamline it gives Bernoulli's equation. Bernoulli is therefore the Navier-Stokes equation with friction removed, which is why it fails inside a boundary layer and in a wake and holds well outside them.

The ratio of the inertia term to the viscous term, $\rho V^2/L$ over $\mu V/L^2$, is the **Reynolds number** $\mathrm{Re}=\rho VL/\mu$. At small $\mathrm{Re}$ viscous forces dominate (creeping flow, Stokes law, Section 6). At large $\mathrm{Re}$ inertia dominates everywhere except in thin layers next to walls (the boundary layers of Section 3). The full equations have no general solution. The exact solutions that exist are for flows in which the nonlinear term vanishes, because the flow is parallel and fully developed: $v=w=0$ and $\partial u/\partial x=0$.

> [!tip] Quick fact
> For steady, parallel, fully developed flow the $x$-momentum equation reduces to a balance between the **pressure gradient** and the **viscous shear gradient**: $\;\dfrac{dp}{dx}=\mu\dfrac{d^2u}{dy^2}$ (gravity absorbed into $p$). Every exact solution in this section is a solution of that one equation.

### 1.2 Couette flow

**Couette flow** is the flow of fluid between two parallel plates, one fixed and one moving at speed $U$, with no pressure gradient. With $dp/dx=0$ the equation gives $d^2u/dy^2=0$: the velocity profile is **linear**,

$$u=U\frac{y}{h},\qquad \tau=\mu\frac{du}{dy}=\mu\frac{U}{h}$$

and the shear stress is the same at every height. The force to drag a plate of area $A$ is $F=\tau A=\mu UA/h$. This is the assumption behind every board problem that says "assume a linear velocity profile": the oil film in a bearing, a piston in a cylinder, a block sliding on a lubricated incline.

![[3.6-01-couette-poiseuille.png|640]]
*Fig. 1. Couette flow (linear), plane Poiseuille flow (parabolic, mean velocity 2/3 of the maximum) and Hagen-Poiseuille pipe flow (paraboloid, mean velocity 1/2 of the maximum).*

> [!example] Worked Example 1. Couette flow, moving plate and sliding block
> (a) A flat plate of area 2 m$^2$ is dragged at 3 m/s over a fixed surface with an oil film 5 mm thick, $\mu=0.10$ Pa$\cdot$s. Find the shear stress, the force and the power. (b) A block of mass 15 kg and base 0.25 m by 0.25 m slides down a 20 deg incline on an oil film of thickness 0.5 mm and $\mu=0.04$ Pa$\cdot$s. Find the steady speed.
>
> **Basis:** linear profile (Couette), steady sliding means the shear force balances the weight component along the incline.
>
> **(a)** $\tau=\mu U/h=0.10(3)/0.005=60$ Pa
>
> $F=\tau A=60(2)=120$ N, power $=FU=120(3)=360$ W
>
> **(b)** Weight component along the incline: $mg\sin\theta=15(9.81)\sin20^\circ=50.33$ N. Film area $A=0.0625$ m$^2$.
>
> $\mu VA/h=mg\sin\theta\;\Rightarrow\;V=\dfrac{mg\sin\theta\,h}{\mu A}=\dfrac{50.33(0.0005)}{0.04(0.0625)}=10.07$ m/s
>
> > [!success] Answer
> > (a) 60 Pa, 120 N, 360 W. (b) 10.1 m/s.

### 1.3 Poiseuille flow between parallel plates

With both plates fixed and a pressure gradient driving the flow, $d^2u/dy^2=(1/\mu)\,dp/dx$ is constant, so the profile is a **parabola**. With plates a distance $h$ apart ($0\le y\le h$), no slip at both, and $-dp/dx=\Delta p/L$:

$$u=\frac{1}{2\mu}\frac{\Delta p}{L}\,y(h-y),\qquad u_{max}=\frac{h^2}{8\mu}\frac{\Delta p}{L},\qquad \bar u=\tfrac23u_{max},\qquad q=\frac{h^3}{12\mu}\frac{\Delta p}{L}$$

where $q$ is the flow per unit width. Shear stress varies linearly from $+$ at one wall to $-$ at the other and is zero on the centreline; the wall value is $\tau_w=\dfrac{h}{2}\dfrac{\Delta p}{L}$.

### 1.4 Hagen-Poiseuille flow in a pipe

In a circular pipe of radius $R$ the same balance, written in radius $r$, gives a **paraboloid**:

$$u=\frac{\Delta p}{4\mu L}\,(R^2-r^2),\qquad u_{max}=\frac{\Delta p\,R^2}{4\mu L},\qquad \bar u=\tfrac12u_{max}$$

$$Q=\frac{\pi R^4\Delta p}{8\mu L}=\frac{\pi D^4\Delta p}{128\mu L},\qquad \Delta p=\frac{32\mu L\bar u}{D^2},\qquad \tau_w=\frac{\Delta p\,D}{4L}=\frac{8\mu\bar u}{D}$$

Writing $h_f=\Delta p/\rho g$ and $f=8\tau_w/(\rho\bar u^2)$ recovers the pipe result $f=64/\mathrm{Re}$ and the Darcy-Weisbach form, which is why laminar pipe flow is the one case where the friction factor is exact ([[Pipe Flow, Losses and Networks]]). The solution holds only while the flow is laminar, $\mathrm{Re}=\rho\bar uD/\mu<2000$ in board convention, and only beyond the entrance length.

> [!tip] Quick fact
> Laminar pipe flow: **$Q\propto D^4$** (halve the diameter, flow falls to 1/16 at the same $\Delta p$); $u_{max}=2\bar u$; $f=64/\mathrm{Re}$; $\Delta p$ is proportional to viscosity and to velocity, not to velocity squared.

> [!example] Worked Example 2. Laminar oil flow in a pipe (Hagen-Poiseuille)
> Oil ($\mu=0.08$ Pa$\cdot$s, $\rho=880$ kg/m$^3$) flows at $Q=0.4$ L/s through a pipe of inside diameter 25 mm and length 10 m. Verify that the flow is laminar and find the pressure drop, the centreline velocity, the wall shear stress and the head loss.
>
> **Basis:** $A=\pi D^2/4=4.909\times10^{-4}$ m$^2$.
>
> $\bar u=Q/A=0.0004/4.909\times10^{-4}=0.8149$ m/s
>
> $\mathrm{Re}=\rho\bar uD/\mu=880(0.8149)(0.025)/0.08=224$: laminar.
>
> $\Delta p=\dfrac{32\mu L\bar u}{D^2}=\dfrac{32(0.08)(10)(0.8149)}{0.025^2}=33{,}377$ Pa
>
> Check by $Q$: $128\mu LQ/(\pi D^4)=128(0.08)(10)(0.0004)/(\pi\,0.025^4)=33{,}377$ Pa.
>
> $u_{max}=2\bar u=1.630$ m/s; $\tau_w=8\mu\bar u/D=8(0.08)(0.8149)/0.025=20.86$ Pa
>
> $h_f=\Delta p/(\rho g)=33{,}377/(880\times9.81)=3.87$ m of oil; check $f=64/224=0.2856$ and $h_f=f(L/D)\bar u^2/2g=0.2856(400)(0.664)/19.62=3.87$ m.
>
> > [!success] Answer
> > $\Delta p$ = 33.4 kPa (3.87 m of oil); $u_{max}$ = 1.63 m/s; $\tau_w$ = 20.9 Pa; Re = 224, laminar.

> [!warning] Trap: which fraction of the maximum
> The mean velocity is **1/2** of the centreline velocity in a pipe and **2/3** of the mid-plane velocity between plates. A problem that gives the centreline velocity and asks for flow rate needs the factor $\tfrac12$.

---

## 2. Stream function and velocity potential

### 2.1 Definitions

For two-dimensional incompressible flow, continuity $\partial u/\partial x+\partial v/\partial y=0$ is satisfied identically when the velocity is written with a **stream function** $\psi(x,y)$:

$$u=\frac{\partial\psi}{\partial y},\qquad v=-\frac{\partial\psi}{\partial x}$$

Lines of constant $\psi$ are **streamlines**. The volume flow per unit depth between two streamlines equals the difference of their $\psi$ values, $q=\psi_2-\psi_1$. In polar coordinates, $v_r=\dfrac1r\dfrac{\partial\psi}{\partial\theta}$ and $v_\theta=-\dfrac{\partial\psi}{\partial r}$.

If the flow is also **irrotational** (zero vorticity, $\partial v/\partial x-\partial u/\partial y=0$), a **velocity potential** $\phi$ exists:

$$u=\frac{\partial\phi}{\partial x},\qquad v=\frac{\partial\phi}{\partial y}$$

Lines of constant $\phi$ are **equipotentials**, perpendicular to the streamlines. For incompressible irrotational flow both $\psi$ and $\phi$ satisfy **Laplace's equation**, $\nabla^2\psi=\nabla^2\phi=0$, a linear equation, so simple flows can be added to build complicated ones. Because irrotational flow has no viscous force to balance, Bernoulli's equation then holds between **any two points** in the field, not only along one streamline.

> [!info] Stream function and potential, what to remember
> $\psi$ exists for any 2-D incompressible flow (rotational or not); $\phi$ exists only for irrotational flow. $\psi$ gives the **flow rate** between streamlines; $\phi$ gives the **velocity** by differentiation. No streamline is crossed by flow, so any streamline can be replaced by a solid wall.

### 2.2 Elementary flows

| Flow | $\psi$ | $\phi$ | Velocity |
|---|---|---|---|
| Uniform flow, speed $U$ in $x$ | $Uy$ | $Ux$ | $u=U$ |
| Source of strength $q$ (flow per unit depth) | $\dfrac{q}{2\pi}\theta$ | $\dfrac{q}{2\pi}\ln r$ | $v_r=\dfrac{q}{2\pi r}$ |
| Free vortex, circulation $\Gamma$ (counterclockwise) | $-\dfrac{\Gamma}{2\pi}\ln r$ | $\dfrac{\Gamma}{2\pi}\theta$ | $v_\theta=\dfrac{\Gamma}{2\pi r}$ |
| Doublet | $-\dfrac{\kappa\sin\theta}{r}$ | $\dfrac{\kappa\cos\theta}{r}$ | decays as $1/r^2$ |

The free vortex is irrotational everywhere except at its centre: fluid particles travel in circles without spinning. Its velocity falls as $1/r$.

### 2.3 Flow past a circular cylinder

A uniform stream plus a doublet gives flow past a cylinder of radius $R$:

$$\psi=U\left(r-\frac{R^2}{r}\right)\sin\theta$$

The surface $r=R$ is the streamline $\psi=0$. The surface speed is $v_\theta=2U\sin\theta$, zero at the stagnation points ($\theta=0^\circ,180^\circ$) and $2U$ at the top and bottom. Bernoulli from the free stream gives the **pressure coefficient**

$$C_p=\frac{p-p_\infty}{\tfrac12\rho U^2}=1-\frac{v_\theta^2}{U^2}=1-4\sin^2\theta$$

which is $+1$ at the front stagnation point, $0$ at $\theta=30^\circ$ and $-3$ at $\theta=90^\circ$. The pattern is symmetric front to back, so the pressure forces cancel and the **drag is zero**. This is **d'Alembert's paradox**: potential flow predicts no drag on any body in steady flow. Real fluids have drag because the boundary layer separates and the rear pressure does not recover (Section 5). Adding a clockwise vortex of strength $\Gamma$ keeps the surface a streamline, speeds the flow over the top and slows it underneath; the result is a lift per unit length $L'=\rho U\Gamma$ (the **Kutta-Joukowski theorem**, Section 7).

![[3.6-02-cylinder-streamlines.png|520]]
*Fig. 2. Potential flow past a cylinder. The pattern is symmetric front to back, so the pressure force on the cylinder is zero.*

> [!example] Worked Example 3. Stream function and pressure in a corner flow
> The stream function of a 2-D flow of air ($\rho=1.2$ kg/m$^3$) is $\psi=4xy$ (m$^2$/s, $x$ and $y$ in m). (a) Find the velocity components and show that the flow is incompressible and irrotational. (b) Find the potential. (c) Find the flow rate between the origin and the point (1, 1). (d) Find the pressure drop from the origin (a stagnation point) to (1, 1).
>
> **(a)** $u=\partial\psi/\partial y=4x$, $v=-\partial\psi/\partial x=-4y$. Continuity: $\partial u/\partial x+\partial v/\partial y=4-4=0$. Vorticity: $\partial v/\partial x-\partial u/\partial y=0-0=0$.
>
> **(b)** $\partial\phi/\partial x=4x\Rightarrow\phi=2x^2+f(y)$; $\partial\phi/\partial y=-4y\Rightarrow f=-2y^2$. So $\phi=2(x^2-y^2)$.
>
> **(c)** $q=\psi(1,1)-\psi(0,0)=4-0=4$ m$^3$/s per metre of depth.
>
> **(d)** At (1, 1): $u=4$, $v=-4$ m/s, $V^2=32$ m$^2$/s$^2$. Bernoulli between the origin ($V=0$) and (1, 1): $p_0-p=\tfrac12\rho V^2=\tfrac12(1.2)(32)=19.2$ Pa.
>
> > [!success] Answer
> > $u=4x$, $v=-4y$; $\phi=2(x^2-y^2)$; $q=4$ m$^3$/s per metre; $p_0-p=19.2$ Pa.

> [!example] Worked Example 4. Pressure on a cylinder in potential flow
> Air ($\rho=1.2$ kg/m$^3$) at 20 m/s flows past a long cylinder; take the flow as ideal. Find the surface pressure relative to the free stream at $\theta=0^\circ$, $30^\circ$ and $90^\circ$, and the surface speed at $90^\circ$.
>
> **Basis:** $q=\tfrac12\rho U^2=\tfrac12(1.2)(400)=240$ Pa; $C_p=1-4\sin^2\theta$.
>
> $\theta=0^\circ$: $C_p=1$, $p-p_\infty=+240$ Pa. $\theta=30^\circ$: $C_p=1-4(0.25)=0$, $p-p_\infty=0$. $\theta=90^\circ$: $C_p=-3$, $p-p_\infty=-720$ Pa; surface speed $2U=40$ m/s.
>
> > [!success] Answer
> > +240 Pa, 0 Pa and -720 Pa; 40 m/s at the top.

![[3.6-10-circulation-lift.png|520]]
*Fig. 3. The same cylinder with circulation added. The stagnation points move to the underside, the flow over the top is faster and the lift acts upward (Section 7.5).*

---

## 3. The boundary layer

### 3.1 Prandtl's idea

At the Reynolds numbers of engineering flows over bodies ($10^5$ to $10^8$) viscous forces are small compared with inertia almost everywhere. Prandtl (1904) showed that their effect is confined to a thin layer next to the surface, the **boundary layer**, in which the velocity rises from zero at the wall (no slip) to the free-stream value. Outside the layer the flow is the frictionless potential flow of Section 2; inside it, shear stress $\tau=\mu\,\partial u/\partial y$ is large and the flow is rotational.

> [!info] Boundary layer
> The **boundary layer** is the region next to a solid surface in which viscous shear is significant. Its thickness $\delta$ is conventionally the distance from the wall at which $u=0.99U$, where $U$ is the velocity at the edge of the layer (the free-stream velocity for a flat plate).

Scaling the Navier-Stokes equations for a layer that is thin compared with the body length $L$ gives $\delta/L\sim\mathrm{Re}_L^{-1/2}$ and the **boundary-layer equations**: the viscous term keeps only $\mu\,\partial^2u/\partial y^2$ and the pressure does not change across the layer ($\partial p/\partial y\approx0$). The pressure is therefore **imposed on the layer by the outer potential flow**, $dp/dx=-\rho U\,dU/dx$. This single fact explains separation (Section 3.6).

> [!tip] Quick fact
> The boundary layer is thin: $\delta/x\approx5/\sqrt{\mathrm{Re}_x}$ for laminar flow, so at $\mathrm{Re}_x=10^6$ the layer is 0.5 % as thick as the distance travelled.

### 3.2 Laminar flat-plate layer: the Blasius solution

For steady laminar flow along a flat plate with zero pressure gradient, Blasius (1908) reduced the boundary-layer equations to one ordinary differential equation in the similarity variable

$$\eta=y\sqrt{\frac{U}{\nu x}},\qquad u/U=f'(\eta),\qquad 2f'''+ff''=0$$

with $f=f'=0$ at $\eta=0$ and $f'\to1$ as $\eta\to\infty$. It has no closed form; the solution is tabulated and was recomputed here by numerical integration. The results to remember:

| Quantity | Blasius result |
|---|---|
| Thickness ($u=0.99U$ at $\eta=4.91$) | $\delta=\dfrac{4.91\,x}{\sqrt{\mathrm{Re}_x}}$ (often rounded to $5.0x/\sqrt{\mathrm{Re}_x}$) |
| Displacement thickness | $\delta^*=\dfrac{1.721\,x}{\sqrt{\mathrm{Re}_x}}$ |
| Momentum thickness | $\theta=\dfrac{0.664\,x}{\sqrt{\mathrm{Re}_x}}$ |
| Shape factor | $H=\delta^*/\theta=2.59$ |
| Local skin-friction coefficient | $C_{f,x}=\dfrac{\tau_w}{\tfrac12\rho U^2}=\dfrac{0.664}{\sqrt{\mathrm{Re}_x}}$, from $f''(0)=0.332$ |
| Average over length $L$ | $C_D=\dfrac{1.328}{\sqrt{\mathrm{Re}_L}}$ (twice the local value at $L$) |

The layer grows as $\sqrt x$, the local wall shear falls as $1/\sqrt x$, and the drag on a plate of length $L$ grows as $L^{1/2}$ (not $L$), because the front of the plate, where the layer is thin, carries the higher shear. Doubling the velocity multiplies the laminar drag by $2^{1.5}=2.83$.

![[3.6-03-boundary-layer-thickness.png|640]]
*Fig. 4. Left: growth of the layer and the three thicknesses (vertical scale strongly exaggerated). Right: the Blasius profile and a 1/7-power turbulent profile of the same thickness; the turbulent profile is much fuller.*

> [!note] Why 1.328 is twice 0.664
> Local $C_{f,x}\propto x^{-1/2}$, so the mean over $0\le x\le L$ is $\tfrac1L\int_0^L0.664(\nu/Ux)^{1/2}dx=2(0.664)/\sqrt{\mathrm{Re}_L}$.

### 3.3 Displacement and momentum thickness

The slow fluid near the wall carries less mass and momentum than the same layer would in potential flow. Two integral thicknesses measure the deficit:

> [!info] Displacement thickness and momentum thickness
> **Displacement thickness** $\delta^*=\displaystyle\int_0^\infty\left(1-\frac uU\right)dy$: the distance by which the outer streamlines are pushed away from the wall, because the layer passes less mass flow than potential flow would.
>
> **Momentum thickness** $\theta=\displaystyle\int_0^\infty\frac uU\left(1-\frac uU\right)dy$: the thickness of a layer of free-stream fluid that carries the momentum lost to wall friction.
>
> **Shape factor** $H=\delta^*/\theta$; it rises as the profile loses fullness and approaches separation.

The momentum thickness is directly the drag. A momentum balance on a control volume above a plate (the **von Karman momentum integral**) gives, for zero pressure gradient,

$$\frac{\tau_w}{\rho U^2}=\frac{d\theta}{dx}\quad\Longrightarrow\quad C_{f,x}=2\frac{d\theta}{dx},\qquad D=\rho U^2\theta_L\,w\ \text{(one side, plate width }w)$$

so the drag on one side of a plate equals the momentum flux lost, $\rho U^2\theta$ at the trailing edge, times the width. The momentum integral also lets one estimate the layer for any assumed profile, with a result accurate to about 10 % for a reasonable guess.

> [!example] Worked Example 5. Laminar layer on a plate (Blasius)
> Air ($\rho=1.2$ kg/m$^3$, $\nu=1.5\times10^{-5}$ m$^2$/s) flows at $U=5$ m/s along a smooth plate 1 m long and 2 m wide. Find the Reynolds number, whether the layer is laminar, the thicknesses at the trailing edge, and the friction drag on both sides.
>
> **Basis:** transition at $\mathrm{Re}_x=5\times10^5$, which on this plate would occur at $x=5\times10^5(1.5\times10^{-5})/5=1.5$ m, beyond the end of the plate.
>
> $\mathrm{Re}_L=UL/\nu=5(1)/1.5\times10^{-5}=3.33\times10^5$: laminar throughout.
>
> $\delta=4.91L/\sqrt{\mathrm{Re}_L}=4.91/577.4=8.50$ mm (8.66 mm with the rounded 5.0)
>
> $\delta^*=1.721/577.4=2.98$ mm; $\theta=0.664/577.4=1.15$ mm
>
> $C_D=1.328/577.4=0.002300$; $q=\tfrac12\rho U^2=\tfrac12(1.2)(25)=15$ Pa
>
> One side: $D=C_DqwL=0.0023(15)(2)(1)=0.0690$ N; both sides: **0.138 N**. Mean wall shear $=0.0345$ Pa.
>
> > [!success] Answer
> > Laminar, $\mathrm{Re}_L=3.33\times10^5$; $\delta=8.5$ mm, $\delta^*=2.98$ mm, $\theta=1.15$ mm; drag 0.138 N on the two sides.

> [!example] Worked Example 6. Momentum-integral estimate with a parabolic profile
> Assume the laminar profile $u/U=2\eta-\eta^2$, $\eta=y/\delta$, on a flat plate. Find $\delta^*/\delta$, $\theta/\delta$, $H$, and use the momentum integral to find $\delta(x)$ and $C_{f,x}$. Compare with Blasius at $\mathrm{Re}_x=10^5$.
>
> $\delta^*/\delta=\int_0^1(1-2\eta+\eta^2)\,d\eta=1-1+\tfrac13=\tfrac13$
>
> $\theta/\delta=\int_0^1(2\eta-\eta^2)(1-2\eta+\eta^2)\,d\eta=\tfrac{2}{15}$; $H=\tfrac13\div\tfrac2{15}=2.5$
>
> Wall shear: $\tau_w=\mu(du/dy)_0=2\mu U/\delta$. Momentum integral: $\tau_w=\rho U^2\,d\theta/dx=\rho U^2\tfrac{2}{15}\,d\delta/dx$.
>
> $\dfrac{2\mu U}{\delta}=\rho U^2\dfrac2{15}\dfrac{d\delta}{dx}\Rightarrow\delta\,d\delta=\dfrac{15\nu}{U}dx\Rightarrow\delta^2=\dfrac{30\nu x}{U}\Rightarrow\dfrac\delta x=\dfrac{5.477}{\sqrt{\mathrm{Re}_x}}$
>
> $C_{f,x}=\dfrac{2\tau_w}{\rho U^2}=\dfrac{4\nu}{U\delta}=\dfrac{4}{5.477\sqrt{\mathrm{Re}_x}}=\dfrac{0.730}{\sqrt{\mathrm{Re}_x}}$
>
> At $\mathrm{Re}_x=10^5$: parabolic $\delta/x=0.01732$ against Blasius $4.91/316.2=0.01553$ (11 % high); $C_{f,x}=0.002309$ against $0.002100$ (10 % high).
>
> > [!success] Answer
> > $\delta^*/\delta=1/3$, $\theta/\delta=2/15$, $H=2.5$; $\delta=5.48x/\sqrt{\mathrm{Re}_x}$, $C_{f,x}=0.730/\sqrt{\mathrm{Re}_x}$, about 10 % above Blasius.

### 3.4 Transition and the turbulent layer

The laminar layer is stable only up to a limit. Beyond a **critical Reynolds number** $\mathrm{Re}_{x,cr}\approx5\times10^5$ for a smooth plate in a quiet free stream (values from $3\times10^5$ to $3\times10^6$ occur with free-stream turbulence, roughness and pressure gradient) small disturbances grow and the layer becomes **turbulent**. The critical value of 5 x 10$^5$ is the board figure for a flat plate; it is **not** the pipe value of 2000.

The turbulent layer differs from the laminar one in four ways:

1. The velocity profile is **fuller**. It is described by a power law, $u/U=(y/\delta)^{1/7}$, valid for $5\times10^5<\mathrm{Re}_x<10^7$ (Fig. 4, right).
2. The layer is **thicker** and grows faster: $\delta\approx0.37x/\mathrm{Re}_x^{1/5}$, proportional to $x^{4/5}$ rather than $x^{1/2}$.
3. The **wall shear is larger**, because the fuller profile has a steeper gradient at the wall: $C_{f,x}\approx0.0592/\mathrm{Re}_x^{1/5}$.
4. It is **much harder to separate**, because turbulent mixing carries momentum from the outer flow toward the wall.

Very close to the wall a **viscous sublayer** of thickness of the order $5\nu/u_*$ remains, with $u_*=\sqrt{\tau_w/\rho}$ the friction velocity. The 1/7-power law does not hold in that sublayer, so it cannot be used to compute $\tau_w$; the empirical friction formulas below are used instead.

### 3.5 Flat-plate drag: laminar, turbulent and mixed

The drag coefficient of one side of a smooth flat plate parallel to the flow, based on the wetted (plan) area $wL$, is $C_D=D/(\tfrac12\rho U^2wL)$:

| Condition | $C_D$ |
|---|---|
| Laminar, $\mathrm{Re}_L<5\times10^5$ | $1.328/\sqrt{\mathrm{Re}_L}$ |
| Turbulent from the leading edge, $5\times10^5<\mathrm{Re}_L<10^7$ | $0.074/\mathrm{Re}_L^{1/5}$ |
| Turbulent, $10^7<\mathrm{Re}_L<10^9$ (Schlichting) | $0.455/(\log_{10}\mathrm{Re}_L)^{2.58}$ |
| Laminar up to $\mathrm{Re}_{cr}=5\times10^5$, turbulent after | $0.074/\mathrm{Re}_L^{1/5}-1742/\mathrm{Re}_L$ |

The constant 1742 is $0.074(5\times10^5)^{0.8}-1.328(5\times10^5)^{0.5}$: it removes the turbulent drag that the first $5\times10^5$ of Reynolds number did not carry and adds the laminar drag that it did. For long plates the correction is small and the plain turbulent formula is used. Rough surfaces add drag that depends on $L/\varepsilon$ (roughness height), and for a ship's hull this is a major effect.

![[3.6-04-flat-plate-cd.png|520]]
*Fig. 5. Drag coefficient of a smooth flat plate against $\mathrm{Re}_L$. The laminar line falls as $\mathrm{Re}^{-1/2}$, the turbulent as $\mathrm{Re}^{-1/5}$; the mixed curve starts on the laminar line at $\mathrm{Re}=5\times10^5$.*

> [!example] Worked Example 7. Plate partly laminar, partly turbulent
> A smooth plate 2 m long and 1.5 m wide is in an air stream ($\rho=1.2$ kg/m$^3$, $\nu=1.5\times10^{-5}$ m$^2$/s) at 30 m/s. Find the friction drag on one side, assuming (a) fully turbulent flow, (b) laminar flow up to $\mathrm{Re}=5\times10^5$, and compare with (c) the Schlichting formula and (d) the hypothetical all-laminar value. Find the turbulent layer thickness at the trailing edge.
>
> **Basis:** $\mathrm{Re}_L=30(2)/1.5\times10^{-5}=4.0\times10^6$; $q=\tfrac12(1.2)(900)=540$ Pa; $S=wL=3$ m$^2$. Transition at $x=5\times10^5(1.5\times10^{-5})/30=0.25$ m.
>
> **(a)** $C_D=0.074/(4\times10^6)^{0.2}=0.003539$; $D=0.003539(540)(3)=5.73$ N
>
> **(b)** $C_D=0.003539-1742/4\times10^6=0.003539-0.000436=0.003103$; $D=0.003103(540)(3)=5.03$ N
>
> **(c)** $0.455/(\log_{10}4\times10^6)^{2.58}=0.003493$; $D=5.66$ N
>
> **(d)** $1.328/\sqrt{4\times10^6}=0.000664$; $D=1.08$ N (not realizable at this Reynolds number)
>
> Layer thickness: $\delta=0.37L/\mathrm{Re}_L^{1/5}=0.37(2)/(4\times10^6)^{0.2}=35.4$ mm.
>
> > [!success] Answer
> > Mixed layer: 5.03 N; fully turbulent: 5.73 N; Schlichting: 5.66 N. $\delta_L$ = 35 mm. A laminar run of only the first 0.25 m lowers the drag by 12 %.

> [!example] Worked Example 8. Skin friction on a ship hull
> The wetted surface of a barge hull, treated as a flat plate 50 m long with wetted area 600 m$^2$, moves in fresh water ($\rho=1000$ kg/m$^3$, $\nu=1.0\times10^{-6}$ m$^2$/s) at 5 m/s. Estimate the friction drag and the power to overcome it.
>
> **Basis:** $\mathrm{Re}_L=5(50)/10^{-6}=2.5\times10^8$, far above $10^7$, so the Schlichting formula applies, not $0.074/\mathrm{Re}^{1/5}$.
>
> $C_D=0.455/(\log_{10}2.5\times10^8)^{2.58}=0.455/(8.398)^{2.58}=0.001878$
>
> $D=C_D\tfrac12\rho U^2S=0.001878(0.5)(1000)(25)(600)=14{,}083$ N; power $=DU=14{,}083(5)=70.4$ kW.
>
> The formula $0.074/\mathrm{Re}^{1/5}$ would give 0.001548 and 11.6 kN, 18 % too low at this Reynolds number.
>
> > [!success] Answer
> > $D\approx14.1$ kN, $P\approx70$ kW. Wave-making drag and roughness are extra and not included.

---

## 4. Drag: friction, pressure and the drag coefficient

### 4.1 The two origins of drag

A fluid acts on a body surface through two kinds of stress, and the **drag** is the component of the resultant force along the free-stream direction:

- **Friction (skin-friction) drag**: the integral of wall shear stress $\tau_w$ over the surface. It dominates for a body aligned with the flow (a thin plate parallel to the stream, a streamlined strut).
- **Pressure (form) drag**: the integral of the pressure force component along the flow. It dominates for a blunt body, because the separated wake sits at low pressure behind the body while the front has the stagnation pressure.

> [!info] Total drag
> **Total drag = friction drag + pressure drag.** A flat plate normal to the flow has pressure drag only; the same plate parallel to the flow has friction drag only. Wave drag and induced drag are additional components in special cases (ship hulls, finite wings).

The effect of shape is large: a circular cylinder and a streamlined strut of the same thickness differ in drag by about a factor of ten, because shape decides whether the wake is wide or narrow.

### 4.2 The drag coefficient

$$F_D=C_D\cdot\tfrac12\rho V^2A\qquad\Longleftrightarrow\qquad C_D=\frac{F_D}{\tfrac12\rho V^2A}$$

Here $V$ is the speed of the body **relative to the undisturbed fluid**, and $A$ is a reference area that **depends on the shape**:

| Shape | Reference area $A$ |
|---|---|
| Blunt body: sphere, cylinder, car, building, sign | **frontal (projected) area** normal to the flow; a cylinder of diameter $D$ and length $L$ across the flow has $A=DL$ |
| Flat plate or wing | **plan (planform) area**, $A=$ length $\times$ width |
| Streamlined body of revolution, airship | sometimes (volume)$^{2/3}$; always check the definition behind a tabulated $C_D$ |

The reviewer definition is $F_D=\tfrac12\rho V^2AC_D$ with $A$ the cross-section perpendicular to the flow *(PIPE Reviewer, Day 5 lesson, p. 61)*. $C_D$ is dimensionless and depends on shape, the Reynolds number and surface roughness; it does not depend on the unit system. The **power** to push a body through a fluid at constant speed is $P=F_DV=C_D\tfrac12\rho AV^3$, which varies as the **cube** of the speed.

> [!tip] Quick fact: typical $C_D$ (frontal area, turbulent wake, $10^3<\mathrm{Re}<2\times10^5$)
> Sphere 0.47; long circular cylinder (axis normal to flow) 1.2; flat disc normal to flow 1.17; square plate normal to flow 1.18; long flat strip normal to flow about 2.0; cube 1.05; cup with open side facing the flow 1.4, same cup reversed 0.4; automobile 0.25 to 0.4; streamlined strut or airfoil at zero incidence 0.04 or less. These are typical textbook values; a problem normally supplies its own.

![[3.6-06-sphere-cylinder-cd.png|560]]
*Fig. 6. Drag coefficient of a sphere and a long cylinder against Reynolds number. Both fall as $1/\mathrm{Re}$ at low Re, level out at 0.47 and 1.2, and fall sharply near $\mathrm{Re}\approx3\times10^5$: the drag crisis (Section 5.3). Cylinder values are approximate.*

---

## 5. Separation, bluff bodies and the drag crisis

### 5.1 Pressure gradient and separation

Outside the boundary layer Bernoulli's equation links pressure and speed: where the outer flow **accelerates** the pressure falls along the flow (**favorable gradient**, $dp/dx<0$); where it **decelerates** the pressure rises (**adverse gradient**, $dp/dx>0$). On a cylinder or sphere the flow accelerates over the front half and decelerates over the rear half.

Fluid close to the wall has little kinetic energy. Against a rising pressure it slows further, the wall shear falls, and where $\partial u/\partial y=0$ at the wall the layer **separates**: the flow beyond that point moves back toward the separation point and the streamline leaves the surface (Fig. 7). Downstream lies a **wake** of slow, recirculating, low-pressure fluid. The pressure that Bernoulli would recover on the rear of the body is not recovered, which creates the pressure drag.

![[3.6-05-separation.png|640]]
*Fig. 7. Left: velocity profiles in a layer under an adverse pressure gradient; at separation the wall shear is zero, beyond it there is reverse flow. Right: the ideal pressure on a cylinder (symmetric, no drag) against the real pattern, where separation near 80 degrees leaves the rear at low pressure.*

> [!tip] Quick fact
> **Separation needs an adverse pressure gradient** (a diverging passage, the rear of a body, a wing beyond its maximum thickness at high angle). A flat plate in zero gradient does not separate. Separation creates the wake, and the wake creates **pressure drag**; there is no pressure drag in a frictionless flow (d'Alembert).

The same mechanism limits **diffusers** (a total divergence angle above about 7 to 10 degrees invites separation, [[Pipe Flow, Losses and Networks]]) and causes **stall** on a wing (Section 7).

### 5.2 Streamlining

**Streamlining** shapes the body so that the pressure gradient on the rear is gentle: a long, tapered tail keeps the layer attached, shrinks the wake and trades large pressure drag for small friction drag. It pays when pressure drag was dominant. For a body whose pressure drag is already small, added surface area only adds friction, so the optimum length is finite.

### 5.3 Cylinders and spheres: the drag crisis

Between about $10^3$ and $2\times10^5$ the boundary layer on a sphere or cylinder is laminar when it separates, at about 80 degrees from the front stagnation point, leaving a wide wake: $C_D\approx0.47$ for the sphere and $\approx1.2$ for the cylinder, nearly independent of Re. Near $\mathrm{Re}\approx3\times10^5$ (smooth sphere; the exact value depends on turbulence in the stream and on roughness) the layer on the front surface turns turbulent **before** it separates. The turbulent layer holds on longer, separation moves back to about 120 degrees, the wake narrows and **$C_D$ falls abruptly** (sphere to about 0.1 to 0.2, cylinder to about 0.3 to 0.5). This is the **drag crisis**. It is an example of **more friction in the layer giving less total drag**.

This is why a golf ball is dimpled: the dimples trip the layer to turbulence at the speeds of a drive (a 42.7 mm ball at 70 m/s has $\mathrm{Re}\approx2\times10^5$), pushing the crisis down to that range, so the ball carries a drag coefficient about half that of a smooth one. A wire or rope in the wind gives the same result.

### 5.4 Vortex shedding

At $\mathrm{Re}$ above about 40 the wake of a cylinder is a staggered row of alternating vortices (the **Karman vortex street**). Each shed vortex gives a sideways impulse, so the body feels an alternating **transverse force** at the shedding frequency

$$f=\mathrm{St}\,\frac{V}{D},\qquad\mathrm{St}\approx0.2\ \text{for }300<\mathrm{Re}<2\times10^5$$

($\mathrm{St}$ is the Strouhal number). If $f$ matches a natural frequency of the structure the response can build up; this is why tall chimneys carry helical strakes, and why power lines "sing" in the wind. The same shedding on a bridge deck belongs to the family of aerodynamic instabilities of which the Tacoma Narrows failure is the best-known example.

> [!example] Worked Example 9. Wind drag on a chimney
> A circular chimney 1.2 m in diameter and 30 m high stands in a steady wind of 90 km/h (air $\rho=1.2$ kg/m$^3$, $\nu=1.5\times10^{-5}$ m$^2$/s). Take $C_D=1.2$ for the whole height. Find the total force, the overturning moment at the base and the vortex-shedding frequency.
>
> **Basis:** $V=90/3.6=25$ m/s; $q=\tfrac12\rho V^2=\tfrac12(1.2)(625)=375$ Pa; $A=DL=1.2(30)=36$ m$^2$. For a uniform load the resultant acts at mid-height, 15 m.
>
> $F=C_DqA=1.2(375)(36)=16{,}200$ N
>
> $M=F\,h/2=16{,}200(15)=243{,}000$ N$\cdot$m
>
> $\mathrm{Re}=VD/\nu=25(1.2)/1.5\times10^{-5}=2.0\times10^6$. This is above the drag crisis, where a smooth cylinder has a lower $C_D$ than 1.2; wind codes handle this by giving $C_D$ as a function of surface roughness and slenderness, and a board problem normally gives the value to use.
>
> $f=0.2(25)/1.2=4.17$ Hz (a chimney with a natural frequency near 4 Hz would be in danger).
>
> > [!success] Answer
> > $F$ = 16.2 kN; $M$ = 243 kN$\cdot$m; $f\approx4.2$ Hz.

> [!example] Worked Example 10. Power to overcome aerodynamic drag of a car
> A car has $C_D=0.32$ and frontal area 2.2 m$^2$. Find the drag force and the power needed against drag at 100 km/h and at 130 km/h in still air of density 1.2 kg/m$^3$.
>
> **Basis:** 100 km/h = 27.78 m/s; 130 km/h = 36.11 m/s.
>
> At 100 km/h: $q=\tfrac12(1.2)(27.78)^2=463$ Pa; $F=0.32(463)(2.2)=326$ N; $P=326(27.78)=9.05$ kW.
>
> At 130 km/h: $F=0.32(0.5)(1.2)(36.11)^2(2.2)=551$ N; $P=551(36.11)=19.9$ kW.
>
> Check: power ratio $=(130/100)^3=2.197$; $9.05\times2.197=19.9$ kW.
>
> > [!success] Answer
> > 326 N and 9.05 kW at 100 km/h; 551 N and 19.9 kW at 130 km/h. A 30 % rise in speed more than doubles the power.

> [!note] Relative velocity
> With a headwind $V_w$ the relative speed is $V+V_w$; with a tailwind it is $V-V_w$. The drag uses the **relative** speed, but the power delivered by the engine against drag is $F_D\times V_{\text{car}}$ (the ground speed). The board's "aero horsepower" is the power to move a car at 50 mi/h (22.35 m/s) against its drag.

---

## 6. Stokes law and terminal velocity

### 6.1 Creeping flow and Stokes law

At very low Reynolds number ($\mathrm{Re}=\rho VD/\mu<1$ by the board rule of thumb; some texts say 0.1) inertia is negligible and the Navier-Stokes equation reduces to a balance of pressure and viscous forces. For a **sphere** Stokes solved this exactly:

$$F_D=3\pi\mu VD,\qquad C_D=\frac{24}{\mathrm{Re}}$$

Here the drag is proportional to **velocity** (not velocity squared) and to **viscosity**. About two thirds of it is friction and one third pressure. Beyond $\mathrm{Re}=1$ the law underpredicts the drag; an empirical formula valid to about $\mathrm{Re}=800$ is

$$C_D=\frac{24}{\mathrm{Re}}\left(1+0.15\,\mathrm{Re}^{0.687}\right)$$

and between $10^3$ and $2\times10^5$ the sphere has $C_D\approx0.44$ to $0.47$ (Fig. 6).

### 6.2 Terminal velocity

A body falling through a fluid accelerates until the upward forces (drag and buoyancy) equal the weight. The constant speed then reached is the **terminal velocity** (Fig. 8):

$$W=F_B+F_D$$

![[3.6-07-terminal-velocity.png|380]]
*Fig. 8. Forces on a falling sphere at terminal velocity: weight down, buoyancy and drag up.*

For a sphere of diameter $D$ and density $\rho_s$ in a fluid of density $\rho_f$:

| Regime | Terminal velocity |
|---|---|
| Stokes, $\mathrm{Re}<1$ | $V=\dfrac{(\rho_s-\rho_f)\,gD^2}{18\mu}$ |
| Newton, $10^3<\mathrm{Re}<2\times10^5$ (constant $C_D$) | $V=\sqrt{\dfrac{4gD(\rho_s-\rho_f)}{3\rho_fC_D}}$ |
| General (any $C_D$ given) | $\tfrac12\rho_fV^2C_DA=(\rho_s-\rho_f)gV_{sphere}$ |

In the Stokes regime the terminal velocity is **inversely proportional to the viscosity** and proportional to $D^2$. In the Newton regime it is independent of viscosity, proportional to $\sqrt D$. In a gas the buoyancy term is negligible and $\rho_s-\rho_f\approx\rho_s$; in a liquid it must not be dropped. A bubble, with $\rho_s<\rho_f$, has a negative value: it rises.

> [!warning] Procedure: guess the regime, then check Re
> The formula depends on a regime that is known only after the answer. Assume Stokes (or Newton), compute $V$, compute $\mathrm{Re}$ with it, and check. If the check fails, use the next regime or iterate with the $C_D$ relation of Section 6.1.

> [!example] Worked Example 11. Steel ball falling in glycerin (Stokes)
> A steel ball ($\rho_s=7800$ kg/m$^3$) of diameter 2 mm falls in glycerin ($\rho_f=1260$ kg/m$^3$, $\mu=1.5$ Pa$\cdot$s). Find the terminal velocity and verify the regime.
>
> **Basis:** assume Stokes flow.
>
> $V=\dfrac{(\rho_s-\rho_f)gD^2}{18\mu}=\dfrac{(7800-1260)(9.81)(0.002)^2}{18(1.5)}=0.009505$ m/s
>
> $\mathrm{Re}=\rho_fVD/\mu=1260(0.009505)(0.002)/1.5=0.016<1$: Stokes is valid.
>
> Force check: $3\pi\mu VD=3\pi(1.5)(0.009505)(0.002)=2.687\times10^{-4}$ N, equal to the net weight $\tfrac\pi6D^3(\rho_s-\rho_f)g=2.687\times10^{-4}$ N.
>
> > [!success] Answer
> > $V=9.5$ mm/s, $\mathrm{Re}=0.016$. Dropping buoyancy (using 7800) would give 11.3 mm/s, 19 % too high. Falling 0.5 m takes about 53 s. A falling-ball viscometer inverts this relation.

> [!example] Worked Example 12. Parachutist and a ball in the Newton regime
> (a) A parachutist of total mass 80 kg descends under an open canopy of diameter 6 m, treated as a cup with $C_D=1.3$ based on the projected area (air 1.2 kg/m$^3$). Find the terminal velocity. (b) A steel ball ($\rho_s=7800$) of diameter 10 mm falls in water ($\rho_f=1000$, $\mu=1.0\times10^{-3}$ Pa$\cdot$s). Assume $C_D=0.47$ and check.
>
> **(a)** $A=\pi(6)^2/4=28.27$ m$^2$. Buoyancy of air is negligible. $mg=\tfrac12\rho V^2C_DA$:
>
> $V=\sqrt{\dfrac{2mg}{\rho C_DA}}=\sqrt{\dfrac{2(80)(9.81)}{1.2(1.3)(28.27)}}=5.97$ m/s (21.5 km/h)
>
> **(b)** $V=\sqrt{\dfrac{4gD(\rho_s-\rho_f)}{3\rho_fC_D}}=\sqrt{\dfrac{4(9.81)(0.01)(6800)}{3(1000)(0.47)}}=1.376$ m/s
>
> Check: $\mathrm{Re}=1000(1.376)(0.01)/10^{-3}=1.38\times10^4$, inside $10^3$ to $2\times10^5$: the Newton regime and $C_D\approx0.47$ are consistent.
>
> > [!success] Answer
> > (a) 5.97 m/s. (b) 1.38 m/s, Re $\approx1.4\times10^4$.

> [!example] Worked Example 13. Iterating when Stokes does not apply
> A glass bead ($\rho_s=2500$ kg/m$^3$) of diameter 0.5 mm settles in water ($\rho_f=998$ kg/m$^3$, $\mu=1.0\times10^{-3}$ Pa$\cdot$s). Find the terminal velocity.
>
> **Stokes first:** $V=(2500-998)(9.81)(0.0005)^2/(18\times10^{-3})=0.2046$ m/s, giving $\mathrm{Re}=998(0.2046)(0.0005)/10^{-3}=102$. This exceeds 1, so Stokes is invalid and overpredicts.
>
> **Iterate** on $\tfrac\pi6D^3(\rho_s-\rho_f)g=C_D\tfrac12\rho_fV^2\tfrac\pi4D^2$ with $C_D=\dfrac{24}{\mathrm{Re}}(1+0.15\mathrm{Re}^{0.687})$, starting from the Stokes value and using the new $V$ each time:
>
> | Quantity | Converged value |
> |---|---|
> | $V$ | 0.0735 m/s |
> | $\mathrm{Re}$ | 36.7 |
> | $C_D$ | 1.82 |
>
> Check: the drag $C_D\tfrac12\rho_fV^2A=9.644\times10^{-7}$ N equals the net weight $9.644\times10^{-7}$ N.
>
> > [!success] Answer
> > $V\approx0.074$ m/s, about 36 % of the Stokes value; Re = 37, in the intermediate range.

---

## 7. Lift, airfoils, stall and the Magnus effect

### 7.1 Lift and the lift coefficient

**Lift** is the component of the fluid force perpendicular to the free-stream direction. Lift is produced by any body that deflects the flow asymmetrically: a wing at an angle of attack, a cambered section, a spinning cylinder.

$$F_L=C_L\cdot\tfrac12\rho V^2A,\qquad A=\text{plan (planform) area of the wing}$$

Two views are both correct. The pressure view: the flow is faster over the upper surface, so by Bernoulli the pressure there is lower and the net pressure force is upward. The momentum view: the wing turns the flow downward (**downwash**), and the upward reaction on the wing equals the downward momentum change of the air. In potential flow the lift per unit span of any 2-D body with circulation $\Gamma$ is the Kutta-Joukowski result $L'=\rho V\Gamma$.

### 7.2 Airfoils

An **airfoil** (aerofoil) is a section shaped to give lift with small drag. Its geometry is described by the **chord** $c$ (leading edge to trailing edge), the **camber** (curvature of the centre line), the thickness, and the **angle of attack** $\alpha$ between the chord and the oncoming flow. The flow leaves the sharp trailing edge smoothly (the **Kutta condition**), which fixes the circulation. For a thin airfoil at small angles, theory gives a linear lift curve

$$C_L=2\pi(\alpha-\alpha_0)\ \text{(}\alpha\text{ in radians)}\approx0.11\,(\alpha-\alpha_0)\ \text{per degree}$$

where $\alpha_0$ is the zero-lift angle, negative for a cambered section (about $-2^\circ$ for a section of 2 % camber) and zero for a symmetric one.

A **finite wing** of span $b$ and area $S$ has **aspect ratio** $AR=b^2/S$. The pressure difference between its two surfaces drives air around the wing tips; the resulting trailing vortices cause **induced drag** and reduce the lift slope:

$$C_{D,i}=\frac{C_L^2}{\pi e\,AR},\qquad a=\frac{a_0}{1+a_0/(\pi e\,AR)},\qquad C_D=C_{D,0}+\frac{C_L^2}{\pi e\,AR}$$

with $e\approx0.7$ to $1$ ($e=1$ for an elliptical loading) and $a_0=2\pi$ per radian. Induced drag falls as aspect ratio rises, which is why gliders have long, narrow wings.

### 7.3 Stall

![[3.6-08-airfoil-stall.png|620]]
*Fig. 9. Lift curve of a cambered section: linear rise, a maximum, and a fall after stall. On the right, the separated wake on the upper surface beyond the stall angle.*

Lift increases with angle of attack only until the adverse pressure gradient on the upper surface becomes too steep. At a **stall angle** of about 12 to 18 degrees for typical sections the layer separates over most of the upper surface; lift falls, drag rises sharply and the wing can no longer carry its weight. The maximum lift coefficient $C_{L,max}$ of an unflapped section is about 1.2 to 1.8; high-lift devices (flaps and slats) raise it to 2.5 or more by increasing camber and delaying separation. Level flight needs $L=W$, so the **stall speed** is

$$V_s=\sqrt{\frac{2W}{\rho SC_{L,max}}}$$

> [!tip] Quick fact
> **Stall is separation, not loss of speed.** A wing stalls when its angle of attack exceeds the critical value, at any airspeed. The stall speed is the speed at which $C_{L,max}$ is needed for level flight. The compressor-blade "stall" in turbomachines is the same phenomenon (reduction of lift at high incidence).

> [!example] Worked Example 14. Stall speed, cruise and power of a light aircraft
> An aircraft of mass 1200 kg has wing area 16 m$^2$, aspect ratio 8, $C_{L,max}=1.6$, $C_{D,0}=0.027$ and $e=0.85$. Find the stall speed at sea level ($\rho=1.225$ kg/m$^3$), and at a cruise speed of 55 m/s the lift coefficient, drag, lift-to-drag ratio and power needed.
>
> **Basis:** $W=1200(9.81)=11{,}772$ N; level flight $L=W$.
>
> $V_s=\sqrt{\dfrac{2(11{,}772)}{1.225(16)(1.6)}}=27.4$ m/s (98.6 km/h)
>
> Cruise: $C_L=\dfrac{2W}{\rho V^2S}=\dfrac{2(11{,}772)}{1.225(3025)(16)}=0.397$
>
> $C_{D,i}=\dfrac{0.397^2}{\pi(0.85)(8)}=0.00738$; $C_D=0.027+0.00738=0.03438$
>
> $D=C_D\tfrac12\rho V^2S=0.03438(0.5)(1.225)(3025)(16)=1019$ N
>
> $L/D=0.397/0.03438=11.5$ (check $W/D=11{,}772/1019=11.55$)
>
> Power against drag $=DV=1019(55)=56.1$ kW.
>
> > [!success] Answer
> > $V_s=27.4$ m/s; at cruise $C_L=0.397$, $D=1.02$ kN, $L/D=11.5$, $P=56$ kW (thrust power, before propeller efficiency).

### 7.4 Drag of lifting surfaces

A wing at moderate lift has profile (friction plus form) drag $C_{D,0}$ and induced drag $C_L^2/(\pi eAR)$; the sum is lowest when the two are equal. Because $C_L=2W/(\rho V^2S)$, induced drag **falls** with speed ($\propto1/V^2$) while profile drag rises ($\propto V^2$), which gives a speed of minimum drag.

### 7.5 The Magnus effect

A rotating body in a stream experiences a force normal to the stream. A cylinder of radius $R$ turning at angular speed $\omega$ drags a layer of fluid around with it; on one side the surface motion adds to the stream, on the other it opposes it. The faster side has the lower pressure, and the body is pushed toward it. For an ideal fluid the rotation acts like a vortex of strength $\Gamma=2\pi R^2\omega$, so

$$L'=\rho V\Gamma=2\pi\rho VR^2\omega,\qquad C_L=\frac{L'}{\tfrac12\rho V^2(2R)}=2\pi\frac{\omega R}{V}$$

where $\omega R/V$ is the **spin ratio**. Real cylinders and spheres give less lift than this ideal figure because the wake and separation are not ideal, but the direction and the trend with spin are as shown. This is the **Magnus effect**: a ball with topspin dips, with backspin carries, with sidespin curves; Flettner's rotor ships (1920s) were driven by rotating cylinders turned by the wind.

> [!tip] Quick fact: direction of the Magnus force
> The force acts **toward the side on which the surface moves in the same direction as the flow past the body** (the fast, low-pressure side), as in Fig. 3, where a clockwise spin in a stream from the left lifts the cylinder upward.

> [!example] Worked Example 15. Ideal Magnus force on a rotor
> A rotor of radius 0.25 m and 1 m length spins at 300 rpm in a 10 m/s wind of air at 1.2 kg/m$^3$. Find the circulation, the ideal lift per metre, the spin ratio and the ideal $C_L$.
>
> **Basis:** $\omega=300(2\pi)/60=31.42$ rad/s.
>
> $\Gamma=2\pi R^2\omega=2\pi(0.0625)(31.42)=12.34$ m$^2$/s
>
> $L'=\rho V\Gamma=1.2(10)(12.34)=148$ N per metre of length
>
> Spin ratio $=\omega R/V=31.42(0.25)/10=0.785$; ideal $C_L=2\pi(0.785)=4.93$.
>
> > [!success] Answer
> > $\Gamma=12.3$ m$^2$/s; ideal $L'=148$ N/m; spin ratio 0.785; ideal $C_L=4.93$. Measured values at this spin ratio are lower than the ideal.

---

## 8. Wind load on structures

Wind load on a structure is a drag problem. The **velocity pressure** is the stagnation-pressure term

$$q=\tfrac12\rho V^2$$

and the force on a surface of projected area $A$ normal to the wind is

$$F=C_D\,q\,A,\qquad M=F\,z$$

with $z$ the height of the resultant above the base. Three working forms of $q$:

| Units | Form | Basis |
|---|---|---|
| SI, $V$ in m/s | $q=0.613\,V^2$ Pa | $\tfrac12(1.225)=0.6125$ |
| SI, $V$ in km/h | $q=0.0473\,V^2$ Pa | $0.6125/3.6^2$ |
| English, $V$ in mph | $q=0.00256\,V^2$ lb/ft$^2$ | $\tfrac12(0.002377)(1.4667)^2$ |

For design the wind speed is the code's **basic wind speed** (a 3-second gust at 10 m height); the Philippine structural code (NSCP) modifies the velocity pressure for height, exposure, topography, directionality and importance: $q_z=0.613K_zK_{zt}K_dV^2I$ (N/m$^2$, $V$ in m/s), and the design force is $q$ times a gust factor, a force coefficient (the $C_D$ of the shape) and the area. A board problem normally reduces to $F=C_DqA$ with the given $C_D$, with the gust and exposure factors equal to 1.

![[3.6-09-wind-load-sign.png|420]]
*Fig. 10. Wind load on a sign: the force is the drag on the projected area and acts at its centroid; the base moment is force times height.*

> [!warning] Traps in wind-load problems
> (1) Use the **projected** area normal to the wind: for a tank or pole it is $D\times$height, not the surface area. (2) Convert km/h to m/s before squaring. (3) The resultant of a uniform pressure on a rectangle acts at its centroid; for a pole or chimney that is mid-height. (4) A shielded or leeward surface carries suction as well as pressure; a problem that gives a net $C_D$ has already combined them.

> [!example] Worked Example 16. Wind force and base moment on a billboard
> A billboard 3 m wide and 2 m high is carried at the top of a post so that its centre is 6 m above the ground. Wind speed is 120 km/h and $C_D=1.2$ (gust factor 1.0). Find $q$, the force and the base moment.
>
> **Basis:** $V=120/3.6=33.33$ m/s; $A=3(2)=6$ m$^2$.
>
> $q=0.613(33.33)^2=681$ Pa (with 1.2 kg/m$^3$: 667 Pa, 2 % lower)
>
> $F=C_DqA=1.2(681)(6)=4{,}904$ N
>
> $M=Fz=4{,}904(6)=29{,}424$ N$\cdot$m, ignoring the wind on the post itself.
>
> > [!success] Answer
> > $q=681$ Pa, $F=4.90$ kN, $M=29.4$ kN$\cdot$m. For a 250 km/h typhoon gust, $q=0.613(69.44)^2=2{,}956$ Pa, 4.3 times as much.

---

## 9. Self-checks

> [!question]- 1. In the Navier-Stokes equation, which term is dropped to obtain Bernoulli's equation, and why does Bernoulli fail inside a boundary layer?
> > [!success]- Answer
> > The viscous term $\mu\nabla^2\mathbf V$. Bernoulli applies to frictionless flow (along a streamline, or everywhere if irrotational). Inside the boundary layer and the wake the viscous force is the dominant effect, so the equation does not hold there; it holds in the potential flow outside them.

> [!question]- 2. A plate moves at 2 m/s over a fixed surface with a 4 mm oil film of $\mu=0.2$ Pa$\cdot$s. What is the shear stress, and what happens to it if the gap is doubled?
> > [!success]- Answer
> > $\tau=\mu U/h=0.2(2)/0.004=100$ Pa (Couette, linear profile). Doubling the gap halves the stress to 50 Pa.

> [!question]- 3. The centreline velocity in a laminar pipe flow is 1.2 m/s. What is the mean velocity? What changes in the profile when the flow becomes turbulent?
> > [!success]- Answer
> > $\bar u=u_{max}/2=0.6$ m/s. In turbulent flow the profile is much flatter (fuller), with the mean velocity about 0.8 to 0.85 of the centreline value.

> [!question]- 4. A stream function exists for the flow $u=3y$, $v=0$. Does a velocity potential?
> > [!success]- Answer
> > Yes for $\psi$: $\psi=1.5y^2$ satisfies continuity. No for $\phi$: the vorticity $\partial v/\partial x-\partial u/\partial y=-3\neq0$, so the flow is rotational (it is a simple shear flow).

> [!question]- 5. Why does a thin plate parallel to the flow have lower drag than the same plate normal to it, although its wetted area is the same?
> > [!success]- Answer
> > Parallel, the drag is friction only and the layer stays attached, so $C_D\approx0.001$ to $0.005$ on the plan area. Normal to the flow, the flow separates at the edges and a wide low-pressure wake gives pressure drag with $C_D\approx1.2$ to 2.0 on the frontal area.

> [!question]- 6. Why does the drag of a smooth sphere suddenly fall at $\mathrm{Re}\approx3\times10^5$ although the surface friction has increased?
> > [!success]- Answer
> > The layer on the front becomes turbulent and has more momentum near the wall, so it resists the adverse pressure gradient and separates later (about 120 degrees instead of 80). The wake narrows and the pressure drag, the dominant part, falls by more than the friction drag rises.

> [!question]- 7. Small spheres of the same material fall in two oils; the second has twice the viscosity. If both are in the Stokes regime, what is the ratio of the terminal velocities?
> > [!success]- Answer
> > $V\propto1/\mu$, so the second is half as fast (ignoring the change of oil density in the weight term).

> [!question]- 8. Why does the wing stall, and why is stall at a lower speed with flaps extended?
> > [!success]- Answer
> > Beyond the critical angle of attack the adverse gradient on the upper surface separates the layer; lift collapses. Flaps raise $C_{L,max}$ (more camber, delayed separation), so level flight is possible at lower speed: $V_s\propto1/\sqrt{C_{L,max}}$.

> [!question]- 9. A ball spins clockwise (seen from the side) and moves to the right. Which way does the Magnus force act?
> > [!success]- Answer
> > In the ball's frame the air moves to the left. The top surface of a clockwise-turning ball moves to the right, against the air; the bottom surface moves left, with the air. The faster, lower-pressure side is the bottom, so the force is **downward** (topspin behaviour).

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. Drag force and power from a given $C_D$**

- **Spot it:** "drag force", "wind force on", "power to overcome air resistance", a sphere, cylinder, car, sign, chimney or tank in a stream; a $C_D$ is given or in a table.
- **3-Minute Steps:**
  1. Relative speed in m/s (km/h $\div3.6$; mph $\times0.447$; ft/s $\times0.3048$).
  2. $q=\tfrac12\rho V^2$ (use the density given: 1.2, 1.225 or 0.00234 slug/ft$^3$).
  3. Projected area normal to the flow: sphere $\pi D^2/4$; cylinder $DL$; car and sign, frontal area.
  4. $F=C_DqA$; power $=FV$; moment $=F\times$ height of centroid.
- **Traps and conventions:** wind and ship speed are relative to the fluid; $V$ enters squared (force) and cubed (power); a cylinder's $A=D\times L$, never $\pi DL$; English problems may give $\rho$ as slug/ft$^3$, so the force comes out in lbf.
- **Sanity check:** sphere $C_D\approx0.47$, cylinder 1.2, car 0.3; a car at 100 km/h needs about 9 kW against drag.

**Pattern 2. Terminal velocity or settling**

- **Spot it:** "falling at constant speed", "terminal velocity", "settles", "rises", small particle or drop in a fluid; viscosity given.
- **3-Minute Steps:**
  1. Net weight with buoyancy: $(\rho_s-\rho_f)gV_{sphere}$.
  2. Viscosity given and a very small particle: Stokes, $V=(\rho_s-\rho_f)gD^2/(18\mu)$; check $\mathrm{Re}<1$.
  3. $C_D$ given or a large object: $V=\sqrt{2W_{net}/(\rho_fC_DA)}$; check $\mathrm{Re}>10^3$.
  4. If neither check passes, iterate with $C_D=\tfrac{24}{\mathrm{Re}}(1+0.15\mathrm{Re}^{0.687})$.
- **Traps and conventions:** do not drop buoyancy in a liquid; Stokes velocity $\propto D^2$ and $\propto1/\mu$; the Newton regime ignores viscosity.
- **Sanity check:** the Reynolds number of the answer must fall in the regime used.

**Pattern 3. Boundary layer on a flat plate**

- **Spot it:** "boundary layer", "plate parallel to the stream", "thickness at the trailing edge", "skin friction", $1.328/\sqrt{\mathrm{Re}}$, Blasius.
- **3-Minute Steps:**
  1. $\mathrm{Re}_L=UL/\nu$; below $5\times10^5$ laminar, above it turbulent or mixed.
  2. Laminar: $\delta=5x/\sqrt{\mathrm{Re}_x}$ (4.91 exact), $C_D=1.328/\sqrt{\mathrm{Re}_L}$.
  3. Turbulent: $\delta=0.37x/\mathrm{Re}_x^{0.2}$, $C_D=0.074/\mathrm{Re}_L^{0.2}$ (to $10^7$); Schlichting above.
  4. $D=C_D\tfrac12\rho U^2wL$ **per side**; double it if both sides are wetted.
- **Traps and conventions:** the critical $\mathrm{Re}$ is $5\times10^5$ for a plate, 2000 for a pipe; $C_D$ is based on plan area; viscosity in $\mu$ or $\nu$ (do not mix); local $C_f$ is half the average.
- **Sanity check:** laminar $\delta/x$ is under 1 %; the turbulent layer is thicker than the laminar one at the same $x$.

**Pattern 4. Lift, stall and aircraft**

- **Spot it:** "lift coefficient", "wing area", "stall speed", "weight supported", "aspect ratio".
- **3-Minute Steps:**
  1. Level flight: $L=W=C_L\tfrac12\rho V^2S$.
  2. Stall speed: $V_s=\sqrt{2W/(\rho SC_{L,max})}$.
  3. Drag: $C_D=C_{D,0}+C_L^2/(\pi eAR)$, $AR=b^2/S$; $P=DV$.
- **Traps and conventions:** area is the **plan area** of the wing, not frontal; mass to weight with $g$; speed in m/s; $L/D=C_L/C_D=W/D$ in level flight.
- **Sanity check:** a light aircraft has $L/D$ about 10 to 15 and a stall speed of 25 to 30 m/s.

**Pattern 5. Plates, films and laminar pipe flow (Couette and Poiseuille)**

- **Spot it:** "linear velocity profile", "film of oil", "sliding block", "piston in cylinder", "laminar flow in a pipe", pressure drop for oil.
- **3-Minute Steps:**
  1. Film: $\tau=\mu U/h$, $F=\tau A$; a sliding block at steady speed has $F=mg\sin\theta$.
  2. Pipe: $\mathrm{Re}=\rho\bar uD/\mu<2000$; $\Delta p=32\mu L\bar u/D^2$ ($f=64/\mathrm{Re}$).
  3. Flow from pressure drop: $Q=\pi D^4\Delta p/(128\mu L)$.
- **Traps and conventions:** poise (0.1 Pa$\cdot$s) and centipoise (0.001 Pa$\cdot$s); the gap in metres; $\bar u=u_{max}/2$ in a pipe; for a piston, $h$ is the **radial** clearance.
- **Sanity check:** halving the diameter at fixed $\Delta p$ cuts $Q$ to 1/16.

**Pattern 6. Conceptual items**

- **Spot it:** "pressure drag results from", "terminal velocity varies as", "streamlining", "drag crisis", "Magnus", "stall".

| The stem says | The key is |
|---|---|
| Pressure (form) drag results from | the **wake** (separation) |
| Drag equals weight, speed constant | **terminal velocity** |
| Small sphere in viscous fluid, terminal velocity varies as | **inverse of viscosity** |
| Force perpendicular to the free stream | **lift** |
| Ideal fluid, steady flow, drag on a body | **zero** (d'Alembert's paradox, not a real drag form) |
| Reduction of lift at high angle of incidence | **stall** |
| Rotating cylinder or ball in a stream, sideways force | **Magnus effect** |
| Drag coefficient of a sphere depends on all except | the **unit system** |

## Appendix A. Formula sheet

| Quantity | Relation |
|---|---|
| Reynolds number | $\mathrm{Re}=\rho VL/\mu=VL/\nu$ |
| Couette flow | $u=Uy/h$; $\tau=\mu U/h$ |
| Plane Poiseuille | $u_{max}=\dfrac{h^2}{8\mu}\dfrac{\Delta p}{L}$; $\bar u=\tfrac23u_{max}$; $q=\dfrac{h^3\Delta p}{12\mu L}$ |
| Pipe, laminar | $\Delta p=\dfrac{32\mu L\bar u}{D^2}$; $Q=\dfrac{\pi D^4\Delta p}{128\mu L}$; $\bar u=\tfrac12u_{max}$; $\tau_w=\dfrac{8\mu\bar u}{D}$; $f=\dfrac{64}{\mathrm{Re}}$ |
| Stream function | $u=\partial\psi/\partial y$, $v=-\partial\psi/\partial x$; $q=\Delta\psi$ |
| Potential | $u=\partial\phi/\partial x$, $v=\partial\phi/\partial y$; $\nabla^2\phi=\nabla^2\psi=0$ |
| Cylinder, potential flow | $v_\theta=2U\sin\theta$; $C_p=1-4\sin^2\theta$ |
| Blasius, laminar plate | $\delta=4.91x/\sqrt{\mathrm{Re}_x}$; $\delta^*=1.721x/\sqrt{\mathrm{Re}_x}$; $\theta=0.664x/\sqrt{\mathrm{Re}_x}$; $C_{f,x}=0.664/\sqrt{\mathrm{Re}_x}$; $C_D=1.328/\sqrt{\mathrm{Re}_L}$ |
| Thicknesses | $\delta^*=\int(1-u/U)dy$; $\theta=\int(u/U)(1-u/U)dy$; $H=\delta^*/\theta$ (2.59 Blasius) |
| Momentum integral | $\tau_w=\rho U^2d\theta/dx$; $D=\rho U^2\theta_Lw$ |
| Turbulent plate | $\delta=0.37x/\mathrm{Re}_x^{1/5}$; $C_{f,x}=0.0592/\mathrm{Re}_x^{1/5}$; $C_D=0.074/\mathrm{Re}_L^{1/5}$ ($5\times10^5$ to $10^7$) |
| Mixed layer | $C_D=0.074/\mathrm{Re}_L^{1/5}-1742/\mathrm{Re}_L$ |
| Long smooth plate | $C_D=0.455/(\log_{10}\mathrm{Re}_L)^{2.58}$ ($10^7$ to $10^9$) |
| Transition | $\mathrm{Re}_{x,cr}\approx5\times10^5$ (flat plate) |
| Drag | $F_D=C_D\tfrac12\rho V^2A$; power $=F_DV$ |
| Stokes law | $F_D=3\pi\mu VD$; $C_D=24/\mathrm{Re}$ ($\mathrm{Re}<1$) |
| Sphere, intermediate | $C_D=\dfrac{24}{\mathrm{Re}}(1+0.15\mathrm{Re}^{0.687})$ ($\mathrm{Re}<800$) |
| Terminal velocity | Stokes: $\dfrac{(\rho_s-\rho_f)gD^2}{18\mu}$; Newton: $\sqrt{\dfrac{4gD(\rho_s-\rho_f)}{3\rho_fC_D}}$ |
| Vortex shedding | $f=\mathrm{St}V/D$, $\mathrm{St}\approx0.2$ |
| Lift | $F_L=C_L\tfrac12\rho V^2S$; $C_L\approx2\pi(\alpha-\alpha_0)$ (thin airfoil, radians) |
| Finite wing | $AR=b^2/S$; $C_{D,i}=C_L^2/(\pi eAR)$; $a=a_0/(1+a_0/\pi eAR)$ |
| Stall speed | $V_s=\sqrt{2W/(\rho SC_{L,max})}$ |
| Kutta-Joukowski | $L'=\rho V\Gamma$; Magnus cylinder $\Gamma=2\pi R^2\omega$ |
| Wind load | $q=\tfrac12\rho V^2=0.613V^2$ Pa ($V$ in m/s); $F=C_DqA$; $M=Fz$ |

## Appendix B. Board traps

1. **Relative velocity.** Drag uses the speed relative to the fluid; headwind adds, tailwind subtracts.
2. **Reference area.** Frontal area for blunt bodies; plan area for plates and wings; a cylinder across the flow is $D\times L$.
3. **Speed units.** km/h to m/s before squaring; mph and ft/s in English problems.
4. **Air density.** 1.2, 1.204, 1.225 kg/m$^3$ and 0.00234 or 0.002377 slug/ft$^3$ all appear; answers differ by 2 %. Use what the problem gives; with none, 1.225 for standard sea level or 1.2 for 20 deg C.[^rho-air]
5. **Gravity.** 9.81 or 9.807 m/s$^2$ changes terminal velocity by 0.03 %; irrelevant unless the choices are very close.
6. **Critical Reynolds number.** 5 x 10$^5$ for a flat plate; 2000 for a pipe. Do not swap.
7. **Per side.** Flat-plate $C_D$ is for one side; a plate in a stream has two.
8. **Blasius 4.91 against 5.0.** Both are used; 5.0 is the rounded value. With a close choice list use the one the problem's source uses.
9. **Stokes law only below Re = 1.** Check, then iterate if needed.
10. **Buoyancy in terminal velocity.** Keep $\rho_s-\rho_f$ in a liquid; ignore $\rho_f$ in a gas.
11. **Mean against maximum velocity.** 1/2 in a pipe, 2/3 between plates.
12. **Drag crisis is a drop, not a rise.** Turbulence in the layer lowers sphere and cylinder drag.[^cd-values]
13. **Stall is an angle.** Not a speed; the stall speed depends on weight and $C_{L,max}$.
14. **Magnus direction.** Toward the side where the surface moves with the flow.
15. **Potential flow gives no drag.** d'Alembert's paradox: drag arises from friction and separation.
16. **Wind speed to pressure.** $q=0.613V^2$ with $V$ in m/s; $0.0473V^2$ with $V$ in km/h; not a factor of 3.6.

## Appendix C. Source index

Page numbers were not checked in the cloud: the main textbook (Hibbeler, *Fluid Mechanics in SI Units*, 2nd ed., 2021) was not available there, so it is cited by chapter and section only, from the standard layout of the book. The same applies to Cengel and Cimbala.

| Source | Where | Used in |
|---|---|---|
| Hibbeler, *Fluid Mechanics in SI Units*, 2nd ed. | Ch. 6 differential fluid flow (Navier-Stokes, stream function, potential flow); Ch. 9 viscous flow over exterior surfaces (boundary layer, drag, lift) | 1 to 8 |
| Cengel and Cimbala, *Fluid Mechanics: Fundamentals and Applications* | Ch. 9 differential analysis (Navier-Stokes, Couette, Poiseuille, stream function); Ch. 10 approximate solutions (boundary layer, Blasius, momentum integral); Ch. 11 flow over bodies (drag, lift, drag crisis) | 1 to 7 |
| PIPE Reviewer, Day 5 lesson | pp. 61-64: drag-force definition $F_D=\tfrac12\rho V^2AC_D$ and the two drag Examples (sphere and cylinder in air); Reynolds-number limits for pipes on pp. 35-36 | 4.2, 8, Appendix B |
| NSCP (National Structural Code of the Philippines) | wind velocity pressure $q_z=0.613K_zK_{zt}K_dV^2I$, quoted from memory of the 2015 edition (Chapter 2, wind loads); section not checked | 8 |

**Other sources.** Typical coefficients (Section 4.2 quick fact, stall angles, $C_{L,max}$, Strouhal number, drag-crisis range) are standard textbook values, not tied to a page. Every worked number was recomputed in Python (`calc.py` in the work folder).

[^rho-air]: The PIPE Reviewer drag Examples take air as 0.00234 slug/ft$^3$ (English) and 1.225 kg/m$^3$ (SI). The 20 deg C value is 1.204 kg/m$^3$. Textbook physics prevails; the board value is whatever the problem states.

[^cd-values]: The sphere falls to about 0.1 to 0.2 and the cylinder to about 0.3 to 0.5 beyond $\mathrm{Re}\approx3\times10^5$; the exact figure depends on roughness and free-stream turbulence, and the cylinder curve in Fig. 6 is approximate.
