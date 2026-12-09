---
type: reading-pack
area: Machine Design, Materials and Shop Practice
subject: Machine Elements
topic: "Mechanisms & kinematics of machinery"
subtopic:
  - Cams & followers
concepts:
  - Cam and follower classification and nomenclature
  - Displacement diagram, SVAJ diagrams, fundamental law of cam design
  - Uniform velocity, parabolic, SHM, cycloidal, modified trapezoidal, 3-4-5 and 4-5-6-7 motion
  - Pressure angle, prime circle and base circle sizing, offset follower
  - Graphical and analytical profile of a roller follower
  - Radius of curvature, undercutting, flat-faced follower sizing
  - Follower spring preload and jump speed
sources:
  - "Norton, Design of Machinery, chapter on cam design (Ch. 8)"
  - "Uicker, Pennock and Shigley, Theory of Machines and Mechanisms, chapter on cam design (Ch. 6)"
  - "Myszka, Machines and Mechanisms, chapter on cams"
  - "Khurmi and Gupta, Theory of Machines, chapter on cams (Ch. 20)"
status: unread
board-subject: MD
tags:
  - cams
  - followers
  - svaj
  - pressure-angle
semester: 3rd Year - 2nd Semester
needs:
  - "[[Position, Velocity and Acceleration Analysis]]"
  - "[[Differentiation Fundamentals and Techniques]]"
---

# Cams and Followers

> [!abstract] Overview
> - **Sections 1 and 2:** classification of cams and followers, cam nomenclature and the displacement diagram.
> - **Section 3:** the fundamental law of cam design, SVAJ diagrams, the seven standard motion programs and a table of peak velocity, acceleration and jerk coefficients.
> - **Section 4:** pressure angle and the minimum prime circle.
> - **Sections 5 and 6:** graphical and analytical profile generation, radius of curvature, undercutting, flat-faced followers.
> - **Section 7:** follower spring preload and jump speed.
> - **Worked examples:** eleven, every number recomputed in Python. The board problem types (peak acceleration of a named program, cam rotation for a given rise, minimum prime circle, contact width) are collected in the Board-Exam Solving Guide.

**Sources.** Standard kinematics-of-machinery texts, cited by chapter only: Robert L. Norton, *Design of Machinery*, cam design chapter *(Norton, Ch. 8)*; J. J. Uicker, G. R. Pennock and J. E. Shigley, *Theory of Machines and Mechanisms*, cam design chapter *(Uicker et al., Ch. 6)*; David H. Myszka, *Machines and Mechanisms*, cam chapter *(Myszka, cams chapter)*; and R. S. Khurmi and J. K. Gupta, *Theory of Machines*, cam chapter *(Khurmi and Gupta, Ch. 20)*, which supplies the Philippine board vocabulary. No lecture deck exists for this lesson; Appendix C lists what each source contributes and what was not checked.

**How to read this pack.** Sections 1 and 2 are vocabulary and carry most of the board's definition questions. Section 3 is the calculation core: every peak-acceleration question reduces to one coefficient from one table. Sections 4 to 6 give cam size and geometry; Section 7 links the motion program to the spring. Mobility is in [[Mechanisms, Linkages and Mobility]]; the instantaneous-centre method behind the pressure angle is in [[Position, Velocity and Acceleration Analysis]]; inertia forces of whole mechanisms are in [[Force Analysis, Balancing and Flywheels]]; gear trains that drive camshafts are in [[Gears and Gear Trains]].

**Assumed background.** Rigid-body kinematics, angular velocity and instantaneous centres ([[Dynamics of Rigid Bodies Overview]], [[Position, Velocity and Acceleration Analysis]]); free-body diagrams ([[Statics of Rigid Bodies Overview]]); spring rate and preload ([[Mechanical Springs]]); polynomial differentiation and trigonometry.

**Notation.** $h$ lift (stroke) of the follower; $\theta$ cam angle; $\beta$ cam angle of one motion segment, in radians in every formula; $x=\theta/\beta$ the normalized cam angle; $s$, $v$, $a$, $j$ follower displacement, velocity, acceleration, jerk; $\omega$ cam angular velocity (rad/s, constant); $R_b$ base-circle radius; $R_p$ prime-circle radius; $R_r$ roller radius; $\phi$ pressure angle; $\varepsilon$ follower offset; $\rho$ radius of curvature; primes denote $d/d\theta$ unless stated.

> [!tip] Quick fact
> Time of one segment: $t=\beta/\omega$. With $\beta$ in degrees and speed in rpm, $t=\beta^\circ/(6\,\text{rpm})$ seconds. Convert the cam speed to rad/s and every cam angle to radians before using any formula in this pack.

---

## 1. Cam-follower mechanisms and classification

### 1.1 The cam-follower pair

A **cam** is a machine element, usually rotating, whose contour or groove drives a **follower** through a prescribed motion. The pair converts continuous rotation (or translation) of the cam into reciprocating or oscillating motion of the follower, and, unlike a linkage, it can produce any motion program including **dwells** (stretches of zero follower motion), which a four-bar linkage cannot hold exactly. The cost is a **higher pair**: contact is along a line or point, so contact stress and wear govern the life of the pair *(Norton, Ch. 8; Khurmi and Gupta, Ch. 20)*.

> [!info] Cam, follower, higher pair
> A **cam** is a rotating or translating element that imparts a prescribed motion to a **follower** by direct contact. Cam and follower form a **higher pair** (point or line contact), in contrast to the **lower pairs** (revolute, prismatic) of a linkage, which have surface contact.
>
> Mobility check by the Gruebler count: cam, follower, frame make $n=3$ links; the cam-frame revolute and the follower-frame prismatic joint are two lower pairs ($j_1=2$), and the contact is one higher pair ($j_2=1$). $F=3(n-1)-2j_1-j_2=3(2)-2(2)-1=1$. A roller adds a link and a revolute pair ($F=2$); the extra freedom is the roller's idle spin. The count is explained in [[Mechanisms, Linkages and Mobility]].
>
> *(Norton, Ch. 8; Khurmi and Gupta, Ch. 20)*

A common board question asks which kind of pair a cam with a roller follower makes; the answer is a **higher pair**.

> [!tip] Quick fact
> Cam and follower: **higher pair**. Cam, follower and frame: **one degree of freedom**. A cam can hold a dwell exactly; a linkage can only approximate one.

### 1.2 Types of cams

![[8.3-01-cam-types.png|720]]
*Three families of cam. The disk cam turns in a plane perpendicular to the follower motion; the cylindrical cam moves the follower parallel to its axis; the translating cam slides. Schematic, after Norton Ch. 8 and Khurmi and Gupta Ch. 20.*

The classification used in the board vocabulary follows the direction of follower motion relative to the cam axis *(Khurmi and Gupta, Ch. 20)*:

| Cam | Description | Follower motion |
|---|---|---|
| **Disk (plate, radial) cam** | Profile cut on the edge of a plate rotating about a fixed axis | Reciprocates or oscillates in a plane **perpendicular** to the cam axis |
| **Cylindrical (barrel) cam** | Groove or edge cut on the surface of a cylinder | Reciprocates or oscillates in a plane **parallel** to the cam axis |
| **Translating (wedge) cam** | Wedge or plate that slides | Follower moves along a path set by the sliding contour |
| Spiral, conjugate, globoidal, spherical cams | Special forms (a globoidal cam turns on a surface of revolution; a conjugate cam is a matched pair that drives the follower in both directions) | Used where a plain disk cannot give the required motion or closure |

> [!tip] Quick fact
> **Radial** (disk) cam: follower motion in a plane **perpendicular** to the cam axis. **Cylindrical** cam: follower motion **parallel** to the axis. A "radial cam" and a "disk cam" are the same thing.

### 1.3 Types of followers

![[8.3-02-follower-types.png|640]]
*Follower classification by contact shape and by line of motion: knife-edge, roller, flat-faced, spherical, offset, oscillating. Schematic, after Norton Ch. 8.*

Followers are classified three ways *(Khurmi and Gupta, Ch. 20; Norton, Ch. 8)*:

| Basis | Types |
|---|---|
| Shape of the contact surface | **Knife-edge** (point contact, high wear, used only at low load), **roller** (rolling contact, lowest wear, the most common), **flat-faced** (mushroom), **spherical-faced** |
| Motion | **Translating** (reciprocating) in a straight line, or **oscillating** (rotating) on a pivoted arm |
| Line of motion | **Radial**, when the stroke line passes through the cam centre, or **offset**, when it does not |

The roller follower is the usual choice because it replaces sliding with rolling friction; its cam **profile** is not the path of the roller centre, which is the **pitch curve** (Section 2). A flat-faced follower has zero pressure angle, so it permits a small cam, but it cannot follow a concave profile and needs a face wide enough to cover the contact point (Section 6).

### 1.4 Closure

A cam only pushes. Contact in the other direction is kept by **force closure** (a spring or gravity, analysed in Section 7) or by **form closure** (positive drive): a groove, or a second **conjugate** cam, constrains the follower both ways, so no spring is needed at the cost of tighter manufacture.

---

## 2. Cam nomenclature and the displacement diagram

### 2.1 Nomenclature

![[8.3-03-cam-nomenclature.png|560]]
*Disk cam with a roller follower at a cam angle of 45 degrees: trace point, pitch curve, base and prime circles, lift, roller, instantaneous centre I and pressure angle. Computed geometry: R_b = 40 mm, R_r = 10 mm, h = 25 mm, cycloidal rise.*

> [!info] Cam terms
> **Trace point**: the reference point of the follower, the knife edge itself, the centre of a roller, or the centre of a spherical face. It generates the pitch curve.
>
> **Pitch curve**: the path of the trace point relative to the cam, found by inversion (Section 5). For a knife-edge follower the pitch curve **is** the cam profile; for a roller follower the profile is the inward offset of the pitch curve by the roller radius.
>
> **Prime circle**: the smallest circle about the cam centre that is tangent to the pitch curve. Radius $R_p$. The follower starts its rise from a trace point on the prime circle.
>
> **Base circle**: the smallest circle about the cam centre that is tangent to the cam **profile**. Radius $R_b$. For a roller follower $R_b=R_p-R_r$; for a knife-edge or flat-faced follower the base circle and the prime circle coincide.
>
> **Lift (stroke, throw)** $h$: the greatest displacement of the follower from its lowest position.
>
> **Pressure angle** $\phi$: the angle between the line of motion (stroke line) of the follower and the **normal to the pitch curve** at the trace point.
>
> **Pitch point**: the point on the pitch curve at which the pressure angle is greatest. The circle through the pitch points about the cam centre is the **pitch circle** in Khurmi and Gupta's vocabulary.
>
> **Cam angle**: the angle of rotation of the cam for a definite displacement of the follower.
>
> *(Khurmi and Gupta, Ch. 20; Norton, Ch. 8)*

> [!question] Theory check: pitch circle against prime circle
> Khurmi and Gupta call the point of maximum pressure angle the **pitch point**; Norton uses only **prime circle** and **base circle**. For a board question the pitch point is the point of maximum pressure angle.

> [!tip] Quick fact
> **Base circle** (smallest circle tangent to the cam **profile**) fixes the size of a cam with a flat-faced follower. **Prime circle** (tangent to the **pitch curve**) fixes the size of a cam with a roller follower. $R_p=R_b+R_r$.

### 2.2 The displacement diagram

The motion required of the follower is stated as a **displacement diagram**: follower displacement $s$ plotted against cam angle $\theta$. A cam cycle is a sequence of segments, **rise** (ascent), **dwell** at the top, **return** (descent) and **dwell** at the bottom, whose angles sum to 360 degrees. The angle of one segment is its $\beta$; a cam with no dwell between rise and return (rise-return, RR) uses two segments, while one with both dwells (dwell-rise-dwell-return, DRDR) uses four *(Norton, Ch. 8)*.

![[8.3-04-displacement-diagram.png|600]]
*Displacement diagram of the cam in Figure 8.3-03: rise 90 degrees, dwell 60, return 150, dwell 60, lift 25 mm, cycloidal rise and return.*

Khurmi and Gupta name the segment angles: the **angle of ascent** (rise), **angle of dwell**, **angle of descent** (return), and the **angle of action**, the total cam rotation from the start of the rise to the end of the return. For the cam above the angle of action is $90+60+150=300^\circ$.

> [!tip] Quick fact
> A cam with constant angular velocity $\omega$ maps cam angle to time: $\theta=\omega t$. The derivatives with respect to time are $\omega$, $\omega^2$ and $\omega^3$ times the derivatives with respect to cam angle: $v=\omega\,ds/d\theta$, $a=\omega^2 d^2s/d\theta^2$, $j=\omega^3 d^3s/d\theta^3$.

---

## 3. Follower motion programs

### 3.1 The fundamental law of cam design

The follower motion function is chosen by the designer. A function with a jump in velocity has an infinite acceleration at the jump; a function with a jump in acceleration has an infinite **jerk** at the jump. Real followers have mass and elasticity, so an abrupt force step excites vibration, noise and wear. The design rule that follows, the **fundamental law of cam design**, is *(Norton, Ch. 8)*:

> [!info] Fundamental law of cam design
> The cam-follower motion function must be **continuous in displacement, velocity and acceleration** across the whole cam cycle, including every joint between segments (rise to dwell, dwell to return, and so on). Equivalently, the **jerk must be finite** everywhere, since a jump in acceleration is an infinite jerk.
>
> The law is mandatory for cams that run above very low speeds. At very low speed inertia forces are negligible and a program that breaks the law may still be used.
>
> *(Norton, Ch. 8)*

The law fixes the **boundary conditions** of every segment. A rise from rest to rest joined to dwells has

$$s(0)=0,\quad v(0)=0,\quad a(0)=0,\quad s(\beta)=h,\quad v(\beta)=0,\quad a(\beta)=0$$

six conditions. The three at $x=0$ remove the constant, linear and quadratic terms of a polynomial, and the three at $x=1$ fix the remaining three constants; the result is the 3-4-5 polynomial (Section 3.3). Requiring jerk also to be zero at both ends adds two conditions and gives the 4-5-6-7 polynomial.

Checking a program against the law is a short test: **evaluate $v$ and $a$ at both ends of the segment**. If either is nonzero where the neighbour is a dwell, the program breaks the law there.

### 3.2 Normalized formulation and peak coefficients

Write the rise as $s=h\,f(x)$ with $x=\theta/\beta$ and $f(0)=0$, $f(1)=1$. Because $\theta=\omega t$ and $\beta$ is in radians,

$$v=\frac{h\omega}{\beta}f'(x),\qquad a=\frac{h\omega^2}{\beta^2}f''(x),\qquad j=\frac{h\omega^3}{\beta^3}f'''(x)$$

The maximum magnitudes of the three normalized functions are the **peak coefficients** $C_v=|f'|_{\max}$, $C_a=|f''|_{\max}$, $C_j=|f'''|_{\max}$, so

$$v_{\max}=C_v\frac{h\omega}{\beta},\qquad a_{\max}=C_a\frac{h\omega^2}{\beta^2},\qquad j_{\max}=C_j\frac{h\omega^3}{\beta^3}$$

With the rise time $T=\beta/\omega$ these read $v_{\max}=C_vh/T$ and $a_{\max}=C_ah/T^2$. Every peak-speed and peak-acceleration question on the board is one substitution into these lines once the program's coefficient is known.

> [!tip] Quick fact
> Peak velocity $=C_v\,h/T$; peak acceleration $=C_a\,h/T^2$; peak jerk $=C_j\,h/T^3$, with $T=\beta/\omega$ the time of the rise (or return) segment. Halving $T$ quadruples the acceleration.

### 3.3 The programs

All formulas below are for a **rise** of height $h$ over cam angle $\beta$, with $x=\theta/\beta$. A **return** is the mirror image, $s_{\text{ret}}=h[1-f(x)]$, with velocity and jerk of opposite sign and the same magnitudes *(Norton, Ch. 8; Khurmi and Gupta, Ch. 20)*.

**Uniform velocity (constant velocity).**

$$s=hx,\qquad v=\frac{h\omega}{\beta},\qquad a=0$$

The velocity jumps from zero to $h\omega/\beta$ at the start and back to zero at the end, so the acceleration is an infinite impulse at both ends. Used alone only at very low speed.

**Parabolic (uniform acceleration and retardation, constant acceleration).** Constant acceleration $+A$ for the first half of the rise and $-A$ for the second half:

$$s=\begin{cases}2hx^2&0\le x\le\tfrac12\\ h\,[1-2(1-x)^2]&\tfrac12\le x\le1\end{cases}\qquad v=\frac{h\omega}{\beta}\begin{cases}4x\\4(1-x)\end{cases}\qquad a=\pm\frac{4h\omega^2}{\beta^2}$$

It has the **lowest peak acceleration** of any rest-to-rest program ($C_a=4$) but the acceleration jumps at the start, the middle and the end, three infinite-jerk points.

**Simple harmonic motion (SHM).** The follower moves like the projection of a point on a circle of diameter $h$ turning through $180^\circ$ as the cam turns $\beta$:

$$s=\frac h2\left(1-\cos\pi x\right),\quad v=\frac{\pi h\omega}{2\beta}\sin\pi x,\quad a=\frac{\pi^2h\omega^2}{2\beta^2}\cos\pi x,\quad j=-\frac{\pi^3h\omega^3}{2\beta^3}\sin\pi x$$

Velocity is zero at both ends, but **the acceleration is $\pm\pi^2h\omega^2/(2\beta^2)$ at the ends, not zero**. Going from a dwell (zero acceleration) to the start of the rise is a jump in acceleration, an infinite jerk, so SHM breaks the fundamental law at a dwell. A rise **directly followed by a return with no dwell** is the exception: the acceleration at the join is $-\pi^2h\omega^2/(2\beta^2)$ on both sides, so the double-harmonic RR cam is continuous *(Norton, Ch. 8)*.

**Cycloidal.** The displacement is the distance advanced along the line of rolling by a point on the rim of a circle of circumference $h$ as the circle makes one revolution, which gives

$$s=h\left(x-\frac{\sin 2\pi x}{2\pi}\right),\quad v=\frac{h\omega}{\beta}\left(1-\cos2\pi x\right),\quad a=\frac{2\pi h\omega^2}{\beta^2}\sin2\pi x,\quad j=\frac{4\pi^2h\omega^3}{\beta^3}\cos2\pi x$$

Velocity and **acceleration are zero at both ends**, the jerk is finite, and every derivative is smooth, so cycloidal motion satisfies the law and produces little vibration. The cost is a high peak acceleration ($C_a=2\pi=6.283$) and the highest peak velocity of the family ($C_v=2$).

**Polynomial programs.** Choose $f(x)$ as a polynomial and solve for the constants that meet the boundary conditions. For the **3-4-5 polynomial**, $f=C_3x^3+C_4x^4+C_5x^5$ (the constant, linear and quadratic terms vanish because $s=v=a=0$ at $x=0$). The three end conditions at $x=1$ are

$$C_3+C_4+C_5=1,\qquad 3C_3+4C_4+5C_5=0,\qquad 6C_3+12C_4+20C_5=0$$

whose solution (checked in Python with a linear solve) is $C_3=10$, $C_4=-15$, $C_5=6$:

$$s=h\,(10x^3-15x^4+6x^5),\quad v=\frac{h\omega}{\beta}(30x^2-60x^3+30x^4),\quad a=\frac{h\omega^2}{\beta^2}(60x-180x^2+120x^3)$$

The jerk $60-360x+360x^2$ (times $h\omega^3/\beta^3$) is finite but **not zero at the ends** ($\pm60$). For the **4-5-6-7 polynomial**, $f=C_4x^4+\dots+C_7x^7$ with four end conditions at $x=1$ ($f=1$, $f'=f''=f'''=0$) gives $C_4=35$, $C_5=-84$, $C_6=70$, $C_7=-20$:

$$s=h\,(35x^4-84x^5+70x^6-20x^7)$$

This one has zero jerk at both ends as well as zero acceleration, so its acceleration and jerk curves start smoothly from the dwells. It is paid for with the largest peak acceleration of the family ($C_a=7.513$).

**Modified trapezoid.** The acceleration is a trapezoid whose sloping sides are quarter sine waves, so the jerk is finite. With $A_0$ the peak acceleration (in units of $h\omega^2/\beta^2$) the segments are

| Segment of $x$ | Acceleration $f''(x)$ |
|---|---|
| $0$ to $1/8$ | $A_0\sin 4\pi x$ (rising quarter sine) |
| $1/8$ to $3/8$ | $A_0$ (constant) |
| $3/8$ to $5/8$ | $A_0\cos 4\pi(x-\tfrac38)$ (falls through zero to $-A_0$) |
| $5/8$ to $7/8$ | $-A_0$ (constant) |
| $7/8$ to $1$ | $-A_0\cos 4\pi(x-\tfrac78)$ (returns to zero) |

Integrating twice from rest and requiring $f(1)=1$ gives $A_0=4.8881$, evaluated numerically in Python, so the peak acceleration coefficient is $C_a=4.888$, the **lowest of the programs that obey the fundamental law**. The peak jerk is $4\pi A_0=61.43$ at the joints between the sine pieces and the straight pieces *(Norton, Ch. 8)*.

### 3.4 Peak coefficients

![[8.3-06-svaj-program-comparison.png|720]]
*Normalized displacement, velocity, acceleration and jerk for the rest-to-rest programs. Parabolic jerk is omitted because it is impulsive at three points. Computed from the formulas of Section 3.3.*

Every coefficient below was computed from the formulas of Section 3.3 on a fine grid in Python, and the closed forms agree with the grid values.

| Program | $C_v$ | $C_a$ | $C_j$ | $a$ at ends | Obeys the law (dwell on both sides) |
|---|---|---|---|---|---|
| Uniform velocity | 1 | infinite (impulse at ends) | infinite | impulse | No |
| Parabolic | 2 | 4 | infinite (at start, middle, end) | $\pm4$, jump at start, middle, end | No |
| SHM | $\pi/2=1.571$ | $\pi^2/2=4.935$ | 15.50 inside, infinite at the ends | $\pi^2/2=4.935$ | No (breaks at a dwell) |
| Cycloidal | 2 | $2\pi=6.283$ | $4\pi^2=39.48$ | 0 | Yes |
| Modified trapezoid | 2 | 4.888 | 61.43 | 0 | Yes |
| 3-4-5 polynomial | 1.875 | $10/\sqrt3=5.774$ | 60.00 | 0 | Yes |
| 4-5-6-7 polynomial | 2.1875 | 7.513 | 52.50 | 0 | Yes, with zero end jerk |

> [!tip] Quick fact
> Memorise $C_v$ and $C_a$ for the three board programs: **parabolic 2 and 4; SHM $\pi/2$ and $\pi^2/2$; cycloidal 2 and $2\pi$.** Ranking of peak acceleration: parabolic (4) < SHM (4.93) < cycloidal (6.28). Ranking of peak velocity: uniform (1) < SHM (1.57) < parabolic = cycloidal (2).

> [!warning] Trap: lowest peak acceleration is not the best program
> Parabolic motion has the lowest $C_a$ but an infinite jerk at three points; SHM is low in both $C_v$ and $C_a$ but has an infinite jerk at the dwell joints. Only cycloidal, modified trapezoid and the polynomials satisfy the fundamental law. Among those, the modified trapezoid has the lowest $C_a$ but the highest $C_j$; cycloidal has the lowest $C_j$ and is the standard high-speed choice.

### 3.5 SVAJ diagrams

An **SVAJ diagram** plots displacement (S), velocity (V), acceleration (A) and jerk (J) against cam angle for the whole cycle, one panel above the other with a common angle axis. It is read for three things: the **peak values** of the four curves, **continuity at the segment boundaries** (vertical lines at the joints), and the **sign of the acceleration**, which tells where the follower pushes the cam and where the spring must hold it.

![[8.3-05-svaj-cycloidal-cycle.png|600]]
*SVAJ diagram of a dwell-rise-dwell-return cam with cycloidal rise (90 degrees) and cycloidal return (120 degrees), h = 30 mm, 300 rpm. Peaks: v = 1.200 m/s, a = 75.40 m/s^2, jerk = 9.475 km/s^3 (rise).*

In the diagram, displacement and velocity are smooth through every joint, the acceleration meets the dwells at zero, and the jerk jumps at the joints, a finite jump the law allows. The longer return has the lower peak acceleration.

> [!example] Worked Example 2. Peaks and one point of a cycloidal cam cycle
> A dwell-rise-dwell-return cam turns at 300 rpm. The rise is 30 mm over 90 degrees, then a 90-degree dwell, a 120-degree cycloidal return and a 60-degree dwell. Find the peak velocity, acceleration and jerk of the rise and the return, and the displacement, velocity and acceleration at $\theta=30^\circ$ on the rise.
>
> **Basis.** Cycloidal rise and return; $\omega=300\times2\pi/60=31.416$ rad/s constant. Coefficients $C_v=2$, $C_a=2\pi$, $C_j=4\pi^2$ from Section 3.4.
>
> **Step 1. Rise, $\beta=90^\circ=1.5708$ rad.**
> $v_{\max}=2h\omega/\beta=2(30)(31.416)/1.5708=1200\ \text{mm/s}=1.200\ \text{m/s}$
> $a_{\max}=2\pi h\omega^2/\beta^2=2\pi(0.030)(986.96)/2.4674=75.40\ \text{m/s}^2$
> $j_{\max}=4\pi^2h\omega^3/\beta^3=4\pi^2(0.030)(31006)/3.8758=9475\ \text{m/s}^3$
>
> **Step 2. Return, $\beta=120^\circ=2.0944$ rad.**
> $v_{\max}=2(30)(31.416)/2.0944=900\ \text{mm/s}$
> $a_{\max}=2\pi(0.030)(986.96)/4.3865=42.41\ \text{m/s}^2$
> $j_{\max}=4\pi^2(0.030)(31006)/9.1873=3997\ \text{m/s}^3$
>
> **Step 3. At $\theta=30^\circ$ on the rise, $x=30/90=0.3333$.**
> $s=30\left(0.3333-\sin(2\pi\cdot0.3333)/(2\pi)\right)=30(0.3333-0.1378)=5.865\ \text{mm}$
> $v=(30)(31.416/1.5708)(1-\cos 120^\circ)=600(1.5)=900\ \text{mm/s}$
> $a=2\pi(0.030)(986.96/2.4674)\sin120^\circ=75.398(0.8660)=65.30\ \text{m/s}^2$
>
> > [!success] Answer
> > Rise: $v_{\max}=1.200$ m/s, $a_{\max}=75.4$ m/s$^2$, $j_{\max}=9.47$ km/s$^3$. Return: 0.900 m/s, 42.4 m/s$^2$, 4.00 km/s$^3$. At 30 degrees: $s=5.87$ mm, $v=0.900$ m/s, $a=65.3$ m/s$^2$. The shorter segment (rise) governs the cam's inertia loading.
>
> *(Method: Norton, Ch. 8)*

### 3.6 Choosing a program

| Need | Choice | Reason |
|---|---|---|
| Low or moderate speed, simple layout | SHM | Lowest $C_v$ of the usual programs, easy to draw; breaks the law at a dwell, but loads are small |
| Lowest inertia force that still obeys the law | Modified trapezoid | Lowest $C_a$ among law-satisfying programs |
| High speed, low vibration | Cycloidal | Zero end acceleration, lowest $C_j$ of the law-satisfying programs, high $C_a$ |
| Zero jerk at the dwell joints | 4-5-6-7 polynomial | Highest $C_a$ of the family |
| Rise-return with no dwell | Double SHM | Acceleration is continuous at the join |

Peak acceleration sets the inertia force and the spring, peak velocity the kinetic energy, and peak jerk the vibration. The three conflict, so the program is picked for the quantity that matters most.

> [!example] Worked Example 3. Peak values of one rise under every program (English units)
> A radial cam turning at 200 rpm raises a follower 2.5 in in 120 degrees of cam rotation. Find the peak velocity and peak acceleration for each program.
>
> **Basis.** Rise only; $\omega=200\times2\pi/60=20.944$ rad/s; $\beta=120^\circ=2.0944$ rad.
>
> **Step 1. Rise time.**
> $T=\beta/\omega=2.0944/20.944=0.1000\ \text{s}$
>
> **Step 2. Base quantities.**
> $h/T=2.5/0.1=25.00\ \text{in/s}$
> $h/T^2=2.5/0.01=250.0\ \text{in/s}^2$
>
> **Step 3. Peaks, $v_{\max}=C_vh/T$ and $a_{\max}=C_ah/T^2$.**
>
> | Program | $C_v$ | $v_{\max}$ (in/s) | $C_a$ | $a_{\max}$ (in/s$^2$) |
> |---|---|---|---|---|
> | Uniform velocity | 1 | 25.00 | infinite | impulse |
> | Parabolic | 2 | 50.00 | 4 | 1000 |
> | SHM | 1.5708 | 39.27 | 4.9348 | 1233.7 |
> | Cycloidal | 2 | 50.00 | 6.2832 | 1570.8 |
> | Modified trapezoid | 2 | 50.00 | 4.8881 | 1222.0 |
> | 3-4-5 polynomial | 1.875 | 46.88 | 5.7735 | 1443.4 |
> | 4-5-6-7 polynomial | 2.1875 | 54.69 | 7.5132 | 1878.3 |
>
> > [!success] Answer
> > For this cam the parabolic program peaks at 1000 in/s$^2$, SHM at 1234 in/s$^2$ and cycloidal at 1571 in/s$^2$; as multiples of $h/T^2$ the ratios are $4:4.93:6.28$. In g's, cycloidal is $1570.8/386.1=4.07$ g.
>
> *(Method: Norton, Ch. 8; Khurmi and Gupta, Ch. 20)*

> [!example] Worked Example 4. Highest cam speed for an acceleration limit
> A follower rises 40 mm in 100 degrees of cam rotation with cycloidal motion. The acceleration must not exceed 50 m/s$^2$. What is the greatest cam speed? What would it be for SHM?
>
> **Basis.** Solve $a_{\max}=C_ah\omega^2/\beta^2$ for $\omega$; $\beta=100^\circ=1.7453$ rad; $h=0.040$ m.
>
> **Step 1. Cycloidal, $C_a=2\pi$.**
> $\omega=\beta\sqrt{a_{\max}/(C_ah)}=1.7453\sqrt{50/(2\pi\times0.040)}=1.7453\sqrt{198.94}=24.62\ \text{rad/s}$
> $N=24.62\times60/(2\pi)=235.1\ \text{rpm}$
>
> **Step 2. SHM, $C_a=\pi^2/2=4.9348$.**
> $\omega=1.7453\sqrt{50/(4.9348\times0.040)}=1.7453\sqrt{253.3}=27.78\ \text{rad/s}$
> $N=27.78\times60/(2\pi)=265.3\ \text{rpm}$
>
> > [!success] Answer
> > Cycloidal: **235 rpm**; SHM: **265 rpm**. The program with the smaller $C_a$ permits the faster cam, in proportion to $\sqrt{1/C_a}$ ($\sqrt{6.283/4.935}=1.128$, and $265.3/235.1=1.128$). The peak cycloidal velocity at that speed is $2h\omega/\beta=1.128$ m/s.
>
> *(Method: Norton, Ch. 8)*


---

## 4. Pressure angle and cam size

### 4.1 Pressure angle

The cam pushes the follower along the **common normal** at the contact point (friction aside). Only the component of that force along the follower's line of motion moves the follower; the component perpendicular to the stroke line presses the follower against its guide and produces friction there. The angle between the force direction (the normal to the pitch curve) and the stroke line is the **pressure angle** $\phi$. A large $\phi$ raises the side thrust on the guide, the friction in it and the risk of jamming, in the same way that a poor transmission angle ruins a four-bar linkage ([[Position, Velocity and Acceleration Analysis]]).

> [!info] Pressure angle limit
> For a **translating follower** the pressure angle should not exceed **30 degrees** during the rise (the figure in the course outline and in Norton). For an **oscillating follower** texts quote larger limits, 35 to 45 degrees depending on the author. The limit applies to the **driven stroke**; on the return, a spring or gravity moves the follower and large pressure angles are tolerated.
>
> *(Norton, Ch. 8; Khurmi and Gupta, Ch. 20)*

> [!question] Theory check: oscillating-follower limit
> Texts quote 35 or 45 degrees for oscillating followers and some use 30 for both. For a translating follower use **30 degrees** unless the problem gives its own limit.

### 4.2 Pressure angle from the instantaneous centre

Three bodies in relative motion, the cam, the follower and the frame, have three instantaneous centres that lie on one line (the Aronhold-Kennedy theorem, see [[Position, Velocity and Acceleration Analysis]]). The cam-frame centre is the cam axis $O$. The follower-frame centre of a **translating** follower lies at infinity on the perpendicular to the stroke line. The cam-follower centre $I$ therefore lies on the line through $O$ perpendicular to the stroke line, and also on the **common normal**. The velocity of the follower equals the velocity of the cam point at $I$, so $v=\omega\,\overline{OI}$ and

$$\overline{OI}=\frac{v}{\omega}=\frac{ds}{d\theta}$$

![[8.3-07-pressure-angle-geometry.png|520]]
*Pressure angle of an offset roller follower: the common normal through the roller centre and the instantaneous centre I, which lies a distance ds/dtheta from the cam axis. Computed example: R_p = 60 mm, offset 12 mm, cycloidal rise of 30 mm in 90 degrees at x = 0.4.*

For a follower whose stroke line is offset by $\varepsilon$ from the cam centre, the trace point is at height $s+\sqrt{R_p^2-\varepsilon^2}$ above the line through $O$ (the prime circle radius $R_p$ is measured to the trace point at the bottom of the stroke) and at horizontal distance $\varepsilon$ from $O$. The common normal runs from the trace point to $I$, so

$$\tan\phi=\frac{ds/d\theta-\varepsilon}{s+\sqrt{R_p^2-\varepsilon^2}}$$

For a **radial follower** ($\varepsilon=0$):

$$\tan\phi=\frac{ds/d\theta}{s+R_p}=\frac{v/\omega}{s+R_p}$$

**Sign of the offset.** In the formula $\varepsilon$ is **positive when the stroke line lies on the same side of $O$ as the point $I$** during the rise, which for a counter-clockwise cam is the side toward which the cam surface at the follower is moving upward. A positive offset lowers the rise pressure angle; the same offset raises it on the return, which a spring-driven return tolerates. The opposite offset raises the rise pressure angle *(Norton, Ch. 8)*.

> [!tip] Quick fact
> Radial roller follower: $\tan\phi=(ds/d\theta)/(R_p+s)$. The numerator is the velocity of the follower per radian of cam, $v/\omega$, in length units. The largest $\phi$ is near the **middle of the rise**, where $v$ is largest and $s$ is only about half of $h$. For uniform velocity it is at the very start, where $s=0$.

### 4.3 Effect of the design variables

$\tan\phi$ grows when $ds/d\theta$ grows and falls when the cam gets larger:

- A larger lift $h$ or a shorter rise angle $\beta$ raises $ds/d\theta\sim h/\beta$ and so $\phi$; a larger prime circle $R_p$ lowers it but makes the cam bigger.
- A program with a higher $C_v$ raises the peak $\phi$: SHM ($C_v=1.57$) gives a smaller pressure angle than cycloidal ($C_v=2$). A positive offset lowers $\phi$ on the rise.

![[8.3-08-pressure-angle-curves.png|700]]
*Left: pressure angle through a 30 mm, 90-degree rise with R_p = 45 mm; cycloidal and 3-4-5 exceed 30 degrees and SHM stays under it. Right: peak pressure angle against R_p/h for four programs.*

### 4.4 Minimum prime circle for a pressure-angle limit

Set $\phi=\phi_{\max}$ in the radial formula and solve for the prime radius needed at each cam angle:

$$R_p\ge\frac{ds/d\theta}{\tan\phi_{\max}}-s=h\left[\frac{f'(x)}{\beta\tan\phi_{\max}}-f(x)\right]$$

The prime circle must be at least the **maximum over the rise** of the bracket. For uniform velocity the maximum is at $x=0$, where the bracket is $1/(\beta\tan\phi_{\max})$ (with $\beta$ in radians), so $R_p=h/(\beta\tan\phi_{\max})$. For the other programs the maximum is found numerically. Computed values for four rise angles:

| $R_{p,\min}/h$ for $\phi_{\max}=30^\circ$ | Uniform | Parabolic | SHM | Cycloidal | Mod. trap. | 3-4-5 | 4-5-6-7 |
|---|---|---|---|---|---|---|---|
| $\beta=60^\circ$ | 1.654 | 2.808 | 2.146 | 2.839 | 2.828 | 2.636 | 3.146 |
| $\beta=90^\circ$ | 1.103 | 1.705 | 1.303 | 1.751 | 1.735 | 1.620 | 1.953 |
| $\beta=120^\circ$ | 0.827 | 1.154 | 0.892 | 1.215 | 1.194 | 1.120 | 1.364 |
| $\beta=180^\circ$ | 0.551 | 0.603 | 0.500 | 0.692 | 0.662 | 0.636 | 0.787 |

Multiply by the lift to get $R_{p,\min}$. For a roller follower the base circle is then $R_b=R_p-R_r$.

> [!example] Worked Example 5. Minimum prime circle, SHM and cycloidal
> A radial roller follower rises 30 mm in 90 degrees of cam rotation. The pressure angle on the rise must not exceed 30 degrees. Find the smallest prime-circle radius for SHM and for cycloidal motion.
>
> **Basis.** $R_p=h\,[\,f'(x)/(\beta\tan\phi_{\max})-f(x)\,]_{\max}$; $\beta=\pi/2=1.5708$ rad; $\beta\tan30^\circ=1.5708\times0.57735=0.90690$.
>
> **Step 1. SHM**, $f=(1-\cos\pi x)/2$, $f'=(\pi/2)\sin\pi x$. The bracket is largest at $x=0.4105$ (that is $\theta=36.9^\circ$):
> $f'=1.5708\sin(\pi\times0.4105)=1.5092$
> $f=(1-\cos(\pi\times0.4105))/2=0.3613$
> $R_p/h=1.5092/0.90690-0.3613=1.6641-0.3613=1.3028$
> $R_p=30\times1.3028=39.08\ \text{mm}$
>
> **Step 2. Cycloidal**, $f=x-\sin2\pi x/2\pi$, $f'=1-\cos2\pi x$. The bracket is largest at $x=0.4544$ ($\theta=40.9^\circ$):
> $f'=1-\cos(2\pi\times0.4544)=1.9592$
> $f=0.4544-\sin(2\pi\times0.4544)/(2\pi)=0.4094$
> $R_p/h=1.9592/0.90690-0.4094=2.1603-0.4094=1.7509$
> $R_p=30\times1.7509=52.53\ \text{mm}$
>
> > [!success] Answer
> > SHM: $R_{p,\min}=\mathbf{39.1\ mm}$. Cycloidal: $R_{p,\min}=\mathbf{52.5\ mm}$. The higher $C_v$ of cycloidal motion costs a 34 % larger cam for the same pressure-angle limit.
>
> *(Method: Norton, Ch. 8)*

> [!example] Worked Example 6. Effect of follower offset on the peak pressure angle
> A cycloidal rise of 30 mm in 90 degrees uses a prime circle of $R_p=60$ mm. Find the peak pressure angle for offsets of $\varepsilon=0$, $+10$ and $-10$ mm.
>
> **Basis.** $\tan\phi=(ds/d\theta-\varepsilon)/(s+\sqrt{R_p^2-\varepsilon^2})$, maximised over the rise by a 200,000-point search in Python.
>
> **Step 1. Radial** ($\varepsilon=0$): the maximum is at $\theta=41.3^\circ$:
> $s=30(0.4590-\sin(2\pi\times0.4590)/(2\pi))=12.56\ \text{mm}$ and $ds/d\theta=30(1-\cos(2\pi\times0.4590))/1.5708=37.57\ \text{mm/rad}$
> $\tan\phi=37.57/(60+12.56)=0.5178$, $\phi=27.37^\circ$
>
> **Step 2. Offset on the favourable side** ($\varepsilon=+10$ mm): the denominator carries $\sqrt{60^2-10^2}=59.16$ mm and the numerator is reduced by 10 mm:
> at $\theta=42.3^\circ$: $s=13.17$ mm, $ds/d\theta=37.85$ mm/rad, $\tan\phi=(37.85-10)/(13.17+59.16)=0.3850$
> $\phi_{\max}=21.06^\circ$
>
> **Step 3. Offset on the unfavourable side** ($\varepsilon=-10$ mm):
> at $\theta=40.3^\circ$: $s=11.89$ mm, $ds/d\theta=37.17$ mm/rad, $\tan\phi=(37.17+10)/(11.89+59.16)=0.6640$
> $\phi_{\max}=33.58^\circ$
>
> > [!success] Answer
> > $27.4^\circ$ (radial), $\mathbf{21.1^\circ}$ (offset $+10$ mm) and $\mathbf{33.6^\circ}$ (offset $-10$ mm). A 10 mm offset on the correct side lowers the peak pressure angle by about 6 degrees; on the wrong side it exceeds the 30-degree limit. For a prime circle of 50 mm and $h=25$ mm (the same ratio $R_p/h=2$) the radial value is the same $27.37^\circ$, as the cam of Section 5 shows.
>
> *(Method: Norton, Ch. 8)*

> [!tip] Quick fact
> Flat-faced translating follower: the face is perpendicular to the stroke line, so $\phi=0$ for all $\theta$. Its cam size is therefore **not** set by the pressure angle but by curvature (Section 6.3). This is why a flat-faced follower permits the smallest cam.

---

## 5. Profile generation for a roller follower

### 5.1 Inversion

The **method of inversion** gives the shape of the cam without turning it: hold the cam still and let the follower, with its guide, move around the cam in the opposite direction. If the cam turns counter-clockwise, the follower guide turns **clockwise** about $O$ by the cam angle $\theta$ while the follower slides along it by $s(\theta)$. The successive positions of the trace point form the **pitch curve**; for a roller follower the cam **profile** is the envelope of the roller circles *(Khurmi and Gupta, Ch. 20; Norton, Ch. 8)*.

### 5.2 Graphical construction

![[8.3-09-graphical-inversion.png|720]]
*Graphical construction of the rise portion for the cam of Figure 8.3-10: divided displacement diagram (left), rays turned clockwise with trace points at R_p + s, roller circles and the envelope (right).*

The steps for a knife-edge or roller follower *(Khurmi and Gupta, Ch. 20)*:

1. Draw the **prime circle** of radius $R_p$ about the cam centre. For a roller follower $R_p=R_b+R_r$.
2. Draw the **displacement diagram** and divide each rise and return segment into equal cam-angle steps (here 15 degrees). Read the displacement $s$ at each division.
3. Draw rays from $O$ at the cam angles of the divisions, **measured in the direction opposite to the cam rotation** from the stroke line.
4. On each ray lay off $R_p+s$ from $O$. The points lie on the **pitch curve**; join them with a smooth curve.
5. Draw the **roller circle** (radius $R_r$) at each point.
6. Draw the smooth curve **tangent to all the roller circles** on the inside: it is the cam profile.

Dwells are circular arcs about $O$ (radius $R_p$ at the bottom, $R_p+h$ at the top). For a flat-faced follower the profile is the envelope of the face lines, each perpendicular to its ray at distance $R_b+s$ from $O$.

### 5.3 Analytical profile

In a coordinate frame fixed to the cam, with the follower stroke line on the $y$-axis at $\theta=0$, the trace point after the cam has turned $\theta$ is, for a follower offset $\varepsilon$ and trace-point height $y_t=s+\sqrt{R_p^2-\varepsilon^2}$ above the line through $O$,

$$x_p=\varepsilon\cos\theta+y_t\sin\theta,\qquad y_p=-\varepsilon\sin\theta+y_t\cos\theta$$

For a radial follower ($\varepsilon=0$) this reduces to $x_p=(R_p+s)\sin\theta$ and $y_p=(R_p+s)\cos\theta$. The tangent to the pitch curve follows by differentiation:

$$x_p'=s'\sin\theta+y_t\cos\theta-\varepsilon\sin\theta,\qquad y_p'=s'\cos\theta-y_t\sin\theta-\varepsilon\cos\theta$$

The unit outward normal is $\mathbf n=(-y_p',\,x_p')/\sqrt{x_p'^2+y_p'^2}$ and the **cam profile** is the pitch curve displaced inward by the roller radius:

$$x_c=x_p-R_r\,n_x,\qquad y_c=y_p-R_r\,n_y$$

For a **flat-faced** radial follower the contact point on the profile is

$$x_c=(R_b+s)\sin\theta+s'\cos\theta,\qquad y_c=(R_b+s)\cos\theta-s'\sin\theta$$

which shows again that the contact point is displaced from the stroke line by $s'=ds/d\theta$. The offset form was checked against the radial form at $\varepsilon=0$; the two agree to four decimals at five cam angles.

> [!example] Worked Example 7. Complete disk-cam profile, roller follower
> Generate the profile of a radial roller-follower disk cam: base circle $R_b=40$ mm, roller radius $R_r=10$ mm, so $R_p=50$ mm. Lift $h=25$ mm. Motion: cycloidal rise over $0^\circ$ to $90^\circ$, dwell to $150^\circ$, cycloidal return to $300^\circ$, dwell to $360^\circ$. Cam turns counter-clockwise. Check the pressure angle and the radius of curvature.
>
> **Basis.** Analytical method of Section 5.3 with $\varepsilon=0$. Selected points (cam frame, mm):
>
> | $\theta$ (deg) | $s$ (mm) | pitch $x_p$ | pitch $y_p$ | profile $x_c$ | profile $y_c$ | profile radius $\sqrt{x_c^2+y_c^2}$ |
> |---|---|---|---|---|---|---|
> | 0 | 0.00 | 0.00 | 50.00 | 0.00 | 40.00 | 40.00 |
> | 30 | 4.89 | 27.44 | 47.53 | 26.31 | 37.60 | 45.89 |
> | 60 | 20.11 | 60.72 | 35.06 | 54.13 | 27.53 | 60.73 |
> | 90 | 25.00 | 75.00 | 0.00 | 65.00 | 0.00 | 65.00 |
> | 120 | 25.00 | 64.95 | -37.50 | 56.29 | -32.50 | 65.00 |
> | 150 | 25.00 | 37.50 | -64.95 | 32.50 | -56.29 | 65.00 |
> | 180 | 23.78 | 0.00 | -73.78 | 0.89 | -63.82 | 63.83 |
> | 210 | 17.34 | -33.67 | -58.32 | -26.67 | -51.17 | 57.71 |
> | 240 | 7.66 | -49.94 | -28.83 | -40.21 | -26.53 | 48.17 |
> | 270 | 1.22 | -51.22 | 0.00 | -41.30 | -1.28 | 41.32 |
> | 300 | 0.00 | -43.30 | 25.00 | -34.64 | 20.00 | 40.00 |
> | 330 | 0.00 | -25.00 | 43.30 | -20.00 | 34.64 | 40.00 |
>
> **Step 1. Check one point by hand, $\theta=30^\circ$ ($x=0.3333$).**
> $s=25(0.3333-0.1378)=4.887\ \text{mm}$, $r=R_p+s=54.887\ \text{mm}$
> $x_p=54.887\sin30^\circ=27.44$, $y_p=54.887\cos30^\circ=47.53$
> $s'=ds/d\theta=25(1-\cos120^\circ)/1.5708=23.87\ \text{mm/rad}$
> Tangent: $x_p'=23.87(0.5)+54.887(0.8660)=59.47$ and $y_p'=23.87(0.8660)-54.887(0.5)=-6.77$; $|\mathbf t|=59.85$
> Normal: $\mathbf n=(6.77,59.47)/59.85=(0.1131,0.9936)$
> Profile: $x_c=27.44-10(0.1131)=26.31$, $y_c=47.53-10(0.9936)=37.60$
>
> **Step 2. Peak pressure angle** (rise): the maximum of $\tan\phi=s'/(R_p+s)$ is at $\theta=41.3^\circ$, $s=10.46$ mm and $s'=31.30$ mm/rad, so $\tan\phi=31.30/(50+10.46)=0.5178$ and $\phi=27.37^\circ<30^\circ$. On the return the peak is $17.26^\circ$.
>
> **Step 3. Radius of curvature of the pitch curve.** The smallest convex radius is $\rho_{p,\min}=39.5$ mm at $\theta=66.2^\circ$, much larger than the roller radius of 10 mm (Section 6).
>
> > [!success] Answer
> > The profile is given by the table; it starts at 40 mm (base circle) at $\theta=0$, reaches 65 mm over the top dwell and returns to the base circle by $300^\circ$. $\phi_{\max}=27.4^\circ$ on the rise (at $\theta=41.3^\circ$) and $17.3^\circ$ on the return, both below 30 degrees; $\rho_{p,\min}=39.5$ mm, so there is no undercutting.
>
> *(Method: Khurmi and Gupta, Ch. 20; Norton, Ch. 8)*

![[8.3-10-disk-cam-profile.png|560]]
*Complete cam profile of Worked Example 7 in the cam frame with the pitch curve, base and prime circles and the roller at every 30 degrees of follower angle.*

---

## 6. Curvature limits and flat-faced followers

### 6.1 Radius of curvature

The **radius of curvature** $\rho$ is the radius of the circle that best fits the curve at a point. For the pitch curve of a radial follower in polar form $r=R_p+s(\theta)$, with $r'=ds/d\theta$ and $r''=d^2s/d\theta^2$,

$$\rho_p=\frac{\left(r^2+r'^2\right)^{3/2}}{r^2+2r'^2-r\,r''}$$

$\rho_p>0$ where the pitch curve is **convex** (curving toward the cam centre like a circle) and $\rho_p<0$ where it is **concave**. At a dwell on a circular arc, $r'=r''=0$ and $\rho_p=r$, the arc radius.

### 6.2 Undercutting of a roller follower

The roller centre follows the pitch curve; the cam profile is parallel to it at distance $R_r$ on the inside. Where the pitch curve is convex, the profile has radius of curvature $\rho_c=\rho_p-R_r$. If $R_r\ge\rho_p$ somewhere, the profile degenerates to a **cusp** (a point) at $R_r=\rho_p$ and loops through itself beyond that: the cam cannot be cut to that shape, and a cam made to the pitch curve **undercuts** the motion, the follower failing to reach the lift the program calls for. Where the pitch curve is concave the profile curvature radius is $|\rho_p|+R_r$ and there is no limit.

> [!info] Undercutting
> **Undercutting** is the removal, by a roller of too large a radius, of cam material that the follower motion program needs. It occurs when the minimum convex radius of curvature of the pitch curve is smaller than the roller radius: $\rho_{p,\min}<R_r$. Cures: a smaller roller, a larger prime circle, a gentler motion program (lower $C_v$, a longer rise angle $\beta$).
>
> *(Norton, Ch. 8)*

Practice keeps a margin: the roller radius is chosen well below $\rho_{p,\min}$ (about half or less) and below roughly 0.4 of $R_b$. Such rules of thumb differ between texts and are not board-fixed.

![[8.3-12-undercutting.png|700]]
*The same pitch curve (R_p = 30 mm, h = 25 mm, 60-degree cycloidal rise) with a roller of 8 mm and 22 mm. The larger roller makes the profile cross itself and form a cusp.*

> [!example] Worked Example 8. Undercutting check
> A cam has $R_p=30$ mm and a 25 mm cycloidal rise in 60 degrees, followed by a dwell, a cycloidal return in 120 degrees and a dwell. Is a roller of radius 8 mm acceptable? Is one of 22 mm?
>
> **Basis.** Radius of curvature of the pitch curve from Section 6.1, with $s$, $s'$, $s''$ from the cycloidal program; minimum taken over the convex region by a numerical search .
>
> **Step 1. Minimum convex radius of the pitch curve.**
> $\rho_{p,\min}=16.48$ mm at $\theta=47.2^\circ$
>
> **Step 2. Profile radius of curvature, $\rho_c=\rho_p-R_r$.**
> $R_r=8$ mm: $\rho_c=16.48-8=8.48$ mm
> $R_r=22$ mm: $\rho_c=16.48-22=-5.52$ mm
>
> > [!success] Answer
> > The 8 mm roller leaves $\rho_c=+8.5$ mm everywhere and is acceptable as far as undercutting goes. The 22 mm roller gives $\rho_c<0$: the profile has a cusp and loops, so the roller undercuts. (This small cam also has a peak pressure angle of $49.4^\circ$, above the 30-degree limit, so $R_p$ would be enlarged before a roller is chosen.)
>
> *(Method: Norton, Ch. 8)*

### 6.3 Flat-faced followers

![[8.3-11-flat-faced-follower.png|520]]
*Flat-faced translating follower on a cam of base radius 60 mm: the contact point is displaced from the stroke line by ds/dtheta, so the face must be wide enough to cover it.*

A flat-faced translating follower sits perpendicular to the stroke line, so the common normal is the stroke line itself, the pressure angle is zero and the contact point on the face is at $\overline{OI}=ds/d\theta$ from the stroke line. Two conditions size the system:

- The face must extend at least $(ds/d\theta)_{\max}=C_vh/\beta$ from the stroke line on the side of the contact, with some allowance.
- The radius of curvature of the profile at the contact point is $\rho=R_b+s+\dfrac{d^2s}{d\theta^2}$. The profile must be everywhere convex, $\rho>0$, so $R_b>-\left(s+s''\right)_{\min}$. Where the acceleration $s''$ is strongly negative (the deceleration half of the rise) the profile flattens and $\rho$ falls; the base circle must be large enough to keep $\rho$ positive, and in practice well above zero because a small $\rho$ means a high contact stress.

A flat-faced follower **cannot follow a concave profile** ($\rho<0$): the face would bridge the hollow.

> [!example] Worked Example 9. Base circle and face width, flat-faced follower
> A flat-faced follower rises 20 mm with cycloidal motion over 90 degrees. Find the smallest base-circle radius that keeps the profile convex, the profile radius of curvature for $R_b=60$ mm at its worst point, and the least face half-width.
>
> **Basis.** $\rho=R_b+s+s''$ with $s=h\,(x-\sin2\pi x/2\pi)$ and $s''=2\pi h\sin2\pi x/\beta^2$ ($\beta=1.5708$ rad, $\beta^2=2.4674$).
>
> **Step 1. Amplitude of the acceleration term.**
> $2\pi h/\beta^2=2\pi(20)/2.4674=50.93\ \text{mm}$
>
> **Step 2. Worst point of $s+s''$.** Minimum at $x=0.7394$ ($\theta=66.5^\circ$):
> $s=20(0.7394-\sin(2\pi\times0.7394)/(2\pi))=20(0.7394+0.1588)=17.96\ \text{mm}$
> $s''=50.93\sin(2\pi\times0.7394)=50.93(-0.9978)=-50.82\ \text{mm}$
> $(s+s'')_{\min}=17.96-50.82=-32.85\ \text{mm}$
>
> **Step 3. Minimum base radius.**
> $R_b>32.85\ \text{mm}$
>
> **Step 4. Profile curvature with $R_b=60$ mm.**
> $\rho_{\min}=60-32.85=27.15\ \text{mm}$
>
> **Step 5. Face half-width.**
> $(ds/d\theta)_{\max}=C_vh/\beta=2(20)/1.5708=25.46\ \text{mm}$
>
> > [!success] Answer
> > $R_b>\mathbf{32.9\ mm}$ for a convex profile; with $R_b=60$ mm, $\rho_{\min}=\mathbf{27.1\ mm}$; face half-width at least $\mathbf{25.5\ mm}$ (plus an allowance).
>
> *(Method: Norton, Ch. 8)*

### 6.4 Roller-cam contact load

The roller and the cam profile are two cylinders pressed together. A **load-stress (wear) factor** $K_c$ sets the allowable load per unit width:

$$P=\frac{K_c\,b}{N\left(\dfrac1{r_1}+\dfrac1{r_2}\right)}\quad\Rightarrow\quad b=\frac{N\,P}{K_c}\left(\frac1{r_1}+\frac1{r_2}\right)$$

with $P$ the normal contact force, $b$ the contact width, $N$ the factor of safety, $r_1$ the roller radius and $r_2$ the **radius of curvature of the cam profile** $\rho_c$ (Section 6.2). A sharp nose therefore needs a wide roller; for a flat-faced follower only $1/r_2$ remains. Units follow $K_c$: psi with lb and in. Hertz contact stress is applied to bearings in [[Rolling Contact Bearings]].

> [!example] Worked Example 10. Roller width from the load-stress factor
> The normal force between a 3/4-in.-diameter hardened-steel roller and a cast-iron cam is $P=80$ lb at a point where the cam radius of curvature is 2 in. Take $K_c=800$ psi and $N=1.25$. Find the least contact width.
>
> **Basis.** $b=(NP/K_c)(1/r_1+1/r_2)$; $r_1=0.75/2=0.375$ in. (roller radius), $r_2=2$ in.
>
> **Step 1. Curvature sum.**
> $1/r_1+1/r_2=1/0.375+1/2=2.6667+0.5=3.1667\ \text{in}^{-1}$
>
> **Step 2. Width.**
> $b=(1.25)(80)(3.1667)/800=0.3958\ \text{in}.$
>
> > [!success] Answer
> > $b=\mathbf{0.396\ in.}$ Using the roller diameter instead of its radius gives $b=0.229$ in., too narrow by a factor of 1.7.
>
> *(Method: load-stress wear form of Section 6.4)*


---

## 7. Follower dynamics: spring force and jump

### 7.1 Contact condition

A spring-closed follower of mass $m$ (the follower and every part that moves with it) is pushed up by the cam with force $N$ and pushed down by the spring, whose force is the spring rate $k$ times its compression, $k(\delta_0+s)$, where $\delta_0$ is the **preload** compression at the bottom of the stroke. Newton's second law for the follower, ignoring gravity, friction and damping, is

$$m\,a=N-k(\delta_0+s)\quad\Rightarrow\quad N(\theta)=m\,a(\theta)+k\left[\delta_0+s(\theta)\right]$$

The cam can only **push**, so $N\ge0$ is required at every cam angle. Where the acceleration is negative (the follower decelerating on the second half of the rise), $m a$ is a negative term and the spring force must supply it. If $N$ would go negative, the follower leaves the cam: **follower jump** (separation), followed by a hard return impact. The condition holds through the whole cycle, not only the rise; on the return the spring does the driving and $N=m\,a+k(\delta_0+s)$ is the same relation with the return program's $s$ and $a$.

Gravity on a vertical follower adds $\pm mg$ to the spring force and is included in the preload; the cam-follower friction and the damping force $c\,v$ reduce the required spring force slightly and are usually neglected *(Norton, Ch. 8; Uicker et al., Ch. 6)*.

For a program $a=(h\omega^2/\beta^2)f''(x)$, the contact force is

$$N(x)=m\frac{h\omega^2}{\beta^2}f''(x)+k\left[\delta_0+h f(x)\right]$$

The inertia term grows with $\omega^2$ and with the program's $C_a$; the spring term does not depend on speed. The **minimum preload** that keeps contact at a given speed is the largest value of $-m a/k-s$ over the cycle, and for a given preload there is a **jump speed** at which the minimum of $N$ reaches zero.

![[8.3-13-follower-jump.png|600]]
*Contact force during a cycloidal rise, m = 0.8 kg, k = 4 N/mm, preload 5 mm, h = 15 mm. The force stays positive at 300 rpm and goes negative (separation) at 400 and 500 rpm.*

### 7.2 Choosing the spring

The follower on its spring has a natural frequency $\omega_n=\sqrt{k/m}$. Residual vibration after a motion segment is small when $\omega_n$ is well above the frequency content of the program, which a common rule of thumb puts at ten or more times the cam speed. Raising $k$ raises $\omega_n$ but also the spring force at the top of the stroke and so the cam stress; the preload is set just above the dynamic requirement with a margin. Spring design, including surge, is in [[Mechanical Springs]].

Programs with a low $C_a$ (modified trapezoid, SHM) need less spring force at a given speed; programs with low jerk (cycloidal, 4-5-6-7) excite less vibration. **Positive drive** (a groove or conjugate cam, Section 1.4) removes the need for a spring.

> [!example] Worked Example 11. Minimum preload and jump speed
> A cycloidal rise of 15 mm in 60 degrees acts on a follower of effective mass 0.8 kg held by a spring of rate 4 N/mm. (a) What is the least preload at 300 rpm? (b) With a 5 mm preload, what is the force margin at 300 rpm? (c) At what cam speed does the follower jump?
>
> **Basis.** $N(x)=ma+k[\delta_0+s]$ with the cycloidal $a=(2\pi h\omega^2/\beta^2)\sin2\pi x$, $s=h(x-\sin2\pi x/2\pi)$; gravity and friction neglected. Search in Python over $x\in[0,1]$.
>
> **Step 1. Inertia force at 300 rpm.**
> $\omega=300\times2\pi/60=31.416\ \text{rad/s}$, $\beta=60^\circ=1.0472$ rad
> $m h\omega^2/\beta^2=0.8(0.015)(986.96)/1.0966=10.80\ \text{N}$
> Peak inertia force $=2\pi(10.80)=67.86\ \text{N}$ (at $x=\tfrac14$ and $\tfrac34$)
>
> **(a) Minimum preload.** The most critical point is not at $x=0.75$ itself but where $N$ is least, near $\theta=43.4^\circ$ ($x=0.7238$):
> $N=10.80(2\pi)\sin(2\pi\times0.7238)+4000(\delta_0+0.015(0.7238+0.1571))$, that is $N=-66.94+4000(\delta_0+0.01321)$; setting $N=0$ gives
> $\delta_0=3.52\ \text{mm}$
> The spring force at the start of the rise is $4(3.52)=14.1$ N.
>
> **(b) Margin at 5 mm preload.**
> $N_{\min}=5.91\ \text{N}$ (at $\theta=43.4^\circ$)
> Spring force $=4(5)=20.0$ N at the bottom and $4(5+15)=80.0$ N at the top
>
> **(c) Jump speed for 5 mm preload.** The inertia term grows as $\omega^2$ and $N_{\min}$ reaches zero at
> $N=312.9\ \text{rpm}$
>
> > [!success] Answer
> > (a) Minimum preload $3.52$ mm at 300 rpm. (b) With 5 mm the minimum contact force is $5.9$ N; the spring force runs from 20 N to 80 N. (c) The follower jumps at about $313$ rpm, so the 300 rpm design is only 4 % below the jump speed, a thin margin; raising the preload, the rate or the rise angle would help.
>
> *(Method: Norton, Ch. 8; Uicker et al., Ch. 6)*

---

## 8. Self-checks

> [!question]- 1. Which two quantities must be continuous, besides displacement, for a cam to satisfy the fundamental law, and why does SHM fail it at a dwell although its acceleration is finite?
> > [!success]- Answer
> > **Velocity and acceleration** must be continuous across every joint, so the jerk is finite. SHM has $a=\pm\pi^2h\omega^2/(2\beta^2)$ at the ends of the rise, while the adjacent dwell has $a=0$. The jump in acceleration is an infinite jerk. SHM is acceptable at low or moderate speed or in a double-harmonic rise-return cam with no dwell, where the acceleration is continuous at the join.

> [!question]- 2. A cam designer must cut the peak acceleration of a high-speed cam. Why is changing from cycloidal to parabolic not a good solution, and what program lowers $C_a$ while still obeying the law?
> > [!success]- Answer
> > Parabolic motion has $C_a=4$ against $2\pi=6.28$ for cycloidal, but its acceleration steps up to $+4$, flips to $-4$ at mid-rise and drops back to zero, so the jerk is infinite at three points and the follower vibrates. The **modified trapezoid** has $C_a=4.888$ and finite jerk ($C_j=61.4$), and satisfies the law.

> [!question]- 3. A radial roller follower has a pressure angle of 35 degrees at the middle of its rise and the limit is 30 degrees. List three changes to the design, in the order of least cost.
> > [!success]- Answer
> > (1) **Offset the follower** to the favourable side, which subtracts $\varepsilon$ from $ds/d\theta$ in the numerator. (2) **Lengthen the rise angle** or switch to a program with a lower $C_v$ (SHM instead of cycloidal) if the law allows. (3) **Enlarge the prime circle**. The prime-circle fix costs space and weight and is the last resort.

> [!question]- 4. Why does a flat-faced translating follower allow a smaller cam than a roller follower at the same lift, and what takes the place of the pressure-angle check?
> > [!success]- Answer
> > The common normal coincides with the stroke line, so $\phi=0$ and no pressure-angle limit applies. The size is set instead by the **convexity** condition $\rho=R_b+s+s''>0$ and by a face wide enough to cover the contact offset $ds/d\theta$.

> [!question]- 5. A cam turns 400 rpm and its follower jumps at a spring preload of 5 mm. Name two changes that stop the jump other than a stiffer spring, and the effect each has on the jump speed.
> > [!success]- Answer
> > The follower jumps when the inertia force at the deceleration point exceeds the spring force. (1) **Reduce $C_a$** (modified trapezoid instead of cycloidal) or **lengthen the rise angle**: the inertia force $mC_ah\omega^2/\beta^2$ falls. (2) **Reduce the effective mass** of the follower train. Each lowers the inertia force at a given speed, so the jump speed rises.

---

## Board-Exam Solving Guide (Under 3 Minutes)

Cam problems on the board come in six shapes. The calculation problems use **English units** (rpm, inches, pounds, psi) at least as often as SI; the definition problems ask for a name or a classification.

### Pattern 1. Peak follower acceleration or velocity of a named program

**Spot it.** "A radial cam at N rpm lifts a roller follower h in. with simple harmonic (cycloidal, parabolic) motion during $\beta$ degrees of cam rotation. Maximum acceleration (velocity) of the follower?"

**3-Minute Steps.**
1. $\omega=2\pi N/60$ rad/s; $\beta$ to radians; $T=\beta/\omega$.
2. $h/T^2$ for acceleration, $h/T$ for velocity.
3. Multiply by the coefficient: acceleration $\times4$ (parabolic), $\times\pi^2/2$ (SHM), $\times2\pi$ (cycloidal); velocity $\times2$ (parabolic, cycloidal), $\times\pi/2$ (SHM).
4. Units: $h$ in inches gives in/s and in/s$^2$; divide by 386.1 for g.

**Traps and conventions.** $\beta$ is the **rise angle** of the stroke asked, not 360. Parabolic means constant acceleration and deceleration.

**Sanity check.** The three answers are in the ratio $4:4.93:6.28$ (parabolic : SHM : cycloidal). In Worked Example 3, $h/T^2=250$ in/s$^2$ and the three answers are 1000, 1234 and 1571 in/s$^2$, in that order every time.

### Pattern 2. Definition and classification

**Spot it.** "The angle between the line of stroke and the normal to the pitch curve is ... angle"; "the cam whose follower moves in a plane parallel to the axis is ..."; "pitch point is ..."; "a cam with roller follower is a ... pair"; "which circle fixes the size of a cam with a flat-faced follower?"

**3-Minute Steps.** Match the phrase to the table below and answer; there is no calculation.

| Phrase | Answer |
|---|---|
| Angle between stroke line and normal to pitch curve | **Pressure angle** |
| Follower moves perpendicular to the cam axis / parallel to it | **Radial (disk)** / **cylindrical** cam |
| Point on pitch curve with maximum pressure angle | **Pitch point** |
| Cam with roller follower | **Higher pair** |
| Size of a cam with a flat-faced follower | **Base circle** |
| Cam for low and moderate speeds | **Harmonic** (SHM) |

**Traps and conventions.** Pitch point is the point of maximum pressure angle in Philippine reviewers, not a point on a gear-style pitch circle. The cam angle is a **rotation angle**, not the angle subtended by the live portion of the cam.

**Sanity check.** A "pitch" question and a "pressure" question are both about the pitch curve; the second is about the angle.

### Pattern 3. Cam rotation for a given rise (involute or uniform-velocity cam)

**Spot it.** "Through how many degrees must an involute cam turn to raise its follower s in. if the base-circle diameter is D in.?"

**3-Minute Steps.**
1. $R_b=D/2$.
2. $\theta=s/R_b$ radians.
3. Convert: $\theta^\circ=\theta\times180/\pi$.

**Traps and conventions.** Diameter against radius is the usual slip. $s=R_b\theta$ holds for a follower face tangent to the base circle. Rounding of $180/\pi=57.296$ can move the third digit.

**Sanity check.** A rise equal to the base radius needs $57.3^\circ$; a rise of twice the radius needs $114.6^\circ$.

### Pattern 4. Minimum prime circle for a pressure-angle limit

**Spot it.** "Radial roller follower rises h in $\beta$ degrees with SHM (cycloidal). The pressure angle must not exceed 30 degrees. Smallest prime (or base) circle?"

**3-Minute Steps.**
1. Read $R_p/h$ from the table of Section 4.4 for the program and $\beta$ (or compute $f'/(\beta\tan\phi)-f$ at the mid-rise $x\approx0.4$ to $0.46$).
2. $R_p=h\times(R_p/h)$.
3. If a roller is given: $R_b=R_p-R_r$.

**Traps and conventions.** Uniform velocity: $R_p=h/(\beta\tan\phi)$ at $s=0$. For a given $R_p$ and a limit, the offset sign matters: favourable offset lowers the rise pressure angle. $\phi$ limit is 30 degrees for translating followers unless the problem says otherwise.

**Sanity check.** SHM gives a smaller cam than cycloidal for the same limit; at $\beta=90^\circ$, $R_p/h$ runs from 1.1 (uniform) to 2.0.

### Pattern 5. Contact width of a roller on a cam

**Spot it.** "Normal contact force P between a roller of diameter d and a cast-iron cam at a point where the cam radius of curvature is $\rho$. Load-stress factor $K_c$, factor of safety $N$, relation $P=K_cb/[N(1/r_1+1/r_2)]$. Minimum contact width?"

**3-Minute Steps.**
1. $r_1=d/2$, $r_2=\rho$.
2. $\Sigma=1/r_1+1/r_2$.
3. $b=NP\Sigma/K_c$.

**Traps and conventions.** Use the roller **radius**. Keep $P$ in lb with $K_c$ in psi so $b$ comes out in inches.

**Sanity check.** $b$ is $N\Sigma$ times $P/K_c$; for a 3/4 in. roller on a 2 in. profile $\Sigma\approx3.2\ \text{in}^{-1}$.

### Pattern 6. Spring preload and jump (conceptual or short calculation)

**Spot it.** "Follower loses contact"; "minimum spring force so that the follower does not jump"; "which program needs the least spring force?"

**3-Minute Steps.**
1. Compute the inertia force $m a$ at the deceleration point ($a_{\min}$ from $C_a$).
2. Require $k(\delta_0+s)\ge m|a|$ at that point; solve for $\delta_0$ or $k$.
3. At the jump speed the minimum of $N$ is zero; the inertia term scales with $\omega^2$ while the spring term does not.

**Traps and conventions.** The spring force at the deceleration point includes the compression from $s$; include gravity on a vertical follower. Doubling the speed quadruples the inertia force.

**Sanity check.** In Worked Example 11 the peak inertia force is 67.9 N but the preload is only 3.52 mm (14 N at the bottom): the compression at the deceleration point supplies most of the spring force.

---

## Appendix A. Formula sheet

**Timing.** $\omega=2\pi N/60$ (rad/s, $N$ in rpm); $T=\beta/\omega$; $T=\beta^\circ/(6N)$ s. $v=\omega\,ds/d\theta$, $a=\omega^2d^2s/d\theta^2$, $j=\omega^3d^3s/d\theta^3$.

**Peak values (rise $h$ over $\beta$ rad).** $v_{\max}=C_vh\omega/\beta$, $a_{\max}=C_ah\omega^2/\beta^2$, $j_{\max}=C_jh\omega^3/\beta^3$.

| Program | $s/h$ | $C_v$ | $C_a$ | $C_j$ |
|---|---|---|---|---|
| Uniform | $x$ | 1 | infinite | infinite |
| Parabolic | $2x^2$, $1-2(1-x)^2$ | 2 | 4 | infinite |
| SHM | $(1-\cos\pi x)/2$ | $\pi/2$ | $\pi^2/2$ | $\pi^3/2$ (inside), infinite at ends |
| Cycloidal | $x-\sin2\pi x/2\pi$ | 2 | $2\pi$ | $4\pi^2$ |
| Mod. trapezoid | piecewise sine and constant acceleration | 2 | 4.888 | 61.43 |
| 3-4-5 | $10x^3-15x^4+6x^5$ | 1.875 | 5.774 | 60 |
| 4-5-6-7 | $35x^4-84x^5+70x^6-20x^7$ | 2.1875 | 7.513 | 52.5 |

**Return:** $s=h[1-f(x)]$ with the same magnitudes.

**Pressure angle.** $\tan\phi=\dfrac{ds/d\theta-\varepsilon}{s+\sqrt{R_p^2-\varepsilon^2}}$; radial: $\tan\phi=\dfrac{ds/d\theta}{s+R_p}$; $R_{p,\min}=\dfrac{ds/d\theta}{\tan\phi_{\max}}-s$ (maximum over the rise); uniform velocity: $R_p=h/(\beta\tan\phi)$. $R_p=R_b+R_r$.

**Profile (radial roller).** $x_p=(R_p+s)\sin\theta$, $y_p=(R_p+s)\cos\theta$; $\mathbf n=(-y_p',x_p')/|\mathbf t|$; $x_c=x_p-R_rn_x$, $y_c=y_p-R_rn_y$.

**Curvature.** $\rho_p=(r^2+r'^2)^{3/2}/(r^2+2r'^2-rr'')$ with $r=R_p+s$; $\rho_c=\rho_p-R_r$; undercut if $\rho_{p,\min}<R_r$. Flat-faced: $\rho=R_b+s+s''$; contact offset $=ds/d\theta$.

**Involute cam.** $s=R_b\theta$.

**Roller load.** $b=\dfrac{NP}{K_c}\left(\dfrac1{r_1}+\dfrac1{r_2}\right)$.

**Follower dynamics.** $N=ma+k(\delta_0+s)\ge0$; $\omega_n=\sqrt{k/m}$.

## Appendix B. Board traps

1. **Degrees against radians.** $\beta$ must be in radians in every formula; $\omega$ in rad/s.
2. **SHM is not smooth at a dwell.** Finite acceleration, infinite jerk at the dwell joints; fine for rise-return with no dwell.
3. **Lowest $C_a$ is not "best".** Parabolic has $C_a=4$ and an infinite jerk at three points.
4. **Prime circle against base circle.** Roller follower: $R_p=R_b+R_r$; flat-faced and knife-edge: equal.
5. **Pitch point.** Maximum pressure angle point (Khurmi and Gupta), not a gear pitch point. Norton does not use the term.
6. **Pressure-angle limit.** 30 degrees for translating, 35 to 45 for oscillating depending on the text; the limit applies to the driven stroke.
7. **Offset sign.** The favourable offset lowers the rise pressure angle and raises the return one; reversing it can break the limit.
8. **Roller diameter against radius** in the contact-width relation and **base diameter against radius** in involute-cam problems.
9. **A flat-faced follower has $\phi=0$.** Its size is set by curvature and face width, and it cannot follow a concave profile.
10. **Inertia force against spring force.** Compare at the deceleration point including $s$; gravity on a vertical follower adds to the preload.

## Appendix C. Source index

No kinematics-of-machinery textbook text was available in this work, so the pack is written from standard texts cited by chapter. Chapter numbers are those of the editions in common use and **page numbers were not checked**; no page citation is given.

| Source | Used for | Section |
|---|---|---|
| Norton, *Design of Machinery*, chapter on cam design (Ch. 8) | Fundamental law, SVAJ, program equations and coefficients, pressure angle, undercutting, follower dynamics | 2 to 7 |
| Uicker, Pennock and Shigley, *Theory of Machines and Mechanisms*, cam chapter (Ch. 6) | Cam size, profile generation, follower dynamics | 4, 5, 7 |
| Myszka, *Machines and Mechanisms*, cam chapter | Cam and follower classification, motion programs | 1, 3 |
| Khurmi and Gupta, *Theory of Machines*, cam chapter (Ch. 20) | Board vocabulary (types, terms, pitch point, cam angle), graphical construction, SHM/parabolic/cycloidal peak formulas | 1, 2, 3, 5 |
