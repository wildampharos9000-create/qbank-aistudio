---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Machine Design 1
topic: "Bolts, screws & power screws"
subtopic:
  - Power screw threads
  - Pitch, lead and lead angle
  - Torque to raise and lower a load
  - Self-locking and overhauling
  - Collar friction
  - Power and efficiency
concepts:
  - translation screw
  - square, Acme, buttress and ball screws
  - lead angle and friction angle
  - effective coefficient of friction
  - self-locking condition
  - thrust collar torque
  - screw efficiency
sources:
  - "Mallare, Lesson 06 Power Screws, slides 1-29"
status: unread
board-subject: MD
tags:
  - machine-design-1
  - reading-pack
semester: 4th Year - 1st Semester
---
# Power Screws

> [!abstract] Overview
> - **Section 1** defines a power screw, separates it from a fastener, and lists the thread forms used.
> - **Section 2** gives the geometry: mean diameter, lead, lead angle, linear speed.
> - **Section 3** derives the torque to raise and to lower a load on a square thread from the equilibrium of a block on an inclined plane.
> - **Section 4** extends the result to Acme, trapezoidal and V threads through the effective coefficient of friction.
> - **Section 5** states the self-locking condition.
> - **Section 6** adds the friction of the thrust collar.
> - **Section 7** covers power and efficiency.
> - **Section 8** works Examples 17.1 to 17.3.

**Sources.** Mallare, *Power Screws*, 29 slides, cited as *(Mallare L06, slide n)*. Example numbers are the deck's own.

**How to read this pack.** One formula carries the lesson: the tangential effort at the mean radius is $P = W\tan(\alpha + \phi)$ to raise and $W\tan(\phi - \alpha)$ to lower. Torque, collar friction, power and efficiency are built on it. Section 3 shows where it comes from; Section 8 shows the same five steps three times.

**Assumed background.** Thread terms from [[D5A.5 Screws and Fasteners]]; friction on an inclined plane from statics. The question-bank note is [[Bolts, screws & power screws]].

## 1. What a power screw is

> [!info] Power screw
> A **power screw**, also called a **translation screw**, converts **rotary motion into translatory (linear) motion** and transmits power in doing so.
>
> *(Mallare L06, slide 2)*

![[14.6-02-lead-screw-and-nut.png|360]]
*Lead screw with its bronze nuts: turning the screw moves the nut along it. Slide 2.*

| | **Fasteners** (bolts, screws) | **Power screws** (lead screws) |
|---|---|---|
| Purpose | Hold parts together | Transmit power and motion |
| Load | Static or nearly so | Moving, over continuous operation |
| Design concern | Clamping force, resistance to loosening | Efficiency, wear, load capacity |

*(Mallare L06, slide 3)*

**Applications:** screw jacks and car jacks; mechanical presses; the lead screw of a lathe or milling machine; gate valves; linear actuators in robotics and automation; height and tension adjusters. *(Mallare L06, slide 4)*

![[14.6-03-screw-press.png|300]]
*Hand screw press: the screw turned by the lever drives the platen down. Slide 4.*

### 1.1 Thread forms

| Thread | Character |
|---|---|
| **Square** | **Highest efficiency; no radial pressure on the nut.** Difficult to manufacture. Thread depth $h = 0.5p$ |
| **Acme** | **29° included angle.** Strong, easy to manufacture; the most common power thread |
| **Buttress** | High strength in **one direction**; suited to jacks |
| **Ball screw** | Recirculating balls between screw and nut. **Efficiency above 90 %**, very low friction, but **not self-locking** and expensive |

*(Mallare L06, slide 5)*

![[14.6-04-power-thread-forms.png|480]]
*Power thread forms: (a) square, depth 0.5p; (b) Acme, 29°; (c) buttress. Slide 5.*

> [!tip] Quick fact
> Acme thread: 29° included angle, the most common power thread. Metric trapezoidal: 30°.

## 2. Geometry and speed

| Quantity | Formula |
|---|---|
| **Mean (pitch) diameter** of a square thread | $d_m = d - \dfrac{p}{2}$ |
| **Lead** | $L = n\,p$, with $n$ the number of thread starts |
| **Lead (helix) angle** | $\tan\alpha = \dfrac{L}{\pi d_m}$ |
| **Linear velocity** of the nut | $V_L = \dfrac{L\,N}{60} = \dfrac{n\,p\,N}{60}$ per second, with $N$ in rpm |
| **Angular velocity** | $\omega = \dfrac{2\pi N}{60}$ rad/s |

*(Mallare L06, slide 6)*

![[14.6-06-single-double-four-start.png|380]]
*Single, double and four-start threads: the pitch is the same, the lead is 1, 2 and 4 pitches. Slide 6.*

- **Pitch** is the distance between adjacent thread crests.
- **Lead** is the axial advance in one full turn.
- **A multi-start thread** raises the linear speed without changing the pitch, because the lead is $n$ times the pitch.

The relation $d_m = d - p/2$ follows from the square thread's depth of $0.5p$: the mean diameter lies half a thread depth, $p/4$, inside the major diameter on each side.

> [!tip] Quick fact
> Use the lead, not the pitch, in $\tan\alpha$ for a multi-start thread. Screw speed is linear speed divided by lead.

## 3. Torque on a square thread

### 3.1 The unwrapped thread

**Unwrapping one turn of the thread at the mean diameter gives an inclined plane.** Its base is the circumference $\pi d_m$, its rise is the lead $L$, and its slope is the lead angle $\alpha$. The load on the screw is a block on that plane. *(Mallare L06, slide 7)*

![[14.6-07-development-of-a-screw.png|380]]
*One turn of the thread unwrapped: base πd, rise p (the lead), slope α. Slide 7.*

| Force | Direction |
|---|---|
| Load $W$ | Along the screw axis (vertical in the diagram) |
| Effort $P$ | Tangential (horizontal in the diagram), acting at the mean radius $d_m/2$ |
| Normal reaction $N$ | Perpendicular to the thread surface |
| Friction $\mu N$ | Along the thread surface, **opposing the motion** |

> [!tip] Quick fact
> Use the mean diameter for the lead angle and the torque. Square thread: $d_m = d - p/2$.

### 3.2 Raising the load

The block moves up the plane, so friction acts down the plane. *(Mallare L06, slides 8 and 9)*

![[14.6-08-forces-raising-load.png|420]]
*Raising the load: effort P, load W, normal reaction R_N and friction F acting down the plane. Slide 8.*

Horizontal: $P_r - N\sin\alpha - \mu N\cos\alpha = 0$

Vertical: $N\cos\alpha - \mu N\sin\alpha - W = 0$

From the second, $N = \dfrac{W}{\cos\alpha - \mu\sin\alpha}$. Substituting in the first and dividing through by $\cos\alpha$:

$$P_r = W\,\frac{\tan\alpha + \mu}{1 - \mu\tan\alpha}$$

With the **friction angle** defined by $\mu = \tan\phi$, the tangent addition formula gives

$$P_r = W\tan(\alpha + \phi)$$

and the torque, the effort times the mean radius, is

$$T_{raise} = \frac{W d_m}{2}\cdot\frac{\tan\alpha + \mu}{1 - \mu\tan\alpha} = \frac{W d_m}{2}\tan(\alpha + \phi)$$

### 3.3 Lowering the load

The block moves down the plane, so friction acts up the plane. The same two equations with the sign of the friction terms reversed give the effort needed to push the load down. *(Mallare L06, slides 10 and 11)*

![[14.6-09-forces-lowering-load.png|420]]
*Lowering the load: friction F now acts up the plane. Slide 10.*

$$P_l = W\,\frac{\mu - \tan\alpha}{1 + \mu\tan\alpha} = W\tan(\phi - \alpha)$$

$$T_{lower} = \frac{W d_m}{2}\cdot\frac{\mu - \tan\alpha}{1 + \mu\tan\alpha} = \frac{W d_m}{2}\tan(\phi - \alpha)$$

**The two results differ only in a sign.** Raising adds the friction angle to the lead angle; lowering subtracts the lead angle from the friction angle.

> [!tip] Quick fact
> Raising adds: $\tan(\alpha + \phi)$. Lowering subtracts: $\tan(\phi - \alpha)$.

## 4. Other thread profiles

On a thread with sloping flanks the normal reaction is tilted away from the axis by the **flank half-angle** $\beta$. For the same axial load the normal force, and therefore the friction, is larger by the factor $\sec\beta$. *(Mallare L06, slide 12)*

> [!info] Effective coefficient of friction
> $\mu' = \mu\sec\beta = \dfrac{\mu}{\cos\beta}$, and the effective friction angle is $\phi' = \arctan\mu'$.
>
> $\beta$ is half the included angle of the thread.
>
> *(Mallare L06, slide 12)*

![[14.6-10-flank-angle-normal-reaction.png|340]]
*On a sloping flank the normal reaction R_N is tilted by the half-angle β from the axis. Slide 12.*

**Every square-thread formula applies to any profile once $\mu$ is replaced by $\mu'$.** *(Mallare L06, slides 13 and 14)*

$$T_{raise} = \frac{W d_m}{2}\cdot\frac{\tan\alpha + \mu\sec\beta}{1 - \mu\sec\beta\tan\alpha} = \frac{W d_m}{2}\tan(\alpha + \phi')$$

$$T_{lower} = \frac{W d_m}{2}\cdot\frac{\mu\sec\beta - \tan\alpha}{1 + \mu\sec\beta\tan\alpha} = \frac{W d_m}{2}\tan(\phi' - \alpha)$$

| Thread profile | Included angle $2\beta$ | $\beta$ | Friction multiplier $\sec\beta$ |
|---|---|---|---|
| **Square** | 0° | 0° | 1.000 |
| **Acme** (inch) | 29° | 14.5° | 1.033 |
| **ISO metric trapezoidal** (DIN 103) | 30° | 15° | 1.035 |
| **American Standard or unified V** | 60° | 30° | 1.155 |

*(Mallare L06, slide 15)*

**This is why V threads are used for fasteners and square or Acme threads for power.** The V thread has 15.5 % more friction than a square thread of the same material, which helps a fastener stay tight and wastes power in a screw that has to move.

| Parameter | Square | Acme | Metric trapezoidal | V thread | Ball screw |
|---|---|---|---|---|---|
| Primary use | High-efficiency jacks | Inch lead screws | Metric power transmission | Fasteners | High-precision CNC |
| Relative friction | Lowest, $1.00\mu$ | $1.033\mu$ | $1.035\mu$ | High, $1.155\mu$ | About 0.01 |
| Manufacturing cost | High | Low | Low | Very low | Very high |
| Self-locking | Yes | Yes | Yes | Yes | **No** |
| Typical efficiency | 35 to 50 % | 30 to 45 % | 30 to 45 % | 15 to 25 % | 90 to 98 % |

*(Mallare L06, slide 19)*

> [!tip] Quick fact
> For Acme and V threads replace $\mu$ by $\mu' = \mu\sec\beta$, with $\beta$ half the included angle: 14.5° for Acme, not 29°.

## 5. Self-locking and overhauling

> [!info] Self-locking screw
> A screw is **self-locking** when the load cannot turn it backward by itself: an effort must be applied to lower the load.
>
> Condition: $\phi' \ge \alpha$, that is $\mu\sec\beta \ge \tan\alpha$. The lowering torque is then positive.
>
> *(Mallare L06, slide 14)*

> [!info] Overhauling screw
> A screw is **overhauling** when the load drives it backward unless it is held.
>
> Condition: $\phi' < \alpha$, that is $\mu\sec\beta < \tan\alpha$. The lowering torque is negative: a torque must be applied to hold the load back.
>
> *(Mallare L06, slide 14)*

On the inclined plane this is the familiar result that a block stays put when the angle of the plane is less than the angle of friction.

**Jacks must be self-locking**, so that the load stays up when the handle is released. Ball screws are not self-locking and need a brake.

![[14.6-11-car-scissor-jack.png|380]]
*Car scissor jack: the screw must hold the car up when the handle is let go. Slide 14.*

> [!tip] Quick fact
> Self-locking when $\mu' \ge \tan\alpha$; a negative lowering torque means overhauling. Jacks must be self-locking; ball screws are not and need a brake.

## 6. Thrust collar friction

The axial load has to be carried somewhere besides the threads: on a thrust collar, or on the face of the nut. That surface also rubs, and its friction torque adds to the thread torque. *(Mallare L06, slide 16)*

| Quantity | Formula |
|---|---|
| Mean collar diameter (uniform wear) | $D_c = \dfrac{D_o + D_i}{2}$ |
| Collar friction torque | $T_{collar} = \dfrac{\mu_c\,W\,D_c}{2} = \mu_c\,W\,R_c$ |
| Total torque to raise | $T_{total,r} = T_{raise} + T_{collar}$ |
| Total torque to lower | $T_{total,l} = T_{lower} + T_{collar}$ |

**The collar torque is added in both directions**, because collar friction opposes rotation whichever way the screw turns.

![[14.6-12-thrust-bearing-rotating-nut.png|300]]
*Rotating nut on a thrust bearing of mean diameter d_c: the friction there adds to the thread torque. Slide 16.*

The mean collar radius is $R_c = (D_o + D_i)/4$, the form used in Example 17.3.

> [!tip] Quick fact
> Collar torque is added in both directions. Collar radius is $R_c = (D_o + D_i)/4$, the mean radius, not the mean diameter.

## 7. Power and efficiency

| Quantity | Formula |
|---|---|
| **Output power** (useful linear work) | $P_{out} = W\,V_L = W\,\dfrac{L\,N}{60}$ watts |
| **Input power** (rotary) | $P_{in} = T_{total}\,\omega = T_{total}\,\dfrac{2\pi N}{60}$ watts |
| **Efficiency** | $\eta = \dfrac{P_{out}}{P_{in}} = \dfrac{W\,L}{2\pi\,T_{total}} = \dfrac{W d_m\tan\alpha}{2\,T_{total}}$ |

*(Mallare L06, slides 17 and 18)*

![[14.6-13-collar-and-nut-forces.png|320]]
*Screw with a collar of diameter d_c bearing on the frame, and the nut: the load passes through both. Slide 17.*

The numerator $W d_m\tan\alpha/2$ is the **ideal torque** $T_0$, the torque that would raise the load with no friction at all. So

$$\eta = \frac{T_0}{T_{total}} = \frac{\text{ideal torque}}{\text{actual torque}}$$

With no collar friction, a square thread has $\eta = \dfrac{\tan\alpha}{\tan(\alpha + \phi)}$.

![[14.6-01-screw-efficiency-versus-lead-angle.png|520]]
*Efficiency of a square thread against lead angle for four coefficients of friction, from $\eta = \tan\alpha/\tan(\alpha + \phi)$. The dot on each curve marks $\alpha = \phi$.*

**A self-locking screw always has an efficiency below 50 %.** At the limit of self-locking, $\alpha = \phi$, the efficiency is $\tan\phi/\tan 2\phi = \tfrac{1}{2}(1 - \tan^2\phi)$, which is less than one half; smaller lead angles give less. The friction that keeps the load from running back necessarily consumes more than half the input work. *(Mallare L06, slide 18)*

Efficiency rises with lead angle up to a maximum near $\alpha = 45^\circ - \phi/2$, where $\eta_{max} = \dfrac{1 - \sin\phi}{1 + \sin\phi}$. Practical power screws have lead angles of a few degrees, far to the left of that maximum, which is why multi-start threads are used when efficiency matters more than self-locking.

> [!tip] Quick fact
> A self-locking screw always has an efficiency below 50 %.
> Efficiency includes collar friction when there is a collar. Power is torque in N·m times $\omega$ in rad/s.

## 8. Worked examples

**Procedure** (the same in all three):

1. Mean diameter $d_m$ and $\tan\alpha = L/(\pi d_m)$.
2. Tangential effort $P = W\,\dfrac{\tan\alpha + \mu}{1 - \mu\tan\alpha}$.
3. Thread torque $T = P\,d_m/2$.
4. Collar torque $\mu_c W R_c$, if there is a collar; total torque.
5. Whatever is asked: lever or wheel size, power $T\omega$, efficiency $T_0/T_{total}$.

![[14.6-05-screw-jack-and-thrust-collar.png|480]]
*Screw jack: load W on the head, effort at the end of the lever, square-threaded rod turning in the nut; (b) thrust collar, diameters R1 and R2. Slide 5.*

> [!example] Worked Example 1. Screw jack with hand wheel and thrust collar (Example 17.1)
> A vertical screw with single-start square threads of 50 mm mean diameter and 12.5 mm pitch is raised against a load of 10 kN by a hand wheel whose boss is threaded to act as a nut. The axial load is taken by a thrust collar of 60 mm mean diameter supporting the wheel boss. The coefficient of friction is 0.15 for the screw and 0.18 for the collar. The tangential force applied by each hand to the wheel is 100 N. Find a suitable diameter for the hand wheel. *(Mallare L06, slides 20 to 22)*
>
> **Lead angle** (single start, so lead = pitch)
>
> $\tan\alpha = \dfrac{p}{\pi d} = \dfrac{12.5}{\pi(50)} = 0.0796$, so $\alpha = 4.55^\circ$
>
> **Tangential effort at the threads**
>
> $P = W\,\dfrac{\tan\alpha + \mu}{1 - \mu\tan\alpha}$
>
> $P = 10\,000\ \dfrac{0.0796 + 0.15}{1 - (0.15)(0.0796)} = 2323.5\ \text{N}$
>
> **Thread torque**
>
> $T_{thread} = P\,\dfrac{d}{2} = (2323.5\ \text{N})(0.025\ \text{m}) = 58.09\ \text{N·m}$
>
> **Collar torque**, $R_c = 30\ \text{mm}$
>
> $T_{collar} = \mu_c\,W\,R_c = (0.18)(10\,000\ \text{N})(0.03\ \text{m}) = 54.00\ \text{N·m}$
>
> **Total torque**
>
> $T_{total} = 58.09 + 54.00 = 112.09\ \text{N·m}$
>
> **Hand wheel diameter.** Two hands on opposite sides of the rim form a couple, $T = F_{hand}\,D_{wheel}$.
>
> $100\ \text{N} \times D_{wheel} = 112.09\ \text{N·m}$
>
> $D_{wheel} = 1.121\ \text{m}$
>
> > [!success] Answer
> > $D_{wheel} = 1.121\ \text{m}$ (1121 mm)

The collar accounts for almost half the torque. The screw is self-locking, since $\mu = 0.15 > \tan\alpha = 0.0796$. Its overall efficiency is $WL/(2\pi T_{total}) = (10\,000)(0.0125)/[2\pi(112.09)] = 17.7\ \%$.

> [!example] Worked Example 2. Motor-driven horizontal screw (Example 17.2)
> An electric-motor-driven power screw moves a nut in a horizontal plane against a force of 75 kN at a speed of 300 mm/min. The screw has a single square thread of 6 mm pitch on a major diameter of 40 mm. The coefficient of friction at the threads is 0.1. Estimate the power of the motor. *(Mallare L06, slides 23 to 25)*
>
> **Mean diameter**
>
> $d_m = d_o - \dfrac{p}{2} = 40 - \dfrac{6}{2} = 37\ \text{mm}$
>
> **Lead angle**
>
> $\tan\alpha = \dfrac{p}{\pi d_m} = \dfrac{6}{\pi(37)} = 0.0516$
>
> **Tangential effort**
>
> $P = 75\,000\ \dfrac{0.0516 + 0.1}{1 - (0.1)(0.0516)} = 11\,430\ \text{N}$
>
> **Torque**
>
> $T = P\,\dfrac{d_m}{2} = (11\,430\ \text{N})\left(\dfrac{0.037\ \text{m}}{2}\right) = 211.46\ \text{N·m}$
>
> **Screw speed**
>
> $N = \dfrac{\text{linear speed}}{\text{lead}} = \dfrac{300\ \text{mm/min}}{6\ \text{mm}} = 50\ \text{rpm}$
>
> $\omega = \dfrac{2\pi(50)}{60} = 5.236\ \text{rad/s}$
>
> **Power**
>
> $P_{motor} = T\,\omega = (211.46\ \text{N·m})(5.236\ \text{rad/s}) = 1107\ \text{W}$
>
> > [!success] Answer
> > $P_{motor} = 1.11\ \text{kW}$

The useful output is $W V_L = (75\,000\ \text{N})(0.005\ \text{m/s}) = 375\ \text{W}$, so the screw's efficiency is $375/1107 = 33.9\ \%$. The load is horizontal, but the analysis is unchanged: $W$ is whatever axial force the nut works against.

> [!example] Worked Example 3. Broaching machine operating nut (Example 17.3)
> The cutter of a broaching machine is pulled by a square-threaded screw of 55 mm external diameter and 10 mm pitch. The operating nut takes the axial load of 400 N on a flat surface of 60 mm internal and 90 mm external diameter. The coefficient of friction is 0.15 for all contact surfaces on the nut. Find the power required to rotate the operating nut when the cutting speed is 6 m/min, and the efficiency of the screw. *(Mallare L06, slides 26 to 28)*
>
> **Mean diameter and lead angle**
>
> $d_m = d_o - \dfrac{p}{2} = 55 - \dfrac{10}{2} = 50\ \text{mm}$
>
> $\tan\alpha = \dfrac{p}{\pi d_m} = \dfrac{10}{\pi(50)} = 0.0637$
>
> **Thread torque**
>
> $P = 400\ \dfrac{0.0637 + 0.15}{1 - (0.15)(0.0637)} = 86.29\ \text{N}$
>
> $T_{thread} = P\,\dfrac{d_m}{2} = (86.29)(0.025) = 2.157\ \text{N·m}$
>
> **Collar torque** on the face of the nut (uniform wear)
>
> $R_c = \dfrac{D_i + D_o}{4} = \dfrac{60 + 90}{4} = 37.5\ \text{mm}$
>
> $T_{collar} = \mu_c\,W\,R_c = (0.15)(400)(0.0375) = 2.250\ \text{N·m}$
>
> **Total torque**
>
> $T_{total} = 2.157 + 2.250 = 4.407\ \text{N·m}$
>
> **Speed and power**
>
> $N = \dfrac{V_L}{p} = \dfrac{6000\ \text{mm/min}}{10\ \text{mm}} = 600\ \text{rpm}$
>
> $\omega = \dfrac{2\pi(600)}{60} = 62.83\ \text{rad/s}$
>
> $P_{input} = T_{total}\,\omega = (4.407)(62.83) = 276.9\ \text{W}$
>
> **Efficiency**
>
> $T_0 = W\,\dfrac{d_m}{2}\tan\alpha = (400)(0.025)(0.0637) = 0.637\ \text{N·m}$
>
> $\eta = \dfrac{T_0}{T_{total}} = \dfrac{0.637}{4.407} = 0.1444$
>
> > [!success] Answer
> > $P_{input} = 0.277\ \text{kW}$; $\eta = 14.44\ \%$

Check by power: output $= W V_L = (400\ \text{N})(0.1\ \text{m/s}) = 40\ \text{W}$; $40/276.9 = 14.44\ \%$.

> [!tip] Quick fact
> Two hands on a wheel make a couple: torque = one force × the wheel diameter. One hand on a lever: force × length.

## 9. Self-checks

> [!question]- 1. For the screw of Worked Example 1, find the torque at the threads needed to lower the load, ignoring the collar.
> > [!success]- Answer
> > $T_{lower} = \dfrac{W d_m}{2}\cdot\dfrac{\mu - \tan\alpha}{1 + \mu\tan\alpha} = (10\,000)(0.025)\dfrac{0.15 - 0.0796}{1 + (0.15)(0.0796)} = 17.4\ \text{N·m}$. It is positive, so the screw is self-locking and must be turned to bring the load down.

> [!question]- 2. A square-threaded screw has a mean diameter of 40 mm and a lead of 16 mm, with $\mu = 0.10$. Is it self-locking?
> > [!success]- Answer
> > $\tan\alpha = 16/(\pi \times 40) = 0.127$, which is greater than $\mu = 0.10$. The lead angle exceeds the friction angle, so the screw overhauls: the load will run it back.

> [!question]- 3. An Acme screw (29°) has a mean diameter of 30 mm, a lead of 6 mm and $\mu = 0.12$. Find the torque to raise 20 kN, with no collar, and the efficiency.
> > [!success]- Answer
> > $\tan\alpha = 6/(\pi \times 30) = 0.0637$. $\mu' = 0.12 \times 1.033 = 0.1239$. $T = (20\,000)(0.015)\dfrac{0.0637 + 0.1239}{1 - (0.1239)(0.0637)} = 56.7\ \text{N·m}$. $\eta = \dfrac{\tan\alpha}{\tan(\alpha + \phi')} = 0.0637 \times \dfrac{1 - 0.00789}{0.1876} = 33.7\ \%$.

> [!question]- 4. Why does collar friction add to the torque both when raising and when lowering?
> > [!success]- Answer
> > Friction at the collar opposes relative rotation in whichever direction it occurs. It does not depend on which way the load moves along the axis.

> [!question]- 5. A screw has a pitch of 5 mm and three starts and turns at 120 rpm. Find the speed of the nut.
> > [!success]- Answer
> > Lead $= 3 \times 5 = 15\ \text{mm}$. $V_L = (15)(120)/60 = 30\ \text{mm/s}$ (1.8 m/min).

> [!question]- 6. Why can a self-locking screw never be more than 50 % efficient?
> > [!success]- Answer
> > Self-locking requires $\phi \ge \alpha$. At $\alpha = \phi$, $\eta = \tan\phi/\tan 2\phi = \tfrac{1}{2}(1 - \tan^2\phi) < 0.5$, and efficiency falls further as $\alpha$ becomes smaller than $\phi$.

> [!question]- 7. Rank square, Acme and V threads by the torque needed to raise the same load with the same $\mu$, $d_m$ and lead.
> > [!success]- Answer
> > Square least, Acme slightly more ($1.033\mu$), V most ($1.155\mu$). The effective friction rises with the flank angle.

> [!question]- 8. In Worked Example 2 the thread is changed to a double start with the same pitch, and the nut speed is kept at 300 mm/min. What happens to the screw speed?
> > [!success]- Answer
> > The lead becomes 12 mm, so $N = 300/12 = 25\ \text{rpm}$, half as fast. The lead angle doubles, so the torque rises and the efficiency improves.

## Appendix A. Formula sheet

| Quantity | Formula |
|---|---|
| Mean diameter, square thread | $d_m = d - p/2$ |
| Lead | $L = n\,p$ |
| Lead angle | $\tan\alpha = L/(\pi d_m)$ |
| Friction angle | $\tan\phi = \mu$ |
| Effective friction | $\mu' = \mu\sec\beta$ |
| Effort to raise | $P = W\,\dfrac{\tan\alpha + \mu'}{1 - \mu'\tan\alpha} = W\tan(\alpha + \phi')$ |
| Effort to lower | $P = W\,\dfrac{\mu' - \tan\alpha}{1 + \mu'\tan\alpha} = W\tan(\phi' - \alpha)$ |
| Thread torque | $T = P\,d_m/2$ |
| Collar torque | $T_c = \mu_c W R_c$, $R_c = (D_o + D_i)/4$ |
| Total torque | $T_{total} = T_{thread} + T_{collar}$ |
| Self-locking | $\mu' \ge \tan\alpha$ |
| Nut speed | $V_L = L\,N/60$ |
| Screw speed | $N = V_L/L$ |
| Power | $P_{in} = T_{total}\,(2\pi N/60)$; $P_{out} = W V_L$ |
| Efficiency | $\eta = \dfrac{WL}{2\pi T_{total}} = \dfrac{T_0}{T_{total}}$, $T_0 = \dfrac{W d_m}{2}\tan\alpha$ |
| Efficiency, square thread, no collar | $\eta = \tan\alpha/\tan(\alpha + \phi)$ |

| Thread | $\beta$ | $\sec\beta$ |
|---|---|---|
| Square | 0° | 1.000 |
| Acme | 14.5° | 1.033 |
| Metric trapezoidal | 15° | 1.035 |
| V | 30° | 1.155 |

## Appendix B. Board traps

1. **Use the mean diameter**, not the major diameter, for the lead angle and the torque. For a square thread $d_m = d - p/2$.
2. **Lead, not pitch, in $\tan\alpha$** for a multi-start thread.
3. **Raising adds: $\tan(\alpha + \phi)$. Lowering subtracts: $\tan(\phi - \alpha)$.**
4. **Collar torque is added in both directions.**
5. **Collar radius is $(D_o + D_i)/4$**, the mean radius, not the mean diameter.
6. **For Acme and V threads multiply $\mu$ by $\sec\beta$**, with $\beta$ half the included angle: 14.5° for Acme, not 29°.
7. **Self-locking when $\mu' \ge \tan\alpha$.** A negative lowering torque means overhauling.
8. **Efficiency includes collar friction** when there is a collar; $\tan\alpha/\tan(\alpha + \phi)$ is for the threads alone.
9. **Two hands on a wheel make a couple:** torque = one force × the diameter. One hand on a lever: force × length.
10. **Screw speed is linear speed divided by lead.**
11. **Power is torque in N·m times $\omega$ in rad/s.**
12. **A self-locking screw is less than 50 % efficient.**
13. **Ball screws are efficient and not self-locking.**
14. **Acme is 29°; metric trapezoidal is 30°.**
15. **The axial force can be horizontal.** $W$ is the force along the screw axis, whatever its direction.

## Appendix C. Source index

**Mallare, Lesson 06 Power Screws**

| Slide | Content | Section |
|---|---|---|
| 1 | Title | not used (title) |
| 2 | Definition | 1 |
| 3 | Difference from fasteners | 1 |
| 4 | Applications | 1 |
| 5 | Thread forms | 1.1 |
| 6 | Pitch, lead, lead angle, speed | 2 |
| 7 | Unwrapped thread and forces | 3.1 |
| 8 to 9 | Torque to raise | 3.2 |
| 10 to 11 | Torque to lower | 3.3 |
| 12 | Effective friction | 4 |
| 13 | Raising torque for each profile | 4 |
| 14 | Lowering torque; self-locking | 4, 5 |
| 15 | Comparison of profiles | 4 |
| 16 | Thrust collar friction and total torque | 6 |
| 17 | Power | 7 |
| 18 | Efficiency | 7 |
| 19 | Decision matrix | 4 |
| 20 to 22 | Example 17.1 | Worked Example 1 |
| 23 to 25 | Example 17.2 | Worked Example 2 |
| 26 to 28 | Example 17.3 | Worked Example 3 |
| 29 | End slide | not used (title) |
