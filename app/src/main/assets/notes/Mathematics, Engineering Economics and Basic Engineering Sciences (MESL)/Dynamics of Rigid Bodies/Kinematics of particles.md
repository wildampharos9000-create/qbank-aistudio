---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)"
subject: Dynamics of Rigid Bodies
semester: 3rd Year - 1st Semester
topic: "Kinematics of particles"
subtopic:
  - Rectilinear motion & free fall
  - Rectilinear & projectile motion
  - Curvilinear motion (rectangular, n-t and cylindrical coordinates)
  - Constrained & relative motion
concepts:
  - position, displacement, distance, velocity, speed and acceleration
  - continuous and erratic rectilinear motion (s-t, v-t, a-t, a-s, v-s graphs)
  - constant-acceleration rectilinear kinematics and free fall
  - vertical projection, ascending-balloon drop and splash-sound delay
  - rectangular (x, y, z) curvilinear components and trajectory equation
  - projectile motion on level ground, elevated cliffs and inclined planes
  - normal and tangential (n-t) coordinates, radius of curvature and circular kinematics
  - polar and cylindrical (r-theta-z) coordinates, radial and transverse acceleration
  - absolute dependent motion of connected particles (pulley-cord constraints)
  - relative motion analysis using translating reference frames
sources:
  - "AERC Engineering Sciences (Physics & Mechanics) Day 15 (AERC Day 23), pp. 2-5"
  - "Capote & Mandawe, Complete Engineering Mathematics & Sciences, Ch. 13 Physics - Mechanics (pp. 355-360; PDF pp. 189-191)"
  - "Hibbeler, Engineering Mechanics: Dynamics (14th ed.), Ch. 12 Kinematics of a Particle (cited by section)"
  - "Meriam & Kraige, Engineering Mechanics: Dynamics (8th ed.), Ch. 2 Kinematics of Particles (cited by section)"
status: unread
board-subject: MESL
tags:
  - dynamics-of-rigid-bodies
  - kinematics-of-particles
  - rectilinear-motion
  - projectile-motion
  - curvilinear-motion
  - reading-pack
needs:
  - "[[Vectors and Kinematics]]"
  - "[[Differentiation Fundamentals and Techniques]]"
  - "[[Foundations of Integration]]"
---

# Kinematics of particles

> [!abstract] Overview
> - **Section 1** builds rectilinear kinematics from calculus ($v = ds/dt$, $a = dv/dt$, $a\,ds = v\,dv$), separating displacement from total distance during velocity reversals, integrating variable acceleration ($a(t)$, $a(s)$), and applying the constant-acceleration equations to braking problems (Worked Examples 1 to 4).
> - **Section 2** treats vertical free fall under a single consistent coordinate sign convention, solves coupled board setups (ascending-balloon release and splash-sound delay), and links erratic-motion graphs ($a$-$t$, $v$-$t$, $s$-$t$) by slope and area rules (Worked Examples 5 to 7).
> - **Section 3** extends motion to 2D and 3D rectangular components ($x, y, z$) and develops projectile motion on level ground, from horizontal aircraft release, onto elevated or depressed targets, and onto inclined planes (Worked Examples 8 to 12).
> - **Section 4** develops path-based normal and tangential ($n$-$t$) coordinates ($a_t = \dot{v}$, $a_n = v^2/\rho$), radius of curvature for general plane curves, and circular angular kinematics (Worked Examples 13 to 15).
> - **Section 5** derives polar and cylindrical ($r$-$\theta$-$z$) velocity and acceleration components, isolating the centripetal ($-r\dot{\theta}^2$) and Coriolis ($2\dot{r}\dot{\theta}$) terms for rotating arms and 3D helical paths (Worked Examples 16 and 17).
> - **Section 6** covers absolute dependent motion of pulley-cord systems through cord-length constraints and relative motion using translating reference frames for river crossings and moving vehicles (Worked Examples 18 to 20).
> - **Section 7 and Guides** provide seven folded self-checks, a 3-minute Board-Exam Solving Guide, a consolidated formula sheet (Appendix A), board traps (Appendix B), and a source index with figure specifications (Appendix C).

**Sources.** Alcorcon Engineering Review Center, *Engineering Sciences (Physics & Mechanics) Day 15* (`AERC Day 23.pdf`, pp. 2 to 5), cited as *(AERC Day 23, p. n)*; Roger S. Capote and Joel A. Mandawe, *Complete Engineering Mathematics & Sciences* (Ch. 13 *Physics - Mechanics*, book pp. 355 to 360, PDF pp. 189 to 191), cited as *(Capote & Mandawe p. n)*; R. C. Hibbeler, *Engineering Mechanics: Dynamics* (14th ed., Ch. 12 *Kinematics of a Particle*), cited by section *(Hibbeler Sec. 12.n)*; and J. L. Meriam and L. G. Kraige, *Engineering Mechanics: Dynamics* (8th ed., Ch. 2 *Kinematics of Particles*), cited by section *(Meriam & Kraige Sec. 2/n)*.

**How to read this pack.** Sections 1 and 2 establish straight-line motion, calculus links, free-fall sign discipline, and graphical integration. Sections 3 through 5 present the three curvilinear coordinate frames (rectangular, normal-tangential, and cylindrical) so you can match the coordinate system to the geometry of the path. Section 6 couples multiple moving bodies through cord constraints and translating frames. Work Examples 1 through 20 with a calculator in degree or radian mode as noted, then test yourself on Section 7 before reviewing the Board-Exam Solving Guide.

**Assumed background.** Vector components, dot products, and introductory circular kinematics from [[Vectors and Kinematics]]; derivative rules and extrema from [[Differentiation Fundamentals and Techniques]]; and definite integration from [[Foundations of Integration]]. Force-based motion (Newton's Second Law, work-energy, and impulse-momentum) follows in [[Kinetics, work-energy & momentum]].

---

## 1. Rectilinear kinematics: continuous motion

Dynamics divides into **kinematics**, which describes the geometry of motion (position, velocity, and acceleration as functions of time or space) without asking what forces cause it, and **kinetics**, which relates those forces to the resulting motion *(Hibbeler Sec. 12.1; Capote & Mandawe p. 355)*. A body is modeled as a **particle** whenever its size and rotational orientation do not affect the motion being tracked: a car braking on a highway, a projectile in flight, or a collar sliding along a guide rod can all be represented by a single moving point.

> [!info] Kinematics
> **Kinematics** is the branch of dynamics that studies the geometric aspects of motion (position, displacement, velocity, and acceleration) without reference to the forces that produce the motion.
>
> *(Hibbeler Sec. 12.1; Capote & Mandawe p. 355)*

### 1.1 Position, displacement, velocity and acceleration

A particle moving along a straight line occupies a **position** $s$ measured from a fixed origin $O$ along a chosen positive axis. Its **displacement** $\Delta s = s_2 - s_1$ is the signed vector change from initial to final position, whereas its **total distance traveled** $s_T$ is the positive scalar length of the entire path covered, summed across every segment before and after any direction reversal *(Hibbeler Sec. 12.2)*.

> [!info] Displacement vs. total distance
> **Displacement** ($\Delta s = s_2 - s_1$) is a signed vector quantity that depends only on the initial and final positions. **Total distance** ($s_T$) is a positive scalar equal to the sum of the magnitudes of each monotonic segment between velocity reversals ($v = 0$).
>
> Units: $\text{m}$ ($\text{ft}$, $\text{cm}$)
>
> *(Hibbeler Sec. 12.2; Capote & Mandawe p. 355)*

**Velocity** is the instantaneous rate of change of position with respect to time, and **acceleration** is the instantaneous rate of change of velocity with respect to time. Eliminating the time differential $dt$ between the two definitions yields a third differential relation that links acceleration, velocity, and position directly *(Hibbeler Sec. 12.2; Meriam & Kraige Sec. 2/2)*:

$$v = \frac{ds}{dt}, \qquad a = \frac{dv}{dt} = \frac{d^2 s}{dt^2}, \qquad a\,ds = v\,dv$$

> [!tip] Quick fact
> - **Average velocity** over an interval $\Delta t$ is $v_{\text{avg}} = \Delta s / \Delta t$; **average speed** is $(v_{\text{sp}})_{\text{avg}} = s_T / \Delta t$. They are equal only when the particle does not reverse direction.
> - **Acceleration is zero** when a particle moves along a straight line at constant speed.
> - **Speeding up vs. slowing down:** A particle speeds up when $v$ and $a$ have the **same sign**, and slows down (decelerates) when $v$ and $a$ have **opposite signs** *(Hibbeler Sec. 12.2)*.

![[dyn-1-01-rectilinear-kinematics-calculus.webp|480]]
*Position $s(t)$ and velocity $v(t)$ curves for Example 2 showing velocity reversal at $t = 2\text{ s}$ alongside the rectilinear calculus chain linking $s$, $v$, and $a$.*

### 1.2 Variable acceleration and integration cases

When acceleration is not constant, the constant-acceleration algebra formulas are invalid. Instead, pick the differential relation that separates the variables given in the problem *(Hibbeler Sec. 12.2; Meriam & Kraige Sec. 2/2)*:

| Given functional form | Differential relation to integrate | Integral form |
|---|---|---|
| $a = a(t)$ | $dv = a(t)\,dt$ | $v - v_0 = \int_{t_0}^{t} a(t)\,dt$ |
| $v = v(t)$ | $ds = v(t)\,dt$ | $s - s_0 = \int_{t_0}^{t} v(t)\,dt$ |
| $a = a(s)$ | $v\,dv = a(s)\,ds$ | $\frac{1}{2}(v^2 - v_0^2) = \int_{s_0}^{s} a(s)\,ds$ |
| $a = a(v)$ | $dt = \frac{dv}{a(v)}$ or $ds = \frac{v\,dv}{a(v)}$ | $t - t_0 = \int_{v_0}^{v} \frac{dv}{a(v)}$, $s - s_0 = \int_{v_0}^{v} \frac{v\,dv}{a(v)}$ |

> [!example] Worked Example 1. Distance traveled from a time-varying velocity
> Determine the distance traveled by a particle between $t_1 = 0.2\text{ s}$ and $t_2 = 0.3\text{ s}$ if its velocity is $v(t) = 12t^4 + \frac{7}{t}$, where $v$ is in $\text{cm/s}$ and $t$ is in seconds *(Capote & Mandawe p. 355; board calculus pattern)*.
>
> **Basis.** On $[0.2, 0.3]\text{ s}$, both $12t^4 > 0$ and $7/t > 0$, so $v(t) > 0$ everywhere and no reversal occurs; total distance equals $\Delta s = \int_{t_1}^{t_2} v(t)\,dt$.
>
> **Step 1 (Integrate velocity over the interval)**
>
> $$\Delta s = \int_{0.2}^{0.3} \left(12t^4 + \frac{7}{t}\right) dt$$
>
> $\Delta s = \left[\frac{12}{5}t^5 + 7\ln t\right]_{0.2}^{0.3} = \left[2.4 t^5 + 7\ln t\right]_{0.2}^{0.3}$
>
> **Step 2 (Evaluate limits)**
>
> $\Delta s = 2.4\left[(0.3\text{ s})^5 - (0.2\text{ s})^5\right] + 7\ln\!\left(\frac{0.3\text{ s}}{0.2\text{ s}}\right)$
>
> $\Delta s = 2.4(0.00243 - 0.00032) + 7\ln(1.5) = 0.005064\text{ cm} + 2.838256\text{ cm} = 2.8433\text{ cm}$
>
> > [!success] Answer
> > $s_T = \Delta s = 2.84\text{ cm}$

> [!example] Worked Example 2. Maximum speed, velocity reversal and total distance
> A particle moves along a straight line according to $s(t) = 20t + 4t^2 - 3t^3$, where $s$ is in meters and $t$ is in seconds. Find (a) the initial velocity and acceleration at $t = 0$, (b) the maximum positive velocity reached, and (c) the displacement and total distance traveled during the interval from $t = 0$ to $t = 3\text{ s}$ *(Hibbeler Sec. 12.2; board calculus pattern)*.
>
> **Basis.** Differentiate $s(t)$ to locate $a = 0$ (extremum of $v$) and $v = 0$ (direction reversal).
>
> **Step 1 (Velocity and acceleration functions)**
>
> $v(t) = \frac{ds}{dt} = 20 + 8t - 9t^2\text{ m/s}$
>
> $a(t) = \frac{dv}{dt} = 8 - 18t\text{ m/s}^2$
>
> At $t = 0$: $v(0) = 20\text{ m/s}$ and $a(0) = 8\text{ m/s}^2$.
>
> **Step 2 (Maximum velocity where $a = 0$)**
>
> $8 - 18t = 0 \implies t = \frac{8}{18} = 0.4444\text{ s}$
>
> $v_{\max} = 20 + 8(0.4444) - 9(0.4444)^2 = 20 + 3.5556 - 1.7778 = 21.7778\text{ m/s}$
>
> **Step 3 (Check for velocity reversal on $0 \le t \le 3\text{ s}$)**
>
> $v(t) = 20 + 8t - 9t^2 = 0 \implies 9t^2 - 8t - 20 = 0$
>
> $t_{\text{rev}} = \frac{8 + \sqrt{(-8)^2 - 4(9)(-20)}}{2(9)} = \frac{8 + \sqrt{784}}{18} = \frac{8 + 28}{18} = 2.000\text{ s}$
>
> **Step 4 (Positions at $t = 0$, $t = 2\text{ s}$ and $t = 3\text{ s}$)**
>
> $s(0) = 0\text{ m}$
>
> $s(2) = 20(2) + 4(2)^2 - 3(2)^3 = 40 + 16 - 24 = 32.0\text{ m}$
>
> $s(3) = 20(3) + 4(3)^2 - 3(3)^3 = 60 + 36 - 81 = 15.0\text{ m}$
>
> **Step 5 (Displacement vs. total distance)**
>
> $\Delta s = s(3) - s(0) = 15.0\text{ m} - 0 = 15.0\text{ m}$
>
> $s_T = |s(2) - s(0)| + |s(3) - s(2)| = |32.0 - 0| + |15.0 - 32.0| = 32.0 + 17.0 = 49.0\text{ m}$
>
> > [!success] Answer
> > (a) $v_0 = 20\text{ m/s}$, $a_0 = 8\text{ m/s}^2$; (b) $v_{\max} = 21.8\text{ m/s}$ at $t = 0.444\text{ s}$; (c) $\Delta s = 15.0\text{ m}$, $s_T = 49.0\text{ m}$.

> [!example] Worked Example 3. Position-dependent acceleration $a(s)$
> A particle moves along a straight line with acceleration $a = (2s + 4)\text{ m/s}^2$, where $s$ is in meters. If $v_0 = 3\text{ m/s}$ at $s_0 = 0$, determine its velocity when $s = 5\text{ m}$ *(Hibbeler Sec. 12.2)*.
>
> **Basis.** Time is absent, so integrate $v\,dv = a(s)\,ds$.
>
> **Step 1 (Integrate $v\,dv = a\,ds$)**
>
> $$\int_{3}^{v} v\,dv = \int_{0}^{5} (2s + 4)\,ds$$
>
> $\left[\frac{v^2}{2}\right]_{3}^{v} = \left[s^2 + 4s\right]_{0}^{5}$
>
> **Step 2 (Solve for $v$)**
>
> $\frac{v^2 - (3\text{ m/s})^2}{2} = (5)^2 + 4(5) = 25 + 20 = 45\text{ m}^2/\text{s}^2$
>
> $v^2 = 9 + 2(45) = 99\text{ m}^2/\text{s}^2$
>
> $v = \sqrt{99} = 9.9499\text{ m/s}$
>
> > [!success] Answer
> > $v = 9.95\text{ m/s}$

### 1.3 Constant-acceleration rectilinear motion

When acceleration $a = a_c$ is constant, integrating $dv = a_c\,dt$, $ds = v\,dt$, and $v\,dv = a_c\,ds$ from $(t = 0, s = s_0, v = v_0)$ produces the three standard kinematic equations plus the average-velocity relation *(AERC Day 23, p. 2; Capote & Mandawe p. 355; Hibbeler Sec. 12.2)*:

$$v_f = v_0 + a_c t, \qquad s - s_0 = v_0 t + \frac{1}{2}a_c t^2, \qquad v_f^2 = v_0^2 + 2a_c (s - s_0), \qquad s - s_0 = \frac{v_0 + v_f}{2}\,t$$

> [!tip] Quick fact
> - **Uniform speed ($a_c = 0$):** $s = v t$ *(AERC Day 23, p. 2)*.
> - **Unit conversion shortcut:** To convert $\text{km/h}$ ($\text{kph}$) to $\text{m/s}$, divide by **$3.6$** (for example, $90\text{ km/h} \div 3.6 = 25\text{ m/s}$). To convert $\text{mi/h}$ ($\text{mph}$) to $\text{ft/s}$ ($\text{fps}$), multiply by **$5280/3600 = 1.4667$** ($60\text{ mph} = 88\text{ ft/s}$).
> - **Sign discipline:** Treat $a_c$ as a signed scalar along the chosen positive axis rather than memorizing separate $\pm$ versions of the equations.[^aerc-pm]

> [!example] Worked Example 4. Braking deceleration and stopping time (AERC Day 23 Motion #1)
> A truck skids to a stop $60\text{ m}$ after the application of the brakes while traveling at $90\text{ km/h}$. Determine the acceleration in $\text{m/s}^2$ and the stopping time *(AERC Day 23, p. 5, Motion #1)*.
>
> **Basis.** Constant deceleration along the positive direction of motion; $v_f = 0$, $s - s_0 = 60\text{ m}$.
>
> **Step 1 (Convert initial speed to $\text{m/s}$)**
>
> $v_0 = \left(90\ \frac{\text{km}}{\text{h}}\right)\left(\frac{1000\text{ m}}{1\text{ km}}\right)\left(\frac{1\text{ h}}{3600\text{ s}}\right) = 25.00\text{ m/s}$
>
> **Step 2 (Solve for acceleration using the time-free equation)**
>
> $$v_f^2 = v_0^2 + 2a_c \Delta s$$
>
> $0 = (25.00\text{ m/s})^2 + 2a_c(60\text{ m})$
>
> $a_c = -\frac{625\text{ m}^2/\text{s}^2}{120\text{ m}} = -5.2083\text{ m/s}^2$
>
> **Step 3 (Stopping time)**
>
> $v_f = v_0 + a_c t \implies 0 = 25.00\text{ m/s} + (-5.2083\text{ m/s}^2)t$
>
> $t = \frac{25.00}{5.2083} = 4.800\text{ s}$
>
> > [!success] Answer
> > $a = -5.21\text{ m/s}^2$ (matches Option A in AERC Day 23), $t = 4.80\text{ s}$.

---

## 2. Vertical free fall and erratic rectilinear motion

### 2.1 Vertical free fall and sign discipline

Near Earth's surface, when air resistance is neglected, every body in free fall experiences the same constant downward gravitational acceleration **$g = 9.81\text{ m/s}^2$** (SI) or **$g = 32.2\text{ ft/s}^2$** (FPS), regardless of its mass *(AERC Day 23, p. 3; Capote & Mandawe p. 357; Hibbeler Sec. 12.2)*. Setting **$+y$ upward** from the release point ($y_0 = 0$) fixes $a_y = -g$ for the entire flight, whether the body is moving upward, momentarily at rest at its apex, or falling back down:

$$v_y = v_{0y} - g t, \qquad y = v_{0y} t - \frac{1}{2}g t^2, \qquad v_y^2 = v_{0y}^2 - 2g y$$

Using a single fixed axis eliminates the need to split an upward-then-downward flight into two separate legs. Any point below the release level simply has a negative coordinate ($y = -h$).

> [!tip] Quick fact
> - **Mass independence:** In vacuum (neglecting air drag), a $10\text{ g}$ ball and a $10\text{ kg}$ block dropped from the same height $h$ hit the ground at the same time $t = \sqrt{2h/g}$ with the same speed $v = \sqrt{2gh}$.
> - **Vertical throw symmetry:** For a body thrown straight up at $v_0$ and returning to the launch level, time to apex is $t_{\text{up}} = v_0 / g$, maximum height is $H = v_0^2 / (2g)$, total flight time is $T = 2v_0 / g$, and impact speed equals $v_0$ downward *(Capote & Mandawe p. 357)*.
> - **At the apex:** $v_y = 0$, but acceleration is still **$a_y = -g$ downward**, never zero.
> - **Terminal velocity:** When air resistance is included, drag grows with speed until it balances weight; the constant vertical speed reached is called **terminal speed** (or terminal velocity) *(Capote & Mandawe p. 357)*.

![[dyn-1-02-free-fall-and-erratic-graphs.webp|480]]
*(a) Upward-positive coordinate setup for an ascending-balloon release (Example 5). (b) Linked $a$-$t$, $v$-$t$, and $s$-$t$ erratic-motion graphs showing area integration (Example 7).*

### 2.2 Coupled free-fall board setups

Two free-fall problems recur across Philippine ME board exams: (1) an object **released from an ascending balloon or elevator**, where the object inherits the carrier's upward velocity $v_{0y} = +v_{\text{carrier}}$ at the instant of release, and (2) **bridge or well splash-sound delay**, where the measured total time $T = t_{\text{fall}} + t_{\text{sound}}$ combines free fall downward ($h = \frac{1}{2}g t_1^2$) with uniform sound travel upward ($h = c_{\text{sound}} t_2$) *(AERC Day 23, pp. 3, 5; Capote & Mandawe p. 357)*.

> [!example] Worked Example 5. Stone dropped from an ascending balloon
> A stone is dropped from a balloon while the balloon is ascending at $7.5\text{ m/s}$. If the stone reaches the ground in $6\text{ s}$, find the height of the balloon when the stone was released and the impact velocity of the stone *(Capote & Mandawe p. 357; board free-fall pattern)*.
>
> **Basis.** Set $y = 0$ at the release point with $+y$ upward; the stone inherits $v_{0y} = +7.5\text{ m/s}$, $a_y = -9.81\text{ m/s}^2$, and lands at $y = -h$ at $t = 6\text{ s}$.[^balloon-g]
>
> **Step 1 (Vertical displacement from release point to ground)**
>
> $$y = v_{0y} t - \frac{1}{2}g t^2$$
>
> $-h = (7.5\text{ m/s})(6\text{ s}) - \frac{1}{2}(9.81\text{ m/s}^2)(6\text{ s})^2$
>
> $-h = 45.0\text{ m} - 176.58\text{ m} = -131.58\text{ m} \implies h = 131.58\text{ m}$
>
> **Step 2 (Impact velocity)**
>
> $v_y = v_{0y} - g t = 7.5\text{ m/s} - (9.81\text{ m/s}^2)(6\text{ s}) = -51.36\text{ m/s}$
>
> > [!success] Answer
> > $h = 131.6\text{ m}$; impact velocity $v_f = 51.4\text{ m/s}$ downward.

> [!example] Worked Example 6. Bridge height from splash-sound delay (AERC Day 23 Motion #2)
> A stone is dropped in still air from the deck of a high bridge. The sound of the splash reaches the deck $3\text{ s}$ later. If sound travels at $342\text{ m/s}$ in still air, how high is the deck above the water *(AERC Day 23, p. 5, Motion #2)*?
>
> **Basis.** Total time $t_1 + t_2 = 3\text{ s}$, where $t_1$ is the free-fall time ($v_0 = 0$, $g = 9.81\text{ m/s}^2$) and $t_2 = h / c$ is the uniform sound-travel time ($c = 342\text{ m/s}$).
>
> **Step 1 (Relate $h$, $t_1$, and $t_2$)**
>
> $h = \frac{1}{2}g t_1^2 \quad \text{and} \quad t_2 = \frac{h}{c} = \frac{g t_1^2}{2c}$
>
> **Step 2 (Substitute into $t_1 + t_2 = 3\text{ s}$)**
>
> $t_1 + \frac{9.81\text{ m/s}^2}{2(342\text{ m/s})} t_1^2 = 3\text{ s}$
>
> $0.014342\, t_1^2 + t_1 - 3 = 0$
>
> **Step 3 (Solve the quadratic for the positive root $t_1$)**
>
> $t_1 = \frac{-1 + \sqrt{1^2 - 4(0.014342)(-3)}}{2(0.014342)} = \frac{-1 + \sqrt{1.172105}}{0.028684} = \frac{0.082638}{0.028684} = 2.8810\text{ s}$
>
> **Step 4 (Compute bridge height $h$)**
>
> $h = \frac{1}{2}(9.81\text{ m/s}^2)(2.8810\text{ s})^2 = 40.71\text{ m}$
>
> (Check: $t_2 = 40.71 / 342 = 0.1190\text{ s}$, and $t_1 + t_2 = 2.8810 + 0.1190 = 3.000\text{ s}$.)
>
> > [!success] Answer
> > $h = 40.7\text{ m}$ (matches Option A in AERC Day 23).

### 2.3 Erratic rectilinear motion and kinematic graphs

When acceleration changes in stages (piecewise constant, linear, or empirical), the motion is **erratic** and is analyzed across linked $s$-$t$, $v$-$t$, $a$-$t$, $v$-$s$, and $a$-$s$ graphs using slope and area rules *(Hibbeler Sec. 12.3; Meriam & Kraige Sec. 2/2)*:

| Graph pair | Slope rule (differentiation) | Area rule (integration) |
|---|---|---|
| $s$-$t$ and $v$-$t$ | Slope of $s$-$t$ equals $v$ | Area under $v$-$t$ equals $\Delta s = s_2 - s_1$ |
| $v$-$t$ and $a$-$t$ | Slope of $v$-$t$ equals $a$ | Area under $a$-$t$ equals $\Delta v = v_2 - v_1$ |
| $a$-$s$ and $v$-$s$ | $a = v\,(dv/ds)$ (subnormal of $v$-$s$) | Area under $a$-$s$ equals $\frac{1}{2}(v_2^2 - v_1^2)$ |

> [!tip] Quick fact
> - A **constant** $a$-$t$ segment integrates to a **linear** $v$-$t$ ramp and a **parabolic** $s$-$t$ curve.
> - A **linear** $a$-$t$ ramp integrates to a **parabolic** $v$-$t$ curve and a **cubic** $s$-$t$ curve.

> [!example] Worked Example 7. Constructing $v$-$t$ and $s$-$t$ from a piecewise $a$-$t$ graph
> A test car starts from rest ($s_0 = 0, v_0 = 0$) and accelerates at $a = +2\text{ m/s}^2$ for $0 \le t < 10\text{ s}$, cruises at $a = 0$ for $10 \le t < 20\text{ s}$, and brakes at $a = -4\text{ m/s}^2$ for $20 \le t \le 25\text{ s}$. Find the velocity and position at $t = 10\text{ s}$, $20\text{ s}$, and $25\text{ s}$ *(Hibbeler Sec. 12.3)*.
>
> **Basis.** Use $\Delta v = \int a\,dt$ (area under $a$-$t$) and $\Delta s = \int v\,dt$ (area under $v$-$t$).
>
> **Step 1 (Velocity checkpoints from $a$-$t$ areas)**
>
> $v(10) = 0 + (2\text{ m/s}^2)(10\text{ s}) = 20.0\text{ m/s}$
>
> $v(20) = 20.0 + (0)(10\text{ s}) = 20.0\text{ m/s}$
>
> $v(25) = 20.0 + (-4\text{ m/s}^2)(5\text{ s}) = 0\text{ m/s}$
>
> **Step 2 (Position checkpoints from $v$-$t$ areas)**
>
> $s(10) = 0 + \frac{1}{2}(10\text{ s})(20.0\text{ m/s}) = 100.0\text{ m}$
>
> $s(20) = 100.0\text{ m} + (10\text{ s})(20.0\text{ m/s}) = 300.0\text{ m}$
>
> $s(25) = 300.0\text{ m} + \frac{1}{2}(5\text{ s})(20.0\text{ m/s}) = 350.0\text{ m}$
>
> > [!success] Answer
> > $v = 20\text{ m/s}, 20\text{ m/s}, 0\text{ m/s}$; $s = 100\text{ m}, 300\text{ m}, 350\text{ m}$ at $t = 10, 20, 25\text{ s}$.

---

## 3. Curvilinear motion in rectangular components and projectile motion

When a particle travels along a curved space path, its position vector $\mathbf{r}(t)$ changes in both magnitude and direction. The velocity vector $\mathbf{v} = d\mathbf{r}/dt$ is **always tangent to the path**, whereas the acceleration vector $\mathbf{a} = d\mathbf{v}/dt$ generally does not lie tangent to the path; it points toward the concave side of the curve *(Hibbeler Sec. 12.4)*.

### 3.1 General 3D rectangular components ($x, y, z$)

Because the Cartesian unit vectors $\mathbf{i}, \mathbf{j}, \mathbf{k}$ have constant direction in space, their time derivatives are zero. Differentiating $\mathbf{r} = x\mathbf{i} + y\mathbf{j} + z\mathbf{k}$ splits 3D curvilinear motion into **three independent rectilinear motions** along $x$, $y$, and $z$ *(Hibbeler Sec. 12.5; Meriam & Kraige Sec. 2/3)*:

$$\mathbf{v} = \dot{x}\mathbf{i} + \dot{y}\mathbf{j} + \dot{z}\mathbf{k}, \qquad v = \sqrt{v_x^2 + v_y^2 + v_z^2}$$

$$\mathbf{a} = \ddot{x}\mathbf{i} + \ddot{y}\mathbf{j} + \ddot{z}\mathbf{k}, \qquad a = \sqrt{a_x^2 + a_y^2 + a_z^2}$$

> [!example] Worked Example 8. Velocity and acceleration from parametric coordinates
> The location of a particle in the $x$-$y$ plane is given by $x = t^2 + 4t$ and $y = \frac{1}{4}t^4 - 60t$, where $x$ and $y$ are in meters and $t$ is in seconds. Determine the magnitudes of velocity and acceleration at $t = 4\text{ s}$ *(Hibbeler Sec. 12.5; board parametric pattern)*.
>
> **Basis.** Differentiate $x(t)$ and $y(t)$ independently, evaluate at $t = 4\text{ s}$, then take vector magnitudes.
>
> **Step 1 (Velocity components at $t = 4\text{ s}$)**
>
> $v_x = \frac{dx}{dt} = 2t + 4 \implies v_x(4) = 2(4) + 4 = 12.0\text{ m/s}$
>
> $v_y = \frac{dy}{dt} = t^3 - 60 \implies v_y(4) = 4^3 - 60 = 64 - 60 = 4.0\text{ m/s}$
>
> $v = \sqrt{(12.0\text{ m/s})^2 + (4.0\text{ m/s})^2} = \sqrt{160} = 12.65\text{ m/s}$
>
> **Step 2 (Acceleration components at $t = 4\text{ s}$)**
>
> $a_x = \frac{dv_x}{dt} = 2.0\text{ m/s}^2$
>
> $a_y = \frac{dv_y}{dt} = 3t^2 \implies a_y(4) = 3(4)^2 = 48.0\text{ m/s}^2$
>
> $a = \sqrt{(2.0\text{ m/s}^2)^2 + (48.0\text{ m/s}^2)^2} = \sqrt{2308} = 48.04\text{ m/s}^2$
>
> > [!success] Answer
> > $v = 12.6\text{ m/s}$, $a = 48.0\text{ m/s}^2$.

### 3.2 Projectile motion on level ground and the trajectory equation

Ideal projectile motion (neglecting air drag and Earth curvature) is a direct application of rectangular components with **$a_x = 0$** and **$a_y = -g$** *(AERC Day 23, pp. 3 to 4; Capote & Mandawe p. 359; Hibbeler Sec. 12.6)*. Launching from $(0, 0)$ at speed $v_0$ and elevation angle $\theta$ gives initial components $v_{0x} = v_0\cos\theta$ and $v_{0y} = v_0\sin\theta$:

$$x = (v_0\cos\theta)\,t, \qquad v_x = v_0\cos\theta = \text{const}$$

$$y = (v_0\sin\theta)\,t - \frac{1}{2}g t^2, \qquad v_y = v_0\sin\theta - g t, \qquad v_y^2 = (v_0\sin\theta)^2 - 2g y$$

Eliminating $t = x / (v_0\cos\theta)$ gives the **parabolic trajectory equation**, which solves directly for height $y$ at any horizontal distance $x$ (or launch speed $v_0$ to clear a wall) without finding $t$ first *(Capote & Mandawe p. 359; Hibbeler Sec. 12.6)*:

$$y = x\tan\theta - \frac{g x^2}{2 v_0^2 \cos^2\theta}$$

For a **level-ground landing** ($y = 0$), setting $y = 0$ gives the total time of flight $T$, maximum height $H$ (where $v_y = 0$), and horizontal range $R$ *(AERC Day 23, p. 4; Capote & Mandawe p. 359)*:

$$T = \frac{2v_0\sin\theta}{g}, \qquad H = \frac{v_0^2 \sin^2\theta}{2g}, \qquad R = \frac{v_0^2 \sin 2\theta}{g}$$

> [!tip] Quick fact
> - **Maximum horizontal range on level ground** occurs at $\theta = 45^\circ$ (where $\sin 2\theta = 1$ and $\tan\theta = 1$), which yields $R_{\max} = v_0^2 / g$ and $H / R_{\max} = 1/4$ *(Capote & Mandawe p. 359)*.[^aerc-range]
> - **Complementary angles** ($\theta_1 + \theta_2 = 90^\circ$, such as $30^\circ$ and $60^\circ$) produce the **same level-ground range $R$** because $\sin(2(90^\circ - \theta)) = \sin(180^\circ - 2\theta) = \sin 2\theta$.
> - **Ratio of maximum height to level range:** $H / R = \frac{1}{4}\tan\theta$.
> - **Effect of air resistance:** Air drag reduces maximum height, horizontal range, and impact speed. The resulting trajectory is asymmetric, with a steeper descent than ascent.

![[dyn-1-03-projectile-motion-geometry.webp|480]]
*(a) Level-ground projectile trajectories for $v_0 = 50\text{ m/s}$ showing equal range at complementary angles $30^\circ$ and $60^\circ$ and maximum range at $45^\circ$. (b) Projectile launched onto an inclined plane of angle $\beta = 15^\circ$ (Example 12).*

> [!example] Worked Example 9. Level-ground height and range (AERC Day 23 Motion #4)
> A shot is fired at an angle of $45^\circ$ with the horizontal and an initial velocity of $300\text{ ft/s}$. Find the maximum height, horizontal range (in feet and yards), and time of flight *(AERC Day 23, p. 5, Motion #4)*.
>
> **Basis.** Level ground, FPS units ($g = 32.2\text{ ft/s}^2$), no air resistance.
>
> **Step 1 (Maximum height $H$)**
>
> $$H = \frac{v_0^2 \sin^2\theta}{2g}$$
>
> $H = \frac{(300\text{ ft/s})^2 (\sin 45^\circ)^2}{2(32.2\text{ ft/s}^2)} = \frac{90{,}000(0.5)}{64.4} = 698.76\text{ ft}$
>
> **Step 2 (Horizontal range $R$)**
>
> $$R = \frac{v_0^2 \sin 2\theta}{g}$$
>
> $R = \frac{(300\text{ ft/s})^2 \sin 90^\circ}{32.2\text{ ft/s}^2} = \frac{90{,}000}{32.2} = 2795.03\text{ ft} = 931.7\text{ yd}$
>
> **Step 3 (Time of flight $T$)**
>
> $T = \frac{2(300\text{ ft/s})\sin 45^\circ}{32.2\text{ ft/s}^2} = \frac{424.264}{32.2} = 13.18\text{ s}$
>
> > [!success] Answer
> > $H = 698.8\text{ ft}$, $R = 2795\text{ ft}$ ($932\text{ yd}$), $T = 13.2\text{ s}$.

### 3.3 Horizontal release, elevated/depressed targets and inclined planes

When the target is **not** at the same elevation as the launch point ($y \ne 0$), **do not use $R = v_0^2\sin 2\theta / g$**. Instead, solve $y = v_{0y} t - \frac{1}{2}g t^2$ for $t$ (with $y < 0$ if the target is below launch) and then compute $x = v_{0x} t$ *(AERC Day 23, p. 4; Hibbeler Sec. 12.6)*.

For a projectile launched at angle $\theta$ from the horizontal onto an **inclined plane** sloped upward at angle $\beta$ from the horizontal, substituting $y = x\tan\beta$ into the trajectory equation yields the slant range $R_{\text{inc}}$ along the incline (replace $\beta$ by $-\beta$ for a downward slope) *(Capote & Mandawe p. 359)*:

$$R_{\text{inc}} = \frac{x}{\cos\beta} = \frac{2 v_0^2 \cos\theta \sin(\theta - \beta)}{g \cos^2\beta}, \qquad t_{\text{hit}} = \frac{2 v_0 \sin(\theta - \beta)}{g \cos\beta}$$

Maximum range up an incline $\beta$ occurs at $\theta_{\text{opt}} = 45^\circ + \beta/2$, which bisects the angle between the incline and the vertical.

> [!example] Worked Example 10. Horizontal bomb release from aircraft (AERC Day 23 Motion #5)
> A plane flying horizontally at $350\text{ km/h}$ at an altitude of $420\text{ m}$ releases a bomb. How far horizontally from the release point does the bomb hit the ground, and what is its impact velocity *(AERC Day 23, p. 5, Motion #5)*?
>
> **Basis.** Horizontal release means $\theta = 0^\circ$, so $v_{0x} = v_0$, $v_{0y} = 0$, and $y = -420\text{ m}$ with $g = 9.81\text{ m/s}^2$.
>
> **Step 1 (Convert aircraft speed to $\text{m/s}$)**
>
> $v_{0x} = \frac{350\text{ km/h}}{3.6} = 97.2222\text{ m/s}$
>
> **Step 2 (Fall time from vertical motion)**
>
> $-420\text{ m} = 0 - \frac{1}{2}(9.81\text{ m/s}^2) t^2 \implies t = \sqrt{\frac{2(420\text{ m})}{9.81\text{ m/s}^2}} = \sqrt{85.6269} = 9.2535\text{ s}$
>
> **Step 3 (Horizontal distance $x$)**
>
> $x = v_{0x} t = (97.2222\text{ m/s})(9.2535\text{ s}) = 899.64\text{ m}$
>
> **Step 4 (Impact speed and angle)**
>
> $v_{fy} = -g t = -(9.81\text{ m/s}^2)(9.2535\text{ s}) = -90.777\text{ m/s}$
>
> $v_f = \sqrt{(97.222)^2 + (-90.777)^2} = 133.01\text{ m/s}, \qquad \phi = \arctan\!\left(\frac{90.777}{97.222}\right) = 43.0^\circ\text{ below horizontal}$
>
> > [!success] Answer
> > $x = 900\text{ m}$ (matches Option D in AERC Day 23); $v_f = 133.0\text{ m/s}$ at $43.0^\circ$ below horizontal.

> [!example] Worked Example 11. Projectile hitting a target below launch elevation
> A cannon fires a projectile with an initial velocity of $1000\text{ m/s}$ at $30^\circ$ above the horizontal from a cliff $1500\text{ m}$ above a level plain. Find the horizontal distance from the cannon to the impact point *(Hibbeler Sec. 12.6; board elevated-target pattern)*.
>
> **Basis.** Launch at $(0, 0)$, target at $y = -1500\text{ m}$, $g = 9.81\text{ m/s}^2$.
>
> **Step 1 (Initial velocity components)**
>
> $v_{0x} = 1000\cos 30^\circ = 866.025\text{ m/s}, \qquad v_{0y} = 1000\sin 30^\circ = 500.0\text{ m/s}$
>
> **Step 2 (Flight time from $y = v_{0y} t - \frac{1}{2}g t^2$)**
>
> $-1500 = 500 t - 4.905 t^2 \implies 4.905 t^2 - 500 t - 1500 = 0$
>
> $t = \frac{500 + \sqrt{(-500)^2 - 4(4.905)(-1500)}}{2(4.905)} = \frac{500 + \sqrt{279{,}430}}{9.81} = \frac{500 + 528.611}{9.81} = 104.853\text{ s}$
>
> **Step 3 (Horizontal distance $x$)**
>
> $x = v_{0x} t = (866.025\text{ m/s})(104.853\text{ s}) = 90{,}805.7\text{ m}$
>
> > [!success] Answer
> > $x = 90{,}800\text{ m}$ ($90.8\text{ km}$).

> [!example] Worked Example 12. Projectile launched onto an inclined plane
> A projectile is fired at $v_0 = 40\text{ m/s}$ at $\theta = 45^\circ$ above the horizontal from the foot of a hill inclined at $\beta = 15^\circ$ above the horizontal. Determine the time of flight and the slant range $R_{\text{inc}}$ along the hillside *(Capote & Mandawe p. 359; Hibbeler Sec. 12.6)*.
>
> **Basis.** Upslope incline $\beta = 15^\circ$, launch $\theta = 45^\circ$, $g = 9.81\text{ m/s}^2$.
>
> **Step 1 (Time of flight to strike the incline)**
>
> $$t_{\text{hit}} = \frac{2 v_0 \sin(\theta - \beta)}{g \cos\beta}$$
>
> $t_{\text{hit}} = \frac{2(40\text{ m/s})\sin(45^\circ - 15^\circ)}{(9.81\text{ m/s}^2)\cos 15^\circ} = \frac{80(0.5000)}{9.81(0.96593)} = 4.2213\text{ s}$
>
> **Step 2 (Slant range along the incline)**
>
> $$R_{\text{inc}} = \frac{2 v_0^2 \cos\theta \sin(\theta - \beta)}{g \cos^2\beta}$$
>
> $R_{\text{inc}} = \frac{2(40\text{ m/s})^2 \cos 45^\circ \sin 30^\circ}{(9.81\text{ m/s}^2)(\cos 15^\circ)^2} = \frac{3200(0.70711)(0.5000)}{9.81(0.93301)} = \frac{1131.37}{9.1528} = 123.61\text{ m}$
>
> > [!success] Answer
> > $t_{\text{hit}} = 4.22\text{ s}$, $R_{\text{inc}} = 123.6\text{ m}$.

---

## 4. Normal and tangential (n-t) coordinates and circular kinematics

When the path of a particle is known in advance (a highway curve, a roller-coaster track, a flywheel rim, or a given plane curve $y = f(x)$), fixed $x$-$y$ axes mix changes in speed with changes in direction. Moving the coordinate frame onto the particle itself separates those two physical effects completely *(Hibbeler Sec. 12.7; Meriam & Kraige Sec. 2/5)*.

### 4.1 Path coordinate frame and radius of curvature

At any point $P$ on a curved path, define two mutually perpendicular unit vectors:
- The **tangential unit vector** $\mathbf{u}_t$ lies tangent to the path in the direction of motion.
- The **normal unit vector** $\mathbf{u}_n$ is perpendicular to $\mathbf{u}_t$ and points **toward the instantaneous center of curvature $O'$** (the concave side of the path).

Velocity always points purely along $\mathbf{u}_t$: $\mathbf{v} = v\mathbf{u}_t$. Differentiating $\mathbf{v}$ using $\dot{\mathbf{u}}_t = (v/\rho)\mathbf{u}_n$ splits acceleration into two orthogonal components *(Hibbeler Sec. 12.7)*:

$$\mathbf{a} = a_t \mathbf{u}_t + a_n \mathbf{u}_n, \qquad a_t = \dot{v} = \frac{dv}{dt}, \qquad a_n = \frac{v^2}{\rho}, \qquad a = \sqrt{a_t^2 + a_n^2}$$

- **$a_t = \dot{v}$ (tangential acceleration)** measures only the **rate of change in speed** (magnitude of $\mathbf{v}$). It satisfies the same 1D calculus links along arc length $s$: $a_t\,ds = v\,dv$.
- **$a_n = v^2/\rho$ (normal or centripetal acceleration)** measures only the **rate of change in direction** of $\mathbf{v}$. It is never negative and always points toward the center of curvature $O'$.

For a plane curve specified by $y = f(x)$, the **radius of curvature** $\rho$ is *(Hibbeler Sec. 12.7; Capote & Mandawe p. 360)*:

$$\rho = \frac{\left[1 + \left(\frac{dy}{dx}\right)^2\right]^{3/2}}{\left|\frac{d^2 y}{dx^2}\right|}$$

> [!info] Normal and tangential acceleration
> **Tangential acceleration** ($a_t = dv/dt$) alters the particle's speed along the path. **Normal (centripetal) acceleration** ($a_n = v^2/\rho$) bends the velocity vector toward the center of curvature of radius $\rho$.
>
> Formula: $a = \sqrt{a_t^2 + a_n^2} = \sqrt{\dot{v}^2 + (v^2/\rho)^2}$
>
> Units: $\text{m/s}^2$ ($\text{ft/s}^2$)
>
> *(Hibbeler Sec. 12.7; Meriam & Kraige Sec. 2/5)*

> [!tip] Quick fact
> - On a **straight line**, $\rho \to \infty$, so $a_n = 0$ and $a = a_t = \dot{v}$.
> - At **constant speed on a curve**, $a_t = 0$, so $a = a_n = v^2/\rho$ (nonzero acceleration even though speed is constant).[^aerc-centripetal]
> - At the **apex of a projectile**, velocity is horizontal ($v = v_0\cos\theta$) and gravity is perpendicular to the path ($a_n = g$), so the radius of curvature at the apex is $\rho_{\text{apex}} = (v_0\cos\theta)^2 / g$.

![[dyn-1-04-nt-coordinates-curvature.webp|480]]
*Normal-tangential ($n$-$t$) coordinate frame on the parabola $y = 0.05x^2$ at $P(10, 5)$ showing the osculating circle of radius $\rho = 28.3\text{ m}$ and the orthogonal acceleration components (Example 15).*

### 4.2 Circular motion and angular kinematics

For a particle moving on a circle of constant radius $r$ (such as a point on a rotating pulley or flywheel), $\rho = r$ everywhere and arc length is $s = r\theta$ (with $\theta$ in **radians**). Differentiating gives the linear-angular coupling *(AERC Day 23, p. 3; Capote & Mandawe p. 358)*:

$$v = r\omega = 2\pi r N = \pi D N, \qquad a_t = r\alpha, \qquad a_n = \frac{v^2}{r} = r\omega^2$$

where $\omega = d\theta/dt$ is angular velocity ($\text{rad/s}$), $\alpha = d\omega/dt$ is angular acceleration ($\text{rad/s}^2$), and $N$ is rotational speed in revolutions per second ($\text{rev/s}$; divide $\text{rpm}$ by $60$). When $\alpha$ is constant, the angular equations mirror the rectilinear constant-acceleration set *(AERC Day 23, p. 3)*:

$$\omega_f = \omega_0 + \alpha t, \qquad \theta = \omega_0 t + \frac{1}{2}\alpha t^2, \qquad \omega_f^2 = \omega_0^2 + 2\alpha\theta$$

> [!tip] Quick fact
> - **Conversions:** $1\text{ rev} = 2\pi\text{ rad} = 360^\circ$; $\omega\ (\text{rad/s}) = \frac{2\pi N_{\text{rpm}}}{60}$.
> - Pure angular equations ($\omega_f = \omega_0 + \alpha t$, etc.) work in either radians or revolutions if units stay consistent, **but any linear-angular link ($s = r\theta$, $v = r\omega$, $a_t = r\alpha$, $a_n = r\omega^2$) strictly requires radians**.

> [!example] Worked Example 13. Flywheel angular deceleration (AERC Day 23 Motion #3)
> A flywheel rotating at $12.57\text{ rad/s}$ slows down uniformly to $10.68\text{ rad/s}$ during a punching operation that requires $3/4\text{ s}$. Compute the angular acceleration in $\text{rad/s}^2$ and the angular displacement during this interval *(AERC Day 23, p. 5, Motion #3)*.
>
> **Basis.** Constant angular acceleration $\alpha$; $\omega_0 = 12.57\text{ rad/s}$, $\omega_f = 10.68\text{ rad/s}$, $t = 0.75\text{ s}$.
>
> **Step 1 (Angular acceleration $\alpha$)**
>
> $$\omega_f = \omega_0 + \alpha t$$
>
> $10.68\text{ rad/s} = 12.57\text{ rad/s} + \alpha(0.75\text{ s})$
>
> $\alpha = \frac{10.68 - 12.57}{0.75} = -2.520\text{ rad/s}^2$
>
> **Step 2 (Angular displacement $\theta$)**
>
> $\theta = \frac{\omega_0 + \omega_f}{2}\,t = \frac{12.57 + 10.68}{2}(0.75\text{ s}) = 8.719\text{ rad} = 1.388\text{ rev}$
>
> > [!success] Answer
> > $\alpha = -2.52\text{ rad/s}^2$ (decelerating); $\theta = 8.72\text{ rad}$ ($1.39\text{ rev}$).

> [!example] Worked Example 14. Total acceleration on a circular track
> A cyclist on a circular track of radius $r = 240\text{ m}$ is traveling at $8\text{ m/s}$, and his speed increases in the tangential direction at $1\text{ m/s}^2$. Determine the magnitude of his total acceleration and the angle it makes with the tangent *(Hibbeler Sec. 12.7; board $n$-$t$ pattern)*.
>
> **Basis.** Circular path ($\rho = r = 240\text{ m}$), $v = 8\text{ m/s}$, $a_t = 1.0\text{ m/s}^2$.
>
> **Step 1 (Normal acceleration)**
>
> $a_n = \frac{v^2}{r} = \frac{(8\text{ m/s})^2}{240\text{ m}} = 0.2667\text{ m/s}^2$
>
> **Step 2 (Total acceleration magnitude and angle)**
>
> $a = \sqrt{a_t^2 + a_n^2} = \sqrt{(1.0\text{ m/s}^2)^2 + (0.2667\text{ m/s}^2)^2} = \sqrt{1.0711} = 1.0349\text{ m/s}^2$
>
> $\phi = \arctan\!\left(\frac{a_n}{a_t}\right) = \arctan\!\left(\frac{0.2667}{1.0}\right) = 14.93^\circ$
>
> > [!success] Answer
> > $a = 1.03\text{ m/s}^2$ directed $14.9^\circ$ inward from the forward tangent.

> [!example] Worked Example 15. Acceleration along a parabolic path using radius of curvature
> A particle travels along the parabolic path $y = 0.05x^2$ (with $x$ and $y$ in meters). When it passes $x = 10\text{ m}$, its speed is $v = 15\text{ m/s}$ and its speed is increasing at $2.0\text{ m/s}^2$. Find the radius of curvature and the magnitude of total acceleration at this instant *(Hibbeler Sec. 12.7)*.
>
> **Basis.** Compute $dy/dx$ and $d^2y/dx^2$ at $x = 10\text{ m}$ to obtain $\rho$, then combine $a_t$ and $a_n$.
>
> **Step 1 (Derivatives and radius of curvature at $x = 10\text{ m}$)**
>
> $\frac{dy}{dx} = 0.10x \implies \left.\frac{dy}{dx}\right|_{x=10} = 1.0, \qquad \frac{d^2y}{dx^2} = 0.10$
>
> $$\rho = \frac{\left[1 + (dy/dx)^2\right]^{3/2}}{|d^2y/dx^2|}$$
>
> $\rho = \frac{(1 + 1.0^2)^{3/2}}{|0.10|} = \frac{2\sqrt{2}}{0.10} = 28.284\text{ m}$
>
> **Step 2 (Normal and total acceleration)**
>
> $a_n = \frac{v^2}{\rho} = \frac{(15\text{ m/s})^2}{28.284\text{ m}} = 7.9550\text{ m/s}^2$
>
> $a = \sqrt{a_t^2 + a_n^2} = \sqrt{(2.0)^2 + (7.9550)^2} = \sqrt{67.282} = 8.2025\text{ m/s}^2$
>
> > [!success] Answer
> > $\rho = 28.3\text{ m}$, $a = 8.20\text{ m/s}^2$.

---

## 5. Polar and cylindrical (r-theta-z) coordinates

When a particle is tracked by a radar dish, guided by a rotating slotted arm, or constrained to a helical cam, its motion is naturally given in terms of radial distance $r$ from a fixed pole $O$, azimuth angle $\theta$ (in radians), and vertical elevation $z$ *(Hibbeler Sec. 12.8; Meriam & Kraige Sec. 2/6)*.

### 5.1 Rotating unit vectors and their derivatives

Define the right-handed orthogonal triad $(\mathbf{u}_r, \mathbf{u}_\theta, \mathbf{u}_z)$ at the particle, where $\mathbf{u}_r$ points radially outward along increasing $r$, $\mathbf{u}_\theta$ points perpendicular to $\mathbf{u}_r$ in the direction of increasing $\theta$, and $\mathbf{u}_z$ is fixed along the $z$-axis. Because $\mathbf{u}_r$ and $\mathbf{u}_\theta$ rotate with the radial line at angular rate $\dot{\theta}$, their time derivatives are nonzero *(Hibbeler Sec. 12.8)*:

$$\dot{\mathbf{u}}_r = \dot{\theta}\,\mathbf{u}_\theta, \qquad \dot{\mathbf{u}}_\theta = -\dot{\theta}\,\mathbf{u}_r, \qquad \dot{\mathbf{u}}_z = \mathbf{0}$$

### 5.2 Velocity and acceleration in polar and cylindrical coordinates

Starting from the position vector $\mathbf{r}_P = r\mathbf{u}_r + z\mathbf{u}_z$ and differentiating twice using the product rule and the unit-vector derivatives above gives the cylindrical velocity and acceleration formulas *(Hibbeler Sec. 12.8; Meriam & Kraige Sec. 2/6)*:

$$\mathbf{v} = \dot{r}\mathbf{u}_r + (r\dot{\theta})\mathbf{u}_\theta + \dot{z}\mathbf{u}_z, \qquad v = \sqrt{\dot{r}^2 + (r\dot{\theta})^2 + \dot{z}^2}$$

$$\mathbf{a} = (\ddot{r} - r\dot{\theta}^2)\mathbf{u}_r + (r\ddot{\theta} + 2\dot{r}\dot{\theta})\mathbf{u}_\theta + \ddot{z}\mathbf{u}_z, \qquad a = \sqrt{a_r^2 + a_\theta^2 + a_z^2}$$

Every term in $a_r$ and $a_\theta$ has a clear physical origin:
- **$\ddot{r}$** is the radial acceleration along the rotating arm.
- **$-r\dot{\theta}^2$** is the inward **centripetal acceleration** required to keep the particle turning with the radial line.
- **$r\ddot{\theta}$** is the transverse acceleration from the arm's angular acceleration $\ddot{\theta}$.
- **$2\dot{r}\dot{\theta}$** is the **Coriolis acceleration**: half ($\dot{r}\dot{\theta}$) comes from the changing direction of the radial velocity $\dot{r}\mathbf{u}_r$, and the other half ($\dot{r}\dot{\theta}$) comes from the changing magnitude of the transverse speed $r\dot{\theta}$ as $r$ grows.

> [!info] Cylindrical acceleration components
> In cylindrical coordinates $(r, \theta, z)$, the radial, transverse, and axial acceleration components are $a_r = \ddot{r} - r\dot{\theta}^2$, $a_\theta = r\ddot{\theta} + 2\dot{r}\dot{\theta}$, and $a_z = \ddot{z}$.
>
> Units: $r, z$ in $\text{m}$ ($\text{ft}$); $\theta$ strictly in $\text{rad}$; $\dot{\theta}$ in $\text{rad/s}$; $\ddot{\theta}$ in $\text{rad/s}^2$; $a_r, a_\theta, a_z$ in $\text{m/s}^2$ ($\text{ft/s}^2$).
>
> *(Hibbeler Sec. 12.8; Meriam & Kraige Sec. 2/6)*

> [!tip] Quick fact
> - **Circular motion is a special case of polar coordinates:** when $r = \text{const}$, $\dot{r} = \ddot{r} = 0$, so $v_r = 0$, $v_\theta = r\dot{\theta}$, $a_r = -r\dot{\theta}^2$ (pointing inward, opposite $\mathbf{u}_r$), and $a_\theta = r\ddot{\theta}$.
> - **Sign trap:** The radial unit vector $\mathbf{u}_r$ points **outward**, whereas the normal unit vector $\mathbf{u}_n$ points **inward** toward the center of curvature. For circular motion, $a_r = -a_n$.

![[dyn-1-05-polar-cylindrical-coords.webp|480]]
*(a) Polar coordinate frame $(r, \theta)$ attached to a rotating slotted arm. (b) 3D cylindrical coordinate triad $(\mathbf{u}_r, \mathbf{u}_\theta, \mathbf{u}_z)$ along a helical path (Example 17).*

> [!example] Worked Example 16. Collar sliding on a rotating slotted arm (polar coordinates)
> A collar $P$ slides outward along a rotating slotted arm such that $r = 0.5t^2\text{ m}$ and $\theta = 0.4t^2\text{ rad}$, where $t$ is in seconds. Determine the magnitudes of velocity and acceleration of the collar at $t = 2\text{ s}$ *(Hibbeler Sec. 12.8)*.
>
> **Basis.** Planar polar motion ($z = 0$); evaluate $r, \dot{r}, \ddot{r}, \dot{\theta}, \ddot{\theta}$ at $t = 2\text{ s}$ in meters and radians.
>
> **Step 1 (Time derivatives at $t = 2\text{ s}$)**
>
> $r = 0.5(2)^2 = 2.0\text{ m}, \qquad \dot{r} = t = 2.0\text{ m/s}, \qquad \ddot{r} = 1.0\text{ m/s}^2$
>
> $\dot{\theta} = 0.8t = 1.6\text{ rad/s}, \qquad \ddot{\theta} = 0.8\text{ rad/s}^2$
>
> **Step 2 (Velocity components and magnitude)**
>
> $v_r = \dot{r} = 2.000\text{ m/s}$
>
> $v_\theta = r\dot{\theta} = (2.0\text{ m})(1.6\text{ rad/s}) = 3.200\text{ m/s}$
>
> $v = \sqrt{(2.000)^2 + (3.200)^2} = \sqrt{14.24} = 3.774\text{ m/s}$
>
> **Step 3 (Acceleration components and magnitude)**
>
> $a_r = \ddot{r} - r\dot{\theta}^2 = 1.0\text{ m/s}^2 - (2.0\text{ m})(1.6\text{ rad/s})^2 = 1.0 - 5.12 = -4.120\text{ m/s}^2$
>
> $a_\theta = r\ddot{\theta} + 2\dot{r}\dot{\theta} = (2.0\text{ m})(0.8\text{ rad/s}^2) + 2(2.0\text{ m/s})(1.6\text{ rad/s}) = 1.6 + 6.4 = 8.000\text{ m/s}^2$
>
> $a = \sqrt{(-4.120)^2 + (8.000)^2} = \sqrt{80.9744} = 8.999\text{ m/s}^2$
>
> > [!success] Answer
> > $v = 3.77\text{ m/s}$, $a = 9.00\text{ m/s}^2$ ($a_r = -4.12\text{ m/s}^2$, $a_\theta = +8.00\text{ m/s}^2$).

> [!example] Worked Example 17. Particle moving along a 3D cylindrical helix
> A particle travels along a cylindrical helix defined by $r = 2\text{ m}$ (constant), $\theta = 3t\text{ rad}$, and $z = 0.5t^2\text{ m}$, where $t$ is in seconds. Find its speed and acceleration magnitude at $t = 2\text{ s}$ *(Hibbeler Sec. 12.8)*.
>
> **Basis.** Constant radius ($\dot{r} = \ddot{r} = 0$) and constant angular rate ($\dot{\theta} = 3\text{ rad/s}$, $\ddot{\theta} = 0$); axial motion $\dot{z} = t$, $\ddot{z} = 1\text{ m/s}^2$.
>
> **Step 1 (Velocity components at $t = 2\text{ s}$)**
>
> $v_r = 0, \qquad v_\theta = r\dot{\theta} = (2\text{ m})(3\text{ rad/s}) = 6.0\text{ m/s}, \qquad v_z = \dot{z} = 2.0\text{ m/s}$
>
> $v = \sqrt{0^2 + 6.0^2 + 2.0^2} = \sqrt{40} = 6.325\text{ m/s}$
>
> **Step 2 (Acceleration components at $t = 2\text{ s}$)**
>
> $a_r = 0 - (2\text{ m})(3\text{ rad/s})^2 = -18.0\text{ m/s}^2, \qquad a_\theta = 0, \qquad a_z = \ddot{z} = 1.0\text{ m/s}^2$
>
> $a = \sqrt{(-18.0)^2 + 0^2 + (1.0)^2} = \sqrt{325} = 18.028\text{ m/s}^2$
>
> > [!success] Answer
> > $v = 6.32\text{ m/s}$, $a = 18.0\text{ m/s}^2$.

---

## 6. Absolute dependent motion (pulley systems) and relative motion

### 6.1 Cord-length constraint method for pulley systems

When two or more particles are linked by inextensible cords wrapped around pulleys, their motions are **dependent**. Instead of guessing velocity ratios by inspection, apply a four-step geometric constraint procedure *(Hibbeler Sec. 12.9; Meriam & Kraige Sec. 2/9)*:

1. **Establish a fixed datum** (usually through a fixed ceiling or fixed pulley axle).
2. **Define position coordinates** ($s_A, s_B, s_P, \dots$) from the fixed datum to each moving block and each **movable pulley**, directed along the line of motion.
3. **Write one cord-length equation per cord** by summing all variable straight-line segments (ignoring constant segments wrapped around pulleys or fixed wall offsets): $\sum c_i s_i = L_{\text{const}}$.
4. **Differentiate once for velocity and twice for acceleration** ($\sum c_i v_i = 0$ and $\sum c_i a_i = 0$). A negative sign indicates motion opposite the chosen positive coordinate direction.

> [!tip] Quick fact
> - **Multiple cords:** Write a separate length equation for each cord, then eliminate the intermediate movable-pulley coordinate $s_P$ before or after differentiating.
> - **Mechanical advantage check:** If $n$ vertical cord segments support a movable block $B$ on a single cord pulled by $A$, then $s_A + n s_B = L \implies v_B = -v_A / n$ and $a_B = -a_A / n$.

![[dyn-1-06-pulley-and-relative-motion.webp|480]]
*(a) Compound two-cord pulley system with fixed datum and coordinates $s_A, s_P, s_B$ (Example 18). (b) Relative-velocity vector triangle for an upstream-aimed river crossing (Example 19).*

> [!example] Worked Example 18. Compound two-cord pulley constraint
> In the two-cord pulley system shown in the figure above, Cord 1 runs from block $A$ over a fixed pulley, down around movable pulley $P$, and up to the ceiling. Cord 2 runs from the bottom of movable pulley $P$ down around a second movable pulley carrying block $B$ and up to the ceiling. If block $A$ is pulled downward at $v_A = 6.0\text{ m/s}$ with downward acceleration $a_A = 2.0\text{ m/s}^2$, determine the velocity and acceleration of block $B$ *(Hibbeler Sec. 12.9)*.
>
> **Basis.** Measure $s_A$, $s_P$, and $s_B$ positive downward from the fixed ceiling datum.
>
> **Step 1 (Write cord-length equations)**
>
> Cord 1: $s_A + 2s_P = L_1$
>
> Cord 2: $(s_B - s_P) + s_B = L_2 \implies 2s_B - s_P = L_2$
>
> **Step 2 (Eliminate intermediate pulley coordinate $s_P$)**
>
> From Cord 2, $s_P = 2s_B - L_2$. Substituting into Cord 1:
>
> $s_A + 2(2s_B - L_2) = L_1 \implies s_A + 4s_B = L_1 + 2L_2 = \text{const}$
>
> **Step 3 (Differentiate for velocity and acceleration)**
>
> $v_A + 4v_B = 0 \implies v_B = -\frac{v_A}{4} = -\frac{6.0\text{ m/s}}{4} = -1.50\text{ m/s}$
>
> $a_A + 4a_B = 0 \implies a_B = -\frac{a_A}{4} = -\frac{2.0\text{ m/s}^2}{4} = -0.50\text{ m/s}^2$
>
> > [!success] Answer
> > $v_B = 1.50\text{ m/s}$ upward; $a_B = 0.50\text{ m/s}^2$ upward.

### 6.2 Relative motion using translating axes

When two particles $A$ and $B$ move independently, attach a **translating** (non-rotating) reference frame $x'$-$y'$-$z'$ to particle $A$. Because the translating axes keep fixed orientation, differentiating $\mathbf{r}_B = \mathbf{r}_A + \mathbf{r}_{B/A}$ yields *(Hibbeler Sec. 12.10; Meriam & Kraige Sec. 2/8)*:

$$\mathbf{r}_B = \mathbf{r}_A + \mathbf{r}_{B/A}, \qquad \mathbf{v}_B = \mathbf{v}_A + \mathbf{v}_{B/A}, \qquad \mathbf{a}_B = \mathbf{a}_A + \mathbf{a}_{B/A}$$

Read the subscript **$B/A$** as **"$B$ as observed from $A$"** (or "$B$ relative to $A$"). Rearranging gives $\mathbf{v}_{B/A} = \mathbf{v}_B - \mathbf{v}_A$ and $\mathbf{a}_{B/A} = \mathbf{a}_B - \mathbf{a}_A$.

> [!info] Relative velocity and acceleration (translating frame)
> For two particles $A$ and $B$ observed from a fixed inertial frame, the velocity and acceleration of $B$ relative to a translating frame on $A$ are $\mathbf{v}_{B/A} = \mathbf{v}_B - \mathbf{v}_A$ and $\mathbf{a}_{B/A} = \mathbf{a}_B - \mathbf{a}_A$.
>
> *(Hibbeler Sec. 12.10)*

> [!example] Worked Example 19. River crossing directly to the opposite bank
> A river $600\text{ m}$ wide flows downstream at $v_W = 4.5\text{ km/h}$. A boat capable of $v_{B/W} = 12\text{ km/h}$ in still water must reach the point on the opposite bank directly across from its launch point. Find (a) the upstream heading angle $\theta$ measured from the straight-across line, (b) the boat's resultant speed across the river, and (c) the crossing time *(Hibbeler Sec. 12.10; board relative-velocity pattern)*.
>
> **Basis.** $\mathbf{v}_B = \mathbf{v}_W + \mathbf{v}_{B/W}$; for a straight-across resultant $\mathbf{v}_B$, the upstream component of $\mathbf{v}_{B/W}$ must cancel $v_W$.
>
> **Step 1 (Upstream heading angle $\theta$)**
>
> $v_{B/W}\sin\theta = v_W \implies \sin\theta = \frac{4.5\text{ km/h}}{12\text{ km/h}} = 0.375$
>
> $\theta = \arcsin(0.375) = 22.02^\circ\text{ upstream}$
>
> **Step 2 (Resultant speed directly across the river)**
>
> $v_B = \sqrt{v_{B/W}^2 - v_W^2} = \sqrt{(12)^2 - (4.5)^2} = \sqrt{123.75} = 11.124\text{ km/h}$
>
> $v_B = \frac{11.124\text{ km/h}}{3.6} = 3.090\text{ m/s}$
>
> **Step 3 (Crossing time)**
>
> $t = \frac{W}{v_B} = \frac{600\text{ m}}{3.090\text{ m/s}} = 194.2\text{ s}\ (3.24\text{ min})$
>
> > [!success] Answer
> > (a) $\theta = 22.0^\circ$ upstream; (b) $v_B = 11.1\text{ km/h}$ ($3.09\text{ m/s}$); (c) $t = 194\text{ s}$.

> [!example] Worked Example 20. Relative velocity and acceleration of two vehicles
> At a given instant, Car $A$ moves due north along a straight road at $60\text{ km/h}$ while accelerating at $2.0\text{ m/s}^2$. At the same instant, Car $B$ moves due east at a constant speed of $80\text{ km/h}$ along a circular curve of radius $r = 200\text{ m}$ whose center lies due north of $B$. Determine the velocity and acceleration of Car $B$ relative to Car $A$ *(Hibbeler Sec. 12.10)*.
>
> **Basis.** Take $+x$ east ($\mathbf{i}$) and $+y$ north ($\mathbf{j}$). Car $B$ has $a_{tB} = 0$ and normal acceleration $a_{nB} = v_B^2 / r$ directed due north ($+\mathbf{j}$).
>
> **Step 1 (Convert speeds and find $\mathbf{v}_{B/A}$)**
>
> $v_A = \frac{60}{3.6} = 16.667\text{ m/s} \implies \mathbf{v}_A = 16.667\mathbf{j}\text{ m/s}$
>
> $v_B = \frac{80}{3.6} = 22.222\text{ m/s} \implies \mathbf{v}_B = 22.222\mathbf{i}\text{ m/s}$
>
> $\mathbf{v}_{B/A} = \mathbf{v}_B - \mathbf{v}_A = 22.222\mathbf{i} - 16.667\mathbf{j}\text{ m/s}$
>
> $v_{B/A} = \sqrt{(22.222)^2 + (-16.667)^2} = 27.778\text{ m/s}\ (100.0\text{ km/h}), \qquad \phi = \arctan\!\left(\frac{-16.667}{22.222}\right) = -36.87^\circ$
>
> **Step 2 (Find $\mathbf{a}_{B/A}$)**
>
> $\mathbf{a}_A = 2.000\mathbf{j}\text{ m/s}^2$
>
> $a_{nB} = \frac{v_B^2}{r} = \frac{(22.222\text{ m/s})^2}{200\text{ m}} = 2.469\text{ m/s}^2 \implies \mathbf{a}_B = 2.469\mathbf{j}\text{ m/s}^2$
>
> $\mathbf{a}_{B/A} = \mathbf{a}_B - \mathbf{a}_A = (2.469 - 2.000)\mathbf{j} = +0.469\mathbf{j}\text{ m/s}^2$
>
> > [!success] Answer
> > $\mathbf{v}_{B/A} = 27.8\text{ m/s}$ ($100\text{ km/h}$) at $36.9^\circ$ south of east; $\mathbf{a}_{B/A} = 0.469\text{ m/s}^2$ due north.

---

## 7. Self-checks

> [!question]- 1. A particle starts at $s = 0$ with $v_0 = 10\text{ m/s}$ and constant acceleration $a = -2\text{ m/s}^2$. Compare its displacement and total distance traveled after $t = 8\text{ s}$.
> > [!success]- Answer
> > Reversal occurs when $v = 10 - 2t = 0 \implies t = 5\text{ s}$, where $s(5) = 10(5) - \frac{1}{2}(2)(25) = 25\text{ m}$. At $t = 8\text{ s}$, $s(8) = 10(8) - \frac{1}{2}(2)(64) = 16\text{ m}$. Thus **displacement** is $\Delta s = 16\text{ m}$, while **total distance** is $25 + (25 - 16) = 34\text{ m}$.

> [!question]- 2. A stone is thrown vertically upward at $20\text{ m/s}$ from the edge of a $30\text{ m}$ high cliff. How long does it take to hit the ground at the base of the cliff?
> > [!success]- Answer
> > With $+y$ upward from the cliff edge, $-30 = 20t - 4.905t^2 \implies 4.905t^2 - 20t - 30 = 0$. The positive root is $t = (20 + \sqrt{400 + 588.6}) / 9.81 = 5.24\text{ s}$.

> [!question]- 3. Two projectiles are launched on level ground at $v_0 = 50\text{ m/s}$, one at $30^\circ$ and one at $60^\circ$. Compare their horizontal ranges and maximum heights.
> > [!success]- Answer
> > Both achieve the same range $R = 50^2\sin 60^\circ / 9.81 = 220.7\text{ m}$ (complementary angles). Their maximum heights are $H_{30} = (50\sin 30^\circ)^2/(2\times 9.81) = 31.86\text{ m}$ and $H_{60} = (50\sin 60^\circ)^2/(2\times 9.81) = 95.57\text{ m}$ (a $1:3$ ratio).

> [!question]- 4. A marksman aims horizontally at a bull's-eye $50\text{ m}$ away with a muzzle velocity of $350\text{ m/s}$. How far below the bull's-eye does the bullet strike (neglecting air drag)?
> > [!success]- Answer
> > Flight time $t = 50 / 350 = 0.1429\text{ s}$; vertical drop $h = \frac{1}{2}(9.81)(0.1429)^2 = 0.1001\text{ m} = 10.0\text{ cm}$.

> [!question]- 5. A projectile is launched at $v_0 = 40\text{ m/s}$ at $60^\circ$ above the horizontal. What is the radius of curvature $\rho$ of its trajectory at the highest point?
> > [!success]- Answer
> > At the apex, $v = v_x = 40\cos 60^\circ = 20\text{ m/s}$ and $a_n = g = 9.81\text{ m/s}^2$, so $\rho = v^2 / a_n = 20^2 / 9.81 = 40.8\text{ m}$.

> [!question]- 6. A collar moves along a rotating rod with $r = 2 + 0.5t\text{ m}$ and $\theta = 2t\text{ rad}$. Find the magnitude of its acceleration at $t = 2\text{ s}$.
> > [!success]- Answer
> > At $t = 2\text{ s}$: $r = 3\text{ m}$, $\dot{r} = 0.5\text{ m/s}$, $\ddot{r} = 0$, $\dot{\theta} = 2\text{ rad/s}$, $\ddot{\theta} = 0$. Then $a_r = 0 - 3(2)^2 = -12.0\text{ m/s}^2$ and $a_\theta = 0 + 2(0.5)(2) = +2.0\text{ m/s}^2$, so $a = \sqrt{(-12)^2 + 2^2} = 12.17\text{ m/s}^2$.

> [!question]- 7. A single cord runs from block $A$ over a fixed pulley, down around a movable pulley attached to block $B$, and up to the ceiling. If block $A$ moves downward at $4\text{ m/s}$, what is the velocity of block $B$?
> > [!success]- Answer
> > Cord length $s_A + 2s_B = L \implies v_A + 2v_B = 0 \implies v_B = -4/2 = -2\text{ m/s}$ ($2\text{ m/s}$ upward).

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Constant-acceleration rectilinear and braking
- **Recognize:** Car, truck, or train changing speed uniformly over a given distance or time.
- **Fast path:** Convert $\text{km/h} \to \text{m/s}$ by dividing by $3.6$ first. Pick the one equation missing the variable not mentioned: no $t \implies v_f^2 = v_0^2 + 2a\Delta s$; no $v_f \implies \Delta s = v_0 t + \frac{1}{2}at^2$; no $a \implies \Delta s = \frac{1}{2}(v_0 + v_f)t$.

### Pattern 2: Calculus motion ($s(t)$, $v(t)$, or $a(s)$ given)
- **Recognize:** Polynomial, trig, or $1/t$ expression for position, velocity, or acceleration.
- **Fast path:** Differentiate downward ($s \to v \to a$) or integrate upward ($a \to v \to s$). If asked for **total distance**, always check whether $v(t) = 0$ inside the interval and split the integral at every root.

### Pattern 3: Free fall, ascending carrier and splash-sound delay
- **Recognize:** Stone dropped from a tower, ascending balloon, elevator, or bridge above water.
- **Fast path:** Fix $+y$ upward at the release point so $a_y = -g$ ($9.81\text{ m/s}^2$ or $32.2\text{ ft/s}^2$) and ground is $y = -h$. For splash-sound delay, solve $\frac{g}{2c}t_1^2 + t_1 - T = 0$ directly on the calculator's quadratic solver, then $h = \frac{1}{2}g t_1^2$.

### Pattern 4: Projectiles (level vs. elevated vs. horizontal release)
- **Recognize:** Launch speed $v_0$ and angle $\theta$, or horizontal bomber/rifle shot.
- **Fast path:** Check target elevation first. If level ($y = 0$), use $R = v_0^2\sin 2\theta / g$, $H = v_0^2\sin^2\theta / (2g)$, $T = 2v_0\sin\theta / g$. If horizontal release ($\theta = 0^\circ$), $t = \sqrt{2h/g}$ and $x = v_0 t$. If elevated/depressed ($y \ne 0$), solve $y = (v_0\sin\theta)t - \frac{1}{2}gt^2$ for $t$, then $x = (v_0\cos\theta)t$.

### Pattern 5: Circular and $n$-$t$ acceleration
- **Recognize:** Vehicle on a curve of radius $r$ (or $y = f(x)$) speeding up or slowing down, or flywheel RPM change.
- **Fast path:** Convert RPM to $\text{rad/s}$ ($\omega = 2\pi N / 60$). Compute $a_n = v^2/\rho = r\omega^2$ and $a_t = \dot{v} = r\alpha$, then combine with $a = \sqrt{a_t^2 + a_n^2}$. Never forget $a_n$ when speed is constant.

### Pattern 6: Pulley constraints and relative velocity
- **Recognize:** Connected blocks on pulleys, river-crossing boats, or two vehicles approaching an intersection.
- **Fast path:** For pulleys, count supporting cord segments from a fixed datum ($\sum c_i s_i = L$) and differentiate. For river crossings straight across, $\sin\theta = v_{\text{stream}} / v_{\text{boat}}$ and $v_{\text{net}} = \sqrt{v_{\text{boat}}^2 - v_{\text{stream}}^2}$.

---

## Appendix A. Formula sheet

### Rectilinear kinematics
| Quantity / Relation | Formula | Units (SI / FPS) |
|---|---|---|
| Differential definitions | $v = \frac{ds}{dt},\quad a = \frac{dv}{dt},\quad a\,ds = v\,dv$ | $\text{m/s}$, $\text{m/s}^2$ / $\text{ft/s}$, $\text{ft/s}^2$ |
| Constant acceleration | $v_f = v_0 + a_c t$ | $\text{m/s}$ / $\text{ft/s}$ |
| Constant acceleration | $s - s_0 = v_0 t + \frac{1}{2}a_c t^2 = \frac{v_0 + v_f}{2}t$ | $\text{m}$ / $\text{ft}$ |
| Constant acceleration (time-free) | $v_f^2 = v_0^2 + 2a_c (s - s_0)$ | $\text{m}^2/\text{s}^2$ / $\text{ft}^2/\text{s}^2$ |
| Vertical free fall ($+y$ up) | $y = v_{0y} t - \frac{1}{2}g t^2,\quad v_y = v_{0y} - gt,\quad v_y^2 = v_{0y}^2 - 2gy$ | $g = 9.81\text{ m/s}^2 = 32.2\text{ ft/s}^2$ |

### Curvilinear rectangular and projectile motion
| Quantity / Relation | Formula | Notes |
|---|---|---|
| Rectangular components | $v = \sqrt{\dot{x}^2 + \dot{y}^2 + \dot{z}^2},\quad a = \sqrt{\ddot{x}^2 + \ddot{y}^2 + \ddot{z}^2}$ | 3 independent 1D axes |
| Trajectory equation | $y = x\tan\theta - \frac{g x^2}{2 v_0^2 \cos^2\theta}$ | Valid for any $(x, y)$ |
| Level-ground time of flight | $T = \frac{2 v_0 \sin\theta}{g}$ | Requires $y_{\text{land}} = y_{\text{launch}}$ |
| Maximum height above launch | $H = \frac{v_0^2 \sin^2\theta}{2g}$ | $v_y = 0$ at apex |
| Level-ground horizontal range | $R = \frac{v_0^2 \sin 2\theta}{g}$ | Max at $\theta = 45^\circ$ ($R_{\max} = v_0^2/g$) |
| Inclined-plane slant range | $R_{\text{inc}} = \frac{2 v_0^2 \cos\theta \sin(\theta - \beta)}{g\cos^2\beta}$ | $+\beta$ upslope, $-\beta$ downslope |

### Normal-tangential, circular, polar and relative motion
| Quantity / Relation | Formula | Units / Notes |
|---|---|---|
| $n$-$t$ acceleration | $a_t = \dot{v},\quad a_n = \frac{v^2}{\rho},\quad a = \sqrt{a_t^2 + a_n^2}$ | $\mathbf{u}_n$ points toward center of curvature |
| Radius of curvature | $\rho = \frac{[1 + (dy/dx)^2]^{3/2}}{|d^2y/dx^2|}$ | $\text{m}$ / $\text{ft}$ |
| Circular coupling | $v = r\omega = \pi D N,\quad a_t = r\alpha,\quad a_n = r\omega^2$ | $\theta, \omega, \alpha$ in radians |
| Constant angular acceleration | $\omega_f = \omega_0 + \alpha t,\quad \theta = \omega_0 t + \frac{1}{2}\alpha t^2,\quad \omega_f^2 = \omega_0^2 + 2\alpha\theta$ | $\text{rad/s}$, $\text{rad/s}^2$, $\text{rad}$ |
| Cylindrical velocity | $v_r = \dot{r},\quad v_\theta = r\dot{\theta},\quad v_z = \dot{z}$ | $\theta$ in $\text{rad}$ |
| Cylindrical acceleration | $a_r = \ddot{r} - r\dot{\theta}^2,\quad a_\theta = r\ddot{\theta} + 2\dot{r}\dot{\theta},\quad a_z = \ddot{z}$ | Includes centripetal & Coriolis terms |
| Cord-length constraint | $\sum c_i s_i = L \implies \sum c_i v_i = 0 \implies \sum c_i a_i = 0$ | Measure from fixed datum |
| Relative motion (translating) | $\mathbf{v}_B = \mathbf{v}_A + \mathbf{v}_{B/A},\quad \mathbf{a}_B = \mathbf{a}_A + \mathbf{a}_{B/A}$ | Non-rotating frame on $A$ |

---

## Appendix B. Board traps

1. **Confusing displacement with total distance traveled.** Integrating $v(t)$ directly over $[t_1, t_2]$ gives displacement $\Delta s$, not distance $s_T$, whenever $v(t)$ changes sign inside the interval.
2. **Applying constant-acceleration formulas to variable acceleration.** If $a$ is given as a function of $t$, $s$, or $v$, you must integrate; $v_f = v_0 + at$ is invalid.
3. **Forgetting the $\text{km/h} \to \text{m/s}$ conversion ($\div 3.6$).** Plugging $90\text{ km/h}$ directly into $v^2 = 2as$ with $s$ in meters inflates the answer by $3.6^2 = 12.96\times$.
4. **Setting $v_0 = 0$ for an object dropped from a moving balloon or elevator.** "Dropped" means zero velocity *relative to the carrier*, so the object inherits the carrier's upward or downward velocity at release.
5. **Using $R = v_0^2 \sin 2\theta / g$ for elevated or depressed targets.** That formula holds only when landing and launch elevations are identical ($y = 0$).
6. **Setting $a = 0$ at the apex of a vertical throw or projectile.** Only $v_y = 0$ at the apex; vertical acceleration remains $g$ downward throughout the entire flight.
7. **Using degrees instead of radians in circular or polar formulas.** $v = r\omega$, $a_n = r\omega^2$, and $a_\theta = r\ddot{\theta} + 2\dot{r}\dot{\theta}$ fail unless $\theta, \dot{\theta}, \ddot{\theta}$ are in radians.
8. **Mixing $a_n$ with total acceleration $a$ on a curved path.** When speed changes along a curve, total acceleration is $\sqrt{a_t^2 + a_n^2}$, not $a_t$ alone and not $v^2/r$ alone.
9. **Omitting the Coriolis term $2\dot{r}\dot{\theta}$ in polar coordinates.** When a collar slides along a rotating rod, $a_\theta$ is $r\ddot{\theta} + 2\dot{r}\dot{\theta}$, even if $\ddot{\theta} = 0$.
10. **Mixing up the direction of $\mathbf{u}_r$ and $\mathbf{u}_n$.** $\mathbf{u}_r$ points radially outward from the pole, so centripetal acceleration is negative ($-r\dot{\theta}^2\mathbf{u}_r$), whereas $\mathbf{u}_n$ points inward ($+v^2/\rho\,\mathbf{u}_n$).
11. **Forgetting to include the sound-return time in bridge/well drop problems.** Using $h = \frac{1}{2}g(3)^2 = 44.1\text{ m}$ instead of splitting $t_1 + t_2 = 3\text{ s}$ overstates the height (correct: $40.7\text{ m}$).
12. **Mixing up $\mathbf{v}_{B/A}$ with $\mathbf{v}_{A/B}$.** $\mathbf{v}_{B/A} = \mathbf{v}_B - \mathbf{v}_A$ is the velocity of $B$ seen from $A$; reversing the subtraction flips the direction by $180^\circ$.

---

## Appendix C. Source index

### AERC Engineering Sciences (Physics & Mechanics) Day 15 (`AERC Day 23.pdf`, pp. 2 to 5)

| Page | Content in source | Where it landed |
|---|---|---|
| 1 | Statics (force components, resultants, equilibrium) and dry friction | [[Force Vectors and Particle Equilibrium]], [[Dry Friction and Applications]] |
| 2 (top) | Belt friction and statics/friction problems | [[Dry Friction and Applications]], [[Equilibrium of Rigid Bodies]] |
| 2 (bottom) | Section III.1 Rectilinear Motion (uniform speed and varying speed formulas) | Section 1.3 |
| 3 | Section III.2 Free Falling Body, III.3 Circular Motion, III.4 Projectile Motion (part A-B) | Sections 2.1, 3.2, 4.2 |
| 4 (top) | Section III.4 Projectile Motion (horizontal and vertical equations, notes) | Sections 3.2, 3.3 |
| 4 (bottom) | Section IV Reverse Effective Force | [[Kinetics, work-energy & momentum]] |
| 5 (Motion #1) | Truck braking from $90\text{ km/h}$ in $60\text{ m}$ | Worked Example 4 (Section 1.3) |
| 5 (Motion #2) | Stone dropped from bridge, splash heard $3\text{ s}$ later | Worked Example 6 (Section 2.2) |
| 5 (Motion #3) | Flywheel slowing from $12.57$ to $10.68\text{ rad/s}$ in $3/4\text{ s}$ | Worked Example 13 (Section 4.2) |
| 5 (Motion #4) | Shot fired at $45^\circ$, $300\text{ ft/s}$ | Worked Example 9 (Section 3.2) |
| 5 (Motion #5) | Plane at $350\text{ kph}$, $420\text{ m}$ altitude releasing a bomb | Worked Example 10 (Section 3.3) |
| 5 (REF #1-2) | Reverse effective force problems (elevator cable, inclined plane) | [[Kinetics, work-energy & momentum]] |

### Capote & Mandawe, *Complete Engineering Mathematics & Sciences* (Ch. 13, pp. 355 to 360)

| Book page (PDF p.) | Topic in source | Where it landed |
|---|---|---|
| 355 to 356 (PDF 189) | Rectilinear motion definitions and constant-acceleration formulas | Sections 1.1 to 1.3 |
| 357 to 358 (PDF 190) | Free falling body, vertical projection, circular motion | Sections 2.1, 2.2, 4.2 |
| 359 to 360 (PDF 191) | Projectile motion, trajectory equation, inclined plane, curvature | Sections 3.2, 3.3, 4.1 |

### Textbook spine (Hibbeler 14th ed. Ch. 12 & Meriam & Kraige 8th ed. Ch. 2)

| Textbook section | Topic | Where it landed |
|---|---|---|
| Hibbeler 12.1 to 12.2 / M&K 2/1 to 2/2 | Continuous rectilinear kinematics ($v = ds/dt$, $a = dv/dt$, $a\,ds = v\,dv$) | Section 1 |
| Hibbeler 12.3 / M&K 2/2 | Erratic rectilinear motion and graphical integration | Section 2.3 |
| Hibbeler 12.4 to 12.6 / M&K 2/3 | General curvilinear motion, rectangular components, projectiles | Section 3 |
| Hibbeler 12.7 / M&K 2/5 | Normal and tangential ($n$-$t$) coordinates and radius of curvature | Section 4 |
| Hibbeler 12.8 / M&K 2/6 | Polar and cylindrical ($r$-$\theta$-$z$) coordinates | Section 5 |
| Hibbeler 12.9 to 12.10 / M&K 2/8 to 2/9 | Dependent pulley-cord motion and translating relative motion | Section 6 |

### Figure Specifications (`Images/`)

| File | Section | Basis |
|---|---|---|
| `dyn-1-01-rectilinear-kinematics-calculus.webp` | Section 1 | Computed $s(t), v(t)$ curves for Example 2 + calculus chain diagram |
| `dyn-1-02-free-fall-and-erratic-graphs.webp` | Section 2 | Free-fall sign diagram (Example 5) + linked $a$-$t$, $v$-$t$, $s$-$t$ graphs (Example 7) |
| `dyn-1-03-projectile-motion-geometry.webp` | Section 3 | Level-ground complementary trajectories + inclined-plane path (Example 12) |
| `dyn-1-04-nt-coordinates-curvature.webp` | Section 4 | Parabolic path $y = 0.05x^2$ with osculating circle and $\mathbf{a}_t, \mathbf{a}_n, \mathbf{a}$ (Example 15) |
| `dyn-1-05-polar-cylindrical-coords.webp` | Section 5 | Rotating slotted-arm polar frame + 3D cylindrical helix triad (Example 17) |
| `dyn-1-06-pulley-and-relative-motion.webp` | Section 6 | Compound two-cord pulley constraint (Example 18) + river-crossing triangle (Example 19) |

[^aerc-pm]: The handout prints the rectilinear and free-fall equations with $\pm$ signs ("$a$ is $+$ if accelerating, $-$ if decelerating"; "$g$ is $+$ if a body is moving down, $-$ if moving up"). That shortcut works for single-direction segments, but it causes sign errors when a particle reverses direction mid-flight (such as an ascending-balloon drop). Keeping a single fixed coordinate axis with signed $v_0$ and $a$ handles every case without splitting the flight. *(AERC Day 23, pp. 2 to 3)*
[^balloon-g]: Using standard board gravity $g = 9.81\text{ m/s}^2$ gives $h = 131.58\text{ m}$ ($131.52\text{ m}$ with $g = 9.80665\text{ m/s}^2$). Some older Philippine board answer keys print $131.81\text{ m}$ due to intermediate rounding or $g = 9.82\text{ m/s}^2$; choose the closest option ($131.8\text{ m}$) when matching those keys.
[^aerc-range]: The handout labels $R = v_0^2 \sin 2\theta / g$ as "maximum range." Strictly, that expression gives the **horizontal range on level ground** for any launch angle $\theta$; it reaches its maximum value $R_{\max} = v_0^2 / g$ only when $\theta = 45^\circ$. *(AERC Day 23, p. 4)*
[^aerc-centripetal]: Under "Circular Motion, B. For varying speed," the handout lists $a = v^2 / r$ without subscripting it as normal acceleration $a_n$. When speed varies along a circle, $v^2 / r$ is only the **normal (centripetal) component** $a_n$; the total acceleration magnitude is $a = \sqrt{a_t^2 + a_n^2} = \sqrt{(r\alpha)^2 + (v^2/r)^2}$. *(AERC Day 23, p. 3)*
