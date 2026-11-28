---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: Chemistry for Engineers
semester: 1st Year - 1st Semester
topic: "Chemistry"
subtopic:
  - "Reactions & stoichiometry"
  - "Solutions, acids & bases"
board-subject: MESL
status: unread
sources:
  - "Capote & Mandawe, Engineering Mathematics & Sciences, Ch. 17 Chemistry (book p. 480: anode and cathode; p. 496: activity series)"
  - "Chemistry for Engineers Curriculum Spine (Roadmap Section 10.3)"
tags:
  - Chemistry
  - Electrochemistry
  - Galvanic-cells
  - Faraday-laws
  - Corrosion
---

# Electrochemistry and Corrosion

> [!abstract] Overview
> - **Section 1 (Oxidation Numbers and Balancing Redox Equations):** Defines oxidation, reduction, oxidizing agents, and reducing agents; establishes oxidation-number assignment rules; and demonstrates the half-reaction balancing method in both acidic and basic media (Worked Examples 1–2).
> - **Section 2 (Galvanic Cells and Standard Electrode Potentials):** Establishes the universal anode/cathode half-reaction rule alongside the sign reversal between galvanic and electrolytic cells, traces salt-bridge ion migration and shorthand cell notation, and computes $E^\circ_{\text{cell}}$ from standard reduction potentials (Worked Example 3).
> - **Section 3 (The Nernst Equation, Concentration Cells, and Free Energy):** Connects electrical potential to Gibbs free energy ($\Delta G^\circ = -nFE^\circ_{\text{cell}}$) and equilibrium ($K$), develops the Nernst equation at general and $25\ ^\circ\text{C}$ conditions, and analyzes concentration cells (Worked Examples 4–5).
> - **Section 4 (Electrolytic Cells, Faraday's Laws, Batteries, and Fuel Cells):** Contrasts galvanic and electrolytic cells, applies Faraday's First and Second Laws to electroplating and water electrolysis, and compares primary batteries, rechargeable batteries, and hydrogen fuel cells (Worked Examples 6–7).
> - **Section 5 (Corrosion Chemistry and Cathodic Protection):** Explains electrochemical rusting of iron, differential aeration, the galvanic series, Pourbaix diagram regions (immunity, corrosion, passivation), and sacrificial-anode versus impressed-current cathodic protection (Worked Example 8).
> - **Section 6, Solving Guide, and Appendices:** Provides seven folded self-checks, a 3-minute board solving guide, formula sheet (Appendix A), twelve board traps (Appendix B), and source mapping (Appendix C).

**Sources.** `Capote & Mandawe, Complete Engineering Mathematics & Sciences, Ch. 17: Chemistry` (book p. 480: anode and cathode definitions; p. 496: activity series of elements and halogens), `MESL Roadmap, Section 10.3, pp. 552–558` (curriculum spine for redox balancing, galvanic and electrolytic cells, Faraday's laws, batteries, fuel cells, and corrosion chemistry), and standard IUPAC/CODATA electrochemical conventions.

**How to read this pack.** Sections 1 and 2 build the electron-accounting rules and electrode conventions that govern every cell diagram. Sections 3 and 4 contain the core board calculations (Nernst potentials, $\Delta G^\circ$, $K$, and Faraday electrolysis). Section 5 applies those exact galvanic principles to metallic corrosion and cathodic protection. Work through all eight Python-verified examples at the point where each method is introduced, then drill the **Board-Exam Solving Guide (Under 3 Minutes)** and Appendix A.

**Assumed background.** Stoichiometric balancing and solution molarity sit in [[M1C.2 Chemical Equations, Stoichiometry, Gases, and Solutions]]; Gibbs free energy ($\Delta G$) spontaneity criteria sit in [[M1C.3 Energy, Thermochemistry, and Chemical Thermodynamics]]; and equilibrium constants ($K$, $Q$) and aqueous $p\text{H}$ sit in [[M1C.4 Chemical Kinetics, Equilibrium, and Acid-Base Chemistry]].

---

## 1. Oxidation Numbers and Balancing Redox Equations

**Electrochemistry** studies the interconversion of chemical energy and electrical energy through **oxidation-reduction (redox)** reactions, in which electrons transfer from one chemical species to another *(MESL Roadmap, Section 10.3, p. 554)*. Every battery, fuel cell, electroplating bath, and metallic corrosion pit operates by separating that electron transfer across two physical locations so the electrons travel through an external metal conductor while ions carry charge through an electrolyte.

> [!info] Oxidation, reduction, and redox agents
> **Oxidation** is the loss of electrons by a species, which causes its oxidation number to increase. **Reduction** is the gain of electrons by a species, which causes its oxidation number to decrease.
>
> - **Reducing agent (reductant):** The species that donates electrons and is itself **oxidized**.
> - **Oxidizing agent (oxidant):** The species that accepts electrons and is itself **reduced**.
>
> Mnemonic: **OIL RIG** (*Oxidation Is Loss, Reduction Is Gain*) or **LEO GER** (*Lose Electrons Oxidation, Gain Electrons Reduction*).
>
> *(MESL Roadmap, Section 10.3, p. 554)*

> [!tip] Quick fact
> **Inseparable Pair:** Oxidation and reduction always occur together in the same reaction. In any redox reaction, the oxidizing agent is reduced (gains electrons) and the reducing agent is oxidized (loses electrons); claiming that "oxidation of the oxidizing agent occurs" is false.

![[chem-5-01-redox-electron-transfer.png|520]]
*Top: electron transfer between reducing agent ($\text{Zn}$) and oxidizing agent ($\text{Cu}^{2+}$) mapped onto the oxidation-number axis. Bottom: five-step half-reaction balancing sequence with the Step 6 adjustment for basic media.*

### 1.1 Assigning oxidation numbers

An **oxidation number** (or oxidation state) is a bookkeeping charge assigned to an atom assuming every covalent bond belongs completely to the more electronegative atom. Apply the following hierarchy in order from rule 1 down; higher-priority rules override lower ones:

| Priority | Species / Context | Assigned Oxidation Number | Example |
|---|---|---|---|
| **1** | Free (uncombined) element | $0$ | $\text{Fe}(s)$, $\text{O}_2(g)$, $\text{Cl}_2(g)$, $\text{S}_8(s) \to 0$ |
| **2** | Monoatomic ion | Equal to ionic charge | $\text{Na}^+ = +1$, $\text{Fe}^{2+} = +2$, $\text{Fe}^{3+} = +3$, $\text{Cl}^- = -1$ |
| **3** | Sum rule (neutral / polyatomic ion) | Sum $= 0$ (neutral) or ion charge | $\text{MnO}_4^-$: $\text{Mn} + 4(\text{O}) = -1$ |
| **4** | Alkali metals (Group 1A) and alkaline earths (Group 2A) in compounds | $+1$ (Group 1A); $+2$ (Group 2A) | $\text{K}$ in $\text{KMnO}_4 = +1$; $\text{Mg}$ in $\text{MgCl}_2 = +2$ |
| **5** | Fluorine ($\text{F}$) in all compounds | $-1$ | $\text{F}$ in $\text{OF}_2 = -1$ (forces $\text{O} = +2$) |
| **6** | Hydrogen ($\text{H}$) in compounds | $+1$ with nonmetals; $-1$ in metal hydrides | $\text{HCl}$ ($\text{H} = +1$); $\text{NaH}$ ($\text{H} = -1$) |
| **7** | Oxygen ($\text{O}$) in compounds | $-2$ (except $-1$ in peroxides $\text{O}_2^{2-}$, $-1/2$ in superoxides $\text{O}_2^-$) | $\text{H}_2\text{O}$ ($\text{O} = -2$); $\text{H}_2\text{O}_2$ ($\text{O} = -1$) |
| **8** | Halogens ($\text{Cl}, \text{Br}, \text{I}$) in binary compounds without $\text{O}$ or $\text{F}$ | $-1$ | $\text{CrCl}_3$ ($\text{Cl} = -1$, so $\text{Cr} = +3$) |

For example, in permanganate ion $\text{MnO}_4^-$, rule 7 assigns $\text{O} = -2$, so rule 3 gives $x + 4(-2) = -1 \implies x = +7$ for $\text{Mn}$. In dichromate $\text{Cr}_2\text{O}_7^{2-}$, $2x + 7(-2) = -2 \implies x = +6$ per $\text{Cr}$ atom.

### 1.2 Balancing redox equations by the half-reaction method

Simple inspection fails on ionic redox reactions in aqueous acid or base because water ($\text{H}_2\text{O}$), $\text{H}^+$, or $\text{OH}^-$ ions participate directly in balancing oxygen, hydrogen, and total electric charge. The **half-reaction (ion-electron) method** guarantees both mass balance and charge balance *(MESL Roadmap, Section 10.3, p. 554)*:

1. **Split** the net ionic equation into two separate half-reactions: one for oxidation and one for reduction.
2. **Balance all atoms other than $\text{O}$ and $\text{H}$** in each half-reaction.
3. **Balance oxygen ($\text{O}$)** by adding one $\text{H}_2\text{O}$ molecule for each missing oxygen atom to the oxygen-deficient side.
4. **Balance hydrogen ($\text{H}$)** by adding one $\text{H}^+$ ion for each missing hydrogen atom to the hydrogen-deficient side.
5. **Balance electric charge** by adding electrons ($e^-$) to the more positive side of each half-reaction.
6. **Equalize electrons** by multiplying each half-reaction by integers so that electrons lost equal electrons gained, then **sum** the half-reactions and cancel common species.
7. **If the reaction occurs in basic medium**, add one $\text{OH}^-$ ion to **both sides** for every $\text{H}^+$ present, combine $\text{H}^+ + \text{OH}^- \to \text{H}_2\text{O}$, and cancel excess $\text{H}_2\text{O}$ molecules across the arrow.

> [!example] Worked Example 1. Balancing a Redox Equation in Acidic Medium
> *(Board-format redox balancing example aligned to MESL Roadmap, Section 10.3, p. 554)*
>
> Balance the redox reaction between permanganate ion and iron(II) ion in acidic aqueous solution:
> $$\text{MnO}_4^-(aq) + \text{Fe}^{2+}(aq) \longrightarrow \text{Mn}^{2+}(aq) + \text{Fe}^{3+}(aq)$$
>
> **Basis:** Aqueous acidic medium ($\text{H}^+$ and $\text{H}_2\text{O}$ available); verify both atom counts and net ionic charge.
>
> **Step 1. Split into oxidation and reduction half-reactions.**
> $\text{Fe}$ goes from $+2$ to $+3$ (oxidation); $\text{Mn}$ goes from $+7$ in $\text{MnO}_4^-$ to $+2$ (reduction):
> $$\text{Oxidation: } \text{Fe}^{2+}(aq) \longrightarrow \text{Fe}^{3+}(aq)$$
> $$\text{Reduction: } \text{MnO}_4^-(aq) \longrightarrow \text{Mn}^{2+}(aq)$$
>
> **Step 2. Balance main atoms, $\text{O}$ with $\text{H}_2\text{O}$, and $\text{H}$ with $\text{H}^+$.**
> Iron is balanced ($1\ \text{Fe}$ each side) with no $\text{O}$ or $\text{H}$. Manganese is balanced ($1\ \text{Mn}$ each side); add $4\text{H}_2\text{O}$ to the right for $\text{O}$, then $8\text{H}^+$ to the left for $\text{H}$:
> $$\text{MnO}_4^-(aq) + 8\text{H}^+(aq) \longrightarrow \text{Mn}^{2+}(aq) + 4\text{H}_2\text{O}(l)$$
>
> **Step 3. Balance charge with electrons ($e^-$).**
> In the oxidation half, left charge $= +2$, right charge $= +3$, so add $1e^-$ on the right:
> $$\text{Fe}^{2+}(aq) \longrightarrow \text{Fe}^{3+}(aq) + e^-$$
> In the reduction half, left charge $= -1 + 8(+1) = +7$, right charge $= +2$, so add $5e^-$ on the left:
> $$\text{MnO}_4^-(aq) + 8\text{H}^+(aq) + 5e^- \longrightarrow \text{Mn}^{2+}(aq) + 4\text{H}_2\text{O}(l)$$
>
> **Step 4. Equalize electrons and sum.**
> Multiply the oxidation half by $5$ so both half-reactions transfer $5e^-$, then add:
> $$5\text{Fe}^{2+}(aq) \longrightarrow 5\text{Fe}^{3+}(aq) + 5e^-$$
> $$\text{MnO}_4^-(aq) + 8\text{H}^+(aq) + 5e^- \longrightarrow \text{Mn}^{2+}(aq) + 4\text{H}_2\text{O}(l)$$
> $$\text{MnO}_4^-(aq) + 5\text{Fe}^{2+}(aq) + 8\text{H}^+(aq) \longrightarrow \text{Mn}^{2+}(aq) + 5\text{Fe}^{3+}(aq) + 4\text{H}_2\text{O}(l)$$
>
> **Step 5. Verify atom and charge balance.**
> Atoms: $1\ \text{Mn},\ 4\ \text{O},\ 5\ \text{Fe},\ 8\ \text{H}$ on each side. Charge: $(-1) + 5(+2) + 8(+1) = +17$ on left; $(+2) + 5(+3) = +17$ on right.
>
> > [!success] Answer
> > $\text{MnO}_4^-(aq) + 5\text{Fe}^{2+}(aq) + 8\text{H}^+(aq) \longrightarrow \text{Mn}^{2+}(aq) + 5\text{Fe}^{3+}(aq) + 4\text{H}_2\text{O}(l)$

> [!example] Worked Example 2. Balancing a Redox Equation in Basic Medium
> *(Board-format redox balancing example aligned to MESL Roadmap, Section 10.3, p. 554)*
>
> Balance the reaction between solid chromium(III) hydroxide and hypochlorite ion in basic aqueous solution:
> $$\text{Cr(OH)}_3(s) + \text{ClO}^-(aq) \longrightarrow \text{CrO}_4^{2-}(aq) + \text{Cl}^-(aq)$$
>
> **Basis:** Balance using the acidic intermediate first, then convert $\text{H}^+$ to $\text{OH}^-$ in Step 5.
>
> **Step 1. Split and identify oxidation-number changes.**
> $\text{Cr}$ rises from $+3$ in $\text{Cr(OH)}_3$ to $+6$ in $\text{CrO}_4^{2-}$ (oxidation); $\text{Cl}$ drops from $+1$ in $\text{ClO}^-$ to $-1$ in $\text{Cl}^-$ (reduction).
>
> **Step 2. Balance the oxidation half-reaction ($\text{Cr}$).**
> $\text{Cr}$ is balanced ($1$ each). Left has $3\ \text{O}$ and $3\ \text{H}$; right has $4\ \text{O}$ and $0\ \text{H}$. Add $1\text{H}_2\text{O}$ to the left (now $4\ \text{O},\ 5\ \text{H}$), then $5\text{H}^+$ to the right, then $3e^-$ to the right (charge $0$ left vs. $-2 + 5 - 3 = 0$ right):
> $$\text{Cr(OH)}_3(s) + \text{H}_2\text{O}(l) \longrightarrow \text{CrO}_4^{2-}(aq) + 5\text{H}^+(aq) + 3e^-$$
>
> **Step 3. Balance the reduction half-reaction ($\text{Cl}$).**
> $\text{Cl}$ is balanced ($1$ each). Add $1\text{H}_2\text{O}$ to the right for $\text{O}$, $2\text{H}^+$ to the left for $\text{H}$, and $2e^-$ to the left (charge $-1 + 2 - 2 = -1$ left vs. $-1$ right):
> $$\text{ClO}^-(aq) + 2\text{H}^+(aq) + 2e^- \longrightarrow \text{Cl}^-(aq) + \text{H}_2\text{O}(l)$$
>
> **Step 4. Equalize electrons ($\text{LCM}(3, 2) = 6$) and sum.**
> Multiply the $\text{Cr}$ half by $2$ and the $\text{Cl}$ half by $3$:
> $$2\text{Cr(OH)}_3(s) + 2\text{H}_2\text{O}(l) \longrightarrow 2\text{CrO}_4^{2-}(aq) + 10\text{H}^+(aq) + 6e^-$$
> $$3\text{ClO}^-(aq) + 6\text{H}^+(aq) + 6e^- \longrightarrow 3\text{Cl}^-(aq) + 3\text{H}_2\text{O}(l)$$
> Summing and canceling $6e^-$, $6\text{H}^+$, and $2\text{H}_2\text{O}$ gives the acidic-form equation:
> $$2\text{Cr(OH)}_3(s) + 3\text{ClO}^-(aq) \longrightarrow 2\text{CrO}_4^{2-}(aq) + 3\text{Cl}^-(aq) + 4\text{H}^+(aq) + \text{H}_2\text{O}(l)$$
>
> **Step 5. Convert to basic medium by adding $4\text{OH}^-$ to both sides.**
> On the right, $4\text{H}^+ + 4\text{OH}^- \to 4\text{H}_2\text{O}$, which combines with $1\text{H}_2\text{O}$ to yield $5\text{H}_2\text{O}$:
> $$2\text{Cr(OH)}_3(s) + 3\text{ClO}^-(aq) + 4\text{OH}^-(aq) \longrightarrow 2\text{CrO}_4^{2-}(aq) + 3\text{Cl}^-(aq) + 5\text{H}_2\text{O}(l)$$
>
> **Step 6. Verify atom and charge balance.**
> Left: $2\ \text{Cr}$, $13\ \text{O}$ ($6+3+4$), $10\ \text{H}$ ($6+4$), $3\ \text{Cl}$, charge $= 3(-1) + 4(-1) = -7$. Right: $2\ \text{Cr}$, $13\ \text{O}$ ($8+5$), $10\ \text{H}$, $3\ \text{Cl}$, charge $= 2(-2) + 3(-1) = -7$.
>
> > [!success] Answer
> > $2\text{Cr(OH)}_3(s) + 3\text{ClO}^-(aq) + 4\text{OH}^-(aq) \longrightarrow 2\text{CrO}_4^{2-}(aq) + 3\text{Cl}^-(aq) + 5\text{H}_2\text{O}(l)$

---

## 2. Galvanic (Voltaic) Cells and Standard Electrode Potentials

If a zinc strip is dropped directly into copper(II) sulfate solution, $\text{Zn}$ transfers electrons directly to $\text{Cu}^{2+}$ at the metal surface and releases heat instead of useful electrical work. A **galvanic (voltaic) cell** physically separates the two half-reactions into two **half-cells** connected by an external wire and an internal ionic bridge, forcing the electrons to pass through an external load *(MESL Roadmap, Section 10.3, p. 555)*.

> [!info] Galvanic (voltaic) cell and electrodes
> A **galvanic (voltaic) cell** is an electrochemical cell that converts chemical free energy from a spontaneous redox reaction ($\Delta G < 0$, $E_{\text{cell}} > 0$) into electrical work.
>
> - **Anode:** The electrode where **oxidation** takes place. In a galvanic cell, oxidation leaves excess electrons on this electrode, so the anode is the **negative $(-)$ terminal**.
> - **Cathode:** The electrode where **reduction** takes place. In a galvanic cell, cations draw electrons from this electrode, so the cathode is the **positive $(+)$ terminal**.
> - **Salt bridge:** A U-tube containing an inert strong electrolyte (such as $\text{KNO}_3$ or $\text{KCl}$) that maintains electrical neutrality in both half-cells without letting the two solutions mix freely.
>
> *(MESL Roadmap, Section 10.3, p. 555)*

> [!warning] Convention conflict: Anode and cathode sign (Capote p. 480 vs. Galvanic Cells)
> The universal IUPAC rule holds for **every** electrochemical cell: **oxidation always occurs at the anode, and reduction always occurs at the cathode** (*An Ox, Red Cat*). However, the **algebraic polarity ($+$ or $-$)** reverses between cell types:
>
> | Cell Type | Thermodynamic Mode | Anode Reaction & Sign | Cathode Reaction & Sign |
> |---|---|---|---|
> | **Galvanic (Voltaic)** | Spontaneous ($\Delta G < 0$) | Oxidation, **Negative $(-)$** | Reduction, **Positive $(+)$** |
> | **Electrolytic** | Driven by DC source ($\Delta G > 0$) | Oxidation, **Positive $(+)$** | Reduction, **Negative $(-)$** |
>
> Capote and Mandawe (book p. 480) define the anode as the "positive electrode" and the cathode as the "negative electrode," which is true **only for electrolytic cells** and **false for galvanic cells**.[^capote-sign]

> [!question] Theory check
> A student reads Capote p. 480 ("anode is positive, cathode is negative") and labels the copper electrode in a $\text{Zn}-\text{Cu}$ Daniell battery as the anode because copper is the positive terminal. Why is this wrong?
>
> Because **anode** and **cathode** are defined by the **half-reaction** (oxidation vs. reduction), never by terminal sign. In a spontaneous $\text{Zn}-\text{Cu}$ galvanic cell, $\text{Zn}$ oxidizes ($\text{Zn} \to \text{Zn}^{2+} + 2e^-$) and is the **anode $(-)$**, while $\text{Cu}^{2+}$ reduces ($\text{Cu}^{2+} + 2e^- \to \text{Cu}$) at the **cathode $(+)$**. Only when an external DC supply forces a non-spontaneous reaction (electrolysis) does the anode become $(+)$ and the cathode become $(-)$.

### 2.1 Salt bridge ion migration and shorthand cell notation

As the Daniell cell operates, $\text{Zn}$ dissolves into $\text{Zn}^{2+}$ at the anode while $\text{Cu}^{2+}$ plates out onto the cathode. Without an internal ion path, the anode beaker would build up positive charge and the cathode beaker would build up negative $\text{SO}_4^{2-}$ charge, which would stop electron flow within microseconds. Through the **salt bridge**:

- **Anions** (such as $\text{NO}_3^-$) migrate toward the **anode** compartment to balance newly formed $\text{Zn}^{2+}$ ions.
- **Cations** (such as $\text{K}^+$) migrate toward the **cathode** compartment to replace consumed $\text{Cu}^{2+}$ ions.
- **Electrons** always flow through the **external wire** from **anode to cathode** (never through the solution or salt bridge).

**Shorthand cell notation (line notation)** writes the **anode on the left** and the **cathode on the right**, using a single vertical bar ($|$) for a phase boundary and a double vertical bar ($\|$) for the salt bridge:

$$\text{Zn}(s) \mid \text{Zn}^{2+}(aq, 1.0\text{ M}) \parallel \text{Cu}^{2+}(aq, 1.0\text{ M}) \mid \text{Cu}(s)$$

When a half-cell contains only dissolved or gaseous species with no reactive solid metal (such as $\text{Fe}^{2+}/\text{Fe}^{3+}$ or $\text{H}^+/\text{H}_2$), an inert platinum electrode is written at the outer end: $\text{Pt}(s) \mid \text{H}_2(g, 1\text{ atm}) \mid \text{H}^+(aq, 1.0\text{ M})$.

![[chem-5-02-galvanic-cell.png|540]]
*Left: Daniell galvanic cell showing electron flow from the $\text{Zn}(-)$ anode to the $\text{Cu}(+)$ cathode and ion migration through the $\text{KNO}_3$ salt bridge. Right: standard reduction potential ladder aligned with the metal activity series.*

### 2.2 Standard electrode potentials ($E^\circ$) and cell EMF

Voltage is a potential difference between two electrodes; an isolated half-cell potential cannot be measured alone. Electrochemistry assigns $E^\circ = 0.000\text{ V}$ at all temperatures to the **Standard Hydrogen Electrode (SHE)**:

$$2\text{H}^+(aq, 1\text{ M}) + 2e^- \longrightarrow \text{H}_2(g, 1\text{ bar}) \qquad E^\circ_{\text{SHE}} = 0.00\text{ V}$$

Every tabulated **standard reduction potential ($E^\circ$)** is measured at $25\ ^\circ\text{C}$ ($298.15\text{ K}$), $1\text{ M}$ solute concentration (unit activity), and $1\text{ bar}$ (commonly approximated as $1\text{ atm}$ on board exams) gas pressure, written as a **reduction** half-reaction.

> [!tip] Quick fact
> **Intensive Property:** Standard reduction potential $E^\circ$ is an **intensive property** (voltage is energy per unit charge, $\text{J/C}$). When you multiply a half-reaction by $2$ or $3$ to equalize electrons, **never multiply $E^\circ$ by that stoichiometric factor**. Reversing a half-reaction from reduction to oxidation reverses only the sign of $E^\circ$.

Using tabulated standard **reduction** potentials for both electrodes, the standard cell potential is:

$$E^\circ_{\text{cell}} = E^\circ_{\text{cathode}} - E^\circ_{\text{anode}}$$

Equivalently, if you reverse the anode reaction to write an oxidation potential ($E^\circ_{\text{ox}} = -E^\circ_{\text{red}}$), then $E^\circ_{\text{cell}} = E^\circ_{\text{red, cathode}} + E^\circ_{\text{ox, anode}}$. Both expressions give the identical value, provided you use reduction potentials consistently in $E^\circ_{\text{cathode}} - E^\circ_{\text{anode}}$ and never flip signs twice.

| Half-Reaction (Written as Reduction) | $E^\circ$ ($\text{V}$ vs. SHE, $25\ ^\circ\text{C}$) | Activity Series Behavior |
|---|---|---|
| $\text{Li}^+(aq) + e^- \to \text{Li}(s)$ | $-3.04$ | Strongest reducing agent (top of series) |
| $\text{K}^+(aq) + e^- \to \text{K}(s)$ | $-2.93$ | Reacts vigorously with cold water |
| $\text{Mg}^{2+}(aq) + 2e^- \to \text{Mg}(s)$ | $-2.37$ | Common sacrificial anode |
| $\text{Al}^{3+}(aq) + 3e^- \to \text{Al}(s)$ | $-1.66$ | Strong reductant; forms passivating $\text{Al}_2\text{O}_3$ |
| $\text{Zn}^{2+}(aq) + 2e^- \to \text{Zn}(s)$ | $-0.76$ | Galvanizing & sacrificial anode for steel |
| $\text{Fe}^{2+}(aq) + 2e^- \to \text{Fe}(s)$ | $-0.44$ | Structural steel (base metal for rusting) |
| $\text{Ni}^{2+}(aq) + 2e^- \to \text{Ni}(s)$ | $-0.25$ | Displaces $\text{H}_2$ from acid slowly |
| $2\text{H}^+(aq) + 2e^- \to \text{H}_2(g)$ | $\mathbf{0.00}$ | **SHE reference** |
| $\text{Cu}^{2+}(aq) + 2e^- \to \text{Cu}(s)$ | $+0.34$ | Does not displace $\text{H}_2$ from non-oxidizing acids |
| $\text{O}_2(g) + 2\text{H}_2\text{O}(l) + 4e^- \to 4\text{OH}^-(aq)$ | $+0.40$ | Neutral/alkaline corrosion cathode |
| $\text{Ag}^+(aq) + e^- \to \text{Ag}(s)$ | $+0.80$ | Noble metal; easy to plate |
| $\text{O}_2(g) + 4\text{H}^+(aq) + 4e^- \to 2\text{H}_2\text{O}(l)$ | $+1.23$ | Acidic corrosion / fuel-cell cathode |
| $\text{Cl}_2(g) + 2e^- \to 2\text{Cl}^-(aq)$ | $+1.36$ | Strong oxidizing halogen |
| $\text{MnO}_4^-(aq) + 8\text{H}^+(aq) + 5e^- \to \text{Mn}^{2+}(aq) + 4\text{H}_2\text{O}(l)$ | $+1.51$ | Strong oxidizing agent in acid |
| $\text{F}_2(g) + 2e^- \to 2\text{F}^-(aq)$ | $+2.87$ | Strongest oxidizing agent |

> [!note] Connecting standard potentials to Capote's Activity Series (p. 496)
> Capote and Mandawe (p. 496) rank metals from $\text{Li}$ down to $\text{Au}$ ($\text{Li} > \text{K} > \text{Ba} > \text{Ca} > \text{Na} > \text{Mg} > \text{Al} > \text{Zn} > \text{Ni} > \text{Sn} > \text{Pb} > \text{H} > \text{Cu} > \text{Hg} > \text{Ag} > \text{Au}$) and halogens as $\text{F}_2 > \text{Cl}_2 > \text{Br}_2 > \text{I}_2$. That ranking is the exact inverse of the standard reduction potential ladder: a metal with a **more negative** $E^\circ$ sits higher in the activity series and spontaneously reduces ions of any metal below it (so $\text{Fe}$ reduces $\text{Cu}^{2+}$, whereas $\text{Cu}$ cannot reduce $\text{Fe}^{2+}$).[^capote-fe]

Under standard conditions, a galvanic reaction is **spontaneous** in the written direction if and only if $E^\circ_{\text{cell}} > 0$. To assemble a spontaneous galvanic cell from any two half-cells, choose the couple with the **more positive $E^\circ$** as the **cathode** and the couple with the **more negative $E^\circ$** as the **anode**.

> [!example] Worked Example 3. Standard Cell Potential ($E^\circ_{\text{cell}}$) and $\Delta G^\circ$ ($\text{Al}/\text{Cu}$ Cell)
> *(Board-format galvanic cell example aligned to MESL Roadmap, Section 10.3, p. 555)*
>
> A galvanic cell operates at $25\ ^\circ\text{C}$ under standard conditions ($1.0\text{ M}$ solutions) using $\text{Al}/\text{Al}^{3+}$ ($E^\circ = -1.66\text{ V}$) and $\text{Cu}/\text{Cu}^{2+}$ ($E^\circ = +0.34\text{ V}$) half-cells. Determine (a) the anode, cathode, and balanced overall cell reaction, (b) the shorthand cell notation, (c) $E^\circ_{\text{cell}}$, and (d) $\Delta G^\circ$ in $\text{kJ/mol}$.
>
> **Basis:** Standard conditions ($298.15\text{ K}$, $1.0\text{ M}$); $F = 96,485\text{ C/mol }e^-$; spontaneous operation requires $E^\circ_{\text{cell}} > 0$.
>
> **Step 1. Identify cathode and anode.**
> Compare reduction potentials: $+0.34\text{ V} > -1.66\text{ V}$, so $\text{Cu}^{2+}/\text{Cu}$ is the **cathode $(+)$** and $\text{Al}/\text{Al}^{3+}$ is the **anode $(-)$**.
>
> **Step 2. Balance the overall cell reaction and count $n$.**
> $$\text{Anode (oxidation): } 2\text{Al}(s) \longrightarrow 2\text{Al}^{3+}(aq) + 6e^-$$
> $$\text{Cathode (reduction): } 3\text{Cu}^{2+}(aq) + 6e^- \longrightarrow 3\text{Cu}(s)$$
> $$\text{Overall: } 2\text{Al}(s) + 3\text{Cu}^{2+}(aq) \longrightarrow 2\text{Al}^{3+}(aq) + 3\text{Cu}(s) \qquad (n = 6\text{ mol }e^-)$$
>
> **Step 3. Write shorthand cell notation (anode on left, cathode on right).**
> $$\text{Al}(s) \mid \text{Al}^{3+}(aq, 1.0\text{ M}) \parallel \text{Cu}^{2+}(aq, 1.0\text{ M}) \mid \text{Cu}(s)$$
>
> **Step 4. Calculate $E^\circ_{\text{cell}}$ (do not multiply $E^\circ$ by $2$ or $3$).**
> $$E^\circ_{\text{cell}} = E^\circ_{\text{cathode}} - E^\circ_{\text{anode}}$$
> $$E^\circ_{\text{cell}} = (+0.34\text{ V}) - (-1.66\text{ V}) = +2.00\text{ V}$$
>
> **Step 5. Calculate $\Delta G^\circ = -nFE^\circ_{\text{cell}}$ (introduced in Section 3).**
> $$\Delta G^\circ = -n F E^\circ_{\text{cell}}$$
> $$\Delta G^\circ = -(6\text{ mol }e^-)\left(96,485\ \frac{\text{C}}{\text{mol }e^-}\right)(2.00\text{ V}) = -1,157,820\text{ J/mol} = -1,157.8\text{ kJ/mol}$$
> (Remember $1\text{ C}\cdot\text{V} = 1\text{ J}$.)
>
> > [!success] Answer
> > (a) Anode: $\text{Al}$, Cathode: $\text{Cu}$, $2\text{Al}(s) + 3\text{Cu}^{2+}(aq) \to 2\text{Al}^{3+}(aq) + 3\text{Cu}(s)$; (b) $\text{Al}(s)\mid\text{Al}^{3+}(aq,1.0\text{ M})\parallel\text{Cu}^{2+}(aq,1.0\text{ M})\mid\text{Cu}(s)$; (c) $E^\circ_{\text{cell}} = +2.00\text{ V}$; (d) $\Delta G^\circ = -1,157.8\text{ kJ/mol}$.

---

## 3. The Nernst Equation, Concentration Cells, and Free Energy

In chemical thermodynamics, the maximum non-expansion electrical work a reversible cell at constant temperature and pressure can deliver equals $-\Delta G$. Moving $n$ moles of electrons ($nF$ coulombs of charge, where Faraday's constant $F = 96,485\text{ C/mol }e^-$) across a potential difference $E_{\text{cell}}$ yields electrical work $w_{\text{elec}} = -nFE_{\text{cell}}$, giving the exact bridge between electrochemistry and thermodynamics *(MESL Roadmap, Section 10.3, p. 555)*:

$$\Delta G = -n F E_{\text{cell}} \qquad \text{and} \qquad \Delta G^\circ = -n F E^\circ_{\text{cell}}$$

### 3.1 Linking $E^\circ_{\text{cell}}$, $\Delta G^\circ$, and the equilibrium constant $K$

Substituting $\Delta G^\circ = -RT\ln K$ (from [[M1C.3 Energy, Thermochemistry, and Chemical Thermodynamics]]) into $\Delta G^\circ = -nFE^\circ_{\text{cell}}$ gives the direct relation between standard cell voltage and the thermodynamic equilibrium constant $K$:

$$-n F E^\circ_{\text{cell}} = -R T \ln K \implies E^\circ_{\text{cell}} = \frac{R T}{n F}\ln K$$

At $T = 25\ ^\circ\text{C} = 298.15\text{ K}$, using $R = 8.3145\text{ J/(mol}\cdot\text{K)}$, $F = 96,485\text{ C/mol }e^-$, and $\ln(10) = 2.302585$:

$$\frac{RT}{F} = 0.025693\text{ V} \qquad \text{and} \qquad \frac{2.302585\,RT}{F} = 0.059160\text{ V} \approx 0.05916\text{ V}\ (\text{or } 0.0592\text{ V})$$

Thus at $25\ ^\circ\text{C}$:

$$E^\circ_{\text{cell}} = \frac{0.05916\text{ V}}{n}\log_{10} K \implies \log_{10} K = \frac{n E^\circ_{\text{cell}}}{0.05916\text{ V}}$$

| Thermodynamic State | $\Delta G$ | $E_{\text{cell}}$ | Reaction Quotient vs. $K$ | Cell Behavior |
|---|---|---|---|---|
| **Spontaneous forward** | $\Delta G < 0$ | $E_{\text{cell}} > 0$ | $Q < K$ | Galvanic cell delivers power |
| **At equilibrium (dead battery)** | $\Delta G = 0$ | $E_{\text{cell}} = 0$ | $Q = K$ | Net current $= 0$; no further work |
| **Non-spontaneous forward** | $\Delta G > 0$ | $E_{\text{cell}} < 0$ | $Q > K$ | Reverse is spontaneous; needs external DC |

### 3.2 The Nernst equation for non-standard conditions

Real industrial cells rarely run at $1.0\text{ M}$ reactant and product concentrations. Substituting $\Delta G = \Delta G^\circ + RT\ln Q$ into $\Delta G = -nFE_{\text{cell}}$ and dividing by $-nF$ produces the **Nernst equation** *(MESL Roadmap, Section 10.3, p. 555)*:

> [!info] Nernst equation
> The **Nernst equation** gives the cell potential $E_{\text{cell}}$ at any temperature $T$ and composition (expressed via the reaction quotient $Q$):
>
> Formula (general $T$): $E_{\text{cell}} = E^\circ_{\text{cell}} - \frac{RT}{nF}\ln Q$
>
> Formula (at $25\ ^\circ\text{C} = 298.15\text{ K}$): $E_{\text{cell}} = E^\circ_{\text{cell}} - \frac{0.05916\text{ V}}{n}\log_{10} Q$
>
> Units: $E_{\text{cell}}, E^\circ_{\text{cell}}$ in $\text{V}$; $R = 8.3145\text{ J/(mol}\cdot\text{K)}$; $T$ in $\text{K}$; $n$ in $\text{mol }e^-$ per reaction mole; $F = 96,485\text{ C/mol }e^-$; $Q$ dimensionless.
>
> *(MESL Roadmap, Section 10.3, p. 555)*

Like $K_c$ and $K_p$ in [[M1C.4 Chemical Kinetics, Equilibrium, and Acid-Base Chemistry]], **$Q$ includes only aqueous solute molarities ($\text{M}$) and gas partial pressures ($\text{atm}$ or $\text{bar}$)**; pure solids and pure liquid water are omitted ($a = 1$). Increasing reactant concentration lowers $Q$ and raises $E_{\text{cell}}$ above $E^\circ_{\text{cell}}$; accumulating products raises $Q$ and lowers $E_{\text{cell}}$ until $E_{\text{cell}} = 0$ at $Q = K$.

![[chem-5-03-nernst-cell-potential.png|540]]
*Left: Nernst cell potential $E_{\text{cell}}$ versus $\log_{10} Q$ at $25\ ^\circ\text{C}$ for $E^\circ = 1.10\text{ V}$ and $n = 1, 2, 3$, showing standard state ($Q=1$) and equilibrium ($E_{\text{cell}}=0$ at $Q=K$). Right: concentration-cell voltage versus $\log_{10}([\text{M}^{n+}]_{\text{cathode}}/[\text{M}^{n+}]_{\text{anode}})$.*

> [!example] Worked Example 4. Non-Standard Cell Potential and Equilibrium Constant ($K$)
> *(Board-format Nernst example aligned to MESL Roadmap, Section 10.3, p. 555)*
>
> A Daniell cell at $25\ ^\circ\text{C}$ is assembled with non-standard concentrations:
> $$\text{Zn}(s) \mid \text{Zn}^{2+}(aq, 1.50\text{ M}) \parallel \text{Cu}^{2+}(aq, 0.050\text{ M}) \mid \text{Cu}(s)$$
> Given $E^\circ(\text{Cu}^{2+}/\text{Cu}) = +0.34\text{ V}$ and $E^\circ(\text{Zn}^{2+}/\text{Zn}) = -0.76\text{ V}$, calculate (a) the operating cell potential $E_{\text{cell}}$ at $25\ ^\circ\text{C}$ and (b) the equilibrium constant $K$ at $25\ ^\circ\text{C}$.
>
> **Basis:** $T = 298.15\text{ K}$; net cell reaction $\text{Zn}(s) + \text{Cu}^{2+}(aq) \to \text{Zn}^{2+}(aq) + \text{Cu}(s)$ ($n = 2$); pure solids omitted from $Q$.
>
> **Step 1. Compute $E^\circ_{\text{cell}}$ and the reaction quotient $Q$.**
> $$E^\circ_{\text{cell}} = E^\circ_{\text{Cu}^{2+}/\text{Cu}} - E^\circ_{\text{Zn}^{2+}/\text{Zn}} = (+0.34\text{ V}) - (-0.76\text{ V}) = +1.10\text{ V}$$
> $$Q = \frac{[\text{Zn}^{2+}]}{[\text{Cu}^{2+}]} = \frac{1.50\text{ M}}{0.050\text{ M}} = 30.0$$
>
> **Step 2. Apply the $25\ ^\circ\text{C}$ Nernst equation (Part a).**
> $$E_{\text{cell}} = E^\circ_{\text{cell}} - \frac{0.05916\text{ V}}{n}\log_{10} Q$$
> $$E_{\text{cell}} = 1.10\text{ V} - \frac{0.05916\text{ V}}{2}\log_{10}(30.0) = 1.10\text{ V} - (0.02958\text{ V})(1.4771) = 1.10\text{ V} - 0.0437\text{ V} = 1.056\text{ V}$$
> (Exact $\frac{RT}{nF}\ln Q = \frac{8.3145 \times 298.15}{2 \times 96,485}\ln(30.0) = 0.04369\text{ V}$, giving $E_{\text{cell}} = 1.0563\text{ V}$.)
>
> **Step 3. Solve for $K$ at equilibrium ($E_{\text{cell}} = 0$) (Part b).**
> $$\ln K = \frac{n F E^\circ_{\text{cell}}}{RT} = \frac{(2)(96,485\text{ C/mol})(1.10\text{ V})}{(8.3145\text{ J/(mol}\cdot\text{K)})(298.15\text{ K})} = 85.628$$
> $$K = e^{85.628} = 1.54 \times 10^{37}$$
> (Using $\log_{10} K = \frac{2(1.10)}{0.05916} = 37.187$ gives $K = 10^{37.187} = 1.54 \times 10^{37}$.)
>
> > [!success] Answer
> > (a) $E_{\text{cell}} = 1.056\text{ V}$ (lower than $1.10\text{ V}$ because $Q > 1$); (b) $K = 1.54 \times 10^{37}$ (reaction goes essentially to completion).

### 3.3 Concentration cells

A **concentration cell** pairs two half-cells made of the **same electrode material and redox couple**, differing only in ion concentration *(MESL Roadmap, Section 10.3, p. 555)*. Because both electrodes have identical standard potentials, $E^\circ_{\text{cell}} = E^\circ - E^\circ = 0.00\text{ V}$. Voltage arises solely from the free-energy drive to equalize concentrations ($\Delta S > 0$ mixing):

- The **dilute** half-cell is the **anode** (metal dissolves to raise its low ion concentration).
- The **concentrated** half-cell is the **cathode** (ions plate out to lower its high ion concentration).
- Therefore $Q = [\text{M}^{n+}]_{\text{dilute}} / [\text{M}^{n+}]_{\text{concentrated}} < 1$, and at $25\ ^\circ\text{C}$:

$$E_{\text{cell}} = 0 - \frac{0.05916\text{ V}}{n}\log_{10}\!\left(\frac{[\text{M}^{n+}]_{\text{dilute}}}{[\text{M}^{n+}]_{\text{concentrated}}}\right) = +\frac{0.05916\text{ V}}{n}\log_{10}\!\left(\frac{[\text{M}^{n+}]_{\text{concentrated}}}{[\text{M}^{n+}]_{\text{dilute}}}\right) > 0$$

Concentration-cell voltages are small (typically tens of millivolts), yet they are the exact mechanism behind $p\text{H}$ meters, oxygen sensors, and crevice/differential-aeration corrosion in pipelines (Section 5).

> [!example] Worked Example 5. Copper Concentration Cell
> *(Board-format concentration-cell example aligned to MESL Roadmap, Section 10.3, p. 555)*
>
> A concentration cell at $25\ ^\circ\text{C}$ uses two copper electrodes in $\text{CuSO}_4$ solutions of equal volume:
> $$\text{Cu}(s) \mid \text{Cu}^{2+}(aq, 0.015\text{ M}) \parallel \text{Cu}^{2+}(aq, 1.20\text{ M}) \mid \text{Cu}(s)$$
> Determine (a) which compartment is the anode and why current flows, (b) the initial cell potential $E_{\text{cell}}$, and (c) the final $[\text{Cu}^{2+}]$ in both half-cells when the cell dies ($E_{\text{cell}} = 0$).
>
> **Basis:** $E^\circ_{\text{cell}} = 0\text{ V}$, $n = 2$, $T = 298.15\text{ K}$, equal compartment volumes.
>
> **Step 1. Identify anode and cathode (Part a).**
> Oxidation occurs in the **dilute** ($0.015\text{ M}$) compartment to increase $[\text{Cu}^{2+}]$, making it the **anode $(-)$** ($\text{Cu} \to \text{Cu}^{2+}_{\text{dil}} + 2e^-$). Reduction occurs in the **concentrated** ($1.20\text{ M}$) compartment to decrease $[\text{Cu}^{2+}]$, making it the **cathode $(+)$** ($\text{Cu}^{2+}_{\text{conc}} + 2e^- \to \text{Cu}$).
>
> **Step 2. Compute initial $E_{\text{cell}}$ (Part b).**
> $$E_{\text{cell}} = \frac{0.05916\text{ V}}{n}\log_{10}\!\left(\frac{[\text{Cu}^{2+}]_{\text{cathode}}}{[\text{Cu}^{2+}]_{\text{anode}}}\right)$$
> $$E_{\text{cell}} = \frac{0.05916\text{ V}}{2}\log_{10}\!\left(\frac{1.20\text{ M}}{0.015\text{ M}}\right) = (0.02958\text{ V})\log_{10}(80.0) = (0.02958\text{ V})(1.9031) = +0.0563\text{ V}$$
>
> **Step 3. Find equilibrium concentrations when $E_{\text{cell}} = 0$ (Part c).**
> At $E_{\text{cell}} = 0$, $[\text{Cu}^{2+}]_{\text{anode}} = [\text{Cu}^{2+}]_{\text{cathode}} = C_{\text{eq}}$. Because every mole of $\text{Cu}^{2+}$ lost on the cathode equals one mole gained on the anode in equal volumes:
> $$C_{\text{eq}} = \frac{0.015\text{ M} + 1.20\text{ M}}{2} = 0.6075\text{ M}$$
>
> > [!success] Answer
> > (a) Dilute ($0.015\text{ M}$) side is the anode; (b) $E_{\text{cell}} = +0.0563\text{ V}$ ($56.3\text{ mV}$); (c) $C_{\text{eq}} = 0.608\text{ M}$ in both half-cells.

---

## 4. Electrolytic Cells, Faraday's Laws, Batteries, and Fuel Cells

An **electrolytic cell** uses an external direct-current (DC) power supply to force a non-spontaneous redox reaction ($\Delta G > 0$, $E_{\text{cell}} < 0$) in the reverse direction *(MESL Roadmap, Section 10.3, p. 556)*. Industrial aluminum smelting (Hall-Héroult process), copper electrorefining, chrome plating, chlor-alkali brine electrolysis ($\text{Cl}_2$ and $\text{NaOH}$), and water electrolysis for green hydrogen are all electrolytic processes.

### 4.1 Galvanic vs. electrolytic polarity and Faraday's laws

As shown below, oxidation still defines the **anode** and reduction still defines the **cathode**, while the DC power supply forces the anode to carry the $(+)$ sign (connected to the positive battery terminal, matching Capote p. 480) and the cathode to carry the $(-)$ sign (connected to the negative battery terminal, attracting cations to plate out or reduce).

![[chem-5-04-electrolytic-vs-galvanic.png|540]]
*Left: comparison of electrode reactions and algebraic polarities in galvanic versus electrolytic cells. Right: theoretical deposited mass $m$ versus electric charge $Q = It$ predicted by Faraday's laws.*

> [!info] Faraday's First and Second Laws of Electrolysis
> **Faraday's First Law** states that the mass $m$ of a substance deposited or liberated at an electrode is directly proportional to the total electric charge $Q$ passed through the electrolyte:
> $$Q = I t \qquad \text{and} \qquad m = \eta_F \frac{M Q}{n F} = \eta_F \frac{M I t}{n F}$$
> **Faraday's Second Law** states that when the same electric charge $Q$ passes through multiple electrolytic cells connected in **series**, the masses deposited at each electrode are proportional to their **chemical equivalent weights** ($E_{\text{eq}} = M/n$):
> $$\frac{m_1}{m_2} = \frac{M_1 / n_1}{M_2 / n_2}$$
>
> Units: $Q$ in coulombs ($\text{C} = \text{A}\cdot\text{s}$); $I$ in amperes ($\text{A}$); $t$ in seconds ($\text{s}$); $M$ molar mass ($\text{g/mol}$); $n$ electrons transferred per formula unit ($\text{mol }e^-/\text{mol}$); $F = 96,485\text{ C/mol }e^-$; $\eta_F$ Faradaic current efficiency ($0 < \eta_F \le 1$, equal to $1$ unless stated otherwise).
>
> *(MESL Roadmap, Section 10.3, p. 556)*

> [!tip] Quick fact
> **One Faraday:** $1\text{ F} = 96,485\text{ C/mol }e^-$ (often rounded to $96,500\text{ C}$ on older board sheets; both agree within $0.016\%$). Passing $1\text{ F}$ of charge at $100\%$ efficiency deposits exactly $1$ equivalent weight ($M/n$ grams) of any species: $107.87\text{ g}$ of $\text{Ag}$ ($n=1$), $31.78\text{ g}$ of $\text{Cu}$ ($n=2$), or $8.99\text{ g}$ of $\text{Al}$ ($n=3$).

> [!example] Worked Example 6. Faraday's Laws: Electroplating Mass, Series Cells, and Current Sizing
> *(Board-format Faraday electrolysis example aligned to MESL Roadmap, Section 10.3, p. 556)*
>
> (a) How many grams of chromium ($\text{Cr}$, $M = 52.00\text{ g/mol}$) plate onto a steel shaft from a $\text{Cr}^{3+}$ bath when $12.5\text{ A}$ flows for $45.0\text{ min}$ at $88\%$ current efficiency?
> (b) An $\text{AgNO}_3$ cell ($\text{Ag}^+$, $M = 107.87\text{ g/mol}$) and a $\text{CuSO}_4$ cell ($\text{Cu}^{2+}$, $M = 63.55\text{ g/mol}$) are connected in **series**. If $5.40\text{ g}$ of $\text{Ag}$ plates in the first cell, what mass of $\text{Cu}$ plates in the second?
> (c) What steady current $I$ is required to deposit $10.0\text{ g}$ of $\text{Cu}$ from $\text{CuSO}_4$ in $30.0\text{ min}$ at $100\%$ efficiency?
>
> **Basis:** $F = 96,485\text{ C/mol }e^-$; convert all times to seconds; $\text{Cr}^{3+} + 3e^- \to \text{Cr}$ ($n = 3$), $\text{Ag}^+ + e^- \to \text{Ag}$ ($n = 1$), $\text{Cu}^{2+} + 2e^- \to \text{Cu}$ ($n = 2$).
>
> **Step 1. Solve Part (a) using Faraday's First Law.**
> $$t = (45.0\text{ min})\left(60\ \frac{\text{s}}{\text{min}}\right) = 2,700\text{ s}$$
> $$Q = I t = (12.5\text{ A})(2,700\text{ s}) = 33,750\text{ C}$$
> $$m_{\text{Cr}} = \eta_F \frac{M_{\text{Cr}} Q}{n_{\text{Cr}} F} = (0.88)\frac{(52.00\text{ g/mol})(33,750\text{ C})}{(3)(96,485\text{ C/mol})} = 5.3355\text{ g} \approx 5.34\text{ g}$$
>
> **Step 2. Solve Part (b) using Faraday's Second Law (series cells carry identical $Q$).**
> $$E_{\text{eq, Ag}} = \frac{107.87}{1} = 107.87\text{ g/eq}, \qquad E_{\text{eq, Cu}} = \frac{63.55}{2} = 31.775\text{ g/eq}$$
> $$m_{\text{Cu}} = m_{\text{Ag}}\left(\frac{E_{\text{eq, Cu}}}{E_{\text{eq, Ag}}}\right) = (5.40\text{ g})\left(\frac{31.775\text{ g/eq}}{107.87\text{ g/eq}}\right) = 1.5907\text{ g} \approx 1.59\text{ g}$$
>
> **Step 3. Solve Part (c) for current $I$.**
> $$t = (30.0\text{ min})(60\text{ s/min}) = 1,800\text{ s}$$
> $$I = \frac{m_{\text{Cu}}\,n_{\text{Cu}}\,F}{M_{\text{Cu}}\,t} = \frac{(10.0\text{ g})(2)(96,485\text{ C/mol})}{(63.55\text{ g/mol})(1,800\text{ s})} = 16.869\text{ A} \approx 16.9\text{ A}$$
>
> > [!success] Answer
> > (a) $m_{\text{Cr}} = 5.34\text{ g}$; (b) $m_{\text{Cu}} = 1.59\text{ g}$; (c) $I = 16.9\text{ A}$.

### 4.2 Electrolysis of water and gas stoichiometry

Pure water has negligible electrical conductivity, so industrial water electrolyzers add $\text{KOH}$ (alkaline) or use a proton-exchange membrane (PEM) or $\text{H}_2\text{SO}_4$ electrolyte. Overall, water decomposes into hydrogen at the cathode and oxygen at the anode in a $2:1$ molar (and ideal-gas volume) ratio *(Capote & Mandawe p. 495; MESL Roadmap, Section 10.3, p. 556)*:

- **Cathode $(-)$ reduction (in acid / PEM):** $4\text{H}^+(aq) + 4e^- \longrightarrow 2\text{H}_2(g)$ (requires **$2\text{ mol }e^-$ per $\text{mol }\text{H}_2$**)
- **Anode $(+)$ oxidation (in acid / PEM):** $2\text{H}_2\text{O}(l) \longrightarrow \text{O}_2(g) + 4\text{H}^+(aq) + 4e^-$ (requires **$4\text{ mol }e^-$ per $\text{mol }\text{O}_2$**)
- **Overall electrolysis reaction:** $2\text{H}_2\text{O}(l) \longrightarrow 2\text{H}_2(g) + \text{O}_2(g)$ ($E^\circ_{\text{cell}} = -1.23\text{ V}$; practical cells need $1.7\text{–}2.0\text{ V}$ due to overpotential)

> [!example] Worked Example 7. Water Electrolysis Gas Volumes at STP and $25\ ^\circ\text{C}$
> *(Board-format water electrolysis example aligned to Capote & Mandawe p. 495 and MESL Roadmap, Section 10.3, p. 556)*
>
> A water electrolyzer runs at a steady current of $25.0\text{ A}$ for $2.00\text{ h}$ at $100\%$ Faradaic efficiency. Calculate the moles and volumes of dry $\text{H}_2(g)$ and $\text{O}_2(g)$ produced (a) at STP ($0\ ^\circ\text{C}$, $1\text{ atm}$, molar volume $V_m = 22.414\text{ L/mol}$) and (b) at $25\ ^\circ\text{C}$ and $1.00\text{ atm}$.
>
> **Basis:** $F = 96,485\text{ C/mol }e^-$; $n(\text{H}_2) = 2\text{ mol }e^-/\text{mol }\text{H}_2$; $n(\text{O}_2) = 4\text{ mol }e^-/\text{mol }\text{O}_2$; ideal gas constant $R = 0.08206\text{ L}\cdot\text{atm/(mol}\cdot\text{K)}$.
>
> **Step 1. Compute total charge $Q$ and moles of electrons $n_e$.**
> $$t = (2.00\text{ h})\left(3,600\ \frac{\text{s}}{\text{h}}\right) = 7,200\text{ s}$$
> $$Q = I t = (25.0\text{ A})(7,200\text{ s}) = 180,000\text{ C}$$
> $$n_e = \frac{Q}{F} = \frac{180,000\text{ C}}{96,485\text{ C/mol }e^-} = 1.8656\text{ mol }e^-$$
>
> **Step 2. Compute moles of $\text{H}_2$ and $\text{O}_2$.**
> $$n_{\text{H}_2} = \frac{n_e}{2} = \frac{1.8656\text{ mol }e^-}{2} = 0.9328\text{ mol }\text{H}_2$$
> $$n_{\text{O}_2} = \frac{n_e}{4} = \frac{1.8656\text{ mol }e^-}{4} = 0.4664\text{ mol }\text{O}_2$$
>
> **Step 3. Compute gas volumes at STP (Part a).**
> $$V_{\text{H}_2,\text{STP}} = n_{\text{H}_2} V_m = (0.9328\text{ mol})(22.414\text{ L/mol}) = 20.91\text{ L}$$
> $$V_{\text{O}_2,\text{STP}} = n_{\text{O}_2} V_m = (0.4664\text{ mol})(22.414\text{ L/mol}) = 10.45\text{ L}$$
>
> **Step 4. Compute gas volumes at $25\ ^\circ\text{C}$ ($298.15\text{ K}$) and $1.00\text{ atm}$ (Part b).**
> $$V_{\text{H}_2,25} = \frac{n_{\text{H}_2} R T}{P} = \frac{(0.9328\text{ mol})(0.08206\text{ L}\cdot\text{atm/(mol}\cdot\text{K)})(298.15\text{ K})}{1.00\text{ atm}} = 22.82\text{ L}$$
> $$V_{\text{O}_2,25} = \frac{n_{\text{O}_2} R T}{P} = \frac{(0.4664\text{ mol})(0.08206\text{ L}\cdot\text{atm/(mol}\cdot\text{K)})(298.15\text{ K})}{1.00\text{ atm}} = 11.41\text{ L}$$
> (Note: $V_{\text{H}_2} = 2 V_{\text{O}_2}$ at any fixed temperature and pressure.)
>
> > [!success] Answer
> > $n_{\text{H}_2} = 0.933\text{ mol}$, $n_{\text{O}_2} = 0.466\text{ mol}$; (a) at STP: $V_{\text{H}_2} = 20.91\text{ L}$, $V_{\text{O}_2} = 10.45\text{ L}$; (b) at $25\ ^\circ\text{C}, 1\text{ atm}$: $V_{\text{H}_2} = 22.82\text{ L}$, $V_{\text{O}_2} = 11.41\text{ L}$.

### 4.3 Primary batteries, secondary batteries, and fuel cells

Electrochemical power sources divide into three engineering classes *(MESL Roadmap, Section 10.3, p. 556)*:

1. **Primary batteries (non-rechargeable):** Irreversible electrode reactions prevent practical recharging (e.g., alkaline $\text{Zn}/\text{MnO}_2$ cells).
2. **Secondary batteries (rechargeable):** Reversible half-reactions operate as a galvanic cell during **discharge** and as an electrolytic cell during **charge** (lead-acid, NiMH, lithium-ion).
3. **Fuel cells:** Continuous open-system galvanic converters fed externally with fuel ($\text{H}_2$) and oxidant ($\text{O}_2$/air); they do not run down as long as reactants flow.

| Device | Class | Anode (Discharge) | Cathode (Discharge) | Electrolyte | Nominal Voltage | Key Engineering Feature |
|---|---|---|---|---|---|---|
| **Alkaline cell** | Primary | $\text{Zn}(s) + 2\text{OH}^- \to \text{ZnO} + \text{H}_2\text{O} + 2e^-$ | $2\text{MnO}_2 + \text{H}_2\text{O} + 2e^- \to \text{Mn}_2\text{O}_3 + 2\text{OH}^-$ | Aqueous $\text{KOH}$ paste | $1.5\text{ V}$ | High shelf life; single use |
| **Lead-acid** | Secondary | $\text{Pb}(s) + \text{HSO}_4^- \to \text{PbSO}_4(s) + \text{H}^+ + 2e^-$ | $\text{PbO}_2(s) + 3\text{H}^+ + \text{HSO}_4^- + 2e^- \to \text{PbSO}_4(s) + 2\text{H}_2\text{O}$ | Aqueous $\text{H}_2\text{SO}_4$ ($\sim 30\text{–}38\%$) | $\sim 2.0\text{ V}$/cell ($12\text{ V} = 6$ cells) | High surge current; heavy; state-of-charge tracks acid specific gravity |
| **NiMH** | Secondary | $\text{MH}(s) + \text{OH}^- \to \text{M}(s) + \text{H}_2\text{O} + e^-$ | $\text{NiOOH}(s) + \text{H}_2\text{O} + e^- \to \text{Ni(OH)}_2 + \text{OH}^-$ | Aqueous $\text{KOH}$ | $1.2\text{ V}$/cell | Replaces toxic $\text{Cd}$ in NiCd; mild memory effect |
| **Lithium-ion** | Secondary | $\text{Li}_x\text{C}_6 \to x\text{Li}^+ + xe^- + 6\text{C}$ | $\text{Li}_{1-x}\text{CoO}_2 + x\text{Li}^+ + xe^- \to \text{LiCoO}_2$ | Organic carbonate + $\text{LiPF}_6$ | $3.6\text{–}3.7\text{ V}$/cell | Highest specific energy; non-aqueous ($\text{Li}$ reacts with water) |
| **PEMFC** | Fuel cell | $\text{H}_2 \to 2\text{H}^+ + 2e^-$ | $\frac{1}{2}\text{O}_2 + 2\text{H}^+ + 2e^- \to \text{H}_2\text{O}$ | Proton-exchange polymer membrane (Nafion) | $\sim 0.7\text{ V}$ loaded ($1.23\text{ V}$ rev.) | Low $T$ ($60\text{–}80\ ^\circ\text{C}$); fast startup; needs pure $\text{H}_2$ (CO poisons Pt) |
| **SOFC** | Fuel cell | $\text{H}_2 + \text{O}^{2-} \to \text{H}_2\text{O} + 2e^-$ (also $\text{CO}$) | $\frac{1}{2}\text{O}_2 + 2e^- \to \text{O}^{2-}$ | Solid ceramic ($\text{YSZ}$, $\text{ZrO}_2$/$\text{Y}_2\text{O}_3$) | $\sim 0.7\text{ V}$ loaded | High $T$ ($600\text{–}1000\ ^\circ\text{C}$); fuel-flexible ($\text{CH}_4, \text{CO}, \text{H}_2$); CHP-ready |

During discharge of a lead-acid battery, **both** electrodes convert into solid $\text{PbSO}_4$ while $\text{H}_2\text{SO}_4$ is consumed and $\text{H}_2\text{O}$ is formed, which is why hydrometer specific gravity drops from $\sim 1.28$ (fully charged) toward $\sim 1.10$ (discharged). Recharging applies $>2.05\text{ V/cell}$ in reverse, driving $\text{PbSO}_4$ back to $\text{Pb}$ (now the electrolytic cathode) and $\text{PbO}_2$ (now the electrolytic anode).

---

## 5. Corrosion Chemistry and Cathodic Protection

**Corrosion** is the gradual electrochemical or chemical reaction of a metal with its environment that converts the refined metal back into oxides, hydroxides, or salts *(MESL Roadmap, Section 10.3, p. 557)*. Virtually all aqueous metallic corrosion is a short-circuited galvanic cell operating directly on the metal surface, where the metal itself serves as both the external electron conductor and the anode.

### 5.1 Electrochemical mechanism of rusting and water chemistry

Iron and carbon steel require **both water (electrolyte) and dissolved oxygen** to rust at ambient temperature. Dissolved **$\text{O}_2$ and $\text{CO}_2$** make industrial water (such as boiler feedwater and condensate lines) strongly corrosive: dissolved $\text{O}_2$ is the cathodic depolarizer (electron acceptor), while dissolved $\text{CO}_2$ forms carbonic acid ($\text{H}_2\text{CO}_3$), lowering water $p\text{H}$ and accelerating both anodic iron dissolution and hydrogen-ion reduction.

- **Anode (iron oxidation at oxygen-poor pit or crevice):**
  $$\text{Fe}(s) \longrightarrow \text{Fe}^{2+}(aq) + 2e^- \qquad (E^\circ = -0.44\text{ V})$$
- **Cathode (oxygen reduction at oxygen-rich surface edge):**
  $$\text{O}_2(g) + 2\text{H}_2\text{O}(l) + 4e^- \longrightarrow 4\text{OH}^-(aq) \qquad (\text{neutral/alkaline}, E^\circ = +0.40\text{ V})$$
  $$\text{O}_2(g) + 4\text{H}^+(aq) + 4e^- \longrightarrow 2\text{H}_2\text{O}(l) \qquad (\text{acidic}, E^\circ = +1.23\text{ V})$$

Ferrous ions ($\text{Fe}^{2+}$) then migrate into the droplet, meet $\text{OH}^-$, and oxidize further with dissolved $\text{O}_2$ into hydrated ferric oxide (**rust**, $\text{Fe}_2\text{O}_3 \cdot x\text{H}_2\text{O}$):
$$4\text{Fe}^{2+}(aq) + \text{O}_2(g) + (4 + 2x)\text{H}_2\text{O}(l) \longrightarrow 2\text{Fe}_2\text{O}_3\!\cdot\!x\text{H}_2\text{O}(s) + 8\text{H}^+(aq)$$

> [!tip] Quick fact
> **Differential Aeration:** On a wet steel plate under a water droplet, a gasket, or a paint blister, the **oxygen-starved center becomes the anode** (pitting occurs where $\text{O}_2$ is lowest) while the **oxygen-rich perimeter becomes the cathode**. Rust precipitates near the edge where $\text{Fe}^{2+}$ and $\text{OH}^-$ meet, while the interior pit remains bare and continues dissolving.

### 5.2 Galvanic series, Pourbaix diagrams, and passivation

When two dissimilar metals are electrically coupled in seawater or moist soil, standard reduction potentials (measured for pure metals in $1\text{ M}$ ions) shift due to surface oxide films and complexing ions. Engineers therefore consult the **galvanic series** in seawater, which ranks practical alloys from **active/anodic** (corrodes faster when coupled) to **noble/cathodic** (protected when coupled):

$$\text{Mg (most active)} \to \text{Zn} \to \text{Al alloys} \to \text{Carbon steel / Cast iron} \to \text{Active 304/316 SS} \to \text{Cu / Brass / Bronze} \to \text{Passive 316 SS} \to \text{Ti} \to \text{Graphite / Pt (most noble)}$$

> [!warning] Area-ratio trap in galvanic coupling
> Never fasten a **large noble cathode** (e.g., copper sheet or passive stainless steel plate) with **small active fasteners** (e.g., carbon steel rivets). All cathodic oxygen reduction across the large noble surface concentrates anodic dissolution onto the tiny steel rivets and causes rapid failure. The reverse geometry (large steel plate with small brass fittings) spreads the anodic current harmlessly.

![[chem-5-05-corrosion-cathodic-protection.png|540]]
*Left: (A) differential aeration corrosion under a water droplet on steel, and (B) sacrificial-anode cathodic protection of a buried steel pipe. Right: simplified $\text{Fe}-\text{H}_2\text{O}$ Pourbaix diagram showing corrosion, passivation, and immunity regions.*

A **Pourbaix diagram** ($E$ vs. $p\text{H}$ thermodynamic stability map at $25\ ^\circ\text{C}$) divides a metal-water system into three operational zones *(MESL Roadmap, Section 10.3, p. 557)*:

1. **Immunity:** Below the $\text{M}/\text{M}^{n+}$ equilibrium line, the bare metal is thermodynamically stable ($E$ is too negative for oxidation). Cathodic protection forces the steel potential down into this immunity zone.
2. **Corrosion:** Dissolved ions ($\text{Fe}^{2+}, \text{Fe}^{3+}$) are thermodynamically stable and the metal actively dissolves.
3. **Passivation:** A dense, adherent solid oxide or hydroxide film ($\text{Fe}_2\text{O}_3/\text{Fe}_3\text{O}_4$ on iron in alkaline boiler water, $\text{Cr}_2\text{O}_3$ on stainless steel, $\text{Al}_2\text{O}_3$ on aluminum) seals the surface and stifles further oxidation despite a favorable driving force. Chloride ions ($\text{Cl}^-$) locally break down passive films and trigger pitting corrosion in seawater.

### 5.3 Cathodic protection: Sacrificial anodes vs. ICCP

**Cathodic protection (CP)** halts corrosion on a steel structure (pipeline, ship hull, storage tank, offshore piling) by supplying enough external electrons to turn the entire steel surface into a **cathode**, which suppresses $\text{Fe} \to \text{Fe}^{2+} + 2e^-$ *(MESL Roadmap, Section 10.3, p. 557)*. Two industrial methods exist:

| Feature | Sacrificial (Galvanic) Anode CP (SACP) | Impressed-Current CP (ICCP) |
|---|---|---|
| **Power source** | Natural galvanic potential difference ($E^\circ_{\text{anode}} < E^\circ_{\text{Fe}}$) | External DC rectifier / transformer |
| **Anode materials** | Active metals consumed over time: **$\text{Mg}$, $\text{Zn}$, $\text{Al}$ alloys** | Inert / low-consumption anodes: **graphite, high-silicon cast iron, MMO-coated $\text{Ti}$** |
| **Driving voltage** | Low and fixed ($\sim 0.25\text{–}1.1\text{ V}$ vs. steel) | High and adjustable ($10\text{–}50+\text{ V}$ DC) |
| **Best application** | Coated pipes, ship hulls, water heaters, low-resistivity soil/seawater | Long cross-country pipelines, large tank farms, bare steel, high-resistivity soil |
| **Maintenance & risk** | Zero external power; zero stray-current interference; replace spent anodes | Requires continuous AC power & polarity inspection (reversed leads corrode the pipe rapidly!) |

For a sacrificial anode protecting a structure drawing steady protection current $I$ over design life $t$, Faraday's First Law gives the required installed anode mass $m_{\text{req}}$ after accounting for **anode Faradaic efficiency ($\eta_a$)** (fraction of anode mass supplying useful CP current rather than self-corroding; $\sim 0.50\text{–}0.55$ for $\text{Mg}$, $\sim 0.90$ for $\text{Zn}$) and **utilization factor ($u$)** (fraction of anode consumed before mechanical/electrical drop-off, typically $0.85$):

$$m_{\text{theor}} = \frac{M I t}{n F} \qquad \implies \qquad m_{\text{req}} = \frac{m_{\text{theor}}}{\eta_a\, u} = \frac{M I t}{n F\,\eta_a\, u}$$

> [!example] Worked Example 8. Sacrificial Anode Mass Sizing ($\text{Mg}$ vs. $\text{Zn}$)
> *(Board-format cathodic protection sizing example aligned to MESL Roadmap, Section 10.3, p. 557)*
>
> A coated buried steel pipeline requires a continuous cathodic protection current of $0.45\text{ A}$ for a design life of $10\text{ years}$ ($1\text{ yr} = 365.25\text{ days}$). Calculate (a) the theoretical mass of magnesium ($\text{Mg}$, $M = 24.305\text{ g/mol}$, $n = 2$) consumed over $10\text{ years}$, (b) the minimum installed $\text{Mg}$ anode mass if $\eta_a = 0.55$ and utilization factor $u = 0.85$, and (c) the required installed mass if zinc ($\text{Zn}$, $M = 65.38\text{ g/mol}$, $n = 2$, $\eta_a = 0.90$, $u = 0.85$) were used instead.
>
> **Basis:** $F = 96,485\text{ C/mol }e^-$; continuous $I = 0.45\text{ A}$; $1\text{ yr} = 365.25\text{ d} \times 86,400\text{ s/d}$.
>
> **Step 1. Convert design life to seconds and compute total charge $Q$.**
> $$t = (10\text{ yr})(365.25\text{ d/yr})(86,400\text{ s/d}) = 3.15576 \times 10^8\text{ s}$$
> $$Q = I t = (0.45\text{ A})(3.15576 \times 10^8\text{ s}) = 1.42009 \times 10^8\text{ C}$$
>
> **Step 2. Compute theoretical $\text{Mg}$ mass (Part a).**
> $$m_{\text{Mg, theor}} = \frac{M_{\text{Mg}} Q}{n_{\text{Mg}} F} = \frac{(24.305\text{ g/mol})(1.42009 \times 10^8\text{ C})}{(2)(96,485\text{ C/mol})} = 17,886\text{ g} = 17.89\text{ kg}$$
>
> **Step 3. Apply anode efficiency and utilization factor for $\text{Mg}$ (Part b).**
> $$m_{\text{Mg, req}} = \frac{m_{\text{Mg, theor}}}{\eta_a\, u} = \frac{17.886\text{ kg}}{(0.55)(0.85)} = 38.26\text{ kg}$$
>
> **Step 4. Repeat for $\text{Zn}$ (Part c).**
> $$m_{\text{Zn, theor}} = \frac{(65.38\text{ g/mol})(1.42009 \times 10^8\text{ C})}{(2)(96,485\text{ C/mol})} = 48,114\text{ g} = 48.11\text{ kg}$$
> $$m_{\text{Zn, req}} = \frac{48.114\text{ kg}}{(0.90)(0.85)} = 62.89\text{ kg}$$
>
> > [!success] Answer
> > (a) $m_{\text{Mg, theor}} = 17.89\text{ kg}$; (b) $m_{\text{Mg, req}} = 38.3\text{ kg}$; (c) $m_{\text{Zn, req}} = 62.9\text{ kg}$ (magnesium delivers more ampere-hours per kilogram and higher driving voltage, whereas zinc offers higher current efficiency).

---

## 6. Self-checks

> [!question]- 1. In the reaction $\text{CuO}(s) + \text{H}_2(g) \to \text{Cu}(s) + \text{H}_2\text{O}(g)$, identify the oxidation-number changes, the oxidizing agent, and the reducing agent.
> > [!success]- Answer
> > $\text{Cu}$ changes from $+2$ in $\text{CuO}$ to $0$ in $\text{Cu}(s)$ (gains $2e^-$, reduced), so **$\text{CuO}$ is the oxidizing agent**. $\text{H}$ changes from $0$ in $\text{H}_2$ to $+1$ in $\text{H}_2\text{O}$ (loses $e^-$, oxidized), so **$\text{H}_2$ is the reducing agent**.

> [!question]- 2. Given $E^\circ(\text{Ag}^+/\text{Ag}) = +0.80\text{ V}$ and $E^\circ(\text{Zn}^{2+}/\text{Zn}) = -0.76\text{ V}$, why is $E^\circ_{\text{cell}}$ for $\text{Zn}(s) + 2\text{Ag}^+(aq) \to \text{Zn}^{2+}(aq) + 2\text{Ag}(s)$ equal to $+1.56\text{ V}$ and not $+2.36\text{ V}$?
> > [!success]- Answer
> > Standard electrode potential $E^\circ$ is an **intensive** quantity (joules per coulomb of charge). Doubling the $\text{Ag}^+ + e^- \to \text{Ag}$ half-reaction doubles both $\Delta G^\circ$ and $n$, so their ratio $E^\circ = -\Delta G^\circ/(nF)$ stays $+0.80\text{ V}$. Therefore $E^\circ_{\text{cell}} = (+0.80\text{ V}) - (-0.76\text{ V}) = +1.56\text{ V}$.

> [!question]- 3. In a galvanic cell $\text{Fe}(s)\mid\text{Fe}^{2+}(aq)\parallel\text{Cu}^{2+}(aq)\mid\text{Cu}(s)$, which electrode is negative, which direction do electrons flow, and which way do salt-bridge cations move?
> > [!success]- Answer
> > $\text{Fe}$ has the lower $E^\circ$ ($-0.44\text{ V} < +0.34\text{ V}$), so $\text{Fe}$ oxidizes at the **anode $(-)$** and $\text{Cu}^{2+}$ reduces at the **cathode $(+)$**. Electrons travel externally from $\text{Fe}$ to $\text{Cu}$, while salt-bridge **cations** migrate into the $\text{Cu}^{2+}$ **cathode** compartment to maintain charge neutrality.

> [!question]- 4. What happens to the cell voltage of $\text{Zn}(s) + \text{Cu}^{2+}(aq) \to \text{Zn}^{2+}(aq) + \text{Cu}(s)$ if you double $[\text{Cu}^{2+}]$ while holding $[\text{Zn}^{2+}]$ constant, and what happens if you double the surface area of the solid $\text{Zn}$ bar?
> > [!success]- Answer
> > Doubling $[\text{Cu}^{2+}]$ cuts $Q = [\text{Zn}^{2+}]/[\text{Cu}^{2+}]$ in half, so $-\frac{0.05916}{2}\log_{10} Q$ becomes less negative and **$E_{\text{cell}}$ increases** by $(0.02958)\log_{10} 2 = +0.0089\text{ V}$. Doubling the solid $\text{Zn}$ bar area produces **zero change in voltage** because pure solids have unit activity ($1$) and drop out of $Q$ (area raises maximum current capacity without changing the reversible EMF).

> [!question]- 5. Why does a $12\text{ V}$ automotive lead-acid battery contain six cells in series, and why can a hydrometer check its state of charge?
> > [!success]- Answer
> > One lead-acid cell develops $E^\circ_{\text{cell}} = (+1.69\text{ V}) - (-0.36\text{ V}) = 2.05\text{ V}$ ($\approx 2.0\text{ V}$ nominal), so six cells wired in series yield $6 \times 2.05 = 12.3\text{ V}$ ($12\text{ V}$ nominal). Because discharging consumes $\text{H}_2\text{SO}_4$ and produces $\text{H}_2\text{O}$, the electrolyte density and specific gravity drop measurably as the battery discharges.

> [!question]- 6. If the same quantity of electricity ($1\text{ F}$) passes in series through $\text{Ag}^+$ ($M = 107.87$) and $\text{Al}^{3+}$ ($M = 26.98$) baths, compare the moles and masses of each metal deposited.
> > [!success]- Answer
> > $1\text{ F}$ supplies $1\text{ mol }e^-$, which deposits $1.00\text{ mol }\text{Ag}$ ($107.87\text{ g}$, since $n=1$) versus only $1/3\text{ mol }\text{Al}$ ($26.98/3 = 8.99\text{ g}$, since $n=3$).

> [!question]- 7. Two steel plates are bolted together in seawater: Plate A is riveted with copper rivets, while Plate B is a copper sheet riveted with carbon-steel rivets. Which assembly fails first, and why?
> > [!success]- Answer
> > **Assembly B fails rapidly.** Carbon steel is anodic to copper in seawater, so all cathodic oxygen reduction across the large copper sheet drives concentrated anodic pitting onto the small steel rivets (unfavorable large-cathode / small-anode area ratio).

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Standard Cell Potential ($E^\circ_{\text{cell}}$), $\Delta G^\circ$, and $K$
- **Spot it:** Two reduction half-reactions with $E^\circ$ values asking for cell voltage, spontaneity, $\Delta G^\circ$, or equilibrium constant $K$.
- **3-Minute Steps:**
  1. For a **galvanic** cell, assign the more positive $E^\circ$ to the **cathode** and the more negative $E^\circ$ to the **anode**; compute $E^\circ_{\text{cell}} = E^\circ_{\text{cathode}} - E^\circ_{\text{anode}}$ **without** multiplying $E^\circ$ by stoichiometric coefficients.
  2. Balance the electron transfer to read $n$ ($\text{mol }e^-$).
  3. Compute $\Delta G^\circ = -n(96,485)E^\circ_{\text{cell}}$ (divide by $1000$ for $\text{kJ/mol}$) and $\log_{10} K = n E^\circ_{\text{cell}} / 0.05916$ (at $25\ ^\circ\text{C}$).
- **Traps & conventions:** Multiplying $E^\circ$ by the stoichiometric coefficient; flipping the sign of $E^\circ_{\text{anode}}$ and subtracting it anyway (double sign flip); using Capote p. 480's electrolytic polarity for a galvanic cell (in galvanic cells, anode is $(-)$ and cathode is $(+)$).
- **Sanity check:** Spontaneous galvanic cells must have $E^\circ_{\text{cell}} > 0$, $\Delta G^\circ < 0$, and $K > 1$.

### Pattern 2: Nernst Equation and Concentration Cells
- **Spot it:** Non-unit molarities ($[\text{M}^{n+}] \ne 1.0\text{ M}$), gas pressures $\ne 1\text{ atm}$, temperature $\ne 25\ ^\circ\text{C}$, or identical electrodes at two concentrations.
- **3-Minute Steps:**
  1. Write the balanced cell reaction to get $n$ and $Q = [\text{products}]^p/[\text{reactants}]^r$ (omit solids and liquid $\text{H}_2\text{O}$).
  2. At $25\ ^\circ\text{C}$, use $E_{\text{cell}} = E^\circ_{\text{cell}} - (0.05916/n)\log_{10} Q$; at any other $T$, convert $T$ to $\text{K}$ and use $E_{\text{cell}} = E^\circ_{\text{cell}} - (RT/(nF))\ln Q$.
  3. For concentration cells, set $E^\circ_{\text{cell}} = 0$ and put the **dilute** concentration over the **concentrated** concentration in $Q$.
- **Traps & conventions:** Using $\log_{10}$ with $RT/(nF)$ instead of $\ln$, or using $\ln$ with $0.05916$; forgetting exponents on species with coefficients $\ne 1$ in $Q$; forgetting $0.05916\text{ V}$ holds only at $25\ ^\circ\text{C}$.
- **Sanity check:** Concentration cells typically give $0.01\text{–}0.20\text{ V}$; if $Q > 1$, $E_{\text{cell}}$ must be slightly below $E^\circ_{\text{cell}}$.

### Pattern 3: Faraday Electrolysis (Mass, Current, Time, Gas Volume)
- **Spot it:** Current $I$ in amps, time $t$ in minutes or hours, plating mass $m$, gas volume at STP, or two cells in series.
- **3-Minute Steps:**
  1. Convert time $t$ to **seconds** ($\times 60$ for min, $\times 3600$ for h) and compute $Q = I t$ in coulombs.
  2. Find $n$ from the half-reaction ($\text{Cu}^{2+} \to 2$, $\text{Cr}^{3+} \to 3$, $\text{Ag}^+ \to 1$, $\text{H}_2 \to 2$, $\text{O}_2 \to 4$).
  3. Plug into $m = \eta_F M Q / (n F)$ (or $n_{\text{gas}} = \eta_F Q / (n F)$ then $V = n_{\text{gas}} RT/P$ or $\times 22.414\text{ L/mol}$ at STP). For series cells, equate $m_1/m_2 = (M_1/n_1)/(M_2/n_2)$.
- **Traps & conventions:** Leaving $t$ in minutes or hours; using $n = 2$ for $\text{O}_2$ instead of $n = 4$ (because $2\text{H}_2\text{O} \to \text{O}_2 + 4\text{H}^+ + 4e^-$); inverting current efficiency $\eta_F$ when solving for current or anode mass required (divide by $\eta_F$ for required input, multiply by $\eta_F$ for actual output).
- **Sanity check:** $1\text{ A}$ for $1\text{ h}$ is $3,600\text{ C} \approx 0.0373\text{ F}$, which plates roughly $1.2\text{ g}$ of $\text{Cu}$ or $4.0\text{ g}$ of $\text{Ag}$.

### Pattern 4: Sacrificial Anode Mass Sizing
- **Spot it:** Cathodic protection current $I$, service life in years, anode efficiency $\eta_a$, and utilization factor $u$.
- **3-Minute Steps:**
  1. Convert years to seconds ($t = \text{yr} \times 365.25 \times 86,400$) and compute $m_{\text{theor}} = M I t / (n F)$.
  2. Divide by both $\eta_a$ and $u$: $m_{\text{req}} = m_{\text{theor}} / (\eta_a\,u)$, then divide by $1000$ to express in $\text{kg}$.
- **Traps & conventions:** Multiplying by $\eta_a u$ instead of dividing (installed mass must be **larger** than theoretical mass); using $n = 1$ for $\text{Mg}$ or $\text{Zn}$ (both are divalent $n = 2$).
- **Sanity check:** Typical consumption rates are roughly $3.98\text{ kg}/(\text{A}\cdot\text{yr})$ theoretical for $\text{Mg}$ ($\sim 8.5\text{ kg}/(\text{A}\cdot\text{yr})$ installed) and $\sim 10.7\text{ kg}/(\text{A}\cdot\text{yr})$ theoretical for $\text{Zn}$.

---

## Appendix A. Formula sheet

| Quantity / Law | Equation | Symbols & Units |
|---|---|---|
| **Standard cell potential** | $E^\circ_{\text{cell}} = E^\circ_{\text{cathode}} - E^\circ_{\text{anode}}$ | $E^\circ$ standard **reduction** potential ($\text{V}$ vs. SHE) |
| **Gibbs free energy & voltage** | $\Delta G = -n F E_{\text{cell}}$, $\Delta G^\circ = -n F E^\circ_{\text{cell}}$ | $n$ ($\text{mol }e^-$), $F = 96,485\text{ C/mol }e^-$, $\Delta G$ ($\text{J/mol}$) |
| **Equilibrium constant ($K$)** | $E^\circ_{\text{cell}} = \dfrac{R T}{n F}\ln K = \dfrac{0.05916\text{ V}}{n}\log_{10} K$ ($25\ ^\circ\text{C}$) | $R = 8.3145\text{ J/(mol}\cdot\text{K)}$, $T$ ($\text{K}$) |
| **Nernst equation (general $T$)** | $E_{\text{cell}} = E^\circ_{\text{cell}} - \dfrac{R T}{n F}\ln Q$ | $Q$ reaction quotient (solutes in $\text{M}$, gases in $\text{atm/bar}$) |
| **Nernst equation ($25\ ^\circ\text{C}$)** | $E_{\text{cell}} = E^\circ_{\text{cell}} - \dfrac{0.05916\text{ V}}{n}\log_{10} Q$ | Holds strictly at $T = 298.15\text{ K}$ |
| **Concentration cell ($25\ ^\circ\text{C}$)** | $E_{\text{cell}} = \dfrac{0.05916\text{ V}}{n}\log_{10}\!\left(\dfrac{[\text{M}^{n+}]_{\text{cathode}}}{[\text{M}^{n+}]_{\text{anode}}}\right)$ | $E^\circ_{\text{cell}} = 0\text{ V}$; dilute half-cell is anode |
| **Electric charge passed** | $Q = I t$ | $Q$ ($\text{C}$), $I$ ($\text{A}$), $t$ ($\text{s}$) |
| **Faraday's First Law** | $m = \eta_F \dfrac{M I t}{n F}$ | $m$ ($\text{g}$), $M$ ($\text{g/mol}$), $\eta_F$ current efficiency |
| **Faraday's Second Law (series)** | $\dfrac{m_1}{m_2} = \dfrac{M_1/n_1}{M_2/n_2}$ | $M_i/n_i$ chemical equivalent weight ($\text{g/eq}$) |
| **Sacrificial anode mass** | $m_{\text{req}} = \dfrac{M I t}{n F\,\eta_a\, u}$ | $\eta_a$ anode efficiency, $u$ utilization factor |
| **Ideal gas volume (electrolysis)** | $V = \dfrac{n_{\text{gas}} R T}{P}$ ($V_{\text{STP}} = 22.414\,n_{\text{gas}}\text{ L}$) | $R = 0.08206\text{ L}\cdot\text{atm/(mol}\cdot\text{K)}$, $T$ ($\text{K}$), $P$ ($\text{atm}$) |

---

## Appendix B. Board traps

1. **Applying Capote p. 480 ("Anode is positive, Cathode is negative") to galvanic cells.** That sign convention holds only for **electrolytic cells** connected to a DC source. In **galvanic cells**, the anode is $(-)$ and the cathode is $(+)$; only the reaction rule (**anode = oxidation, cathode = reduction**) is universal.
2. **Multiplying $E^\circ$ by stoichiometric coefficients.** Voltage is an intensive property ($\text{J/C}$); doubling a half-reaction leaves $E^\circ$ unchanged.
3. **Double-flipping the anode sign in $E^\circ_{\text{cell}}$.** Using $E^\circ_{\text{cathode}} - E^\circ_{\text{anode}}$ requires **reduction** potentials for both electrodes. If you first negate $E^\circ_{\text{anode}}$ to get $E^\circ_{\text{ox}}$, you must **add** $E^\circ_{\text{red}} + E^\circ_{\text{ox}}$.
4. **Saying "oxidation of the oxidizing agent occurs."** An oxidizing agent causes another substance to oxidize and is itself **reduced** (gains electrons).
5. **Omitting $\text{Fe}$ from Capote's Activity Series diagram (p. 496).** Capote omits $\text{Fe}$ between $\text{Zn}$ and $\text{Ni}$ on p. 496 despite using $\text{Fe} + \text{CuSO}_4 \to \text{FeSO}_4 + \text{Cu}$ on p. 497; $\text{Fe}$ sits between $\text{Zn}$ ($-0.76\text{ V}$) and $\text{Ni}$ ($-0.25\text{ V}$) at $E^\circ = -0.44\text{ V}$.
6. **Mixing $\ln Q$ with $0.05916$ or $\log_{10} Q$ with $RT/(nF)$.** The $0.05916\text{ V}$ factor already absorbs $2.302585\,RT/F$ at $298.15\text{ K}$ and pairs exclusively with base-$10$ $\log_{10} Q$.
7. **Using $0.05916\text{ V}$ at temperatures far from $25\ ^\circ\text{C}$.** At elevated temperatures (such as SOFCs or hot plating baths), compute $RT/(nF)\ln Q$ directly with $T$ in Kelvin.
8. **Including pure solids or liquid $\text{H}_2\text{O}$ in $Q$.** Electrode mass and surface area affect current capacity ($I$) and total $\text{Ah}$, never equilibrium voltage $E_{\text{cell}}$.
9. **Forgetting to convert minutes or hours to seconds in $Q = It$.** A time in minutes produces a $60\times$ error; a time in hours produces a $3600\times$ error.
10. **Using $n = 2$ instead of $n = 4$ for $\text{O}_2$ evolution in water electrolysis.** Forming $1\text{ mol }\text{O}_2$ from $\text{H}_2\text{O}$ transfers $4\text{ mol }e^-$ ($2\text{H}_2\text{O} \to \text{O}_2 + 4\text{H}^+ + 4e^-$) and produces half the gas volume of $\text{H}_2$.
11. **Multiplying by efficiency $\eta_a$ and utilization $u$ when sizing sacrificial anodes.** Inefficiency increases the installed mass required, so divide $m_{\text{theor}}$ by $(\eta_a\,u)$.
12. **Thinking dissolved $\text{CO}_2$ is harmless in boiler water.** Dissolved **$\text{O}_2$ and $\text{CO}_2$** act together to make water corrosive: $\text{CO}_2$ acidifies the water while $\text{O}_2$ drives cathodic depolarization to form iron oxides.

---

## Appendix C. Source index

| Source | Section / Page | Coverage in This Pack |
|---|---|---|
| MESL Roadmap (`MESL ROADMAP.md`) | Section 10.3, p. 554 | Oxidation numbers, half-reaction balancing in acidic and basic media (Section 1) |
| MESL Roadmap (`MESL ROADMAP.md`) | Section 10.3, p. 555 | Galvanic cells, anode/cathode, salt bridge, cell notation, $E^\circ$, Nernst equation, concentration cells (Sections 2–3) |
| MESL Roadmap (`MESL ROADMAP.md`) | Section 10.3, p. 556 | Electrolytic cells, Faraday's laws, electroplating, primary/secondary batteries, PEMFC and SOFC fuel cells (Section 4) |
| MESL Roadmap (`MESL ROADMAP.md`) | Section 10.3, p. 557 | Electrochemical rusting, differential aeration, Pourbaix diagrams, passivation, sacrificial anodes, ICCP (Section 5) |
| Capote & Mandawe Reviewer | Ch. 17, book p. 480 | Anode and cathode sign convention flagged against galvanic vs. electrolytic cells (Sections 2, 4, Appendix B) |
| Capote & Mandawe Reviewer | Ch. 17, book pp. 495–497 | Water electrolysis stoichiometry (Section 4); metal and halogen activity series and $\text{Fe}/\text{Cu}$ displacement (Section 2) |

[^capote-sign]: Capote and Mandawe (book p. 480) define the **anode** as the positive electrode and the **cathode** as the negative electrode. That polarity assignment holds for **electrolytic cells** (where an external DC source forces electrons away from the positive pole and into the negative pole), whereas in **galvanic (voltaic) cells** spontaneous oxidation makes the anode the **negative $(-)$** electrode and reduction makes the cathode the **positive $(+)$** electrode. In all electrochemical cells, the defining rule is reaction-based: **anode = site of oxidation**, **cathode = site of reduction**.
[^capote-fe]: Capote and Mandawe's schematic activity series (book p. 496) omits iron ($\text{Fe}$) between $\text{Zn}$ and $\text{Ni}$, yet worked examples 2 and 3 on book p. 497 directly test $\text{Fe}(s) + \text{CuSO}_4(aq) \to \text{FeSO}_4(aq) + \text{Cu}(s)$ and $\text{Cu}(s) + \text{FeSO}_4(aq) \to \text{no reaction}$. Standard electrochemistry places $\text{Fe}$ ($E^\circ = -0.44\text{ V}$) between $\text{Zn}$ ($-0.76\text{ V}$) and $\text{Ni}$ ($-0.25\text{ V}$).
