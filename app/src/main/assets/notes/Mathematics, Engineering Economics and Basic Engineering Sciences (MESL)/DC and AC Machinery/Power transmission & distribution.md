---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: DC and AC Machinery
topic: "Power transmission & distribution"
subtopic:
  - "Power transmission & distribution"
  - "Power transmission - fundamentals"
concepts:
  - AC power system architecture, grid voltage tiers, feeders, distributors and service mains
  - high-voltage transmission economics, copper volume scaling, Kelvin's law and economical power factor correction
  - overhead conductor materials (ACSR), skin effect, proximity effect and line transposition
  - transmission line constants (R, L, C), short-line phasors, voltage regulation, transmission efficiency, medium-line models, Ferranti effect and ABCD parameters
  - corona discharge, disruptive and visual critical voltages, air density factor and Peek's corona power loss
  - overhead insulators (pin, suspension, strain, shackle), unequal AC voltage distribution, string efficiency and guard rings
  - overhead line mechanical design, catenary and parabolic sag, unequal-level supports and combined wind and ice loading
  - underground cables, insulation resistance, radial dielectric stress, 3-core belted capacitance, DC distributor voltage drop, SCADA automation and overhead pantograph collectors
sources:
  - "B.L. Theraja & A.K. Theraja, A Textbook of Electrical Technology, Vol. III: Transmission, Distribution and Utilization (23rd ed.), Ch. 40-43 & 50"
status: unread
board-subject: MESL
tags:
  - dc-and-ac-machinery
  - power-transmission
  - reading-pack
semester: 3rd Year - 1st Semester
needs:
  - "[[DC & AC machinery]]"
---

# Power transmission & distribution

> [!abstract] Overview
> - **Section 1** maps the physical power delivery chain from the generating-station alternator bus to the consumer service drop, derives why high voltage shrinks line current and conductor copper volume, covers Kelvin's law and economical power factor correction, and explains why bulk overhead lines use ACSR conductors (Worked Example 1).
> - **Section 2** develops transmission line electrical constants ($R$, $L$, $C$), skin effect, and transposition, then solves short-line voltage regulation and efficiency alongside medium-line Nominal-T and Nominal-$\pi$ models, the Ferranti effect, and generalized $ABCD$ parameters (Worked Example 2).
> - **Section 3** explains corona ionization around high-voltage conductors, disruptive and visual critical voltages, air density and weather effects, and Peek's corona power loss equation (Worked Example 3).
> - **Section 4** covers overhead insulator types, the capacitive network that forces unequal AC voltage sharing along a suspension string, string efficiency calculations, and methods to equalize disc voltage (Worked Example 4).
> - **Section 5** derives the catenary and parabolic sag relations for overhead spans, extends them to combined wind and ice loading and to unequal-height river-crossing towers, and computes ground and mid-span clearances (Worked Examples 5 and 6).
> - **Section 6** covers underground cable insulation resistance and radial dielectric stress, radial and ring-main distribution networks, uniformly loaded DC distributor voltage drops, distribution automation, and electric traction pantograph pickup (Worked Example 7).
> - **Section 7** provides seven folded self-checks, followed by the **Board-Exam Solving Guide (Under 3 Minutes)** and Appendices A through C.

**Sources.** B.L. Theraja & A.K. Theraja, *A Textbook of Electrical Technology, Volume III: Transmission, Distribution and Utilization* (S. Chand, 23rd ed.), cited by chapter and book page as *(Theraja Ch. n, p. x)*. Philippine grid voltage tiers follow standard NGCP transmission and Philippine Electrical Code (PEC) distribution practice.

**How to read this pack.** Section 1 explains why the utility grid uses multiple voltage levels and how conductors are sized economically. Sections 2 and 3 handle the electrical behavior of overhead lines under load and at high electric field gradients. Sections 4 and 5 cover the hardware that holds those conductors in the air (insulator strings and mechanical sag). Section 6 shifts to underground cables, local distribution feeders, and overhead traction pickup. Work through the seven examples in order, because line-to-neutral phase conversion and complex phasor drops recur across every AC calculation.

**Assumed background.** Three-phase $Y$/$\Delta$ line-to-phase conversions, phasor algebra, and active/reactive power triangles from [[Electrical fundamentals & circuits]]; synchronous alternators, step-up and step-down power transformers, power factor correction, and shaft torque $P = T\omega$ from [[DC & AC machinery]]. Grid-scale batteries and renewable interconnection continue in [[Energy storage & grid integration]].

## 1. Power system architecture and conductor economics

### 1.1 From generating station to consumer service drop

A synchronous alternator at a power station generates three-phase power at roughly $11\text{ kV}$ to $24\text{ kV}$ (limited by stator slot insulation thickness, as established in [[DC & AC machinery]]). Immediately outside the powerhouse, a step-up transformer bank raises that voltage to bulk transmission levels, where bare stranded conductors hang from tall galvanized steel lattice towers across tens or hundreds of kilometers *(Theraja Ch. 41, pp. 1603-1604)*. Near a load center, receiving substations step the voltage down to subtransmission lines, distribution substations step it down again to primary feeders running along streets, and pole-mounted or pad-mounted distribution transformers deliver low-voltage secondary power through service mains into buildings *(Theraja Ch. 41, pp. 1604-1605)*.

![[ptd-01-power-system-layout.webp|480]]
*Single-line architecture of a 60 Hz AC power system from generating-station alternator to consumer load, with standard Philippine grid voltage tiers. Adapted from Theraja Ch. 41, pp. 1603-1605.*

| System stage | Typical Philippine voltage (60 Hz) | Typical Theraja (50 Hz) reference | Primary design constraint |
|---|---|---|---|
| Generation bus | $11\text{ kV}$ to $24\text{ kV}$ | $11\text{ kV}$ to $33\text{ kV}$ | Stator winding insulation |
| Primary (bulk) transmission | $500\text{ kV}$, $230\text{ kV}$ (NGCP) | $220\text{ kV}$, $400\text{ kV}$ | Thermal limit, $I^2R$ loss, stability |
| Subtransmission | $138\text{ kV}$, $69\text{ kV}$ | $66\text{ kV}$, $132\text{ kV}$ | Bulk substation & heavy industrial feed |
| Primary distribution (feeders) | $34.5\text{ kV}$, $13.8\text{ kV}$ | $11\text{ kV}$, $6.6\text{ kV}$ | Current-carrying capacity (ampacity) |
| Secondary distribution | $230\text{ V}$ (1-ph), $400/230\text{ V}$ (3-ph) | $400/230\text{ V}$ (3-ph 4-wire) | Permissible voltage drop at consumer |

> [!tip] Quick fact
> In Philippine utility practice (NGCP and PEC), bulk transmission operates at $500\text{ kV}$ and $230\text{ kV}$, subtransmission at $138\text{ kV}$ and $69\text{ kV}$, primary distribution at $34.5\text{ kV}$ and $13.8\text{ kV}$, and standard residential secondary service at $230\text{ V}$, $60\text{ Hz}$.

A distribution network divides physically into three distinct conductor classes *(Theraja Ch. 40, pp. 1570, 1574; Ch. 41, p. 1608)*:

> [!info] Feeder, distributor, and service mains
> A **feeder** connects a substation to a distribution center with **no intermediate load tappings**, so its current is uniform along its entire length and it is sized primarily for **current-carrying capacity (ampacity)** rather than voltage drop.
>
> A **distributor** carries current from a feeding point along a street or plant floor with **tappings taken off at multiple consumer points**, so current decreases along its length and it is sized primarily for **permissible voltage drop** (typically within $\pm 5\%$ to $\pm 6\%$ of nominal).
>
> **Service mains** are the short connecting cables linking the distributor to the consumer's meter and service panel.
>
> *(Theraja Ch. 40, p. 1574; Ch. 41, p. 1608)*

### 1.2 Why high voltage cuts line loss and conductor volume

Consider delivering a fixed three-phase active power $P$ over a distance $l$ at line-to-line voltage $V_L$ and receiving-end power factor $\cos\phi$. The line current is *(Theraja Ch. 41, p. 1609)*:

$$I = \frac{P}{\sqrt{3}\,V_L\cos\phi}$$

Two design bases appear on engineering exams, and they give different scaling powers of $V_L$:

1. **Fixed percentage power loss (or fixed $I^2R$ loss $P_{\text{loss}}$):** The resistance per conductor is $R = \rho l / A$, so total three-phase loss is $P_{\text{loss}} = 3 I^2 R = \frac{P^2 \rho l}{V_L^2 A \cos^2\phi}$. Solving for conductor cross-section $A$ and total copper volume $\mathcal{V} = 3 A l$ gives *(Theraja Ch. 41, pp. 1610-1611)*:

$$\mathcal{V} = \frac{3 P^2 \rho l^2}{P_{\text{loss}}\,V_L^2 \cos^2\phi} \propto \frac{1}{V_L^2 \cos^2\phi}$$

Doubling the transmission voltage for the same power, distance, and percentage loss cuts the required conductor volume to **one-fourth** (a **75% saving**).

2. **Fixed current density $\sigma = I / A$:** Setting $A = I / \sigma$ gives total conductor volume $\mathcal{V} = 3 A l = \frac{\sqrt{3}\,P l}{\sigma V_L \cos\phi} \propto \frac{1}{V_L \cos\phi}$, while total line loss $3 I^2 R = \frac{\sqrt{3}\,\rho \sigma l P}{V_L \cos\phi} \propto \frac{1}{V_L \cos\phi}$ *(Theraja Ch. 40, p. 1573; Ch. 41, p. 1609)*. Under constant current density, doubling the voltage cuts conductor volume in **half** (a **50% saving**).

| Overhead supply system (same power $P$, distance $l$, loss $P_{\text{loss}}$, and max voltage to earth $V_m$) | Relative conductor volume (DC 2-wire mid-point earthed $= 1.0$) |
|---|---|
| DC 2-wire, mid-point earthed | $1.00$ |
| DC 2-wire, one conductor earthed | $4.00$ |
| Single-phase AC, 2-wire mid-point earthed | $2.00 / \cos^2\phi$ |
| Three-phase AC, 3-wire (balanced, neutral earthed) | $0.50 / \cos^2\phi$ |
| Three-phase AC, 4-wire (neutral half-area of outer) | $0.583 / \cos^2\phi$ |

*(Theraja Ch. 41, pp. 1610-1612)*

> [!tip] Quick fact
> For a fixed transmitted power, distance, and percentage power loss, conductor volume scales as $1/(V^2 \cos^2\phi)$. For fixed current density, conductor volume scales as $1/(V \cos\phi)$. Raising voltage cannot continue indefinitely because tower clearances, insulator strings, transformer insulation, and corona loss escalate rapidly above the economical voltage ceiling (roughly $0.6\text{ kV}$ to $0.7\text{ kV}$ per km of line length as a rough planning rule).

### 1.3 Overhead conductors and economic sizing

Bare overhead transmission lines must carry large currents while supporting their own weight plus wind and ice loads across spans of $200\text{ m}$ to $500\text{ m}$. Hard-drawn copper has high conductivity, but it is dense and expensive. Pure aluminum has roughly $60\%$ of copper's conductivity at $30\%$ of its density, so an aluminum conductor of equal resistance weighs half as much as copper, yet lacks tensile strength on its own.

Bulk high-voltage overhead lines therefore almost universally use **ACSR (Aluminum Conductor Steel Reinforced)**: a central core of galvanized high-tensile steel strands surrounded by concentric layers of stranded electrical-grade aluminum wires *(Theraja Ch. 41, p. 1603)*. The steel core carries most of the mechanical tension, the outer aluminum strands carry nearly all the AC current (aided by skin effect), and stranding gives the cable enough flexibility to be wound on reels and strung over pulleys without fatigue.

> [!tip] Quick fact
> Bulk high-voltage overhead transmission lines use **ACSR (Aluminum Conductor Steel Reinforced)** conductors. Stranding provides mechanical flexibility, the galvanized steel core supplies high tensile strength for long spans, and the larger overall diameter of aluminum compared to copper of equal resistance reduces surface electric field stress and raises the corona inception voltage.

Choosing the exact conductor cross-sectional area $A$ trades capital cost against annual energy loss. Annual interest and depreciation on the conductor scale with metal weight ($C_1 A$), while annual $I^2R$ energy loss scales inversely with area ($C_2 / A$). Minimizing total annual cost $L(A) = C_1 A + C_2 / A$ by setting $dL/dA = 0$ yields **Kelvin's law** *(Theraja Ch. 50, pp. 1998-1999)*:

> [!info] Kelvin's law
> The most economical conductor cross-section is the area at which the **annual interest and depreciation on the capital cost of the conductor equals the annual cost of energy wasted in $I^2R$ losses**:
>
> $$C_1 A_{\text{opt}} = \frac{C_2}{A_{\text{opt}}} \implies A_{\text{opt}} = \sqrt{\frac{C_2}{C_1}}$$
>
> *(Theraja Ch. 50, pp. 1998-1999)*

Similarly, when an industrial plant pays a maximum-demand tariff of $A$ currency units per kVA per year and installs power factor correction capacitors costing $C$ currency units per kVAR per year (interest plus depreciation), improving the power factor from $\cos\phi_1$ to $\cos\phi_2$ maximizes net annual savings when *(Theraja Ch. 50, p. 2008)*:

$$\sin\phi_2 = \frac{C}{A}, \qquad \cos\phi_{2,\text{opt}} = \sqrt{1 - \left(\frac{C}{A}\right)^2}$$

Notice that the economical target power factor $\cos\phi_{2,\text{opt}}$ depends only on the tariff-to-capacitor cost ratio $C/A$, not on the starting power factor $\cos\phi_1$. Correcting all the way to unity ($\cos\phi_2 = 1$) is rarely economical because the last few percent of power factor improvement require disproportionately large capacitor banks *(Theraja Ch. 50, p. 2008)*.

> [!example] Worked Example 1. Conductor copper saving when doubling transmission voltage (Theraja Example 40.1)
> A DC 2-wire feeder supplies a constant power $P$ over conductor length $l$ at a sending-end voltage of $220\text{ V}$. Calculate the percentage saving in copper volume if the sending-end voltage is doubled to $440\text{ V}$ while transmitting the same power: (a) assuming the same current density $\sigma$, and (b) assuming the same percentage line power loss. *(Theraja Ch. 40, Example 40.1, pp. 1573-1574)*
>
> **Basis.** Same transmitted power $P$, same length $l$, and same conductor resistivity $\rho$.
>
> **1. Part (a): Constant current density $\sigma$.**
> At $V_1 = 220\text{ V}$, line current is $I_1 = P / V_1$ and area is $A_1 = I_1 / \sigma = P / (220\,\sigma)$. Volume of both conductors:
> $$\mathcal{V}_1 = 2 A_1 l = \frac{2 P l}{220\,\sigma} = \frac{P l}{110\,\sigma}$$
> At $V_2 = 440\text{ V}$, current halves to $I_2 = P / 440$, so total volume is:
> $$\mathcal{V}_2 = 2 A_2 l = \frac{2 P l}{440\,\sigma} = \frac{P l}{220\,\sigma}$$
> Percentage saving in copper:
> $$\%\text{ saving} = \frac{\mathcal{V}_1 - \mathcal{V}_2}{\mathcal{V}_1} \times 100\% = \left(1 - \frac{220}{440}\right) \times 100\% = 50.0\%$$
>
> **2. Part (b): Constant percentage power loss $P_{\text{loss}}$.**
> Line loss is $P_{\text{loss}} = 2 I^2 (\rho l / A) = \frac{2 P^2 \rho l}{V^2 A}$, so area scales as $A \propto 1/V^2$ and volume scales as $\mathcal{V} \propto 1/V^2$:
> $$\frac{\mathcal{V}_2}{\mathcal{V}_1} = \left(\frac{V_1}{V_2}\right)^2 = \left(\frac{220}{440}\right)^2 = \frac{1}{4} = 0.25$$
> Percentage saving in copper:
> $$\%\text{ saving} = (1 - 0.25) \times 100\% = 75.0\%$$
>
> > [!success] Answer
> > Doubling the voltage saves **$50.0\%$** of the copper at constant current density, and **$75.0\%$** of the copper at constant percentage power loss.

## 2. Transmission line electrical constants and short/medium line performance

### 2.1 Distributed line constants and skin effect

Every meter of an overhead transmission line behaves simultaneously as a series resistor $R$, a series inductor $L$, a shunt capacitor $C$, and a tiny shunt leakage conductance $G$ across the insulators *(Theraja Ch. 41, p. 1614)*. Because these parameters are physically spread along the full length of the line, they are called **distributed constants**.

1. **Resistance $R$ and skin effect:** Under direct current, current distributes uniformly across a conductor's cross-section ($R_{\text{DC}} = \rho l / A$). Under alternating current, magnetic flux lines inside the conductor link the inner filaments more heavily than the outer surface filaments. The core therefore has a higher inductive reactance than the outer shell. Current therefore crowds toward the conductor surface, shrinking the effective conducting area and raising $R_{\text{AC}}$ above $R_{\text{DC}}$ *(Theraja Ch. 41, p. 1614)*.

> [!info] Skin effect and proximity effect
> **Skin effect** is the tendency of alternating current to concentrate near the outer surface of a conductor, which raises effective AC resistance above DC resistance. It grows stronger with higher **frequency**, larger **conductor diameter**, higher **permeability**, and higher **conductivity**.
>
> **Proximity effect** is the additional non-uniform current crowding caused by the alternating magnetic field of an adjacent parallel conductor.
>
> *(Theraja Ch. 41, p. 1614)*

2. **Inductance $L$:** For a three-phase overhead line with symmetrically spaced conductors of radius $r$ separated by center-to-center distance $D$ (both in identical length units), the inductance per phase per meter is *(Theraja Ch. 41, p. 1615)*:

$$L = \left(0.5 + 2\ln\frac{D}{r}\right) \times 10^{-7}\ \text{H/m} = 2 \times 10^{-7} \ln\frac{D}{r'}\ \text{H/m}$$

where $r' = r e^{-1/4} = 0.7788\,r$ is the **geometric mean radius (GMR)** of a solid round conductor, accounting for internal flux linkage. When the three phase conductors have unsymmetrical spacings $D_{12}$, $D_{23}$, and $D_{31}$, utilities periodically **transpose** the phases (rotating conductor positions along the route) so that each phase has the same average inductance based on the **geometric mean distance (GMD)** $D_{\text{eq}} = \sqrt[3]{D_{12} D_{23} D_{31}}$ *(Theraja Ch. 41, p. 1615)*.

3. **Capacitance $C$:** Because air is the dielectric between conductors, line-to-neutral capacitance per phase per meter is *(Theraja Ch. 41, p. 1617)*:

$$C = \frac{2\pi\varepsilon_0}{\ln(D_{\text{eq}} / r)}\ \text{F/m} = \frac{0.0556 \times 10^{-9}}{\ln(D_{\text{eq}} / r)}\ \text{F/m}$$

Note that capacitance uses the actual outer radius $r$ (never $r'$) because electric charge resides entirely on the outer surface of the conductor.

> [!tip] Quick fact
> Increasing conductor spacing $D$ **increases** line inductance $L$ and **decreases** line capacitance $C$. Increasing conductor radius $r$ **decreases** $L$ and **increases** $C$. Always use $r' = 0.7788\,r$ for inductance and actual outer radius $r$ for capacitance.

### 2.2 Short transmission lines

Lines are classified by electrical length at $50\text{ Hz}$ or $60\text{ Hz}$:
- **Short lines** ($< 80\text{ km}$, voltages typically $\le 20\text{ kV}$ to $69\text{ kV}$): shunt capacitance current is negligible, so the per-phase model is a lumped series impedance $Z = R + jX_L$ with $I_S = I_R = I$ *(Theraja Ch. 41, p. 1618)*.
- **Medium lines** ($80\text{ km}$ to $240\text{ km}$): total shunt admittance $Y = j\omega C$ is lumped in a **Nominal-T** (capacitance at midpoint) or **Nominal-$\pi$** (half-capacitance $Y/2$ at each end) circuit *(Theraja Ch. 41, pp. 1629-1632)*.
- **Long lines** ($> 240\text{ km}$): distributed hyperbolic parameters ($\cosh\gamma l$, $\sinh\gamma l$) are required.

![[ptd-02-short-line-phasor.webp|480]]
*Per-phase equivalent circuits for short and medium (Nominal-$\pi$) transmission lines and the lagging-power-factor phasor diagram for a short line. Adapted from Theraja Ch. 41, pp. 1618, 1632.*

For a balanced three-phase short line solved on a **per-phase (line-to-neutral)** basis with receiving-end phase voltage $\mathbf{V}_R = V_R \angle 0^\circ$ as reference and current $\mathbf{I} = I(\cos\phi_R - j\sin\phi_R)$ for a lagging load *(Theraja Ch. 41, pp. 1618-1621)*:

$$\mathbf{V}_S = \mathbf{V}_R + \mathbf{I}(R + jX_L)$$

Projecting onto the reference axis gives the exact magnitude $V_S = \sqrt{(V_R\cos\phi_R + IR)^2 + (V_R\sin\phi_R + IX_L)^2}$ (using $\mathbf{I}$ as reference) or the standard engineering approximation valid for small torque angle $\delta$:

$$V_S \approx V_R + I(R\cos\phi_R \pm X_L\sin\phi_R)$$

where $+$ applies to a **lagging** power factor and $-$ applies to a **leading** power factor.

> [!info] Percentage voltage regulation and transmission efficiency
> **Voltage regulation** of a transmission line is the percentage rise in receiving-end voltage when full load is thrown off (at constant sending-end voltage), expressed relative to full-load receiving-end voltage:
>
> $$\%\text{Reg} = \frac{V_{R0} - V_R}{V_R} \times 100\% = \frac{V_S - V_R}{V_R} \times 100\% \quad \text{(for a short line where } V_{R0} = V_S\text{)}$$
>
> **Transmission efficiency** is the ratio of active power delivered at the receiving end to active power injected at the sending end:
>
> $$\eta_{\text{tx}} = \frac{P_R}{P_S} \times 100\% = \frac{P_R}{P_R + 3 I^2 R} \times 100\%$$
>
> *(Theraja Ch. 41, pp. 1621-1622)*

With a **leading** power factor load, the $-IX_L\sin\phi_R$ term can exceed $+IR\cos\phi_R$. In that case $V_S < V_R$, and the line exhibits **negative voltage regulation**.

### 2.3 Medium lines and generalized $ABCD$ constants

In a medium or long line ($80\text{ km}$ or more), line-to-neutral capacitance draws a **charging current** $I_C = \omega C V_R$ that leads the voltage by $90^\circ$. Even when the receiving end is open-circuited ($I_R = 0$), this leading charging current flows through the line's series inductance $X_L$, producing an in-phase voltage rise from sending end to receiving end *(Theraja Ch. 41, p. 1633)*:

> [!info] Ferranti effect
> The **Ferranti effect** is the rise in receiving-end voltage above sending-end voltage ($V_R > V_S$) on an unloaded or lightly loaded medium-to-long AC transmission line, caused by the leading capacitive charging current flowing through the line's series inductive reactance.
>
> For a lossless line of length $l$ (in km) with inductance $L$ and capacitance $C$ per km, the no-load rise is approximately:
>
> $$\Delta V = V_R - V_S \approx \frac{1}{2} \omega^2 L C l^2 V_S$$
>
> *(Theraja Ch. 41, pp. 1633-1634)*

Utilities counter the Ferranti effect during light-load nighttime hours by switching **shunt reactors** onto the receiving bus to absorb excess leading reactive power.

Every linear two-port transmission network can be written compactly in **generalized circuit constants ($ABCD$ parameters)** *(Theraja Ch. 41, pp. 1637-1638)*:

$$\mathbf{V}_S = A\mathbf{V}_R + B\mathbf{I}_R, \qquad \mathbf{I}_S = C\mathbf{V}_R + D\mathbf{I}_R$$

For any symmetrical passive network, $A = D$ and $AD - BC = 1$.

| Line model | $A$ ($= D$) | $B$ ($\Omega$) | $C$ ($\text{S}$) | No-load receiving voltage $V_{R0}$ |
|---|---|---|---|---|
| Short line | $1$ | $Z$ | $0$ | $V_S$ |
| Medium Nominal-T | $1 + \frac{YZ}{2}$ | $Z\left(1 + \frac{YZ}{4}\right)$ | $Y$ | $V_S / |A|$ |
| Medium Nominal-$\pi$ | $1 + \frac{YZ}{2}$ | $Z$ | $Y\left(1 + \frac{YZ}{4}\right)$ | $V_S / |A|$ |

*(Theraja Ch. 41, pp. 1637-1638)*

> [!example] Worked Example 2. Three-phase short line regulation and efficiency before and after PF correction (Theraja Example 41.16)
> A three-phase, $20\text{ km}$ short transmission line delivers a load of $10\text{ MW}$ at $11\text{ kV}$ (line-to-line) and $0.707$ lagging power factor at the receiving end. The line has a resistance of $0.02\ \Omega/\text{km/phase}$ and an inductive reactance of $0.07\ \Omega/\text{km/phase}$. Calculate the percentage voltage regulation and transmission efficiency. Then recalculate both if static capacitors raise the receiving-end power factor to $0.90$ lagging at the same $10\text{ MW}$ load. *(Theraja Ch. 41, Example 41.16, p. 1623)*
>
> **Basis.** Balanced three-phase short line solved per phase (line-to-neutral) with $\mathbf{V}_R$ as reference phasor.
>
> **1. Per-phase voltage and line impedance.**
> $$V_R = \frac{V_{L,R}}{\sqrt{3}} = \frac{11{,}000\text{ V}}{\sqrt{3}} = 6{,}350.85\text{ V/phase}$$
> $$R = (20\text{ km})(0.02\ \Omega/\text{km}) = 0.40\ \Omega/\text{phase}, \qquad X_L = (20\text{ km})(0.07\ \Omega/\text{km}) = 1.40\ \Omega/\text{phase}$$
> $$Z = 0.40 + j1.40\ \Omega/\text{phase}$$
>
> **2. Case (i): Receiving-end power factor $\cos\phi_R = 0.707$ lagging ($\sin\phi_R = 0.7072$).**
> $$I_1 = \frac{P_R}{\sqrt{3}\,V_{L,R}\cos\phi_R} = \frac{10 \times 10^6\text{ W}}{\sqrt{3}(11{,}000\text{ V})(0.707)} = 742.38\text{ A}$$
> $$\mathbf{I}_1 Z = 742.38(0.707 - j0.7072)(0.40 + j1.40) = 944.98 + j524.80\text{ V/phase}$$
> $$\mathbf{V}_{S1} = (6{,}350.85 + 944.98) + j524.80 = 7{,}295.83 + j524.80\text{ V}$$
> $$V_{S1} = \sqrt{7{,}295.83^2 + 524.80^2} = 7{,}314.68\text{ V/phase} \quad (V_{L,S1} = 12.67\text{ kV})$$
> $$\%\text{Reg}_1 = \frac{V_{S1} - V_R}{V_R} \times 100\% = \frac{7{,}314.68 - 6{,}350.85}{6{,}350.85} \times 100\% = 15.18\%$$
> $$P_{\text{loss},1} = 3 I_1^2 R = 3(742.38\text{ A})^2(0.40\ \Omega) = 661.36\text{ kW}$$
> $$\eta_1 = \frac{10{,}000\text{ kW}}{10{,}000\text{ kW} + 661.36\text{ kW}} \times 100\% = 93.80\%$$
>
> **3. Case (ii): Receiving-end power factor improved to $\cos\phi_R = 0.90$ lagging ($\sin\phi_R = 0.4359$).**
> $$I_2 = \frac{10 \times 10^6\text{ W}}{\sqrt{3}(11{,}000\text{ V})(0.90)} = 583.18\text{ A}$$
> $$\mathbf{I}_2 Z = 583.18(0.90 - j0.4359)(0.40 + j1.40) = 565.83 + j633.13\text{ V/phase}$$
> $$V_{S2} = \sqrt{(6{,}350.85 + 565.83)^2 + 633.13^2} = 6{,}945.60\text{ V/phase} \quad (V_{L,S2} = 12.03\text{ kV})$$
> $$\%\text{Reg}_2 = \frac{6{,}945.60 - 6{,}350.85}{6{,}350.85} \times 100\% = 9.36\%$$
> $$P_{\text{loss},2} = 3(583.18\text{ A})^2(0.40\ \Omega) = 408.12\text{ kW}$$
> $$\eta_2 = \frac{10{,}000\text{ kW}}{10{,}000\text{ kW} + 408.12\text{ kW}} \times 100\% = 96.08\%$$
>
> > [!success] Answer
> > At $0.707$ lagging PF: regulation is **$15.18\%$** and efficiency is **$93.80\%$**. Raising the PF to $0.90$ lagging cuts regulation to **$9.36\%$** and boosts efficiency to **$96.08\%$** (cutting line copper loss by $38.3\%$).

## 3. Corona discharge in high-voltage overhead lines

### 3.1 Physical mechanism and observable effects

Air surrounding an overhead conductor is normally an insulator. However, the electric field intensity is concentrated near the curved surface of each conductor. When the alternating voltage between conductors is raised until the surface potential gradient exceeds the **dielectric breakdown strength of air** ($g_0 = 30\text{ kV}_{\text{max}}/\text{cm} = 21.1\text{ kV}_{\text{rms}}/\text{cm}$ at standard conditions of $25^\circ\text{C}$ and $76\text{ cm Hg}$), free electrons accelerate fast enough to ionize air molecules by collision *(Theraja Ch. 41, p. 1641)*.

> [!info] Corona
> **Corona** is the localized self-sustaining electrical discharge (ionization of air) around high-voltage conductors when the surface electric field exceeds the breakdown gradient of air, without causing a complete flashover between phases.
>
> Observable effects: a **violet or bluish luminous glow**, an audible **hissing noise**, formation of **ozone gas** ($\text{O}_3$, which corrodes hardware), **real power loss**, and **non-sinusoidal third-harmonic current** that causes **radio and communication interference**.
>
> *(Theraja Ch. 41, pp. 1641-1642)*

Corona has one minor side benefit: by ionizing a conductive sheath around the wire during lightning or switching overvoltages, it increases the effective conductor radius and dissipates surge energy. In this role it is a partial **safety valve for voltage surges** *(Theraja Ch. 41, p. 1642)*. On normal AC lines, however, designers suppress corona to avoid continuous power loss and audible/radio interference.

> [!tip] Quick fact
> Four physical factors govern corona: **(1) Atmosphere** (lower air density at high altitude or high temperature, plus rain, fog, and frost, lowers the breakdown voltage and worsens corona), **(2) Conductor size and surface** (larger radius and smoother surface reduce surface field stress), **(3) Phase spacing** (wider spacing $D$ raises the critical voltage), and **(4) Line voltage** (corona loss rises as the square of $(V - V_c)$ above the critical threshold).

### 3.2 Critical voltages and Peek's corona loss

The line-to-neutral **disruptive critical voltage** $V_c$ is the minimum rms phase voltage at which air ionization begins *(Theraja Ch. 41, p. 1641)*:

$$V_c = m_0 g_0 \delta r \ln\left(\frac{D}{r}\right) = 21.1\,m_0 \delta r \ln\left(\frac{D}{r}\right)\ \text{kV}_{\text{rms}}/\text{phase}$$

where:
- $g_0 = 21.1\text{ kV}_{\text{rms}}/\text{cm}$ is the standard disruptive gradient of air at $25^\circ\text{C}$ and $76\text{ cm Hg}$,
- $\delta = \frac{3.92\,b}{273 + t}$ is the **air density factor** ($b$ in $\text{cm Hg}$, $t$ in $^\circ\text{C}$; $\delta = 1.00$ at $76\text{ cm Hg}$ and $25^\circ\text{C}$),
- $m_0$ is the **surface irregularity factor** ($1.0$ for polished smooth wire, $0.98$ to $0.93$ for weathered solid wire, $0.87$ to $0.80$ for stranded conductors),
- $r$ is the conductor **radius** in $\text{cm}$, and $D$ is the phase spacing in $\text{cm}$.

Visible glow does not appear until the surface gradient reaches a slightly higher **visual critical voltage** $V_v$ *(Theraja Ch. 41, p. 1642)*:

$$V_v = 21.1\,m_v \delta r \left(1 + \frac{0.3}{\sqrt{\delta r}}\right) \ln\left(\frac{D}{r}\right)\ \text{kV}_{\text{rms}}/\text{phase}$$

where $m_v = 1.0$ for polished conductors and $0.72$ to $0.82$ for rough or stranded conductors. Under foul weather (rain, storm, heavy fog), the disruptive critical voltage drops to approximately **$0.80\,V_c$** of its fair-weather value.

Whenever the operating phase voltage $V$ exceeds $V_c$, **Peek's empirical formula** gives the fair-weather corona power loss per phase *(Theraja Ch. 41, p. 1642)*:

$$P_c = \frac{241}{\delta}(f + 25)\sqrt{\frac{r}{D}}(V - V_c)^2 \times 10^{-5}\ \text{kW/km/phase}$$

Total three-phase corona loss is $3 P_c$. To suppress corona on $230\text{ kV}$ and $500\text{ kV}$ lines without making conductor spacing impractically wide, utilities increase the effective radius using **hollow conductors**, **ACSR** (larger diameter than equivalent copper), or **bundled conductors** (two, three, or four sub-conductors per phase held apart by spacers, which also lowers line inductance $L$) *(Theraja Ch. 41, pp. 1641-1643)*.

![[ptd-03-corona-loss-curve.webp|480]]
*Computed three-phase Peek's corona power loss versus line-to-line voltage at 60 Hz for fair and foul weather, based on Worked Example 3 geometry ($d = 1.9\text{ cm}$, $D = 3.81\text{ m}$).*

> [!example] Worked Example 3. Disruptive critical voltage, visual critical voltage, and foul-weather corona loss (Theraja Example 41.34)
> A three-phase, $60\text{ Hz}$ grid line operates at $132\text{ kV}$ (line-to-line) with conductor diameter $d = 1.9\text{ cm}$ and equilateral spacing $D = 3.81\text{ m}$. Ambient temperature is $44^\circ\text{C}$ and barometric pressure is $73.7\text{ cm Hg}$. Take surface factors $m_0 = 0.80$ and $m_v = 0.66$. Determine: (a) the fair-weather disruptive critical voltage $V_c$ and visual critical voltage $V_v$ (per phase and line-to-line), and (b) whether corona occurs in fair weather or foul weather (taking foul-weather $V_{c,\text{foul}} = 0.80 V_c$), plus the foul-weather three-phase corona loss per km. *(Theraja Ch. 41, Example 41.34, p. 1643)*[^cor-radius]
>
> **Basis.** Conductor radius $r = d/2 = 0.95\text{ cm}$, spacing $D = 381\text{ cm}$, $g_0 = 21.1\text{ kV}_{\text{rms}}/\text{cm}$, and Peek's formula at $f = 60\text{ Hz}$.
>
> **1. Air density factor $\delta$ and geometric ratio.**
> $$\delta = \frac{3.92\,b}{273 + t} = \frac{3.92(73.7\text{ cm Hg})}{273 + 44} = \frac{288.904}{317} = 0.9114$$
> $$\ln\left(\frac{D}{r}\right) = \ln\left(\frac{381\text{ cm}}{0.95\text{ cm}}\right) = \ln(401.05) = 5.9941$$
>
> **2. Disruptive critical voltage $V_c$ and visual critical voltage $V_v$.**
> $$V_c = 21.1\,m_0 \delta r \ln\left(\frac{D}{r}\right) = (21.1)(0.80)(0.9114)(0.95\text{ cm})(5.9941) = 87.60\text{ kV/phase}$$
> $$V_{c,L} = \sqrt{3}(87.60\text{ kV}) = 151.73\text{ kV (line-to-line)}$$
> $$V_v = 21.1\,m_v \delta r \left(1 + \frac{0.3}{\sqrt{\delta r}}\right)\ln\left(\frac{D}{r}\right) = (21.1)(0.66)(0.9114)(0.95)\left(1 + \frac{0.3}{\sqrt{0.9114 \times 0.95}}\right)(5.9941)$$
> $$V_v = 72.27(1 + 0.3224) = 95.57\text{ kV/phase} \quad (V_{v,L} = 165.54\text{ kV line-to-line})$$
>
> **3. Corona check and foul-weather power loss at $V_L = 132\text{ kV}$.**
> Operating phase voltage is $V_{\text{ph}} = 132 / \sqrt{3} = 76.21\text{ kV/phase}$. Because $76.21\text{ kV} < 87.60\text{ kV}$, **no corona occurs in fair weather**. Under foul weather, $V_{c,\text{foul}} = 0.80(87.60) = 70.08\text{ kV/phase} < 76.21\text{ kV}$, so corona begins:
> $$P_c = \frac{241}{0.9114}(60 + 25)\sqrt{\frac{0.95}{381}}(76.21 - 70.08)^2 \times 10^{-5} = 0.422\text{ kW/km/phase}$$
> $$P_{c,3\phi} = 3(0.422\text{ kW/km}) = 1.265\text{ kW/km}$$
>
> > [!success] Answer
> > Fair-weather $V_c = \mathbf{87.60\text{ kV/phase}}$ ($151.7\text{ kV}$ line-to-line) and $V_v = \mathbf{95.57\text{ kV/phase}}$ ($165.5\text{ kV}$ line-to-line). No corona occurs in fair weather at $132\text{ kV}$, while foul weather produces **$1.27\text{ kW/km}$** total three-phase corona loss.

## 4. Overhead line insulators and string efficiency

### 4.1 Insulator types and physical roles

Bare overhead conductors cannot touch the grounded steel towers or concrete poles that hold them up. **Overhead insulators** provide both high electrical dielectric strength and high mechanical tensile or cantilever strength, usually made from glazed wet-process **porcelain**, **toughened glass**, or **silicone-rubber composite** housings with deeply grooved undersides (petticoats or sheds) to lengthen the wet surface leakage path *(Theraja Ch. 41, p. 1655)*.

| Insulator type | Typical voltage range | Physical mounting and application |
|---|---|---|
| **Pin type** | Up to $33\text{ kV}$ | Rigidly mounted on a steel pin bolted to the cross-arm; conductor tied to top groove. Becomes too heavy and expensive above $33\text{ kV}$. |
| **Suspension type** | $33\text{ kV}$ to $500+\text{ kV}$ | Modular string of porcelain/glass discs (typically rated $11\text{ kV}$ per disc) linked by galvanized ball-and-socket hardware hanging below the cross-arm; conductor clamped at the bottom disc. |
| **Strain (tension) type** | All transmission voltages | Suspension strings mounted horizontally at dead-ends, sharp line corners, or long river crossings to carry full longitudinal conductor tension. |
| **Shackle (spool) type** | Low voltage ($< 1\text{ kV}$) | Bolted directly to poles or brackets for secondary distribution dead-ends and gentle turns. |

Suspension insulators dominate high-voltage lines because each unit is designed for a modest voltage (about $11\text{ kV}$), damaged discs can be replaced individually, the string swings freely to equalize span tensions, and hanging the conductor below the grounded cross-arm gives partial lightning shielding *(Theraja Ch. 41, p. 1655)*.

### 4.2 Why AC voltage divides unequally along a suspension string

If an insulator string carried pure DC, steady-state capacitors would act as open circuits, and equal disc leakage resistances would split the line voltage uniformly across all $n$ discs (giving $100\%$ string efficiency). Under **AC**, however, every metal cap-and-pin joint between porcelain discs creates two capacitances *(Theraja Ch. 41, pp. 1655-1656)*:
- **Mutual (self) capacitance $C_m$** across each porcelain disc itself, and
- **Shunt (stray) capacitance $C_s$** between each metal link pin and the grounded steel tower.

Let $m = C_s / C_m = 1 / k$ (where $k = C_m / C_s$ is Theraja's capacitance ratio). Because the shunt capacitors draw charging currents $i_1, i_2, \dots$ from the tower to each link pin, the total current flowing down the string grows at every step toward the live conductor: $I_2 = I_1 + i_1$, $I_3 = I_2 + i_2$, and so on. Since every disc has the same mutual reactance $1/(\omega C_m)$, the voltage across each disc is proportional to the current through it, so **$V_1 < V_2 < \dots < V_n$**. The **disc nearest the live conductor always carries the highest voltage** and is the first to flash over *(Theraja Ch. 41, p. 1656)*.

> [!info] String efficiency
> **String efficiency** measures how evenly the total phase voltage $V$ divides across $n$ identical suspension insulator discs in series:
>
> $$\eta_{\text{string}} = \frac{V}{n\,V_n} \times 100\%$$
>
> where $V_n$ is the voltage across the disc **adjacent to the live conductor**. In an AC system with nonzero shunt capacitance ($C_s > 0$), **string efficiency is always less than $100\%$**.
>
> *(Theraja Ch. 41, p. 1656)*

Applying Kirchhoff's current law at each node from the top (tower) disc downward with $m = C_s / C_m = 1/k$ yields the recursive voltage ratios *(Theraja Ch. 41, pp. 1656-1657)*:

$$V_2 = V_1(1 + m)$$

$$V_3 = V_1(1 + 3m + m^2)$$

$$V_4 = V_1(1 + 6m + 5m^2 + m^3)$$

In general, $V_{j+1} = V_j + m\sum_{i=1}^{j} V_i$, and the total line-to-neutral voltage across the string is $V = V_1 + V_2 + \dots + V_n$.

![[ptd-04-insulator-string.webp|480]]
*Equivalent capacitance network of a four-disc suspension insulator string and the resulting non-uniform AC voltage distribution from Worked Example 4 ($k = C_m / C_s = 10$, $\eta_{\text{string}} = 76.6\%$). Adapted from Theraja Ch. 41, pp. 1656-1657.*

Three engineering methods improve AC string efficiency *(Theraja Ch. 41, p. 1658)*:
1. **Longer cross-arms:** Moves the string farther from the grounded steel tower, reducing $C_s$ (lowering $m$), limited by tower structural cost and bending moment.
2. **Capacitance grading of discs:** Uses discs with progressively larger mutual capacitance $C_m$ nearer the line end so that $I / (\omega C_m)$ stays uniform; impractical for field spares because units are no longer interchangeable.
3. **Static shielding (guard or grading ring):** A large metal ring bolted to the live conductor clamp around the bottom disc creates direct capacitance between the line and the intermediate metal pins, supplying charging current that cancels the shunt tower currents $i_j$ and flattens the voltage profile.

> [!tip] Quick fact
> In an AC suspension insulator string, the unit **nearest the live line conductor** always bears the largest voltage stress, and **string efficiency is always less than $100\%$** (it equals $100\%$ only in an ideal DC system or if $C_s = 0$). Adding more discs to a string increases total withstand voltage, but reduces string efficiency.

> [!example] Worked Example 4. Voltage distribution and string efficiency of a 4-disc string (Theraja Example 41.48)
> A suspension insulator string on a three-phase, $66\text{ kV}$ transmission line has four identical discs. The mutual capacitance of each disc is ten times the shunt capacitance between each metal link pin and earth ($k = C_m / C_s = 10$). Calculate the voltage across each disc and the string efficiency. *(Theraja Ch. 41, Example 41.48, p. 1657)*[^str-typo]
>
> **Basis.** Shunt-to-mutual ratio $m = C_s / C_m = 1/10 = 0.10$; line-to-neutral phase voltage $V_{\text{ph}} = V_L / \sqrt{3}$.
>
> **1. Phase voltage across the string.**
> $$V = \frac{66\text{ kV}}{\sqrt{3}} = 38.105\text{ kV}$$
>
> **2. Express each disc voltage in terms of the top disc voltage $V_1$ ($m = 0.10$).**
> $$V_2 = V_1(1 + 0.10) = 1.100\,V_1$$
> $$V_3 = V_1[1 + 3(0.10) + (0.10)^2] = 1.310\,V_1$$
> $$V_4 = V_1[1 + 6(0.10) + 5(0.10)^2 + (0.10)^3] = (1 + 0.60 + 0.05 + 0.001)V_1 = 1.651\,V_1$$
>
> **3. Solve for $V_1$ through $V_4$.**
> $$V = V_1(1 + 1.100 + 1.310 + 1.651) = 5.061\,V_1 = 38.105\text{ kV}$$
> $$V_1 = \frac{38.105\text{ kV}}{5.061} = 7.53\text{ kV}$$
> $$V_2 = 1.100(7.529\text{ kV}) = 8.28\text{ kV}$$
> $$V_3 = 1.310(7.529\text{ kV}) = 9.86\text{ kV}$$
> $$V_4 = 1.651(7.529\text{ kV}) = 12.43\text{ kV}$$
> *(Check: $7.53 + 8.28 + 9.86 + 12.43 = 38.10\text{ kV}$.)*
>
> **4. String efficiency.**
> $$\eta_{\text{string}} = \frac{V}{n\,V_4} \times 100\% = \frac{38.105\text{ kV}}{4(12.431\text{ kV})} \times 100\% = 76.64\%$$
>
> > [!success] Answer
> > Disc voltages from tower to line are **$V_1 = 7.53\text{ kV}$**, **$V_2 = 8.28\text{ kV}$**, **$V_3 = 9.86\text{ kV}$**, and **$V_4 = 12.43\text{ kV}$**, giving a string efficiency of **$76.64\%$**.

## 5. Mechanical design of overhead lines

### 5.1 Catenary geometry and sag

When a uniform flexible conductor hangs freely between two transmission towers under its own weight, equilibrium of horizontal tension $T_0$ and vertical weight $w s$ forces the wire into a **catenary** curve *(Theraja Ch. 41, pp. 1660-1662)*:

$$y = \frac{T_0}{w}\left(\cosh\frac{wx}{T_0} - 1\right)$$

Overhead lines are **never** pulled taut into a straight line. Pulling a span completely tight drives horizontal tension $T_0$ toward infinity, snapping the conductor or buckling the towers as soon as ambient temperature drops (thermal contraction) or wind and ice add load. **Sag** is provided so that conductor tension stays within safe working tensile stress across all seasons, while still preserving mandatory ground or water clearance at maximum summer temperature *(Theraja Ch. 41, p. 1659)*.

> [!tip] Quick fact
> A flexible conductor suspended between two level supports takes the exact mathematical shape of a **catenary** (approximated by a **parabola** when sag is small compared to span). Sag is provided in overhead lines so that **safe working tension is not exceeded** under thermal contraction, wind, or ice loading.

### 5.2 Parabolic sag for level and unequal supports

When sag is less than about $10\%$ of the full span $L$ (true for nearly all practical power lines), expanding $\cosh(wx/T) \approx 1 + \frac{w^2 x^2}{2T^2}$ converts the catenary into a **parabola** $y = \frac{wx^2}{2T}$, where $T \approx T_0$ is the working tension *(Theraja Ch. 41, pp. 1661-1662)*.

For **supports at equal levels** separated by full span $L$ (half-span $l = L/2$):

$$d = \frac{w L^2}{8 T} = \frac{w l^2}{2 T}$$

where $w$ is conductor weight per unit length ($\text{N/m}$ or $\text{kgf/m}$), $L$ is full horizontal span ($\text{m}$), and $T = \sigma_{\text{ult}} A / \text{FS}$ is working tension ($\text{N}$ or $\text{kgf}$, matching the force unit of $w$). Notice that sag scales with the **square of the span** ($d \propto L^2$): doubling the span quadruples the sag at constant tension.

For **supports at unequal levels** (such as river crossings or hillside towers) with height difference $h = h_2 - h_1$ over full span $L$, the lowest point $O$ of the parabola shifts toward the lower tower at horizontal distance $x_1$ from the lower support and $x_2 = L - x_1$ from the higher support *(Theraja Ch. 41, pp. 1662-1663)*:

$$x_1 = \frac{L}{2} - \frac{T h}{w L}, \qquad x_2 = \frac{L}{2} + \frac{T h}{w L}$$

$$d_1 = \frac{w x_1^2}{2 T}, \qquad d_2 = \frac{w x_2^2}{2 T}, \qquad (d_2 - d_1 = h)$$

If $T h / (w L) > L/2$, then $x_1$ becomes negative, meaning the imaginary vertex $O$ lies outside the span beyond the lower tower and the conductor slopes monotonically upward from the lower support to the higher support.

### 5.3 Combined wind and ice loading

In exposed corridors or cold climates, radial ice of thickness $t_i$ (density $\rho_i$) coats the conductor of diameter $D_c$ as a hollow cylinder, adding vertical weight per unit length $w_i$, while horizontal wind pressure $p_w$ pushes on the projected area $(D_c + 2t_i)$ per unit length *(Theraja Ch. 41, pp. 1664-1665)*:

$$w_i = \rho_i \pi t_i (D_c + t_i), \qquad w_w = p_w (D_c + 2t_i)$$

Because gravity ($w + w_i$) acts vertically downward and wind ($w_w$) acts horizontally, they add **vectorially** at right angles to form the total resultant load per unit length $w_t$ tilted at angle $\theta$ from the vertical *(Theraja Ch. 41, p. 1665)*:

$$w_t = \sqrt{(w + w_i)^2 + w_w^2}, \qquad \tan\theta = \frac{w_w}{w + w_i}$$

The conductor swings out in the tilted plane of $w_t$, giving **slant sag** $d_{\text{slant}}$ and **vertical sag** $d_v$:

$$d_{\text{slant}} = \frac{w_t L^2}{8 T}, \qquad d_v = d_{\text{slant}}\cos\theta = \frac{(w + w_i) L^2}{8 T}$$

*(In tropical Philippine lines where ice does not form, set $t_i = 0$ and $w_i = 0$, leaving conductor weight $w$ plus typhoon wind load $w_w = p_w D_c$.)*

![[ptd-05-sag-unequal-wind.webp|480]]
*(a) Unequal-level river-crossing span from Worked Example 6 showing lowest point $O$ and mid-span clearances; (b) radial ice coating and resultant wind-ice force triangle. Adapted from Theraja Ch. 41, pp. 1664-1668.*

> [!example] Worked Example 5. Slant sag and vertical sag under wind loading (Theraja Example 41.54)
> A transmission line has a level span of $L = 200\text{ m}$. The conductor has a cross-sectional area of $1.29\text{ cm}^2$, weighs $1{,}170\text{ kg/km}$, and has an ultimate breaking stress of $4{,}218\text{ kgf/cm}^2$. Calculate the slant sag and vertical sag for a factor of safety of $5$ under a horizontal wind pressure of $122\text{ kgf/m}^2$ of projected area (no ice). *(Theraja Ch. 41, Example 41.54, p. 1666)*[^sag-round]
>
> **Basis.** Consistent $\text{kgf}$ and $\text{m}$ units throughout; circular solid equivalent diameter from $A = \pi D_c^2 / 4$.
>
> **1. Working tension $T$ and conductor weight per meter $w$.**
> $$\sigma_w = \frac{\sigma_{\text{ult}}}{\text{FS}} = \frac{4{,}218\text{ kgf/cm}^2}{5} = 843.60\text{ kgf/cm}^2$$
> $$T = \sigma_w A = (843.60\text{ kgf/cm}^2)(1.29\text{ cm}^2) = 1{,}088.24\text{ kgf}$$
> $$w = \frac{1{,}170\text{ kgf}}{1{,}000\text{ m}} = 1.170\text{ kgf/m}$$
>
> **2. Conductor diameter $D_c$ and horizontal wind load $w_w$.**
> $$D_c = \sqrt{\frac{4 A}{\pi}} = \sqrt{\frac{4(1.29\text{ cm}^2)}{\pi}} = 1.2816\text{ cm} = 0.012816\text{ m}$$
> $$w_w = p_w D_c = (122\text{ kgf/m}^2)(0.012816\text{ m}) = 1.5635\text{ kgf/m}$$
>
> **3. Resultant load $w_t$, slant sag, and vertical sag.**
> $$w_t = \sqrt{w^2 + w_w^2} = \sqrt{(1.170)^2 + (1.5635)^2} = 1.9528\text{ kgf/m}$$
> $$d_{\text{slant}} = \frac{w_t L^2}{8 T} = \frac{(1.9528\text{ kgf/m})(200\text{ m})^2}{8(1{,}088.24\text{ kgf})} = 8.97\text{ m}$$
> $$\theta = \tan^{-1}\left(\frac{w_w}{w}\right) = \tan^{-1}\left(\frac{1.5635}{1.170}\right) = 53.19^\circ$$
> $$d_v = d_{\text{slant}}\cos\theta = (8.972\text{ m})\cos(53.19^\circ) = 5.38\text{ m}$$
>
> > [!success] Answer
> > Slant sag is **$8.97\text{ m}$** (at $53.19^\circ$ from vertical) and vertical sag is **$5.38\text{ m}$**.

> [!example] Worked Example 6. River-crossing clearances between unequal towers (Theraja Example 41.56)
> Two towers of heights $30\text{ m}$ and $90\text{ m}$ above water level support a transmission conductor across a horizontal span of $L = 500\text{ m}$. If the working tension is $1{,}600\text{ kgf}$ and the conductor weighs $1.5\text{ kgf/m}$, find: (a) the minimum clearance of the conductor above water, and (b) the clearance midway between the two towers. *(Theraja Ch. 41, Example 41.56, p. 1667)*
>
> **Basis.** Parabolic approximation for unequal supports; $h = 90 - 30 = 60\text{ m}$; tower bases at water level ($0\text{ m}$ datum).
>
> **1. Locate the lowest point $O$ relative to the $30\text{ m}$ tower.**
> $$x_1 = \frac{L}{2} - \frac{T h}{w L} = \frac{500\text{ m}}{2} - \frac{(1{,}600\text{ kgf})(60\text{ m})}{(1.5\text{ kgf/m})(500\text{ m})} = 250 - 128 = 122.0\text{ m}$$
> $$x_2 = L - x_1 = 500 - 122.0 = 378.0\text{ m}$$
>
> **2. Sag below the lower tower ($d_1$) and minimum water clearance.**
> $$d_1 = \frac{w x_1^2}{2 T} = \frac{(1.5\text{ kgf/m})(122.0\text{ m})^2}{2(1{,}600\text{ kgf})} = 6.98\text{ m}$$
> $$\text{Minimum clearance} = h_1 - d_1 = 30.0\text{ m} - 6.98\text{ m} = 23.02\text{ m}$$
>
> **3. Mid-span clearance (at $x = 250\text{ m}$ from the lower tower).**
> Horizontal distance from lowest point $O$ to mid-span point $P$:
> $$x_{\text{mid}} = 250.0\text{ m} - 122.0\text{ m} = 128.0\text{ m}$$
> Height of conductor at mid-span above $O$:
> $$y_{\text{mid}} = \frac{w x_{\text{mid}}^2}{2 T} = \frac{(1.5\text{ kgf/m})(128.0\text{ m})^2}{2(1{,}600\text{ kgf})} = 7.68\text{ m}$$
> $$\text{Mid-span clearance} = 23.02\text{ m} + 7.68\text{ m} = 30.70\text{ m}$$
>
> > [!success] Answer
> > Minimum clearance above water is **$23.02\text{ m}$** (at $122\text{ m}$ from the $30\text{ m}$ tower), and mid-span clearance is **$30.70\text{ m}$**.

## 6. Underground cables and distribution networks

### 6.1 Underground cable construction and dielectric stress

In dense urban centers where overhead towers are unsafe or prohibited, power travels through **underground insulated cables**. Moving radially outward from the center, a standard armored power cable consists of: (1) stranded copper or aluminum **conductor core(s)**, (2) **insulation** (cross-linked polyethylene XLPE or oil-impregnated paper), (3) a moisture-proof **metallic sheath** (lead or aluminum), (4) fibrous **bedding**, (5) galvanized steel wire or tape **armoring** for mechanical protection, and (6) an outer waterproof **serving** *(Theraja Ch. 41, pp. 1644-1645)*.

For a single-core cable of conductor radius $r_1$, inner sheath radius $r_2$, length $l$, and insulation resistivity $\rho$, leakage current flows radially outward through concentric cylindrical shells. Integrating across the wall gives the **insulation resistance** *(Theraja Ch. 41, p. 1646)*:

$$R_{\text{ins}} = \frac{\rho}{2\pi l}\ln\left(\frac{r_2}{r_1}\right)$$

Notice that insulation resistance is **inversely proportional to cable length** ($R_{\text{ins}} \propto 1/l$), the exact opposite of conductor resistance ($R_{\text{cond}} \propto l$), because a longer cable puts more parallel leakage paths across the insulation.

The radial electric field stress $g(r)$ at radius $r$ ($r_1 \le r \le r_2$) under operating voltage $V$ is *(Theraja Ch. 41, p. 1646)*:

$$g(r) = \frac{V}{r\ln(r_2/r_1)}, \qquad g_{\max} = \frac{V}{r_1\ln(r_2/r_1)}, \qquad g_{\min} = \frac{V}{r_2\ln(r_2/r_1)}$$

Dielectric stress is **highest at the conductor surface ($r = r_1$)** and lowest at the sheath ($r = r_2$). For a fixed sheath radius $r_2$ and voltage $V$, minimizing $g_{\max}$ with respect to $r_1$ yields the **optimum cable ratio** $r_2 / r_1 = e \approx 2.718$ (where $g_{\max} = V / r_1$). For a **three-core belted cable** with core-to-core capacitance $C_1$ and core-to-sheath capacitance $C_s$, converting the delta of $C_1$ to star gives the equivalent phase-to-neutral capacitance *(Theraja Ch. 41, pp. 1646-1647)*:

$$C_n = C_s + 3 C_1, \qquad I_C = \omega C_n V_{\text{ph}}$$

> [!tip] Quick fact
> Underground cable insulation resistance is **inversely proportional to cable length** ($R_{\text{ins}} \propto 1/l$). Maximum electric stress always occurs at the **conductor surface** ($r = r_1$), and the minimum-stress geometry for a fixed sheath radius is $r_2 / r_1 = e \approx 2.718$.

### 6.2 Distribution topologies and DC distributor drop

Local distribution networks use three physical topologies *(Theraja Ch. 40, p. 1574; Ch. 41, pp. 1608-1609)*:
- **Radial system:** Single feeder radiates from the substation to consumers; lowest cost, but any upstream fault blacks out all downstream loads and far-end consumers suffer large voltage swings.
- **Ring-main system:** Primary or secondary distributor forms a closed loop fed at one or more points; every consumer has two paths from the substation, cutting voltage drop and allowing faulty sections to be isolated without interrupting healthy sections.
- **Interconnected system:** Ring mains energized by two or more substations or generating stations for maximum reliability and reserve capacity.

For a **uniformly loaded 2-wire DC distributor** of length $l$, uniform load density $i$ ($\text{A/m}$), total current $I = i l$, and total **loop (go-and-return) resistance** $R = r_{\text{loop}} l$, integrating the cumulative drop $\Delta V(x) = i r_{\text{loop}}(l x - \frac{1}{2}x^2)$ gives two benchmark results *(Theraja Ch. 40, p. 1575)*:
- **Fed at one end:** Maximum drop occurs at the far end ($x = l$): $\Delta V_{\max} = \frac{1}{2} I R$ (same as concentrating the entire load $I$ at the midpoint).
- **Fed at both ends with equal voltages:** Minimum potential occurs at the midpoint ($x = l/2$), splitting the line into two half-length distributors each carrying $I/2$ through $R/2$: $\Delta V_{\max} = \frac{1}{8} I R$ , which is **one-fourth** the drop of a single-end feed.

Modern utilities layer **Distribution Automation (DA)** and **SCADA (Supervisory Control and Data Acquisition)** over these feeders using **Remote Terminal Units (RTUs)** and automated **sectionalizing switches** communicated via fiber optics, radio, or Power Line Carrier Communication (PLCC) to isolate faults automatically, manage peak loads, and cut line losses *(Theraja Ch. 42, pp. 1685-1695)*.

### 6.3 Overhead current collection in electric traction

Urban light-rail systems (such as Metro Manila's LRT and MRT) and mainline electric railways receive power from an overhead contact wire (catenary-suspended **Overhead Equipment, OHE**) or a conductor third rail. At moderate-to-high train speeds, a simple trolley pole jumps off the wire; electric locomotives and railcars therefore use a **pantograph collector** *(Theraja Ch. 43, p. 1711)*:

> [!info] Pantograph collector
> A **pantograph** is a spring-loaded, collapsible metal framework (diamond or single-arm) mounted on the roof of an electric locomotive or LRT car that maintains light, continuous upward contact between renewable carbon or copper wearing strips and the overhead contact wire across all train speeds and wire heights. It is raised and lowered pneumatically from the cab by air cylinders.
>
> *(Theraja Ch. 43, p. 1711)*

![[ptd-06-cable-and-distributor.webp|480]]
*(a) Radial dielectric stress profile inside a single-core underground cable at the optimum ratio $r_2/r_1 = e$; (b) cumulative 2-wire voltage drop along the uniformly loaded DC distributor from Worked Example 7. Adapted from Theraja Ch. 40, p. 1575; Ch. 41, p. 1646.*

> [!example] Worked Example 7. Uniformly loaded 2-wire DC distributor voltage drop (Theraja Example 40.2)
> A uniform 2-wire DC distributor $200\text{ m}$ long is uniformly loaded at $2\text{ A/m}$. The resistance of a single conductor is $0.3\ \Omega/\text{km}$. Calculate the maximum voltage drop across the distributor when it is fed: (a) from one end, and (b) from both ends at equal voltages. *(Theraja Ch. 40, Example 40.2, p. 1576)*[^dist-loop]
>
> **Basis.** Both go and return conductors carry the load current, so total loop resistance is twice the single-conductor resistance.
>
> **1. Total current $I$ and 2-wire loop resistance $R_{\text{loop}}$.**
> $$I = i l = (2\text{ A/m})(200\text{ m}) = 400\text{ A}$$
> $$R_{\text{single}} = (0.3\ \Omega/\text{km})(0.200\text{ km}) = 0.06\ \Omega$$
> $$R_{\text{loop}} = 2 R_{\text{single}} = 2(0.06\ \Omega) = 0.12\ \Omega$$
>
> **2. Part (a): Fed at one end.**
> $$\Delta V_{\max,1} = \frac{1}{2} I R_{\text{loop}} = \frac{1}{2}(400\text{ A})(0.12\ \Omega) = 24.0\text{ V}$$
>
> **3. Part (b): Fed at both ends at equal voltages.**
> $$\Delta V_{\max,2} = \frac{1}{8} I R_{\text{loop}} = \frac{1}{8}(400\text{ A})(0.12\ \Omega) = 6.0\text{ V}$$
>
> > [!success] Answer
> > The maximum 2-wire voltage drop is **$24.0\text{ V}$** when fed from one end and **$6.0\text{ V}$** (at the midpoint) when fed from both ends at equal voltages.

## 7. Self-checks

> [!question]- 1. A 3-phase transmission line doubles its operating voltage while delivering the same power over the same distance at the same percentage $I^2R$ power loss. By what percentage does the required conductor copper volume decrease?
> > [!success]- Answer
> > Required conductor volume scales as $\mathcal{V} \propto 1/V_L^2$ for fixed percentage power loss. Doubling $V_L$ cuts volume to $(1/2)^2 = 1/4$, a **$75\%$ saving** (compared to a $50\%$ saving if current density $\sigma$ were held constant instead).

> [!question]- 2. Why does the receiving-end voltage of a long 230 kV transmission line rise above the sending-end voltage at 3:00 AM when industrial loads drop off?
> > [!success]- Answer
> > This is the **Ferranti effect**: under light or zero load, the line's distributed shunt capacitance draws a leading charging current $I_C$ through the line's series inductive reactance $X_L$, which produces a negative voltage drop ($V_R > V_S$). Utilities switch in shunt reactors to absorb this leading reactive power.

> [!question]- 3. How do hot weather, high altitude, and heavy rain affect the disruptive critical voltage $V_c$ of an overhead transmission line?
> > [!success]- Answer
> > All three **lower $V_c$** and worsen corona. High temperature and lower barometric pressure at high altitude reduce the air density factor $\delta = 3.92 b / (273 + t)$, and rain/storm conditions cut $V_c$ to about $0.80$ of its fair-weather value.

> [!question]- 4. In a 5-disc AC suspension insulator string, which disc is most likely to flash over first, and why is AC string efficiency always below 100%?
> > [!success]- Answer
> > The **bottom disc nearest the live conductor** carries the largest voltage because shunt charging currents through the pin-to-tower capacitances $C_s$ accumulate downward along the string, so the line-end disc carries the largest current. As long as $C_s > 0$ under AC, $V_n > V/n$, so $\eta_{\text{string}} < 100\%$.

> [!question]- 5. If the span of a level overhead line is increased by 50% at constant conductor weight and working tension, by what factor does the sag change?
> > [!success]- Answer
> > Since $d = wL^2/(8T) \propto L^2$, increasing $L$ by a factor of $1.5$ increases sag by $1.5^2 = \mathbf{2.25}$ times (a $125\%$ increase).

> [!question]- 6. A 1 km underground power cable has an insulation resistance of $500\text{ M}\Omega$. What is the insulation resistance of a 4 km length of the exact same cable?
> > [!success]- Answer
> > Insulation resistance is inversely proportional to length ($R_{\text{ins}} \propto 1/l$), so quadrupling the length cuts insulation resistance to $500 / 4 = \mathbf{125\text{ M}\Omega}$.

> [!question]- 7. Why is a primary feeder sized primarily for current-carrying capacity, whereas a secondary distributor is sized primarily for voltage drop?
> > [!success]- Answer
> > A feeder has no intermediate consumer tappings, so its voltage drop can be compensated at the receiving substation transformer (e.g., via tap changers) as long as it does not overheat. A distributor feeds multiple consumers along its length, so excessive voltage drop directly causes undervoltage at far-end consumer equipment.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Short 3-phase transmission line regulation and efficiency
- **Spot it:** Given 3-phase load $P$ (MW or kW), receiving line voltage $V_{L,R}$, lagging/leading $\cos\phi_R$, and per-phase $R$ and $X_L$ (or $\Omega/\text{km}$ and length).
- **3-Minute Steps:**
  1. Convert to per-phase: $V_R = V_{L,R}/\sqrt{3}$, $R = r_{\text{km}} l$, $X_L = x_{\text{km}} l$.
  2. Compute line current $I = P / (\sqrt{3}\,V_{L,R}\cos\phi_R)$ and $\sin\phi_R = \sqrt{1 - \cos^2\phi_R}$.
  3. Use $V_S \approx V_R + I(R\cos\phi_R \pm X_L\sin\phi_R)$ ($+$ lag, $-$ lead), or exact complex $\mathbf{V}_S = V_R + \mathbf{I}(R + jX_L)$.
  4. Compute $\%\text{Reg} = \frac{V_S - V_R}{V_R}\times 100\%$ and $\eta = \frac{P}{P + 3I^2 R}\times 100\%$.
- **Traps & conventions:** Never mix line-to-line voltage with per-phase $I Z$ drop; always divide $V_{L,R}$ by $\sqrt{3}$ first. Remember the factor of $3$ in $P_{\text{loss}} = 3I^2 R$.
- **Sanity check:** Typical short-line efficiency is $90\%$ to $98\%$; regulation is positive for lagging PF and can turn negative for leading PF.

### Pattern 2: Corona critical voltages and Peek's power loss
- **Spot it:** Given conductor diameter $d$, spacing $D$, temperature $t$, barometric pressure $b$, and surface factor $m_0$ (or $m_v$).
- **3-Minute Steps:**
  1. Halve diameter to get **radius** $r = d/2$ in $\text{cm}$, and convert spacing $D$ to $\text{cm}$.
  2. Compute $\delta = 3.92\,b / (273 + t)$.
  3. Compute $V_c = 21.1\,m_0 \delta r \ln(D/r)$ in $\text{kV}_{\text{rms}}/\text{phase}$; multiply by $\sqrt{3}$ only if line-to-line voltage is asked.
  4. Compare operating $V_{\text{ph}} = V_L/\sqrt{3}$ against $V_c$: if $V_{\text{ph}} \le V_c$, corona loss is zero; if $V_{\text{ph}} > V_c$, apply Peek's formula and multiply by $3$ for total 3-phase loss.
- **Traps & conventions:** Using conductor diameter instead of radius $r$ doubles $V_c$ (a classic error). Check whether the problem asks for per-phase or line-to-line critical voltage.
- **Sanity check:** $\delta$ is close to $1.0$ near sea level ($0.85$ to $1.05$); $\ln(D/r)$ is typically $5$ to $7$.

### Pattern 3: Suspension insulator string efficiency
- **Spot it:** Given number of discs $n$, line-to-line voltage $V_L$, and capacitance ratio $k = C_m / C_s$ (or $m = C_s / C_m$).
- **3-Minute Steps:**
  1. Convert to phase voltage $V = V_L / \sqrt{3}$ and compute $m = C_s / C_m = 1/k$.
  2. Write disc ratios from top down: $V_1 = 1$, $V_2 = 1+m$, $V_3 = 1+3m+m^2$, $V_4 = 1+6m+5m^2+m^3$ (each next term is $V_{j+1} = V_j + m\sum_{i=1}^j V_i$).
  3. Compute $\eta_{\text{string}} = \frac{\sum c_i}{n\,c_n} \times 100\%$ directly from the coefficients (you do not even need $V$ if only $\eta_{\text{string}}$ is asked!).
  4. If individual voltages are asked, $V_1 = V / \sum c_i$ and $V_j = c_j V_1$.
- **Traps & conventions:** Check whether the given ratio is $C_m/C_s > 1$ or $C_s/C_m < 1$. Never invert $m$.
- **Sanity check:** String efficiency must be strictly less than $100\%$ (typically $70\%$ to $90\%$ for 3 to 5 discs with $k \approx 8$ to $12$).

### Pattern 4: Overhead line sag and clearances
- **Spot it:** Given span $L$, weight $w$, ultimate stress and factor of safety (or working tension $T$), wind pressure $p_w$, ice thickness $t_i$, or tower heights $h_1, h_2$.
- **3-Minute Steps:**
  1. Find working tension $T = (\sigma_{\text{ult}}/\text{FS}) A$ in the same force unit as $w$ ($\text{N}$ or $\text{kgf}$).
  2. If wind/ice is given: compute $w_i = \rho_i \pi t_i(D_c + t_i)$, $w_w = p_w(D_c + 2t_i)$, and $w_t = \sqrt{(w+w_i)^2 + w_w^2}$.
  3. Level span: $d_{\text{slant}} = w_t L^2 / (8T)$ and $d_v = d_{\text{slant}}(w+w_i)/w_t$.
  4. Unequal towers: $x_1 = \frac{L}{2} - \frac{Th}{wL}$, $d_1 = \frac{wx_1^2}{2T}$, and minimum clearance $= h_1 - d_1$.
- **Traps & conventions:** Full span $L$ uses denominator **$8T$** ($wL^2/8T$); half-span $l = L/2$ uses denominator **$2T$** ($wl^2/2T$). Mixing them causes a $4\times$ error. Never add wind load algebraically to vertical weight; add vectorially.
- **Sanity check:** Practical sag is roughly $1\%$ to $5\%$ of the span $L$.

### Pattern 5: Underground cable stress and DC distributor voltage drop
- **Spot it:** Given cable radii $r_1, r_2$, voltage $V$, or uniformly loaded 2-wire DC distributor length $l$, current density $i$ ($\text{A/m}$), and conductor resistance.
- **3-Minute Steps:**
  1. Cable: $R_{\text{ins}} = \frac{\rho}{2\pi l}\ln(r_2/r_1)$ and $g_{\max} = \frac{V}{r_1\ln(r_2/r_1)}$.
  2. Uniform DC distributor: multiply single-wire resistance by $2$ to get **loop resistance** $R_{\text{loop}}$, find $I = i l$, and apply $\Delta V = \frac{1}{2}IR_{\text{loop}}$ (one end) or $\frac{1}{8}IR_{\text{loop}}$ (both ends).
- **Traps & conventions:** Forgetting the factor of $2$ for go-and-return resistance in a 2-wire distributor halves the true voltage drop.
- **Sanity check:** Feeding a uniform distributor from both ends at equal voltages always yields exactly $1/4$ the maximum drop of a single-end feed.

## Appendix A. Formula Sheet

### Power scaling and line constants
- Three-phase line current: $I = \frac{P}{\sqrt{3}\,V_L\cos\phi}$ ($\text{A}$)
- Copper volume scaling (fixed $\%$ loss): $\mathcal{V} \propto \frac{1}{V_L^2\cos^2\phi}$
- Copper volume scaling (fixed current density): $\mathcal{V} \propto \frac{1}{V_L\cos\phi}$
- Kelvin's law optimum area: $A_{\text{opt}} = \sqrt{C_2 / C_1}$ (annual capital charge $=$ annual $I^2R$ loss cost)
- Economical PF correction target: $\sin\phi_{2,\text{opt}} = C / A$
- 3-phase inductance per phase: $L = 2\times 10^{-7}\ln(D_{\text{eq}}/r')\ \text{H/m}$, where $r' = 0.7788\,r$, $D_{\text{eq}} = \sqrt[3]{D_{12}D_{23}D_{31}}$
- 3-phase capacitance per phase: $C = \frac{2\pi\varepsilon_0}{\ln(D_{\text{eq}}/r)}\ \text{F/m}$

### Short/medium lines and corona
- Short-line sending-end phase voltage: $\mathbf{V}_S = \mathbf{V}_R + \mathbf{I}(R + jX_L)$; $V_S \approx V_R + I(R\cos\phi_R \pm X_L\sin\phi_R)$
- Voltage regulation: $\%\text{Reg} = \frac{V_{R0} - V_R}{V_R}\times 100\%$ ($V_{R0} = V_S$ for short line; $V_{R0} = V_S/|A|$ for medium/long)
- Transmission efficiency: $\eta_{\text{tx}} = \frac{P_R}{P_R + 3I^2 R}\times 100\%$
- Generalized two-port constants: $\mathbf{V}_S = A\mathbf{V}_R + B\mathbf{I}_R$, $\mathbf{I}_S = C\mathbf{V}_R + D\mathbf{I}_R$, $AD - BC = 1$
- Air density factor: $\delta = \frac{3.92\,b}{273 + t}$ ($b$ in $\text{cm Hg}$, $t$ in $^\circ\text{C}$)
- Disruptive critical voltage: $V_c = 21.1\,m_0 \delta r \ln(D/r)\ \text{kV}_{\text{rms}}/\text{phase}$ ($r, D$ in $\text{cm}$)
- Visual critical voltage: $V_v = 21.1\,m_v \delta r \left(1 + \frac{0.3}{\sqrt{\delta r}}\right)\ln(D/r)\ \text{kV}_{\text{rms}}/\text{phase}$
- Peek's corona power loss: $P_c = \frac{241}{\delta}(f + 25)\sqrt{\frac{r}{D}}(V - V_c)^2 \times 10^{-5}\ \text{kW/km/phase}$

### Insulators and mechanical sag
- String efficiency: $\eta_{\text{string}} = \frac{V}{n V_n}\times 100\%$, with $m = C_s/C_m$, $V_{j+1} = V_j + m\sum_{i=1}^j V_i$
- Level-span parabolic sag: $d = \frac{w L^2}{8T} = \frac{w l^2}{2T}$ ($L =$ full span, $l = L/2$)
- Unequal-support distances: $x_1 = \frac{L}{2} - \frac{Th}{wL}$, $x_2 = \frac{L}{2} + \frac{Th}{wL}$, $d_1 = \frac{w x_1^2}{2T}$
- Ice & wind resultant load: $w_i = \rho_i \pi t_i(D_c + t_i)$, $w_w = p_w(D_c + 2t_i)$, $w_t = \sqrt{(w + w_i)^2 + w_w^2}$
- Vertical sag under wind: $d_v = d_{\text{slant}}\cos\theta = d_{\text{slant}}\frac{w + w_i}{w_t}$

### Underground cables and distributors
- Single-core cable: $R_{\text{ins}} = \frac{\rho}{2\pi l}\ln(r_2/r_1)$, $g_{\max} = \frac{V}{r_1\ln(r_2/r_1)}$, optimum $r_2/r_1 = e$
- 3-core belted cable capacitance per phase: $C_n = C_s + 3C_1$
- Uniformly loaded 2-wire DC distributor: $\Delta V_{\text{one end}} = \frac{1}{2} I R_{\text{loop}}$, $\Delta V_{\text{both ends}} = \frac{1}{8} I R_{\text{loop}}$

## Appendix B. Board Traps

1. **Full span $L$ vs. half-span $l$ in sag:** Using $wL^2/(2T)$ with the full span $L$ overestimates sag by a factor of $4$. Always use $wL^2/(8T)$ for full span $L$.
2. **Diameter vs. radius in corona:** $V_c$ and $V_v$ require conductor **radius** $r = d/2$ in centimeters, never diameter $d$.
3. **Line-to-line vs. line-to-neutral in AC lines:** Short-line drops, corona $V_c$, and insulator string voltage $V$ all use **per-phase (line-to-neutral)** voltage $V_{\text{ph}} = V_L / \sqrt{3}$.
4. **Adding wind and ice loads algebraically:** Ice adds vertically to conductor weight ($w + w_i$), while wind acts horizontally ($w_w$). Combine them as $\sqrt{(w+w_i)^2 + w_w^2}$, never $(w + w_i + w_w)$.
5. **Slant sag vs. vertical sag:** $d_{\text{slant}} = w_t L^2/(8T)$ lies in the tilted plane of wind + weight. Ground clearance requires the **vertical sag** $d_v = d_{\text{slant}}\cos\theta$.
6. **Cable insulation resistance vs. length:** Doubling cable length **halves** insulation resistance ($R_{\text{ins}} \propto 1/l$), whereas conductor resistance doubles ($R_{\text{cond}} \propto l$).
7. **2-wire distributor loop resistance:** When resistance is given per conductor (single wire), multiply by $2$ for the go-and-return loop drop.
8. **Capacitance ratio $k$ vs. $m$ in insulator strings:** Some sources define $k = C_m / C_s > 1$ (Theraja) while others define $m = C_s / C_m < 1$. Check which way the ratio is stated before plugging into $V_2 = V_1(1 + m)$.
9. **GMR $r'$ vs. outer radius $r$:** Inductance uses $r' = 0.7788\,r$ (for solid round wire), whereas capacitance and corona use the actual outer radius $r$.
10. **Copper saving basis (50% vs. 75%):** Doubling voltage saves $50\%$ copper at constant current density, but $75\%$ copper at constant percentage power loss. Read which constraint is held fixed.
11. **AC string efficiency ceiling:** Under AC, string efficiency is always strictly less than $100\%$ because of pin-to-tower shunt capacitance; it can reach $100\%$ only under DC or idealized zero shunt capacitance.
12. **Single-phase vs. 3-phase corona loss:** Peek's formula outputs $\text{kW/km/phase}$; multiply by $3$ for total three-phase line loss and by line length $l$ (in km) for total line loss.

## Appendix C. Source Index and Figure Specifications

### Source mapping (Theraja Vol. III)

| Theraja Ch. & book pages | Topic covered | Reading pack section |
|---|---|---|
| Ch. 40, pp. 1569-1577 | DC transmission & distribution, feeders vs. distributors, uniform loading (Ex. 40.1, 40.2) | Sections 1.1, 1.2, 6.2 (Worked Examples 1 & 7) |
| Ch. 41, pp. 1603-1612 | AC power system layout, supply systems, voltage scaling, conductor volume comparison | Sections 1.1, 1.2, 1.3 |
| Ch. 41, pp. 1614-1623 | Line constants ($R, L, C$), skin effect, short 3-phase line regulation & efficiency (Ex. 41.16) | Sections 2.1, 2.2 (Worked Example 2) |
| Ch. 41, pp. 1628-1638 | Medium lines (Nominal-T & Nominal-$\pi$), Ferranti effect, charging current, $ABCD$ parameters | Section 2.3 |
| Ch. 41, pp. 1641-1644 | Corona physics, $V_c$, $V_v$, air density $\delta$, Peek's power loss (Ex. 41.34) | Section 3 (Worked Example 3) |
| Ch. 41, pp. 1644-1648 | Underground cables, insulation resistance, radial stress, 3-core belted capacitance | Section 6.1 |
| Ch. 41, pp. 1655-1658 | Overhead insulators, suspension string capacitance network, string efficiency (Ex. 41.48) | Section 4 (Worked Example 4) |
| Ch. 41, pp. 1659-1668 | Catenary and parabolic sag, unequal supports, wind & ice loading (Ex. 41.54, 41.56) | Section 5 (Worked Examples 5 & 6) |
| Ch. 42, pp. 1684-1695 | Distribution automation, SCADA, RTUs, sectionalizing switches | Section 6.2 |
| Ch. 43, pp. 1710-1711 | Overhead traction equipment (OHE) and pantograph collector | Section 6.3 |
| Ch. 50, pp. 1998-2008 | Kelvin's law and economical limit of power factor correction | Section 1.3 |

### Figure inventory (`Images/`)

| Filename | Description | Placement |
|---|---|---|
| `ptd-01-power-system-layout.webp` | Single-line AC power transmission & distribution architecture with Philippine grid voltage tiers | Section 1.1 |
| `ptd-02-short-line-phasor.webp` | Short-line and Nominal-$\pi$ per-phase models alongside lagging-PF short-line phasor diagram | Section 2.2 |
| `ptd-03-corona-loss-curve.webp` | Computed Peek's 3-phase corona power loss vs. line-to-line voltage (fair vs. foul weather) | Section 3.2 |
| `ptd-04-insulator-string.webp` | 4-disc suspension insulator equivalent capacitance network and voltage distribution bar chart | Section 4.2 |
| `ptd-05-sag-unequal-wind.webp` | Unequal-level river-crossing parabola (Worked Example 6) and ice/wind resultant force triangle | Section 5.3 |
| `ptd-06-cable-and-distributor.webp` | Single-core cable radial dielectric stress ($r_2/r_1 = e$) and uniform DC distributor voltage-drop profiles | Section 6.3 |

[^cor-radius]: In Example 41.34 *(Theraja Ch. 41, p. 1643)*, the problem gives conductor diameter $d = 1.9\text{ cm}$ but the printed solution substitutes $r = 1.9\text{ cm}$ instead of $r = d/2 = 0.95\text{ cm}$, yielding $V_c = 155.3\text{ kV/phase}$ and $V_v = 157.5\text{ kV/phase}$. Using the true radius $r = 0.95\text{ cm}$ gives $V_c = 87.60\text{ kV/phase}$ and $V_v = 95.57\text{ kV/phase}$.
[^str-typo]: In Example 41.48 *(Theraja Ch. 41, p. 1657)*, the printed solution evaluates $V_4 = V_1(1 + 6/k + 5/k^2 + 1/k^3)$ at $k = 10$ as $1561/1000\,V_1$ instead of $1651/1000\,V_1$ (transposing the middle digits), reporting $V_1 = 7.66\text{ kV}$, $V_4 = 11.96\text{ kV}$, and $\eta = 79.6\%$. The exact arithmetic sum $1 + 0.6 + 0.05 + 0.001 = 1.651$ yields $V_1 = 7.53\text{ kV}$, $V_4 = 12.43\text{ kV}$, and $\eta_{\text{string}} = 76.64\%$.
[^sag-round]: In Example 41.54 *(Theraja Ch. 41, p. 1666)*, intermediate rounding yields $d_{\text{slant}} = 8.96\text{ m}$ and $d_v = 5.3\text{ m}$; carrying full precision gives $d_{\text{slant}} = 8.97\text{ m}$ and $d_v = 5.38\text{ m}$.
[^dist-loop]: In Example 40.2 *(Theraja Ch. 40, p. 1576)*, the printed solution uses the single-conductor resistance $0.06\ \Omega$ rather than the 2-wire go-and-return loop resistance $0.12\ \Omega$, reporting $12\text{ V}$ and $3\text{ V}$. Accounting for both conductors doubles the true 2-wire voltage drop to $24.0\text{ V}$ (one end) and $6.0\text{ V}$ (both ends).
