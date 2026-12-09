---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Machine Design 2
topic: "Levers, crankshafts & engine parts"
subtopic:
  - Levers, crankshafts & engine parts
concepts:
  - lever, fulcrum, mechanical advantage, leverage
  - first, second and third type of levers
  - reaction at the fulcrum
  - lever arm sections and boss check
  - fulcrum pin by bearing pressure, shear and bending
  - hand, foot and cranked levers
  - lever safety valve
  - bell crank lever
  - rocker arm for exhaust valve
sources:
  - "Khurmi, R. S., and Gupta, J. K., A Textbook of Machine Design (14th multicolour ed., Eurasia Publishing House), Ch. 15 Levers, pp. 558-599."
status: unread
board-subject: MD
tags:
  - machine-design-2
  - reading-pack
  - levers
semester: 4th Year - 2nd Semester
needs:
  - "[[Bending]]"
  - "[[Introduction to Machine Design]]"
  - "[[Shaft Design]]"
  - "[[Keys and Couplings]]"
  - "[[Cotter and Knuckle Joints]]"
---

# Levers

A lever is a rigid bar, straight or curved, that pivots on a fixed fulcrum so a small effort applied through a large stroke can overcome a heavy load through a short stroke (or the reverse, trading force for speed). Designing any lever follows one linked chain: equilibrium gives the effort and fulcrum reaction, bearing pressure sizes the pivot pins, the pin size sets the boss diameter, and bending at the boss edge sizes the arm cross-section.

> [!abstract] Overview
> - **Section 1** defines the lever, mechanical advantage, and leverage.
> - **Section 2** compares the three types of levers and shows how to find the fulcrum reaction for parallel and angled arms.
> - **Section 3** sets out the general design sequence for pins, bosses, and tapered arms (Examples 15.1, 15.2).
> - **Section 4** covers hand levers, foot levers, and cranked levers mounted on rotating shafts (Examples 15.3, 15.4).
> - **Section 5** designs the second-type lever of a boiler lever safety valve (Example 15.5).
> - **Section 6** designs a right-angled bell crank lever and its forked pin (Example 15.6).
> - **Section 7** designs an overhead-valve exhaust rocker arm with an I-section beam and tappet screw (Example 15.8).
> - **Section 8** provides folded self-checks, followed by the 3-minute board solving guide and Appendices A to C.

> [!info] Assumed background
> Before working through this pack, be comfortable with bending stress and section modulus from [[Bending]], allowable stresses and factors of safety from [[Introduction to Machine Design]], equivalent twisting and bending moments from [[Shaft Design]], sunk keys from [[Keys and Couplings]], and forked pin bearing, shear, and bending from [[Cotter and Knuckle Joints]]. This pack also feeds directly into [[Internal Combustion Engine Parts]] through exhaust valve rocker arm design.

**Sources.** Khurmi and Gupta, *A Textbook of Machine Design* (14th multicolour ed.), Chapter 15, cited as *(Khurmi Ch. 15, p. n)* with the book's printed page numbers. Example numbers match the textbook.

## 1. Lever, mechanical advantage, and leverage

When a force $P$ pushes on one end of a rigid bar pivoted at a fulcrum $F$, the bar transmits turning moment across the pivot to lift or resist a load $W$ at the other end. Neglecting pin friction, the bar stays in equilibrium only when the moments about $F$ balance to zero, so the perpendicular arm lengths fix the exact trade-off between force and displacement.

> [!info] Lever
> A **lever** is a **rigid rod or bar capable of turning about a fixed point called the fulcrum**. It is used to lift a load by applying a small effort, or simply to apply a force in a desired direction. *(Khurmi Ch. 15, p. 558)*

Taking moments about the fulcrum $F$ for load $W$ at perpendicular distance $l_1$ (load arm) and effort $P$ at perpendicular distance $l_2$ (effort arm) gives *(Khurmi Ch. 15, p. 559)*:

$$W \cdot l_1 = P \cdot l_2 \qquad \text{M.A.} = \frac{W}{P} = \frac{l_2}{l_1}$$

where:
- $W$ = load lifted or resisted ($\text{N}$)
- $P$ = effort applied ($\text{N}$)
- $l_1$ = load arm, perpendicular distance from $F$ to the line of action of $W$ ($\text{mm}$)
- $l_2$ = effort arm, perpendicular distance from $F$ to the line of action of $P$ ($\text{mm}$)

![[15.4-00-straight-lever.webp|300]]
*Fig. 15.1. Straight lever: load $W$ on load arm $l_1$, effort $P$ on effort arm $l_2$, pivoting on fulcrum $F$. (Khurmi Ch. 15, p. 559)*

> [!info] Mechanical advantage and leverage
> **Mechanical advantage (M.A.)** is the **ratio of the load lifted to the effort applied**, $W / P$.
>
> **Leverage** is the **ratio of the effort arm to the load arm**, $l_2 / l_1$. When pin friction is neglected, mechanical advantage equals leverage. For a **compound lever** (several levers pinned in series), the total leverage is the **product** of the individual leverages. *(Khurmi Ch. 15, p. 559)*

> [!tip] Quick fact
> Leverage is always effort arm divided by load arm ($l_2 / l_1$). When $l_2 > l_1$, the lever multiplies force ($\text{M.A.} > 1$). When $l_2 < l_1$, the lever multiplies stroke and speed ($\text{M.A.} < 1$).

## 2. Types of levers and the fulcrum reaction

Swapping the positions of the fulcrum $F$, load $W$, and effort $P$ along the bar changes two things at once: whether the lever multiplies force or stroke, and whether the fulcrum pin carries the sum or the difference of $W$ and $P$. Identifying the class first prevents sign errors on the fulcrum reaction, which governs the fulcrum pin size.

![[15.4-01-types-of-levers.webp|520]]
*Fig. 15.2. The three types of levers showing the relative positions of fulcrum $F$, load $W$, and effort $P$. (Khurmi Ch. 15, p. 559)*

| Type | Arrangement | Mechanical advantage | Fulcrum reaction $R_F$ (parallel forces) | Machine examples *(Khurmi Ch. 15, p. 559)* |
| --- | --- | --- | --- | --- |
| First | **Fulcrum between** load and effort | Usually $> 1$ (can be $= 1$ or $< 1$) | $R_F = W + P$ | Rocker arms of IC engines, bell crank levers in railway signalling[^objq3], hand-pump handle, beam balance, foot lever |
| Second | **Load between** fulcrum and effort | Always $> 1$ | $R_F = W - P$ | Lever of a lever-loaded safety valve, nutcracker, wheelbarrow |
| Third | **Effort between** fulcrum and load | Always $< 1$ | $R_F = P - W$ | Tongs, sewing-machine treadle (rarely used in heavy machinery because $\text{M.A.} < 1$) |

### Fulcrum reaction for inclined forces and angled arms

Many machine levers (bell cranks, exhaust rocker arms, governor arms) have two arms meeting at an included angle $\theta$ instead of lying in a straight line. Moment equilibrium still uses the perpendicular arm lengths ($W \cdot l_1 = P \cdot l_2$), while the fulcrum reaction $R_F$ balances the vector sum of $W$ and $P$ *(Khurmi Ch. 15, pp. 560-561)*:

- **Parallel forces in the same direction (first type):** $R_F = W + P$.
- **Parallel forces in opposite directions:** $R_F = W - P$ (second type) or $R_F = P - W$ (third type).
- **Inclined forces at any angle:** find $R_F$ by the parallelogram law; its line of action passes through the fulcrum $F$ and the intersection point of the lines of action of $W$ and $P$.
- **Forces perpendicular to arms meeting at angle $\theta$ (first-type angled lever):**
  $$R_F = \sqrt{W^2 + P^2 - 2 W P \cos\theta}$$
- **Right-angled arms ($\theta = 90^\circ$, bell crank lever):**
  $$R_F = \sqrt{W^2 + P^2}$$

![[15.4-02-inclined-forces.webp|480]]
*Fig. 15.3. Fulcrum reaction for (a) inclined forces, (b) forces perpendicular to arms meeting at angle $\theta$, and (c) right-angled arms. (Khurmi Ch. 15, p. 561)*

> [!tip] Quick fact
> To verify the minus sign in $R_F = \sqrt{W^2 + P^2 - 2WP\cos\theta}$, substitute $\theta = 180^\circ$ (a straight first-type lever). Because $\cos 180^\circ = -1$, the expression reduces to $\sqrt{W^2 + P^2 + 2WP} = W + P$.

## 3. General design of pins, bosses, and lever arm

A lever fails in one of three places: a pivot pin wears out or shears, the boss splits around the pin hole, or the arm yields in bending next to the boss. Designing in that exact sequence (statics, then pins, then bosses, then arm) avoids guesswork because the boss diameter determines where the arm's critical bending section begins *(Khurmi Ch. 15, pp. 559-562)*.

### Manufacturing, materials, and bushes

Levers are usually **drop-forged** from mild steel or carbon steel because forging aligns the metal grain along the arm and around the eyes, improving fatigue strength. Complex or lightly stressed levers are sometimes cast in cast iron or cast steel. Because a pivot pin oscillates under heavy load with poor lubrication, a replaceable **gunmetal or phosphor-bronze bush** ($2$ to $3\text{ mm}$ wall thickness) is pressed into the eye so the cheap bush absorbs wear instead of the forged lever.

### Step-by-step design sequence

1. **Find effort $P$ and fulcrum reaction $R_F$** from equilibrium about $F$.
2. **Size the pins from bearing pressure first:**
   $$R = d \cdot l \cdot p_b$$
   Use pin length $l = 1.25\,d$ (or $1.0\,d$ to $1.25\,d$ where space is tight). Typical allowable bearing pressure $p_b$ for steel pins in bronze bushes is $7$ to $12\text{ MPa}$ (up to $25\text{ MPa}$ for intermittent or low-speed valve joints).
3. **Check each pin in shear (and bending if forked):**
   - Double shear (forked end, the usual arrangement): $\tau = \dfrac{R}{2 \cdot \frac{\pi}{4} d^2}$.
   - Single shear (overhung pin): $\tau = \dfrac{R}{\frac{\pi}{4} d^2}$.
   - Bending in a forked end (eye width $l_1$, each fork cheek $t_1 = l_1 / 2$): $M = \dfrac{5}{24} R l_1$, checked against $\sigma_b = \dfrac{32 M}{\pi d^3}$.
   - Load and effort pins are often made the same diameter as the fulcrum pin when their loads are comparable, cutting down spare part sizes.
4. **Proportion the boss and check bending through the fulcrum hole:**
   - Boss outer diameter $D = 2d$; boss length equals pin length $l$.
   - Bored hole diameter $d_h = d + 2\,t_{\text{bush}}$.
   - Section modulus of the boss at the hole centerline:
     $$Z_{\text{boss}} = \frac{l \left(D^3 - d_h^3\right)}{12 (D/2)}$$
5. **Size the lever arm cross-section** at the point of maximum bending moment (next to the fulcrum boss):
   - **Rectangular section** (standard for forged arms): depth $h$ (or $b$) $= 2t$ to $5t$,
     $$Z = \frac{t h^2}{6}$$
   - **Elliptical section** (cast levers and smooth handles): major axis $a = 2b$ to $2.5b$,
     $$Z = \frac{\pi b a^2}{32}$$
   - **I-section** (high-speed or heavy-bending arms like exhaust rocker arms): removes low-stress metal near the neutral axis to cut weight and inertia while keeping $Z$ large.
   - **Taper the arm** toward the load and effort ends (commonly tapering depth to $h/2$ at the tip) because bending moment drops linearly to zero at the load pin.

![[15.4-03-lever-arm-sections.webp|480]]
*Fig. 15.4. Two-armed lever showing maximum bending section X-X next to the boss, alongside rectangular, elliptical, and I-section arm profiles. (Khurmi Ch. 15, p. 561)*

> [!tip] Quick fact
> Levers are usually forged, and the arm tapers from the boss toward the ends because bending moment falls linearly to zero at the load point. Pin bearing pressure almost always governs over double shear. *(Khurmi Ch. 15, p. 562)*

> [!example] Worked Example 1. Valve handle and taper pin (Khurmi Example 15.1, pp. 562-563)
> A handle turns a valve spindle $50\text{ mm}$ in diameter. The handle extends $450\text{ mm}$ on each side of the spindle, and an effort of $400\text{ N}$ acts at each end to form a couple. The handle is fastened to the spindle by a round taper pin passing through both. Take allowable tensile stress $\sigma_t = 100\text{ MPa}$ and allowable shear stress $\tau = 55\text{ MPa}$. Find the taper pin diameter and the handle diameter (taking the single-hand effort at $100\text{ mm}$ from the grip end for handle torsion).
>
> **1. Torque transmitted to the spindle**
>
> $$T = 2 \times 400\text{ N} \times 450\text{ mm} = 360\,000\text{ N}\cdot\text{mm}$$
>
> **2. Taper pin diameter (double shear at the spindle surface, $r = 50 / 2 = 25\text{ mm}$)**
>
> $$T = 2 \times \frac{\pi}{4} d_1^2 \times \tau \times \frac{d_s}{2}$$
>
> $$360\,000\text{ N}\cdot\text{mm} = 2 \times \frac{\pi}{4} d_1^2 \times 55\text{ MPa} \times 25\text{ mm} = 2160\,d_1^2$$
>
> $$d_1 = \sqrt{\frac{360\,000}{2160}} = 12.91\text{ mm} \rightarrow \text{use } 13\text{ mm}$$
>
> **3. Handle diameter under combined bending and torsion**
>
> $$M = 400\text{ N} \times 450\text{ mm} = 180\,000\text{ N}\cdot\text{mm}$$
>
> $$T_h = 400\text{ N} \times 100\text{ mm} = 40\,000\text{ N}\cdot\text{mm}$$
>
> Equivalent twisting moment (maximum shear stress theory, [[Shaft Design]]):
>
> $$T_e = \sqrt{M^2 + T_h^2} = \sqrt{(180\,000)^2 + (40\,000)^2} = 184\,391\text{ N}\cdot\text{mm}$$
>
> $$D = \left(\frac{16 T_e}{\pi \tau}\right)^{1/3} = \left(\frac{16 \times 184\,391}{\pi \times 55}\right)^{1/3} = 25.75\text{ mm}$$
>
> Equivalent bending moment (maximum normal stress theory):
>
> $$M_e = \frac{1}{2}\left(M + T_e\right) = \frac{1}{2}\left(180\,000 + 184\,391\right) = 182\,196\text{ N}\cdot\text{mm}$$
>
> $$D = \left(\frac{32 M_e}{\pi \sigma_t}\right)^{1/3} = \left(\frac{32 \times 182\,196}{\pi \times 100}\right)^{1/3} = 26.48\text{ mm} \approx 26.5\text{ mm}$$
>
> > [!success] Answer
> > Taper pin diameter = **$13\text{ mm}$**; handle diameter = **$26.5\text{ mm}$** (governing value from equivalent bending moment).

> [!example] Worked Example 2. Vertical lever PQR: reactions, pin shear, and bearing (Khurmi Example 15.2, pp. 563-565)
> A vertical lever PQR, $15\text{ mm}$ thick, is pivoted at R and restrained by a horizontal $12\text{ mm}$ diameter tie rod pinned in a fork at Q. A horizontal force of $900\text{ N}$ acts at P, $950\text{ mm}$ above R, while Q is $150\text{ mm}$ above R. All pins are $12\text{ mm}$ in diameter (pin at P is in single shear; pins at Q and R are in double shear). Find the reactions at Q and R, the tensile stress in the tie rod, the shear stress in each pin, and the bearing stress on the lever at Q.
>
> **1. Reactions at Q and R**
>
> Taking moments about fulcrum R:
>
> $$R_Q \times 150\text{ mm} = 900\text{ N} \times 950\text{ mm} \implies R_Q = \frac{855\,000}{150} = 5700\text{ N}$$
>
> Horizontal force balance:
>
> $$R_R = R_Q - 900\text{ N} = 5700\text{ N} - 900\text{ N} = 4800\text{ N}$$
>
> **2. Tensile stress in the 12 mm tie rod**
>
> $$A = \frac{\pi}{4}(12\text{ mm})^2 = 113.1\text{ mm}^2$$
>
> $$\sigma_t = \frac{R_Q}{A} = \frac{5700\text{ N}}{113.1\text{ mm}^2} = 50.4\text{ MPa}$$
>
> **3. Shear stress in pins P, Q, and R**
>
> Pin P (single shear):
>
> $$\tau_P = \frac{900\text{ N}}{113.1\text{ mm}^2} = 7.96\text{ MPa}$$
>
> Pin Q (double shear):
>
> $$\tau_Q = \frac{5700\text{ N}}{2 \times 113.1\text{ mm}^2} = 25.2\text{ MPa}$$
>
> Pin R (double shear):
>
> $$\tau_R = \frac{4800\text{ N}}{2 \times 113.1\text{ mm}^2} = 21.2\text{ MPa}$$
>
> **4. Bearing stress on the 15 mm thick lever at Q**
>
> $$p_b = \frac{R_Q}{t \cdot d} = \frac{5700\text{ N}}{15\text{ mm} \times 12\text{ mm}} = 31.7\text{ MPa}$$
>
> > [!success] Answer
> > $R_Q = 5700\text{ N}$, $R_R = 4800\text{ N}$; tie rod $\sigma_t = 50.4\text{ MPa}$; pin shear $\tau_P = 7.96\text{ MPa}$, $\tau_Q = 25.2\text{ MPa}$, $\tau_R = 21.2\text{ MPa}$; bearing at Q $= 31.7\text{ MPa}$.

## 4. Hand levers, foot levers, and cranked levers

When a lever is keyed to a rotating shaft instead of pivoting on a stationary pin, pushing the handle twists the shaft with torque $T = P L$ and simultaneously bends the shaft at the nearest bearing with moment $M = P l$. Hand levers, foot levers, and cranked winch handles all share this shaft-boss-key-arm load path, differing only in human input force and whether the handle itself is offset out of the plane of the arm.

### Hand levers and foot levers

For an effort $P$ applied at effective radius $L$ from the shaft center *(Khurmi Ch. 15, pp. 565-568)*:

1. **Shaft diameter at the boss (pure torsion):**
   $$T = P L = \frac{\pi}{16} d^3 \tau$$
2. **Boss proportions and tearing check:**
   - Outer diameter $d_2 = 1.6\,d$, radial thickness $t_2 = 0.3\,d$, length $l_2 = d$ to $1.25\,d$.
   - Check boss length against tearing due to torque $P L$:
     $$l_2 = \frac{2 P L}{t_2 \sigma_t (d + t_2)}$$
3. **Shaft diameter at the bearing center** (overhang $l \approx 2\,l_2$ from boss center to bearing center):
   - Bending moment $M = P l$, torque $T = P L$, so equivalent twisting moment:
     $$T_e = \sqrt{M^2 + T^2} = P\sqrt{l^2 + L^2} = \frac{\pi}{16} d_1^3 \tau$$
4. **Sunk key** sized from [[Keys and Couplings]] for torque $T = P L$ (usually matching boss length $l_2$).
5. **Lever arm** checked in bending near the boss edge at distance $x$ from the shaft center:
   $$M = P(L - x), \qquad Z = \frac{t B^2}{6}$$
   Use $B = 3t$ to $5t$ at the boss, tapering to $B/2$ at the handle or foot plate. A **foot lever** uses the same equations, adding a ribbed foot plate (typically $150\text{ mm} \times 225\text{ mm}$) at the free end.

![[15.4-04-hand-lever.webp|420]]
*Fig. 15.8. Hand lever showing tapered arm, boss, sunk key, and shaft supported at the bearing. (Khurmi Ch. 15, p. 565)*

![[15.4-05-foot-lever.webp|420]]
*Fig. 15.9. Foot lever designed on the same shaft-boss-arm chain as a hand lever, with a foot plate at the effort end. (Khurmi Ch. 15, p. 567)*

> [!example] Worked Example 3. Foot lever (Khurmi Example 15.3, pp. 566-568)
> A foot lever is $1\text{ m}$ ($1000\text{ mm}$) from the center of the shaft to the point of application of an $800\text{ N}$ load. Allowable tensile stress $\sigma_t = 73\text{ MPa}$ and allowable shear stress $\tau = 70\text{ MPa}$. Find the shaft diameter, the key dimensions, and the rectangular arm cross-section at $60\text{ mm}$ from the shaft center if width $B = 3t$.
>
> **1. Shaft diameter under torsion**
>
> $$T = P L = 800\text{ N} \times 1000\text{ mm} = 800\,000\text{ N}\cdot\text{mm}$$
>
> $$800\,000\text{ N}\cdot\text{mm} = \frac{\pi}{16} d^3 (70\text{ MPa}) = 13.744\,d^3$$
>
> $$d = \left(\frac{800\,000}{13.744}\right)^{1/3} = 38.75\text{ mm} \rightarrow \text{use } 40\text{ mm}$$
>
> **2. Boss and shaft check at the bearing**
>
> Boss proportions: $d_2 = 1.6(40) = 64\text{ mm}$, $t_2 = 0.3(40) = 12\text{ mm}$, $l_2 = 1.25(40) = 50\text{ mm}$.
>
> Taking bearing overhang $l = 2\,l_2 = 100\text{ mm}$:
>
> $$T_e = P\sqrt{l^2 + L^2} = 800\sqrt{100^2 + 1000^2} = 803\,990\text{ N}\cdot\text{mm}$$
>
> $$d_1 = \left(\frac{16 \times 803\,990}{\pi \times 70}\right)^{1/3} = 38.82\text{ mm} \rightarrow \text{keep } 40\text{ mm}$$
>
> **3. Sunk key (standard $12 \times 8\text{ mm}$ for a $40\text{ mm}$ shaft)**
>
> Checking shear length $l_1$:
>
> $$T = l_1 \cdot w \cdot \tau \cdot \frac{d}{2} \implies 800\,000 = l_1 (12)(70)(20) = 16\,800\,l_1$$
>
> $$l_1 = \frac{800\,000}{16\,800} = 47.6\text{ mm} \rightarrow \text{make key length equal to boss length } 50\text{ mm}$$
>
> **4. Arm cross-section at $x = 60\text{ mm}$ from shaft center ($B = 3t$)**
>
> $$M = P(L - x) = 800\text{ N} \times (1000 - 60)\text{ mm} = 752\,000\text{ N}\cdot\text{mm}$$
>
> $$Z = \frac{t B^2}{6} = \frac{t (3t)^2}{6} = 1.5\,t^3$$
>
> $$\sigma_t = \frac{M}{Z} \implies 73\text{ MPa} = \frac{752\,000\text{ N}\cdot\text{mm}}{1.5\,t^3}$$
>
> $$t = \left(\frac{752\,000}{1.5 \times 73}\right)^{1/3} = 19.01\text{ mm} \rightarrow \text{use } 20\text{ mm}$$
>
> $$B = 3t = 60\text{ mm} \text{ (tapering to } 30\text{ mm at the foot plate)}$$
>
> > [!success] Answer
> > Shaft diameter = **$40\text{ mm}$**; key = **$12 \times 8 \times 50\text{ mm}$**; arm at boss = **$20 \times 60\text{ mm}$** tapering to $30\text{ mm}$.

### Cranked levers (hoisting winch handles)

A cranked lever has its grip handle sticking out perpendicular to the arm so one person ($P = 400\text{ N}$, grip length $l \approx 300\text{ mm}$) or two people ($P = 800\text{ N}$, $l \approx 500\text{ mm}$) can turn a winch drum through full revolutions. Arm length $L$ is usually $400$ to $450\text{ mm}$, with the shaft center about $1\text{ m}$ above the floor *(Khurmi Ch. 15, pp. 568-572)*.

![[15.4-06-cranked-lever.webp|460]]
*Fig. 15.10. Cranked lever for a hoisting winch: effort $P$ assumed at $2/3$ of handle length $l$, bending the handle and twisting plus bending the arm. (Khurmi Ch. 15, p. 569)*

Because a hand grips along the length $l$ rather than at a single knife-edge, Khurmi places the resultant effort $P$ at **$\frac{2}{3} l$** from the arm centerline:

1. **Handle diameter $d$ (pure bending):**
   $$M_{\text{handle}} = \frac{2}{3} P l = \frac{\pi}{32} d^3 \sigma_b$$
   (Typically $d \approx 25\text{ mm}$ for one operator, $40\text{ mm}$ for two.)
2. **Initial arm sizing (25% bending allowance for twist):**
   The arm experiences both bending $M = P L$ and constant twisting $T = \frac{2}{3} P l$. For initial trial sizing, Khurmi increases the bending moment by 25%:
   $$M_{\text{des}} = 1.25\,P L = Z \sigma_b$$
3. **Stress check on the trial arm under combined bending and torsion:**
   - Bending stress: $\sigma_b = \dfrac{P L}{Z}$.
   - Torsional shear stress for non-circular arm sections *(Khurmi Ch. 15, p. 570)*:
     - Rectangular section ($B \times t$): $T = \dfrac{2}{9} B t^2 \tau \implies \tau = \dfrac{9 T}{2 B t^2}$
     - Square section ($t \times t$): $T = \dfrac{2}{9} t^3 \tau$
     - Elliptical section (axes $B, t$): $T = \dfrac{\pi}{16} B t^2 \tau$
   - Combine $\sigma_b$ and $\tau$ into maximum principal and shear stresses:
     $$\sigma_{b(\max)} = \frac{1}{2}\left(\sigma_b + \sqrt{\sigma_b^2 + 4\tau^2}\right), \qquad \tau_{\max} = \frac{1}{2}\sqrt{\sigma_b^2 + 4\tau^2}$$
4. **Journal (shaft) diameter $D$ at the bearing** (distance $x$ from arm centerline to bearing center):
   $$M_j = P\left(\frac{2}{3} l + x\right), \qquad T_j = P L, \qquad T_e = P\sqrt{\left(\frac{2}{3} l + x\right)^2 + L^2} = \frac{\pi}{16} D^3 \tau$$

> [!example] Worked Example 4. Cranked lever (Khurmi Example 15.4, pp. 571-572)
> A cranked lever has handle length $l = 300\text{ mm}$, lever arm $L = 400\text{ mm}$, and overhang from the arm centerline to the journal bearing center $x = 100\text{ mm}$. Effort $P = 400\text{ N}$ acts on the handle. Allowable bending stress $\sigma_b = 50\text{ MPa}$ and allowable shear stress $\tau = 40\text{ MPa}$. Design the handle diameter, the rectangular arm ($B = 2t$), and the journal diameter.
>
> **1. Handle diameter**
>
> $$M_h = \frac{2}{3} P l = \frac{2}{3} (400\text{ N})(300\text{ mm}) = 80\,000\text{ N}\cdot\text{mm}$$
>
> $$80\,000\text{ N}\cdot\text{mm} = \frac{\pi}{32} d^3 (50\text{ MPa}) = 4.909\,d^3$$
>
> $$d = \left(\frac{80\,000}{4.909}\right)^{1/3} = 25.35\text{ mm} \approx 25.4\text{ mm}$$
>
> **2. Trial rectangular arm section ($B = 2t$)**
>
> $$M_{\text{des}} = 1.25\,P L = 1.25 (400\text{ N})(400\text{ mm}) = 200\,000\text{ N}\cdot\text{mm}$$
>
> $$Z = \frac{t B^2}{6} = \frac{t (2t)^2}{6} = \frac{2}{3} t^3$$
>
> $$200\,000 = \frac{2}{3} t^3 (50) = 33.33\,t^3 \implies t = \left(\frac{200\,000}{33.33}\right)^{1/3} = 18.17\text{ mm} \rightarrow \text{use } 20\text{ mm}$$
>
> $$B = 2t = 40\text{ mm}, \qquad Z = \frac{20 (40)^2}{6} = 5333.3\text{ mm}^3$$
>
> **3. Combined bending and torsion check on the $20 \times 40\text{ mm}$ arm**
>
> Bending stress from $M = P L = 160\,000\text{ N}\cdot\text{mm}$:
>
> $$\sigma_b = \frac{160\,000\text{ N}\cdot\text{mm}}{5333.3\text{ mm}^3} = 30.0\text{ MPa}$$
>
> Torsional shear stress from $T = \frac{2}{3} P l = 80\,000\text{ N}\cdot\text{mm}$:
>
> $$\tau = \frac{9 T}{2 B t^2} = \frac{9 \times 80\,000\text{ N}\cdot\text{mm}}{2 (40\text{ mm})(20\text{ mm})^2} = 22.5\text{ MPa}$$
>
> Principal and maximum shear stresses:
>
> $$\sigma_{b(\max)} = \frac{1}{2}\left(30.0 + \sqrt{30.0^2 + 4(22.5)^2}\right) = \frac{1}{2}\left(30.0 + 54.08\right) = 42.0\text{ MPa} < 50\text{ MPa (safe)}$$
>
> $$\tau_{\max} = \frac{1}{2}\sqrt{30.0^2 + 4(22.5)^2} = 27.0\text{ MPa} < 40\text{ MPa (safe)}$$
>
> **4. Journal diameter at the bearing**
>
> $$M_j = 400\text{ N} \times \left(200 + 100\right)\text{ mm} = 120\,000\text{ N}\cdot\text{mm}$$
>
> $$T_j = 400\text{ N} \times 400\text{ mm} = 160\,000\text{ N}\cdot\text{mm}$$
>
> $$T_e = \sqrt{(120\,000)^2 + (160\,000)^2} = 200\,000\text{ N}\cdot\text{mm}$$
>
> $$D = \left(\frac{16 T_e}{\pi \tau}\right)^{1/3} = \left(\frac{16 \times 200\,000}{\pi \times 40}\right)^{1/3} = 29.42\text{ mm} \rightarrow \text{use } 30\text{ mm}$$
>
> > [!success] Answer
> > Handle diameter = **$25.4\text{ mm}$**; arm = **$20 \times 40\text{ mm}$** ($\sigma_{b(\max)} = 42.0\text{ MPa}$, $\tau_{\max} = 27.0\text{ MPa}$); journal diameter = **$30\text{ mm}$**.

> [!tip] Quick fact
> Standard human input forces in Khurmi: **$400\text{ N}$** max on a hand lever ($100\text{ N}$ mean continuous over a workday), and **$800\text{ N}$** max on a foot lever. For a cranked lever, remember the three factors: $\frac{2}{3}Pl$ on the handle, $1.25\,PL$ for trial arm sizing, and $\frac{2}{9}Bt^2\tau$ for rectangular torsion. *(Khurmi Ch. 15, pp. 566, 569-570)*

## 5. Lever for a lever safety valve

A boiler lever safety valve holds steam shut with a hanging dead weight at the end of a second-type lever, so the valve lifts automatically the instant boiler pressure exceeds the set blow-off pressure. The valve rests on a gunmetal seat; one end of the lever is pinned to a toggle (fulcrum $F$), the steam valve pushes upward through a strut at $A$, and the dead weight $P$ hangs downward at $B$ *(Khurmi Ch. 15, pp. 572-573)*.

![[15.4-07-lever-safety-valve.webp|460]]
*Fig. 15.11. Lever safety valve: fulcrum $F$ at the toggle, upward steam load $W$ at $A$, and dead weight $P$ at $B$. (Khurmi Ch. 15, p. 573)*

At blow-off gauge pressure $p$ on valve seat diameter $D$:

$$W = \frac{\pi}{4} D^2 p, \qquad P \cdot FB = W \cdot FA, \qquad R_F = W - P$$

Because this is a **second-type lever** ($W$ sits between $F$ and $P$), the upward steam load $W$ is larger than both $R_F$ and $P$. Therefore, **the pin at the valve link $A$ carries the largest load**, so you size the pin for $W$ (not $R_F$) and use the same pin at fulcrum $F$ for interchangeability.

> [!example] Worked Example 5. Safety valve lever (Khurmi Example 15.5, pp. 573-576)
> A lever safety valve $70\text{ mm}$ in diameter blows off at $1\text{ MPa}$ gauge pressure. Distances from the fulcrum are $FA = 80\text{ mm}$ and $FB = 880\text{ mm}$. For mild steel, take $\sigma_t = 70\text{ MPa}$, $\tau = 50\text{ MPa}$, and bearing pressure $p_b = 25\text{ MPa}$. Design the pins and the rectangular lever cross-section ($b = 4t$).
>
> **1. Steam load, dead weight, and fulcrum reaction**
>
> $$W = \frac{\pi}{4} (70\text{ mm})^2 (1\text{ MPa}) = 3848.5\text{ N} \approx 3850\text{ N}$$
>
> $$P = \frac{W \cdot FA}{FB} = \frac{3850\text{ N} \times 80\text{ mm}}{880\text{ mm}} = 350\text{ N}$$
>
> $$R_F = W - P = 3850\text{ N} - 350\text{ N} = 3500\text{ N}$$
>
> **2. Pin at A (governing load $W = 3850\text{ N}$, $l = 1.25\,d$)**
>
> $$W = d \cdot l \cdot p_b \implies 3850\text{ N} = 1.25\,d^2 (25\text{ MPa}) = 31.25\,d^2$$
>
> $$d = \sqrt{\frac{3850}{31.25}} = 11.10\text{ mm} \rightarrow \text{use } 12\text{ mm}, \qquad l = 1.25(12) = 15\text{ mm}$$
>
> Double shear check:
>
> $$\tau = \frac{3850\text{ N}}{2 \times \frac{\pi}{4}(12\text{ mm})^2} = 17.0\text{ MPa} < 50\text{ MPa (safe)}$$
>
> Use the same $12 \times 15\text{ mm}$ pin at fulcrum $F$. With a $2\text{ mm}$ gunmetal bush, hole diameter $d_h = 12 + 4 = 16\text{ mm}$ and boss outer diameter $D = 2(12) = 24\text{ mm}$ (Khurmi adopts $32\text{ mm}$ boss OD $= 2 d_h$ here).
>
> **3. Lever arm section near boss A ($b = 4t$)**
>
> Maximum bending moment near $A$ (using Khurmi's lever arm to the hole edge, $880 - 80 - 8 = 792\text{ mm}$)[^ex155]:
>
> $$M = 350\text{ N} \times 792\text{ mm} = 277\,200\text{ N}\cdot\text{mm}$$
>
> $$Z = \frac{t b^2}{6} = \frac{t (4t)^2}{6} = 2.667\,t^3$$
>
> $$70\text{ MPa} = \frac{277\,200\text{ N}\cdot\text{mm}}{2.667\,t^3} \implies t = \left(\frac{277\,200}{70 \times 2.667}\right)^{1/3} = 11.41\text{ mm} \rightarrow \text{use } 12\text{ mm}$$
>
> $$b = 4t = 48\text{ mm}$$
>
> **4. Shear and through-hole bending checks at A**
>
> Average shear stress in the arm (maximum shear $F_s = R_F = 3500\text{ N}$ between $F$ and $A$):
>
> $$\tau_{\text{avg}} = \frac{3500\text{ N}}{12\text{ mm} \times 48\text{ mm}} = 6.08\text{ MPa} \quad (\text{max parabolic shear } = 1.5 \times 6.08 = 9.11\text{ MPa} < 50\text{ MPa})$$
>
> Bending through the $16\text{ mm}$ hole at $A$ ($M_A = 350 \times 800 = 280\,000\text{ N}\cdot\text{mm}$):
>
> $$Z_A = \frac{12 \left(48^3 - 16^3\right)}{12 (48/2)} = 4437\text{ mm}^3 \text{ (or } 4836\text{ mm}^3 \text{ with boss width } 15\text{ mm)}$$
>
> $$\sigma_t = \frac{280\,000\text{ N}\cdot\text{mm}}{4836\text{ mm}^3} = 57.9\text{ MPa} < 70\text{ MPa (safe)}$$
>
> > [!success] Answer
> > Pins at $A$ and $F$ = **$12 \times 15\text{ mm}$**; lever arm = **$12 \times 48\text{ mm}$** (average shear $6.08\text{ MPa}$, through-hole bending $57.9\text{ MPa}$).

> [!tip] Quick fact
> In a lever safety valve (second-type lever), the upward steam force $W$ is always greater than the fulcrum reaction $R_F = W - P$. Always size the pin for $W$ at the valve link first.

## 6. Bell crank lever

A bell crank lever turns a push or pull around a $90^\circ$ corner, trading force for stroke whenever the two arms have different lengths. You find bell cranks in railway signalling linkages, Hartnell centrifugal governors, and condenser air-pump drives *(Khurmi Ch. 15, p. 576)*.

![[15.4-08-bell-crank-lever.webp|420]]
*Fig. 15.14. Right-angled bell crank lever: load $W$ on the $500\text{ mm}$ horizontal arm, effort $P$ on the $150\text{ mm}$ vertical arm, pivoting at fulcrum $F$. (Khurmi Ch. 15, p. 576)*

Because the arms meet at $90^\circ$, the fulcrum reaction is $R_F = \sqrt{W^2 + P^2}$, which is always larger than either $W$ or $P$ alone. When the load end is forked to receive a link eye of width $l_1$ between two fork cheeks of thickness $t_1 = l_1 / 2$, the pin must also be checked in bending using $M = \frac{5}{24} R l_1$.

![[15.4-09-forked-pin-loading.webp|260]]
*Fig. 15.16. Load distribution on a forked-end pin (uniform across the central eye $l_1$, triangular across each fork cheek $t_1$). (Khurmi Ch. 15, p. 578)*

> [!example] Worked Example 6. Right-angled bell crank lever (Khurmi Example 15.6, pp. 576-579)
> A right-angled bell crank lever has a $500\text{ mm}$ horizontal arm carrying a vertical load $W = 4.5\text{ kN}$ at its forked end $B$, and a $150\text{ mm}$ vertical arm carrying a horizontal effort $P$ at $A$. Allowable stresses are $\sigma_t = 75\text{ MPa}$, $\tau = 60\text{ MPa}$, and pin bearing pressure $p_b = 10\text{ MPa}$. Design the fulcrum pin, the forked pin at $B$, the boss, and the rectangular lever arm ($b = 3t$ at $50\text{ mm}$ from the fulcrum center).
>
> **1. Effort $P$ and fulcrum reaction $R_F$**
>
> $$P \times 150\text{ mm} = 4500\text{ N} \times 500\text{ mm} \implies P = 15\,000\text{ N}$$
>
> $$R_F = \sqrt{(4500\text{ N})^2 + (15\,000\text{ N})^2} = 15\,660\text{ N}$$
>
> **2. Fulcrum pin at $F$ and load pin at $A$ ($l = 1.25\,d$)**
>
> $$15\,660\text{ N} = 1.25\,d^2 (10\text{ MPa}) = 12.5\,d^2$$
>
> $$d = \sqrt{\frac{15\,660}{12.5}} = 35.40\text{ mm} \rightarrow \text{use } 36\text{ mm}, \qquad l = 1.25(36) = 45\text{ mm}$$
>
> Double shear check:
>
> $$\tau = \frac{15\,660\text{ N}}{2 \times \frac{\pi}{4}(36\text{ mm})^2} = 7.70\text{ MPa} < 60\text{ MPa (safe)}$$
>
> Since $P = 15\,000\text{ N}$ is nearly equal to $R_F$, use the same $36 \times 45\text{ mm}$ pin at $A$. With a $3\text{ mm}$ brass bush, hole diameter $d_h = 36 + 6 = 42\text{ mm}$ and boss OD $D = 2(36) = 72\text{ mm}$.
>
> **3. Forked pin at $B$ ($W = 4500\text{ N}$, $l_1 = 1.25\,d_1$)**
>
> $$4500\text{ N} = 1.25\,d_1^2 (10\text{ MPa}) = 12.5\,d_1^2$$
>
> $$d_1 = \sqrt{\frac{4500}{12.5}} = 18.97\text{ mm} \rightarrow \text{use } 20\text{ mm}, \qquad l_1 = 1.25(20) = 25\text{ mm}$$
>
> Double shear check:
>
> $$\tau = \frac{4500\text{ N}}{2 \times \frac{\pi}{4}(20\text{ mm})^2} = 7.16\text{ MPa} < 60\text{ MPa (safe)}$$
>
> Bending check on the forked pin (cheek thickness $t_1 = l_1 / 2 = 12.5\text{ mm}$):
>
> $$M_B = \frac{5}{24} W l_1 = \frac{5}{24} (4500\text{ N})(25\text{ mm}) = 23\,438\text{ N}\cdot\text{mm}$$
>
> $$\sigma_b = \frac{32 M_B}{\pi d_1^3} = \frac{32 \times 23\,438\text{ N}\cdot\text{mm}}{\pi (20\text{ mm})^3} = 29.8\text{ MPa} < 75\text{ MPa (safe)}$$
>
> **4. Lever arm section at $50\text{ mm}$ from the fulcrum center ($b = 3t$)**
>
> $$M = 4500\text{ N} \times (500 - 50)\text{ mm} = 2\,025\,000\text{ N}\cdot\text{mm}$$
>
> $$Z = \frac{t (3t)^2}{6} = 1.5\,t^3$$
>
> $$75\text{ MPa} = \frac{2\,025\,000\text{ N}\cdot\text{mm}}{1.5\,t^3} \implies t = \left(\frac{2\,025\,000}{112.5}\right)^{1/3} = 26.21\text{ mm} \rightarrow \text{Khurmi takes } 26\text{ mm}, \; b = 78\text{ mm}$$
>
> **5. Bending check through the fulcrum boss**
>
> At the fulcrum centerline, $M_F = 4500 \times 500 = 2\,250\,000\text{ N}\cdot\text{mm}$. With boss length $l = 45\text{ mm}$, $D = 72\text{ mm}$, and $d_h = 42\text{ mm}$[^ex156]:
>
> $$Z_{\text{boss}} = \frac{l \left(D^3 - d_h^3\right)}{12 (D/2)} = \frac{45 \left(72^3 - 42^3\right)}{12 \times 36} = 31\,162.5\text{ mm}^3$$
>
> $$\sigma_b = \frac{2\,250\,000\text{ N}\cdot\text{mm}}{31\,162.5\text{ mm}^3} = 72.2\text{ MPa} < 75\text{ MPa (safe)}$$
>
> > [!success] Answer
> > Fulcrum and $A$ pins = **$36 \times 45\text{ mm}$**; forked pin at $B$ = **$20 \times 25\text{ mm}$**; boss = **$72\text{ mm}$ OD** ($\sigma_b = 72.2\text{ MPa}$); arm = **$26 \times 78\text{ mm}$** (or $27 \times 81\text{ mm}$ if rounding $t$ strictly up).

> [!tip] Quick fact
> At $90^\circ$, the fulcrum reaction $R_F = \sqrt{W^2 + P^2}$ is always larger than either $W$ or $P$. When $P$ is close to $R_F$, reuse the fulcrum pin size at the effort end to cut spare part inventory.

## 7. Rocker arm for an exhaust valve

In an overhead-valve internal combustion engine, a rocker arm flips the upward lift of a cam and pushrod into a downward push on the exhaust valve stem against high cylinder gas pressure and valve spring force. Because the rocker arm oscillates thousands of times per minute, keeping its mass and moment of inertia low is as important as keeping its bending stress safe *(Khurmi Ch. 15, pp. 584-589)*.

Three design features distinguish an exhaust rocker arm from a general forged lever:

1. **Angled arms ($\theta$ commonly $160^\circ$ to $180^\circ$):** The fulcrum reaction follows the angled-arm law $R_F = \sqrt{W^2 + P^2 - 2WP\cos\theta}$. For equal arms ($P = W$), $R_F$ is nearly $2W$.
2. **I-section arm cross-section:** Removing low-stress material near the neutral axis cuts reciprocating inertia while keeping section modulus high. Khurmi's standard exhaust rocker arm I-section uses flange width $B = 2.5\,t$, flange thickness $t$, web height $h_w = 4t$ (total depth $H = 6t$), and web thickness $t_w = t$:
   $$Z = \frac{2.5t (6t)^3 - (2.5t - t)(4t)^3}{12 (3t)} = \frac{540\,t^4 - 96\,t^4}{36\,t} = 12.33\,t^3$$
3. **Cam roller and tappet screw:** The cam end carries a hardened roller (outer diameter slightly larger than the forked eye OD so the eye clears the cam profile), and the valve end carries a threaded tappet screw sized in direct compression ($W = \frac{\pi}{4} d_c^2 \sigma_c$) with a locknut for valve-lash adjustment.

> [!example] Worked Example 7. Exhaust valve rocker arm (Khurmi Example 15.8, pp. 585-589)
> An exhaust valve rocker arm has equal arms of $250\text{ mm}$ inclined at $\theta = 160^\circ$. The maximum downward load on the valve end is $W = 5000\text{ N}$ (so $P = 5000\text{ N}$ at the cam roller). Allowable stresses are $\sigma_t = 70\text{ MPa}$, $\sigma_c = 50\text{ MPa}$ (tappet screw), $\tau = 50\text{ MPa}$, and pin bearing pressure $p_b = 7\text{ MPa}$. Design the fulcrum pin, boss, roller pin, arm cross-section (both rectangular and standard I-section), and tappet screw.
>
> **1. Fulcrum reaction ($\theta = 160^\circ$, equal arms $P = W = 5000\text{ N}$)**
>
> $$R_F = \sqrt{5000^2 + 5000^2 - 2(5000)(5000)\cos 160^\circ} = \sqrt{50 \times 10^6 - 50 \times 10^6(-0.9397)} = 9848\text{ N} \approx 9850\text{ N}$$
>
> **2. Fulcrum pin and boss ($l = 1.25\,d$)**
>
> $$9850\text{ N} = 1.25\,d^2 (7\text{ MPa}) = 8.75\,d^2 \implies d = \sqrt{\frac{9850}{8.75}} = 33.55\text{ mm} \rightarrow \text{use } 35\text{ mm}$$
>
> $$l = 1.25(35) = 43.75\text{ mm} \rightarrow \text{use } 45\text{ mm}$$
>
> Double shear check: $\tau = \dfrac{9850}{2 \times \frac{\pi}{4}(35)^2} = 5.12\text{ MPa} < 50\text{ MPa (safe)}$.
>
> With a $3\text{ mm}$ phosphor-bronze bush: hole $d_h = 35 + 6 = 41\text{ mm}$, boss OD $D = 2(35) = 70\text{ mm}$.
>
> Bending check through fulcrum boss ($M_F = 5000 \times 250 = 1\,250\,000\text{ N}\cdot\text{mm}$):
>
> $$Z_{\text{boss}} = \frac{45 \left(70^3 - 41^3\right)}{12 (35)} = 29\,366\text{ mm}^3 \implies \sigma_b = \frac{1\,250\,000}{29\,366} = 42.6\text{ MPa} < 70\text{ MPa (safe)}$$
>
> **3. Roller pin at the cam end ($P = 5000\text{ N}$, $l_1 = 1.25\,d_1$)**
>
> $$5000\text{ N} = 1.25\,d_1^2 (7\text{ MPa}) \implies d_1 = \sqrt{\frac{5000}{8.75}} = 23.90\text{ mm} \rightarrow \text{use } 24\text{ mm}, \qquad l_1 = 30\text{ mm}$$
>
> Double shear check: $\tau = \dfrac{5000}{2 \times \frac{\pi}{4}(24)^2} = 5.53\text{ MPa}$.
>
> Forked pin bending check ($t_1 = l_1 / 2 = 15\text{ mm}$):
>
> $$M_r = \frac{5}{24} (5000\text{ N})(30\text{ mm}) = 31\,250\text{ N}\cdot\text{mm}, \qquad \sigma_b = \frac{32 \times 31\,250}{\pi (24)^3} = 23.0\text{ MPa} < 70\text{ MPa (safe)}$$
>
> Eye OD $= 2(24) = 48\text{ mm}$; make cam roller OD $= 54\text{ mm}$ so the roller clears the forked eye.
>
> **4. Arm cross-section at the boss edge ($M = 5000(250 - 35) = 1\,075\,000\text{ N}\cdot\text{mm}$)**
>
> - *Option A (rectangular section, depth $B = 70\text{ mm}$ matching boss OD):*
>   $$Z = \frac{t (70)^2}{6} = 816.7\,t \implies t = \frac{1\,075\,000}{70 \times 816.7} = 18.80\text{ mm} \rightarrow \text{use } 20 \times 70\text{ mm}$$
> - *Option B (standard I-section, $Z = 12.33\,t^3$):*
>   $$12.33\,t^3 = \frac{1\,075\,000\text{ N}\cdot\text{mm}}{70\text{ MPa}} = 15\,357\text{ mm}^3 \implies t = \left(\frac{15\,357}{12.33}\right)^{1/3} = 10.76\text{ mm} \rightarrow \text{use } 12\text{ mm}$$
>   Flange width $= 2.5(12) = 30\text{ mm}$, total depth $= 6(12) = 72\text{ mm}$, flange and web thickness $= 12\text{ mm}$.
>
> **5. Tappet screw at the valve end (compression, $\sigma_c = 50\text{ MPa}$)**
>
> $$5000\text{ N} = \frac{\pi}{4} d_c^2 (50\text{ MPa}) \implies d_c = \sqrt{\frac{4 \times 5000}{\pi \times 50}} = 11.28\text{ mm} \rightarrow \text{use M14 stud (} d_c \approx 11.55\text{ mm)}$$
>
> Tappet boss OD $D_2 = 2(14) = 28\text{ mm}$, boss depth $t_2 = 28\text{ mm}$.
>
> > [!success] Answer
> > Fulcrum pin = **$35 \times 45\text{ mm}$** (boss $70\text{ mm}$ OD); roller pin = **$24 \times 30\text{ mm}$** (roller $54\text{ mm}$ OD); arm = **$12\text{ mm}$ web/flange I-section ($30 \times 72\text{ mm}$)** or **$20 \times 70\text{ mm}$ rectangular**; tappet screw = **M14**.

> [!tip] Quick fact
> Remember $Z = 12.33\,t^3$ for Khurmi's standard exhaust rocker arm I-section (width $2.5t$, depth $6t$, web and flange thickness $t$). It saves over 30% cross-sectional area compared to a solid rectangular arm of the same bending strength.

## 8. Quick self-checks

> [!question]- 1. A compound lever has three levers in series with individual leverages of 3, 4, and 2.5. What is the overall leverage?
>
> > [!success]- Answer
> > Multiply the individual leverages: $3 \times 4 \times 2.5 = 30$.

> [!question]- 2. An equal-arm rocker arm carries $W = P = 4000\text{ N}$ with arms meeting at $\theta = 160^\circ$. What is the fulcrum reaction $R_F$?
>
> > [!success]- Answer
> > $R_F = \sqrt{4000^2 + 4000^2 - 2(4000)(4000)\cos 160^\circ} = 4000\sqrt{2 - 2(-0.9397)} = 7878\text{ N}$.

> [!question]- 3. Why is a lever pin sized by bearing pressure first instead of double shear?
>
> > [!success]- Answer
> > Oscillating pivot pins run under poor lubrication, so allowable bearing pressure ($7$ to $12\text{ MPa}$) is much lower than allowable shear stress for steel ($40$ to $60\text{ MPa}$). Bearing therefore gives a much larger pin diameter than shear.

> [!question]- 4. A hand lever $800\text{ mm}$ long takes $400\text{ N}$, and the bearing center is $100\text{ mm}$ from the boss center. What is the equivalent twisting moment $T_e$ at the bearing?
>
> > [!success]- Answer
> > $T_e = P\sqrt{l^2 + L^2} = 400\sqrt{100^2 + 800^2} = 322\,490\text{ N}\cdot\text{mm}$.

> [!question]- 5. A cranked lever arm has rectangular section $B = 40\text{ mm}$, $t = 20\text{ mm}$, carrying twisting moment $T = 80\,000\text{ N}\cdot\text{mm}$. What is the torsional shear stress $\tau$?
>
> > [!success]- Answer
> > Using Khurmi's rectangular torsion formula $T = \frac{2}{9} B t^2 \tau$:
> > $\tau = \dfrac{9 \times 80\,000}{2 \times 40 \times 20^2} = 22.5\text{ MPa}$.

> [!question]- 6. In a lever safety valve with steam load $W = 4000\text{ N}$ and dead weight $P = 400\text{ N}$, which pin governs the pin diameter, and what is the fulcrum reaction?
>
> > [!success]- Answer
> > The valve-link pin $A$ governs because $W = 4000\text{ N}$ is the largest force. The fulcrum reaction is $R_F = W - P = 3600\text{ N}$.

> [!question]- 7. A forked-end bell crank pin carries $W = 6000\text{ N}$ across a central eye of width $l_1 = 30\text{ mm}$ with fork cheeks $t_1 = 15\text{ mm}$. What is the maximum bending moment in the pin?
>
> > [!success]- Answer
> > Since $t_1 = l_1 / 2$, $M = \frac{5}{24} W l_1 = \frac{5}{24}(6000)(30) = 37\,500\text{ N}\cdot\text{mm}$.

> [!question]- 8. What web thickness $t$ is needed for a standard rocker arm I-section ($Z = 12.33\,t^3$) resisting $M = 800\,000\text{ N}\cdot\text{mm}$ at $\sigma_t = 70\text{ MPa}$?
>
> > [!success]- Answer
> > $t = \left(\dfrac{800\,000}{12.33 \times 70}\right)^{1/3} = (926.9)^{1/3} = 9.75\text{ mm} \rightarrow \text{use } 10\text{ mm}$.

## Board-Exam Solving Guide (Under 3 Minutes)

| Pattern | Trigger in problem statement | Fast solve path |
| --- | --- | --- |
| 1. Effort & leverage | Load $W$, arm lengths $l_1, l_2$ (or compound lever) | $P = W l_1 / l_2$; total leverage $= \prod (l_2 / l_1)$. |
| 2. Fulcrum reaction | First/second/third type, $90^\circ$ bell crank, or angle $\theta$ | First: $W+P$; Second: $W-P$; $90^\circ$: $\sqrt{W^2+P^2}$; Angled: $\sqrt{W^2+P^2-2WP\cos\theta}$. |
| 3. Pin sizing | Given $R$, $p_b$, and $l/d$ (default $1.25$) | $d = \sqrt{R / (1.25\,p_b)}$; round up; check double shear $\tau = R / (\frac{\pi}{2} d^2)$; if forked, $M = \frac{5}{24} R l_1$. |
| 4. Arm & boss section | Rectangular $b = n t$, boss check at hole $d_h$ | At boss edge $M = P(L - x)$, $Z = t b^2 / 6 = \frac{n^2}{6} t^3$; boss $Z = l(D^3 - d_h^3)/(6D)$. |
| 5. Hand, foot & cranked levers | Keyed to shaft, bearing overhang $l$ or $x$, handle length $l$ | Hand/foot: $T_e = P\sqrt{l^2 + L^2}$. Cranked: handle $\frac{2}{3}Pl$, trial arm $1.25\,PL$, torsion $\frac{2}{9}Bt^2\tau$, journal $T_e = P\sqrt{(\frac{2}{3}l + x)^2 + L^2}$. |
| 6. Safety valve & rocker arm | Boiler pressure $p$, valve $D$; or IC engine rocker arm | Safety valve: $W = \frac{\pi}{4}D^2 p$, size pin for $W$. Rocker arm: $R_F$ at $\theta$, I-section $Z = 12.33\,t^3$, tappet $d_c = \sqrt{4W/(\pi\sigma_c)}$. |

## Appendix A. Formula sheet

| Quantity | Formula | Notes / typical values |
| --- | --- | --- |
| Equilibrium & mechanical advantage | $W l_1 = P l_2$, $\quad \text{M.A.} = \dfrac{W}{P} = \dfrac{l_2}{l_1}$ | Compound lever: product of individual leverages |
| Fulcrum reaction (angled arms) | $R_F = \sqrt{W^2 + P^2 - 2 W P \cos\theta}$ | $\theta = 180^\circ \to W+P$; $\theta = 90^\circ \to \sqrt{W^2+P^2}$ |
| Pin bearing & double shear | $R = d\,l\,p_b$, $\quad \tau = \dfrac{R}{2 \cdot \frac{\pi}{4} d^2}$ | Default $l = 1.25\,d$; $p_b = 7$ to $12\text{ MPa}$ |
| Forked pin bending ($t_1 = l_1/2$) | $M = \dfrac{5}{24} R l_1$, $\quad \sigma_b = \dfrac{32 M}{\pi d^3}$ | Uniform load on eye, triangular on cheeks |
| Boss section modulus | $Z_{\text{boss}} = \dfrac{l (D^3 - d_h^3)}{12 (D/2)}$ | $D = 2d$, $d_h = d + 2\,t_{\text{bush}}$ ($t_{\text{bush}} = 2$ to $3\text{ mm}$) |
| Rectangular arm section modulus | $Z = \dfrac{t h^2}{6}$ | Depth $h = 2t$ to $5t$, tapers to $h/2$ at tip |
| Elliptical arm section modulus | $Z = \dfrac{\pi b a^2}{32}$ | Major axis $a = 2b$ to $2.5b$ |
| Rocker arm standard I-section | $Z = 12.33\,t^3$ | Width $2.5t$, depth $6t$, web & flange thickness $t$ |
| Hand/foot lever shaft at bearing | $T_e = P\sqrt{l^2 + L^2} = \dfrac{\pi}{16} d_1^3 \tau$ | Boss $d_2 = 1.6d$, $t_2 = 0.3d$, $l_2 = 1.0d$ to $1.25d$ |
| Hand/foot lever boss tearing | $l_2 = \dfrac{2 P L}{t_2 \sigma_t (d + t_2)}$ | Check against $l_2 = 1.25d$ |
| Cranked lever handle & trial arm | $M_h = \dfrac{2}{3} P l$, $\quad M_{\text{des}} = 1.25\,P L$ | Effort assumed at $\frac{2}{3} l$ from arm centerline |
| Cranked lever rectangular torsion | $T = \dfrac{2}{9} B t^2 \tau$ | Square: $\frac{2}{9}t^3\tau$; elliptical: $\frac{\pi}{16}Bt^2\tau$ |
| Cranked lever journal | $T_e = P\sqrt{\left(\frac{2}{3}l + x\right)^2 + L^2} = \dfrac{\pi}{16} D^3 \tau$ | $x$ = arm centerline to bearing center |
| Safety valve steam load | $W = \dfrac{\pi}{4} D^2 p$, $\quad R_F = W - P$ | Second-type lever; $W$ is largest pin load |
| Rocker arm tappet screw | $W = \dfrac{\pi}{4} d_c^2 \sigma_c$ | Sized in direct compression |

## Appendix B. Board traps

1. **Wrong sign in angled fulcrum reaction:** Writing $+2WP\cos\theta$ instead of $-2WP\cos\theta$ makes $R_F = W - P$ at $\theta = 180^\circ$ (wrong for a first-type lever). Always check $\theta = 180^\circ \to W + P$.
2. **Sizing a safety valve pin for $R_F$ instead of $W$:** Because a lever safety valve is a second-type lever, $W = R_F + P > R_F$. Size the pin at valve link $A$ using $W$.
3. **Sizing pins by shear before bearing:** Bearing pressure ($7$ to $12\text{ MPa}$) almost always requires a larger pin than double shear ($40$ to $60\text{ MPa}$). Start with $R = 1.25\,d^2 p_b$.
4. **Using circular torsion on a rectangular cranked-lever arm:** A rectangular bar in torsion does not use $J = \frac{\pi}{32}d^4$; Khurmi uses $T = \frac{2}{9} B t^2 \tau$.
5. **Forgetting the $2/3$ factor on a cranked lever handle:** The hand force is distributed along the grip, so the effective moment arm is $\frac{2}{3}l$, not $l$, both for handle bending ($M = \frac{2}{3}Pl$) and for journal bending ($M_j = P(\frac{2}{3}l + x)$).
6. **Using $M = P L$ at the boss edge instead of $P(L - x)$:** Subtract the boss radius (or given distance $x$ from the fulcrum/shaft center) when sizing the arm outside the boss.
7. **Forgetting the bush thickness in $d_h$:** The bored hole in the boss is $d_h = d + 2\,t_{\text{bush}}$ (adding twice the bush wall thickness), not just the pin diameter $d$.
8. **Mixing single and double shear on pins:** Overhung pins (like pin P in Example 15.2) are in single shear; forked or clevis pins (Q, R, fulcrum pins) are in double shear.
9. **Forgetting the $5/24$ factor on forked pins:** Under Khurmi's standard cheek proportion $t_1 = l_1 / 2$, pin bending moment is $\frac{5}{24} R l_1$, not $\frac{1}{4} R l_1$ (simple concentrated load).
10. **Misreading human effort standards:** Full effort on a hand lever is $400\text{ N}$ (continuous mean $100\text{ N}$); full effort on a foot lever is $800\text{ N}$.
11. **Bell crank railway signalling key error:** Khurmi's text (p. 559) explicitly classifies bell crank levers in railway signalling as **first-type levers**, whereas Objective Question 3's printed key (p. 599) mistakenly prints `(c)` (third type)[^objq3]. Follow the mechanics and p. 559 text: the fulcrum sits between load and effort, so it is first type.
12. **Textbook arithmetic typos to watch when self-studying Khurmi:** In Example 15.5 (p. 575), Khurmi subtracts the hole radius ($8\text{ mm}$) rather than the boss outer radius ($16\text{ mm}$)[^ex155]. In Example 15.6 (p. 579), Khurmi prints boss $Z = 311\,625\text{ mm}^3$ instead of $31\,162.5\text{ mm}^3$, making printed $\sigma_b$ ten times too small ($7.22$ vs actual $72.2\text{ MPa}$)[^ex156].

## Appendix C. Source index

### Textbook mapping (Khurmi & Gupta, 14th multicolour ed., Chapter 15)

- **Art. 15.1-15.2 (pp. 558-559):** Lever definition, mechanical advantage, leverage, compound levers (Section 1).
- **Art. 15.3 (p. 559):** Three types of levers and applications (Section 2).
- **Art. 15.4-15.5 (pp. 559-565):** Design procedure, fulcrum reactions, arm sections, Examples 15.1 and 15.2 (Sections 2 and 3).
- **Art. 15.6 (pp. 565-572):** Hand levers, foot levers, cranked levers, Examples 15.3 and 15.4 (Section 4).
- **Art. 15.7 (pp. 572-576):** Lever safety valve, Example 15.5 (Section 5).
- **Art. 15.8 (pp. 576-584):** Bell crank lever, Example 15.6 (Section 6).
- **Art. 15.9 (pp. 584-592):** Rocker arm for exhaust valve, Example 15.8 (Section 7).
- **Exercises & Objective Questions (pp. 593-599):** End-of-chapter problems and 10 objective questions (cross-checked in Appendix B and Lesson Drill).

### Figure inventory

**Embedded `.webp` figures (in `Images/`):**
- `15.4-00-straight-lever.webp` (Khurmi Fig. 15.1, p. 559)
- `15.4-01-types-of-levers.webp` (Khurmi Fig. 15.2, p. 559)
- `15.4-02-inclined-forces.webp` (Khurmi Fig. 15.3, p. 561)
- `15.4-03-lever-arm-sections.webp` (Khurmi Fig. 15.4, p. 561)
- `15.4-04-hand-lever.webp` (Khurmi Fig. 15.8, p. 565)
- `15.4-05-foot-lever.webp` (Khurmi Fig. 15.9, p. 567)
- `15.4-06-cranked-lever.webp` (Khurmi Fig. 15.10, p. 569)
- `15.4-07-lever-safety-valve.webp` (Khurmi Fig. 15.11, p. 573)
- `15.4-08-bell-crank-lever.webp` (Khurmi Fig. 15.14, p. 576)
- `15.4-09-forked-pin-loading.webp` (Khurmi Fig. 15.16, p. 578)

**Optional supplemental figures for future crop (Khurmi Ch. 15):**
- `15.4-10-valve-handle-spindle.webp`: Khurmi Fig. 15.5 (printed p. 562, Example 15.1 valve handle and taper pin).
- `15.4-11-vertical-lever-pqr.webp`: Khurmi Figs. 15.6-15.7 (printed pp. 563-564, Example 15.2 vertical lever PQR).
- `15.4-12-safety-valve-sfd-section.webp`: Khurmi Figs. 15.12-15.13 (printed pp. 573, 575, Example 15.5 shear force diagram and boss section).
- `15.4-13-rocker-arm-exhaust-valve.webp`: Khurmi Figs. 15.20-15.21 and 15.23 (printed pp. 585-588, Example 15.8 exhaust rocker arm assembly and I-section).

[^ex155]: In Khurmi Example 15.5 (p. 575), the arm bending moment is written as $350(880 - 80 - 16/2) = 277\,200\text{ N}\cdot\text{mm}$, subtracting the hole radius ($8\text{ mm}$) rather than the boss outer radius ($16\text{ mm}$). Using the boss outer radius gives $350(784) = 274\,400\text{ N}\cdot\text{mm}$, which still rounds to the same $t = 12\text{ mm}$ ($b = 48\text{ mm}$).
[^ex156]: In Khurmi Example 15.6 (p. 579), the boss section modulus is misprinted as $311\,625\text{ mm}^3$ (off by a factor of 10), giving a printed stress of $7.22\text{ MPa}$. The actual value is $Z_{\text{boss}} = 45(72^3 - 42^3)/(12 \times 36) = 31\,162.5\text{ mm}^3$, which gives $\sigma_b = 72.2\text{ MPa}$ (still below the $75\text{ MPa}$ limit).
[^objq3]: Khurmi's Chapter 15 text (p. 559) explicitly lists bell crank levers used in railway signalling as **first-type levers** because the fulcrum lies between load and effort. Objective Question 3 on p. 599 has a printing error in its answer key listing `(c)` (third type).
