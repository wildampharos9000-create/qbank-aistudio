---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Machine Elements
topic: "Mechanisms & kinematics of machinery"
subtopic:
  - Kinematic fundamentals
  - Linkages
concepts:
  - Vector-loop position analysis, Freudenstein equation
  - Transmission angle, toggle positions, mechanical advantage
  - Velocity polygons, instantaneous centers, Aronhold-Kennedy theorem
  - Acceleration polygons, Coriolis component, slotted link
  - Slider-crank piston displacement, velocity and acceleration, n = L/r
sources:
  - "Norton, Design of Machinery (position, velocity and acceleration analysis; chapter numbers not checked)"
  - "Myszka, Machines and Mechanisms (position, velocity and acceleration chapters)"
  - "Uicker, Pennock and Shigley, Theory of Machines and Mechanisms (displacement, velocity and acceleration chapters)"
  - "Khurmi and Gupta, Theory of Machines (velocity and acceleration in mechanisms)"
  - "Francis, MDSP Practice Problems 1, No. 48 to 52"
status: unread
board-subject: MD
tags:
  - kinematics-of-machinery
  - four-bar
  - slider-crank
  - instantaneous-center
semester: 3rd Year - 2nd Semester
needs:
  - "[[Mechanisms, Linkages and Mobility]]"
  - "[[Kinematics of particles]]"
---

# Position, Velocity and Acceleration Analysis

> [!abstract] Overview
> - **Sections 1 to 4, position:** vector loops with complex exponentials, the four-bar solved graphically and by the Freudenstein equation, transmission angle, toggle positions, mechanical advantage, and the slider-crank with its offset variant.
> - **Sections 5 to 7, velocity:** the relative-velocity polygon and velocity image, instantaneous centers ($N=n(n-1)/2$, Aronhold-Kennedy theorem, velocity ratios, rolling contact), and differentiation of the loop.
> - **Sections 8 to 10, acceleration:** normal and tangential components, the acceleration polygon, the Coriolis component of a slotted link, quick-return ratios, and the analytical second derivative.
> - **Section 11:** slider-crank piston displacement, velocity and acceleration, exact and with the $n=L/r$ approximation (used in [[Force Analysis, Balancing and Flywheels]] for inertia forces and balancing).
> - **Worked examples:** twelve, every number recomputed in Python. **Solving Guide:** eight problem patterns, then Appendix A (formulas), B (traps) and C (sources).

**Sources.** Robert L. Norton, *Design of Machinery*; Robert L. Myszka, *Machines and Mechanisms*; Uicker, Pennock and Shigley, *Theory of Machines and Mechanisms*; Khurmi and Gupta, *Theory of Machines*; each cited by chapter topic, for example *(Norton, position analysis)*. Review items: Engr. Jose R. Francisco, *Machine Design/Shop Practice Trivia*, cited *(Francis, No. n)*. Symbols follow Norton: link 1 ground, 2 input crank, 3 coupler, 4 output; lengths $a,b,c,d$; angles $\theta_2,\theta_3,\theta_4$ counterclockwise from the ground line.

**How to read this pack.** Sections 1 to 4 are geometry. Sections 5 to 10 give the velocity and acceleration methods in board order: polygon, instantaneous center, derivative of the loop. One four-bar ($a=40$, $b=90$, $c=70$, $d=100$ mm, $\theta_2=60^\circ$, $\omega_2=10$ rad/s) runs through Sections 2 to 10, so one set of numbers is checked three ways. Section 11 is the part most often asked numerically.

**Assumed background.** Vectors and the complex plane ([[Force Vectors and Particle Equilibrium]]; [[Dynamics of Rigid Bodies Overview]] for rigid-body dynamics), and links, joints, mobility and the Grashof classification of [[Mechanisms, Linkages and Mobility]], whose names are used here without repeating them. Cams are in [[Cams and Followers]], gears in [[Gears and Gear Trains]], and the forces, balancing and flywheels that follow from these accelerations in [[Force Analysis, Balancing and Flywheels]].

---

## 1. The vector-loop method

> [!info] Kinematic analysis
> **Kinematic analysis** finds the positions, velocities and accelerations of the links and points of a mechanism from its geometry and the motion of the input link, without regard to forces. **Position analysis** gives the angles and coordinates; **velocity analysis** the first time derivatives; **acceleration analysis** the second. Each stage uses the result of the one before.
>
> *(Norton, position analysis; Khurmi and Gupta, velocity and acceleration in mechanisms)*

A planar linkage is a closed chain, so the links form a closed polygon. Each link is a vector $r\,e^{j\theta}$, and the vectors sum to zero around the loop. The one complex equation is two real equations. A four-bar has two unknown angles ($\theta_3$, $\theta_4$) for a given $\theta_2$, so it can be solved. Taking the path from $O_2$ through $A$ to $B$ and back through $O_4$ (Figure 1):

$$a\,e^{j\theta_2}+b\,e^{j\theta_3}-c\,e^{j\theta_4}-d=0$$

![[8.2-01-fourbar-vector-loop.png|520]]
*Four-bar vector loop with Norton's link names and angles, drawn at $\theta_2=60^\circ$ for $a=40$, $b=90$, $c=70$, $d=100$ mm. Source: Norton, position analysis.*

> [!tip] Quick fact
> **Differentiating a rotating vector** is multiplication by $j$ times the angular rate. For $\mathbf{R}=r\,e^{j\theta}$ with $r$ constant:
> - Velocity: $\dot{\mathbf R}=j\omega\,r\,e^{j\theta}$, magnitude $r\omega$, perpendicular to $\mathbf R$, turned $90^\circ$ counterclockwise for $\omega>0$.
> - Acceleration: $\ddot{\mathbf R}=(j\alpha-\omega^2)\,r\,e^{j\theta}$: a **tangential** part $r\alpha$ perpendicular to $\mathbf R$ and a **normal** part $r\omega^2$ directed from the point toward the center of rotation.

Position analysis solves the loop for the angles; differentiating once gives the velocity equation, linear in the unknown angular velocities; differentiating again gives the acceleration equation, linear in the angular accelerations.

> [!note] Sign convention used throughout
> Angles are counterclockwise from the positive $x$ axis; the ground link $O_2O_4$ lies along $+x$ with $O_2$ at the origin; $\omega$ and $\alpha$ are positive counterclockwise. A calculator in degrees mode is assumed for angle functions; $\omega$ is in rad/s, and rpm converts as $\omega=2\pi N/60$.

---

## 2. Position analysis of the four-bar

### 2.1 Graphical layout

1. Draw the ground link $O_2O_4$ to scale and the crank $O_2A$ at the angle $\theta_2$.
2. Strike an arc of radius $b$ about $A$ and an arc of radius $c$ about $O_4$.
3. The arcs meet at two points, each a position of pin $B$. Join $AB$ and $O_4B$ and read $\theta_3$, $\theta_4$ with a protractor.

The two intersections are the **two assembly circuits**: open and crossed. The mechanism cannot pass from one to the other without disassembly, unless it goes through a toggle position (Section 3). If the arcs do not meet, the linkage cannot be assembled at that $\theta_2$.

![[8.2-02-fourbar-circuits-and-output-angle.png|700]]
*Left, open (solid) and crossed (dashed) circuits at $\theta_2=60^\circ$. Right, $\theta_4$ against $\theta_2$ for both; dotted lines mark the toggle positions of Section 3. Computed from Equation 2.3. Source: Norton, position analysis.*

### 2.2 Analytical solution, the Freudenstein equation

The real and imaginary parts of the loop are

$$a\cos\theta_2+b\cos\theta_3=d+c\cos\theta_4\qquad a\sin\theta_2+b\sin\theta_3=c\sin\theta_4$$

Moving the $a$ terms across, squaring and adding removes $\theta_3$ ($\cos^2\theta_3+\sin^2\theta_3=1$):

$$b^2=a^2+c^2+d^2+2cd\cos\theta_4-2ad\cos\theta_2-2ac\cos(\theta_2-\theta_4)$$

Dividing by $2ac$ gives the **Freudenstein equation**, a direct relation between input and output angles:

$$K_1\cos\theta_4-K_2\cos\theta_2+K_3=\cos(\theta_2-\theta_4)\qquad(2.1)$$

$$K_1=\frac{d}{a},\quad K_2=\frac{d}{c},\quad K_3=\frac{a^2-b^2+c^2+d^2}{2ac}\qquad(2.2)$$

With $t=\tan(\theta_4/2)$, $\cos\theta_4=(1-t^2)/(1+t^2)$ and $\sin\theta_4=2t/(1+t^2)$ turn Equation 2.1 into $At^2+Bt+C=0$:

$$A=\cos\theta_2-K_1-K_2\cos\theta_2+K_3,\quad B=-2\sin\theta_2,\quad C=K_1-(K_2+1)\cos\theta_2+K_3$$

$$\theta_4=2\arctan\frac{-B\pm\sqrt{B^2-4AC}}{2A}\qquad(2.3)$$

The two roots are the two circuits: with Figure 1's layout the minus sign gives the open circuit, the plus sign the crossed. A negative discriminant means the mechanism cannot be assembled at that $\theta_2$. The coupler angle follows from the loop, with a two-argument arctangent:

$$\theta_3=\operatorname{atan2}\left(c\sin\theta_4-a\sin\theta_2,\;d+c\cos\theta_4-a\cos\theta_2\right)\qquad(2.4)$$

> [!tip] Quick fact
> - The four-bar position problem has **two solutions** for each $\theta_2$ (open and crossed), or none.
> - A **Grashof** four-bar (shortest plus longest $\le$ sum of the other two; see [[Mechanisms, Linkages and Mobility]]) with the shortest link as crank turns fully, passes its two toggle positions under the crank's own drive, and stays on one circuit. *(Norton, position analysis; Francis, No. 48 to 51 for the Grashof terms)*

> [!example] Worked Example 1. Four-bar position by the closed form
> Ground $d=100$ mm, crank $a=40$ mm, coupler $b=90$ mm, rocker $c=70$ mm. Find $\theta_3$ and $\theta_4$ (open circuit) at $\theta_2=60^\circ$. *(Dimensions chosen for this pack; method from Norton, position analysis.)*
>
> **Basis.** $a+d=140<b+c=160$: a crank-rocker. $\cos60^\circ=0.5$, $\sin60^\circ=0.8660$.
>
> **Constants.** $K_1=100/40=2.5$; $K_2=100/70=1.4286$; $K_3=(1600-8100+4900+10000)/5600=1.5$
>
> **Quadratic.** $A=0.5-2.5-1.4286(0.5)+1.5=-1.2143$; $B=-1.7321$; $C=2.5-2.4286(0.5)+1.5=2.7857$
>
> $B^2-4AC=3.0000+13.5306=16.5306$, root $4.0658$
>
> **Roots.** Open: $t=(1.7321-4.0658)/(-2.4286)=0.9609$, $\theta_4=2(43.86^\circ)=87.72^\circ$. Crossed: $t=(1.7321+4.0658)/(-2.4286)=-2.3873$, $\theta_4=2(-67.27^\circ)=225.46^\circ$.
>
> **Pins (open).** $A=(20.00,\ 34.64)$ mm; $B=(100+70\cos87.72^\circ,\ 70\sin87.72^\circ)=(102.79,\ 69.94)$ mm; $\theta_3=\operatorname{atan2}(35.30,\ 82.79)=23.10^\circ$.
>
> **Check.** $|AB|=\sqrt{82.79^2+35.30^2}=90.00$ mm $=b$.
>
> > [!success] Answer
> > Open: $\theta_3=23.10^\circ$, $\theta_4=87.72^\circ$, $B=(102.79,\,69.94)$ mm. Crossed: $\theta_4=225.46^\circ$, $\theta_3=290.08^\circ$.

---

## 3. Transmission angle, toggle positions and mechanical advantage

### 3.1 Transmission angle

> [!info] Transmission angle
> The **transmission angle** $\mu$ is the acute (or right) angle between the coupler and the output link, the angle at pin $B$ of triangle $ABO_4$. A coupler force $F$ gives a useful component $F\sin\mu$ perpendicular to the rocker and a wasted component $F\cos\mu$ along it, so $\mu$ near $90^\circ$ transmits best.
>
> Formula: $\cos\angle ABO_4=\dfrac{b^2+c^2-d^2-a^2+2ad\cos\theta_2}{2bc}$
>
> Rule of thumb: keep $\mu\ge40^\circ$ at every position of a loaded mechanism.
>
> *(Norton, position analysis; Uicker, Pennock and Shigley, transmission angle)*[^mu-def]

The formula equates two expressions for the diagonal $\overline{AO_4}^2$: $a^2+d^2-2ad\cos\theta_2$ (triangle $O_2AO_4$) and $b^2+c^2-2bc\cos\angle ABO_4$ (triangle $ABO_4$). Its extremes occur at $\theta_2=0$ and $180^\circ$, so for a crank-rocker the minimum transmission angle is at one of these two.

![[8.2-03-transmission-angle.png|700]]
*Left, transmission angle of the example four-bar over a crank turn; the minimum is at $\theta_2=0$. Right, the two skeleton positions where $\angle ABO_4$ is extreme. Computed from the formula above.*

> [!example] Worked Example 2. Transmission angle of a crank-rocker
> For the four-bar of Worked Example 1 find $\mu$ at $\theta_2=0$ and $180^\circ$ and the minimum over a crank turn. *(Method from Norton, position analysis.)*
>
> **At $\theta_2=0$.** $\cos\angle ABO_4=(8100+4900-10000-1600+8000)/12600=9400/12600=0.7460$, so $\mu=41.75^\circ$.
>
> **At $\theta_2=180^\circ$.** $\cos\angle ABO_4=(13000-11600-8000)/12600=-0.5238$, $\angle ABO_4=121.59^\circ$, so $\mu=180^\circ-121.59^\circ=58.41^\circ$.
>
> **Minimum.** $41.75^\circ$ at $\theta_2=0$; a $1^\circ$ scan finds nothing smaller (Figure 3 peaks at $90^\circ$ near $\theta_2=100^\circ$ and $260^\circ$).
>
> > [!success] Answer
> > $\mu_{\min}=41.75^\circ$ at $\theta_2=0$, just above the $40^\circ$ guideline; $58.41^\circ$ at $\theta_2=180^\circ$.

### 3.2 Toggle and dead-center positions

> [!info] Toggle position
> A **toggle position** (change point or dead-center position) is one in which two links are collinear. The force in one link then has no moment arm about the pivot of the other, so no torque passes through the pair and the driven link is momentarily at rest at the end of its travel.

**Crank-rocker with the crank as driver.** The two extreme rocker positions are the toggle positions, with crank and coupler collinear: extended ($|O_2B|=a+b$) and folded ($|O_2B|=b-a$). Each gives a triangle $O_2O_4B$ with sides $d$, $c$, $|O_2B|$, so $\theta_2$, $\theta_4$ and the rocker swing $\psi$ follow from the law of cosines (Figure 4).

![[8.2-04-toggle-positions.png|760]]
*Extended (left, $\theta_2=32.20^\circ$) and folded (middle, $\theta_2=220.54^\circ$) toggle positions of the example crank-rocker, and the rocker swing between them (right). Computed from the law of cosines. Source: Norton, position analysis.*

**Slider-crank, or a rocker as driver.** If the output link drives (a piston on the power stroke), crank and connecting rod are collinear at the stroke ends and the driver's force has no moment about the crank pivot. A flywheel or a second cylinder carries the crank through. The same condition gives the stroke limits of Section 4.

> [!example] Worked Example 3. Toggle positions, rocker swing and time ratio
> For the four-bar of Worked Example 1 find the crank angles at the toggle positions, the rocker swing and the forward-to-return time ratio at constant crank speed. *(Method from Norton, position analysis.)*
>
> **Extended, $|O_2B|=130$ mm.** $\theta_2=\arccos\dfrac{100^2+130^2-70^2}{2(100)(130)}=\arccos0.8462=32.20^\circ$. At $O_4$: $\arccos\dfrac{70^2+100^2-130^2}{2(70)(100)}=\arccos(-0.1429)=98.21^\circ$, so $\theta_4=180^\circ-98.21^\circ=81.79^\circ$.
>
> **Folded, $|O_2B|=50$ mm.** $\arccos\dfrac{100^2+50^2-70^2}{2(100)(50)}=\arccos0.76=40.54^\circ$, and the crank points away from $B$: $\theta_2=220.54^\circ$. At $O_4$: $\arccos\dfrac{4900+10000-2500}{14000}=27.66^\circ$, so $\theta_4=152.34^\circ$.
>
> **Swing and ratio.** $\psi=152.34^\circ-81.79^\circ=70.55^\circ$. Crank angle for the forward swing: $220.54^\circ-32.20^\circ=188.33^\circ$; for the return: $171.67^\circ$. Time ratio $188.33/171.67=1.097$; the two crank lines differ by $\beta=8.33^\circ$.
>
> **Check.** Equation 2.3 at $\theta_2=32.20^\circ$ and $220.54^\circ$ returns $81.79^\circ$ and $152.34^\circ$; a scan of $\theta_4$ over a full turn finds the same extremes.
>
> > [!success] Answer
> > Toggles at $\theta_2=32.20^\circ$ and $220.54^\circ$; $\psi=70.55^\circ$; time ratio $1.097:1$.

### 3.3 Mechanical advantage

> [!info] Mechanical advantage of a linkage
> The **mechanical advantage** is the ratio of output torque to input torque. With no friction, $T_2\omega_2=T_4\omega_4$, so
>
> $$\mathrm{MA}=\frac{T_4}{T_2}=\frac{\omega_2}{\omega_4}=\frac{c\sin\mu}{a\sin\gamma}$$
>
> where $\gamma$ is the angle between crank and coupler (sines taken positive). The last form follows from Equation 7.1.
>
> *(Norton, velocity analysis; Uicker, Pennock and Shigley, mechanical advantage)*

$\sin\gamma$ in the denominator makes MA rise without limit as crank and coupler approach collinear, which a **toggle clamp** uses: a small hand force closes a large one. A small $\sin\mu$ drives MA to zero: the coupler delivers almost no torque to the output. A loaded mechanism is therefore kept away from both ends.

![[8.2-15-mechanical-advantage.png|520]]
*Mechanical advantage $\omega_2/\omega_4$ of the example crank-rocker over a crank turn; unbounded at the toggle positions, changing sign where the rocker reverses. Computed from Equation 7.1.*

> [!example] Worked Example 4. Mechanical advantage at $\theta_2=60^\circ$
> For the four-bar of Worked Example 1 at $\theta_2=60^\circ$ (open) find MA and the output torque for $T_2=20$ N·m, friction neglected. *(Method from Norton, velocity analysis.)*
>
> $\gamma=\theta_2-\theta_3=60^\circ-23.10^\circ=36.90^\circ$, $\sin\gamma=0.6005$
>
> $\mu=\theta_4-\theta_3=87.72^\circ-23.10^\circ=64.62^\circ$, $\sin\mu=0.9035$
>
> $\mathrm{MA}=\dfrac{70(0.9035)}{40(0.6005)}=\dfrac{63.25}{24.02}=2.633$; $T_4=2.633(20)=52.66$ N·m
>
> **Check.** Worked Example 6 gives $\omega_4=3.798$ rad/s for $\omega_2=10$ rad/s: $\omega_2/\omega_4=2.633$.
>
> > [!success] Answer
> > $\mathrm{MA}=2.63$; $T_4=52.7$ N·m (the output turns $2.63$ times slower).

---

## 4. Position analysis of the slider-crank

> [!info] Slider-crank
> The **slider-crank** is a four-bar whose output link is a slider on a straight guide: crank $r$ (link 2) about $O_2$, connecting rod $L$ (link 3) from crank pin $A$ to slider pin $B$, slider (link 4) on the ground. In an **in-line** slider-crank the line of stroke passes through $O_2$; in an **offset** one it lies a distance $e$ from $O_2$. The ratio $n=L/r$ is typically $3$ to $5$ in engines.
>
> *(Norton, position analysis; Khurmi and Gupta, velocity and acceleration in mechanisms)*

### 4.1 In-line slider-crank

With the slider on the $x$ axis through $O_2$ and $\theta$ measured from the line of stroke (Figure 5), the height of $A$ is the same by crank and rod, and $x$ is the sum of the two projections:

$$L\sin\phi=r\sin\theta\ \Rightarrow\ \sin\phi=\frac{\sin\theta}{n}$$

$$x=r\cos\theta+L\cos\phi=r\cos\theta+\sqrt{L^2-r^2\sin^2\theta}\qquad(4.1)$$

![[8.2-05-slider-crank-geometry.png|560]]
*In-line slider-crank, $r=60$, $L=240$ mm ($n=4$), $\theta=40^\circ$. The stroke limits $x=L-r=180$ mm and $x=L+r=300$ mm are the inner and outer dead centers. Source: Norton, position analysis.*

The slider is at an extreme when crank and rod are collinear: $x=L+r$ at $\theta=0$ (**outer dead center**) and $x=L-r$ at $\theta=180^\circ$ (**inner dead center**). The stroke is

$$s=(L+r)-(L-r)=2r\qquad(4.2)$$

> [!tip] Quick fact
> - **Stroke of an in-line slider-crank $=2\times$ crank length**, whatever the rod length. A $4$ in. stroke needs a $2$ in. crank.
> - At the dead centers the slider velocity and the crank torque from a slider force are both zero (Section 3.2).
> - **Graphical layout:** draw the crank at $\theta$, strike an arc of radius $L$ from $A$, and take its intersection with the slide line.

### 4.2 Offset slider-crank and time ratio

If the slide line is the line $y=e$ above $O_2$, then $L\sin\phi=r\sin\theta-e$ and

$$x=r\cos\theta+\sqrt{L^2-(r\sin\theta-e)^2}\qquad(4.3)$$

The extremes are at $\overline{O_2B}=L\pm r$, so the horizontal distances from $O_2$ are $\sqrt{(L\pm r)^2-e^2}$ and the stroke is

$$s=\sqrt{(L+r)^2-e^2}-\sqrt{(L-r)^2-e^2}\qquad(4.4)$$

which exceeds $2r$ when $e\neq0$. The two collinear lines through $O_2$ are no longer $180^\circ$ apart; they differ by

$$\alpha=\arcsin\frac{e}{L-r}-\arcsin\frac{e}{L+r}\qquad(4.5)$$

so the crank takes $180^\circ+\alpha$ for one stroke and $180^\circ-\alpha$ for the other. At constant crank speed the **time ratio** is

$$Q=\frac{180^\circ+\alpha}{180^\circ-\alpha}\qquad(4.6)$$

An in-line slider-crank has $\alpha=0$ and $Q=1$.

> [!example] Worked Example 5. Offset slider-crank stroke and time ratio
> Crank $r=50$ mm, rod $L=150$ mm, offset $e=40$ mm. Find the stroke and time ratio. *(Dimensions chosen for this pack; Norton, position analysis.)*
>
> $\sqrt{200^2-40^2}=195.96$ mm; $\sqrt{100^2-40^2}=91.65$ mm; $s=195.96-91.65=104.31$ mm ($4.3\%$ above $2r=100$ mm)
>
> $\alpha=\arcsin(40/100)-\arcsin(40/200)=23.58^\circ-11.54^\circ=12.04^\circ$
>
> $Q=(180+12.04)/(180-12.04)=192.04/167.96=1.143$
>
> **Check.** A scan of Equation 4.3 gives $x_{\max}=195.96$ mm at $\theta=11.54^\circ$ and $x_{\min}=91.65$ mm at $203.58^\circ$, a turn of $192.04^\circ$ one way and $167.96^\circ$ back.
>
> > [!success] Answer
> > $s=104.3$ mm; $\alpha=12.04^\circ$; $Q=1.143$.

---

## 5. Velocity analysis by the relative-velocity method

### 5.1 The equation and the polygon

Two points $A$ and $B$ of one rigid link move as if the link rotated about $A$:

$$\mathbf v_B=\mathbf v_A+\mathbf v_{B/A}\qquad v_{B/A}=\omega\,\overline{AB}\ \ \text{perpendicular to }AB$$

For the four-bar $\mathbf v_A$ is known ($a\omega_2$, perpendicular to $O_2A$), $\mathbf v_{B/A}$ is perpendicular to $AB$, and $\mathbf v_B$ is perpendicular to $O_4B$. One known vector and two known directions close a triangle, the **velocity polygon**.

> [!tip] Quick fact
> - Fixed pins ($O_2$, $O_4$) have zero velocity and plot at the **pole** $o$.
> - A vector from the pole to a letter is an **absolute** velocity; a vector between two letters is a **relative** velocity ($\overline{ab}=\mathbf v_{B/A}$).
> - Each polygon line is **perpendicular to its link**. $\omega=$ relative velocity $\div$ link length; the sense comes from placing the vector at the point named last.
> - $v=\omega\times$ distance to the instantaneous center for every point of a link (Section 6). *(Khurmi and Gupta, velocity in mechanisms)*

**Procedure.** (1) Choose a scale and compute $v_A=a\omega_2$. (2) From $o$ draw $\overline{oa}$ perpendicular to $O_2A$, in the sense of $\omega_2$. (3) From $a$ draw a line perpendicular to $AB$. (4) From $o$ draw a line perpendicular to $O_4B$; the lines meet at $b$. (5) $\omega_4=\overline{ob}/c$, $\omega_3=\overline{ab}/b$.

### 5.2 Coupler point and the velocity image

For another coupler point $P$, $\mathbf v_P=\mathbf v_A+\mathbf v_{P/A}$ with $v_{P/A}=\omega_3\,\overline{AP}$. Since $v_{B/A}$ and $v_{P/A}$ share $\omega_3$, the triangle $abp$ of the polygon is **similar** to $ABP$ of the link, turned $90^\circ$ in the sense of $\omega_3$: the **velocity image**. It places $p$ by proportion without a further vector equation.

![[8.2-06-fourbar-velocity-polygon.png|720]]
*Skeleton and velocity polygon of the example four-bar at $\theta_2=60^\circ$, $\omega_2=10$ rad/s, with coupler point $P$ ($\overline{AP}=60$ mm, $25^\circ$ from $AB$). Computed from the vector equations; the polygon closes to $10^{-13}$ mm/s. Source: Khurmi and Gupta, velocity in mechanisms.*

> [!example] Worked Example 6. Four-bar velocities by polygon and by formula
> The four-bar of Worked Example 1 at $\theta_2=60^\circ$ (open; $\theta_3=23.10^\circ$, $\theta_4=87.72^\circ$), $\omega_2=10$ rad/s counterclockwise. Find $\omega_3$, $\omega_4$, $v_B$ and the speed of $P$ ($\overline{AP}=60$ mm at $25^\circ$ counterclockwise from $AB$). *(Dimensions chosen for this pack; Khurmi and Gupta, velocity in mechanisms; Norton, velocity analysis.)*
>
> **Known vector.** $v_A=40(10)=400$ mm/s at $\theta_2+90^\circ=150^\circ$.
>
> **Polygon.** From $o$ draw $\overline{oa}=400$ at $150^\circ$; the line through $a$ is perpendicular to $AB$ and the line through $o$ perpendicular to $O_4B$. Resolving $\mathbf v_A+\mathbf v_{B/A}=\mathbf v_B$ along them (Equation 7.1):
>
> $\omega_3=\dfrac{400\sin27.72^\circ}{90\sin(-64.62^\circ)}=\dfrac{186.05}{-81.32}=-2.288$ rad/s
>
> $\omega_4=\dfrac{400\sin36.90^\circ}{70\sin64.62^\circ}=\dfrac{240.19}{63.25}=3.798$ rad/s
>
> **Speeds.** $v_{B/A}=90(2.288)=205.9$ mm/s; $v_B=70(3.798)=265.8$ mm/s at $177.72^\circ$. Link 3 turns clockwise, the rocker counterclockwise.
>
> **Coupler point.** $v_{P/A}=2.288(60)=137.3$ mm/s; adding to $\mathbf v_A$: $v_P=267.2$ mm/s at $156.1^\circ$. Image check: $\overline{ap}/\overline{ab}=137.3/205.9=0.667=60/90$.
>
> **Check.** $\mathbf v_A+\mathbf v_{B/A}-\mathbf v_B=0$ to $10^{-13}$; Sections 6 and 7 reproduce $\omega_3$, $\omega_4$ by the instantaneous centers and by differentiation.
>
> > [!success] Answer
> > $\omega_3=2.29$ rad/s CW; $\omega_4=3.80$ rad/s CCW; $v_B=265.8$ mm/s; $v_P=267.2$ mm/s.

---

## 6. Instantaneous centers of velocity

### 6.1 Definition and count

> [!info] Instantaneous center of velocity
> The **instantaneous center** (IC, virtual center, centro) of two links is the point at which the two links have **the same absolute velocity** at the instant considered. If one link is fixed, it is the point about which the other is turning at that instant, with zero velocity. $I_{ij}$ is the center of links $i$ and $j$. A mechanism of $n$ links has one center per pair:
>
> $$N=\frac{n(n-1)}{2}\qquad(6.1)$$
>
> A four-bar has $6$, a slider-crank $6$, a six-bar $15$, an eight-bar $28$.
>
> *(Khurmi and Gupta, instantaneous centre method; Norton, velocity analysis)*

A pin is a **permanent** center. A sliding joint has its center at **infinity**, perpendicular to the sliding line. Pure **rolling** contact has its center at the contact point. Sliding with rolling puts the center on the common normal at the contact.

> [!question] Theory check
> A review item (Francis No. 52) asks which statement is **not** true of an instant center, and its key marks (b), "a point in one body about which another body does not rotate". That statement is false: at the instant considered the other body **does** rotate about the point (with one body fixed, the point of the moving body whose velocity is zero). The true description is a point common to both bodies with equal velocity.

### 6.2 The Aronhold-Kennedy theorem

> [!info] Aronhold-Kennedy theorem
> The three instantaneous centers of three rigid bodies lie on **one straight line**: $I_{12}$, $I_{23}$, $I_{13}$ are collinear.
>
> *(Uicker, Pennock and Shigley, instant centers; Norton, velocity analysis)*

$I_{23}$ belongs to bodies 2 and 3 and has one velocity. As a point of body 2, turning about $I_{12}$ relative to body 1, that velocity is perpendicular to $I_{12}I_{23}$. As a point of body 3, turning about $I_{13}$, it is perpendicular to $I_{13}I_{23}$. One direction perpendicular to both lines makes them parallel, and sharing $I_{23}$ they are one line.

In the **circle diagram** each link is a point and each center a chord. Known centers (pins, sliding joints, rolling contacts) are drawn first; each unknown chord is the common side of two triangles whose other sides are known, and the two collinearity lines through it intersect at the center.

![[8.2-09-kennedy-circle-diagram.png|700]]
*Left, circle diagram for four links; the highlighted triangle 1-2-3 gives $I_{12}$, $I_{23}$, $I_{13}$ on one line. Right, the theorem as a velocity equality at $I_{23}$: $\omega_2\,\overline{I_{12}I_{23}}=\omega_3\,\overline{I_{13}I_{23}}$. Source: Uicker, Pennock and Shigley, instant centers.*

### 6.3 Velocity ratio from the centers

For ground 1 and moving links $i$ and $j$, the point $I_{ij}$ has the velocity $\omega_i\,\overline{I_{1i}I_{ij}}$ as a point of $i$ and $\omega_j\,\overline{I_{1j}I_{ij}}$ as a point of $j$:

$$\frac{\omega_j}{\omega_i}=\frac{\overline{I_{1i}I_{ij}}}{\overline{I_{1j}I_{ij}}}\qquad(6.2)$$

The ratio is **positive** (same sense) when $I_{ij}$ lies **outside** the segment $I_{1i}I_{1j}$ and **negative** when it lies **between**. For the four-bar, $\omega_4/\omega_2=\overline{I_{12}I_{24}}/\overline{I_{14}I_{24}}$ needs only $I_{24}$. The speed of a point $K$ of link $k$ is $v_K=\omega_k\,\overline{I_{1k}K}$.

> [!tip] Quick fact
> - Four-bar: $I_{13}$ is the intersection of the **side-link lines** $O_2A$ and $O_4B$; $I_{24}$ is the intersection of the **coupler line** $AB$ with the **ground line** $O_2O_4$.
> - Slider-crank: $I_{14}$ is at infinity perpendicular to the stroke; $I_{13}$ is where the crank line meets the perpendicular to the stroke through $B$; $I_{24}$ is where the rod line meets the perpendicular to the stroke through $O_2$.

![[8.2-07-instant-centers-fourbar.png|560]]
*The six instant centers of the example four-bar at $\theta_2=60^\circ$. $I_{13}=(107.41,\,186.04)$ mm and $I_{24}=(-61.23,\,0)$ mm follow from the Aronhold-Kennedy theorem. Source: Khurmi and Gupta, instantaneous centre method.*

> [!example] Worked Example 7. Four-bar velocities from the instantaneous centers
> For the four-bar of Worked Example 6 find $I_{13}$, $I_{24}$ and then $\omega_4$, $\omega_3$, $v_B$. *(Khurmi and Gupta, instantaneous centre method.)*
>
> **$I_{24}$.** Line $AB$ has slope $35.30/82.79=0.4264$ and meets $y=0$ at $x=20.00-34.64/0.4264=-61.23$ mm: $I_{24}=(-61.23,\,0)$.
>
> **$I_{13}$.** Lines $O_2A$ (at $60^\circ$) and $O_4B$ (from $(100,0)$ at $87.72^\circ$) meet at $(107.41,\,186.04)$ mm.
>
> **$\omega_4$.** $\overline{I_{12}I_{24}}=61.23$, $\overline{I_{14}I_{24}}=161.23$ mm, $I_{24}$ outside $O_2O_4$, same sense: $\omega_4=10(61.23/161.23)=3.798$ rad/s CCW.
>
> **$\omega_3$.** $A=I_{23}$ lies between $I_{12}$ and $I_{13}$, opposite senses: $\omega_3=10(40.00/174.83)=2.288$ rad/s CW.
>
> **$v_B$.** $\overline{I_{13}B}=\sqrt{(107.41-102.79)^2+(186.04-69.94)^2}=116.19$ mm; $v_B=2.288(116.19)=265.8$ mm/s.
>
> > [!success] Answer
> > $\omega_4=3.80$ rad/s CCW, $\omega_3=2.29$ rad/s CW, $v_B=265.8$ mm/s, all equal to Worked Example 6.

### 6.4 Rolling contact

When one body rolls on another without slipping, the contact point has the same velocity on both and is the instant center. A wheel rolling on a fixed surface turns about its contact point $I$: $\omega=v_O/R$, and a point $P$ has speed $\omega\,\overline{IP}$, perpendicular to $IP$. The top moves at $2v_O$; the contact point is at rest. For gears in mesh the pitch point is the center of the pair, and Equation 6.2 gives the speed ratio ([[Gears and Gear Trains]], Gears and Gear Trains).

![[8.2-14-rolling-wheel-instant-center.png|480]]
*Rolling wheel, $D=0.50$ m, $v_O=15$ m/s: the speed of $P$ is $\omega\,\overline{IP}$, perpendicular to $IP$. Computed from $\mathbf v_P=\mathbf v_O+\boldsymbol\omega\times\mathbf r$. Source: Norton, velocity analysis.*

> [!example] Worked Example 8. Speed of a point on a rolling wheel
> A wheel of diameter $0.50$ m rolls without slipping, center speed $15$ m/s. A point $P$ is $120$ mm from the center on the line at $30^\circ$ above the horizontal, on the forward side. Find $v_P$. *(Numbers chosen for this pack; Norton, velocity analysis.)*
>
> $\omega=15/0.25=60$ rad/s. $P$ from the center: $(0.1039,\ 0.0600)$ m; from the contact point: $(0.1039,\ 0.3100)$ m, so $\overline{IP}=0.3270$ m and $v_P=60(0.3270)=19.62$ m/s.
>
> **Check.** $\mathbf v_P=\mathbf v_O+\boldsymbol\omega\times\mathbf r=(15+60(0.0600),\ -60(0.1039))=(18.60,\ -6.24)$ m/s, magnitude $19.62$ m/s.
>
> > [!success] Answer
> > $v_P=19.6$ m/s.

### 6.5 Slider-crank centers

For the in-line slider-crank, $I_{12}=O_2$, $I_{23}=A$, $I_{34}=B$ are pins and $I_{14}$ is at infinity. $I_{24}$, the center of crank and slider, is where the rod line $AB$ meets the vertical through $O_2$. It has the slider's (horizontal) velocity and, as a point of the crank, $\omega_2\overline{O_2I_{24}}$, so

$$v_B=\omega_2\,\overline{O_2I_{24}}\qquad\omega_3=\frac{v_B}{\overline{I_{13}B}}\qquad(6.3)$$

![[8.2-08-slider-crank-instant-centers.png|600]]
*Instant centers of the example slider-crank ($r=60$, $L=240$ mm, $\theta=40^\circ$): $\overline{O_2I_{24}}=46.05$ mm, so $v_B=\omega_2(46.05)$. Source: Khurmi and Gupta, instantaneous centre method.*

---

## 7. Velocity analysis by differentiating the loop

Differentiating the loop equation ($\dot\theta_i=\omega_i$, lengths constant) and dividing by $j$:

$$-a\omega_2\sin\theta_2-b\omega_3\sin\theta_3+c\omega_4\sin\theta_4=0\qquad a\omega_2\cos\theta_2+b\omega_3\cos\theta_3-c\omega_4\cos\theta_4=0$$

These are linear in $\omega_3$ and $\omega_4$ once the positions of Section 2 are known:

$$\omega_3=\frac{a\omega_2\sin(\theta_4-\theta_2)}{b\sin(\theta_3-\theta_4)}\qquad\omega_4=\frac{a\omega_2\sin(\theta_2-\theta_3)}{c\sin(\theta_4-\theta_3)}\qquad(7.1)$$

Point velocities follow: $\mathbf v_A=ja\omega_2e^{j\theta_2}$, $\mathbf v_{B/A}=jb\omega_3e^{j\theta_3}$, $\mathbf v_B=jc\omega_4e^{j\theta_4}$. The denominators vanish when coupler and rocker are collinear ($\mu=0$): the rocker's velocity is then not fixed by the crank (a lock). Equation 7.1 is the polygon in algebraic form: the numerators are the components of $\mathbf v_A$ along the two unknown directions, the denominators the sine of the angle between them. Program the analytical method; draw the polygon in an examination.

The values $\omega_3=-2.288$ and $\omega_4=3.798$ rad/s of Worked Example 6 come from Equation 7.1; a numerical derivative of the closed-form $\theta_3(t)$, $\theta_4(t)$ ($\theta_2=60^\circ+10t$, step $10^{-4}$ s) gives $-2.28800$ and $3.79781$ rad/s.

For the slider-crank, differentiating $L\sin\phi=r\sin\theta$ gives the rod rate; the slider velocity is Equation 11.1:

$$|\omega_3|=\dot\phi=\frac{r\cos\theta}{L\cos\phi}\,\omega_2\qquad(7.2)$$

The rod turns opposite to the crank while $\cos\theta>0$ (as $A$ rises, the downward slope of the rod toward the slider grows, a clockwise turn).

---

## 8. Acceleration analysis of the four-bar

### 8.1 Components

A point $B$ at distance $\overline{AB}$ from $A$ on a rigid link with angular velocity $\omega$ and acceleration $\alpha$ has, relative to $A$:

- a **normal (centripetal) component** $a^n_{B/A}=\omega^2\,\overline{AB}$, directed from $B$ toward $A$;
- a **tangential component** $a^t_{B/A}=\alpha\,\overline{AB}$, perpendicular to $AB$, in the sense of $\alpha$.

Then $\mathbf a_B=\mathbf a_A+\mathbf a^n_{B/A}+\mathbf a^t_{B/A}$. A crank turning at constant speed has $\alpha_2=0$, so its pin has **only the normal (radial) component** $a\omega_2^2$, toward $O_2$.

> [!tip] Quick fact
> - **Constant crank speed: crank-pin acceleration is radial only**, $a\omega_2^2$ toward the center.
> - The normal components follow at once from the velocities ($\omega^2\times$ length); only the **tangential** components are unknown, and their directions (perpendicular to the links) are known.
> - $\alpha=$ tangential component $\div$ link length; the sense comes from placing the vector at the point named last. *(Khurmi and Gupta, acceleration in mechanisms)*

### 8.2 The four-bar acceleration polygon

Point $B$ belongs to coupler and rocker, so

$$\mathbf a_A+\mathbf a^n_{B/A}+\mathbf a^t_{B/A}=\mathbf a^n_B+\mathbf a^t_B$$

with $a_A=a\omega_2^2$ (plus $a\alpha_2$ tangentially if the crank accelerates), $a^n_{B/A}=b\omega_3^2$ toward $A$, $a^n_B=c\omega_4^2$ toward $O_4$, and unknown $a^t_{B/A}=b\alpha_3$, $a^t_B=c\alpha_4$. Finish the velocity analysis first.

**Procedure.** (1) Compute the three known vectors; choose a scale. (2) From a pole $o'$ draw $\mathbf a_A$ (toward $O_2$). (3) Add $\mathbf a^n_{B/A}$ (toward $A$) and draw a line perpendicular to $AB$ through its end. (4) From $o'$ add $\mathbf a^n_B$ (toward $O_4$) and draw a line perpendicular to $O_4B$ through its end. (5) The lines meet at $b'$; $\overline{o'b'}=\mathbf a_B$, $\alpha_3=a^t_{B/A}/b$, $\alpha_4=a^t_B/c$.

The **acceleration image** parallels the velocity image: $\mathbf a_{P/A}=(j\alpha_3-\omega_3^2)\mathbf r_{P/A}$ for every coupler point, so the triangle $a'b'p'$ is similar to $ABP$, scaled by $\sqrt{\alpha_3^2+\omega_3^4}$ and turned through $180^\circ-\arctan(\alpha_3/\omega_3^2)$.

![[8.2-11-fourbar-acceleration-polygon.png|720]]
*Skeleton and acceleration polygon of the example four-bar at $\theta_2=60^\circ$, $\omega_2=10$ rad/s, $\alpha_2=0$. Normal components solid, tangential dashed. Computed from the vector equation; the polygon closes to $10^{-12}$ mm/s$^2$. Source: Khurmi and Gupta, acceleration in mechanisms.*

> [!example] Worked Example 9. Four-bar accelerations
> The four-bar of Worked Example 6 ($\omega_2=10$ rad/s constant, $\omega_3=-2.288$, $\omega_4=3.798$ rad/s). Find $\alpha_3$, $\alpha_4$ and $a_B$. *(Dimensions chosen for this pack; Khurmi and Gupta, acceleration in mechanisms; Norton, acceleration analysis.)*
>
> **Normal components.** $a_A=40(10)^2=4000$ mm/s$^2$ toward $O_2$ ($240^\circ$); $a^n_{B/A}=90(2.288)^2=471.1$ mm/s$^2$ toward $A$ ($203.10^\circ$); $a^n_B=70(3.798)^2=1009.6$ mm/s$^2$ toward $O_4$ ($267.72^\circ$).
>
> **Tangential unknowns.** Resolving the equation along the axes (Equation 10.1) with $A=c\sin\theta_4=69.94$, $B=b\sin\theta_3=35.30$, $D=c\cos\theta_4=2.787$, $E=b\cos\theta_3=82.79$:
>
> $C=0+4000(0.5)+471.1(0.9198)-1009.6(0.0398)=2000+433.4-40.2=2393.2$
>
> $F=0-4000(0.8660)-471.1(0.3922)+1009.6(0.9992)=-3464.1-184.8+1008.8=-2640.1$
>
> $AE-BD=5692.1$
>
> $\alpha_3=\dfrac{CD-AF}{AE-BD}=\dfrac{6669.5+184\,659}{5692.1}=33.61$ rad/s$^2$; $\alpha_4=\dfrac{CE-BF}{AE-BD}=\dfrac{198\,124+93\,204}{5692.1}=51.18$ rad/s$^2$
>
> **Tangential components and resultant.** $a^t_{B/A}=90(33.61)=3025$; $a^t_B=70(51.18)=3583$ mm/s$^2$; $a_B=\sqrt{1009.6^2+3582.7^2}=3722$ mm/s$^2$ at $193.46^\circ$.
>
> **Check.** The vector equation closes to $3\times10^{-13}$ mm/s$^2$; a second difference of the closed-form $\theta_3(t)$, $\theta_4(t)$ ($h=10^{-4}$ s) gives $33.6130$ and $51.1812$ rad/s$^2$.
>
> > [!success] Answer
> > $\alpha_3=33.6$ rad/s$^2$ CCW; $\alpha_4=51.2$ rad/s$^2$ CCW; $a_B=3722$ mm/s$^2$ ($3.72$ m/s$^2$).

---

## 9. Coriolis acceleration and the slotted link

### 9.1 Origin of the extra term

In a four-bar every point stays at a fixed distance from its pin. When a point **slides along a link that is itself turning** (a pin in a slot, a piston in an oscillating cylinder) the distance changes. For a pin $A$ in the slot of link 4, which turns about $O_4$, put $\mathbf R=\rho\,e^{j\theta_4}$ with $\rho$ variable. Differentiating twice:

$$\dot{\mathbf R}=(\dot\rho+j\rho\omega_4)\,e^{j\theta_4}$$

$$\ddot{\mathbf R}=\left[(\ddot\rho-\rho\omega_4^2)+j(\rho\alpha_4+2\dot\rho\omega_4)\right]e^{j\theta_4}\qquad(9.1)$$

$-\rho\omega_4^2$ and $\rho\alpha_4$ are the normal and tangential components of the **coincident point** of link 4; $\ddot\rho$ is the **sliding acceleration** along the slot; $2\dot\rho\omega_4$ is the **Coriolis component**, perpendicular to the slot.

> [!info] Coriolis acceleration
> **Coriolis acceleration** is the extra component of a point moving with relative velocity $v_{\text{rel}}$ along a link turning at $\omega$:
>
> $$a_c=2\,\omega\,v_{\text{rel}}$$
>
> Its direction is $v_{\text{rel}}$ turned $90^\circ$ in the sense of $\omega$. Two effects of equal size cause it: the relative velocity changes direction as the link turns, and the transverse velocity changes as the point moves to another radius. Then $\mathbf a_A=\mathbf a^n_{A_4}+\mathbf a^t_{A_4}+\mathbf a_{\text{rel}}+\mathbf a_c$.
>
> *(Norton, acceleration analysis; Khurmi and Gupta, acceleration in mechanisms)*

> [!tip] Quick fact
> - Coriolis acceleration exists **only if the link turns ($\omega\neq0$) and the point slides on it ($v_{\text{rel}}\neq0$)**.
> - It occurs in the crank-and-slotted-lever, the **Whitworth quick-return mechanism** and the oscillating-cylinder engine; **not** in the slider-crank or Scotch yoke, whose slider moves on a fixed guide.
> - In the polygon it is a **known** vector perpendicular to the slot; the unknowns are the tangential component and $\ddot\rho$, with known directions.

![[8.2-10-slotted-link-coriolis.png|760]]
*Crank pin $A$ in the slot of link 4. Left, skeleton and velocity components of $A$. Right, the four acceleration components (normal $\rho\omega_4^2$, Coriolis $2\dot\rho\omega_4$ which is negative since $\omega_4<0$, sliding $\ddot\rho$, tangential $\rho\alpha_4$) closing on $a_A=a\omega_2^2$. Computed from Equation 9.1. Source: Norton, acceleration analysis.*

> [!example] Worked Example 10. Slotted-link mechanism with a Coriolis component
> A crank $O_2A$, $a=60$ mm, turns at constant $\omega_2=12$ rad/s counterclockwise; the slotted lever pivots at $O_4=(150,0)$ mm. At $\theta_2=50^\circ$ find $\rho$, $\theta_4$, $\omega_4$, $\alpha_4$, $\dot\rho$, $\ddot\rho$ and the Coriolis component. *(Dimensions chosen for this pack; Norton, acceleration analysis.)*
>
> **Position.** $A=(38.57,\ 45.96)$; $\overline{O_4A}=(-111.43,\ 45.96)$: $\rho=120.54$ mm, $\theta_4=157.59^\circ$.
>
> **Velocity.** $v_A=60(12)=720$ mm/s at $140^\circ$; angle to the slot $140^\circ-157.59^\circ=-17.59^\circ$:
>
> $\dot\rho=720\cos(-17.59^\circ)=686.35$ mm/s; $\rho\omega_4=720\sin(-17.59^\circ)=-217.53$ mm/s, so $\omega_4=-1.805$ rad/s (clockwise)
>
> **Acceleration.** $a_A=60(12)^2=8640$ mm/s$^2$ toward $O_2$ ($230^\circ$); angle to the slot $72.41^\circ$:
>
> along: $8640\cos72.41^\circ=2610.4=\ddot\rho-\rho\omega_4^2$; across: $8640\sin72.41^\circ=8236.3=\rho\alpha_4+2\dot\rho\omega_4$
>
> $\rho\omega_4^2=120.54(1.805)^2=392.6$, so $\ddot\rho=2610.4+392.6=3003.0$ mm/s$^2$
>
> $2\dot\rho\omega_4=2(686.35)(-1.805)=-2477.2$ mm/s$^2$ (Coriolis)
>
> $\rho\alpha_4=8236.3+2477.2=10713.5$, so $\alpha_4=10713.5/120.54=88.88$ rad/s$^2$
>
> **Check.** Numerical derivatives of $\rho(t)$, $\theta_4(t)$ ($h=10^{-4}$ s) give $\dot\rho=686.353$, $\omega_4=-1.80464$, $\ddot\rho=3002.93$, $\alpha_4=88.879$.
>
> > [!success] Answer
> > $\omega_4=-1.80$ rad/s (CW); $\alpha_4=88.9$ rad/s$^2$ (CCW); $\dot\rho=686$ mm/s; $\ddot\rho=3003$ mm/s$^2$; Coriolis $2477$ mm/s$^2$, directed $90^\circ$ clockwise from the outward slot direction.

### 9.2 Quick-return time ratio

Slotted-lever drives are quick-return because the lever reaches its two extremes in unequal crank angles. The extremes occur when the lever is **tangent to the crank circle** (the right angle at $A$ in triangle $O_2AO_4$).

**Crank-and-slotted-lever** ($d>a$): lever swing $\psi=2\arcsin(a/d)$; the crank turns $180^\circ+\psi$ in the slow (cutting) stroke and $180^\circ-\psi$ in the fast one:

$$Q=\frac{180^\circ+\psi}{180^\circ-\psi}\qquad\psi=2\arcsin\frac{a}{d}\qquad(9.2)$$

**Whitworth** ($a>d$, the lever turns a full revolution, ram guide through the lever pivot at right angles to $O_2O_4$): the ram is at its extremes at $\cos\theta_2=d/a$:

$$\alpha=2\arccos\frac{d}{a}\qquad Q=\frac{360^\circ-\alpha}{\alpha}\qquad(9.3)$$

> [!example] Worked Example 11. Quick-return ratios
> (a) $a=60$ mm, $d=150$ mm: find $\psi$ and $Q$. (b) What $a/d$ gives the shaper ratio $3:2$? (c) Whitworth with $a=100$ mm, $d=50$ mm: find $Q$. *(Norton; Khurmi and Gupta, quick-return mechanisms.)*
>
> **(a)** $\psi=2\arcsin0.4=47.16^\circ$; $Q=227.16/132.84=1.710$.
>
> **(b)** $(180+\psi)/(180-\psi)=1.5$ gives $\psi=36^\circ$, $a/d=\sin18^\circ=0.309$.
>
> **(c)** $\alpha=2\arccos0.5=120^\circ$; $Q=240/120=2.00$.
>
> **Check.** A scan of $\theta_4(\theta_2)$ for (a) puts the lever extremes at $\theta_2=66.42^\circ$ and $293.58^\circ$ ($227.16^\circ$ and $132.84^\circ$ apart); a simulation of (c) with lever radius $200$ mm and rod $400$ mm gives $240.0^\circ$ and $120.0^\circ$.
>
> > [!success] Answer
> > (a) $\psi=47.2^\circ$, $Q=1.71$; (b) $a/d=0.309$; (c) $Q=2.00$.

---

## 10. Analytical acceleration: the second derivative of the loop

Differentiating the velocity equation again, with $\dot\omega_i=\alpha_i$ and $\frac{d}{dt}(j\omega e^{j\theta})=(j\alpha-\omega^2)e^{j\theta}$:

$$a(j\alpha_2-\omega_2^2)e^{j\theta_2}+b(j\alpha_3-\omega_3^2)e^{j\theta_3}-c(j\alpha_4-\omega_4^2)e^{j\theta_4}=0$$

The real and imaginary parts are two linear equations in $\alpha_3$, $\alpha_4$:

$$-B\,\alpha_3+A\,\alpha_4=C\qquad E\,\alpha_3-D\,\alpha_4=-F$$

$$A=c\sin\theta_4,\ B=b\sin\theta_3,\ D=c\cos\theta_4,\ E=b\cos\theta_3$$

$$C=a\alpha_2\sin\theta_2+a\omega_2^2\cos\theta_2+b\omega_3^2\cos\theta_3-c\omega_4^2\cos\theta_4$$

$$F=a\alpha_2\cos\theta_2-a\omega_2^2\sin\theta_2-b\omega_3^2\sin\theta_3+c\omega_4^2\sin\theta_4$$

$$\alpha_3=\frac{CD-AF}{AE-BD}\qquad\alpha_4=\frac{CE-BF}{AE-BD}\qquad(10.1)$$

Then $\mathbf a_B=c(j\alpha_4-\omega_4^2)e^{j\theta_4}$ and, for a coupler point, $\mathbf a_P=\mathbf a_A+\overline{AP}(j\alpha_3-\omega_3^2)e^{j\theta_{AP}}$. The determinant $AE-BD=-bc\sin(\theta_3-\theta_4)$ vanishes at the same collinear positions as Equation 7.1. For a **slotted link** the second derivative is Equation 9.1 (Worked Example 10); for the **slider-crank** it is Equation 11.2.

> [!tip] Quick fact
> - Analytical order: **positions, velocities, accelerations**; each stage needs the previous one because the normal components use $\omega^2$.
> - Each stage after position is a **linear** $2\times2$ system; only the position stage is nonlinear.
> - A numerical derivative of $\theta(t)$ is the quickest check of a hand solution.

---

## 11. Slider-crank piston displacement, velocity and acceleration

### 11.1 Exact expressions

With $x$ measured from the crank center $O_2$ and $\theta$ from the outer dead center (Figure 5), Equation 4.1 is the displacement. Differentiating with respect to time ($\dot\theta=\omega$ constant) and using $\sin\phi=\sin\theta/n$:

$$x=r\cos\theta+\sqrt{L^2-r^2\sin^2\theta}$$

$$v=\dot x=-r\omega\left[\sin\theta+\frac{\sin2\theta}{2\sqrt{n^2-\sin^2\theta}}\right]\qquad(11.1)$$

$$a=\ddot x=-r\omega^2\left[\cos\theta+\frac{n^2\cos2\theta+\sin^4\theta}{\left(n^2-\sin^2\theta\right)^{3/2}}\right]\qquad(11.2)$$

The sign is negative because the slider approaches the crank center as $\theta$ opens from $0$ to $180^\circ$[^dc-convention]. At $\theta=90^\circ$ the velocity is exactly $-r\omega$ for every $n$, since $\sin2\theta=0$.

### 11.2 The $n=L/r$ approximation

For $n\ge3$ the square root $\sqrt{L^2-r^2\sin^2\theta}=L\sqrt{1-\sin^2\theta/n^2}$ is expanded with $\sqrt{1-u}\approx1-u/2$:

$$\sqrt{L^2-r^2\sin^2\theta}\approx L-\frac{r\sin^2\theta}{2n}$$

and $\sin^2\theta=(1-\cos2\theta)/2$ gives the displacement as a **primary** term (once per crank turn) plus a **secondary** term (twice per turn):

$$x\approx\left(L-\frac{r}{4n}\right)+r\left[\cos\theta+\frac{\cos2\theta}{4n}\right]\qquad(11.3)$$

$$v\approx-r\omega\left[\sin\theta+\frac{\sin2\theta}{2n}\right]\qquad(11.4)$$

$$a\approx-r\omega^2\left[\cos\theta+\frac{\cos2\theta}{n}\right]\qquad(11.5)$$

Equation 11.4 follows from 11.3 by one derivative, and 11.5 by a second; each time the secondary term's coefficient doubles through the chain rule. Equation 11.5 is the form on which inertia forces of reciprocating masses are built: $m\,a$ has a **primary force** $mr\omega^2\cos\theta$ and a **secondary force** $mr\omega^2\cos2\theta/n$, treated in [[Force Analysis, Balancing and Flywheels]] (Force Analysis, Balancing and Flywheels).

> [!tip] Quick fact
> - Piston acceleration at the outer dead center: $a=-r\omega^2(1+1/n)$; at the inner dead center: $a=+r\omega^2(1-1/n)$. **These two are exact**, not approximate, because $\sin\theta=0$ there.
> - The inertia force is therefore **greater at the outer dead center** than at the inner by the factor $(n+1)/(n-1)$.
> - Maximum piston speed is slightly **above** $r\omega$ and occurs **before** $\theta=90^\circ$ (about $77^\circ$ for $n=4$). The mean speed is the stroke over the half-turn time, $2r\div(30/N)=rN/15$ with $r$ in metres and $N$ in rpm.
> - The approximation drops terms of order $1/n^3$; for $n=4$ the largest error in $a/(r\omega^2)$ is about $0.008$ and in $v/(r\omega)$ about $0.003$.

![[8.2-12-slider-crank-svaj-curves.png|760]]
*Slider displacement, velocity and acceleration against crank angle, in units of $r$, $r\omega$ and $r\omega^2$, for $n=3$ and $n=4$. Solid: Equations 4.1, 11.1, 11.2. Dashed: Equations 11.3 to 11.5 (nearly coincident). Dotted: the primary term alone. Computed from the equations.*

| $\theta$ (deg) | $x$ exact (mm) | $x$ approx. (mm) | $v$ exact (m/s) | $v$ approx. (m/s) | $a$ exact (m/s$^2$) | $a$ approx. (m/s$^2$) |
|---|---|---|---|---|---|---|
| 0 | 300.00 | 300.00 | 0.000 | 0.000 | -296.1 | -296.1 |
| 30 | 290.08 | 290.09 | -2.296 | -2.293 | -235.7 | -234.7 |
| 60 | 264.31 | 264.38 | -3.683 | -3.673 | -88.9 | -88.8 |
| 90 | 232.38 | 232.50 | -3.770 | -3.770 | 61.2 | 59.2 |
| 120 | 204.31 | 204.38 | -2.847 | -2.857 | 148.0 | 148.0 |
| 150 | 186.16 | 186.16 | -1.474 | -1.477 | 174.6 | 175.5 |
| 180 | 180.00 | 180.00 | 0.000 | 0.000 | 177.7 | 177.7 |

*Slider-crank of Worked Example 12 ($r=60$ mm, $L=240$ mm, $n=4$, $N=600$ rpm), exact and approximate values. Computed from Equations 4.1, 11.1, 11.2 and 11.3 to 11.5.*

![[8.2-13-slider-crank-polygons.png|780]]
*Skeleton, velocity polygon and acceleration polygon of the slider-crank of Worked Example 12 at $\theta=40^\circ$. The polygons close to $10^{-3}$ of their smallest side. Source: Khurmi and Gupta, velocity and acceleration in mechanisms.*

> [!example] Worked Example 12. Slider-crank at $\theta=40^\circ$, exact and approximate
> A slider-crank has $r=60$ mm, $L=240$ mm and the crank turns at $600$ rpm. At $\theta=40^\circ$ from the outer dead center find the slider position, velocity and acceleration (exact and with the $n=L/r$ approximation), the rod angular velocity and acceleration, and check the velocity by the instantaneous center. *(Dimensions chosen for this pack; formulas from Norton, position analysis, and Khurmi and Gupta, velocity and acceleration in mechanisms.)*
>
> **Basis.** $n=L/r=240/60=4$; $\omega=2\pi(600)/60=62.83$ rad/s; $\sin40^\circ=0.6428$, $\cos40^\circ=0.7660$, $\sin80^\circ=0.9848$, $\cos80^\circ=0.1736$.
>
> **Step 1, position (Equation 4.1).**
>
> $r\sin\theta=60(0.6428)=38.57$ mm; $\sqrt{240^2-38.57^2}=236.88$ mm; $r\cos\theta=45.96$ mm
>
> $x=45.96+236.88=282.84$ mm (approximation 11.3: $282.86$ mm)
>
> Rod inclination: $\sin\phi=0.6428/4=0.1607$, $\phi=9.25^\circ$
>
> **Step 2, velocity (Equation 11.1).** $\sqrt{n^2-\sin^2\theta}=\sqrt{16-0.4132}=3.948$
>
> $v=-r\omega\left[0.6428+\dfrac{0.9848}{2(3.948)}\right]=-3769.9\,[0.6428+0.1247]=-3769.9(0.7675)=-2893\ \text{mm/s}$
>
> Approximation (11.4): $-3769.9\,[0.6428+0.9848/8]=-3769.9(0.7659)=-2887\ \text{mm/s}$, which is $0.21\%$ low.
>
> **Step 3, acceleration (Equation 11.2).** $r\omega^2=60(62.83)^2=236\,870$ mm/s$^2$; $n^2\cos2\theta=16(0.1736)=2.778$; $\sin^4\theta=0.1707$; $(n^2-\sin^2\theta)^{3/2}=15.587^{1.5}=61.54$
>
> $a=-236\,870\left[0.7660+\dfrac{2.778+0.171}{61.54}\right]=-236\,870(0.7660+0.0479)=-236\,870(0.8140)=-192\,805\ \text{mm/s}^2=-192.8\ \text{m/s}^2$
>
> Approximation (11.5): $-236\,870\,[0.7660+0.1736/4]=-236\,870(0.8094)=-191\,736$ mm/s$^2$, which is $0.55\%$ low.
>
> **Step 4, rod rates.** $\cos\phi=0.9870$.
>
> $|\omega_3|=\dfrac{r\cos\theta}{L\cos\phi}\omega=\dfrac{45.96}{236.88}(62.83)=12.19$ rad/s, clockwise
>
> The tangential acceleration of $B$ relative to $A$ closes the acceleration polygon (Figure 13): $a_A=r\omega^2=236.9$ m/s$^2$ toward $O_2$, $a^n_{B/A}=L\omega_3^2=0.240(12.19)^2=35.67$ m/s$^2$, and the tangential component that makes $a_B$ horizontal is $a^t_{B/A}=148.45$ m/s$^2$, so $\alpha_3=148.45/0.240=618.6$ rad/s$^2$ (counterclockwise).
>
> **Step 5, velocity by the instantaneous center.** $\overline{O_2I_{24}}=r\sin(\theta+\phi)/\cos\phi=60\sin49.25^\circ/0.9870=46.05$ mm, so $v_B=\omega\,\overline{O_2I_{24}}=62.83(46.05)=2893$ mm/s. Through the other center, $I_{13}$ lies on the vertical through $B$ at height $x\tan\theta=282.84\tan40^\circ=237.3$ mm, and $\omega_3\,\overline{I_{13}B}=12.19(237.3)=2893$ mm/s.
>
> **Check.** A central difference of $x(\theta)$ ($h=10^{-5}$ rad) gives $v=-2893.44$ mm/s and $a=-192\,805$ mm/s$^2$, equal to Equations 11.1 and 11.2.
>
> > [!success] Answer
> > $x=282.84$ mm; $v=-2893$ mm/s ($2.89$ m/s toward the crank); $a=-192.8$ m/s$^2$; approximations $282.86$ mm, $-2887$ mm/s, $-191.7$ m/s$^2$; $|\omega_3|=12.19$ rad/s, $\alpha_3=618.6$ rad/s$^2$.

---

## 12. Self-checks

> [!question]- 1. A Stephenson six-bar chain has 6 links and 7 pin joints. How many instantaneous centers does it have, and how many are known by inspection?
> > [!success]- Answer
> > $N=6\cdot5/2=15$. The $7$ pins are known at once; the other $8$ come from the Aronhold-Kennedy theorem.

> [!question]- 2. In an in-line slider-crank at $\theta=90^\circ$ the piston speed equals $r\omega$ for every rod length. Why, and where is the maximum speed?
> > [!success]- Answer
> > $\sin2\theta=0$ at $90^\circ$, so the secondary term of Equation 11.1 vanishes. The maximum is slightly above $r\omega$ and occurs before $90^\circ$ (about $77^\circ$ for $n=4$, where it is $1.031\,r\omega$).

> [!question]- 3. A pin slides outward in a slot turning at 4 rad/s, at 0.5 m/s relative to the slot. What is the Coriolis component?
> > [!success]- Answer
> > $a_c=2\omega v_{\text{rel}}=2(4)(0.5)=4$ m/s$^2$, perpendicular to the slot, in the direction of $v_{\text{rel}}$ turned $90^\circ$ in the sense of the slot's rotation.

> [!question]- 4. Why is there no Coriolis component in an ordinary slider-crank?
> > [!success]- Answer
> > The slider moves in a guide fixed to the ground ($\omega=0$), and nothing slides along the rotating rod (the slider pin is a revolute joint). Coriolis acceleration needs a point sliding on a rotating link.

> [!question]- 5. Why does the mechanical advantage of a four-bar tend to infinity at a toggle position?
> > [!success]- Answer
> > $\mathrm{MA}=c\sin\mu/(a\sin\gamma)$ and $\gamma\to0$ when crank and coupler are collinear. A coupler force then has no moment arm about the crank pivot, so a very small input torque balances a very large force, and a force on the output side cannot turn the crank.

> [!question]- 6. $I_{24}$ of a four-bar lies between $O_2$ and $O_4$, $80$ mm from $O_2$ and $120$ mm from $O_4$. What is $\omega_4/\omega_2$?
> > [!success]- Answer
> > $80/120=0.667$ with a **negative** sign, because $I_{24}$ lies between the ground pins: the rocker turns opposite to the crank.

---

## Board-Exam Solving Guide (Under 3 Minutes)

Recurring numeric types: instantaneous-center counts and ratios, piston velocity and acceleration, a rolling wheel's point speed, four-bar angles, Coriolis and quick-return items, and kinematic fundamentals (particle motion, rolling-contact cylinders). Every number below was recomputed in Python.

### Pattern 1. Count and locate instantaneous centers

**Spot it.** "How many instantaneous centers", "locate the center of the coupler", a four-bar or slider-crank sketch.

**3-Minute Steps.**
1. $N=n(n-1)/2$ with $n$ the number of links **including the frame**.
2. Pins, sliding joints (at infinity, perpendicular to the slide) and rolling contacts are known.
3. Four-bar: $I_{13}$ = intersection of the two side-link lines; $I_{24}$ = intersection of the coupler line and the ground line.
4. Any other center: the intersection of two lines, each through two known centers (Kennedy).

**Traps & conventions.** A slider's center with the frame is at **infinity**. "A point about which the other body does not rotate" is **false** *(Francis, No. 52)*.

**Sanity check.** Eight links give $28$; a four-bar $6$.

### Pattern 2. Velocity ratio from a center

**Spot it.** "$\omega_4/\omega_2$", "angular velocity of the rocker", a ground length and the position of $I_{24}$.

**3-Minute Steps.**
1. Find the center of the two links (Pattern 1).
2. $\omega_j/\omega_i=\overline{I_{1i}I_{ij}}/\overline{I_{1j}I_{ij}}$.
3. **Same sense** if $I_{ij}$ is outside the segment between $I_{1i}$ and $I_{1j}$; **opposite** if between.
4. A point on link $k$: $v=\omega_k\times$ its distance from $I_{1k}$.

**Traps & conventions.** Measure to the **ground-link centers** ($I_{12}$, $I_{14}$). Use rad/s, not rpm.

**Sanity check.** $I_{24}$ $120$ mm outside $O_2$, $O_2O_4=200$ mm, $\omega_2=15$: ratio $120/320=0.375$, $\omega_4=5.63$ rad/s same sense. Between the pins ($80$ and $120$ mm): ratio $-0.667$, $\omega_4=-10$ rad/s.

### Pattern 3. Speed of a point on a rolling wheel

**Spot it.** "Rolls without slipping", "valve stem", "point on the rim", "velocity of the top".

**3-Minute Steps.**
1. $\omega=v_{\text{center}}/R$.
2. Distance $\ell$ from the **contact point** to the point; $v=\omega\ell$, perpendicular to that line.
3. Top of the rim $2v$; contact point $0$; rim point at axle height $\sqrt2\,v$.

**Traps & conventions.** Measure from the contact point, not the axle. km/h to m/s is $/3.6$; rpm to rad/s is $\times2\pi/60$.

**Sanity check.** $D=0.65$ m at $90$ km/h: $v=25$ m/s, $\omega=76.9$ rad/s, top $50$ m/s, axle-height rim point $35.4$ m/s. Worked Example 8: $19.6$ m/s lies between $15\mp60(0.12)=7.8$ and $22.2$ m/s.

### Pattern 4. Piston position, velocity and acceleration

**Spot it.** "Crank $r$, rod $L$, rpm", "velocity of the piston", "acceleration at the dead center", "$x=R[\cos\theta+\sqrt{n^2-\sin^2\theta}]$", "stroke".

**3-Minute Steps.**
1. $\omega=2\pi N/60$, $n=L/r$ (or read $n$ from the function).
2. Stroke $=2r$ in-line; offset: Equation 4.4.
3. Dead centers: $v=0$, $a=-r\omega^2(1+1/n)$ outer, $+r\omega^2(1-1/n)$ inner.
4. Other angles: $v\approx-r\omega[\sin\theta+\sin2\theta/(2n)]$, $a\approx-r\omega^2[\cos\theta+\cos2\theta/n]$; or differentiate the given $x(\theta)$, times $\omega$ for $v$ and $\omega^2$ for $a$.
5. At $\theta=90^\circ$: $v=-r\omega$ exactly. For $x=R[\cos\theta+\sqrt{9-\sin^2\theta}]$, $R=150$ mm, $120$ rpm, $\theta=60^\circ$: $v=-1917$ mm/s, $a=-7908$ mm/s$^2$.

**Traps & conventions.** The **sign** depends on the origin of $\theta$ [^dc-convention]. Keep in., ft or mm, m consistent.

**Sanity check.** $|v|\le1.05\,r\omega$ for $n\ge3$. English units: $r=4$ in., $L=16$ in., $900$ rpm, $\theta=45^\circ$: $v=-26.20$ ft/s, $a=-2106$ ft/s$^2$ (approximation $-26.14$, $-2094$); $|a|_{\max}=3701$ ft/s$^2$.

### Pattern 5. Four-bar position, transmission angle, toggle

**Spot it.** Four link lengths, "transmission angle", "minimum", "rocker swing", "Grashof".

**3-Minute Steps.**
1. Grashof test $s+l\le p+q$ ([[Mechanisms, Linkages and Mobility]]).
2. $\cos\angle ABO_4=(b^2+c^2-d^2-a^2+2ad\cos\theta_2)/(2bc)$ at $\theta_2=0$ and $180^\circ$; take the acute angle.
3. Toggles: triangle $O_2O_4B$ with $|O_2B|=a+b$ and $b-a$, law of cosines.
4. Swing $\psi=\theta_{4,\max}-\theta_{4,\min}$.

**Traps & conventions.** $\mu$ is **acute**; some texts quote $|90^\circ-\mu|$ [^mu-def].

**Sanity check.** $a=50$, $b=120$, $c=100$, $d=140$ mm: $a+d=190<220$; $\mu(0)=47.2^\circ$, $\mu(180^\circ)=60.8^\circ$; $\mu_{\min}=47.2^\circ$.

### Pattern 6. Coriolis and quick-return mechanisms

**Spot it.** "Slider on a rotating arm", "Whitworth", "slotted lever", "shaper", "time ratio".

**3-Minute Steps.**
1. $a_c=2\omega v_{\text{rel}}$, direction $v_{\text{rel}}$ turned $90^\circ$ in the sense of $\omega$.
2. Slotted lever: $\psi=2\arcsin(a/d)$, $Q=(180+\psi)/(180-\psi)$.
3. Whitworth: $\alpha=2\arccos(d/a)$, $Q=(360-\alpha)/\alpha$.
4. Shaper $3:2$ means $\psi=36^\circ$, $a/d=0.309$.

**Traps & conventions.** No Coriolis in the slider-crank. $Q$ is slow over fast time, so $Q>1$.

**Sanity check.** $v_{\text{rel}}=0.8$ m/s at $5$ rad/s: $8$ m/s$^2$. $a=60$, $d=150$ mm: $Q=1.71$.

### Pattern 7. Particle motion from $x(t)$

**Spot it.** "Position $x=\ldots t^2\ldots$", "particle on the curve $y=f(x)$ with $x=g(t)$", speed or acceleration at a time.

**3-Minute Steps.**
1. $v_x=\dot x$, $a_x=\ddot x$.
2. If $y=f(x)$: $v_y=f'\dot x$, $a_y=f''\dot x^2+f'\ddot x$.
3. Magnitude $=\sqrt{(\cdot)_x^2+(\cdot)_y^2}$ at the stated time.

**Traps & conventions.** Evaluate $x$ **before** $f'(x)$. Negative $a$ on a line does not mean slowing unless $v>0$.

**Sanity check.** $x=3t^2-1$, $y=x^2/10$, $t=2$: $x=11$, $\dot x=12$, $\ddot x=6$, $\dot y=26.4$, $\ddot y=42$; $v=29.00$, $a=42.43$.

### Pattern 8. Rolling-contact cylinders

**Spot it.** "Pure rolling contact", "speed ratio", "center distance", "same" or "opposite direction".

**3-Minute Steps.**
1. $N_1/N_2=D_2/D_1$ (inverse to diameter).
2. **Opposite direction** (external): $C=(D_1+D_2)/2$. **Same direction** (internal): $C=(D_2-D_1)/2$.
3. A chain A:B:C: diameters from the ratios, then add successive center distances.

**Traps & conventions.** "Same direction" is **internal** contact: the **difference** of radii. The pitch point is the instantaneous center ([[Gears and Gear Trains]], Gears and Gear Trains).

**Sanity check.** Ratio $2.4$, small cylinder $25$ cm: $D_2=60$; same direction $C=17.5$ cm, opposite $42.5$ cm. A:B:C $=6:3:2$, $D_A=12$: $D_B=24$, $D_C=36$; $C_{AB}=18$, $C_{BC}=30$, total $48$ cm.

---

## Appendix A. Formula sheet

**Notation.** Links 1 ground, 2 crank ($a$ or $r$), 3 coupler or rod ($b$ or $L$), 4 rocker ($c$); ground $d$; $\theta_i$ counterclockwise from the ground line; $\omega=2\pi N/60$; $n=L/r$.

| Quantity | Relation |
|---|---|
| Four-bar loop | $ae^{j\theta_2}+be^{j\theta_3}-ce^{j\theta_4}-d=0$ |
| Point velocity, acceleration | $\mathbf v=j\omega\,re^{j\theta}$; $\mathbf a=(j\alpha-\omega^2)\,re^{j\theta}$ |
| Relative motion | $\mathbf v_B=\mathbf v_A+\mathbf v_{B/A}$; $\mathbf a_B=\mathbf a_A+\mathbf a^n_{B/A}+\mathbf a^t_{B/A}$ |
| Freudenstein | $K_1\cos\theta_4-K_2\cos\theta_2+K_3=\cos(\theta_2-\theta_4)$; $K_1=d/a$, $K_2=d/c$, $K_3=(a^2-b^2+c^2+d^2)/(2ac)$ |
| Output angle | $\theta_4=2\arctan[(-B\pm\sqrt{B^2-4AC})/(2A)]$, $A,B,C$ of Section 2.2 (minus: open) |
| Coupler angle | $\theta_3=\operatorname{atan2}(c\sin\theta_4-a\sin\theta_2,\ d+c\cos\theta_4-a\cos\theta_2)$ |
| Transmission angle | $\cos\angle ABO_4=(b^2+c^2-d^2-a^2+2ad\cos\theta_2)/(2bc)$ |
| Mechanical advantage | $T_4/T_2=\omega_2/\omega_4=c\sin\mu/(a\sin\gamma)$ |
| Four-bar $\omega$ | $\omega_3=\dfrac{a\omega_2\sin(\theta_4-\theta_2)}{b\sin(\theta_3-\theta_4)}$, $\omega_4=\dfrac{a\omega_2\sin(\theta_2-\theta_3)}{c\sin(\theta_4-\theta_3)}$ |
| Four-bar $\alpha$ | $\alpha_3=\dfrac{CD-AF}{AE-BD}$, $\alpha_4=\dfrac{CE-BF}{AE-BD}$ (Equation 10.1) |
| IC count; ratio | $N=n(n-1)/2$; $\omega_j/\omega_i=\overline{I_{1i}I_{ij}}/\overline{I_{1j}I_{ij}}$ (positive if $I_{ij}$ outside) |
| Rolling wheel | $\omega=v_O/R$, $v_P=\omega\,\overline{IP}$ |
| Slider-crank $x$ | $r\cos\theta+\sqrt{L^2-r^2\sin^2\theta}$; offset $\sqrt{L^2-(r\sin\theta-e)^2}$ |
| Stroke | $2r$; offset $\sqrt{(L+r)^2-e^2}-\sqrt{(L-r)^2-e^2}$ |
| Offset time ratio | $Q=(180+\alpha)/(180-\alpha)$, $\alpha=\arcsin\frac{e}{L-r}-\arcsin\frac{e}{L+r}$ |
| Piston $v$, $a$ (exact) | $v=-r\omega[\sin\theta+\sin2\theta/(2\sqrt{n^2-\sin^2\theta})]$; $a=-r\omega^2[\cos\theta+(n^2\cos2\theta+\sin^4\theta)/(n^2-\sin^2\theta)^{3/2}]$ |
| Piston $v$, $a$ ($n$ form) | $v\approx-r\omega[\sin\theta+\sin2\theta/(2n)]$; $a\approx-r\omega^2[\cos\theta+\cos2\theta/n]$ |
| Dead-center $a$ | $-r\omega^2(1+1/n)$ at $\theta=0$; $+r\omega^2(1-1/n)$ at $180^\circ$ |
| Slider-crank by IC | $v_B=\omega_2\,\overline{O_2I_{24}}$; rod $|\omega_3|=r\omega\cos\theta/(L\cos\phi)$ |
| Slotted link | $\ddot{\mathbf R}=[(\ddot\rho-\rho\omega_4^2)+j(\rho\alpha_4+2\dot\rho\omega_4)]e^{j\theta_4}$; $a_c=2\omega v_{\text{rel}}$ |
| Quick return | slotted lever $Q=(180+\psi)/(180-\psi)$, $\psi=2\arcsin(a/d)$; Whitworth $Q=(360-\alpha)/\alpha$, $\alpha=2\arccos(d/a)$ |

---

## Appendix B. Board traps

1. **$N=n(n-1)/2$ counts the frame.** A four-bar has six centers.
2. **An instant center is not a point "about which another body does not rotate".** It is the point of equal velocity; with one body fixed, the other turns about it. *(Francis, No. 52)*
3. **A sliding pair's center is at infinity**, perpendicular to the slide.
4. **Sign of the velocity ratio.** $I_{ij}$ outside the ground-link centers: same sense; between them: opposite.
5. **Transmission angle is the acute angle**: $\angle ABO_4=121.6^\circ$ is reported as $58.4^\circ$. Some texts quote $|90^\circ-\mu|$.
6. **Toggle and dead-center positions are collinear positions.** The driver's torque is zero and the mechanical advantage infinite there.
7. **Two circuits.** Equation 2.3 gives two $\theta_4$ for one $\theta_2$; a crank-rocker does not change circuit while the crank drives.
8. **Coriolis needs both a rotating link and sliding on it.** It is absent in the slider-crank and the Scotch yoke.
9. **A uniformly turning crank has radial acceleration only**, $a\omega^2$ toward the center.
10. **Angle origin and sign of the piston velocity.** $\theta$ from the outer dead center with $x$ from $O_2$ gives $v<0$ for $0<\theta<180^\circ$; other texts give the opposite sign. [^dc-convention]
11. **The $n=L/r$ approximation** is exact for the dead-center accelerations and for $v$ at $90^\circ$, not elsewhere, and it fails for short rods ($n<3$).
12. **Rolling wheel.** Measure from the contact point; the top moves at $2v$, the point at axle height at $\sqrt2\,v$.
13. **Units.** $\omega=2\pi N/60$; mm/s$^2$ to m/s$^2$ is $/1000$.
14. **Time ratio $Q$** is slow stroke over fast stroke; the shaper's $3:2$ means $\psi=36^\circ$, $a/d=0.309$.

---

## Appendix C. Source index

| Source | Cited as | Used in |
|---|---|---|
| Norton, *Design of Machinery*, position, velocity and acceleration analysis | *(Norton, position analysis)*, *(... velocity analysis)*, *(... acceleration analysis)* | Sections 1 to 11: loop notation, Freudenstein equation, transmission angle, mechanical advantage, closed-form velocity and acceleration, slotted link |
| Myszka, *Machines and Mechanisms*, position, velocity and acceleration chapters | background | graphical constructions, polygon procedures |
| Uicker, Pennock and Shigley, *Theory of Machines and Mechanisms*, displacement, velocity and acceleration chapters | *(Uicker, Pennock and Shigley, instant centers)* | Sections 3 and 6: transmission angle, Aronhold-Kennedy theorem |
| Khurmi and Gupta, *Theory of Machines*, velocity and acceleration in mechanisms, instantaneous centre method, quick-return mechanisms | *(Khurmi and Gupta, velocity in mechanisms)*, *(... acceleration in mechanisms)*, *(... instantaneous centre method)* | Sections 5, 6, 8, 9, 11: polygons, centers, piston formulas |
| Francis, *MDSP Practice Problems 1* (no page numbers in the working file) | *(Francis, No. 48 to 52)* | Section 2 (Grashof terms, Nos. 48 to 51); Section 6.1 and Appendix B (No. 52) |

The working set has no page-level text of the four textbooks. Citations are by chapter topic; **page and chapter numbers were not checked in the cloud** and are to be added against John's copies. Worked examples are built on the relations of the cited chapters, with dimensions chosen for this pack. Every worked number was recomputed in Python (closed form, loop closure of the vector equations, numerical differentiation).

[^mu-def]: Norton and most texts define the transmission angle as the acute angle between the coupler and the output link (equivalently, the angle at the output pin when it does not exceed $90^\circ$), and recommend $\mu_{\min}\ge40^\circ$. Some texts report the deviation from the ideal, $|90^\circ-\mu|$, and quote a limit of $50^\circ$; the two statements are the same condition. *(Norton, position analysis; Uicker, Pennock and Shigley, transmission angle)*

[^dc-convention]: This pack measures $\theta$ from the **outer dead center** (crank and rod extended, slider at $x=L+r$) and $x$ from the crank center $O_2$, which makes $v<0$ for $0<\theta<180^\circ$. A text that measures the piston displacement from the end of the stroke at which the crank angle starts, in the direction of piston travel, writes $v=+r\omega[\sin\theta+\sin2\theta/(2n)]$ and $a=+r\omega^2[\cos\theta+\cos2\theta/n]$: the magnitudes agree and only the sign and the origin differ. Check the stated origin of $\theta$ and the direction of $x$ before comparing a signed answer with a printed key. *(Norton, position analysis; Khurmi and Gupta, velocity and acceleration in mechanisms)*
