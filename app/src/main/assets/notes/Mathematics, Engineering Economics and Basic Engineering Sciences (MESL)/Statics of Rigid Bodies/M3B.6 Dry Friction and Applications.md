---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)"
subject: Statics of Rigid Bodies
semester: 2nd Year - 2nd Semester
topic: "Friction (statics)"
subtopic: ["Friction (statics)", "Friction (statics) — fundamentals"]
board-subject: MESL
status: unread
sources:
  - "Hibbeler, Engineering Mechanics: Statics (14th ed.), Ch. 8 Friction (book pp. 401–463, PDF pp. 425–488)"
  - "Capote & Mandawe, Engineering Mathematics & Sciences, Ch. 13 Engineering Sciences Formulas (book pp. 344–345)"
  - "DAY 19 Mechanics 1 (Statics), Lecture Problems (#16–#20)"
  - "DAY 19 Mechanics 1 (Statics), Take-Home Problems (#15, #16, #21, #22, #25, #31, #54, #55, #60, #64, #65, #66, #68, #84)"
tags:
  - Statics
  - Dry-friction
  - Wedges
  - Power-screws
  - Belt-friction
  - Bearings
  - Rolling-resistance
---

# Dry friction and applications

> [!abstract] Overview
> - **Section 1 (Dry friction and rigid-body equilibrium):** Coulomb static and kinetic friction, angle of friction and angle of repose, the three classes of dry-friction equilibrium problems, tipping versus slipping on blocks, and ladder equilibrium (Hibbeler Examples 8.1–8.5; DAY 19 Lecture #16–#19 and Take-Home #16, #21, #22, #25, #31, #54, #60, #66, #68).
> - **Section 2 (Wedges):** Force amplification and separated free-body diagrams for lifting, lowering and self-locking wedges (Hibbeler Example 8.6).
> - **Section 3 (Square-threaded screws):** Unraveled-thread model, lead angle, raising torque, self-locking condition $\phi_s \ge \theta$, and lowering torque for non-self-locking and self-locking screws (Hibbeler Example 8.7).
> - **Section 4 (Flat belt friction and band drives):** Differential belt element derivation of $T_2 = T_1 e^{\mu\beta}$, multi-drum systems and capstan turns, plus the Capote–Mandawe versus Hibbeler subscript convention (Hibbeler Example 8.8; DAY 19 Lecture #20 and Take-Home #15, #55, #64, #84).
> - **Section 5 (Bearings and rolling resistance):** Uniform-pressure and variable-pressure thrust torque integration on pivot and collar bearings, journal bearing friction circle $r_f = r\sin\phi_k$, and rolling resistance $P \approx Wa/r$ (Hibbeler Examples 8.9–8.11, Collar Problem 8–107; DAY 19 Take-Home #65).
> - **Review and exam tools:** Six folded self-checks (Section 6), the under-three-minute Board-Exam Solving Guide, Appendix A (Formula sheet), Appendix B (Board traps), and Appendix C (Source index).

**Sources.** R. C. Hibbeler, *Engineering Mechanics: Statics* (14th ed.), Chapter 8 (book pp. 401–463, PDF pp. 425–488, cited as Hibbeler p. NN); R. S. Capote and J. A. Mandawe, *Engineering Mathematics & Sciences*, Chapter 13 (book pp. 344–345, cited as Capote & Mandawe p. NN); DAY 19 *Mechanics 1 (Statics)* Lecture Problems #16–#20 and Take-Home Problems #15, #16, #21, #22, #25, #31, #54, #55, #60, #64, #65, #66, #68, and #84 (cited by day and problem number).

**How to read this pack.** Section 1 sets the core equilibrium workflow used throughout the chapter. Sections 2 through 5 apply that same equilibrium framework to wedges, square-threaded screws, flat belts, bearings and rolling wheels. Work the boxed examples alongside their Python-verified substitutions, test your setup choices in Section 6, and use the Board-Exam Solving Guide before drilling timed problems.

**Assumed background.** Free-body diagrams, 2D force resolution, moment equilibrium ($\sum M_O = 0$), and rigid-body support idealizations from [[Statics- force systems & equilibrium]] and the [[M3B.0 Course Overview|Statics of Rigid Bodies]] sequence; topic-level card references live in [[Friction (statics)]].

---

## 1. Dry friction and rigid-body equilibrium

### 1.1 Coulomb dry friction and the angle of friction

Friction is a tangential contact force that resists relative sliding between two contacting surfaces and always opposes the actual or impending relative motion *(Hibbeler p. 402)*. **Dry friction** (Coulomb friction) acts when no lubricating fluid separates the solids *(Hibbeler p. 402)*.

At the microscopic scale, contacting surfaces touch only at discrete asperity peaks where oblique reactive forces $\Delta \mathbf{R}_n$ develop, each contributing a normal component $\Delta \mathbf{N}_n$ and a tangential friction component $\Delta \mathbf{F}_n$ *(Hibbeler p. 403)*. Replacing the distributed surface loads by a single resultant normal force $\mathbf{N}$ and a single resultant friction force $\mathbf{F}$ requires placing $\mathbf{N}$ at a distance $x$ from the center of gravity line so that $\mathbf{N}$ balances any overturning moment created by applied forces *(Hibbeler p. 403)*. For a uniform block of weight $W$ pulled horizontally by $P$ at height $h$, moment equilibrium about the centerline at the base gives $Wx = Ph$, or $x = Ph/W$ *(Hibbeler p. 403)*.

> [!info] Limiting static friction and coefficient of static friction
> When an applied load increases until sliding is on the verge of starting (**impending motion**), the static friction force reaches its maximum limiting value $F_s$, which is directly proportional to the normal force $N$:
>
> $$F_s = \mu_s N$$
>
> Formula: $F_s = \mu_s N$ (in general equilibrium before slip, $F \le \mu_s N$)
>
> Units: $F_s$ and $N$ in $\text{N}$ ($\text{lbf}$, $\text{kgf}$); $\mu_s$ is dimensionless
>
> *(Hibbeler p. 403; Capote & Mandawe p. 344)*

> [!info] Angle of static friction and angle of repose
> The **angle of static friction** $\phi_s$ is the angle between the resultant contact reaction $\mathbf{R}_s = \mathbf{N} + \mathbf{F}_s$ and the normal force $\mathbf{N}$ at impending slip. When a block rests on an inclined plane whose slope angle $\theta$ is increased until slip just begins, that critical slope angle is the **angle of repose**, which equals $\phi_s$:
>
> $$\phi_s = \tan^{-1}\!\left(\frac{F_s}{N}\right) = \tan^{-1}\mu_s$$
>
> Units: degrees or radians ($\mu_s$ dimensionless)
>
> *(Hibbeler pp. 403, 411; Capote & Mandawe p. 344)*

| Contacting materials | Coefficient of static friction $\mu_s$ |
|---|---|
| Metal on ice | $0.03\text{--}0.05$ |
| Wood on wood | $0.30\text{--}0.70$ |
| Leather on wood | $0.20\text{--}0.50$ |
| Leather on metal | $0.30\text{--}0.60$ |
| Copper on copper | $0.74\text{--}1.21$ |

*(Table values from Hibbeler Table 8–1, p. 403)*

> [!tip] Quick fact
> - By Coulomb's dry-friction model, the limiting static friction force $F_s = \mu_s N$ is independent of the apparent contact area, provided normal pressure is neither negligible nor high enough to crush or gouge the surfaces *(Hibbeler p. 405)*.
> - In Philippine board problems, the angle of friction is often denoted $\phi$ (or $\theta$), with $\mu = \tan\phi$ and resultant contact reaction $R = \sqrt{N^2 + F^2}$ *(Capote & Mandawe p. 344)*.

### 1.2 Static versus kinetic friction

Once the applied load exceeds $F_s$, the block breaks free, rides over the surface asperities, and the friction force drops to the **kinetic frictional force** $F_k$ *(Hibbeler p. 404)*.

> [!info] Kinetic frictional force and kinetic friction angle
> During relative sliding, the kinetic friction force $F_k$ stays nearly constant at:
>
> $$F_k = \mu_k N$$
>
> and the resultant contact reaction $\mathbf{R}_k$ makes the **angle of kinetic friction** $\phi_k = \tan^{-1}\mu_k$ with the normal force $\mathbf{N}$.
>
> Units: $F_k, N$ in $\text{N}$ ($\text{lbf}$, $\text{kgf}$); $\mu_k$ dimensionless
>
> *(Hibbeler p. 404)*

> [!tip] Quick fact
> Typical coefficients of kinetic friction $\mu_k$ are roughly $25\%$ smaller than the static values $\mu_s$ for the same pair of dry surfaces, so $\phi_s \ge \phi_k$ *(Hibbeler p. 404)*. At very low sliding speeds, $\mu_k$ approaches $\mu_s$; at very high speeds, aerodynamic and thermal effects cause $\mu_k$ to decrease slightly *(Hibbeler p. 405)*.

![[stat-6-01.png|480]]
*(a) Friction force $F$ versus applied force $P$ across the static ($F = P$) and kinetic ($F_k = \mu_k N$) regimes, alongside (b) the block free-body diagram showing resultant $R_s$, static friction angle $\phi_s$, and normal-force shift $x$ for tipping versus slipping (based on Hibbeler Figs. 8–1 and 8–3, pp. 403–405).*

### 1.3 Three classes of friction problems and ladder equilibrium

Hibbeler divides rigid-body dry-friction problems into three structural cases determined by comparing the number of unknowns on the free-body diagrams against the available equilibrium equations *(Hibbeler pp. 406–407)*:

1. **No apparent impending motion:** The number of unknowns equals the number of equilibrium equations. Solve equilibrium first, then verify $F \le \mu_s N$ at every rough contact; if any contact violates $F \le \mu_s N$, equilibrium does not hold *(Hibbeler p. 406)*. Because $F$ is solved directly from linear equilibrium equations, an assumed direction that turns out wrong yields a negative scalar $F$ *(Hibbeler p. 407)*.
2. **Impending motion at all points of contact:** The number of unknowns equals the equilibrium equations plus $F = \mu_s N$ at every slipping contact *(Hibbeler p. 406)*. Because $F = \mu_s N$ relates force magnitudes only, every friction arrow **must** be drawn opposing the true impending motion before writing the equations *(Hibbeler p. 407)*.
3. **Impending motion at some points of contact (or tipping vs. slipping):** More failure modes exist than equations can satisfy simultaneously. Solve each candidate failure mode (slipping at A, slipping at B, or tipping about an edge) and identify which occurs at the **smallest** applied load (or verify inequality bounds $F \le \mu_s N$ and $x \le b/2$ at non-failing contacts) *(Hibbeler pp. 407–408)*.

> [!note] Philippine board unit convention: $\text{kg}$ as force ($\text{kgf}$)
> Several Philippine MESL review problems report block weights and applied forces in `kg` (meaning kilograms-force, $\text{kgf}$), such as a "500-kg block" requiring a horizontal force in `kg` *(DAY 19 Lecture #16, #17)*. Because the friction ratio $F/N = \mu$ is dimensionless, the $g = 9.81\text{ m/s}^2$ factor cancels whenever all forces share the same $\text{kgf}$ unit. Hibbeler, by contrast, always converts mass in $\text{kg}$ to weight in $\text{N}$ via $W = mg$ ($g = 9.81\text{ m/s}^2$) *(Hibbeler p. 410)*. Check the answer choices' units before multiplying by $9.81$.[^kgf-convention]

> [!example] Worked Example 1. Equilibrium check: tipping versus slipping on a horizontal floor (Hibbeler Example 8.1)
> The uniform crate has a mass of $20\text{ kg}$ and a width of $0.8\text{ m}$. If a force $P = 80\text{ N}$ is applied downward to the right at $30^\circ$ above the horizontal at a height $h = 0.2\text{ m}$, determine if the crate remains in equilibrium when $\mu_s = 0.3$ *(Hibbeler p. 410)*.
>
> **Basis.** $g = 9.81\text{ m/s}^2$. Do not assume $F = \mu_s N_C$; solve equilibrium for $F$, $N_C$, and offset $x$ from the centerline $O$, then test $F \le \mu_s N_C$ and $|x| \le 0.4\text{ m}$.
>
> **Step 1. Weight and horizontal force equilibrium ($\sum F_x = 0$)**
> $$W = mg = (20\text{ kg})(9.81\text{ m/s}^2) = 196.2\text{ N}$$
> $$80\cos 30^\circ\text{ N} - F = 0$$
> $$F = (80\text{ N})(0.8660) = 69.28\text{ N}$$
>
> **Step 2. Vertical force equilibrium ($\sum F_y = 0$)**
> $$-80\sin 30^\circ\text{ N} + N_C - 196.2\text{ N} = 0$$
> $$N_C = 196.2\text{ N} + (80\text{ N})(0.5000) = 236.20\text{ N}$$
>
> **Step 3. Moment equilibrium about centerline base $O$ ($\sum M_O = 0$, CCW positive)**
> $$(80\sin 30^\circ\text{ N})(0.4\text{ m}) - (80\cos 30^\circ\text{ N})(0.2\text{ m}) + N_C x = 0$$
> $$(40\text{ N})(0.4\text{ m}) - (69.28\text{ N})(0.2\text{ m}) + (236.20\text{ N})x = 0$$
> $$x = \frac{13.856\text{ N}\cdot\text{m} - 16.000\text{ N}\cdot\text{m}}{236.20\text{ N}} = -0.00908\text{ m} = -9.08\text{ mm}$$
>
> **Step 4. Slipping and tipping checks**
> $$F_{\max} = \mu_s N_C = (0.3)(236.20\text{ N}) = 70.86\text{ N}$$
> Since $F = 69.28\text{ N} \le 70.86\text{ N}$, the crate does not slip. Since $|x| = 9.08\text{ mm} < 400\text{ mm}$, the crate does not tip.
>
> > [!success] Answer
> > Equilibrium is maintained ($F = 69.3\text{ N} < 70.9\text{ N}$, $N_C = 236.2\text{ N}$, $x = -9.08\text{ mm}$).

> [!example] Worked Example 2. Tipping versus slipping load on a tall block (DAY 19 Lecture #17 / Take-Home #21)
> A horizontal force $P$ acts at the top of a $30\text{-kg}$ block having a width of $25\text{ cm}$ and a height of $50\text{ cm}$. If the coefficient of static friction between the block and the plane is $\mu_s = 0.33$, what is the value of $P$ for motion to impend *(DAY 19 Lecture #17; Take-Home #21)*?
>
> **Basis.** The options are in `kg` ($\text{kgf}$), so retain $W = 30\text{ kgf}$ directly. Evaluate both candidate modes (impending slip and impending tip about the leading bottom edge) and take the smaller $P$.
>
> **Step 1. Force required for impending slipping**
> $$P_{\text{slip}} = \mu_s N = \mu_s W$$
> $$P_{\text{slip}} = (0.33)(30\text{ kgf}) = 9.90\text{ kgf}$$
>
> **Step 2. Force required for impending tipping about the front edge**
> $$P_{\text{tip}} h = W \left(\frac{b}{2}\right)$$
> $$P_{\text{tip}}(50\text{ cm}) = (30\text{ kgf})\left(\frac{25\text{ cm}}{2}\right)$$
> $$P_{\text{tip}} = \frac{(30\text{ kgf})(12.5\text{ cm})}{50\text{ cm}} = 7.50\text{ kgf}$$
>
> **Step 3. Select governing failure mode**
> Since $P_{\text{tip}} = 7.50\text{ kgf} < P_{\text{slip}} = 9.90\text{ kgf}$, the block tips before it slides.
>
> > [!success] Answer
> > $P = 7.5\text{ kgf}$ (Option C).

> [!example] Worked Example 3. Angle of repose on a tilted bed (Hibbeler Example 8.2)
> When the bed of a dump truck is raised to $\theta = 25^\circ$, a vending machine ($b/2 = 1.5\text{ ft}$, center of gravity $G$ at height $h = 2.5\text{ ft}$ above the bed) begins to slide off. Determine the coefficient of static friction $\mu_s$ and verify that slipping precedes tipping *(Hibbeler p. 411)*.
>
> **Basis.** Set $x'$ down the incline and $y'$ normal to the bed; apply $F_s = \mu_s N$ at impending slip.
>
> **Step 1. Equilibrium parallel and perpendicular to the bed**
> $$\sum F_{x'} = 0: \quad W\sin 25^\circ - F_s = 0 \implies F_s = W\sin 25^\circ$$
> $$\sum F_{y'} = 0: \quad N - W\cos 25^\circ = 0 \implies N = W\cos 25^\circ$$
>
> **Step 2. Coefficient of static friction**
> $$\mu_s = \frac{F_s}{N} = \frac{W\sin 25^\circ}{W\cos 25^\circ} = \tan 25^\circ = 0.4663$$
>
> **Step 3. Tipping check ($\sum M_O = 0$ about bottom centerline)**
> $$-W\sin 25^\circ(2.5\text{ ft}) + N x = 0$$
> $$x = (2.5\text{ ft})\frac{W\sin 25^\circ}{W\cos 25^\circ} = (2.5\text{ ft})\tan 25^\circ = 1.166\text{ ft}$$
> Since $x = 1.166\text{ ft} < 1.5\text{ ft}$, the vending machine slips before it tips.
>
> > [!success] Answer
> > $\mu_s = 0.466$ ($x = 1.17\text{ ft} < 1.5\text{ ft}$, slip governs).

> [!example] Worked Example 4. Inclined-plane block problems from the board set (DAY 19 Lecture #16, #18; Take-Home #16, #25, #68)
> Solve the five standard inclined-plane configurations at $\theta = 30^\circ$ *(DAY 19 Lecture #16, #18; Take-Home #16, #25, #68)*:
> - **(a) Horizontal force up the plane (Lecture #16 / Take-Home #60):** A $500\text{-kg}$ block rests on a $30^\circ$ incline with $\mu_s = 0.30$. Find the horizontal force $P$ required to start the block up the plane.
> - **(b) Parallel force up the plane, $\mu_s$ vs. $\mu_k$ (Lecture #18 / Take-Home #22):** A $250\text{-lb}$ block starts from rest on a $30^\circ$ incline with $\mu_k = 0.30$ and $\mu_s = 0.40$. Find the force parallel to the plane required to start it moving up.
> - **(c) Parallel force up the plane, SI (Take-Home #25 / #66):** A $250\text{-N}$ block rests on a $30^\circ$ incline with $\mu_s = 0.30$. Find the force $P$ parallel to the plane to start it moving up.
> - **(d) Horizontal force to prevent sliding down (Take-Home #16):** A $600\text{-N}$ block rests on a $30^\circ$ incline with angle of friction $\phi_s = 15^\circ$. Find the horizontal force $P$ needed to prevent sliding down.
> - **(e) Finding $\mu_s$ from horizontal push (Take-Home #68):** A $200\text{-lb}$ block has impending motion up a $30^\circ$ incline under a horizontal force $P = 400\text{ lb}$. Find $\mu_s$.
>
> **Basis.** Resolve forces parallel ($x'$) and perpendicular ($y'$) to the incline with $F_s = \mu_s N$ directed opposite to impending motion. For part (a), retain `kgf` to match the printed options.
>
> **Part (a): Horizontal force up the $30^\circ$ plane (DAY 19 Lecture #16 / Take-Home #60)**
> $$N = W\cos 30^\circ + P\sin 30^\circ$$
> $$P\cos 30^\circ = W\sin 30^\circ + \mu_s(W\cos 30^\circ + P\sin 30^\circ)$$
> $$P = W\frac{\sin 30^\circ + \mu_s\cos 30^\circ}{\cos 30^\circ - \mu_s\sin 30^\circ} = (500\text{ kgf})\frac{\sin 30^\circ + (0.30)\cos 30^\circ}{\cos 30^\circ - (0.30)\sin 30^\circ}$$
> $$P = (500\text{ kgf})\frac{0.5000 + 0.2598}{0.8660 - 0.1500} = (500\text{ kgf})\frac{0.7598}{0.7160} = 530.57\text{ kgf}$$
>
> **Part (b): Force parallel to plane to start motion (DAY 19 Lecture #18 / Take-Home #22)**
> Starting motion from rest is governed by $\mu_s = 0.40$ ($\mu_k = 0.30$ is a distractor):
> $$P = W(\sin 30^\circ + \mu_s\cos 30^\circ) = (250\text{ lbf})\bigl(0.5000 + (0.40)(0.8660)\bigr)$$
> $$P = (250\text{ lbf})(0.8464) = 211.60\text{ lbf}$$
>
> **Part (c): Force parallel to plane in $\text{N}$ (DAY 19 Take-Home #25 / #66)**
> $$P = W(\sin 30^\circ + \mu_s\cos 30^\circ) = (250\text{ N})\bigl(0.5000 + (0.30)(0.8660)\bigr)$$
> $$P = (250\text{ N})(0.7598) = 189.95\text{ N}$$
>
> **Part (d): Horizontal force preventing downward slip via friction angle (DAY 19 Take-Home #16)**
> Because impending motion is down the incline, the contact resultant $R_s$ tilts by $\phi_s = 15^\circ$ back toward the vertical, making angle $\theta - \phi_s = 30^\circ - 15^\circ = 15^\circ$ with the vertical. Three concurrent forces ($W, P, R_s$) give:
> $$P = W\tan(\theta - \phi_s) = (600\text{ N})\tan(30^\circ - 15^\circ) = (600\text{ N})\tan 15^\circ = 160.77\text{ N}$$
> *(Matches Option B, $160.75\text{ N}$ within four-digit trig rounding.)*[^th16-rounding]
>
> **Part (e): Coefficient of static friction from horizontal force (DAY 19 Take-Home #68)**
> $$F_s = P\cos 30^\circ - W\sin 30^\circ = (400\text{ lbf})(0.8660) - (200\text{ lbf})(0.5000) = 246.41\text{ lbf}$$
> $$N = W\cos 30^\circ + P\sin 30^\circ = (200\text{ lbf})(0.8660) + (400\text{ lbf})(0.5000) = 373.21\text{ lbf}$$
> $$\mu_s = \frac{F_s}{N} = \frac{246.41\text{ lbf}}{373.21\text{ lbf}} = 0.6603$$
>
> > [!success] Answer
> > **(a)** $530.57\text{ kgf}$ (Option C); **(b)** $211.6\text{ lbf}$ (Option D); **(c)** $189.95\text{ N}$ (Option D); **(d)** $160.8\text{ N}$ (Option B, $160.75\text{ N}$); **(e)** $\mu_s = 0.66$ (Option A).

> [!example] Worked Example 5. Ladder equilibrium against smooth and rough walls (Hibbeler Example 8.3; DAY 19 Lecture #19 / Take-Home #54 and #31)
> - **(a) Smooth wall, find inclination $\theta$ (Hibbeler Example 8.3):** A uniform $10\text{-kg}$ ladder of length $4\text{ m}$ rests against a smooth wall at $B$ and a rough floor at $A$ ($\mu_s = 0.3$). Find the minimum angle $\theta$ from the floor and $N_B$ on the verge of slipping *(Hibbeler p. 412)*.
> - **(b) Rough wall, find floor $\mu_A$ (DAY 19 Lecture #19 / Take-Home #54):** A uniform $4\text{-m}$ ladder weighing $200\text{ N}$ makes $30^\circ$ with the vertical wall at $B$ ($\mu_B = 0.20$), and slipping impends when an $800\text{-N}$ man climbs $3\text{ m}$ from the lower end $A$; find $\mu_A$ at the floor *(DAY 19 Lecture #19; Take-Home #54)*.[^lec19-typo]
> - **(c) Smooth wall, find maximum climb distance (DAY 19 Take-Home #31):** A homogeneous $18\text{-ft}$ ladder weighing $120\text{ lbf}$ rests against a smooth wall at $70^\circ$ with the floor ($\mu_A = 0.25$). How far up the ladder can a $180\text{-lbf}$ man walk before it slips *(DAY 19 Take-Home #31)*?
>
> **Basis.** At impending slip, the foot $A$ tends to slide outward (away from the wall), so $F_A$ acts toward the wall; the top $B$ tends to slide downward, so $F_B$ acts upward along the wall.
>
> **Part (a): Smooth wall ($\mu_B = 0$), Hibbeler Example 8.3**
> $$\sum F_y = 0: \quad N_A - (10\text{ kg})(9.81\text{ m/s}^2) = 0 \implies N_A = 98.10\text{ N}$$
> $$F_A = \mu_s N_A = (0.3)(98.10\text{ N}) = 29.43\text{ N}$$
> $$\sum F_x = 0: \quad 29.43\text{ N} - N_B = 0 \implies N_B = 29.43\text{ N}$$
> $$\sum M_A = 0: \quad (29.43\text{ N})(4\text{ m})\sin\theta - (98.10\text{ N})(2\text{ m})\cos\theta = 0$$
> $$\tan\theta = \frac{(98.10\text{ N})(2\text{ m})}{(29.43\text{ N})(4\text{ m})} = 1.6667 \implies \theta = 59.04^\circ$$
>
> **Part (b): Rough wall ($\mu_B = 0.20$, $30^\circ$ with vertical wall), DAY 19 Lecture #19 / Take-Home #54**
> Let $N_A, F_A$ act at floor $A$, and $N_B$ (horizontal left) with $F_B = 0.20 N_B$ (upward) act at wall $B$. Sum moments about $A$ to find $N_B$ directly:
> $$\sum M_A = 0: \quad N_B(4\text{ m}\cos 30^\circ) + 0.20 N_B(4\text{ m}\sin 30^\circ) = (200\text{ N})(2\text{ m}\sin 30^\circ) + (800\text{ N})(3\text{ m}\sin 30^\circ)$$
> $$N_B\bigl(3.4641\text{ m} + 0.4000\text{ m}\bigr) = 200.0\text{ N}\cdot\text{m} + 1200.0\text{ N}\cdot\text{m}$$
> $$N_B = \frac{1400.0\text{ N}\cdot\text{m}}{3.8641\text{ m}} = 362.31\text{ N}$$
> $$\sum F_x = 0: \quad F_A = N_B = 362.31\text{ N}$$
> $$\sum F_y = 0: \quad N_A = 200\text{ N} + 800\text{ N} - (0.20)(362.31\text{ N}) = 927.54\text{ N}$$
> $$\mu_A = \frac{F_A}{N_A} = \frac{362.31\text{ N}}{927.54\text{ N}} = 0.3906$$
>
> **Part (c): Maximum climb distance $d$ along ladder, DAY 19 Take-Home #31**
> $$\sum F_y = 0: \quad N_A = 120\text{ lbf} + 180\text{ lbf} = 300.0\text{ lbf}$$
> $$F_A = N_B = \mu_A N_A = (0.25)(300.0\text{ lbf}) = 75.0\text{ lbf}$$
> $$\sum M_A = 0: \quad (75.0\text{ lbf})(18\text{ ft})\sin 70^\circ = (120\text{ lbf})(9\text{ ft})\cos 70^\circ + (180\text{ lbf})(d)\cos 70^\circ$$
> $$1268.6\text{ lbf}\cdot\text{ft} = 369.38\text{ lbf}\cdot\text{ft} + (61.564\text{ lbf})d$$
> $$d = \frac{1268.6\text{ lbf}\cdot\text{ft} - 369.38\text{ lbf}\cdot\text{ft}}{61.564\text{ lbf}} = 14.61\text{ ft}$$
>
> > [!success] Answer
> > **(a)** $N_B = 29.4\text{ N}$, $\theta = 59.0^\circ$; **(b)** $\mu_A = 0.39$ (Option A); **(c)** $d = 14.6\text{ ft}$ (Option C).

> [!example] Worked Example 6. Multi-body systems with impending motion at one contact (Hibbeler Examples 8.4 and 8.5)
> - **(a) Post under a loaded beam (Hibbeler Example 8.4):** A $4\text{-m}$ horizontal beam $AB$ is pinned at $A$, carries a $200\text{ N/m}$ uniform load ($800\text{ N}$ total at $2\text{ m}$), and rests at $B$ on a $1\text{-m}$-tall post $BC$. Pull force $P$ acts horizontally on post $BC$ at $0.25\text{ m}$ above floor $C$. With $\mu_B = 0.2$ and $\mu_C = 0.5$, find $P$ to pull the post out *(Hibbeler p. 413)*.
> - **(b) Linked blocks (Hibbeler Example 8.5):** Blocks $A$ ($3\text{ kg}$) and $B$ ($9\text{ kg}$) are joined by weightless $30^\circ$-to-vertical link $AC$ and horizontal link $BC$ meeting at pin $C$, where vertical downward force $P$ acts. If $\mu_s = 0.3$ at both floors, find the largest $P$ without movement *(Hibbeler p. 414)*.
>
> **Basis.** Test each candidate slip location and select the valid solution requiring the smaller $P$ (or satisfying $F \le \mu_s N$ at the remaining contact).
>
> **Part (a): Post $BC$ under beam $AB$ (Hibbeler Example 8.4)**
> Moment equilibrium on beam $AB$ about pin $A$ gives $(N_B)(4\text{ m}) = (800\text{ N})(2\text{ m}) \implies N_B = 400\text{ N}$. For post $BC$:
> $$\sum F_y = 0 \implies N_C = 400\text{ N}; \quad \sum F_x = 0 \implies P - F_B - F_C = 0; \quad \sum M_C = 0 \implies -P(0.25\text{ m}) + F_B(1\text{ m}) = 0$$
> *Test Case 1 (slip at $B$):* $F_B = (0.2)(400\text{ N}) = 80\text{ N}$, giving $P = 320\text{ N}$ and $F_C = 240\text{ N} > \mu_C N_C = 200\text{ N}$ (impossible).
> *Test Case 2 (slip at $C$):* $F_C = (0.5)(400\text{ N}) = 200\text{ N}$. Since $F_B = 0.25 P$:
> $$P - 0.25 P - 200\text{ N} = 0 \implies P = \frac{200\text{ N}}{0.75} = 266.67\text{ N}$$
> Check $B$: $F_B = (0.25)(266.67\text{ N}) = 66.67\text{ N} \le 80\text{ N}$ (valid).
>
> **Part (b): Linked blocks $A$ and $B$ (Hibbeler Example 8.5)**
> From pin $C$ equilibrium ($\sum F_y = 0$, $\sum F_x = 0$):
> $$F_{AC} = \frac{P}{\cos 30^\circ} = 1.1547 P, \qquad F_{BC} = P\tan 30^\circ = 0.5774 P$$
> On block $A$ ($W_A = 29.43\text{ N}$): $F_A = 0.5774 P$ and $N_A = P + 29.43\text{ N}$. On block $B$ ($W_B = 88.29\text{ N}$): $F_B = 0.5774 P$ and $N_B = 88.29\text{ N}$. Assuming block $A$ slips first ($F_A = 0.3 N_A$):
> $$0.5774 P = 0.3(P + 29.43\text{ N}) \implies P = \frac{(0.3)(29.43\text{ N})}{0.5774 - 0.3} = 31.83\text{ N}$$
> Check block $B$: $F_B = (0.5774)(31.83\text{ N}) = 18.38\text{ N} \le (F_B)_{\max} = (0.3)(88.29\text{ N}) = 26.49\text{ N}$ (valid).
>
> > [!success] Answer
> > **(a)** $P = 267\text{ N}$ (post slips at $C$); **(b)** $P = 31.8\text{ N}$ (block $A$ slips first).

---

## 2. Wedges

### 2.1 Wedge mechanics and self-locking

A **wedge** is a simple inclined-plane machine used to transform a moderate driving force $P$ into much larger normal forces directed nearly perpendicular to the motion, or to adjust heavy loads by small vertical increments *(Hibbeler p. 430)*.

> [!info] Wedge equilibrium and self-locking
> Separating the wedge and the supported body produces two free-body diagrams coupled by equal-and-opposite normal and friction forces ($N_2, F_2$) along the inclined interface. Because neither the block nor the wedge normally tips, force equilibrium alone ($\sum F_x = 0, \sum F_y = 0$ on each body) plus $F = \mu_s N$ at sliding surfaces solves the seven force unknowns *(Hibbeler p. 430)*.
>
> A wedge is **self-locking** if, upon removing the driving force ($P = 0$), friction forces hold the supported load in place without the wedge backing out *(Hibbeler p. 430)*.

When **raising** a load, friction forces on all sliding faces oppose the wedge moving inward and the block moving upward. When **lowering** or pulling out a wedge, all friction arrows reverse direction to oppose the reverse impending motion *(Hibbeler pp. 430–431)*.

> [!tip] Quick fact
> For a thin wedge of angle $\theta$ clamped between two surfaces with static friction angle $\phi_s = \tan^{-1}\mu_s$ on both faces, the wedge remains self-locking whenever $\theta \le 2\phi_s$ (derived from resultant-force collinearity across the two faces). If $P$ required to pull the wedge out is positive, the wedge is self-locking.

![[stat-6-02.png|480]]
*(a) Wedge lifting block $W$ against a vertical wall alongside (b) the wedge free-body diagram and (c) the block free-body diagram showing opposing interface forces $N_2$ and $F_2$ and impending-motion friction senses (based on Hibbeler Fig. 8–12, p. 430).*

> [!example] Worked Example 7. Force to pull out a self-locking wedge (Hibbeler Example 8.6)
> A uniform $500\text{-kg}$ stone of length $1\text{ m}$ is held horizontally at point $A$ on the left and supported at the right end $B$ by a $7^\circ$ wedge resting on a floor at $C$. With $\mu_s = 0.3$ at the wedge contacts and no slip at $A$, determine the minimum horizontal force $P$ needed to pull the wedge out to the right *(Hibbeler p. 431)*.
>
> **Basis.** Stone weight $W = (500\text{ kg})(9.81\text{ m/s}^2) = 4905\text{ N}$ acts at $0.5\text{ m}$ from $A$. Because the wedge moves right, $F_B = 0.3 N_B$ and $F_C = 0.3 N_C$ act to the left on the wedge; on the stone at $B$, $0.3 N_B$ acts up the $7^\circ$ incline to the right.
>
> **Step 1. Find $N_B$ from moment equilibrium on the stone about hinge contact $A$ ($\sum M_A = 0$)**
> $$-(4905\text{ N})(0.5\text{ m}) + (N_B\cos 7^\circ)(1\text{ m}) + (0.3 N_B\sin 7^\circ)(1\text{ m}) = 0$$
> $$N_B(\cos 7^\circ + 0.3\sin 7^\circ) = 2452.5\text{ N}$$
> $$N_B = \frac{2452.5\text{ N}}{0.99255 + 0.03656} = 2383.13\text{ N}$$
>
> **Step 2. Vertical equilibrium on the wedge ($\sum F_y = 0$)**
> $$N_C - (2383.13\text{ N})\cos 7^\circ - 0.3(2383.13\text{ N})\sin 7^\circ = 0$$
> $$N_C = 2365.37\text{ N} + 87.13\text{ N} = 2452.50\text{ N}$$
>
> **Step 3. Horizontal equilibrium on the wedge ($\sum F_x = 0$)**
> $$(2383.13\text{ N})\sin 7^\circ - 0.3(2383.13\text{ N})\cos 7^\circ + P - 0.3(2452.50\text{ N}) = 0$$
> $$290.43\text{ N} - 709.61\text{ N} + P - 735.75\text{ N} = 0$$
> $$P = 1154.93\text{ N} = 1.155\text{ kN}$$
>
> > [!success] Answer
> > $P = 1.15\text{ kN}$ (positive $P$ confirms the wedge is self-locking under $P = 0$).

---

## 3. Square-threaded screws

### 3.1 Unraveled-thread model and raising torque

Square-threaded power screws transmit heavy axial loads in screw jacks, vises and clamps *(Hibbeler p. 432)*. Unwrapping one complete revolution of the helical thread produces a right triangle of horizontal base $2\pi r$ (mean circumference) and vertical rise $l$ (**lead**, the axial advance per revolution) *(Hibbeler p. 432)*.

> [!info] Lead angle ($\theta$) and square-thread raising torque ($M$)
> For a square-threaded screw of mean radius $r = d_m/2$, lead $l$, axial load $W$, and static friction angle $\phi_s = \tan^{-1}\mu_s$:
>
> $$\theta = \tan^{-1}\!\left(\frac{l}{2\pi r}\right), \qquad M = rW\tan(\theta + \phi_s)$$
>
> Units: $r, l$ in $\text{m}$ ($\text{mm}$, $\text{in.}$); $W$ in $\text{N}$ ($\text{lbf}$); $M$ in $\text{N}\cdot\text{m}$ ($\text{lbf}\cdot\text{in.}$)
>
> *(Hibbeler p. 432)*

In the unraveled-block free-body diagram, the applied torsional moment $M$ is equivalent to a horizontal push $M/r$, while the groove reaction $\mathbf{R}$ tilts by $\phi_s$ behind the surface normal so that $\mathbf{R}$ sits at angle $\theta + \phi_s$ from the vertical *(Hibbeler pp. 432–433)*.

### 3.2 Self-locking condition and lowering torque

If the applied moment is removed, friction reverses to oppose downward unwinding. The screw is **self-locking** when friction alone holds the load stationary without unwinding *(Hibbeler p. 433)*:

$$\phi_s \ge \theta \quad (\text{equivalently, } \mu_s \ge \frac{l}{2\pi r})$$

Depending on whether the screw is non-self-locking or self-locking, downward impending motion takes two distinct torque equations *(Hibbeler p. 433)*:

1. **Non-self-locking screw ($\theta > \phi_s$):** A restraining moment $M'$ must be applied in the raising sense to prevent the screw from unwinding under $W$:
   $$M' = rW\tan(\theta - \phi_s)$$
2. **Self-locking screw ($\phi_s > \theta$):** A reverse moment $M''$ must be applied in the lowering direction to wind the screw downward:
   $$M'' = rW\tan(\phi_s - \theta)$$

For steady rotation rather than impending motion, replace $\phi_s$ with $\phi_k = \tan^{-1}\mu_k$ *(Hibbeler p. 433)*.

> [!tip] Quick fact
> - Single-start screws have lead equal to pitch ($l = p$); multi-start screws have $l = n p$, where $n$ is the number of starts.
> - Self-locking fails as soon as $\mu_s < \tan\theta = l/(2\pi r)$, which is why low-friction ball screws require an external brake to hold vertical loads.

![[stat-6-03.png|480]]
*(a) Square-thread helix unwrapped over one turn ($2\pi r$ base, lead $l$, lead angle $\theta$), paired with unwrapped-block FBDs for (b) raising ($M = rW\tan(\theta+\phi_s)$) and (c) lowering a self-locking screw ($M'' = rW\tan(\phi_s-\theta)$) (based on Hibbeler Figs. 8–14 and 8–16, pp. 432–433).*

> [!example] Worked Example 8. Double-screw turnbuckle torque (Hibbeler Example 8.7)
> A turnbuckle has square threads with mean radius $r = 5\text{ mm}$, lead $l = 2\text{ mm}$, and $\mu_s = 0.25$. Determine the moment $M$ required to draw the two $2\text{-kN}$ tension rods closer together, and check whether the turnbuckle is self-locking *(Hibbeler p. 434)*.
>
> **Basis.** Both right-hand and left-hand threaded ends resist turning under $W = 2000\text{ N}$, so the required torque doubles that of a single screw: $M = 2[rW\tan(\theta + \phi_s)]$.
>
> **Step 1. Lead angle $\theta$ and static friction angle $\phi_s$**
> $$\theta = \tan^{-1}\!\left(\frac{2\text{ mm}}{2\pi(5\text{ mm})}\right) = 3.643^\circ$$
> $$\phi_s = \tan^{-1}(0.25) = 14.036^\circ$$
>
> **Step 2. Required tightening moment $M$**
> $$M = 2\bigl[(5\text{ mm})(2000\text{ N})\tan(3.643^\circ + 14.036^\circ)\bigr]$$
> $$M = (20\,000\text{ N}\cdot\text{mm})\tan(17.679^\circ) = 6374.7\text{ N}\cdot\text{mm} = 6.375\text{ N}\cdot\text{m}$$
>
> **Step 3. Self-locking check**
> Since $\phi_s = 14.04^\circ > \theta = 3.64^\circ$, the turnbuckle will not unscrew when $M$ is removed.
>
> > [!success] Answer
> > $M = 6.37\text{ N}\cdot\text{m}$; the turnbuckle is self-locking.

---

## 4. Flat belt friction and band drives

### 4.1 Differential belt element and the belt-friction equation

When a flat belt, rope, or brake band wraps over a fixed curved drum or post across a contact angle $\beta$ (in **radians**), friction along the arc causes belt tension to increase exponentially from the slack side to the tight side *(Hibbeler pp. 439–440)*. On a differential element of arc $d\theta$, radial equilibrium gives $dN = T\,d\theta$ and tangential equilibrium gives $dT = \mu\,dN = \mu T\,d\theta$, which integrates from $T_1$ ($\theta = 0$) to $T_2$ ($\theta = \beta$) *(Hibbeler pp. 439–440)*:

$$\int_{T_1}^{T_2} \frac{dT}{T} = \mu \int_0^\beta d\theta \implies \ln\!\left(\frac{T_2}{T_1}\right) = \mu\beta \implies T_2 = T_1 e^{\mu\beta}$$

> [!info] Flat belt friction equation
> At impending slip or steady slipping of a flat belt over a curved surface:
>
> $$T_2 = T_1 e^{\mu\beta} \qquad \text{(with } T_2 > T_1\text{)}$$
>
> where $T_2$ is the tight-side tension (in the direction of impending belt motion relative to the drum), $T_1$ is the slack-side tension, $\mu$ is $\mu_s$ or $\mu_k$, and $\beta$ is the total contact wrap angle in **radians** ($\beta = 2\pi \times \text{turns}$).
>
> Units: $T_1, T_2$ in $\text{N}$ ($\text{lbf}$); $\beta$ in $\text{rad}$; $\mu$ dimensionless
>
> *(Hibbeler p. 440)*

> [!warning] Convention split: Hibbeler vs. Capote & Mandawe subscripts ($T_1$ and $T_2$)
> - **Hibbeler (14th ed., p. 440):** $T_2 = T_1 e^{\mu\beta}$, where **$T_2$ is the tight side** and $T_1$ is the slack side ($T_2 > T_1$).
> - **Capote & Mandawe (p. 344):** $\ln(T_1/T_2) = \mu\beta$, where **$T_1$ is the tight side** and $T_2$ is the slack side ($T_1 > T_2$).
>
> Always anchor the formula physically as $T_{\text{tight}} = T_{\text{slack}} e^{\mu\beta}$ rather than memorizing which number is $1$ or $2$.

> [!tip] Quick fact
> - Belt friction $T_2/T_1 = e^{\mu\beta}$ is **independent of the drum radius $r$** and depends only on $\mu$ and the wrap angle $\beta$ in radians *(Hibbeler p. 440)*.
> - For a grooved **V-belt** with groove included angle $\alpha$, wedging increases normal pressure and modifies the equation to $T_2 = T_1 e^{\mu\beta / \sin(\alpha/2)}$ *(Hibbeler Prob. 8–98, p. 445)*.
> - For a rotating belt drive transmitting net torque $\tau$ on a pulley of radius $r$, $\tau = (T_{\text{tight}} - T_{\text{slack}})r$ *(DAY 19 Take-Home #15)*.

![[stat-6-04.png|480]]
*(a) Flat belt over a fixed drum with wrap angle $\beta$ in radians showing tight-side tension $T_2$ in the impending-motion direction and slack-side tension $T_1$, alongside (b) the differential element $ds = r\,d\theta$ that yields $dT/T = \mu\,d\theta$ (based on Hibbeler Fig. 8–18, p. 439).*

> [!example] Worked Example 9. Two fixed drums and a free pulley (Hibbeler Example 8.8)
> A cord with maximum allowable tension $500\text{ N}$ passes over fixed drum $B$ (wrap angle $135^\circ$), under a frictionless free pulley $A$, and over fixed drum $C$ (wrap angle $135^\circ$) to lift a cylinder of mass $m$. With $\mu_s = 0.25$ at $B$ and $C$, find the largest mass $m$ that can be lifted *(Hibbeler p. 441)*.
>
> **Basis.** Lifting moves the cord toward the pulled end $D$, so tension decreases in steps across drum $B$, stays constant across free pulley $A$, and decreases again across drum $C$ to $W = mg$.
>
> **Step 1. Contact angle in radians and exponential factor**
> $$\beta = 135^\circ \left(\frac{\pi\text{ rad}}{180^\circ}\right) = \frac{3\pi}{4}\text{ rad} = 2.3562\text{ rad}$$
> $$e^{\mu_s\beta} = e^{(0.25)(3\pi/4)} = 1.8023$$
>
> **Step 2. Tension drop across drum $B$ and free pulley $A$**
> $$T_1 = \frac{T_{\max}}{e^{\mu_s\beta}} = \frac{500\text{ N}}{1.8023} = 277.43\text{ N}$$
> Across frictionless pulley $A$, tension remains $277.43\text{ N}$.
>
> **Step 3. Tension drop across drum $C$ and maximum mass $m$**
> $$W = \frac{277.43\text{ N}}{1.8023} = 153.93\text{ N}$$
> $$m = \frac{W}{g} = \frac{153.93\text{ N}}{9.81\text{ m/s}^2} = 15.69\text{ kg}$$
>
> > [!success] Answer
> > $m = 15.7\text{ kg}$.

> [!example] Worked Example 10. Capstan turns, raising over a drum, and pulley torque (DAY 19 Lecture #20; Take-Home #15, #55, #64, #84)
> Solve these four board-style belt and rope friction problems *(DAY 19 Lecture #20; Take-Home #15, #55, #64, #84)*:
> - **(a) Four turns on a post (Lecture #20 / Take-Home #55):** Four turns of rope around a horizontal post hold a $1000\text{-lbf}$ weight with a $10\text{-lbf}$ pull. Find $\mu$.
> - **(b) Number of turns around a tree trunk (Take-Home #84):** Find the turns needed to support an $800\text{-N}$ man with a $10\text{-N}$ force when $\mu = 0.30$.
> - **(c) Raising over a drum (Take-Home #64):** A $400\text{-N}$ load hangs from a rope over a drum ($\mu = 0.25$, contact angle $150^\circ$). Find the force needed to raise the load.
> - **(d) Belt drive torque and tension ratio (Take-Home #15):** A $10\text{-in.}$-diameter pulley transmits a net torque of $250\text{ ft}\cdot\text{lb}$ with a tight-to-slack tension ratio of $4:1$. Find the tight-side tension.[^th15-prompt]
>
> **Basis.** Convert turns to radians via $\beta = 2\pi n$ and degrees to radians via $\beta = \theta(\pi/180^\circ)$; set $T_{\text{tight}} > T_{\text{slack}}$ according to motion direction.
>
> **Part (a): Four turns around post (DAY 19 Lecture #20 / Take-Home #55)**
> $$\beta = 4\text{ turns} \times 2\pi\text{ rad/turn} = 8\pi\text{ rad} = 25.133\text{ rad}$$
> $$\mu = \frac{\ln(T_{\text{tight}}/T_{\text{slack}})}{\beta} = \frac{\ln(1000\text{ lbf}/10\text{ lbf})}{25.133\text{ rad}} = \frac{4.6052}{25.133\text{ rad}} = 0.1832$$
>
> **Part (b): Turns required on tree trunk (DAY 19 Take-Home #84)**
> $$\beta = \frac{\ln(T_{\text{tight}}/T_{\text{slack}})}{\mu} = \frac{\ln(800\text{ N}/10\text{ N})}{0.30} = \frac{4.3820}{0.30} = 14.607\text{ rad}$$
> $$n = \frac{\beta}{2\pi} = \frac{14.607\text{ rad}}{2\pi\text{ rad/turn}} = 2.325\text{ turns}$$
>
> **Part (c): Force to raise a $400\text{-N}$ load (DAY 19 Take-Home #64)**
> Raising pulls against the $400\text{-N}$ weight, so $T_{\text{tight}} = T$ and $T_{\text{slack}} = 400\text{ N}$:
> $$\beta = 150^\circ\left(\frac{\pi\text{ rad}}{180^\circ}\right) = 2.6180\text{ rad}$$
> $$T = (400\text{ N})e^{(0.25)(2.6180)} = (400\text{ N})(1.9242) = 769.67\text{ N}$$
>
> **Part (d): Tight-side tension from pulley torque (DAY 19 Take-Home #15)**
> $$r = \frac{10\text{ in.}}{2} = 5\text{ in.} = \frac{5}{12}\text{ ft}$$
> $$T_{\text{tight}} - T_{\text{slack}} = \frac{\tau}{r} = \frac{250\text{ ft}\cdot\text{lb}}{5/12\text{ ft}} = 600\text{ lbf}$$
> Using $T_{\text{tight}} = 4 T_{\text{slack}}$:
> $$4 T_{\text{slack}} - T_{\text{slack}} = 600\text{ lbf} \implies T_{\text{slack}} = 200\text{ lbf}$$
> $$T_{\text{tight}} = 4(200\text{ lbf}) = 800\text{ lbf}$$
>
> > [!success] Answer
> > **(a)** $\mu = 0.183$ (Option A); **(b)** $2.325\text{ turns}$ (Option D); **(c)** $T = 770\text{ N}$ (Option B); **(d)** $T_{\text{tight}} = 800\text{ lbf}$ (Option A).

---

## 5. Bearings and rolling resistance

### 5.1 Collar and pivot bearings

Pivot and collar bearings support an axial thrust load $P$ on a rotating shaft *(Hibbeler p. 447)*. When dry or partially lubricated, a differential area $dA = r\,d\theta\,dr$ carries normal force $dN = p\,dA$ and friction torque $dM = r(\mu_s dN)$ *(Hibbeler pp. 447–448)*.

For a **new, evenly seated bearing** with uniform normal pressure $p = P / \bigl[\pi(R_2^2 - R_1^2)\bigr]$, integrating $r\,dF$ from inner radius $R_1$ to outer radius $R_2$ gives *(Hibbeler p. 448)*:

$$M = \int_{R_1}^{R_2} \int_0^{2\pi} r \left[\frac{\mu_s P}{\pi(R_2^2 - R_1^2)}\right] r\,d\theta\,dr = \frac{2}{3}\mu_s P\left(\frac{R_2^3 - R_1^3}{R_2^2 - R_1^2}\right)$$

> [!info] Collar and pivot bearing friction torque (uniform pressure)
> - **Annular collar bearing ($R_1$ to $R_2$):**
> $$M = \frac{2}{3}\mu_s P\left(\frac{R_2^3 - R_1^3}{R_2^2 - R_1^2}\right)$$
> - **Solid circular pivot bearing ($R_1 = 0$, $R_2 = R$):**
> $$M = \frac{2}{3}\mu_s P R$$
>
> Units: $P$ in $\text{N}$ ($\text{lbf}$); $R, R_1, R_2$ in $\text{m}$ ($\text{ft}$); $M$ in $\text{N}\cdot\text{m}$ ($\text{lb}\cdot\text{ft}$)
>
> *(Hibbeler p. 448)*

> [!tip] Quick fact
> For steady rotation, substitute $\mu_k$ for $\mu_s$. If the normal pressure is **not** uniform (such as a worn bearing with uniform wear $p \propto 1/r$, or a prescribed distribution $p(r)$), integrate $dM = r\,\mu\,p\,dA$ directly after normalizing $p$ with $\int p\,dA = P$ *(Hibbeler p. 448)*.

### 5.2 Journal bearings and the friction circle

A **journal bearing** supports a lateral load $P$ on a shaft of radius $r$ *(Hibbeler p. 450)*. As torque $M$ rotates the shaft inside a loose, unlubricated housing, the contact point climbs up the housing wall until slipping occurs at angle $\phi_k = \tan^{-1}\mu_k$ *(Hibbeler p. 450)*. At steady rotation under vertical load $P$, the reaction $R = P$ acts vertically upward through the contact point at horizontal offset $r_f = r\sin\phi_k$ from the shaft center *(Hibbeler p. 450)*.

> [!info] Journal bearing friction circle and moment
> The dashed circle centered at the shaft axis of radius $r_f = r\sin\phi_k$ is the **friction circle**; the bearing reaction $\mathbf{R}$ is always tangent to this circle during rotation:
>
> $$r_f = r\sin\phi_k, \qquad M = R r \sin\phi_k$$
>
> When $\mu_k$ is small, $\sin\phi_k \approx \tan\phi_k = \mu_k$, giving the linear approximation:
>
> $$M \approx R r \mu_k$$
>
> Units: $R$ in $\text{N}$ ($\text{lbf}$); $r, r_f$ in $\text{m}$ ($\text{mm}, \text{in.}$); $M$ in $\text{N}\cdot\text{m}$ ($\text{lb}\cdot\text{ft}$)
>
> *(Hibbeler p. 450)*

### 5.3 Rolling resistance

When a hard cylinder of radius $r$ and weight $W$ rolls at constant speed over a deformable surface, compressing the material ahead of contact produces a leading deformation pressure resultant $\mathbf{N}_d$ larger than the trailing elastic-recovery resultant $\mathbf{N}_r$ *(Hibbeler p. 452)*. Their combined normal reaction $\mathbf{N} = \mathbf{N}_d + \mathbf{N}_r$ shifts forward by a small horizontal offset $a$ to a point $A$ ahead of the axle and tilts backward so its line of action passes through the axle center concurrently with $W$ and the horizontal driving force $P$ *(Hibbeler p. 452)*.

Summing moments about $A$ gives $Wa = P(r\cos\theta)$. Because surface deformation is tiny compared to $r$, $\cos\theta \approx 1$ *(Hibbeler p. 452)*:

> [!info] Rolling resistance force ($P$) and coefficient of rolling resistance ($a$)
> $$P \approx \frac{Wa}{r}$$
>
> where $a$ is the **coefficient of rolling resistance**, a forward contact-offset distance with units of **length** (not dimensionless). Typical values: $a \approx 0.5\text{ mm}$ for mild steel wheels on steel rails; $a \approx 0.1\text{ mm}$ for hardened steel ball bearings on steel.
>
> Units: $P, W$ in $\text{N}$ ($\text{lbf}$); $a$ and $r$ in matching length units ($\text{mm}$ or $\text{in.}$)
>
> *(Hibbeler pp. 452–453)*

> [!tip] Quick fact
> Because $a/r$ is typically two orders of magnitude smaller than $\mu_k$, rolling resistance $Wa/r$ is far smaller than sliding friction $\mu_k W$ *(Hibbeler p. 453)*. Always divide $Wa$ by the **radius** $r = D/2$, never the wheel diameter $D$.

![[stat-6-05.png|480]]
*(a) Annular collar bearing under axial load $P$ and torque $M$, (b) journal bearing with contact climb angle $\phi_k$ and friction circle $r_f = r\sin\phi_k$, and (c) rolling resistance showing forward normal-reaction offset $a$ and concurrent forces $W$, $P$ and $N$ (based on Hibbeler Figs. 8–20, 8–23, and 8–25, pp. 447, 450, 452).*

> [!example] Worked Example 11. Collar bearing under uniform pressure (Hibbeler Problem 8–107) and non-uniform bar pressure (Hibbeler Example 8.9)
> - **(a) Collar bearing (Hibbeler Prob. 8–107):** A collar bearing with inner radius $R_1 = 150\text{ mm}$ and outer radius $R_2 = 200\text{ mm}$ uniformly supports an axial load $P = 5\text{ kN}$. With $\mu_s = 0.3$, find the smallest torque $M$ to overcome friction *(Hibbeler p. 454)*.
> - **(b) Linearly varying pressure (Hibbeler Example 8.9):** A uniform $4\text{-lb}$ bar of total length $4\text{ ft}$ ($x \in [-2, 2]\text{ ft}$) rests on a floor where normal load intensity varies linearly from $w_0$ at $x = 0$ to $0$ at $x = \pm 2\text{ ft}$. With $\mu_s = 0.3$, find the couple moment $M$ required to rotate the bar *(Hibbeler p. 449)*.
>
> **Basis.** Use the closed-form collar integral when pressure is uniform; integrate $dM = x\mu_s w(x)\,dx$ from scratch when pressure varies.
>
> **Part (a): Annular collar bearing (Hibbeler Prob. 8–107)**
> $$M = \frac{2}{3}\mu_s P\left(\frac{R_2^3 - R_1^3}{R_2^2 - R_1^2}\right) = \frac{2}{3}(0.3)(5000\text{ N})\frac{(0.200\text{ m})^3 - (0.150\text{ m})^3}{(0.200\text{ m})^2 - (0.150\text{ m})^2}$$
> $$M = (1000\text{ N})\frac{0.008000\text{ m}^3 - 0.003375\text{ m}^3}{0.04000\text{ m}^2 - 0.02250\text{ m}^2} = (1000\text{ N})\frac{0.004625\text{ m}^3}{0.01750\text{ m}^2} = 264.29\text{ N}\cdot\text{m}$$
>
> **Part (b): Rotating bar with linear pressure (Hibbeler Example 8.9)**
> Vertical equilibrium over two symmetric triangular halves of base $2\text{ ft}$:
> $$-4\text{ lbf} + 2\left[\frac{1}{2}(2\text{ ft})w_0\right] = 0 \implies w_0 = 2\text{ lbf/ft}$$
> Thus $w(x) = 2\bigl(1 - x/(2\text{ ft})\bigr) = (2 - x)\text{ lbf/ft}$ on $0 \le x \le 2\text{ ft}$:
> $$M = 2\int_0^{2\text{ ft}} x\mu_s w(x)\,dx = 2(0.3)\int_0^{2} (2x - x^2)\,dx = 0.6\left[x^2 - \frac{x^3}{3}\right]_0^2$$
> $$M = 0.6\left(4 - \frac{8}{3}\right)\text{lb}\cdot\text{ft} = 0.6\left(\frac{4}{3}\right)\text{lb}\cdot\text{ft} = 0.800\text{ lb}\cdot\text{ft}$$
>
> > [!success] Answer
> > **(a)** $M = 264.3\text{ N}\cdot\text{m}$; **(b)** $M = 0.8\text{ lb}\cdot\text{ft}$.

> [!example] Worked Example 12. Journal bearing friction circle on a loose pulley (Hibbeler Example 8.10)
> A $100\text{-mm}$-diameter pulley ($R = 50\text{ mm}$) fits loosely on a $10\text{-mm}$-diameter shaft ($r = 5\text{ mm}$) with $\mu_s = 0.4$. Find the tension $T$ required to **(a)** raise and **(b)** lower a $100\text{-kg}$ block ($W = 981\text{ N}$) without belt slip on the pulley *(Hibbeler p. 451)*.
>
> **Basis.** Compare the small-angle approximation $r_f \approx r\mu_s$ with the exact friction circle radius $r_f = r\sin\phi_s$, and take moments about the instantaneous contact point on the friction circle.
>
> **Step 1. Friction circle radius ($r_f$)**
> *Approximate:* $r_f \approx r\mu_s = (5\text{ mm})(0.4) = 2.00\text{ mm}$.
> *Exact:* $\phi_s = \tan^{-1}(0.4) = 21.80^\circ$, so $r_f = (5\text{ mm})\sin 21.80^\circ = 1.857\text{ mm}$.
>
> **Step 2. Part (a) — Raising the block ($\sum M_{P_2} = 0$)**
> Friction shifts contact toward the rising-tension side $T$, reducing $T$'s moment arm to $R - r_f$ and increasing the load's moment arm to $R + r_f$:
> *Approximate:*
> $$(981\text{ N})(50\text{ mm} + 2.00\text{ mm}) - T(50\text{ mm} - 2.00\text{ mm}) = 0 \implies T = \frac{(981\text{ N})(52\text{ mm})}{48\text{ mm}} = 1062.8\text{ N}$$
> *Exact:*
> $$(981\text{ N})(50\text{ mm} + 1.857\text{ mm}) - T(50\text{ mm} - 1.857\text{ mm}) = 0 \implies T = \frac{(981\text{ N})(51.857\text{ mm})}{48.143\text{ mm}} = 1056.7\text{ N}$$
>
> **Step 3. Part (b) — Lowering the block ($\sum M_{P_3} = 0$)**
> Contact shifts toward the $981\text{-N}$ load side, giving $T$ the larger lever arm $R + r_f$:
> *Approximate:*
> $$(981\text{ N})(48\text{ mm}) - T(52\text{ mm}) = 0 \implies T = \frac{(981\text{ N})(48\text{ mm})}{52\text{ mm}} = 905.5\text{ N}$$
>
> > [!success] Answer
> > **(a)** $T = 1.06\text{ kN}$ ($1063\text{ N}$ approx., $1057\text{ N}$ exact); **(b)** $T = 906\text{ N}$ ($911\text{ N}$ exact).

> [!example] Worked Example 13. Rolling resistance on an incline and on a level road (Hibbeler Example 8.11; DAY 19 Take-Home #65)
> - **(a) Incline test (Hibbeler Example 8.11):** A $10\text{-kg}$ steel wheel of radius $r = 100\text{ mm}$ rolls down a soft-wood incline at constant velocity when $\theta = 1.2^\circ$. Find the coefficient of rolling resistance $a$ *(Hibbeler p. 453)*.
> - **(b) Level road (DAY 19 Take-Home #65):** A wheel $760\text{ mm}$ in diameter rolls on a concrete road carrying $W = 500\text{ N}$ with $a = 0.305\text{ mm}$. Find the horizontal force $P$ required to roll the wheel *(DAY 19 Take-Home #65)*.
>
> **Basis.** Sum moments about the leading contact point $A$ on the rolling surface; for a level surface use $P \approx Wa/r$ with $r = D/2$.
>
> **Part (a): Wheel rolling down a $1.2^\circ$ incline (Hibbeler Example 8.11)**
> Weight $W = (10\text{ kg})(9.81\text{ m/s}^2) = 98.1\text{ N}$. Summing moments about contact $A$ at offset $a$ ahead of the normal centerline:
> $$\sum M_A = 0: \quad -(98.1\cos 1.2^\circ\text{ N})(a) + (98.1\sin 1.2^\circ\text{ N})(100\cos 1.2^\circ\text{ mm}) = 0$$
> $$a = (100\text{ mm})\sin 1.2^\circ = 2.094\text{ mm}$$
>
> **Part (b): Wheel on concrete road (DAY 19 Take-Home #65)**
> $$r = \frac{D}{2} = \frac{760\text{ mm}}{2} = 380\text{ mm}$$
> $$P \approx \frac{Wa}{r} = \frac{(500\text{ N})(0.305\text{ mm})}{380\text{ mm}} = 0.4013\text{ N}$$
>
> > [!success] Answer
> > **(a)** $a = 2.09\text{ mm}$; **(b)** $P = 0.40\text{ N}$ (Option A).

---

## 6. Self-checks

> [!question]- 1. A $100\text{-N}$ uniform crate of width $b = 0.40\text{ m}$ rests on a floor with $\mu_s = 0.40$. Above what pull height $h$ does a horizontal force $P$ tip the crate before it slips?
> > [!success]- Answer
> > Slipping requires $P_{\text{slip}} = \mu_s W = 0.40(100\text{ N}) = 40\text{ N}$. Tipping about the front edge requires $P_{\text{tip}} h = W(b/2) = (100\text{ N})(0.20\text{ m}) = 20\text{ N}\cdot\text{m}$. Setting $P_{\text{tip}} < P_{\text{slip}}$ gives $20/h < 40$, so $h_{\text{crit}} = 0.50\text{ m}$. Above $0.50\text{ m}$, the crate tips before slipping.

> [!question]- 2. A block rests motionless on a rough $20^\circ$ incline with $\mu_s = 0.50$ and no other external force besides gravity and contact reactions. What is the friction force acting on the block?
> > [!success]- Answer
> > Equilibrium along the plane requires $F = W\sin 20^\circ = 0.342 W$. The maximum available static friction is $F_s = \mu_s W\cos 20^\circ = 0.470 W$. Because $F < F_s$, motion is **not** impending; the actual friction force is $0.342 W$, not $0.470 W$.

> [!question]- 3. A single-start square-threaded screw has mean radius $r = 10\text{ mm}$ and $\mu_s = 0.15$. What is the largest lead $l$ for which the screw remains self-locking?
> > [!success]- Answer
> > Self-locking requires $\phi_s \ge \theta$, or $\mu_s \ge l/(2\pi r)$. Thus $l_{\max} = 2\pi r \mu_s = 2\pi(10\text{ mm})(0.15) = 9.42\text{ mm}$.

> [!question]- 4. A rope makes $2$ full turns around a fixed post with $\mu_s = 0.25$. By what factor does $2$ turns multiply a holding pull? Does doubling the post diameter change that factor?
> > [!success]- Answer
> > With $\beta = 2(2\pi) = 4\pi\text{ rad}$, $T_2/T_1 = e^{0.25(4\pi)} = e^{\pi} = 23.14$. Doubling the post diameter does **not** change the factor because $T_2 = T_1 e^{\mu\beta}$ is independent of drum radius.

> [!question]- 5. Why does a solid circular pivot bearing of radius $R$ produce a smaller friction torque than an annular collar bearing of outer radius $R_2 = R$ and inner radius $R_1 > 0$ under the same axial load $P$ and $\mu_s$?
> > [!success]- Answer
> > For the same total load $P$, removing the inner core area ($0 \le r < R_1$) concentrates all normal force onto larger moment arms between $R_1$ and $R_2$. Evaluating $(R_2^3 - R_1^3)/(R_2^2 - R_1^2)$ for $R_1 = 150\text{ mm}, R_2 = 200\text{ mm}$ gives an effective friction radius of $176.2\text{ mm}$, compared with $\frac{2}{3}R_2 = 133.3\text{ mm}$ for a solid pivot (a $32\%$ torque increase).

> [!question]- 6. Compare the horizontal force needed to roll a $1000\text{-N}$ wheel ($r = 250\text{ mm}$, $a = 0.5\text{ mm}$) versus sliding the locked wheel ($\mu_k = 0.30$). Why must $a$ carry length units?
> > [!success]- Answer
> > Rolling requires $P_{\text{roll}} = (1000\text{ N})(0.5\text{ mm})/(250\text{ mm}) = 2.0\text{ N}$, whereas sliding requires $F_k = 0.30(1000\text{ N}) = 300\text{ N}$ (150 times larger). Because $a$ is the horizontal offset of the normal reaction ahead of the axle, the product $Wa$ is a torque balanced by $Pr$, so $a$ carries units of length.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Block on an incline (applied force horizontal or parallel to plane)
- **Spot it:** Givens are weight/mass $W$, incline angle $\theta$, $\mu_s$ (sometimes with $\mu_k$ as a distractor), and applied force $P$ either horizontal or parallel to the ramp.
- **3-Minute Steps:**
  1. Confirm the direction of impending motion ("up the plane" $\implies$ $F$ points down-slope; "prevent sliding down" $\implies$ $F$ points up-slope).
  2. Use the direct closed-form shortcut for $P$ up the incline:
     - Parallel $P$: $P = W(\sin\theta + \mu_s\cos\theta)$.
     - Horizontal $P$: $P = W\dfrac{\sin\theta + \mu_s\cos\theta}{\cos\theta - \mu_s\sin\theta}$, or use $P = W\tan(\theta \pm \phi_s)$ where $\phi_s = \tan^{-1}\mu_s$ ($+$ for pushing up, $-$ for holding against sliding down).
  3. Match the unit of $W$ (`N`, `lbf`, or `kgf`) to the choices.
- **Traps & conventions:** Ignore $\mu_k$ when the problem asks for the force to *start* motion from rest. On horizontal-push problems, do not forget the normal component $P\sin\theta$ inside $N = W\cos\theta + P\sin\theta$.
- **Sanity check:** With $\theta = 30^\circ$ and $\mu_s = 0.3$; pushing up gives $P/W \approx 0.76$ (parallel) or $1.06$ (horizontal), while holding against slip down gives $P/W = \tan(30^\circ - 16.7^\circ) \approx 0.24$.

### Pattern 2: Tipping versus slipping on flat ground
- **Spot it:** Block dimensions ($b$ and $h$), pull height $h$, weight $W$, and $\mu_s$ are all specified, and the problem asks for maximum $P$ or whether equilibrium holds.
- **3-Minute Steps:**
  1. Compute $P_{\text{slip}} = \mu_s N$ (with $N = W$ if $P$ is horizontal).
  2. Compute $P_{\text{tip}} = W(b/2)/h$ by taking moments about the leading base corner.
  3. The governing impending-motion force is $\min(P_{\text{slip}}, P_{\text{tip}})$. If $P$ is given, compute $F$, $N$, and $x$ from equilibrium and check $F \le \mu_s N$ and $|x| \le b/2$.
- **Traps & conventions:** Do not assume $F = \mu_s N$ when $P$ is already given and equilibrium is being tested; if the crate tips first, $F < \mu_s N$ at tipping.
- **Sanity check:** Tall narrow blocks ($h > b/(2\mu_s)$) tip first; wide squat blocks slip first.

### Pattern 3: Ladder against a wall
- **Spot it:** Ladder length $L$, ladder weight $W_L$ (at $L/2$), climber weight $W_m$ at distance $d$, wall friction $\mu_B$ (often $0$ for smooth wall), floor friction $\mu_A$, and an angle $\theta$ at either the floor or the wall.
- **3-Minute Steps:**
  1. Check carefully whether $\theta$ is measured from the **horizontal floor** or from the **vertical wall**.
  2. Draw $F_A$ toward the wall and $F_B = \mu_B N_B$ upward along the wall.
  3. Take $\sum M_A = 0$ about the ladder foot to solve for $N_B$ directly without $N_A$ or $F_A$ appearing; then use $\sum F_x = 0$ ($F_A = N_B$) and $\sum F_y = 0$ ($N_A = W_L + W_m - F_B$) to get $\mu_A = F_A/N_A$.
- **Traps & conventions:** Using $\sin\theta$ where $\cos\theta$ belongs when $\theta$ is measured from the wall instead of the floor. If the wall is rough ($\mu_B > 0$), $N_A$ is **less** than $W_L + W_m$ by $\mu_B N_B$.
- **Sanity check:** Typical floor $\mu_A$ for a $60^\circ\text{--}70^\circ$ ladder lies in $0.20\text{--}0.50$.

### Pattern 4: Flat belts and band brakes
- **Spot it:** Rope/belt wrapped around a post, tree, or drum, giving number of turns $n$ or angle $\beta$, coefficient $\mu$, and two tensions (or torque and tension ratio).
- **3-Minute Steps:**
  1. Convert contact angle to **radians**: $\beta = 2\pi n$ (turns) or $\beta = \theta^\circ(\pi/180^\circ)$.
  2. Assign $T_{\text{tight}}$ to the side moving/pulling against friction (raising load or larger force) and $T_{\text{slack}}$ to the trailing side, and apply $T_{\text{tight}} = T_{\text{slack}} e^{\mu\beta}$.
  3. For shaft/pulley power drives with net torque $\tau$, use $\tau = (T_{\text{tight}} - T_{\text{slack}})r$ first, then combine with $T_{\text{tight}}/T_{\text{slack}}$.
- **Traps & conventions:** Entering $\beta$ in degrees instead of radians makes $e^{\mu\beta}$ blow up. Watch Capote & Mandawe ($T_1$ tight, $T_2$ slack) versus Hibbeler ($T_2$ tight, $T_1$ slack); always assign $T_{\text{tight}}$ to the larger tension.
- **Sanity check:** Each half-turn ($\pi\text{ rad}$) with $\mu = 0.25$ multiplies tension by $e^{0.25\pi} \approx 2.19$; $2$ turns multiply by $\approx 23$; $4$ turns multiply by $\approx 535$.

### Pattern 5: Screws and wedges versus bearings and rolling resistance
- **Spot it:** Mean radius $r$ and lead $l$ (screws), small angle $\theta$ lifting block $W$ (wedges), annular radii $R_1, R_2$ or shaft radius $r$ (bearings), or wheel diameter/radius with small length $a$ (rolling resistance).
- **3-Minute Steps:**
  1. **Screws:** Compute $\theta = \tan^{-1}(l/2\pi r)$ and $\phi_s = \tan^{-1}\mu_s$; raise with $rW\tan(\theta+\phi_s)$, lower with $rW\tan(|\phi_s - \theta|)$; self-locking if $\phi_s \ge \theta$. Double $M$ for a turnbuckle.
  2. **Collar/Journal bearings:** Uniform collar uses $\frac{2}{3}\mu_s P \frac{R_2^3 - R_1^3}{R_2^2 - R_1^2}$ (solid pivot: $\frac{2}{3}\mu_s P R$); journal uses $M = Rr\sin\phi_k \approx Rr\mu_k$.
  3. **Rolling resistance:** Convert diameter $D$ to radius $r = D/2$, match length units of $a$ and $r$, and compute $P \approx Wa/r$.
- **Traps & conventions:** Using wheel diameter $D$ instead of radius $r$ halves the true rolling resistance force; using $p$ instead of $l$ on multi-start screws underestimates $\theta$.
- **Sanity check:** Rolling resistance $P/W = a/r$ is typically $0.0005\text{--}0.01$ (hundreds of times smaller than $\mu_s W$).

---

## Appendix A. Formula sheet

| Application | Governing formula | Symbols and units |
|---|---|---|
| Static friction limit | $F_s = \mu_s N$ (equilibrium: $F \le \mu_s N$) | $F_s, N$ ($\text{N}, \text{lbf}, \text{kgf}$); $\mu_s$ (dimensionless) |
| Kinetic friction | $F_k = \mu_k N$ | $F_k, N$ ($\text{N}, \text{lbf}, \text{kgf}$); $\mu_k$ (dimensionless) |
| Angle of static / kinetic friction | $\phi_s = \tan^{-1}\mu_s$, $\phi_k = \tan^{-1}\mu_k$ | $\phi_s, \phi_k$ ($\text{deg}$ or $\text{rad}$) |
| Tipping vs. slipping offset | $x = \dfrac{Ph}{W} \le \dfrac{b}{2}$ | $x, h, b$ ($\text{m}, \text{ft}$); $P, W$ ($\text{N}, \text{lbf}$) |
| Incline block (parallel push up) | $P = W(\sin\theta + \mu_s\cos\theta)$ | $\theta$ ($\text{deg}$); $P, W$ ($\text{N}, \text{lbf}, \text{kgf}$) |
| Incline block (horizontal push) | $P = W\tan(\theta \pm \phi_s)$ | $+$ impending up; $-$ prevent slip down |
| Square-thread lead angle | $\theta = \tan^{-1}\!\left(\dfrac{l}{2\pi r}\right)$ | $l$ lead, $r = d_m/2$ mean radius ($\text{mm}, \text{in.}$) |
| Square-thread screw torque (raise) | $M = rW\tan(\theta + \phi_s)$ | $M$ ($\text{N}\cdot\text{m}, \text{lb}\cdot\text{in.}$); $W$ axial load |
| Square-thread self-locking & lower | $\phi_s \ge \theta$; $M' = rW\tan(\theta-\phi_s)$ ($\theta>\phi_s$); $M'' = rW\tan(\phi_s-\theta)$ ($\phi_s>\theta$) | $M'$ prevents unwinding; $M''$ lowers self-locking screw |
| Flat belt friction | $T_{\text{tight}} = T_{\text{slack}} e^{\mu\beta}$ ($\beta = 2\pi n$) | $\beta$ ($\text{rad}$); $n$ turns; $T$ ($\text{N}, \text{lbf}$) |
| Belt drive torque | $\tau = (T_{\text{tight}} - T_{\text{slack}})r$ | $\tau$ ($\text{N}\cdot\text{m}, \text{lb}\cdot\text{ft}$); $r$ pulley radius |
| V-belt friction | $T_{\text{tight}} = T_{\text{slack}} e^{\mu\beta / \sin(\alpha/2)}$ | $\alpha$ groove included angle ($\text{deg}$ or $\text{rad}$) |
| Collar bearing (uniform pressure) | $M = \dfrac{2}{3}\mu_s P\left(\dfrac{R_2^3 - R_1^3}{R_2^2 - R_1^2}\right)$ | $R_1, R_2$ inner/outer radii ($\text{m}, \text{in.}$); $P$ axial load |
| Pivot bearing (uniform pressure) | $M = \dfrac{2}{3}\mu_s P R$ | $R$ bearing radius ($\text{m}, \text{in.}$) |
| Journal bearing & friction circle | $r_f = r\sin\phi_k$; $M = Rr\sin\phi_k \approx Rr\mu_k$ | $r$ shaft radius; $r_f$ friction circle radius; $R$ radial load |
| Rolling resistance | $P \approx \dfrac{Wa}{r}$ | $a$ coefficient of rolling resistance ($\text{mm}, \text{in.}$); $r = D/2$ |

---

## Appendix B. Board traps

1. **Assuming $F = \mu_s N$ before checking if motion actually impends.** When external loads are given and equilibrium is queried, $F$ is an unknown determined by $\sum F_x = 0$ and $\sum M = 0$; slipping occurs only if $F > \mu_s N$ *(Hibbeler pp. 406–409)*.
2. **Drawing $F_s$ in an arbitrary direction when using $F_s = \mu_s N$.** Because $F_s = \mu_s N$ relates magnitudes only, reversing the sign of $F_s$ flips the physics; $F_s$ must oppose impending relative motion at every contact *(Hibbeler p. 407)*.
3. **Confusing $\mu_s$ and $\mu_k$ when starting motion from rest.** A block "initially at rest" requires overcoming $\mu_s$ to begin moving; $\mu_k$ applies only after sliding starts *(DAY 19 Lecture #18)*.
4. **Treating tipping and slipping as independent of pull height $h$.** Slipping depends on $\mu_s$, whereas tipping depends on $b/(2h)$; always compute both $P_{\text{slip}}$ and $P_{\text{tip}}$ and pick the smaller value *(DAY 19 Lecture #17)*.
5. **Omitting the $P\sin\theta$ normal contribution on horizontal-push incline problems.** A horizontal push $P$ presses into the incline, increasing $N = W\cos\theta + P\sin\theta$ and therefore increasing the friction resistance *(DAY 19 Lecture #16; Take-Home #68)*.
6. **Misreading the ladder angle reference.** Review figures frequently specify the angle from the **vertical wall** (as in DAY 19 Lecture #19, $30^\circ$ from the wall) rather than from the floor; swapping $\sin$ and $\cos$ in $\sum M_A = 0$ inverts the answer *(DAY 19 Lecture #19)*.
7. **Forgetting wall friction reduces floor normal force.** When the upper wall is rough ($\mu_B > 0$), upward wall friction $F_B = \mu_B N_B$ supports part of the weight, so $N_A = W_{\text{total}} - F_B < W_{\text{total}}$ *(DAY 19 Lecture #19)*.
8. **Plugging degrees into $e^{\mu\beta}$.** The wrap angle $\beta$ in $T_2 = T_1 e^{\mu\beta}$ is strictly in **radians** ($\beta = 2\pi n$ for $n$ turns, or $\theta^\circ \times \pi/180^\circ$) *(Hibbeler p. 440; DAY 19 Take-Home #64)*.
9. **Mixing up Hibbeler ($T_2$ tight) and Capote & Mandawe ($T_1$ tight) belt subscripts.** Always label the tensions physically as $T_{\text{tight}}$ and $T_{\text{slack}}$ relative to impending belt motion *(Hibbeler p. 440; Capote & Mandawe p. 344)*.
10. **Dividing by wheel diameter $D$ instead of radius $r$ in rolling resistance.** Using $Wa/D$ underestimates the required rolling force by half; $P \approx Wa/r = 2Wa/D$ *(DAY 19 Take-Home #65)*.
11. **Multiplying `kgf` problems by $9.81$ when options are in `kg`.** Philippine MESL problems frequently treat `kg` as `kgf`; match the answer choices' units *(DAY 19 Lecture #16, #17)*.
12. **Forgetting the factor of $2$ on a turnbuckle or double-collar bearing.** A turnbuckle engages two screw threads in series ($M = 2 rW\tan(\theta+\phi_s)$), and a double-collar bearing sums the friction torque of both collars *(Hibbeler Example 8.7, p. 434; Prob. 8–110, p. 454)*.

---

## Appendix C. Source index

### Hibbeler Chapter 8 (*Engineering Mechanics: Statics*, 14th ed.)

| PDF pages | Book pages | Topic / item | Pack section |
|---|---|---|---|
| 425–430 | 401–405 | Chapter opener, §8.1 Dry friction theory, impending motion, Table 8–1, kinetic friction, $F$-$P$ curve | Section 1.1, 1.2 |
| 431–434 | 406–409 | §8.2 Three problem types, equilibrium vs. friction equations, analysis procedure | Section 1.3 |
| 435–439 | 410–414 | Examples 8.1–8.5 (crate tipping/slipping, angle of repose, ladder, post, linked blocks) | Worked Examples 1, 3, 5(a), 6 |
| 440–454 | 415–429 | Preliminary, Fundamental, Conceptual and Chapter 8.2 Problems (P8–1..P8–4, F8–1..F8–9, 8–1..8–57, C8–1..C8–5) | Problem-set scope (practice problems omitted; methods in Section 1) |
| 455–456 | 430–431 | §8.3 Wedges theory and Example 8.6 (stone supported by $7^\circ$ wedge) | Section 2, Worked Example 7 |
| 457–459 | 432–434 | §8.4 Square-threaded screws theory, self-locking, Example 8.7 (turnbuckle) | Section 3, Worked Example 8 |
| 460–463 | 435–438 | Wedge and screw problems (8–58..8–82) | Practice problems (methods in Sections 2–3) |
| 464–466 | 439–441 | §8.5 Flat belt friction derivation ($T_2 = T_1 e^{\mu\beta}$) and Example 8.8 | Section 4, Worked Example 9 |
| 467–471 | 442–446 | Flat belt and V-belt problems (8–83..8–106) | Practice problems (V-belt formula noted in Section 4.1) |
| 472–474 | 447–449 | §8.6 Collar & pivot bearings uniform pressure, Example 8.9 (bar linear pressure) | Section 5.1, Worked Example 11(b) |
| 475–476 | 450–451 | §8.7 Journal bearings, friction circle, Example 8.10 (pulley on loose shaft) | Section 5.2, Worked Example 12 |
| 477–478 | 452–453 | §8.8 Rolling resistance theory and Example 8.11 (wheel on incline) | Section 5.3, Worked Example 13(a) |
| 479 | 454 | Bearing Problem 8–107 (collar bearing uniform pressure) and 8–108..8–111 | Worked Example 11(a) |
| 480–483 | 455–458 | Bearing and rolling resistance problems (8–112..8–132) | Practice problems (methods in Section 5) |
| 484–488 | 459–463 | Chapter 8 Summary Review and Review Problems R8–1..R8–8 | Sections 1–5 synthesis & Appendix A |

### Capote & Mandawe Chapter 13 (*Engineering Mathematics & Sciences*)

| Book page | PDF page | Topic | Pack section |
|---|---|---|---|
| 344 | 183 | Friction on a block ($F = \mu N$, $\mu = \tan\phi$), belt friction ($\ln(T_1/T_2) = \mu\beta$, $T_1$ tight / $T_2$ slack) | Section 1.1, Section 4.1, Appendix B |
| 345 | 183 (col. 2 / next) | Remainder of Science Formulas (Quarter Circle centroid/inertia) | Out of scope (Pack 7: Centroids & Moments of Inertia) |

### DAY 19 Mechanics 1 (Statics) Handouts

| Source | Item # | Topic | Pack section |
|---|---|---|---|
| Lecture Problems | #16 | $500\text{-kg}$ block on $30^\circ$ incline, horizontal force $P$ | Worked Example 4(a) |
| Lecture Problems | #17 | $30\text{-kg}$ block ($25\text{ cm} \times 50\text{ cm}$), tipping vs. slipping | Worked Example 2 |
| Lecture Problems | #18 | $250\text{-lb}$ block on $30^\circ$ incline ($\mu_s = 0.40, \mu_k = 0.30$) | Worked Example 4(b) |
| Lecture Problems | #19 | $4\text{-m}$ ladder ($200\text{ N}$) with $800\text{-N}$ man, rough wall $\mu_B = 0.20$ | Worked Example 5(b) |
| Lecture Problems | #20 | Four turns of rope on horizontal post ($1000\text{ lb}$ vs. $10\text{ lb}$) | Worked Example 10(a) |
| Lecture Problems | #1–#15, #21–#24 | Vectors, moments, beams, cables | Out of scope (earlier Statics packs) |
| Take-Home Problems | #15 | $10\text{-in.}$ pulley, $250\text{ ft}\cdot\text{lb}$ net torque, $4:1$ belt ratio | Worked Example 10(d) |
| Take-Home Problems | #16 | $600\text{-N}$ block on $30^\circ$ incline, $\phi_s = 15^\circ$, prevent slide down | Worked Example 4(d) |
| Take-Home Problems | #21, #22, #54, #55, #60 | Duplicates of Lecture #17, #18, #19, #20, #16 | Worked Examples 2, 4(a–b), 5(b), 10(a) |
| Take-Home Problems | #25, #66 | $250\text{-N}$ block on $30^\circ$ incline, $\mu_s = 0.30$, parallel $P$ up | Worked Example 4(c) |
| Take-Home Problems | #31 | $18\text{-ft}$ ladder, smooth wall, $70^\circ$ with floor, max climb distance | Worked Example 5(c) |
| Take-Home Problems | #64 | $400\text{-N}$ load over drum, $\mu = 0.25$, $150^\circ$ contact | Worked Example 10(c) |
| Take-Home Problems | #65 | $760\text{-mm}$ wheel on concrete, $a = 0.305\text{ mm}$ | Worked Example 13(b) |
| Take-Home Problems | #68 | $200\text{-lb}$ block on $30^\circ$ incline, horizontal $P = 400\text{ lb}$ | Worked Example 4(e) |
| Take-Home Problems | #84 | Rope turns around tree trunk ($800\text{ N}$ vs. $10\text{ N}$, $\mu = 0.30$) | Worked Example 10(b) |
| Take-Home Problems | #1–#14, #17–#20, #23–#24, #26–#30, #32–#53, #56–#59, #61–#63, #67, #69–#83, #85–#100 | Force systems, beams, cables, inertia, dynamics (#79), unrelated review items | Out of scope (earlier Statics packs / Dynamics) |

[^kgf-convention]: Philippine MESL review handouts frequently treat `kg` as a force unit (`kgf`) in statics block problems so that $W = 500\text{ kgf}$ gives $P = 530.57\text{ kgf}$ directly, whereas SI textbooks (Hibbeler) convert $m$ in `kg` to weight $W = mg$ in `N`. *(DAY 19 Lecture #16, #17; Hibbeler p. 410)*
[^th16-rounding]: Exact evaluation of $600\tan(15^\circ)$ gives $160.7695\text{ N} \approx 160.77\text{ N}$; using rounded $\tan 15^\circ \approx 0.2679$ or $\mu = 0.2679$ gives $160.74\text{--}160.75\text{ N}$ and matches Option B (`160.75 N`). *(DAY 19 Take-Home #16)*
[^lec19-typo]: The printed handout omits "and the wall" in the final sentence ("The coefficient of friction between the ladder is $0.20$"); from the diagram and the question asking for the floor friction coefficient, $0.20$ is the wall friction coefficient $\mu_B$. *(DAY 19 Lecture #19; Take-Home #54)*
[^th15-prompt]: The printed handout states the pulley diameter, net torque, and $4:1$ tension ratio and prints four single-force options (`800 lb`, `120 lb`, `500 lb`, `600 lb`), omitting the final question sentence; $800\text{ lbf}$ is the tight-side belt tension $T_{\text{tight}}$ matching Option A. *(DAY 19 Take-Home #15)*
