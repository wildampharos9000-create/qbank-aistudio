---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Mechanics of Deformable Bodies
topic: "Columns & combined loading"
subtopic:
  - Columns & combined loading
concepts:
  - crushing vs buckling failure
  - end-fixity coefficient and effective length
  - slenderness ratio
  - Euler buckling load and limitations
  - Rankine-Gordon formula
  - J.B. Johnson straight-line and parabolic formulas
  - eccentric loading and secant formula
  - piston rods, valve push rods, and connecting rods
sources:
  - "Khurmi and Gupta, A Textbook of Machine Design, Ch. 16 Columns and Struts, pp. 600-620"
status: unread
board-subject: MD
tags:
  - mechanics-of-deformable-bodies
  - reading-pack
  - columns
semester: 3rd Year - 1st Semester
---
# Columns and Struts

> [!abstract] Overview
> - **Section 1** defines struts, columns, crushing versus buckling failure, and the four standard end conditions with end-fixity coefficients $C$ and effective lengths $L$.
> - **Section 2** derives Euler's crippling load, slenderness ratio, and the mild-steel slenderness limit (Examples 16.1 and 16.2).
> - **Section 3** covers Rankine's formula and J.B. Johnson's straight-line and parabolic formulas for short and intermediate columns.
> - **Section 4** develops eccentric column loading and the secant formula.
> - **Section 5** applies column theory to machine members: piston rods, valve push rods, and I-section connecting rods (Examples 16.3 to 16.6).

**Source.** Khurmi and Gupta, *A Textbook of Machine Design*, Chapter 16 (*Columns and Struts*, pp. 600-620), cited as *(Khurmi Ch. 16, p. n)* using printed page numbers. Board-exam conventions from Faires and PRC board problems are flagged in Quick-fact boxes and Appendix B.

**How to read this pack.** Every column problem starts with two checks: (1) what are the **end conditions** (giving effective length $L$ or fixity factor $C$), and (2) which **axis** has the smaller $I$ and $k$ (the column always buckles about its weakest axis). Read Sections 1 to 3 first for all general column questions, then Section 4 for eccentric loads.

**Assumed background.** Direct compressive stress, moment of inertia $I$, radius of gyration $k = \sqrt{I/A}$, and bending stress $\sigma = M y / I$, from [[D3B.0 Course Overview|Mechanics of Deformable Bodies]]. The question-bank note is [[Columns & combined loading]].

## 1. Columns, struts, and end conditions

> [!info] Strut and column
> A **strut** is any machine or structural member subjected to an **axial compressive force** (horizontal, inclined, or vertical). A vertical strut is called a **column**, pillar, or stanchion. Common machine struts are piston rods, valve push rods, connecting rods, and jack screws.
>
> *(Khurmi Ch. 16, p. 600)*

A compression member can fail two ways *(Khurmi Ch. 16, pp. 600-601)*:
1. **Crushing:** short, stocky members ($l/d < 8$, or $l/k < 32$ in board MCQs) fail when the direct compressive stress $W/A$ reaches the **crushing stress** $\sigma_c$.
2. **Buckling (elastic instability):** long, slender members ($l/d > 30$) deflect laterally and collapse at a **buckling (critical or crippling) load** $W_{cr}$ that is **less than the crushing load**. Buckling always takes place about the axis of **least moment of inertia** $I_{\min}$ (least radius of gyration $k_{\min}$).

> [!tip] Quick fact
> In board MCQs, a column with slenderness ratio $L/k < 32$ is classified as a **short column**; **Rankine-Gordon** applies to both short and long columns; the **straight-line formula** is applied to **cast-iron columns**; and **hollow sections** are preferred for eccentrically loaded struts because they place material farther from the neutral axis for a larger radius of gyration $k$.

### 1.1 Standard end conditions

Euler's theory analyzes four idealized end conditions *(Khurmi Ch. 16, pp. 601-604)*:

![[13.1-01-end-conditions.png|540]]
*Fig. 16.1. Four standard column end conditions: (a) both ends hinged, (b) both ends fixed, (c) one end fixed and one hinged, (d) one end fixed and one free. (Khurmi Ch. 16, p. 601)*

| End condition | End-fixity coefficient $C$ | Equivalent (effective) length $L$ | Board / Faires factor $K$ ($L_e = K l$) |
|---|---|---|---|
| Both ends hinged (pinned) | $1$ | $l$ | $1.0$ |
| Both ends fixed (clamped) | $4$ | $l / 2$ | $0.5$ |
| One end fixed, one hinged | $2$ | $l / \sqrt{2} \approx 0.707\,l$ | $0.7$ |
| One end fixed, one free | $0.25$ | $2\,l$ | $2.0$ |

*Table 16.1 / 16.2. End-fixity coefficient $C$ and equivalent length $L$ for actual length $l$. (Khurmi Ch. 16, pp. 602, 604)*

> [!tip] Quick fact
> For one end fixed and the other pinned, Khurmi uses $C = 2$ ($L = l/\sqrt{2} = 0.707\,l$), whereas US/Faires structural codes use $K = 0.7$ (theoretical) or $0.8$ (recommended). For small differences, check which convention the problem states.

## 2. Euler's column formula and slenderness ratio

Euler derived the critical buckling load assuming a **perfectly straight**, **uniform**, **homogeneous, isotropic, elastic** column under a **truly axial** load, neglecting direct compression and self-weight *(Khurmi Ch. 16, pp. 602-603)*:

$$W_{cr} = \frac{C \pi^2 E I}{l^2} = \frac{\pi^2 E I}{L^2} = \frac{\pi^2 E A}{(L/k)^2}$$

where $E$ is Young's modulus, $I = A k^2$ is the **least** moment of inertia, $k = \sqrt{I/A}$ is the **least radius of gyration**, and $L/k$ is the **slenderness ratio** (the ratio of equivalent length $L$ to least radius of gyration $k$).

### 2.1 Limitations of Euler's formula

Dividing $W_{cr}$ by $A$ gives the **crippling stress**:

$$\sigma_{cr} = \frac{\pi^2 E}{(L/k)^2}$$

Because $\sigma_{cr}$ cannot exceed the crushing stress $\sigma_c$ of the material, Euler's formula breaks down below a limiting slenderness ratio *(Khurmi Ch. 16, pp. 603-604)*:
- **Khurmi (mild steel, $\sigma_c = 330\text{ MPa}$, $E = 210\text{ GPa}$, $C = 1$):** $(l/k)^2 = \pi^2(210 \times 10^3)/330 = 6281 \implies l/k \approx 80$. Euler's formula is valid only for $L/k \ge 80$.
- **Board / Faires (transition to Johnson's parabolic formula):** $(L/k)_{\text{trans}} = \sqrt{\frac{2\pi^2 E}{\sigma_y}}$. Euler applies when $L/k$ exceeds this transition value.

> [!example] Worked Example 1. T-section strut (Khurmi Example 16.1)
> A T-section $150\text{ mm} \times 120\text{ mm} \times 20\text{ mm}$ is used as a $4\text{ m}$ strut hinged at both ends, with $E = 200\text{ kN/mm}^2$. Find the crippling load. *(Khurmi Ch. 16, pp. 604-605)*
>
> 1. **Centroid from top of flange:** $a_1 = 150 \times 20 = 3000\text{ mm}^2$ ($y_1 = 10\text{ mm}$); $a_2 = 100 \times 20 = 2000\text{ mm}^2$ ($y_2 = 70\text{ mm}$).
>    $\bar{y} = \dfrac{3000(10) + 2000(70)}{5000} = 34\text{ mm}$.
> 2. **Moments of inertia:**
>    $I_{XX} = \frac{150(20)^3}{12} + 3000(24)^2 + \frac{20(100)^3}{12} + 2000(36)^2 = 6.09 \times 10^6\text{ mm}^4$ (book: $6.1 \times 10^6\text{ mm}^4$).
>    $I_{YY} = \frac{20(150)^3}{12} + \frac{100(20)^3}{12} = 5.69 \times 10^6\text{ mm}^4$ (book: $5.7 \times 10^6\text{ mm}^4$).
> 3. **Buckling axis and load:** $I_{YY} < I_{XX}$, so buckling occurs about Y–Y. Both ends hinged gives $L = l = 4000\text{ mm}$.
>    $W_{cr} = \dfrac{\pi^2(200 \times 10^3)(5.69 \times 10^6)}{4000^2} = 702.2\text{ kN}$ (book: $703\text{ kN}$ using $5.7 \times 10^6$).
>
> > [!success] Answer
> > $W_{cr} = 702\text{ kN}$ (book: $703\text{ kN}$).

> [!example] Worked Example 2. Fixed-end I-section strut (Khurmi Example 16.2)
> An I-section $400\text{ mm} \times 200\text{ mm} \times 10\text{ mm}$, $6\text{ m}$ long, has both ends fixed ($E = 200\text{ kN/mm}^2$). Find Euler's crippling load. *(Khurmi Ch. 16, pp. 605-606)*
>
> 1. **Moments of inertia:**
>    $I_{XX} = \dfrac{200(400)^3 - 190(380)^3}{12} = 1.98 \times 10^8\text{ mm}^4$ (book: $200 \times 10^6\text{ mm}^4$).
>    $I_{YY} = 2\left(\dfrac{10 \times 200^3}{12}\right) + \dfrac{380 \times 10^3}{12} = 13.365 \times 10^6\text{ mm}^4$.
> 2. **Buckling load ($L = l/2 = 3000\text{ mm}$, $I = I_{YY}$):**
>    $W_{cr} = \dfrac{\pi^2(200 \times 10^3)(13.365 \times 10^6)}{3000^2} = 2931\text{ kN}$ (book: $2930\text{ kN}$).
>
> > [!success] Answer
> > $W_{cr} = 2930\text{ kN}$.

## 3. Rankine's and Johnson's formulas

### 3.1 Rankine's (Rankine-Gordon) formula

For intermediate columns where neither pure crushing nor pure Euler buckling acts alone, Rankine combined the reciprocals of the crushing load $W_C = \sigma_c A$ and the Euler load $W_E = \pi^2 E I / L^2$ *(Khurmi Ch. 16, pp. 606-607)*:

$$\frac{1}{W_{cr}} = \frac{1}{W_C} + \frac{1}{W_E} \implies W_{cr} = \frac{\sigma_c A}{1 + a\left(\frac{L}{k}\right)^2}$$

where $a = \frac{\sigma_c}{\pi^2 E}$ is **Rankine's constant**. For short columns $W_E \gg W_C$ so $W_{cr} \approx W_C$; for long columns $W_C \gg W_E$ so $W_{cr} \approx W_E$.

| Material | Crushing stress $\sigma_c$ (MPa) | Rankine's constant $a = \sigma_c / (\pi^2 E)$ |
|---|---|---|
| Wrought iron | 250 | $1 / 9000$ |
| Cast iron | 550 | $1 / 1600$ |
| Mild steel | 320 | $1 / 7500$ |
| Timber | 50 | $1 / 750$ |

*Table 16.3. Crushing stress and Rankine's constant. (Khurmi Ch. 16, p. 607)*

### 3.2 J.B. Johnson's formulas

For short and intermediate ductile columns, J.B. Johnson proposed *(Khurmi Ch. 16, pp. 607-608)*:

1. **Straight-line formula** (often used for cast iron):
   $$W_{cr} = A\,\sigma_y\left[1 - \frac{2}{3\pi}\sqrt{\frac{\sigma_y}{3 C E}}\left(\frac{L}{k}\right)\right]$$
2. **Parabolic formula** (standard for short ductile steel columns):
   $$W_{cr} = A\,\sigma_y\left[1 - \frac{\sigma_y}{4 C \pi^2 E}\left(\frac{L}{k}\right)^2\right] = A\,\sigma_y\left[1 - \frac{\sigma_y (L/k)^2}{4\pi^2 E}\right]$$

![[13.1-02-johnson-euler-curves.png|480]]
*Fig. 16.4. Safe stress $W_{cr}/A$ versus slenderness ratio $L/k$ for mild steel ($\sigma_y = 210$ MPa, hinged ends): Johnson's parabolic curve is tangent to Euler's curve at $L/k = 140$, and the straight line is tangent at $L/k = 180$. (Khurmi Ch. 16, p. 608)*

> [!tip] Quick fact
> When using Faires' notation with effective length $L_e = K l$, do **not** put $C$ into the denominator of Johnson's parabolic formula — the end condition is already inside $L_e$. With design factor $N$, the safe load is $W_{\text{safe}} = W_{cr}/N$.

## 4. Long columns under eccentric loading

When an axial load $W$ acts at an **eccentricity** $e$ from the centroidal axis of a hinged column of length $l$, the lateral deflection $\delta$ amplifies the bending moment to $M_{\max} = W(e + \delta)$ *(Khurmi Ch. 16, pp. 608-609)*.

![[13.1-03-eccentric-column.png|440]]
*Fig. 16.5. Long column hinged at both ends under an eccentric load $W$ at eccentricity $e$. (Khurmi Ch. 16, p. 608)*

Solving the beam-column differential equation gives the **secant formula** for maximum compressive stress:

$$M_{\max} = W e \sec\left(\frac{L}{2}\sqrt{\frac{W}{E I}}\right)$$

$$\sigma_{\max} = \frac{W}{A}\left[1 + \frac{e y_c}{k^2}\sec\left(\frac{L}{2k}\sqrt{\frac{W}{E A}}\right)\right]$$

where $y_c$ (also written $c$ in board problems) is the distance from the centroidal axis to the extreme compression fibre, $e y_c / k^2$ is the **eccentricity ratio**, and the angle inside $\sec(\cdot)$ is in **radians**. For a **short** column ($L \to 0$), $\sec(0) = 1$, reducing to $\sigma_{\max} = \frac{W}{A} + \frac{W e y_c}{I}$; setting $\sigma_{\max} = 0$ on the tension face of a hollow circular short column gives the **kern limit** $e_{\max} = \frac{D^2 + d^2}{8 D}$.

## 5. Machine-member columns: piston rods, push rods, and connecting rods

### 5.1 Piston rod

A piston rod alternates between tension and compression *(Khurmi Ch. 16, pp. 609-611)*:
- **Short rod ($l/k < 40$):** size by tension/compression $d = D\sqrt{p/\sigma_t}$.
- **Long rod:** treat both ends as **fixed** ($L = l/2$) and size by Euler or Rankine using $W_{cr} = W \times \text{F.S.}$, where $W = \frac{\pi}{4} D^2 p$.

> [!example] Worked Example 3. Steam-engine piston rod (Khurmi Example 16.3)
> A $1.5\text{ m}$ cylinder has maximum steam pressure difference $0.2\text{ N/mm}^2$. The mild-steel piston rod is $3\text{ m}$ long ($E = 200\text{ kN/mm}^2$, $\text{F.S.} = 8$, $\sigma_c = 320\text{ MPa}$, $a = 1/7500$). Find the rod diameter by Euler and Rankine. *(Khurmi Ch. 16, pp. 610-611)*
>
> $W = \dfrac{\pi}{4}(1500)^2(0.2) = 353\,429\text{ N}$; $W_{cr} = 8 \times 353\,429 = 2.827 \times 10^6\text{ N}$; fixed ends give $L = 3000/2 = 1500\text{ mm}$.
>
> 1. **Euler:** $2.827 \times 10^6 = \dfrac{\pi^2(200 \times 10^3)(\frac{\pi}{64}d^4)}{1500^2} \implies d^4 = 65.72 \times 10^6 \implies d = 90.0\text{ mm}$.
> 2. **Rankine ($k = d/4$, $A = \frac{\pi}{4}d^2$):**
>    $2.827 \times 10^6 = \dfrac{320(\frac{\pi}{4}d^2)}{1 + \frac{1}{7500}\left(\frac{1500}{d/4}\right)^2} \implies d^4 - 11\,250\,d^2 - 54 \times 10^6 = 0 \implies d = 122.0\text{ mm}$.
>
> > [!success] Answer
> > Take the larger value: $d = 122\text{ mm}$.

### 5.2 Valve push rod

Overhead-valve push rods seat on spherical bearings, so both ends are **hinged** ($L = l$) and **Euler's formula** applies *(Khurmi Ch. 16, pp. 611-612)*. For a tubular push rod, $I = \frac{\pi}{64}(D^4 - d^4)$ (typically $d = 0.8 D$).

> [!example] Worked Example 4. Hollow valve push rod (Khurmi Example 16.4)
> A $300\text{ mm}$ hollow push rod ($D = 1.25\,d$, $E = 210\text{ kN/mm}^2$) carries $1400\text{ N}$ with $\text{F.S.} = 2.5$. Find $d$ and $D$. *(Khurmi Ch. 16, p. 612)*
>
> $W_{cr} = 2.5 \times 1400 = 3500\text{ N}$; $I = \frac{\pi}{64}[(1.25d)^4 - d^4] = 0.0707\,d^4\text{ mm}^4$; $L = l = 300\text{ mm}$.
>
> $3500 = \dfrac{\pi^2(210 \times 10^3)(0.0707\,d^4)}{300^2} = 1.628\,d^4 \implies d = 6.81\text{ mm}$, $D = 8.51\text{ mm}$ (book: $6.84\text{ mm}$, $8.55\text{ mm}$ using $0.07\,d^4$).
>
> > [!success] Answer
> > $d = 6.84\text{ mm}$, $D = 8.55\text{ mm}$.

### 5.3 Connecting rod

A connecting rod can buckle in two planes *(Khurmi Ch. 16, pp. 612-620)*:
- **In the plane of motion (about X–X):** both ends are **hinged** on the crank and gudgeon pins ($L = l$).
- **Perpendicular to the plane of motion (about Y–Y):** both ends are **fixed** ($L = l/2$).

![[13.1-04-connecting-rod-buckling.png|480]]
*Fig. 16.6. Connecting rod buckling planes: hinged in the plane of motion (about X–X), fixed perpendicular to it (about Y–Y). (Khurmi Ch. 16, p. 613)*

![[13.1-05-connecting-rod-isection.png|340]]
*Fig. 16.7. Standard forged I-section proportions for a connecting rod ($B = 4t$, $H = 5t$, web and flange thickness $t$, $A = 11t^2$). (Khurmi Ch. 16, p. 613)*

Equal buckling strength in both planes requires $\left(\frac{l}{k_{xx}}\right)^2 = \left(\frac{l}{2 k_{yy}}\right)^2 \implies I_{xx} = 4 I_{yy}$. For a rectangular section ($b \times h$), this gives $h/b = 2$ (Khurmi Example 16.5). For the standard **I-section** ($4t \times 5t$, Fig. 16.7), $A = 11\,t^2$, $I_{xx} = \frac{419}{12}t^4$, $I_{yy} = \frac{131}{12}t^4$, and $I_{xx}/I_{yy} = 3.20$ (kept between 3 and 3.5 so buckling governs about X–X).

> [!example] Worked Example 5. I-section connecting rod (Khurmi Example 16.6)
> A petrol-engine connecting rod ($l = 325\text{ mm}$) serves a $110\text{ mm}$ piston with maximum gas pressure $2.5\text{ N/mm}^2$. Find the standard I-section dimensions using Rankine's formula ($\sigma_c = 320\text{ MPa}$, $a = 1/7500$, $\text{F.S.} = 6$). *(Khurmi Ch. 16, pp. 619-620)*
>
> $F_L = \dfrac{\pi}{4}(110)^2(2.5) = 23\,758\text{ N}$ (book: $23\,760\text{ N}$); $W_{cr} = 6 \times 23\,758 = 142\,550\text{ N}$.
>
> $k_{xx}^2 = \dfrac{419/12}{11}t^2 = 3.174\,t^2$; $L = l = 325\text{ mm}$.
>
> $142\,550 = \dfrac{320(11 t^2)}{1 + \frac{325^2}{7500(3.174\,t^2)}} \implies t^4 - 40.5\,t^2 - 179.8 = 0 \implies t = 6.67 \rightarrow 6.8\text{ mm}$.
>
> > [!success] Answer
> > $t = 6.8\text{ mm}$; height $5t = 34\text{ mm}$; width $4t = 27.2\text{ mm}$.

## 6. Self-checks

> [!question]- 1. About which axis does an axially loaded column buckle?
> > [!success]- Answer
> > Always about the axis with the **least moment of inertia** $I_{\min}$ (least radius of gyration $k_{\min}$), unless end restraints differ in the two planes (as in a connecting rod).

> [!question]- 2. Why is Euler's formula unsafe for short columns?
> > [!success]- Answer
> > Euler's formula ignores direct compressive stress $W/A$. At small slenderness ratios $L/k$, $\sigma_{cr} = \pi^2 E / (L/k)^2$ exceeds the material's crushing or yield strength.

> [!question]- 3. Why is $I_{xx}/I_{yy}$ kept around $3.2$ (between $3$ and $3.5$) for an I-section connecting rod?
> > [!success]- Answer
> > Because the rod is hinged about X–X ($L = l$) and fixed about Y–Y ($L = l/2$), equal buckling resistance occurs at $I_{xx} = 4 I_{yy}$. Keeping $I_{xx}/I_{yy} \approx 3.2 < 4$ ensures buckling governs about X–X and the Y–Y plane is automatically safe.

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. Euler buckling load or required diameter/length**
- **Spot it:** "Euler", "slender column", "crippling/buckling load", given $E$ and end conditions.
- **3-Minute Steps:** 1) Find $L = K l$ (hinged $1$, fixed $0.5$, fixed-hinged $0.707$ or $0.7$, fixed-free $2$). 2) Compute least $I$ (for circle $\frac{\pi}{64}d^4$; for rectangle $\frac{1}{12}h b^3$ with $b < h$). 3) $P_{cr} = \pi^2 E I / L^2$; safe load $= P_{cr} / N$.
- **Traps & conventions:** using $I_{\max}$ instead of $I_{\min}$; forgetting $L = l/2$ for fixed ends; using $l$ in cm with $E$ in Pa.
- **Sanity check:** compute $\sigma_{cr} = P_{cr}/A$ and confirm it is below $\sigma_y$.

**Pattern 2. Short or intermediate column (Rankine or J.B. Johnson)**
- **Spot it:** "Rankine", "J.B. Johnson", "parabolic formula", or $L/k < \sqrt{2\pi^2 E/\sigma_y}$ (typically $< 110$–$140$ for steel).
- **3-Minute Steps:** 1) Compute $L/k$ using $k_{\min} = \sqrt{I_{\min}/A}$ ($d/4$ for solid circle). 2) Check transition $\sqrt{2\pi^2 E/\sigma_y}$ if choosing between Johnson and Euler. 3) Apply Rankine $\sigma_c A / [1 + a(L/k)^2]$ or Johnson $A\sigma_y[1 - \sigma_y(L/k)^2/(4\pi^2 E)]$, then divide by $N$.
- **Traps & conventions:** putting $C$ into Johnson's formula when $L$ is already the effective length $K l$.
- **Sanity check:** $P_{cr}$ must be less than the pure crushing load $\sigma_y A$.

**Pattern 3. Eccentric column (secant formula)**
- **Spot it:** "eccentricity $e$", "eccentric ratio $ec/k^2$", "secant formula".
- **3-Minute Steps:** 1) Put calculator in **RADIANS** for $\sec(\frac{L}{2k}\sqrt{\frac{P}{EA}})$. 2) Evaluate $\sigma_{\max} = \frac{P}{A}[1 + \frac{e c}{k^2}\sec(\cdots)]$. 3) Note $P = N \times F_{\text{allow}}$ when solving for design load $F$ at yield $\sigma_y$.
- **Traps & conventions:** leaving the calculator in degrees inside $\sec(\cdot)$; forgetting to multiply $F$ by $N$ inside the nonlinear $\sec(\cdot)$ term.
- **Sanity check:** $\sigma_{\max}$ must exceed the average stress $P/A$.

## Appendix A. Formula sheet

| Quantity | Formula |
|---|---|
| Euler crippling load | $W_{cr} = \frac{C\pi^2 E I}{l^2} = \frac{\pi^2 E I}{L^2} = \frac{\pi^2 E A}{(L/k)^2}$ |
| Effective length $L$ | Hinged $l$; fixed $l/2$; fixed-hinged $l/\sqrt{2}$ (board $0.7l$); fixed-free $2l$ |
| Least radius of gyration | $k = \sqrt{I_{\min}/A}$ (solid circle $d/4$; hollow circle $\frac{1}{4}\sqrt{D^2 + d^2}$) |
| Rankine-Gordon formula | $W_{cr} = \frac{\sigma_c A}{1 + a(L/k)^2}$, $a = \sigma_c / (\pi^2 E)$ (mild steel $1/7500$, CI $1/1600$) |
| Johnson parabolic formula | $W_{cr} = A\sigma_y\left[1 - \frac{\sigma_y(L/k)^2}{4\pi^2 E}\right]$ (for $L/k < \sqrt{2\pi^2 E/\sigma_y}$) |
| Secant formula (eccentric) | $\sigma_{\max} = \frac{W}{A}\left[1 + \frac{e y_c}{k^2}\sec\left(\frac{L}{2k}\sqrt{\frac{W}{E A}}\right)\right]$ (angle in radians) |
| Short-column kern (hollow circle) | $e_{\max} = \frac{D^2 + d^2}{8 D}$ |
| Connecting-rod I-section | $A = 11 t^2$, $I_{xx} = \frac{419}{12}t^4$, $I_{yy} = \frac{131}{12}t^4$, $I_{xx}/I_{yy} = 3.20$ |

## Appendix B. Board traps

1. **Radians in the secant formula:** $\frac{L}{2k}\sqrt{\frac{W}{EA}}$ is in **radians**, never degrees.
2. **Least $I$ governs:** always check both $I_{xx}$ and $I_{yy}$ unless end restraints differ by plane.
3. **Do not double-count $C$:** if you already replaced $l$ by $L = Kl$, set $C = 1$ in Euler and Johnson.
4. **Design factor in secant formula:** because the secant formula is nonlinear in $W$, you must set $W = N F$ inside $\sec(\cdot)$ when solving for allowable load $F$ at yield $\sigma_y$.
5. **Fixed-pinned $K$:** Khurmi uses $L = l/\sqrt{2} = 0.707\,l$; Faires/board keys often use $0.7\,l$.

## Appendix C. Source index

Khurmi and Gupta, *A Textbook of Machine Design*, Chapter 16 (*Columns and Struts*, pp. 600-620; PDF pp. 621-641).

| Printed page | Book content | Pack section |
|---|---|---|
| 600-602 | 16.1–16.3 introduction, crushing vs buckling, end conditions; Fig. 16.1 | 1 |
| 602-606 | 16.4–16.9 Euler's theory, Table 16.1/16.2, limitations; Examples 16.1, 16.2 | 2 |
| 606-608 | 16.10 Rankine's formula, Table 16.3; 16.11 Johnson's formulas; Fig. 16.4 | 3 |
| 608-609 | 16.12 long columns under eccentric loading; Fig. 16.5 | 4 |
| 609-612 | 16.13 piston rod (Example 16.3); 16.14 push rods (Example 16.4) | 5.1, 5.2 |
| 612-620 | 16.15–16.16 connecting rod buckling & inertia forces; Examples 16.5, 16.6 | 5.3 |
