---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: Chemistry for Engineers
semester: 1st Year - 1st Semester
topic: "Chemistry"
subtopic:
  - "Reactions & stoichiometry"
  - "Atomic structure & elements"
board-subject: MESL
status: unread
sources:
  - "Capote & Mandawe, Engineering Mathematics & Sciences, Ch. 17 Chemistry (book p. 478: exothermic and endothermic changes)"
  - "Chemistry for Engineers Curriculum Spine (Roadmap Section 10.2)"
tags:
  - Chemistry
  - Thermochemistry
  - Enthalpy
  - Calorimetry
  - Gibbs-free-energy
---

# Energy, Thermochemistry, and Chemical Thermodynamics

> [!abstract] Overview
> - **Section 1** defines thermodynamic systems, internal energy, and boundary work under the chemistry convention ($\Delta E = q + w$), alongside an explicit conflict flag reconciling it with mechanical engineering thermodynamics ($\Delta U = Q - W$).
> - **Section 2** develops enthalpy ($H = E + PV$), the gas-phase link $\Delta H = \Delta E + \Delta n_{\text{gas}}RT$, exothermic versus endothermic processes, thermochemical equations, and heats of solution.
> - **Section 3** covers constant-pressure (coffee-cup) and constant-volume (bomb) calorimetry, calorimeter heat capacity, and converting bomb $\Delta E$ measurements into $\Delta H$.
> - **Section 4** applies state-function algebra via Hess's Law, standard enthalpies of formation ($\Delta H_f^\circ$) and combustion ($\Delta H_c^\circ$), and bond-energy enthalpy estimates.
> - **Section 5** covers entropy ($S$), the Second and Third Laws, Gibbs free energy ($\Delta G = \Delta H - T\Delta S$), the four spontaneity quadrants, crossover temperatures, and equilibrium constants ($K$ and $Q$).
> - **Section 6** provides seven self-checks, followed by the **Board-Exam Solving Guide (Under 3 Minutes)** and Appendices A–C.

**Sources.** Capote and Mandawe, *Complete Engineering Mathematics and Sciences*, Chapter 17: Chemistry (book p. 478, exothermic and endothermic changes); Chemistry for Engineers Curriculum Spine (*MESL Roadmap*, Section 10.2, pp. 546–551). Standard thermodynamic definitions and reference data follow IUPAC and NIST conventions.

**How to read this pack.** Sections 1 and 2 set up the energy variables and sign conventions; read Section 1 carefully if you already took Engineering Thermodynamics, because the sign on work flips. Sections 3 through 5 are computational and build toward the eight worked examples. Use the **Board-Exam Solving Guide (Under 3 Minutes)** after finishing Section 6 to consolidate calculation speed.

**Assumed background.** Mole conversions, balanced chemical equations, limiting reactants, ideal gas behavior, and solution molarity from [[M1C.2 Chemical Equations, Stoichiometry, Gases, and Solutions]]; course scope from [[P1.0 Course Overview]].

---

## 1. The First Law in Chemistry and Sign Conventions

Thermochemistry tracks energy transfer between reacting matter and its surroundings during physical and chemical changes. Defining the **system boundary** before writing any equation prevents sign errors when work and heat enter or leave. *(MESL Roadmap, Section 10.2, p. 548)*

> [!info] Thermodynamic system and surroundings
> **System** is the specific portion of matter or region in space chosen for study, such as the reactants and products inside a beaker or cylinder. **Surroundings** are everything outside the system boundary that can exchange energy or mass with it, and the **universe** is the sum of system and surroundings.
>
> | System type | Mass exchange | Energy exchange (heat/work) | Typical chemistry example |
> |---|---|---|---|
> | Open | Allowed | Allowed | Reaction in an open beaker or flow reactor |
> | Closed | Blocked | Allowed | Gas in a sealed piston-cylinder or bomb vessel |
> | Isolated | Blocked | Blocked | Perfectly insulated rigid thermos |
>
> *(MESL Roadmap, Section 10.2, p. 548)*

> [!tip] Quick fact
> Internal energy ($E$ or $U$) is a **state function**: $\Delta E = E_{\text{final}} - E_{\text{initial}}$ depends only on the initial and final thermodynamic states, whereas heat ($q$) and work ($w$) are **path functions** that depend on how the process occurs.

> [!info] Internal energy and the First Law (Chemistry convention)
> **Internal energy** ($E$) is the total microscopic kinetic and potential energy of all particles within the system. The **First Law of Thermodynamics** states that energy is conserved; in IUPAC chemistry, any transfer entering the system is positive:
>
> Formula: $\Delta E = q + w$
>
> Units: $\text{J}$ or $\text{kJ}$ (also $\text{cal}$, where $1\text{ cal} = 4.184\text{ J}$ exactly)
>
> *(MESL Roadmap, Section 10.2, p. 548)*

When a reaction produces or consumes gas against an external pressure $P_{\text{ext}}$, the system does **pressure-volume ($P$-$V$) work** by moving a boundary through a volume change $\Delta V = V_f - V_i$. During expansion ($\Delta V > 0$), the system pushes back the surroundings and loses energy, so work *on* the system is negative:

$$w = -P_{\text{ext}}\,\Delta V$$

During compression ($\Delta V < 0$), the surroundings push on the system and add energy to it, so $w > 0$. Because chemistry gas volumes are commonly given in liters and pressures in atmospheres, convert $\text{L}\cdot\text{atm}$ to joules using the exact pressure-volume product equivalence:

$$1\text{ L}\cdot\text{atm} = (10^{-3}\text{ m}^3)(101{,}325\text{ Pa}) = 101.325\text{ J}$$

> [!warning] Convention conflict: Chemistry ($\Delta E = q + w$) vs. Mechanical Engineering Thermodynamics ($\Delta U = Q - W$)
> Philippine mechanical engineering board problems appear in both **MESL (Chemistry)** and **PIPE (Thermodynamics)** contexts using opposite signs for work:
>
> | Quantity | IUPAC / Chemistry convention | ME Thermodynamics convention | Link |
> |---|---|---|---|
> | Internal energy symbol | $E$ | $U$ | Same physical property |
> | First Law statement | $\Delta E = q + w$ | $\Delta U = Q - W$ | Identical energy balance |
> | Heat added to system | $q > 0$ | $Q > 0$ | Same sign |
> | Work during **expansion** ($\Delta V > 0$) | $w = -P_{\text{ext}}\Delta V < 0$ (work ON system) | $W = +P_{\text{ext}}\Delta V > 0$ (work BY system) | $w_{\text{chem}} = -W_{\text{ME}}$ |
> | Work during **compression** ($\Delta V < 0$) | $w = -P_{\text{ext}}\Delta V > 0$ | $W = +P_{\text{ext}}\Delta V < 0$ | $w_{\text{chem}} = -W_{\text{ME}}$ |
>
> **Exam rule:** Always check whether the stem asks for *work done ON the system* ($w = -P_{\text{ext}}\Delta V$) or *work done BY the system* ($W = +P_{\text{ext}}\Delta V$). Both conventions produce the exact same $\Delta E$ ($\Delta U$).[^work-sign]

![[chem-3-01-sign-conventions.png|520]]
*Comparison of IUPAC chemistry and mechanical engineering thermodynamics First Law sign conventions on a closed piston-cylinder system.*

> [!example] Worked Example 1. Pressure-Volume Work and Sign Conventions
> A gas mixture inside a piston-cylinder expands against a constant external pressure of $1.80\text{ atm}$ from an initial volume of $2.50\text{ L}$ to a final volume of $8.50\text{ L}$ while absorbing $950\text{ J}$ of heat from a water bath. Compute (a) the $P$-$V$ work in $\text{L}\cdot\text{atm}$ and $\text{kJ}$ under both conventions, and (b) the internal energy change $\Delta E$ ($\Delta U$) in $\text{kJ}$.
>
> **Basis.** Closed system at constant external pressure $P_{\text{ext}} = 1.80\text{ atm}$; $1\text{ L}\cdot\text{atm} = 101.325\text{ J}$.
>
> **Step 1. Compute volume change $\Delta V$.**
> $$\Delta V = V_2 - V_1$$
> $$\Delta V = 8.50\text{ L} - 2.50\text{ L} = +6.00\text{ L}$$
>
> **Step 2. Compute work under the IUPAC chemistry convention (work ON system).**
> $$w = -P_{\text{ext}}\,\Delta V$$
> $$w = -(1.80\text{ atm})(+6.00\text{ L}) = -10.80\text{ L}\cdot\text{atm}$$
> $$w = (-10.80\text{ L}\cdot\text{atm})\left(\frac{101.325\text{ J}}{1\text{ L}\cdot\text{atm}}\right) = -1{,}094.31\text{ J} = -1.094\text{ kJ}$$
>
> **Step 3. Compute work under the ME thermodynamics convention (work BY system).**
> $$W_{\text{by}} = +P_{\text{ext}}\,\Delta V$$
> $$W_{\text{by}} = +(1.80\text{ atm})(+6.00\text{ L}) = +10.80\text{ L}\cdot\text{atm} = +1{,}094.31\text{ J} = +1.094\text{ kJ}$$
>
> **Step 4. Verify $\Delta E$ ($\Delta U$) under both conventions.**
> Using chemistry convention ($q = +950\text{ J}$):
> $$\Delta E = q + w = +950\text{ J} + (-1{,}094.31\text{ J}) = -144.31\text{ J} = -0.1443\text{ kJ}$$
> Using ME convention ($Q = +950\text{ J}$):
> $$\Delta U = Q - W_{\text{by}} = +950\text{ J} - (+1{,}094.31\text{ J}) = -144.31\text{ J} = -0.1443\text{ kJ}$$
>
> > [!success] Answer
> > (a) $w_{\text{chem}} = -10.80\text{ L}\cdot\text{atm} = -1.094\text{ kJ}$ (on system); $W_{\text{ME}} = +10.80\text{ L}\cdot\text{atm} = +1.094\text{ kJ}$ (by system).  
> > (b) $\Delta E = \Delta U = -0.1443\text{ kJ}$ ($-144.3\text{ J}$) under both conventions.

---

## 2. Enthalpy, Reaction Energetics, and Heats of Solution

Most laboratory and industrial reactions occur in open vessels exposed to constant atmospheric pressure rather than rigid sealed tanks. Because boundary expansion work automatically accompanies any volume change at constant pressure, chemists define **enthalpy** to isolate the heat exchanged at constant pressure. *(MESL Roadmap, Section 10.2, p. 548)*

> [!info] Enthalpy ($H$)
> **Enthalpy** is a thermodynamic state function defined as the sum of internal energy and the pressure-volume product:
>
> Formula: $H = E + PV$
>
> For a process at constant pressure ($P = P_{\text{ext}}$) with only $P$-$V$ work: $\Delta H = \Delta E + P\Delta V = (q_p - P\Delta V) + P\Delta V = q_p$.
>
> Units: $\text{J}$ or $\text{kJ}$ (molar enthalpy in $\text{kJ/mol}$)
>
> *(MESL Roadmap, Section 10.2, p. 548)*

When gases are consumed or produced at constant temperature $T$, the $P\Delta V$ difference between $\Delta H$ and $\Delta E$ is dominated by the change in moles of gas, because liquid and solid molar volumes are negligible compared to gas molar volumes ($\sim 24.5\text{ L/mol}$ vs. $\sim 0.018\text{ L/mol}$ at $298\text{ K}$ and $1\text{ atm}$). Applying the ideal gas law $PV = nRT$ gives:

$$\Delta H = \Delta E + \Delta n_{\text{gas}}\,RT$$

where $\Delta n_{\text{gas}} = \sum n_{\text{products(gas)}} - \sum n_{\text{reactants(gas)}}$, $R = 8.3145\text{ J/(mol}\cdot\text{K)} = 8.3145\times 10^{-3}\text{ kJ/(mol}\cdot\text{K)}$, and $T$ is absolute temperature in kelvin ($\text{K}$).

> [!tip] Quick fact
> In $\Delta n_{\text{gas}}$, count **only gaseous species** labeled $(g)$. Never include solids $(s)$, liquids $(l)$, or aqueous solutes $(aq)$.

### 2.1 Exothermic and Endothermic Processes

Capote and Mandawe define **exothermic changes** as physical or chemical changes that cause energy release from the substance to the surroundings, and **endothermic changes** as physical or chemical changes in which energy is absorbed by the substance *(Capote & Mandawe, p. 478)*. Under constant pressure ($\Delta H = q_p$):

- **Exothermic process ($\Delta H < 0$):** Heat leaves the system ($q_p < 0$); products sit at lower enthalpy than reactants ($H_{\text{prod}} < H_{\text{react}}$), and the surroundings warm up.
- **Endothermic process ($\Delta H > 0$):** Heat enters the system ($q_p > 0$); products sit at higher enthalpy than reactants ($H_{\text{prod}} > H_{\text{react}}$), and the surroundings cool down.

![[chem-3-02-enthalpy-diagrams.png|520]]
*Enthalpy diagrams comparing an exothermic reaction ($\Delta H < 0$, heat released) and an endothermic reaction ($\Delta H > 0$, heat absorbed) with activation energy $E_a$ labeled.*

### 2.2 Thermochemical Equations and Heats of Solution

A **thermochemical equation** reports both the balanced chemical equation (with physical states $(s), (l), (g), (aq)$ specified) and the corresponding $\Delta H$ value. Two algebraic rules govern all thermochemical equations:

1. **Stoichiometric scaling:** $\Delta H$ is an extensive property. Multiplying all stoichiometric coefficients by a factor $c$ multiplies $\Delta H$ by $c$.
2. **Direction reversal:** Reversing reactants and products negates the sign of $\Delta H$ ($\Delta H_{\text{reverse}} = -\Delta H_{\text{forward}}$).

Physical dissolution also exhibits measurable enthalpy changes called **heats of solution** ($\Delta H_{\text{soln}}$):

- **Endothermic heat of solution ($\Delta H_{\text{soln}} > 0$):** Energy absorbed to break apart crystal lattice bonds exceeds the hydration energy released when water molecules surround the ions, cooling the solution (as when dissolving $\text{NH}_4\text{NO}_3$ in an instant cold pack).
- **Exothermic heat of solution ($\Delta H_{\text{soln}} < 0$):** Hydration or water-binding energy exceeds lattice energy, releasing heat (for example, moisture absorption by a desiccant such as $\text{CaCl}_2$ or mixing concentrated $\text{H}_2\text{SO}_4$ into water).

> [!tip] Quick fact
> When a solid solute absorbs energy as it enters solution, the process has an **endothermic heat of solution**; moisture absorption by a solid desiccant (such as anhydrous $\text{CaCl}_2$) demonstrates an **exothermic heat of solution**.

> [!example] Worked Example 2. Relating $\Delta H$ and $\Delta E$ for Propane Combustion
> The standard enthalpy of combustion of propane gas to liquid water at $25.00^\circ\text{C}$ ($298.15\text{ K}$) is $\Delta H^\circ = -2{,}219.2\text{ kJ/mol}$:
> $$\text{C}_3\text{H}_8(g) + 5\text{O}_2(g) \longrightarrow 3\text{CO}_2(g) + 4\text{H}_2\text{O}(l)$$
> Calculate the standard internal energy change $\Delta E^\circ$ in $\text{kJ/mol}$ at $298.15\text{ K}$.
>
> **Basis.** $T = 298.15\text{ K}$; ideal gas behavior for gaseous species; negligible condensed-phase molar volume; $R = 8.3145\times 10^{-3}\text{ kJ/(mol}\cdot\text{K)}$.
>
> **Step 1. Count $\Delta n_{\text{gas}}$ (gases only).**
> $$\Delta n_{\text{gas}} = n_{\text{prod(gas)}} - n_{\text{react(gas)}}$$
> $$\Delta n_{\text{gas}} = 3\text{ mol CO}_2(g) - (1\text{ mol C}_3\text{H}_8(g) + 5\text{ mol O}_2(g)) = -3\text{ mol}$$
> *(Note: $4\text{ mol H}_2\text{O}(l)$ is liquid and is excluded.)*
>
> **Step 2. Compute the $\Delta n_{\text{gas}}RT$ work term.**
> $$\Delta n_{\text{gas}}RT = (-3\text{ mol})\left(8.3145\times 10^{-3}\ \frac{\text{kJ}}{\text{mol}\cdot\text{K}}\right)(298.15\text{ K}) = -7.437\text{ kJ}$$
>
> **Step 3. Solve for $\Delta E^\circ$.**
> $$\Delta E^\circ = \Delta H^\circ - \Delta n_{\text{gas}}RT$$
> $$\Delta E^\circ = -2{,}219.2\text{ kJ/mol} - (-7.437\text{ kJ/mol}) = -2{,}211.76\text{ kJ/mol}$$
>
> > [!success] Answer
> > $\Delta E^\circ = -2{,}211.8\text{ kJ/mol}$ (about $7.4\text{ kJ/mol}$ less negative than $\Delta H^\circ$ because atmospheric compression does work on the contracting gas system).

---

## 3. Calorimetry (Constant-Pressure and Constant-Volume)

**Calorimetry** measures the heat absorbed or released by a physical or chemical process by tracking the temperature change $\Delta T = T_{\text{final}} - T_{\text{initial}}$ of a calibrated medium. *(MESL Roadmap, Section 10.2, p. 549)*

> [!info] Heat capacity definitions
> - **Specific heat capacity ($c$):** Heat required to raise $1\text{ g}$ (or $1\text{ kg}$) of a substance by $1\text{ K}$ ($1^\circ\text{C}$). Units: $\text{J/(g}\cdot\text{K)}$ or $\text{kJ/(kg}\cdot\text{K)}$; for liquid water near $25^\circ\text{C}$, $c = 4.184\text{ J/(g}\cdot\text{K)}$.
> - **Molar heat capacity ($C_m$):** Heat required to raise $1\text{ mol}$ of a substance by $1\text{ K}$. Units: $\text{J/(mol}\cdot\text{K)}$; $C_m = c \times M$.
> - **Calorimeter heat capacity ($C_{\text{cal}}$):** Heat required to raise the entire calorimeter assembly (vessel, stirrer, thermometer, and for bomb calorimeters, the surrounding water bath) by $1\text{ K}$. Units: $\text{J/K}$ or $\text{kJ/K}$.
>
> *(MESL Roadmap, Section 10.2, p. 549)*

By the First Law on an adiabatic calorimeter boundary, all heat released by the reaction is absorbed by the solution and calorimeter hardware (so $q_{\text{rxn}} + q_{\text{soln}} + q_{\text{cal}} = 0$):

### 3.1 Constant-Pressure (Coffee-Cup) Calorimetry

In an open-to-atmosphere nested polystyrene cup calorimeter, pressure stays constant at atmospheric pressure ($P = \text{const}$), so the measured reaction heat equals the enthalpy change:

$$\Delta H = q_p = q_{\text{rxn}} = -\left(q_{\text{soln}} + q_{\text{cal}}\right) = -\left(m_{\text{soln}} c_{\text{soln}} + C_{\text{cal}}\right)\Delta T$$

When a problem states an ideal calorimeter ($C_{\text{cal}} \approx 0$), the $C_{\text{cal}}\Delta T$ term drops out. Dividing $q_{\text{rxn}}$ by the moles of limiting reactant $n_{\text{lim}}$ gives the molar enthalpy of reaction $\Delta H_{\text{rxn}}$ in $\text{kJ/mol}$.

### 3.2 Constant-Volume (Bomb) Calorimetry

Combustion heats are measured in a rigid, thick-walled steel **bomb calorimeter** charged with excess $\text{O}_2$ and submerged in an insulated water bath. Because the rigid steel vessel prevents expansion ($\Delta V = 0$), boundary work is zero ($w = 0$) and the measured reaction heat equals the **internal energy change** $\Delta E$, not $\Delta H$:

$$\Delta E = q_v = q_{\text{rxn},v} = -C_{\text{cal}}\,\Delta T$$

Here $C_{\text{cal}}$ is normally the total calorimeter constant (steel bomb + water bath + stirrer) calibrated beforehand with a standard such as benzoic acid. To report the constant-pressure enthalpy of combustion $\Delta H_c$, convert $\Delta E_c$ using the ideal-gas relation from Section 2:

$$\Delta H_c = \Delta E_c + \Delta n_{\text{gas}}\,RT$$

![[chem-3-03-calorimeters.png|520]]
*Schematics of a constant-pressure coffee-cup calorimeter ($q_p = \Delta H$) and a constant-volume bomb calorimeter ($q_v = \Delta E$).*

> [!example] Worked Example 3. Coffee-Cup Neutralization Calorimetry
> In a coffee-cup calorimeter with heat capacity $C_{\text{cal}} = 24.0\text{ J/K}$, $100.0\text{ mL}$ of $1.00\text{ M HCl}(aq)$ is mixed with $100.0\text{ mL}$ of $1.00\text{ M NaOH}(aq)$, both initially at $22.40^\circ\text{C}$. After mixing, the temperature rises to $28.75^\circ\text{C}$. Assume the combined solution has mass $m_{\text{soln}} = 200.0\text{ g}$ and specific heat $c_{\text{soln}} = 4.184\text{ J/(g}\cdot\text{K)}$. Calculate the molar enthalpy of neutralization $\Delta H_{\text{neut}}$ in $\text{kJ/mol}$.
>
> **Basis.** Constant pressure ($q_p = \Delta H$); adiabatic outer boundary; $\text{HCl}(aq) + \text{NaOH}(aq) \to \text{NaCl}(aq) + \text{H}_2\text{O}(l)$.
>
> **Step 1. Find $\Delta T$ and heat absorbed by the solution and calorimeter.**
> $$\Delta T = T_f - T_i = 28.75^\circ\text{C} - 22.40^\circ\text{C} = +6.35^\circ\text{C} = +6.35\text{ K}$$
> $$q_{\text{soln}} = m_{\text{soln}} c_{\text{soln}} \Delta T = (200.0\text{ g})\left(4.184\ \frac{\text{J}}{\text{g}\cdot\text{K}}\right)(6.35\text{ K}) = +5{,}313.68\text{ J}$$
> $$q_{\text{cal}} = C_{\text{cal}} \Delta T = \left(24.0\ \frac{\text{J}}{\text{K}}\right)(6.35\text{ K}) = +152.40\text{ J}$$
>
> **Step 2. Compute heat of reaction $q_{\text{rxn}}$ and moles neutralized.**
> $$q_{\text{rxn}} = -(q_{\text{soln}} + q_{\text{cal}}) = -(5{,}313.68\text{ J} + 152.40\text{ J}) = -5{,}466.08\text{ J} = -5.4661\text{ kJ}$$
> $$n_{\text{H}_2\text{O}} = (0.1000\text{ L})(1.00\text{ mol/L}) = 0.1000\text{ mol}$$
>
> **Step 3. Compute molar $\Delta H_{\text{neut}}$.**
> $$\Delta H_{\text{neut}} = \frac{q_{\text{rxn}}}{n_{\text{H}_2\text{O}}} = \frac{-5.4661\text{ kJ}}{0.1000\text{ mol}} = -54.66\text{ kJ/mol}$$
>
> > [!success] Answer
> > $\Delta H_{\text{neut}} = -54.7\text{ kJ/mol}$ (exothermic).

> [!example] Worked Example 4. Bomb Calorimetry ($\Delta E$ to $\Delta H$)
> A $1.5622\text{ g}$ sample of liquid benzene ($\text{C}_6\text{H}_6(l)$, $M = 78.11\text{ g/mol}$) is burned completely in excess $\text{O}_2$ at $25.00^\circ\text{C}$ ($298.15\text{ K}$) inside a bomb calorimeter with calibrated heat capacity $C_{\text{cal}} = 10.25\text{ kJ/K}$. The calorimeter temperature increases by $\Delta T = +6.368\text{ K}$. Find (a) $\Delta E_c$ and (b) $\Delta H_c$ in $\text{kJ/mol}$ for the combustion reaction:
> $$\text{C}_6\text{H}_6(l) + \frac{15}{2}\text{O}_2(g) \longrightarrow 6\text{CO}_2(g) + 3\text{H}_2\text{O}(l)$$
>
> **Basis.** Rigid bomb ($\Delta V = 0 \implies q_v = \Delta E$); ideal gas behavior for gases at $298.15\text{ K}$; $R = 8.3145\times 10^{-3}\text{ kJ/(mol}\cdot\text{K)}$.
>
> **Step 1. Calculate moles of benzene burned and constant-volume heat $q_v$.**
> $$n_{\text{C}_6\text{H}_6} = \frac{1.5622\text{ g}}{78.11\text{ g/mol}} = 0.02000\text{ mol}$$
> $$q_v = -C_{\text{cal}}\,\Delta T = -\left(10.25\ \frac{\text{kJ}}{\text{K}}\right)(6.368\text{ K}) = -65.272\text{ kJ}$$
>
> **Step 2. Compute molar internal energy of combustion $\Delta E_c$.**
> $$\Delta E_c = \frac{q_v}{n_{\text{C}_6\text{H}_6}} = \frac{-65.272\text{ kJ}}{0.02000\text{ mol}} = -3{,}263.60\text{ kJ/mol}$$
>
> **Step 3. Convert $\Delta E_c$ to $\Delta H_c$ using $\Delta n_{\text{gas}}$.**
> $$\Delta n_{\text{gas}} = 6\text{ mol CO}_2(g) - 7.5\text{ mol O}_2(g) = -1.5\text{ mol}$$
> $$\Delta n_{\text{gas}}RT = (-1.5\text{ mol})\left(8.3145\times 10^{-3}\ \frac{\text{kJ}}{\text{mol}\cdot\text{K}}\right)(298.15\text{ K}) = -3.718\text{ kJ/mol}$$
> $$\Delta H_c = \Delta E_c + \Delta n_{\text{gas}}RT = -3{,}263.60\text{ kJ/mol} + (-3.718\text{ kJ/mol}) = -3{,}267.32\text{ kJ/mol}$$
>
> > [!success] Answer
> > (a) $\Delta E_c = -3{,}263.6\text{ kJ/mol}$; (b) $\Delta H_c = -3{,}267.3\text{ kJ/mol}$.

---

## 4. Hess's Law, Standard Enthalpies of Formation, and Bond Energies

Because enthalpy $H$ is a state function, the enthalpy change between two states depends only on the initial reactants and final products, not on the intermediate reactions taken. *(MESL Roadmap, Section 10.2, p. 549)*

> [!info] Hess's Law of Heat Summation
> If a chemical reaction can be expressed as the algebraic sum of two or more intermediate steps, the overall enthalpy change $\Delta H_{\text{rxn}}$ equals the algebraic sum of the enthalpy changes of those individual steps:
>
> $$\Delta H_{\text{overall}} = \sum \Delta H_i$$
>
> *(MESL Roadmap, Section 10.2, p. 549)*

![[chem-3-04-hess-cycle.png|520]]
*Hess's Law thermodynamic cycle showing direct hydrogenation of acetylene ($\text{C}_2\text{H}_2$) compared against the two-branch combustion path through common products $2\text{CO}_2(g) + 3\text{H}_2\text{O}(l)$.*

> [!example] Worked Example 5. Multi-Step Hess's Law Calculation
> Use the following standard enthalpies of combustion at $298.15\text{ K}$ to find $\Delta H_{\text{rxn}}^\circ$ for the hydrogenation of acetylene to ethane:
> $$\text{C}_2\text{H}_2(g) + 2\text{H}_2(g) \longrightarrow \text{C}_2\text{H}_6(g)$$
> Given:
> (1) $\text{C}_2\text{H}_2(g) + \frac{5}{2}\text{O}_2(g) \to 2\text{CO}_2(g) + \text{H}_2\text{O}(l), \qquad \Delta H_1^\circ = -1{,}299.6\text{ kJ}$
> (2) $\text{H}_2(g) + \frac{1}{2}\text{O}_2(g) \to \text{H}_2\text{O}(l), \qquad \Delta H_2^\circ = -285.8\text{ kJ}$
> (3) $\text{C}_2\text{H}_6(g) + \frac{7}{2}\text{O}_2(g) \to 2\text{CO}_2(g) + 3\text{H}_2\text{O}(l), \qquad \Delta H_3^\circ = -1{,}559.7\text{ kJ}$
>
> **Basis.** Enthalpy is a state function; apply scaling and reversal rules to match the target equation.
>
> **Step 1. Keep Eq. (1) as written (puts $1\text{ mol C}_2\text{H}_2(g)$ on the reactant side).**
> $$\text{C}_2\text{H}_2(g) + \frac{5}{2}\text{O}_2(g) \to 2\text{CO}_2(g) + \text{H}_2\text{O}(l), \qquad \Delta H_1^\circ = -1{,}299.6\text{ kJ}$$
>
> **Step 2. Multiply Eq. (2) by $2$ (supplies $2\text{ mol H}_2(g)$ on the reactant side).**
> $$2\text{H}_2(g) + \text{O}_2(g) \to 2\text{H}_2\text{O}(l), \qquad 2\Delta H_2^\circ = 2(-285.8\text{ kJ}) = -571.6\text{ kJ}$$
>
> **Step 3. Reverse Eq. (3) (places $1\text{ mol C}_2\text{H}_6(g)$ on the product side and negates $\Delta H_3^\circ$).**
> $$2\text{CO}_2(g) + 3\text{H}_2\text{O}(l) \to \text{C}_2\text{H}_6(g) + \frac{7}{2}\text{O}_2(g), \qquad -\Delta H_3^\circ = +1{,}559.7\text{ kJ}$$
>
> **Step 4. Sum equations and cancel intermediates ($2\text{CO}_2$, $3\text{H}_2\text{O}$, and $\frac{7}{2}\text{O}_2$).**
> $$\Delta H_{\text{rxn}}^\circ = (-1{,}299.6\text{ kJ}) + (-571.6\text{ kJ}) + (+1{,}559.7\text{ kJ}) = -311.5\text{ kJ}$$
>
> > [!success] Answer
> > $\Delta H_{\text{rxn}}^\circ = -311.5\text{ kJ}$ (exothermic).

### 4.1 Standard Enthalpies of Formation ($\Delta H_f^\circ$) and Combustion ($\Delta H_c^\circ$)

To tabulate reaction enthalpies without writing Hess's Law steps every time, chemists reference every compound to its pure elements in their most stable **standard states** (pressure $1\text{ bar}$ or $1\text{ atm}$, temperature commonly $298.15\text{ K} = 25^\circ\text{C}$, and $1\text{ M}$ concentration for aqueous ions).

> [!info] Standard enthalpy of formation ($\Delta H_f^\circ$) and combustion ($\Delta H_c^\circ$)
> - **Standard enthalpy of formation ($\Delta H_f^\circ$):** Enthalpy change when $1\text{ mol}$ of a substance in its standard state is formed directly from its constituent elements in their most stable reference forms. By definition, **$\Delta H_f^\circ = 0$ for any element in its reference state** (such as $\text{O}_2(g)$, $\text{N}_2(g)$, $\text{H}_2(g)$, $\text{C}(\text{graphite})$, $\text{Fe}(s)$, $\text{Br}_2(l)$).
> - **Standard enthalpy of combustion ($\Delta H_c^\circ$):** Enthalpy change when $1\text{ mol}$ of a substance burns completely in excess $\text{O}_2(g)$ at standard conditions. (In mechanical engineering fuels, $-\Delta H_c^\circ$ corresponds to the **Higher Heating Value (HHV)** when $\text{H}_2\text{O}(l)$ forms, and **Lower Heating Value (LHV)** when $\text{H}_2\text{O}(g)$ forms.)
>
> Units: $\text{kJ/mol}$
>
> *(MESL Roadmap, Section 10.2, p. 549)*

Using $\Delta H_f^\circ$ tables, any reaction enthalpy is calculated by subtracting the reactant formation sum from the product formation sum:

$$\Delta H_{\text{rxn}}^\circ = \sum n_{\text{prod}}\,\Delta H_f^\circ(\text{products}) - \sum m_{\text{react}}\,\Delta H_f^\circ(\text{reactants})$$

### 4.2 Estimating $\Delta H_{\text{rxn}}$ from Average Bond Energies

When formation tables are unavailable for a gas-phase molecule, you can estimate $\Delta H_{\text{rxn}}$ from average **bond dissociation energies** ($D > 0$, the positive energy required to break $1\text{ mol}$ of a specific bond in the gas phase). Breaking reactant bonds absorbs energy ($+$), while forming product bonds releases energy ($-$):

$$\Delta H_{\text{rxn}} \approx \sum D(\text{bonds broken in reactants}) - \sum D(\text{bonds formed in products})$$

> [!warning] Sign-order trap: $\Delta H_f^\circ$ vs. Bond Energies
> - Using $\Delta H_f^\circ$: **Products minus Reactants** ($\sum \text{products} - \sum \text{reactants}$).
> - Using Bond Energies $D$: **Reactants (broken) minus Products (formed)** ($\sum \text{broken} - \sum \text{formed}$).
>
> Reversing the order in a bond-energy problem flips the sign of $\Delta H_{\text{rxn}}$ from exothermic to endothermic. Also remember that bond energies apply strictly to **gaseous** molecules and yield only approximate estimates because average $D$ values vary slightly by molecular environment (except for specific triatomic values such as $\text{C}=\text{O}$ in $\text{CO}_2$).

> [!example] Worked Example 6. Standard Reaction Enthalpy via $\Delta H_f^\circ$ vs. Bond Energies
> Compute the standard enthalpy of gas-phase methane combustion at $298.15\text{ K}$:
> $$\text{CH}_4(g) + 2\text{O}_2(g) \longrightarrow \text{CO}_2(g) + 2\text{H}_2\text{O}(g)$$
> **(a) Exact value** using standard enthalpies of formation: $\Delta H_f^\circ[\text{CH}_4(g)] = -74.8\text{ kJ/mol}$, $\Delta H_f^\circ[\text{O}_2(g)] = 0\text{ kJ/mol}$, $\Delta H_f^\circ[\text{CO}_2(g)] = -393.5\text{ kJ/mol}$, $\Delta H_f^\circ[\text{H}_2\text{O}(g)] = -241.8\text{ kJ/mol}$.  
> **(b) Estimate** using bond energies: $D(\text{C}-\text{H}) = 413\text{ kJ/mol}$, $D(\text{O}=\text{O}) = 498\text{ kJ/mol}$, $D(\text{C}=\text{O in CO}_2) = 799\text{ kJ/mol}$, $D(\text{O}-\text{H}) = 463\text{ kJ/mol}$.
>
> **Basis.** All species are gaseous at $298.15\text{ K}$; $\text{O}_2(g)$ is an element in its reference state ($\Delta H_f^\circ = 0$).
>
> **Step 1. Part (a) — Apply Products minus Reactants with $\Delta H_f^\circ$.**
> $$\Delta H_{\text{rxn}}^\circ = \left[1(-393.5) + 2(-241.8)\right] - \left[1(-74.8) + 2(0)\right]$$
> $$\Delta H_{\text{rxn}}^\circ = (-877.1\text{ kJ}) - (-74.8\text{ kJ}) = -802.3\text{ kJ/mol CH}_4$$
>
> **Step 2. Part (b) — Count bonds broken in reactants and formed in products.**
> Reactant bonds broken ($1\text{ CH}_4$ has $4\ \text{C}-\text{H}$; $2\text{ O}_2$ has $2\ \text{O}=\text{O}$):
> $$\sum D_{\text{broken}} = 4(413\text{ kJ}) + 2(498\text{ kJ}) = 1{,}652 + 996 = 2{,}648\text{ kJ}$$
> Product bonds formed ($1\text{ CO}_2$ has $2\ \text{C}=\text{O}$; $2\text{ H}_2\text{O}$ has $4\ \text{O}-\text{H}$):
> $$\sum D_{\text{formed}} = 2(799\text{ kJ}) + 4(463\text{ kJ}) = 1{,}598 + 1{,}852 = 3{,}450\text{ kJ}$$
>
> **Step 3. Apply Broken minus Formed.**
> $$\Delta H_{\text{rxn}} \approx 2{,}648\text{ kJ} - 3{,}450\text{ kJ} = -802.0\text{ kJ/mol CH}_4$$
>
> > [!success] Answer
> > (a) Exact $\Delta H_{\text{rxn}}^\circ = -802.3\text{ kJ/mol}$; (b) Bond-energy estimate $\Delta H_{\text{rxn}} \approx -802\text{ kJ/mol}$.

---

## 5. Entropy, Second and Third Laws, and Gibbs Free Energy

An exothermic reaction ($\Delta H < 0$) is not automatically spontaneous; ice melts endothermically ($\Delta H > 0$) above $0^\circ\text{C}$. Determining whether a chemical process proceeds spontaneously requires combining enthalpy with **entropy** ($S$). *(MESL Roadmap, Section 10.2, p. 550)*

> [!info] Entropy ($S$), Second Law, and Third Law
> **Entropy** ($S$) is a thermodynamic state function measuring molecular randomness (the number of accessible microstates $W$ via Boltzmann's relation $S = k_B \ln W$).
>
> - **Second Law of Thermodynamics:** For any spontaneous process, the total entropy of the universe increases; at reversible equilibrium it remains constant:
>   $$\Delta S_{\text{univ}} = \Delta S_{\text{sys}} + \Delta S_{\text{surr}} \ge 0$$
> - **Third Law of Thermodynamics:** The entropy of a pure, perfectly ordered crystalline substance at absolute zero ($0\text{ K}$) is zero: $S^\circ(0\text{ K}) = 0$.
>
> Units: $\text{J/(mol}\cdot\text{K)}$ or $\text{kJ/(mol}\cdot\text{K)}$
>
> *(MESL Roadmap, Section 10.2, p. 550)*

Because $S^\circ(0\text{ K}) = 0$ establishes an absolute zero reference, **elements have nonzero standard molar entropies $S^\circ > 0$ at $298.15\text{ K}$** (unlike $\Delta H_f^\circ = 0$). Standard reaction entropy is:

$$\Delta S_{\text{rxn}}^\circ = \sum n_{\text{prod}}\,S^\circ(\text{products}) - \sum m_{\text{react}}\,S^\circ(\text{reactants})$$

Qualitatively, $\Delta S > 0$ whenever a reaction increases the number of moles of gas ($\Delta n_{\text{gas}} > 0$), melts or vaporizes a condensed phase, or dissolves a solid into dispersed ions.

> [!tip] Quick fact
> Entropy tables report $S^\circ$ in **$\text{J/(mol}\cdot\text{K)}$**, whereas $\Delta H^\circ$ and $\Delta G^\circ$ are reported in **$\text{kJ/mol}$** — a factor of $1{,}000$ difference. Always divide $\Delta S$ by $1{,}000$ before substituting into $\Delta G = \Delta H - T\Delta S$.

### 5.1 Gibbs Free Energy ($G$) and Spontaneity Quadrants

For a system at constant temperature $T$ and constant pressure $P$, substituting $\Delta S_{\text{surr}} = -\Delta H_{\text{sys}}/T$ into the Second Law yields a single system-only spontaneity criterion, the **Gibbs free energy** ($G = H - TS$):

$$\Delta G = \Delta H - T\Delta S$$

- **$\Delta G < 0$:** Forward process is **spontaneous** (thermodynamically favorable, exergonic).
- **$\Delta G = 0$:** System is at **chemical or phase equilibrium**.
- **$\Delta G > 0$:** Forward process is **non-spontaneous** (endergonic; the reverse reaction is spontaneous).

Because $\Delta H$ and $\Delta S$ vary weakly with temperature compared to the $T\Delta S$ term, the signs of $\Delta H$ and $\Delta S$ divide all reactions into four spontaneity quadrants, with a **crossover temperature** $T_{\text{eq}} = \Delta H / \Delta S$ whenever $\Delta H$ and $\Delta S$ share the same sign:

![[chem-3-05-gibbs-spontaneity-quadrants.png|520]]
*The four Gibbs free energy spontaneity quadrants defined by the signs of $\Delta H$ and $\Delta S$, showing temperature dependence and crossover condition $T_{\text{eq}} = \Delta H/\Delta S$.*

### 5.2 Standard $\Delta G^\circ$, Reaction Quotient $Q$, and Equilibrium Constant $K$

Just like $\Delta H^\circ$, standard Gibbs free energy of reaction at $298.15\text{ K}$ can be computed either from $\Delta G^\circ = \Delta H^\circ - T\Delta S^\circ$ or from tabulated standard free energies of formation $\Delta G_f^\circ$ (where $\Delta G_f^\circ = 0$ for elements in their reference state):

$$\Delta G_{\text{rxn}}^\circ = \sum n_{\text{prod}}\,\Delta G_f^\circ(\text{products}) - \sum m_{\text{react}}\,\Delta G_f^\circ(\text{reactants})$$

Under non-standard pressures or concentrations described by the reaction quotient $Q$, the actual free energy change is:

$$\Delta G = \Delta G^\circ + RT\ln Q$$

At equilibrium, $\Delta G = 0$ and $Q = K$, connecting chemical thermodynamics directly to the equilibrium constant $K$ ($K_p$ for gases in bar/atm, $K_c$ for dilute solutions):

$$\Delta G^\circ = -RT\ln K \qquad \Longleftrightarrow \qquad K = \exp\left(-\frac{\Delta G^\circ}{RT}\right)$$

> [!tip] Quick fact
> When $\Delta G^\circ < 0$, $\ln K > 0$ and **$K > 1$** (products favored at equilibrium). When $\Delta G^\circ > 0$, $\ln K < 0$ and **$K < 1$** (reactants favored at equilibrium). Note the unit requirement: $\Delta G^\circ$ must be in **$\text{J/mol}$** when using $R = 8.3145\text{ J/(mol}\cdot\text{K)}$.

> [!example] Worked Example 7. Calcination Spontaneity and Crossover Temperature
> Limestone calcination ($\text{CaCO}_3(s) \to \text{CaO}(s) + \text{CO}_2(g)$) has $\Delta H^\circ = +178.3\text{ kJ/mol}$ and $\Delta S^\circ = +160.5\text{ J/(mol}\cdot\text{K)}$ at $298.15\text{ K}$. Assuming $\Delta H^\circ$ and $\Delta S^\circ$ remain nearly constant with temperature: (a) find $\Delta G^\circ$ at $298.15\text{ K}$, (b) find the minimum temperature $T_{\text{eq}}$ above which calcination becomes spontaneous at $1\text{ bar}$ $\text{CO}_2$, and (c) verify $\Delta G^\circ$ at $1{,}200\text{ K}$.
>
> **Basis.** Standard pressure $1\text{ bar}$; $\Delta H^\circ$ and $\Delta S^\circ$ approximated as temperature-independent.
>
> **Step 1. Convert $\Delta S^\circ$ from $\text{J/(mol}\cdot\text{K)}$ to $\text{kJ/(mol}\cdot\text{K)}$.**
> $$\Delta S^\circ = \frac{160.5\text{ J/(mol}\cdot\text{K)}}{1{,}000\text{ J/kJ}} = +0.1605\text{ kJ/(mol}\cdot\text{K)}$$
>
> **Step 2. Part (a) — Compute $\Delta G^\circ$ at $298.15\text{ K}$.**
> $$\Delta G^\circ = \Delta H^\circ - T\Delta S^\circ$$
> $$\Delta G^\circ = 178.3\text{ kJ/mol} - (298.15\text{ K})\left(0.1605\ \frac{\text{kJ}}{\text{mol}\cdot\text{K}}\right) = +130.45\text{ kJ/mol}$$
> Since $\Delta G^\circ > 0$, calcination is non-spontaneous at $25^\circ\text{C}$.
>
> **Step 3. Part (b) — Solve for crossover temperature ($\Delta G^\circ = 0$).**
> $$T_{\text{eq}} = \frac{\Delta H^\circ}{\Delta S^\circ} = \frac{178.3\text{ kJ/mol}}{0.1605\text{ kJ/(mol}\cdot\text{K)}} = 1{,}110.90\text{ K} = 837.8^\circ\text{C}$$
> Because $\Delta H^\circ > 0$ and $\Delta S^\circ > 0$ (Case III), the reaction is spontaneous for $T > 1{,}110.9\text{ K}$.
>
> **Step 4. Part (c) — Compute $\Delta G^\circ$ at $1{,}200\text{ K}$.**
> $$\Delta G^\circ(1{,}200\text{ K}) = 178.3\text{ kJ/mol} - (1{,}200\text{ K})\left(0.1605\ \frac{\text{kJ}}{\text{mol}\cdot\text{K}}\right) = -14.30\text{ kJ/mol}$$
>
> > [!success] Answer
> > (a) $\Delta G^\circ(298.15\text{ K}) = +130.5\text{ kJ/mol}$ (non-spontaneous); (b) $T_{\text{eq}} = 1{,}111\text{ K}$ ($838^\circ\text{C}$); (c) $\Delta G^\circ(1{,}200\text{ K}) = -14.3\text{ kJ/mol}$ (spontaneous).

> [!example] Worked Example 8. Equilibrium Constant $K_p$ and Non-Standard $\Delta G$
> For ammonia synthesis $\text{N}_2(g) + 3\text{H}_2(g) \rightleftharpoons 2\text{NH}_3(g)$, $\Delta G^\circ = -32.90\text{ kJ/mol}$ at $298.15\text{ K}$. Calculate (a) the equilibrium constant $K_p$ at $298.15\text{ K}$, and (b) $\Delta G$ at $298.15\text{ K}$ when $P_{\text{N}_2} = 1.0\text{ bar}$, $P_{\text{H}_2} = 3.0\text{ bar}$, and $P_{\text{NH}_3} = 10.0\text{ bar}$.
>
> **Basis.** Ideal gas mixture at $T = 298.15\text{ K}$; standard pressure $P^\circ = 1\text{ bar}$; $R = 8.3145\text{ J/(mol}\cdot\text{K)}$.
>
> **Step 1. Part (a) — Convert $\Delta G^\circ$ to $\text{J/mol}$ and solve for $K_p$.**
> $$\Delta G^\circ = -32.90\text{ kJ/mol} = -32{,}900\text{ J/mol}$$
> $$\ln K_p = -\frac{\Delta G^\circ}{RT} = -\frac{-32{,}900\text{ J/mol}}{\left(8.3145\ \frac{\text{J}}{\text{mol}\cdot\text{K}}\right)(298.15\text{ K})} = +13.2717$$
> $$K_p = e^{13.2717} = 5.805 \times 10^5$$
>
> **Step 2. Part (b) — Evaluate $Q_p$ and $\Delta G = \Delta G^\circ + RT\ln Q_p$.**
> $$Q_p = \frac{P_{\text{NH}_3}^2}{P_{\text{N}_2}\,P_{\text{H}_2}^3} = \frac{(10.0)^2}{(1.0)(3.0)^3} = \frac{100}{27} = 3.7037$$
> $$RT\ln Q_p = \left(8.3145\times 10^{-3}\ \frac{\text{kJ}}{\text{mol}\cdot\text{K}}\right)(298.15\text{ K})\ln(3.7037) = +3.246\text{ kJ/mol}$$
> $$\Delta G = -32.90\text{ kJ/mol} + 3.246\text{ kJ/mol} = -29.65\text{ kJ/mol}$$
>
> > [!success] Answer
> > (a) $K_p = 5.81 \times 10^5$; (b) $\Delta G = -29.65\text{ kJ/mol}$ (forward reaction remains spontaneous because $Q_p < K_p$).

---

## 6. Self-checks

> [!question]- 1. A gas is compressed from $5.0\text{ L}$ to $2.0\text{ L}$ against a constant external pressure of $3.0\text{ atm}$ while releasing $450\text{ J}$ of heat to the surroundings. What is $\Delta E$ in the IUPAC chemistry convention?
> > [!success]- Answer
> > $\Delta V = 2.0 - 5.0 = -3.0\text{ L}$ (compression), so $w = -(3.0\text{ atm})(-3.0\text{ L}) = +9.0\text{ L}\cdot\text{atm} = +9.0(101.325) = +911.93\text{ J}$. Heat is released, so $q = -450\text{ J}$. Thus $\Delta E = -450 + 911.93 = +461.9\text{ J}$.

> [!question]- 2. For the synthesis $\text{N}_2(g) + 3\text{H}_2(g) \to 2\text{NH}_3(g)$ at $298.15\text{ K}$, is $\Delta H$ greater than, equal to, or less than $\Delta E$? By how much?
> > [!success]- Answer
> > $\Delta n_{\text{gas}} = 2 - (1 + 3) = -2\text{ mol}$. Therefore $\Delta H - \Delta E = \Delta n_{\text{gas}}RT = (-2)(8.3145\times 10^{-3})(298.15) = -4.96\text{ kJ/mol}$, so $\Delta H < \Delta E$ by $4.96\text{ kJ/mol}$.

> [!question]- 3. Why does dissolving ammonium nitrate ($\text{NH}_4\text{NO}_3$) in water cool the beaker while adding water to an anhydrous $\text{CaCl}_2$ desiccant warms it?
> > [!success]- Answer
> > $\text{NH}_4\text{NO}_3$ has an **endothermic heat of solution** ($\Delta H_{\text{soln}} > 0$): breaking the ionic lattice absorbs more energy than ion hydration releases, so the solution draws heat from the water. Moisture uptake by a $\text{CaCl}_2$ desiccant has an **exothermic heat of solution** ($\Delta H_{\text{soln}} < 0$), so net hydration energy is released to the surroundings. *(Capote & Mandawe, p. 478)*

> [!question]- 4. A student measures $q_v = -2{,}211.8\text{ kJ/mol}$ for burning propane ($\text{C}_3\text{H}_8(g) + 5\text{O}_2(g) \to 3\text{CO}_2(g) + 4\text{H}_2\text{O}(l)$) in a bomb calorimeter and reports $\Delta H_c = -2{,}211.8\text{ kJ/mol}$. What two errors are in that reasoning?
> > [!success]- Answer
> > First, a bomb calorimeter operates at **constant volume**, so $q_v = \Delta E_c$, not $\Delta H_c$. Second, $\Delta n_{\text{gas}} = 3 - 6 = -3 \neq 0$, so $\Delta H_c = \Delta E_c + \Delta n_{\text{gas}}RT = -2{,}211.8 - 7.4 = -2{,}219.2\text{ kJ/mol}$.

> [!question]- 5. Why is $S^\circ$ for $\text{O}_2(g)$ at $298.15\text{ K}$ equal to $+205.2\text{ J/(mol}\cdot\text{K)}$ while $\Delta H_f^\circ[\text{O}_2(g)] = 0$ and $\Delta G_f^\circ[\text{O}_2(g)] = 0$?
> > [!success]- Answer
> > $\Delta H_f^\circ$ and $\Delta G_f^\circ$ measure the *change* of forming a substance from its reference elements (which is zero for an element already in its reference state). Standard molar entropy $S^\circ$ is an **absolute value** anchored to $S^\circ = 0$ for a perfect crystal at $0\text{ K}$ (Third Law), so any substance above $0\text{ K}$ has $S^\circ > 0$.

> [!question]- 6. A reaction has $\Delta H^\circ = -45.0\text{ kJ/mol}$ and $\Delta S^\circ = -150\text{ J/(mol}\cdot\text{K)}$. Over what temperature range is it spontaneous?
> > [!success]- Answer
> > Both $\Delta H^\circ < 0$ and $\Delta S^\circ < 0$ (Case II: spontaneous at low $T$). Convert $\Delta S^\circ = -0.150\text{ kJ/(mol}\cdot\text{K)}$. Crossover temperature $T_{\text{eq}} = \Delta H^\circ/\Delta S^\circ = (-45.0)/(-0.150) = 300\text{ K}$. The reaction is spontaneous for $T < 300\text{ K}$ ($26.85^\circ\text{C}$).

> [!question]- 7. At $298.15\text{ K}$, a reaction has $\Delta G^\circ = +15.0\text{ kJ/mol}$. What is $K$, and can the forward reaction ever proceed spontaneously if reactants are present in large excess?
> > [!success]- Answer
> > $K = \exp\left(-\frac{15{,}000}{8.3145\times 298.15}\right) = 2.36 \times 10^{-3} < 1$. Yes, the forward reaction can proceed spontaneously whenever the actual reaction quotient satisfies $Q < K$ (since $\Delta G = \Delta G^\circ + RT\ln Q = RT\ln(Q/K) < 0$ when $Q < K$).

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: $P$-$V$ Work, First Law, and $\Delta H$ vs. $\Delta E$
- **Spot it:** Piston volume $V_1 \to V_2$ against external pressure $P_{\text{ext}}$ in $\text{atm}$ and $\text{L}$, or a balanced gas reaction asking for $\Delta E$ from $\Delta H$ (or vice versa) at temperature $T$.
- **3-Minute Steps:**
  1. Compute $\Delta V = V_2 - V_1$. If chemistry convention ("work ON system"), $w = -P_{\text{ext}}\Delta V$; if ME convention ("work BY system"), $W = +P_{\text{ext}}\Delta V$.
  2. Multiply $\text{L}\cdot\text{atm}$ by **$101.325\text{ J/(L}\cdot\text{atm)}$**, then divide by $1{,}000$ for $\text{kJ}$.
  3. For reaction $\Delta H \leftrightarrow \Delta E$: count $\Delta n_{\text{gas}} = \sum n_{\text{prod}(g)} - \sum n_{\text{react}(g)}$ (gases only), compute $\Delta n_{\text{gas}}RT$ using $R = 8.3145\times 10^{-3}\text{ kJ/(mol}\cdot\text{K)}$ and $T(\text{K}) = {}^\circ\text{C} + 273.15$, then apply $\Delta H = \Delta E + \Delta n_{\text{gas}}RT$.
- **Traps & conventions:** Do not mix $\Delta E = q + w$ with $W_{\text{by}} = +P\Delta V$ (flipping the sign of $w$ gives a wrong $\Delta E$). Exclude $(s), (l), (aq)$ from $\Delta n_{\text{gas}}$.
- **Sanity check:** $|\Delta n_{\text{gas}}RT|$ at $298\text{ K}$ is only about $2.48\text{ kJ}$ per mole of gas change, so $\Delta H$ and $\Delta E$ usually differ by less than $15\text{ kJ/mol}$.

### Pattern 2: Coffee-Cup vs. Bomb Calorimetry
- **Spot it:** Temperature change $\Delta T$ given with solution mass/specific heat $m c$ (coffee cup) or calorimeter constant $C_{\text{cal}}$ and sample mass in grams (bomb).
- **3-Minute Steps:**
  1. Compute $\Delta T = T_f - T_i$ and heat absorbed by the surroundings inside the calorimeter: $q_{\text{surr}} = (m_{\text{soln}}c_{\text{soln}} + C_{\text{cal}})\Delta T$.
  2. Negate to get reaction heat: $q_{\text{rxn}} = -q_{\text{surr}}$.
  3. Divide by moles of limiting reactant $n = m/M$ (or $M_{\text{conc}}V$) to get molar $\Delta H$ (coffee cup) or molar $\Delta E$ (bomb).
  4. If bomb calorimeter asks for $\Delta H_c$, add $\Delta n_{\text{gas}}RT$.
- **Traps & conventions:** Forgetting the minus sign in $q_{\text{rxn}} = -q_{\text{cal}}$ turns an exothermic combustion ($\Delta T > 0$) into a positive $\Delta H$. Watch $\text{J}$ vs. $\text{kJ}$ when adding $m c \Delta T$ (usually $\text{J}$) to $C_{\text{cal}}\Delta T$ (sometimes $\text{kJ}$).
- **Sanity check:** Combustion reactions are always strongly exothermic ($\Delta H_c < 0$, typically $-500$ to $-5{,}000\text{ kJ/mol}$).

### Pattern 3: Hess's Law, $\Delta H_f^\circ$, and Bond Energies
- **Spot it:** Multiple step reactions with $\Delta H$ values, a table of $\Delta H_f^\circ$ values, or a list of bond energies ($D$).
- **3-Minute Steps:**
  1. **Hess's Law:** Anchor unique species one by one; multiply $\Delta H_i$ when scaling and flip its sign when reversing.
  2. **From $\Delta H_f^\circ$:** Set elements in reference state to zero, then compute $\sum n\Delta H_f^\circ(\text{prod}) - \sum m\Delta H_f^\circ(\text{react})$.
  3. **From bond energies:** Draw Lewis counts of every single, double, and triple bond, then compute $\sum D(\text{broken}) - \sum D(\text{formed})$.
- **Traps & conventions:** Products minus reactants for $\Delta H_f^\circ$, but **reactants (broken) minus products (formed)** for bond energies. Watch coefficients on $\text{H}_2\text{O}(l)$ vs. $\text{H}_2\text{O}(g)$ ($\sim 44\text{ kJ/mol}$ difference!).
- **Sanity check:** Combustion of hydrocarbons is always negative ($\Delta H < 0$).

### Pattern 4: Gibbs Free Energy, Crossover $T$, and Equilibrium $K$
- **Spot it:** Given $\Delta H^\circ$ ($\text{kJ}$) and $\Delta S^\circ$ ($\text{J/K}$), asking for $\Delta G^\circ$, spontaneity temperature limit, or equilibrium constant $K$.
- **3-Minute Steps:**
  1. Convert $\Delta S^\circ$ from $\text{J/(mol}\cdot\text{K)}$ to **$\text{kJ/(mol}\cdot\text{K)}$** ($\div 1{,}000$) immediately.
  2. Compute $\Delta G^\circ = \Delta H^\circ - T\Delta S^\circ$ with $T$ in kelvin.
  3. For crossover temperature (only when $\Delta H$ and $\Delta S$ have the **same sign**): $T_{\text{eq}} = \Delta H^\circ / \Delta S^\circ$.
  4. For $K$: convert $\Delta G^\circ$ to **$\text{J/mol}$** ($\times 1{,}000$) and compute $K = \exp\left(-\Delta G^\circ / (8.3145\,T)\right)$.
- **Traps & conventions:** Leaving $\Delta S$ in $\text{J/K}$ gives a wildly wrong $T\Delta S$ term (off by $1{,}000\times$). Leaving $\Delta G^\circ$ in $\text{kJ/mol}$ inside $\Delta G^\circ / (RT)$ makes $K \approx 1$ instead of $10^5$ or $10^{-5}$.
- **Sanity check:** Negative $\Delta G^\circ$ must give $K > 1$; positive $\Delta G^\circ$ must give $0 < K < 1$.

---

## Appendix A. Formula sheet

| Category | Equation | Key units & constants |
|---|---|---|
| First Law (Chemistry) | $\Delta E = q + w$ | $E, q, w$ in $\text{J}$ or $\text{kJ}$ ($w > 0$: work ON system) |
| First Law (ME Thermo) | $\Delta U = Q - W$ | $U, Q, W$ in $\text{J}$ or $\text{kJ}$ ($W > 0$: work BY system) |
| Constant-pressure $P$-$V$ work | $w = -P_{\text{ext}}\Delta V = -W_{\text{by}}$ | $1\text{ L}\cdot\text{atm} = 101.325\text{ J}$ |
| Enthalpy definition | $H = E + PV$ | $\Delta H = q_p$ at constant $P$ |
| Enthalpy vs. Internal Energy | $\Delta H = \Delta E + \Delta n_{\text{gas}}RT$ | $R = 8.3145\times 10^{-3}\text{ kJ/(mol}\cdot\text{K)}$ |
| Coffee-cup calorimetry | $q_{\text{rxn}} = -(m_{\text{soln}}c_{\text{soln}} + C_{\text{cal}})\Delta T = \Delta H$ | $c_{\text{water}} = 4.184\text{ J/(g}\cdot\text{K)}$, $T$ in $\text{K}$ or ${}^\circ\text{C}$ |
| Bomb calorimetry | $q_v = -C_{\text{cal}}\Delta T = \Delta E$ | $C_{\text{cal}}$ in $\text{kJ/K}$ or $\text{J/K}$ |
| Standard reaction enthalpy | $\Delta H_{\text{rxn}}^\circ = \sum n\Delta H_f^\circ(\text{prod}) - \sum m\Delta H_f^\circ(\text{react})$ | $\Delta H_f^\circ(\text{element}) = 0$ in reference state |
| Bond-energy estimate | $\Delta H_{\text{rxn}} \approx \sum D(\text{broken}) - \sum D(\text{formed})$ | $D > 0$ in $\text{kJ/mol}$ (gas phase) |
| Second Law | $\Delta S_{\text{univ}} = \Delta S_{\text{sys}} + \Delta S_{\text{surr}} \ge 0$ | $\Delta S$ in $\text{J/(mol}\cdot\text{K)}$ or $\text{kJ/(mol}\cdot\text{K)}$ |
| Standard reaction entropy | $\Delta S_{\text{rxn}}^\circ = \sum nS^\circ(\text{prod}) - \sum mS^\circ(\text{react})$ | $S^\circ(0\text{ K}) = 0$ (Third Law); $S^\circ(298\text{ K}) > 0$ |
| Gibbs free energy | $\Delta G = \Delta H - T\Delta S$ | Convert $\Delta S$ to $\text{kJ/(mol}\cdot\text{K)}$; $T$ in $\text{K}$ |
| Crossover temperature | $T_{\text{eq}} = \Delta H / \Delta S$ | Valid when $\Delta H$ and $\Delta S$ have same sign |
| Non-standard $\Delta G$ & $K$ | $\Delta G = \Delta G^\circ + RT\ln Q$; $\Delta G^\circ = -RT\ln K$ | Convert $\Delta G^\circ$ to $\text{J/mol}$ with $R = 8.3145\text{ J/(mol}\cdot\text{K)}$ |

---

## Appendix B. Board traps

1. **Work sign flip between Chemistry and ME Thermodynamics:** Chemistry writes $\Delta E = q + w$ with $w = -P_{\text{ext}}\Delta V$ (expansion negative), whereas ME Thermodynamics writes $\Delta U = Q - W$ with $W = +P_{\text{ext}}\Delta V$ (expansion positive).
2. **$\text{L}\cdot\text{atm}$ conversion factor:** Multiplying $P\Delta V$ in $\text{L}\cdot\text{atm}$ directly into joules without multiplying by $101.325$ underestimates work by two orders of magnitude.
3. **Including liquids or solids in $\Delta n_{\text{gas}}$:** Only $(g)$ species enter $\Delta n_{\text{gas}}$ in $\Delta H = \Delta E + \Delta n_{\text{gas}}RT$. Liquid water $\text{H}_2\text{O}(l)$ in combustion does not count.
4. **Assuming bomb calorimetry gives $\Delta H$:** A rigid bomb measures $q_v = \Delta E$, not $\Delta H$. You must add $\Delta n_{\text{gas}}RT$ unless $\Delta n_{\text{gas}} = 0$.
5. **Forgetting the minus sign in calorimetry:** $q_{\text{rxn}} = -(q_{\text{soln}} + q_{\text{cal}})$. A rising thermometer ($\Delta T > 0$) means an exothermic reaction ($\Delta H < 0$ or $\Delta E < 0$).
6. **$\text{H}_2\text{O}(l)$ vs. $\text{H}_2\text{O}(g)$ in combustion tables:** Liquid water ($\Delta H_f^\circ = -285.8\text{ kJ/mol}$, HHV basis) has a lower enthalpy than water vapor ($\Delta H_f^\circ = -241.8\text{ kJ/mol}$, LHV basis) by $44.0\text{ kJ/mol}$ per mole of water formed.
7. **Reversing the subtraction order in bond energies:** Bond-energy estimation uses $\sum D(\text{broken}) - \sum D(\text{formed})$ (reactants minus products), opposite to $\Delta H_f^\circ$ (products minus reactants).
8. **Assuming $S^\circ = 0$ for elements at $298\text{ K}$:** Only $\Delta H_f^\circ$ and $\Delta G_f^\circ$ are zero for elements in their reference states; $S^\circ$ is zero only at $0\text{ K}$ for a perfect crystal (Third Law).
9. **Mixing $\text{kJ}$ and $\text{J}$ in $\Delta G = \Delta H - T\Delta S$:** $\Delta H$ is normally given in $\text{kJ/mol}$ while $\Delta S$ is given in $\text{J/(mol}\cdot\text{K)}$. Always divide $\Delta S$ by $1{,}000$.
10. **Mixing $\text{kJ}$ and $\text{J}$ in $\Delta G^\circ = -RT\ln K$:** $\Delta G^\circ$ must be in $\text{J/mol}$ when $R = 8.3145\text{ J/(mol}\cdot\text{K)}$.
11. **Using Celsius instead of Kelvin:** Absolute $T(\text{K}) = {}^\circ\text{C} + 273.15$ is mandatory in $RT$ terms and in $\Delta G = \Delta H - T\Delta S$. (Only temperature differences $\Delta T$ have equal magnitude in ${}^\circ\text{C}$ and $\text{K}$.)
12. **Confusing spontaneous ($\Delta G < 0$) with fast:** Thermodynamics ($\Delta G$) governs reaction *direction and equilibrium*; chemical kinetics ($E_a$, temperature, catalysts) governs reaction *rate*.

---

## Appendix C. Source index

### 1. Capote & Mandawe, *Complete Engineering Mathematics and Sciences*, Ch. 17: Chemistry

| Book page | Topic in source | Section in this pack |
|---|---|---|
| p. 478 | Exothermic changes (energy release to surroundings) and Endothermic changes (energy absorbed by substance) | Section 2.1, Section 6 (Self-check 3) |

### 2. Chemistry for Engineers Curriculum Spine (*MESL Roadmap*, Section 10.2)

| Roadmap lines / page | Topic in curriculum spine | Section in this pack |
|---|---|---|
| Section 10.2, p. 548 | First Law in Chemistry: system vs. surroundings, $\Delta E = q + w$, $P$-$V$ work, $\Delta H$, exothermic vs. endothermic | Sections 1 and 2, Worked Examples 1–2 |
| Section 10.2, p. 549 | Calorimetry & Hess's Law: specific heat capacity, coffee-cup and bomb calorimetry, Hess's Law, $\Delta H_f^\circ$, $\Delta H_c^\circ$, bond energies | Sections 3 and 4, Worked Examples 3–6 |
| Section 10.2, p. 550 | Chemical Thermodynamics: entropy ($\Delta S$), Second and Third Laws, $\Delta G = \Delta H - T\Delta S$, spontaneity, $\Delta G^\circ$ and $K$ | Section 5, Worked Examples 7–8 |

[^work-sign]: Modern IUPAC chemistry defines the First Law as $\Delta E = q + w$, where work done *on* the system is positive ($w = -P_{\text{ext}}\Delta V$). Mechanical engineering thermodynamics textbooks (such as Cengel & Boles) define the First Law as $\Delta U = Q - W$, where work done *by* the system is positive ($W = +P_{\text{ext}}\Delta V$). Both expressions represent identical energy conservation because $w_{\text{chem}} = -W_{\text{ME}}$.
