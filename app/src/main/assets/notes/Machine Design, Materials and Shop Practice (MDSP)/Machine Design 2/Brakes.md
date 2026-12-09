---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Machine Design 2
topic: "Clutches & brakes"
subtopic:
  - Clutches & brakes
concepts:
  - energy absorbed by a brake, kinetic and potential
  - heat generated and heat dissipated, temperature rise
  - brake lining materials, allowable pressure, p.v value
  - single block brake, equivalent coefficient of friction
  - self-energizing and self-locking brakes
  - pivoted block and double block brakes
  - simple band brake, differential band brake
  - band and block brake
  - internal expanding shoe brake, leading and trailing shoes
  - US-unit PRC board brake equations
sources:
  - "Khurmi and Gupta, A Textbook of Machine Design, Ch. 25 Brakes, pp. 917-961"
  - "Llovido, Machine Design Reviewer (Lecture), Section P: Brakes, pp. 70-72"
  - "Faires, Design of Machine Elements (4th ed.), Section 16: Brakes and Clutches (US-unit energy conventions)"
status: unread
board-subject: MD
tags:
  - machine-design-2
  - reading-pack
  - brakes
semester: 4th Year - 2nd Semester
needs:
  - "[[Clutches]]"
  - "[[Conduction, Convection, Radiation and Heat Exchangers]]"
  - "[[Flat Belt Drives and Pulleys]]"
  - "[[Shaft Design]]"
  - "[[Keys and Couplings]]"
---
# Brakes

> [!abstract] Overview
> - **Section 1** defines a brake, explains how mechanical energy becomes heat at the drum rim, and works out stopping energy and torque (Worked Example 1, Khurmi Example 25.1).
> - **Section 2** covers heat generated, heat dissipated, drum temperature rise, brake lining materials, and the $p\,v$ wear limit.
> - **Section 3** classifies brakes by energy transformation and by the direction of the actuating force.
> - **Section 4** develops the single block brake, fulcrum offset, self-energizing and self-locking conditions, and the equivalent friction coefficient $\mu'$ for wide pivoted shoes (Worked Examples 2 and 3, Khurmi Examples 25.2 and 25.4).
> - **Section 5** extends block brakes to double-shoe and multi-shoe crane and elevator brakes (Worked Examples 4 and 5, Khurmi Examples 25.5 and 25.6).
> - **Section 6** treats the simple band brake, band proportions, and lever pull (Worked Example 6, Khurmi Example 25.8).
> - **Section 7** treats the differential band brake and its self-locking arm geometry (Worked Example 7, Khurmi Example 25.10).
> - **Section 8** treats the band and block brake with discrete wooden or composite blocks (Worked Example 8, Khurmi Example 25.14).
> - **Section 9** treats the automotive internal expanding shoe brake, its sinusoidal pressure distribution, and leading versus trailing shoe forces (Worked Example 9, Khurmi Example 25.15).
> - **Section 10** provides folded self-checks, followed by the 3-minute board solving guide and Appendices A to C.

**Sources.** Khurmi and Gupta, *A Textbook of Machine Design*, Chapter 25, cited as *(Khurmi Ch. 25, p. n)* with printed page numbers; Agerico U. Llovido, *Machine Design Reviewer (Lecture)*, Section P, cited as *(Llovido, p. n)* for PRC board conventions; and V. M. Faires, *Design of Machine Elements* (4th ed.), Section 16, cited as *(Faires, Sec. 16)* for US-unit energy relations. Example numbers match Khurmi.

**How to read this pack.** Every mechanical brake problem reduces to two linked equations: a braking torque relation at the drum rim, $T_B = F_t\,r$, and a static moment balance about the lever fulcrum or shoe pivot. For a block brake, the tangential friction force is $F_t = \mu R_N$ (or $\mu' R_N$ when the shoe arc exceeds $60^\circ$). For a band brake, the two band tensions obey the capstan ratio $T_1/T_2 = e^{\mu\theta}$ and $T_1 - T_2 = T_B/r$. The single step that separates right answers from wrong ones is finding **which direction the friction moment acts about the fulcrum**, because that sign determines whether friction assists the operator (self-energizing) or fights the operator.

**Assumed background.** Axial friction surfaces, lining wear, and clutch torque integrals from [[Clutches]]; capstan tension ratio $T_1/T_2 = e^{\mu\theta}$ from [[Flat Belt Drives and Pulleys]]; convective and radiative surface heat transfer from [[Conduction, Convection, Radiation and Heat Exchangers]]; and shaft, key, and pin sizing from [[Shaft Design]] and [[Keys and Couplings]]. Note that Philippine board reviewers *(Llovido, pp. 70-72; Faires, Sec. 16)* often write $f$ for $\mu$, $F_1$ and $F_2$ for $T_1$ and $T_2$, and $A$ for the applied lever force $P$; this pack follows Khurmi's SI symbols ($\mu, T_1, T_2, P$) and notes the US-unit PRC board equivalents alongside them.

## 1. Brakes and the energy they absorb

Look at the rear hub of a utility truck or the hoist drum of an overhead crane: a heavy grey cast-iron drum rotates with the wheel or rope shaft while a stationary shoe or steel band lined with friction material sits a fraction of a millimetre away. When the operator pulls a lever or steps on a pedal, linkage or hydraulic pressure forces that stationary lining against the spinning drum. The sliding contact converts the machine's mechanical energy into thermal energy inside the drum and lining, slowing the shaft down or holding a suspended load from accelerating under gravity. If the drum cannot store and shed that heat fast enough, the lining overheats, loses friction (fade), or chars until the brake can no longer hold the load.

A **brake** applies an artificial frictional resistance to a moving machine member to retard or stop it. It absorbs either the **kinetic energy** of the moving member or the **potential energy** given up by objects lowered by hoists, cranes, and elevators. All of that mechanical energy becomes heat in the lining and drum *(Khurmi Ch. 25, p. 917; Llovido, p. 70)*.

> [!info] What fixes the capacity of a brake
> 1. The unit pressure between the braking surfaces.
> 2. The coefficient of friction.
> 3. The peripheral velocity of the drum.
> 4. The projected area of the friction surfaces.
> 5. The ability of the brake to dissipate heat equal to the energy absorbed.
>
> A **clutch** connects two rotating shafts so they move together; a **brake** connects a rotating member to the stationary frame to stop it or hold its speed steady.
>
> *(Khurmi Ch. 25, pp. 917-918)*

Because every brake converts mechanical energy into friction work, the first step in sizing a brake is accounting for every energy change during the stop.

> [!info] Energy absorbed by a brake
> - **Translation**, mass $m$ slowing from $v_1$ to $v_2$: $E_1 = \tfrac12 m(v_1^2 - v_2^2)$; to rest, $E_1 = \tfrac12 m v_1^2$.
> - **Rotation**, mass moment of inertia $I$ slowing from $\omega_1$ to $\omega_2$: $E_2 = \tfrac12 I(\omega_1^2 - \omega_2^2)$; to rest, $E_2 = \tfrac12 I\omega_1^2$.
> - **Combined motion** (locomotive and car wheels): $E = E_1 + E_2$.
> - **Lowering a load** through vertical drop $h_1 - h_2$: $E_3 = mg(h_1 - h_2)$, or $mg\,\bar v\,t$ with mean speed $\bar v = (v_1 + v_2)/2$.
>
> Total energy absorbed: $E = E_1 + E_2 + E_3$.
>
> *(Khurmi Ch. 25, pp. 918-919)*

During a stop lasting $t$ seconds, a point on the drum rim of diameter $d$ travels a rubbing distance $\pi d N t$, where $N$ is the **mean** drum speed $(N_1 + N_2)/2$ in revolutions per second. Setting the friction work $F_t \times \pi d N t$ equal to the total energy absorbed $E$ translates the energy balance directly into tangential force and braking torque:

$$F_t = \frac{E}{\pi d N t} \qquad T_B = F_t \times \frac{d}{2} = F_t\,r$$

Here $F_t$ is greatest when the final speed is zero *(Khurmi Ch. 25, p. 919)*. When a vehicle's stopping **distance** $s$ along the road is given instead of the stopping time, work equals $F_t s$, so $F_t = E/s$ and $T_B = F_t r$ with $r$ equal to the tyre radius.

![[15.9-00a-brake-energy-and-forces.webp|540]]
*Braking torque at the drum rim ($T_B = F_t r$) and downhill vehicle stopping geometry on a 1 in $n$ slope ($h = s/n$). Based on Khurmi Ch. 25, pp. 918-921.*

> [!tip] Quick fact: SI and US-unit brake energy relations
> - In SI units: $E = \tfrac12 m(v_1^2 - v_2^2) + \tfrac12 I(\omega_1^2 - \omega_2^2) + mgh$ (J), and $T_B = 60 P_w / (2\pi N_{\text{rpm}})$ (N·m).
> - In US-unit PRC board problems *(Faires, Sec. 16)*: kinetic energy is $U_f = \dfrac{W}{2g}(v_1^2 - v_2^2)$ (ft·lb, with $g = 32.2\ \text{ft/s}^2$), friction horsepower is $\text{fhp} = \dfrac{F\,v_m}{33\,000} = \dfrac{T_f\,n}{63\,000}$ ($T_f$ in in·lb, $n$ in rpm, $v_m$ in fpm), and cast-iron specific heat is $c \approx 101\ \text{ft}\cdot\text{lb}/(\text{lb}\cdot{}^\circ\text{F})$.

> [!example] Worked Example 1. Vehicle on a slope (Khurmi Example 25.1)
> A 1200 kg vehicle runs down a 1 in 5 slope at 72 km/h and is stopped in 50 m. Tyre diameter is 600 mm. All braking energy is momentarily stored in a 20 kg cast-iron brake drum ($c = 520\ \text{J/(kg}\cdot{}^\circ\text{C)}$). Find the average braking torque, the drum temperature rise, and the least tyre-road friction coefficient if weight is shared equally by all four wheels. *(Khurmi Ch. 25, pp. 921-922)*
>
> **Basis:** Neglect air drag and rolling resistance; all kinetic and potential energy goes into the brake drums.
>
> **1. Energy absorbed**
>
> $v_1 = 72\ \text{km/h} = \dfrac{72 \times 1000}{3600} = 20\ \text{m/s}$
>
> $E_K = \tfrac12 m v_1^2 = \tfrac12(1200\ \text{kg})(20\ \text{m/s})^2 = 240\,000\ \text{J}$
>
> $E_P = mg\,(s/5) = (1200\ \text{kg})(9.81\ \text{m/s}^2)(50\ \text{m}/5) = 117\,720\ \text{J}$
>
> $E = E_K + E_P = 240\,000 + 117\,720 = 357\,720\ \text{J}$
>
> **2. Average braking force and torque**
>
> $F_t = \dfrac{E}{s} = \dfrac{357\,720\ \text{J}}{50\ \text{m}} = 7154.4\ \text{N}$
>
> $T_B = F_t\,r = (7154.4\ \text{N})(0.30\ \text{m}) = 2146.3\ \text{N}\cdot\text{m}$
>
> **3. Drum temperature rise**
>
> $\Delta t = \dfrac{E}{m_b c} = \dfrac{357\,720\ \text{J}}{(20\ \text{kg})(520\ \text{J/(kg}\cdot{}^\circ\text{C)})} = 34.4\ {}^\circ\text{C}$
>
> **4. Minimum tyre-road friction coefficient**
>
> $\mu = \dfrac{F_t}{mg} = \dfrac{7154.4\ \text{N}}{(1200\ \text{kg})(9.81\ \text{m/s}^2)} = 0.608 \approx 0.61$
>
> > [!success] Answer
> > $T_B = 2146\ \text{N}\cdot\text{m}$; $\Delta t = 34.4\ {}^\circ\text{C}$; $\mu \ge 0.61$ (the book rounds to 0.6).

> [!warning] Slope energy convention
> A slope of "1 in 5" means a vertical drop of 1 m for every 5 m travelled along the slope ($\sin\alpha = 1/5$), so the height loss over stopping distance $s$ is $h = s/5$. Always add this potential energy to the kinetic energy when a vehicle or hoist brakes going downhill.

## 2. Heat and lining materials

Touch a truck brake drum after a long mountain descent and it can blister paint or boil water on contact. Because rubbing occurs in a thin boundary layer between the stationary lining and the cast-iron drum, heat enters the metal much faster than ambient air can carry it away. Grey cast iron is the standard drum material because its mass gives high heat capacity and its graphite flakes resist scoring, while the lining is made of a softer replaceable composite so the lining wears out instead of the expensive drum. If repeated stops push the lining past its temperature limit, volatile resins cook out of the pad and the friction coefficient drops sharply, a failure called **brake fade**.

From [[Conduction, Convection, Radiation and Heat Exchangers]], a hot exposed drum sheds heat to the surrounding air by combined convection and radiation proportional to surface area and temperature difference. Khurmi folds both surface modes into one overall heat transfer factor $C$ *(Khurmi Ch. 25, pp. 920-921)*.

> [!info] Heat generated and heat dissipated
> Heat generated per second (frictional power):
>
> $$H_g = \mu R_N v = \mu\,p\,A\,v \quad (\text{W})$$
>
> For a single stop, total heat generated equals total energy absorbed: $H_g = E_K + E_P$ (J).
>
> Heat dissipated to the surrounding air:
>
> $$H_d = C\,(t_1 - t_2)\,A_r \quad (\text{W})$$
>
> where $C$ is the overall heat transfer factor ($\text{W/(m}^2\cdot{}^\circ\text{C)}$), $t_1 - t_2$ is the drum-to-air temperature difference ($^\circ\text{C}$), and $A_r$ is the radiating surface area ($\text{m}^2$).
>
> $C$ is about **29.5 $\text{W/(m}^2\cdot{}^\circ\text{C)}$** at a 40 °C temperature difference and rises to about **44 $\text{W/(m}^2\cdot{}^\circ\text{C)}$** at 200 °C. During a brief stop, only **10 to 25%** of the heat generated dissipates immediately to the air; the remainder is stored in the drum mass and raises its temperature by $\Delta t = H_g / (m_b c)$.
>
> *(Khurmi Ch. 25, pp. 920-921)*

![[15.9-00b-brake-heat-pv-limits.webp|540]]
*Permissible lining temperature ceilings and recommended $p\,v$ design limits by duty cycle. Data from Khurmi Ch. 25, pp. 920-921 (Table 25.1).*

> [!tip] Quick fact: highest permissible lining temperature
> - Leather, fibre, and wood facing: **65 to 70 °C**
> - Asbestos and slightly lubricated metal surfaces: **90 to 105 °C**
> - Automobile brakes with asbestos block lining: **180 to 225 °C**
>
> *(Khurmi Ch. 25, p. 920)*

Because exact transient drum temperatures depend on airflow and duty cycle, preliminary brake design instead limits the product $p\,v$ (bearing pressure times rubbing speed). Since frictional heating per unit lining area is $\mu p v$, keeping $p\,v$ below the service limit directly caps the heat flux and lining wear rate.

**Table 25.1. Recommended $p\,v$ values** *(Khurmi Ch. 25, p. 921)*

| Type of service | $p\,v$ ($\text{N}\cdot\text{m/(m}^2\cdot\text{s)}$ of projected area) |
|---|---|
| Continuous application, as in lowering, poor heat dissipation | $0.98 \times 10^6$ |
| Intermittent application, long rests, poor dissipation | $1.93 \times 10^6$ |
| Continuous application, good dissipation (oil bath) | $2.90 \times 10^6$ |

> [!info] Properties of a good brake lining material
> A good brake lining needs a **high and steady coefficient of friction** (minimal **fade** as temperature rises), a **low wear rate**, **high heat resistance** and **high heat dissipation**, a **low coefficient of thermal expansion**, adequate mechanical strength against shear and crushing, and stability against moisture and oil *(Khurmi Ch. 25, p. 922)*.

**Table 25.2. Brake lining materials (selected)** *(Khurmi Ch. 25, p. 923)*

| Lining | $\mu$ dry | $\mu$ greasy | $\mu$ lubricated | Allowable $p$ ($\text{N/mm}^2$) |
|---|---|---|---|---|
| Cast iron on cast iron | 0.15 to 0.20 | 0.06 to 0.10 | 0.05 to 0.10 | 1.00 to 1.75 |
| Steel on cast iron | 0.20 to 0.30 | 0.07 to 0.12 | 0.06 to 0.10 | 0.84 to 1.40 |
| Wood on cast iron | 0.20 to 0.35 | 0.08 to 0.12 | n/a | 0.40 to 0.62 |
| Leather on metal | 0.30 to 0.50 | 0.15 to 0.20 | 0.12 to 0.15 | 0.07 to 0.28 |
| Wire asbestos on metal | 0.35 to 0.50 | 0.25 to 0.30 | 0.20 to 0.25 | 0.20 to 0.55 |
| Asbestos blocks on metal | 0.40 to 0.48 | 0.25 to 0.30 | n/a | 0.28 to 1.10 |

## 3. Types of brakes

Walk around a passenger car, an electric locomotive, and a shipyard crane, and you see three different ways engineers absorb energy. A car uses hydraulic lines from a master cylinder to push pads onto front discs and shoes inside rear drums. A heavy highway truck or electric locomotive uses a hydrodynamic retarder or eddy-current brake on long downgrades so the mechanical linings stay cool for emergency stops. A crane hoist uses a spring-applied radial block or band brake so a sudden power outage automatically locks the load in place.

> [!info] Classification of brakes
> By the means used to transform energy:
> 1. **Hydraulic brakes** (pumps, hydrodynamic retarders, fluid agitators).
> 2. **Electric brakes** (generators in regenerative/dynamic braking, eddy-current retarders).
> 3. **Mechanical brakes** (solid dry friction between stationary lining and moving drum or disc).
>
> Mechanical brakes divide by the **direction of the actuating force** on the rotating member:
> - **Radial brakes:** force acts radially on a cylindrical drum. Subdivided into **external** and **internal**, and by element shape into **block (shoe) brakes** and **band brakes**.
> - **Axial brakes:** force acts parallel to the shaft axis. Subdivided into **disc brakes** and **cone brakes**, whose torque integrals are identical to plate and cone clutches in [[Clutches]].
>
> *(Khurmi Ch. 25, pp. 923-924; Llovido, p. 70)*

![[15.9-00-brake-system-layout.webp|420]]
*Brake system components: drum brakes at the rear, disc brakes at the front, master cylinder, booster, pedal, and emergency brake. (Khurmi Ch. 25, p. 918)*

> [!tip] Quick fact: why hydraulic and electric brakes cannot stop a load completely
> Fluid drag and eddy-current retarding forces are proportional to speed, so they fall to zero as the shaft approaches rest. Hydraulic and electric brakes therefore **retard** a moving load (dynamometers, downhill trucks, locomotives), while a **mechanical friction brake** is always required to bring a machine to a dead stop and hold it stationary *(Khurmi Ch. 25, p. 923)*.

## 4. Single block or shoe brake

A railway car wheel or a simple winch drum often uses a single curved cast-iron or lined shoe mounted on a stiff forged lever pivoted at a fixed pin $O$. Pulling or pushing the free end of the lever presses the block radially against the spinning rim so a normal reaction $R_N$ and a tangential friction drag $F_t$ develop at the interface. Because the block pushes on only one side of the drum, the entire normal force $R_N$ transfers straight into the shaft and its support bearings as a side bending load; for heavy torque, this unbalanced radial load bends the shaft and wears bearings unevenly.

In a **single block brake**, one block made of a softer material than the wheel rim is pressed against the rotating drum by a lever pivoted at fulcrum $O$ *(Khurmi Ch. 25, p. 924)*. Let $P$ be the applied force at lever length $l$, $R_N$ the normal force at horizontal distance $x$ from $O$, $a$ the perpendicular offset of the friction line from $O$, $r$ the drum radius, and $2\theta$ the total angle of contact. When the contact arc is short ($2\theta < 60^\circ$), normal pressure is taken as uniform across the block face:

$$F_t = \mu R_N \qquad T_B = F_t\,r = \mu R_N r$$

![[15.9-01-single-block-fulcrum-line.webp|520]]
*Fig. 25.1. Single block brake with the line of action of $F_t$ passing through fulcrum O: (a) clockwise, (b) anticlockwise rotation. (Khurmi Ch. 25, p. 924)*

When the friction force $F_t$ passes directly through fulcrum $O$ ($a = 0$), friction creates zero moment about the pivot, so $R_N = Pl/x$ is identical for both directions of rotation. Once $F_t$ is offset by distance $a$ above or below $O$, the friction force exerts a moment $F_t a$ about $O$ that either helps $P$ press the block harder onto the drum or fights $P$ and lifts the block away. Writing $\sum M_O = 0$ gives the three standard cases below.

> [!info] Three cases of the friction line (single block brake)
> Moments about fulcrum $O$, with $x$ the distance from $O$ to the line of $R_N$ and $a$ the distance from $O$ to the line of $F_t$:
>
> | Case | Normal force $R_N$ | Braking torque $T_B$ |
> |---|---|---|
> | $F_t$ through $O$ ($a = 0$) | $Pl/x$ | $\mu P l r / x$ (either direction) |
> | $F_t$ **below** $O$, clockwise (friction opposes $P$) | $Pl/(x + \mu a)$ | $\mu P l r / (x + \mu a)$ |
> | $F_t$ **below** $O$, anticlockwise (friction helps $P$) | $Pl/(x - \mu a)$ | $\mu P l r / (x - \mu a)$ |
> | $F_t$ **above** $O$, clockwise (friction helps $P$) | $Pl/(x - \mu a)$ | $\mu P l r / (x - \mu a)$ |
> | $F_t$ **above** $O$, anticlockwise (friction opposes $P$) | $Pl/(x + \mu a)$ | $\mu P l r / (x + \mu a)$ |
>
> *(Khurmi Ch. 25, pp. 925-926)*

![[15.9-02-single-block-below-fulcrum.webp|520]]
*Fig. 25.2. Single block brake where the line of $F_t$ passes a distance $a$ below fulcrum O. (Khurmi Ch. 25, p. 925)*

> [!info] Self-energizing and self-locking brakes
> When the friction moment $F_t a$ acts in the same sense as the applied lever moment $Pl$ (denominator $x - \mu a$), the brake is **self-energizing**: drum friction helps apply the shoe and reduces the required operator force $P$.
>
> If $x \le \mu a$, the required force $P$ drops to zero or becomes negative. Once the shoe touches the drum, friction alone jams the brake shut without any external force. This condition is **self-locking**:
>
> $$x \le \mu a \quad \text{(self-locking)}$$
>
> A self-locking brake is used only as a one-way **back stop** (such as on a conveyor or hoist preventing reverse runback). A working service brake should be self-energizing for low pedal effort, but never self-locking, so designers keep $x > \mu a$ to prevent uncontrolled grabbing.
>
> *(Khurmi Ch. 25, p. 926)*

> [!info] Bearing pressure and shaft load
> The shoe bearing pressure is $p_b = R_N / A_b$, where the projected contact area is $A_b = w\,(2r\sin\theta)$ and $w$ is the shoe width. Because a single block pushes on one side of the drum only, the full normal load $R_N$ bends the shaft and loads the shaft bearings *(Khurmi Ch. 25, p. 926)*.

> [!tip] Quick fact: the 60-degree shoe rule
> Uniform normal pressure holds only for short shoes with total contact angle $2\theta \le 60^\circ$. Once $2\theta > 60^\circ$, the shoe is **pivoted** to the lever and the **equivalent coefficient of friction** $\mu'$ replaces $\mu$ in every force and torque equation *(Khurmi Ch. 25, p. 926; Llovido, p. 71)*.

### 4.1 Pivoted block and the equivalent coefficient

On a wide rigid shoe ($2\theta > 60^\circ$), the ends of the arc sit at a steeper angle to the normal load line than the centre, so contact pressure drops off toward the ends and the lining wears unevenly. Pivoting the shoe on a pin lets it align itself with the drum, producing uniform wear along the line of action of $R_N$, longer lining life, and a higher effective braking torque *(Khurmi Ch. 25, p. 926; Llovido, p. 71)*:

$$T_B = F_t\,r = \mu' R_N r \qquad \mu' = \frac{4\mu\sin\theta}{2\theta + \sin 2\theta}$$

Here $2\theta$ is the full contact angle of the shoe, and $2\theta$ in the denominator **must be in radians**. Because $4\sin\theta > 2\theta + \sin 2\theta$ for $0 < \theta < \pi/2$, the equivalent coefficient $\mu'$ is always slightly larger than $\mu$.

![[15.9-03-pivoted-shoe-and-ex252.webp|520]]
*Fig. 25.4 and Fig. 25.5. Pivoted block shoe (left) and the layout of Example 25.2 (right): lever force 700 N at 450 mm, normal line 200 mm, friction line 50 mm below the fulcrum. (Khurmi Ch. 25, p. 927)*

> [!example] Worked Example 2. Single block brake with a wide shoe (Khurmi Example 25.2)
> A single block brake has a 250 mm diameter drum, angle of contact $2\theta = 90^\circ$, applied lever force $P = 700\ \text{N}$ at 450 mm from the fulcrum, normal force line at 200 mm from the fulcrum, friction line 50 mm below the fulcrum (self-energizing direction), and $\mu = 0.35$ (Fig. 25.5). Find the braking torque. *(Khurmi Ch. 25, p. 927)*
>
> **Basis:** $2\theta = 90^\circ > 60^\circ$, so use the pivoted-shoe equivalent friction coefficient $\mu'$.
>
> **1. Equivalent coefficient of friction**
>
> $\theta = 45^\circ = \pi/4\ \text{rad}$; $2\theta = \pi/2\ \text{rad}$
>
> $\mu' = \dfrac{4(0.35)\sin 45^\circ}{\pi/2 + \sin 90^\circ} = \dfrac{0.98995}{1.57080 + 1} = 0.3851$
>
> **2. Moment balance about the fulcrum**
>
> $700(450) + F_t(50) = R_N(200) = \dfrac{200}{\mu'}\,F_t = 519.37\,F_t$
>
> $F_t = \dfrac{700 \times 450}{519.37 - 50} = 671.1\ \text{N}$
>
> **3. Braking torque**
>
> $T_B = F_t\,r = (671.1\ \text{N})(0.125\ \text{m}) = 83.89\ \text{N}\cdot\text{m}$[^round]
>
> > [!success] Answer
> > $T_B \approx 83.9\ \text{N}\cdot\text{m}$ (the book prints $83.75\ \text{N}\cdot\text{m}$ from rounded $\mu' = 0.385$).

![[15.9-04-block-brake-ex253-ex254.webp|520]]
*Fig. 25.6 and Fig. 25.7. Block brake layouts for Example 25.3 (left) and Example 25.4 (right). (Khurmi Ch. 25, p. 928)*

> [!example] Worked Example 3. Force for each direction and self-locking position (Khurmi Example 25.4)
> The block brake of Fig. 25.7 must transmit a braking torque of $360\ \text{N}\cdot\text{m}$ on a 300 mm drum with $\mu = 0.3$. The normal force acts 200 mm from the fulcrum, the friction line passes 50 mm from the fulcrum, and the lever force acts 800 mm from the fulcrum ($600 + 200\ \text{mm}$). Find $P$ for clockwise and anticlockwise rotation, and the perpendicular distance $x$ of the fulcrum from the friction line that makes the brake self-locking for clockwise rotation. *(Khurmi Ch. 25, pp. 928-929)*
>
> **Basis:** Short shoe ($2\theta < 60^\circ$), so use $\mu$ directly.
>
> **1. Forces at the drum rim**
>
> $F_t = \dfrac{T_B}{r} = \dfrac{360\ \text{N}\cdot\text{m}}{0.15\ \text{m}} = 2400\ \text{N}$
>
> $R_N = \dfrac{F_t}{\mu} = \dfrac{2400\ \text{N}}{0.3} = 8000\ \text{N}$
>
> **2. Clockwise rotation (friction helps apply the brake)**
>
> $800\,P + 2400(50) = 8000(200)$
>
> $P = \dfrac{1\,600\,000 - 120\,000}{800} = 1850\ \text{N}$
>
> **3. Anticlockwise rotation (friction opposes the brake)**
>
> $800\,P = 2400(50) + 8000(200)$
>
> $P = \dfrac{1\,600\,000 + 120\,000}{800} = 2150\ \text{N}$
>
> **4. Self-locking distance for clockwise rotation ($P = 0$)**
>
> $F_t\,x = R_N(200)$
>
> $x = \dfrac{8000 \times 200}{2400} = 666.7\ \text{mm} \approx 667\ \text{mm}$
>
> > [!success] Answer
> > $P = 1850\ \text{N}$ clockwise, $2150\ \text{N}$ anticlockwise; self-locking fulcrum offset $x = 667\ \text{mm}$. The self-energizing direction always needs the **smaller** force.

## 5. Double block brake and pivoted brakes

On an electric overhead crane or mine hoist, a single block pushing on one side of a 1 m drum would put tonnes of radial bending load onto the drive shaft every time the operator stops a load. A **double block (double shoe) brake** solves that problem by placing two opposing curved shoes at opposite ends of a drum diameter, linked by a compressed coil spring at the top and released by an electromagnet or electro-hydraulic thrustor. Because the spring sets the brake and electricity holds it open, any power failure automatically clamps the drum and prevents the hoisted load from dropping *(Khurmi Ch. 25, p. 930; Llovido, p. 70)*.

With two opposing shoes, the radial normal forces $R_{N1}$ and $R_{N2}$ nearly cancel each other on the shaft, while both tangential friction forces add to the braking torque:

$$T_B = (F_{t1} + F_{t2})\,r$$

Even though the same spring force $S$ pushes both levers, the drum turns downward on one shoe and upward on the other. Friction therefore helps one shoe (increasing its normal force) and opposes the other (reducing its normal force). The shoe with the **larger normal force** sets the required lining width $w$.

> [!tip] Quick fact: double block brake design rules
> - Spring-set, electromagnet-released (thrustor) double block brakes are **fail-safe**: a loss of electric power applies the brake automatically.
> - One shoe is self-energizing and the opposite shoe is de-energizing; always size the shoe width $w$ from the **heavier-loaded (self-energizing) shoe** using $A_b = w(2r\sin\theta)$ and $p_b = R_{N,\max}/A_b$.

> [!example] Worked Example 4. Elevator brake, shoe width and heat (Khurmi Example 25.5)
> An elevator rope drum of 650 mm diameter carries a 1 m brake drum fitted with four cast-iron shoes, each subtending $45^\circ$. The loaded elevator has a mass of 2000 kg, descends at 2.5 m/s, and must stop in 2.75 m. With $\mu = 0.2$ and allowable bearing pressure $p_b = 0.3\ \text{N/mm}^2$, find the shoe width and the heat generated. *(Khurmi Ch. 25, pp. 929-930)*
>
> **Basis:** Constant deceleration over 2.75 m; each shoe arc is $45^\circ < 60^\circ$, so use $\mu$ directly.
>
> **1. Deceleration, rope load, and required braking torque**
>
> $a = \dfrac{v^2}{2h} = \dfrac{(2.5\ \text{m/s})^2}{2(2.75\ \text{m})} = 1.136\ \text{m/s}^2$
>
> $W = mg + ma = 2000(9.81) + 2000(1.1364) = 21\,893\ \text{N}$
>
> $T_B = W\,r_e = (21\,893\ \text{N})(0.325\ \text{m}) = 7115\ \text{N}\cdot\text{m}$
>
> **2. Tangential and normal force per shoe**
>
> Total tangential force on brake drum $= \dfrac{7115\ \text{N}\cdot\text{m}}{0.50\ \text{m}} = 14\,230\ \text{N}$
>
> Per shoe (4 shoes): $F_t = \dfrac{14\,230}{4} = 3557.6\ \text{N}$
>
> $R_N = \dfrac{F_t}{\mu} = \dfrac{3557.6\ \text{N}}{0.2} = 17\,788\ \text{N}$
>
> **3. Shoe width from allowable bearing pressure**
>
> $A_b = w\,(2r\sin\theta) = w\,(2 \times 500\ \text{mm} \times \sin 22.5^\circ) = 382.68\,w\ \text{mm}^2$
>
> $w = \dfrac{R_N}{p_b\,(382.68)} = \dfrac{17\,788\ \text{N}}{(0.3\ \text{N/mm}^2)(382.68\ \text{mm})} = 154.9\ \text{mm} \approx 155\ \text{mm}$
>
> **4. Heat generated during the stop**
>
> $E = \tfrac12 m v^2 + mgh = \tfrac12(2000)(2.5)^2 + 2000(9.81)(2.75) = 6250 + 53\,955 = 60\,205\ \text{J}$
>
> > [!success] Answer
> > Shoe width $w = 155\ \text{mm}$; heat generated $E = 60.2\ \text{kJ}$.

![[15.9-05-double-shoe-ex256.webp|420]]
*Fig. 25.11. Double shoe brake of Example 25.6: spring force S at 450 mm, normal force $R_N$ at 200 mm, friction force at 135 mm ($175 - 40$) from pivots $O_1$, $O_2$. (Khurmi Ch. 25, p. 931)*

> [!example] Worked Example 5. Double shoe brake, spring force and width (Khurmi Example 25.6)
> A double shoe brake (Fig. 25.11) absorbs $1400\ \text{N}\cdot\text{m}$ on a 350 mm drum. Each shoe subtends $100^\circ$, $\mu = 0.4$, and the bearing pressure limit is $0.3\ \text{N/mm}^2$. Find the spring force $S$ and the shoe width. *(Khurmi Ch. 25, pp. 930-932)*
>
> **Basis:** $2\theta = 100^\circ > 60^\circ$, so use $\mu'$. Drum radius $r = 175\ \text{mm}$.
>
> **1. Equivalent coefficient of friction**
>
> $\theta = 50^\circ$, $2\theta = 100^\circ = 1.7453\ \text{rad}$
>
> $\mu' = \dfrac{4(0.4)\sin 50^\circ}{1.7453 + \sin 100^\circ} = \dfrac{1.2257}{1.7453 + 0.9848} = 0.4489$ (the book rounds to 0.45)
>
> **2. Moments about each pivot ($O_1$ and $O_2$)**
>
> Right shoe (friction opposes $S$): $450\,S = F_{t1}\left(\dfrac{200}{\mu'} + 135\right) \implies F_{t1} = 0.7752\,S$
>
> Left shoe (friction helps $S$): $450\,S = F_{t2}\left(\dfrac{200}{\mu'} - 135\right) \implies F_{t2} = 1.4493\,S$
>
> **3. Spring force $S$**
>
> $T_B = (F_{t1} + F_{t2})\,r \implies 1400 \times 10^3 = (0.7752 + 1.4493)\,S\,(175)$
>
> $S = \dfrac{1\,400\,000}{2.2245 \times 175} = 3596\ \text{N}$[^round]
>
> **4. Shoe width (governed by the heavier-loaded left shoe)**
>
> $R_{N2} = \dfrac{F_{t2}}{\mu'} = \dfrac{1.4493(3596.3)}{0.4489} = 11\,610\ \text{N}$
>
> $A_b = w\,(2 \times 175 \times \sin 50^\circ) = 268.12\,w\ \text{mm}^2$
>
> $w = \dfrac{11\,610}{0.3 \times 268.12} = 144.3\ \text{mm} \approx 144\ \text{mm}$
>
> > [!success] Answer
> > $S \approx 3.60\ \text{kN}$ (the book prints $3587\ \text{N}$); shoe width $w \approx 144\ \text{mm}$.

> [!question] Theory check
> Khurmi Example 25.7 extends this same double-shoe calculation by sizing the closing coil spring for a thrustor brake ($3000\ \text{N}\cdot\text{m}$ on a 1 m drum, $\mu = 0.3$, $70^\circ$ shoes): $S = 4412\ \text{N}$, wire diameter 15 mm, mean coil diameter 90 mm (spring index 6, 8 active coils, allowable shear 500 MPa, design load $W_S = 1.3S$), free length 226 mm, shoe width 37 mm, and release thrust 9624 N *(Khurmi Ch. 25, pp. 932-935)*.

## 6. Simple band brake

Wrap a flexible steel strap lined with woven friction material around three-quarters of a winch drum, anchor one end to the fixed fulcrum pin $O$, and pin the other end to a hand lever at distance $b$ from $O$. Pulling the lever tightens the strap around the drum like a belt on a locked pulley, generating high braking torque from a modest hand pull because friction multiplies exponentially with the wrap angle $\theta$. Because the band wraps around $200^\circ$ to $270^\circ$ of the drum, a simple band brake packs high torque into a compact, lightweight assembly, though it can fail by tearing the steel strap in tension on the tight side $T_1$ or overheating the lining if dragged continuously.

A **band brake** uses a flexible steel band (or leather or rope), usually lined with friction material that wraps part of the drum circumference. In a **simple band brake**, one end of the band is anchored to the fixed fulcrum pin $O$ of the operating lever, and the other end attaches to point $B$ on the lever at perpendicular distance $b$ from $O$ *(Khurmi Ch. 25, p. 935; Llovido, p. 70)*.

![[15.9-06-simple-band-brake.webp|520]]
*Fig. 25.14. Simple band brake: (a) clockwise, (b) anticlockwise rotation. (Khurmi Ch. 25, p. 936)*

From [[Flat Belt Drives and Pulleys]], the capstan equilibrium of a flexible element wrapping a cylinder through angle $\theta$ (in radians) relates the tight-side tension $T_1$ and slack-side tension $T_2$ directly to the braking torque:

> [!info] Simple band brake equations
> With lap angle $\theta$ (radians) and drum radius $r$ (or effective radius $r_e = r + t/2$ when band thickness $t$ is included):
>
> $$\frac{T_1}{T_2} = e^{\mu\theta} \qquad T_B = (T_1 - T_2)\,r$$
>
> Taking lever moments about fulcrum $O$, where $b$ is the perpendicular distance from $O$ to the line of action of the movable band end:
>
> - Drum **clockwise** (Fig. 25.14a, tight end on $B$): $P\,l = T_1\,b$
> - Drum **anticlockwise** (Fig. 25.14b, tight end on $O$, slack end on $B$): $P\,l = T_2\,b$
>
> In Llovido's notation ($F_1, F_2$ for tensions, $A$ for lever effort, $a$ for band-end arm, $a+b$ for total lever length), the slack-end-on-lever effort is $A = \dfrac{2Ta}{D(a+b)(e^{f\theta} - 1)}$ *(Llovido, pp. 71-72)*.
>
> *(Khurmi Ch. 25, pp. 936-937)*

> [!tip] Quick fact: band proportions and width limits
> - Steel band tensile stress: $T_1 = \sigma_t\,w\,t$ (sized on the **tight-side tension** $T_1$).
> - Maximum band width $w$: not over **100 mm** for drums under 1 m diameter, and not over **150 mm** for drums over 1 m diameter.
> - Empirical band thickness: $t \approx 0.005\,d$.
> - Hand-winch steel bands typically use widths of 25 to 200 mm and thicknesses of 3 to 10 mm.
>
> *(Khurmi Ch. 25, p. 937)*

If the band attaches to the opposite side of the fulcrum (Khurmi Fig. 25.15), the force $P$ must act **downward** to tighten the band, and which end carries $T_1$ reverses with the direction of drum rotation.

![[15.9-07-simple-band-ex258.webp|330]]
*Fig. 25.16. Example 25.8: 600 mm drum, $270^\circ$ lap, pin B at 125 mm from O, brake arm 750 mm. (Khurmi Ch. 25, p. 938)*

> [!example] Worked Example 6. Simple band brake, pull and band width (Khurmi Example 25.8)
> A simple band brake on a 600 mm drum rotating at 200 rpm absorbs 35 kW, with $\mu = 0.25$ and lap angle $270^\circ$. One end is fixed at pin $O$ and the other attaches to the brake arm 125 mm from $O$. The straight arm is 750 mm long and perpendicular to the diameter that bisects the lap (Fig. 25.16). Find the pull $P$ at the end of the arm and the width of a 2.5 mm thick steel band stressed to 50 MPa. *(Khurmi Ch. 25, pp. 937-939)*
>
> **Basis:** Drum rotates anticlockwise in Fig. 25.16, making the fixed pin $O$ the tight end ($T_1$) and pin $B$ the slack end ($T_2$).
>
> **1. Band tensions $T_1$ and $T_2$**
>
> $\theta = 270^\circ = \dfrac{3\pi}{2} = 4.7124\ \text{rad}$
>
> $\dfrac{T_1}{T_2} = e^{\mu\theta} = e^{0.25 \times 4.7124} = e^{1.1781} = 3.2482$
>
> $T_B = \dfrac{60 P_w}{2\pi N} = \dfrac{60(35\,000\ \text{W})}{2\pi(200\ \text{rpm})} = 1671.1\ \text{N}\cdot\text{m}$
>
> $T_1 - T_2 = \dfrac{T_B}{r} = \dfrac{1671.1\ \text{N}\cdot\text{m}}{0.30\ \text{m}} = 5570.4\ \text{N}$
>
> $T_2 = \dfrac{5570.4}{3.2482 - 1} = 2477.7\ \text{N}$
>
> $T_1 = 3.2482(2477.7) = 8048.2\ \text{N}$[^round]
>
> **2. Pull at the end of the brake arm**
>
> From Fig. 25.16 geometry, perpendicular moment arm of $T_2$ about $O$: $OD = (125/2)\sec 45^\circ = 62.5\sqrt{2} = 88.39\ \text{mm}$
>
> $750\,P = T_2(88.39) = (2477.7\ \text{N})(88.39\ \text{mm})$
>
> $P = 292.0\ \text{N}$ (acting upward)
>
> **3. Required band width**
>
> $w = \dfrac{T_1}{\sigma_t\,t} = \dfrac{8048.2\ \text{N}}{(50\ \text{N/mm}^2)(2.5\ \text{mm})} = 64.4\ \text{mm}$
>
> > [!success] Answer
> > $P \approx 292\ \text{N}$ upward (the book prints $291\ \text{N}$); band width $w \approx 64.4\ \text{mm}$.

> [!warning] Which end carries $T_2$
> In Worked Example 6, the lever pulls on the **slack** end because the tight end is anchored to fulcrum $O$, which keeps $P$ small. Reversing the drum rotation moves $T_1$ onto the lever arm and multiplies $P$ by $e^{\mu\theta} = 3.25$. Always sketch the drum rotation and label $T_1$ and $T_2$ before writing $\sum M_O = 0$.

Khurmi Example 25.9 applies this same procedure to a 450 mm drum ($3/4$ lap, $225\ \text{N}\cdot\text{m}$, $\mu = 0.25$, which yields $T_1 = 1444\ \text{N}$, $T_2 = 444\ \text{N}$, and $P = 88.8\ \text{N}$) and then completes the hardware sizing for the shaft (30 mm), key ($10 \times 8 \times 54\ \text{mm}$), lever ($10 \times 20\ \text{mm}$), and pins (12 mm diameter, 15 mm long) using the methods of [[Shaft Design]] and [[Keys and Couplings]] *(Khurmi Ch. 25, pp. 939-942)*.

## 7. Differential band brake

In a simple band brake, the tension at the fixed fulcrum pin does zero useful work to assist the operator. A **differential band brake** mounts **both** ends of the band on the pivoting lever $AOC$ on opposite sides of fulcrum $O$, at distances $a = OA$ and $b = OB$. As the operator pushes the lever down, the longer arm $OA$ pulls its band end tight while the shorter arm $OB$ lets its band end pay out slightly so the wrap tightens around the drum. Because the tension on the short arm $b$ pulls in the same rotational sense as the applied effort $P$, the drum's own friction torque helps tighten the band and sharply cuts the required hand or pedal force *(Khurmi Ch. 25, p. 942; Llovido, pp. 70, 72)*.

![[15.9-08-differential-band.webp|520]]
*Fig. 25.19. Differential band brake: (a) clockwise, (b) anticlockwise rotation. (Khurmi Ch. 25, p. 942)*

For the band to tighten when $P$ acts downward at $C$, the arm $OA$ must be longer than $OB$ ($a > b$). Writing $\sum M_O = 0$ translates the two opposing band moments into the required effort $P$:

> [!info] Differential band brake equations
> With $a = OA$ and $b = OB$ ($a > b$), moments about fulcrum $O$:
>
> | Drum rotation | End at $A$ (long arm $a$) | End at $B$ (short arm $b$) | Moment equation |
> |---|---|---|---|
> | Clockwise | Slack, $T_2$ | Tight, $T_1$ | $P\,l + T_1 b = T_2 a \implies P\,l = T_2 a - T_1 b$ |
> | Anticlockwise | Tight, $T_1$ | Slack, $T_2$ | $P\,l + T_2 b = T_1 a \implies P\,l = T_1 a - T_2 b$ |
>
> The tension on the **short** arm $b$ always helps apply the brake. The brake becomes **self-locking** when $P \le 0$:
>
> - Clockwise: $T_2 a \le T_1 b$, equivalently $\dfrac{a}{b} \le \dfrac{T_1}{T_2} = e^{\mu\theta}$
> - Anticlockwise: $T_1 a \le T_2 b$, equivalently $\dfrac{a}{b} \le \dfrac{T_2}{T_1} = e^{-\mu\theta}$ (impossible since $a > b$)
>
> If $OB$ is longer than $OA$ instead, $P$ must act **upward** to tighten the band while the tensions $T_1, T_2$ remain unchanged.
>
> *(Khurmi Ch. 25, pp. 942-943; Llovido, p. 72)*

> [!tip] Quick fact: instant self-locking check for a differential band brake
> A differential band brake with $a > b$ self-locks in the self-energizing direction whenever $a/b \le e^{\mu\theta}$ (equivalently $P \le 0$). If your moment equation produces a **negative** $P$, do not flip a sign to hide it: a negative $P$ is the mathematical proof that the brake is self-locking.

![[15.9-09-differential-ex2510.webp|520]]
*Fig. 25.21 and Fig. 25.22. Example 25.10: $OA = 150\ \text{mm}$, $OB = 35\ \text{mm}$, lever length $500\ \text{mm}$, lap $225^\circ$. (Khurmi Ch. 25, p. 944)*

> [!example] Worked Example 7. Differential band brake, force and self-locking arm (Khurmi Example 25.10)
> A differential band brake has a $225^\circ$ lap on a 350 mm cast-iron drum, braking torque $350\ \text{N}\cdot\text{m}$, and $\mu = 0.3$. Band end $A$ is 150 mm from fulcrum $O$, end $B$ is 35 mm from $O$ on the opposite side, and the lever effort acts 500 mm from $O$ (Fig. 25.21). Find $P$ for clockwise and anticlockwise rotation, and the length $OA$ that makes the brake self-locking for clockwise rotation. *(Khurmi Ch. 25, pp. 943-945)*
>
> **Basis:** $a = OA = 150\ \text{mm} > b = OB = 35\ \text{mm}$, so $P$ acts downward.
>
> **1. Band tensions**
>
> $\theta = 225^\circ = 3.9270\ \text{rad}$; $\mu\theta = 0.3 \times 3.9270 = 1.1781$
>
> $\dfrac{T_1}{T_2} = e^{1.1781} = 3.2482$
>
> $T_1 - T_2 = \dfrac{T_B}{r} = \dfrac{350\ \text{N}\cdot\text{m}}{0.175\ \text{m}} = 2000\ \text{N}$
>
> $T_2 = \dfrac{2000}{3.2482 - 1} = 889.6\ \text{N}$; $T_1 = 2889.6\ \text{N}$[^round]
>
> **2. Effort $P$ for clockwise rotation ($A$ slack, $B$ tight)**
>
> $500\,P = T_2(150) - T_1(35) = 889.6(150) - 2889.6(35) = 133\,440 - 101\,136 = 32\,304\ \text{N}\cdot\text{mm}$
>
> $P = 64.6\ \text{N}$
>
> **3. Effort $P$ for anticlockwise rotation ($A$ tight, $B$ slack)**
>
> $500\,P = T_1(150) - T_2(35) = 2889.6(150) - 889.6(35) = 433\,440 - 31\,136 = 402\,304\ \text{N}\cdot\text{mm}$
>
> $P = 804.6\ \text{N} \approx 805\ \text{N}$
>
> **4. Length $OA$ for self-locking in clockwise rotation ($P = 0$)**
>
> $T_2\,(OA) = T_1\,(OB) \implies OA = \dfrac{T_1}{T_2}(35\ \text{mm}) = 3.2482 \times 35 = 113.7\ \text{mm} \approx 114\ \text{mm}$
>
> > [!success] Answer
> > $P \approx 64.6\ \text{N}$ clockwise (self-energizing), $805\ \text{N}$ anticlockwise; $OA = 114\ \text{mm}$ for self-locking.

Khurmi Examples 25.11 to 25.13 use the same equations. Example 25.11 ($240^\circ$ lap, 600 mm drum, $5 \times 100\ \text{mm}$ band at 50 MPa, arms 150 mm and 75 mm, lever 600 mm) gives $T_1 = 25\,000\ \text{N}$, $T_2 = 7115\ \text{N}$, a **negative** $P$ proving the brake is self-locking, and braking torque $5.37\ \text{kN}\cdot\text{m}$[^ex2511]. Example 25.12 finds $T_1 = 12\,880\ \text{N}$ and $T_2 = 6880\ \text{N}$ for $450\ \text{N}\cdot\text{m}$ (and $27.6\ \text{N}\cdot\text{m}$ in reverse). Example 25.13 finds $P = 863.5\ \text{N}$ for a $1000\ \text{N}\cdot\text{m}$ brake ($\mu = 0.3$, $240^\circ$ lap) and sizes the band ($64 \times 1.25\ \text{mm}$), shaft (50 mm), key ($16 \times 10 \times 50\ \text{mm}$), lever ($21 \times 42\ \text{mm}$), and fulcrum pin (22 mm) *(Khurmi Ch. 25, pp. 945-952)*.

## 8. Band and block brake

Heavy mine hoists and colliery winding drums generate so much heat that a thin continuous fabric lining would char quickly and require stripping the entire band to replace. A **band and block brake** bolts a row of thick wooden or composite blocks to the inside of a flexible steel band. The thick blocks provide high friction and can be unbolted and replaced individually in the field without removing the steel band *(Khurmi Ch. 25, p. 952)*.

![[15.9-10-band-and-block.webp|520]]
*Fig. 25.33. Band and block brake: (a) overall layout, (b) radial and tangential equilibrium on a single block. (Khurmi Ch. 25, p. 952)*

Because friction acts only at $n$ discrete blocks rather than continuously along the steel strap, the band tension steps down across each block. Let each block subtend angle $2\theta$ at the drum centre, with tension $T_1$ entering the first block and $T_1'$ leaving it:

- Radial equilibrium: $(T_1 + T_1')\sin\theta = R_N$
- Tangential equilibrium: $(T_1 - T_1')\cos\theta = \mu R_N$

Dividing the tangential equation by the radial equation eliminates $R_N$ and gives $T_1 - T_1' = \mu\tan\theta\,(T_1 + T_1')$. Solving for $T_1/T_1'$ and compounding across $n$ identical blocks produces the discrete tension ratio.

> [!info] Band and block brake ratio
> $$\frac{T_1}{T_1'} = \frac{1 + \mu\tan\theta}{1 - \mu\tan\theta} \qquad \frac{T_1}{T_2} = \left(\frac{1 + \mu\tan\theta}{1 - \mu\tan\theta}\right)^n \qquad T_B = (T_1 - T_2)\,r_e$$
>
> Here $\theta$ is **half** the angle subtended by one block. Because the steel band sits on the outside of blocks of thickness $t$, the effective drum diameter is $D_e = d + 2t$ (effective radius $r_e = d/2 + t$).
>
> *(Khurmi Ch. 25, pp. 952-953)*

> [!tip] Quick fact: band-and-block versus continuous band
> Always plug **half** a single block's subtended angle ($\theta$, not $2\theta$) into $\tan\theta$, and add **twice the block thickness** to get the effective diameter ($D_e = d + 2t$). As a sanity check, the discrete ratio $\left(\frac{1+\mu\tan\theta}{1-\mu\tan\theta}\right)^n$ is always close to the continuous capstan ratio $e^{\mu(n\cdot 2\theta)}$ for small $\theta$.

> [!example] Worked Example 8. Band and block brake (Khurmi Example 25.14)
> A band and block brake has 12 blocks, each subtending $15^\circ$ at the centre of an 850 mm drum; the blocks are 75 mm thick. It absorbs 225 kW at 240 rpm with $\mu = 0.4$. The slack end attaches at $A$ (150 mm from fulcrum $O$) and the tight end at $B$ (30 mm from $O$ on the opposite side); the lever effort acts 500 mm from $O$. Find the least force $P$ at the lever end. *(Khurmi Ch. 25, pp. 953-955)*
>
> **Basis:** $n = 12$ blocks; half-angle per block $\theta = 15^\circ / 2 = 7.5^\circ$.
>
> **1. Effective diameter**
>
> $D_e = d + 2t = 0.85 + 2(0.075) = 1.00\ \text{m}$
>
> **2. Net braking tension difference**
>
> $T_1 - T_2 = \dfrac{60 P_w}{\pi D_e N} = \dfrac{60(225\,000\ \text{W})}{\pi(1.00\ \text{m})(240\ \text{rpm})} = 17\,904.9\ \text{N}$
>
> **3. Tension ratio and individual tensions**
>
> $\tan 7.5^\circ = 0.13165$
>
> $\dfrac{T_1}{T_2} = \left(\dfrac{1 + 0.4 \times 0.13165}{1 - 0.4 \times 0.13165}\right)^{12} = \left(\dfrac{1.05266}{0.94734}\right)^{12} = 3.5432$
>
> $T_2 = \dfrac{17\,904.9}{3.5432 - 1} = 7040.3\ \text{N}$
>
> $T_1 = 3.5432(7040.3) = 24\,945.2\ \text{N}$[^round]
>
> **4. Operating force $P$ ($OA > OB$, so $P$ acts downward)**
>
> $500\,P = T_2(150) - T_1(30) = 7040.3(150) - 24\,945.2(30) = 1\,056\,045 - 748\,356 = 307\,689\ \text{N}\cdot\text{mm}$
>
> $P = 615.4\ \text{N}$
>
> > [!success] Answer
> > $P \approx 615\ \text{N}$ (the book prints $610.8\ \text{N}$ from a rounded ratio of 3.55).

## 9. Internal expanding shoe brake

Pull the rear wheel and cast-iron drum off a passenger car or light truck and you see two crescent-shaped steel shoes lined with friction material (such as Ferodo) on their outer curved faces, anchored at the bottom on fixed pivot pins $O_1$ and $O_2$ and pushed outward at the top by a cam or hydraulic wheel cylinder. Return springs pull the shoes back off the drum as soon as the driver releases the pedal. Enclosing the shoes inside the rotating drum protects the friction surfaces from road dust, mud, and water, and because the drum drags the leading shoe further into contact, the mechanism delivers built-in self-energizing assist without needing an external power booster for light vehicles *(Khurmi Ch. 25, p. 955)*.

![[15.9-11-internal-expanding.webp|520]]
*Fig. 25.36. Internal expanding shoe brake: (a) assembly layout, (b) forces for anticlockwise drum rotation showing the leading (primary) left shoe and trailing (secondary) right shoe. (Khurmi Ch. 25, p. 955)*

For anticlockwise drum rotation in Fig. 25.36, drum friction pulls the left shoe further into the drum, making it the **leading (primary) shoe**, while pushing the right shoe away from the drum; that right shoe is the **trailing (secondary) shoe**. Let $r$ be the drum inner radius, $b$ the lining width, $p_1$ the peak normal pressure, and $\theta$ the angle of a lining element measured from the line $OO_1$ connecting the drum centre to the shoe pivot.

Because the shoe rotates as a rigid body through a tiny angle around pivot $O_1$, the radial displacement (and therefore wear and contact pressure) of any point on the lining is proportional to its perpendicular distance $O_1B = OO_1\sin\theta$ from the pivot line. Integrating the elemental friction torque $\mu\,p_N\,b\,r\,d\theta \times r$ from lining start $\theta_1$ to lining end $\theta_2$ gives the braking torque and the normal and friction moments about the pivot.

> [!info] Pressure distribution and braking torque (internal shoe)
> Normal pressure distribution:
>
> $$p_N = p_1\sin\theta$$
>
> Braking torque produced by **one shoe** (multiply by 2 for two identical shoes at the same $p_1$):
>
> $$T_B = \mu\,p_1\,b\,r^2\,(\cos\theta_1 - \cos\theta_2)$$
>
> *(Khurmi Ch. 25, p. 956)*

> [!info] Moments about the shoe pivot
> Normal-force moment $M_N$ and friction-force moment $M_F$ about pivot $O_1$ (with $\theta_1, \theta_2$ in **radians** inside $\theta_2 - \theta_1$):
>
> $$M_N = \tfrac12 p_1\,b\,r\,OO_1\left[(\theta_2 - \theta_1) + \tfrac12(\sin 2\theta_1 - \sin 2\theta_2)\right]$$
>
> $$M_F = \mu\,p_1\,b\,r\left[r(\cos\theta_1 - \cos\theta_2) + \frac{OO_1}{4}(\cos 2\theta_2 - \cos 2\theta_1)\right]$$
>
> Operating force at lever distance $l$ from the pivot:
> - **Leading (primary) shoe:** $F_1\,l = M_N - M_F$
> - **Trailing (secondary) shoe:** $F_2\,l = M_N + M_F$
>
> If $M_F \ge M_N$, the leading shoe becomes **self-locking**.
>
> *(Khurmi Ch. 25, pp. 956-957)*

> [!tip] Quick fact: leading versus trailing shoe wear
> Because a hydraulic wheel cylinder applies equal force to both shoes, the leading shoe develops higher lining pressure and carries roughly two-thirds of the braking torque, so it wears faster than the trailing shoe. In cam-actuated or fixed-pressure problems where both shoes reach the same peak pressure $p_1$, the leading shoe requires only about one-third of the trailing shoe's actuating force ($F_1 < F_2$).

![[15.9-12-internal-shoes-ex2515.webp|420]]
*Fig. 25.37. Example 25.15: drum inner radius 150 mm, lining from $\theta_1 = 25^\circ$ to $\theta_2 = 125^\circ$, pivots 100 mm from the centre line, $OO_1 = 100/\cos 25^\circ$. (Khurmi Ch. 25, p. 957)*

> [!example] Worked Example 9. Two internal shoes, torque and forces (Khurmi Example 25.15)
> Two internal expanding shoes act inside a drum of 150 mm inner radius (Fig. 25.37). Lining width $b = 35\ \text{mm}$, normal pressure $p = 0.4\sin\theta\ \text{N/mm}^2$, $\mu = 0.4$, $\theta_1 = 25^\circ$, and $\theta_2 = 125^\circ$. Each actuating force acts at perpendicular distance $l = 200\ \text{mm}$ from its pivot. Find the total braking torque and the actuating forces $F_1$ and $F_2$. *(Khurmi Ch. 25, pp. 957-958)*
>
> **Basis:** Both shoes reach peak pressure $p_1 = 0.4\ \text{N/mm}^2$ at $\theta = 90^\circ$; convert angles to radians for $(\theta_2 - \theta_1)$.
>
> **1. Braking torque**
>
> One shoe: $T_1 = (0.4)(0.4\ \text{N/mm}^2)(35\ \text{mm})(150\ \text{mm})^2(\cos 25^\circ - \cos 125^\circ)$
>
> $T_1 = 126\,000(0.90631 - (-0.57358)) = 186\,465\ \text{N}\cdot\text{mm}$
>
> Two shoes: $T_B = 2(186\,465) = 372\,931\ \text{N}\cdot\text{mm} = 372.9\ \text{N}\cdot\text{m}$
>
> **2. Moments about the shoe pivot**
>
> $OO_1 = \dfrac{100\ \text{mm}}{\cos 25^\circ} = 110.34\ \text{mm}$; $\theta_1 = 0.4363\ \text{rad}$, $\theta_2 = 2.1817\ \text{rad}$
>
> $M_N = \tfrac12(0.4)(35)(150)(110.34)\left[(2.1817 - 0.4363) + \tfrac12(\sin 50^\circ - \sin 250^\circ)\right]$
>
> $M_N = 115\,855\,[1.7453 + 0.5(0.76604 - (-0.93969))] = 301\,013\ \text{N}\cdot\text{mm}$
>
> $M_F = (0.4)(0.4)(35)(150)\left[150(\cos 25^\circ - \cos 125^\circ) + \dfrac{110.34}{4}(\cos 250^\circ - \cos 50^\circ)\right]$
>
> $M_F = 840\,[150(1.47988) + 27.584(-0.34202 - 0.64279)] = 163\,647\ \text{N}\cdot\text{mm}$
>
> **3. Actuating forces $F_1$ (leading) and $F_2$ (trailing)**
>
> $F_1 = \dfrac{M_N - M_F}{l} = \dfrac{301\,013 - 163\,647}{200} = 686.8\ \text{N} \approx 687\ \text{N}$
>
> $F_2 = \dfrac{M_N + M_F}{l} = \dfrac{301\,013 + 163\,647}{200} = 2323.3\ \text{N} \approx 2323\ \text{N}$
>
> > [!success] Answer
> > $T_B \approx 373\ \text{N}\cdot\text{m}$; $F_1 \approx 687\ \text{N}$ (the book prints $685\ \text{N}$); $F_2 \approx 2323\ \text{N}$. The leading shoe requires less than one-third of the trailing shoe's actuating force.

## 10. Self-checks

> [!question]- 1. What energy must a brake absorb when it lowers a load?
> > [!success]- Answer
> > The brake must absorb both the kinetic energy change and the potential energy given up during the descent, $E = E_K + E_P$, where $E_P = mg(h_1 - h_2)$ or $mg\,\bar v\,t$. All of that energy turns into heat in the drum and lining.

> [!question]- 2. Why cannot hydraulic or electric brakes bring a machine to a complete stop?
> > [!success]- Answer
> > Both fluid-drag and eddy-current retarding forces depend on relative velocity and fall to zero as the drum speed approaches zero. A mechanical friction brake is required to bring the member to rest and hold it stationary.

> [!question]- 3. Why is the equivalent coefficient $\mu'$ used, and when does it apply?
> > [!success]- Answer
> > When the shoe contact angle exceeds $60^\circ$, normal pressure is no longer uniform across the arc. Pivoting the shoe equalizes wear along the line of action, and $\mu' = 4\mu\sin\theta/(2\theta + \sin 2\theta)$ gives the effective friction coefficient, which is larger than $\mu$.

> [!question]- 4. What distinguishes a self-energizing brake from a self-locking brake?
> > [!success]- Answer
> > In a self-energizing brake, the friction moment aids the operator so less force $P$ is needed. In a self-locking brake, the friction moment alone applies the brake with $P \le 0$ ($x \le \mu a$ for a single block, or $a/b \le e^{\mu\theta}$ for a differential band). Only a one-way back stop should be self-locking.

> [!question]- 5. Why does a crane hoist use a spring-set double block brake instead of a single block brake?
> > [!success]- Answer
> > Two opposing shoes cancel the radial normal force on the shaft and its bearings, preventing shaft bending, while spring actuation with electromagnet release makes the brake fail-safe if electric power drops.

> [!question]- 6. In a differential band brake, which arm must be longer for the band to tighten, and what does the short arm do?
> > [!success]- Answer
> > The arm carrying the slack end in the working direction ($OA$, with $T_2$) must be longer than $OB$ so that moving the lever takes up net band length. The tight-side tension on the short arm $OB$ adds to the moment of $P$ and assists the operator.

> [!question]- 7. Why does a band and block brake use $D_e = d + 2t$ and half the block angle $\theta$?
> > [!success]- Answer
> > The steel band wraps around the outer face of the blocks of thickness $t$ so the effective diameter increases by $2t$. The force triangle on each block splits the subtended angle $2\theta$ symmetrically in half and places $\tan\theta$ in the step ratio.

> [!question]- 8. What makes the leading shoe of an internal expanding brake different from the trailing shoe?
> > [!success]- Answer
> > Drum friction drags the leading shoe into the drum, reducing its required actuating force to $F_1 l = M_N - M_F$, whereas friction pushes the trailing shoe away so it requires $F_2 l = M_N + M_F$. If $M_F \ge M_N$, the leading shoe self-locks.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1. Energy and temperature rise
Look for a vehicle, flywheel, or elevator stopped in $s$ metres, or a drum temperature rise. Follow three calculator steps: compute total energy $E = \tfrac12 mv^2 + \tfrac12 I\omega^2 + mgh$, divide by stopping distance or rubbing distance to get $F_t = E/s$ or $E/(\pi d N t)$, then compute $T_B = F_t r$ and $\Delta t = E/(m_b c)$. Watch that a slope of "1 in $n$" gives vertical drop $h = s/n$, keep $\omega$ in rad/s, and use the **mean** drum speed $N = (N_1 + N_2)/2$. In a single emergency stop, a car drum typically rises by tens of degrees Celsius, and the required tyre friction coefficient falls between 0.5 and 0.8.

### Pattern 2. Block brake torque or operating force
Recognize single-block or shoe brake problems that ask for lever force $P$ or braking torque $T_B$. First check whether $2\theta > 60^\circ$ (if yes, replace $\mu$ with $\mu'$). Next find $F_t = T_B/r$ and $R_N = F_t/\mu$. Finally write $\sum M_O = 0$ about the fulcrum, checking whether the friction moment adds to or subtracts from $Pl$ for the stated direction of rotation. Reversing rotation flips the sign of $F_t a$, and self-locking occurs at $x \le \mu a$. Always verify that the self-energizing direction yields the smaller effort $P$.

### Pattern 3. Shoe width from allowable bearing pressure
Use this route when allowable bearing pressure $p_b$ and required shoe width $w$ appear. Split the total torque or tangential force across the number of shoes first, compute $R_N = F_t/\mu$ (or $F_t/\mu'$ for $2\theta > 60^\circ$), and solve $w = R_N / (p_b \cdot 2r\sin\theta)$ using the shoe with the largest $R_N$. Remember that $\theta$ is **half** the total shoe angle. Typical industrial shoe widths fall between 40 mm and 160 mm.

### Pattern 4. Simple band brake
Apply this sequence when a simple band wraps a drum over a given lap angle to absorb power. Find $T_B = 60P_w/(2\pi N)$, solve $T_1 - T_2 = T_B/r$ jointly with $T_1/T_2 = e^{\mu\theta}$, write the lever moment $Pl = T_1 b$ or $T_2 b$ depending on which end sits on the movable pin, and size the band width from $w = T_1/(\sigma_t t)$. Convert $\theta$ to radians before exponentiating (Khurmi's $2.3\log_{10}$ form matches $e^{\mu\theta}$ within 0.5%). For $\mu\theta \approx 1.2$, expect $T_1/T_2 \approx 3.3$.

### Pattern 5. Differential band brake and self-locking
Expect two lever arms $OA$ and $OB$ on opposite sides of the fulcrum, often paired with a self-locking check. Compute $T_1$ and $T_2$ exactly as in Pattern 4, then write $Pl = T_A a - T_B b$ with $T_1$ and $T_2$ assigned according to drum rotation. For the self-locking limit, set $P = 0$ to obtain $a/b = T_1/T_2 = e^{\mu\theta}$. If a problem yields a negative $P$, keep the sign and report that the brake is self-locking.

### Pattern 6. Band and block brake
Watch for $n$ discrete blocks, a subtended angle $2\theta$ per block, and block thickness $t$. Take $\theta$ as half one block's angle, compute $T_1/T_2 = [(1 + \mu\tan\theta)/(1 - \mu\tan\theta)]^n$, use effective diameter $D_e = d + 2t$ for $T_1 - T_2 = 60P_w/(\pi D_e N)$, and finish with the lever moment equation. The discrete tension ratio should sit slightly below the continuous capstan value $e^{\mu \cdot n \cdot 2\theta}$.

### Pattern 7. Internal expanding shoes
Identify automotive drum problems from leading/trailing shoes, $p = p_1\sin\theta$, or cam actuation. Compute one-shoe torque $T_1 = \mu p_1 b r^2(\cos\theta_1 - \cos\theta_2)$ and double it for two identical shoes, evaluate $M_N$ and $M_F$ with angles in radians inside $(\theta_2 - \theta_1)$, then compute $F_1 = (M_N - M_F)/l$ and $F_2 = (M_N + M_F)/l$. Check that $F_1 < F_2$ and $M_F < M_N$ (otherwise the leading shoe locks).

## Appendix A. Formula sheet

| Quantity | Formula | Units / notes |
|---|---|---|
| Energy absorbed | $E = \tfrac12 m(v_1^2 - v_2^2) + \tfrac12 I(\omega_1^2 - \omega_2^2) + mg(h_1 - h_2)$ | J; drop $h = s/n$ on 1 in $n$ slope |
| Braking force and torque | $F_t = E/(\pi d N t)$ or $E/s$; $T_B = F_t\,r$ | N, N·m; $N = (N_1+N_2)/2$ in rev/s |
| US-unit friction horsepower | $\text{fhp} = \dfrac{F\,v_m}{33\,000} = \dfrac{T_f\,n}{63\,000}$ | hp; $v_m$ in fpm, $T_f$ in in·lb, $n$ in rpm |
| Heat generated | $H_g = \mu R_N v = \mu p A v$ | W (or $E_K + E_P$ in J per stop) |
| Heat dissipated | $H_d = C(t_1 - t_2)A_r$ | W; $C \approx 29.5$ to $44\ \text{W/(m}^2\cdot{}^\circ\text{C)}$ |
| Drum temperature rise | $\Delta t = H_g / (m_b c)$ | $^\circ\text{C}$; cast iron $c \approx 520\ \text{J/(kg}\cdot{}^\circ\text{C)}$ |
| Equivalent friction ($2\theta > 60^\circ$) | $\mu' = \dfrac{4\mu\sin\theta}{2\theta + \sin 2\theta}$ | $2\theta$ in radians in denominator |
| Shoe projected area & pressure | $A_b = w(2r\sin\theta)$; $p_b = R_N / A_b$ | $\text{mm}^2$, $\text{N/mm}^2$; $\theta$ = half shoe angle |
| Single block, $F_t$ through $O$ | $R_N = Pl/x$; $T_B = \mu Plr / x$ | N, N·m (either direction) |
| Single block, $F_t$ offset by $a$ | $R_N = Pl/(x \pm \mu a)$; $T_B = \mu Plr/(x \pm \mu a)$ | minus sign when friction helps $P$ |
| Self-locking, single block | $x \le \mu a$ | back stop only |
| Band tensions and torque | $T_1 / T_2 = e^{\mu\theta}$; $T_B = (T_1 - T_2)r$ | $\theta$ in radians |
| Band tensile stress & thickness | $T_1 = \sigma_t\,w\,t$; $t \approx 0.005\,d$ | sized on tight side $T_1$ |
| Simple band moment | $Pl = T_1 b$ or $Pl = T_2 b$ | depends on which end is on lever |
| Differential band moment | $Pl = T_2 a - T_1 b$ (cw) or $T_1 a - T_2 b$ (ccw) | self-locking when $P \le 0$ ($a/b \le e^{\mu\theta}$) |
| Band and block ratio | $\dfrac{T_1}{T_2} = \left(\dfrac{1 + \mu\tan\theta}{1 - \mu\tan\theta}\right)^n$; $D_e = d + 2t$ | $\theta$ = half one block angle |
| Internal shoe pressure & torque | $p_N = p_1\sin\theta$; $T_B = \mu p_1 b r^2(\cos\theta_1 - \cos\theta_2)$ | per shoe; double for two shoes |
| Internal shoe moments & forces | $F_1 l = M_N - M_F$ (leading); $F_2 l = M_N + M_F$ (trailing) | self-locks if $M_F \ge M_N$ |
| Recommended $p\,v$ limits | $0.98 \times 10^6$; $1.93 \times 10^6$; $2.90 \times 10^6$ | $\text{N}\cdot\text{m/(m}^2\cdot\text{s)}$ |

## Appendix B. Board traps

1. **Equivalent friction $\mu'$** applies only when the shoe contact angle exceeds $60^\circ$; do not apply it to short shoes ($2\theta \le 60^\circ$).
2. **Radians in $\mu'$ and $e^{\mu\theta}$:** plugging degrees into $2\theta + \sin 2\theta$ or $e^{\mu\theta}$ destroys the answer.
3. **Direction of rotation** reverses the sign of the friction moment in block brakes and swaps $T_1$ and $T_2$ in band brakes; always redraw the rotation arrow first.
4. **Self-locking thresholds:** $x \le \mu a$ for a single block brake, $P \le 0$ (or $a/b \le e^{\mu\theta}$) for a differential band brake, and $M_F \ge M_N$ for an internal expanding leading shoe.
5. **Back stop versus service brake:** a back stop is intentionally self-locking; a working service brake must be self-energizing without self-locking.
6. **Band and block geometry:** $\theta$ is half the angle of one block, and the effective diameter includes twice the block thickness ($D_e = d + 2t$).
7. **Hydraulic and electric brakes** cannot bring a machine to rest because their retarding force vanishes at zero speed.
8. **Permissible lining temperatures:** 65 to 70 °C for leather, fibre, and wood; 90 to 105 °C for asbestos and slightly lubricated metal; 180 to 225 °C for automobile asbestos blocks.
9. **Band width limits:** 100 mm maximum for drums under 1 m diameter; 150 mm maximum for drums over 1 m diameter.
10. **Standard applications tested on the board:** single/double block brakes on railway trains and electric cranes; internal expanding shoe brakes on motor cars and light trucks.
11. **Brake binding versus brake fade:** **binding** occurs when the drum expands or clearance is too tight so the lining drags continuously; **fade** is the drop in friction coefficient when the lining overheats.
12. **Llovido/Faires symbol swap:** Philippine board problems often write $f$ for $\mu$, $F_1, F_2$ for $T_1, T_2$, and $A$ for $P$; map symbols before substituting.

## Appendix C. Source index

### 1. Khurmi and Gupta (Chapter 25)

Printed pages are the book's own (PDF page is 21 higher).

| Printed page | Book content | Pack section |
|---|---|---|
| 917-919 | 25.1, 25.2 introduction and energy absorbed | 1 |
| 920-923 | 25.3, 25.4 heat, $p\,v$, linings; Tables 25.1, 25.2; Example 25.1 | 1, 2 |
| 923-924 | 25.5 types of brakes | 3 |
| 924-928 | 25.6, 25.7 single and pivoted block; Figs. 25.1 to 25.5; Examples 25.2 to 25.4 | 4 |
| 929-935 | 25.8 double block; Examples 25.5 to 25.7 | 5 (25.7 summarized) |
| 935-942 | 25.9 simple band; Examples 25.8, 25.9 | 6 (25.9 summarized) |
| 942-952 | 25.10 differential band; Examples 25.10 to 25.13 | 7 (25.11 to 25.13 summarized) |
| 952-955 | 25.11 band and block; Example 25.14 | 8 |
| 955-958 | 25.12 internal expanding; Example 25.15 | 9 |
| 958-961 | Exercises, questions, objective questions | not used |

### 2. Llovido (Section P) and Faires (Section 16)

| Source pages | Content | Pack section |
|---|---|---|
| Llovido pp. 70-72 | Section P: definitions, radial/axial classification, pivoted shoe, simple and differential band equations ($f, F_1, F_2, A$) | 1, 3, 4, 6, 7, Appendix A |
| Faires Sec. 16, pp. 800-804 | US-unit brake energy $U_f$, friction horsepower $\text{fhp}$, cast-iron drum temperature rise ($c = 101\ \text{ft}\cdot\text{lb}/(\text{lb}\cdot{}^\circ\text{F})$) | 1, Appendix A |

### 3. Figure manifest (`.webp` in `Images/`)

| File | Section | Origin |
|---|---|---|
| `15.9-00a-brake-energy-and-forces.webp` | 1 | Generated schematic: drum rim FBD and 1-in-$n$ slope geometry |
| `15.9-00b-brake-heat-pv-limits.webp` | 2 | Generated chart: lining temperature ceilings and Table 25.1 $p\,v$ limits |
| `15.9-00-brake-system-layout.webp` | 3 | Khurmi Ch. 25, p. 918 (converted to WebP) |
| `15.9-01-single-block-fulcrum-line.webp` | 4 | Khurmi Fig. 25.1, p. 924 (converted to WebP) |
| `15.9-02-single-block-below-fulcrum.webp` | 4 | Khurmi Fig. 25.2, p. 925 (converted to WebP) |
| `15.9-03-pivoted-shoe-and-ex252.webp` | 4.1 | Khurmi Figs. 25.4 & 25.5, p. 927 (converted to WebP) |
| `15.9-04-block-brake-ex253-ex254.webp` | 4.1 | Khurmi Figs. 25.6 & 25.7, p. 928 (converted to WebP) |
| `15.9-05-double-shoe-ex256.webp` | 5 | Khurmi Fig. 25.11, p. 931 (converted to WebP) |
| `15.9-06-simple-band-brake.webp` | 6 | Khurmi Fig. 25.14, p. 936 (converted to WebP) |
| `15.9-07-simple-band-ex258.webp` | 6 | Khurmi Fig. 25.16, p. 938 (converted to WebP) |
| `15.9-08-differential-band.webp` | 7 | Khurmi Fig. 25.19, p. 942 (converted to WebP) |
| `15.9-09-differential-ex2510.webp` | 7 | Khurmi Figs. 25.21 & 25.22, p. 944 (converted to WebP) |
| `15.9-10-band-and-block.webp` | 8 | Khurmi Fig. 25.33, p. 952 (converted to WebP) |
| `15.9-11-internal-expanding.webp` | 9 | Khurmi Fig. 25.36, p. 955 (converted to WebP) |
| `15.9-12-internal-shoes-ex2515.webp` | 9 | Khurmi Fig. 25.37, p. 957 (converted to WebP) |

[^round]: The book rounds intermediate values (for example $\mu' = 0.385$ and $0.45$, $e^{\mu\theta} = 3.25$, a band ratio of $3.55$) and therefore prints slightly different final answers: Example 25.2, $83.75\ \text{N}\cdot\text{m}$; Example 25.6, $S = 3587\ \text{N}$; Example 25.8, $T_1 = 8027\ \text{N}$ and $P = 291\ \text{N}$; Example 25.10, $P = 64\ \text{N}$; Example 25.14, $T_1 = 24\,920\ \text{N}$ and $P = 610.8\ \text{N}$. The values in this pack are carried unrounded; the differences are under 0.5%, except Example 25.14 where the book's rounded ratio moves $P$ by 0.7%.

[^ex2511]: In Example 25.11 the book uses $T_1/T_2 = 3.53$ (from $2.3\log_{10}$), which yields $P = -1355\ \text{N}$ and $T_B = 5375\ \text{N}\cdot\text{m}$. With $e^{1.2566} = 3.514$ the values are $T_2 = 7115\ \text{N}$, $P = -1346\ \text{N}$, and $T_B = 5365\ \text{N}\cdot\text{m}$. The conclusion that $P$ is negative and the brake is self-locking does not change.
