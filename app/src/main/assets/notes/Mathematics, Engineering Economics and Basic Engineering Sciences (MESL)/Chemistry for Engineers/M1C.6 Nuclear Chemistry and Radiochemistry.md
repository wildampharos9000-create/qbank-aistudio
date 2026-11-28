---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: Chemistry for Engineers
semester: 1st Year - 1st Semester
topic: "Chemistry"
subtopic:
  - "Atomic structure & elements"
board-subject: MESL
status: unread
sources:
  - "Chemistry for Engineers Curriculum Spine (Roadmap Section 10.4)"
  - "Capote & Mandawe, Power Plant Engineering Reviewer, Ch. 14 Nuclear Power Plant (pp. 573-575, cross-referenced via 9.13)"
tags:
  - Chemistry
  - Nuclear-chemistry
  - Radioactive-decay
  - Binding-energy
  - Nuclear-fission
---

# Nuclear Chemistry and Radiochemistry

> [!abstract] Overview
> - **Section 1 (Nuclear Stability, Elementary Particles, and Radioactive Decay Modes):** Reviews nuclide notation ${}^A_Z\text{X}$ and contrasts nuclear reactions against chemical reactions; summarizes the 12 Standard Model elementary fermions versus composite nucleons; maps the neutron-to-proton ($N/Z$) belt of stability, magic numbers, and instability above $Z = 82$; classifies $\alpha$, $\beta^-$, $\beta^+$, electron capture, and $\gamma$ emissions; balances nuclear equations; and explains artificial transmutation plus electromagnetic isotope separation via calutrons and isotrons (Worked Example 1).
> - **Section 2 (Kinetics of Radioactive Decay and Radiometric Dating):** Derives the first-order decay law $N(t) = N_0 e^{-\lambda t} = N_0 (1/2)^{t/t_{1/2}}$, activity $A = \lambda N$, and decay constant $\lambda = \ln 2 / t_{1/2}$, then applies them to medical/engineering isotope decay, carbon-14 dating ($t_{1/2} = 5730\text{ yr}$), and uranium-lead ($\text{U-Pb}$) geological dating using atom ratios (Worked Examples 2–3).
> - **Section 3 (Mass Defect, Nuclear Binding Energy, and Cross Sections):** Computes mass defect $\Delta m$ using atomic-mass bookkeeping to cancel orbital electron masses, converts mass to energy via $E = \Delta m c^2$ ($1\text{ u} = 931.494\text{ MeV}$), traces the binding energy per nucleon curve peaking at ${}^{56}\text{Fe}$ and ${}^{62}\text{Ni}$, and defines nuclear cross sections in barns ($\sigma_t = \sigma_a + \sigma_s$) across neutron scattering, absorption, and fission versus fusion (Worked Example 4).
> - **Section 4 (Nuclear Fission, Fusion, Reactors, and Radiation Units):** Analyzes ${}^{235}\text{U}$ induced fission, critical mass, multiplication factor $k_{\text{eff}}$, moderator and control-rod physics, deuterium-tritium ($\text{D-T}$) fusion, and radiation units ($\text{Bq}/\text{Ci}$, $\text{Gy}/\text{rad}$, $\text{Sv}/\text{rem}$) (Worked Examples 5–7).
> - **Section 5, Solving Guide, and Appendices:** Provides six folded self-checks, a 3-minute board solving guide, formula sheet (Appendix A), twelve board traps (Appendix B), and source mapping (Appendix C).

**Sources.** `MESL Roadmap, Section 10.4, pp. 561–563` (curriculum spine for radioactivity, decay kinetics, mass defect, nuclear binding energy, fission, fusion, and radiation units) and Capote & Mandawe, *Power Plant Engineering Reviewer*, Chapter 14: Nuclear Power Plant, pp. 573–575 (`Capote & Mandawe PPE, Ch. 14, pp. 573–575`, cross-referenced via [[P4C.13 Non-conventional and Nuclear Power Plants]]).

**How to read this pack.** Sections 1 and 4 combine classification with nuclear balancing and reactor physics, while Sections 2 and 3 are heavily quantitative. Work through Examples 1–7 step by step alongside the text, check your understanding against the six folded self-checks in Section 5, and use the 3-Minute Solving Guide to drill unit conversions and mass-defect bookkeeping under exam time pressure.

**Assumed background.** Subatomic particle properties, nuclide notation ${}^A_Z\text{X}$, isotopes, and the mole concept from [[M1C.1 Matter, Atomic Structure, Periodicity, and Chemical Bonding]]; integrated first-order rate laws from [[M1C.4 Chemical Kinetics, Equilibrium, and Acid-Base Chemistry]]; nuclear power plant hardware, Rankine steam cycles, and reactor types (PWR, BWR, gas-cooled, liquid-metal, and fast breeder reactors) from [[P4C.13 Non-conventional and Nuclear Power Plants]].

---

## 1. Nuclear Stability, Elementary Particles, and Radioactive Decay Modes

Ordinary chemical reactions rearrange valence electrons while leaving every atomic nucleus untouched. **Nuclear reactions** alter the composition or energy state of the nucleus itself, converting one element into another (**transmutation**) and releasing energies roughly $10^6$ times larger per mole than combustion or redox chemistry *(MESL Roadmap, Section 10.4, p. 561)*.

| Comparison Basis | Chemical Reaction | Nuclear Reaction |
|---|---|---|
| **Participants** | Valence (outer-shell) orbital electrons | Nucleons (protons and neutrons) in the nucleus |
| **Elemental identity** | Conserved ($Z$ never changes; atoms only rearrange) | Often changes ($Z$ shifts by transmutation) |
| **Isotope sensitivity** | Negligible (isotopes react almost identically) | Strong (depends on $A$ and $Z$, e.g., ${}^{235}\text{U}$ vs. ${}^{238}\text{U}$) |
| **Rate sensitivity** | Depends strongly on $T$, concentration, and catalysts | $\lambda$ is unaffected by temperature, pressure, or chemical bonding |
| **Typical energy scale** | $10^2\text{ to }10^3\text{ kJ/mol}$ ($\sim 1\text{–}10\text{ eV/atom}$) | $10^8\text{ to }10^{10}\text{ kJ/mol}$ ($\sim 1\text{–}200\text{ MeV/event}$) |

### 1.1 Nuclide notation and elementary fermions vs. nucleons

As established in [[M1C.1 Matter, Atomic Structure, Periodicity, and Chemical Bonding]], a specific nuclear species (**nuclide**) is written ${}^A_Z\text{X}$, where $Z$ is the **atomic number** (proton count), $N$ is the **neutron number**, and $A = Z + N$ is the **mass number** (total nucleon count).

> [!info] Standard Model Elementary Fermions vs. Nucleons
> In the Standard Model of particle physics, ordinary matter is composed of **12 true elementary fermions** (point-like spin-$1/2$ particles with no known substructure): **6 quarks** (up, down, charm, strange, top, bottom) and **6 leptons** (electron, muon, tau, plus their three neutrinos $\nu_e, \nu_\mu, \nu_\tau$). Protons ($uud$) and neutrons ($udd$) are **composite hadrons** built from three quarks bound by the strong nuclear force.
>
> *(Curriculum Spine 10.4; [[M1C.1 Matter, Atomic Structure, Periodicity, and Chemical Bonding]])*

> [!tip] Quick fact
> The number of true elementary matter particles (quarks and leptons combined) is **12** (6 quarks + 6 leptons). Nuclear binding arises from the **strong nuclear force** acting between nucleons, which is distinct from ionic, covalent, or metallic chemical bonds.

### 1.2 The belt of stability ($N/Z$ ratio) and magic numbers

Inside a nucleus, positively charged protons repel one another via the long-range **electrostatic (Coulomb) force**, while all nucleons attract their immediate neighbors via the short-range **strong nuclear force** (effective range $\sim 1\text{–}3\text{ fm}$). Because the strong force saturates across nearest neighbors while Coulomb repulsion grows roughly as $Z(Z-1)$, heavier nuclei require progressively more neutrons per proton to dilute electrostatic repulsion and stay bound *(MESL Roadmap, Section 10.4, p. 561)*.

![[chem-6-01-band-of-stability.png|520]]
*Nuclear belt of stability ($N$ vs. $Z$): light stable nuclides follow $N/Z \approx 1$, and the belt rises toward $N/Z \approx 1.54$ at ${}^{208}_{82}\text{Pb}$. Nuclides above the belt undergo $\beta^-$ decay, those below undergo $\beta^+$ or electron capture, and nuclides with $Z > 82$ decay predominantly by $\alpha$ emission.*

- **Light nuclei ($Z \le 20$):** Stable nuclides lie close to the $N = Z$ line ($N/Z \approx 1.0$, such as ${}^{12}_6\text{C}$, ${}^{16}_8\text{O}$, and ${}^{40}_{20}\text{Ca}$).
- **Intermediate and heavy nuclei ($20 < Z \le 82$):** The stable **belt (band) of stability** curves upward above $N = Z$; it reaches $N/Z \approx 1.15$ near ${}^{56}_{26}\text{Fe}$ ($30/26 = 1.154$) and $N/Z = 126/82 = 1.537$ at ${}^{208}_{82}\text{Pb}$.
- **Upper limit of stability ($Z > 82$):** Lead ($Z = 82$) is the heaviest element with truly stable isotopes. Every nuclide with $Z > 82$ is radioactive; beyond bismuth ($Z = 83$), short-range strong attraction can no longer permanently overcome long-range proton repulsion, so heavy nuclei undergo $\alpha$ decay (or decay chains ending at stable $\text{Pb}$ isotopes).[^bi209-stability]
- **Nuclear magic numbers and pairing:** Nuclei with **magic numbers** of protons or neutrons ($2, 8, 20, 28, 50, 82$, and $N = 126$) fill closed nuclear shells and exhibit exceptional stability. Nuclei that are magic in both $Z$ and $N$ are **doubly magic** (e.g., ${}^4_2\text{He}$, ${}^{16}_8\text{O}$, ${}^{40}_{20}\text{Ca}$, and ${}^{208}_{82}\text{Pb}$). Even-even nuclei (even $Z$, even $N$) account for more than half of all stable nuclides, whereas only four stable odd-odd nuclides exist (${}^2_1\text{H}, {}^6_3\text{Li}, {}^{10}_5\text{B}, {}^{14}_7\text{N}$).

### 1.3 Radioactive decay modes and balancing nuclear equations

An unstable nucleus spontaneously emits particles or photons to move toward the belt of stability. Every balanced nuclear equation obeys two conservation rules *(MESL Roadmap, Section 10.4, p. 561)*:

1. **Conservation of mass number ($A$):** $\sum A_{\text{reactants}} = \sum A_{\text{products}}$.
2. **Conservation of nuclear charge ($Z$):** $\sum Z_{\text{reactants}} = \sum Z_{\text{products}}$.

| Decay Mode | Emitted / Captured Particle | Nuclear Transformation | Shift on $N\text{–}Z$ Plot | Cause / Typical Region |
|---|---|---|---|---|
| **Alpha ($\alpha$)** | ${}^4_2\text{He}$ nucleus emitted | ${}^A_Z\text{X} \to {}^{A-4}_{Z-2}\text{Y} + {}^4_2\text{He}$ | $\Delta Z = -2,\ \Delta N = -2$ | Heavy nuclei ($Z > 82$); lowers mass rapidly |
| **Beta-minus ($\beta^-$)** | ${}^0_{-1}e$ (electron) + $\bar{\nu}_e$ emitted | $n \to p + e^- + \bar{\nu}_e$; ${}^A_Z\text{X} \to {}^A_{Z+1}\text{Y} + {}^0_{-1}e + \bar{\nu}_e$ | $\Delta Z = +1,\ \Delta N = -1$ | Above stability belt ($N/Z$ too high) |
| **Beta-plus ($\beta^+$, positron)** | ${}^0_{+1}e$ (positron) + $\nu_e$ emitted | $p \to n + e^+ + \nu_e$; ${}^A_Z\text{X} \to {}^A_{Z-1}\text{Y} + {}^0_{+1}e + \nu_e$ | $\Delta Z = -1,\ \Delta N = +1$ | Below stability belt ($N/Z$ too low; $\Delta M > 2m_e$) |
| **Electron capture (EC)** | Inner-shell ${}^0_{-1}e$ captured | $p + e^- \to n + \nu_e$; ${}^A_Z\text{X} + {}^0_{-1}e \to {}^A_{Z-1}\text{Y} + \nu_e$ | $\Delta Z = -1,\ \Delta N = +1$ | Below belt when $\Delta M < 2m_e$ (or high $Z$) |
| **Gamma ($\gamma$)** | ${}^0_0\gamma$ high-energy photon | ${}^A_Z\text{X}^* \to {}^A_Z\text{X} + {}^0_0\gamma$ | $\Delta Z = 0,\ \Delta N = 0$ | De-excitation of an excited nuclear state |

*(MESL Roadmap, Section 10.4, p. 561)*

> [!tip] Quick fact
> In $\beta^+$ decay and electron capture, the daughter nuclide has the **same daughter $(Z-1, A)$**, but $\beta^+$ emission is energetically possible only if the parent-to-daughter atomic mass difference exceeds $2m_e c^2 = 1.022\text{ MeV}$; when the energy gap is smaller, electron capture is the only allowed path.

### 1.4 Artificial transmutation and electromagnetic isotope separation

> [!info] Atomic Transmutation
> **Atomic transmutation** is the conversion of an atom of one element into an atom of a different element with a different atomic number and mass. It occurs spontaneously during $\alpha$ and $\beta$ radioactive decay, or artificially when a target nucleus is bombarded with neutrons, protons, deuterons, or $\alpha$ particles in a reactor or particle accelerator.
>
> *(MESL Roadmap, Section 10.4, p. 561)*

In 1919, Ernest Rutherford achieved the first artificial transmutation by bombarding nitrogen gas with alpha particles:

$${}^{14}_7\text{N} + {}^4_2\text{He} \to {}^{17}_8\text{O} + {}^1_1\text{p}$$

Reactor control materials and medical radioisotope production rely on neutron-induced transmutation, such as boron-10 absorbing a thermal neutron to yield lithium-7 and an alpha particle:

$${}^{10}_5\text{B} + {}^1_0\text{n} \to {}^7_3\text{Li} + {}^4_2\text{He}$$

Because isotopes of the same element have identical $Z$ and virtually identical chemical behavior, chemical separation cannot isolate fissile ${}^{235}\text{U}$ from ${}^{238}\text{U}$. Physical separation exploits small mass differences:

> [!info] Electromagnetic Isotope Separation (Calutron and Isotron)
> **Electromagnetic isotope separators** ionize a sample, accelerate the ions through a fixed electric potential, and sort them by mass-to-charge ratio ($m/q$). A **calutron** bends the ion beam in a uniform magnetic field ($r = mv/(qB)$), collecting lighter ${}^{235}\text{U}^+$ on a tighter radius than ${}^{238}\text{U}^+$. An **isotron** performs electrical sorting of ions using synchronized pulsed/alternating electric fields (time-of-flight velocity sorting) rather than a large sector magnet.

> [!example] Worked Example 1. Balancing Nuclear Decay and Artificial Transmutation Equations
> *(Board-format nuclear balancing example aligned to MESL Roadmap, Section 10.4, p. 561)*
>
> Identify the missing nuclide or particle in each nuclear process:
> (a) Alpha decay of uranium-238: ${}^{238}_{92}\text{U} \to \text{X} + {}^4_2\text{He}$
> (b) Beta-minus decay of the thorium daughter from part (a): ${}^{234}_{90}\text{Th} \to \text{Y} + {}^0_{-1}e + \bar{\nu}_e$
> (c) Positron ($\beta^+$) emission of fluorine-18 and electron capture of beryllium-7: ${}^{18}_9\text{F} \to \text{Z}_1 + {}^0_{+1}e + \nu_e$ and ${}^7_4\text{Be} + {}^0_{-1}e \to \text{Z}_2 + \nu_e$
> (d) Artificial transmutation of aluminum-27 by alpha bombardment: ${}^{27}_{13}\text{Al} + {}^4_2\text{He} \to {}^{30}_{15}\text{P} + \text{W}$
>
> **Basis:** Conserve mass number ($\sum A$) and nuclear charge ($\sum Z$) on both sides of each arrow; neutrinos carry $A = 0, Z = 0$.
>
> **Step 1. Solve part (a) ($\alpha$ decay of ${}^{238}_{92}\text{U}$).**
> $$A_X = 238 - 4 = 234$$
> $$Z_X = 92 - 2 = 90 \implies \text{element } \text{Th} \text{ (thorium)}$$
> Balanced equation: ${}^{238}_{92}\text{U} \to {}^{234}_{90}\text{Th} + {}^4_2\text{He}$.
>
> **Step 2. Solve part (b) ($\beta^-$ decay of ${}^{234}_{90}\text{Th}$).**
> $$A_Y = 234 - 0 = 234$$
> $$Z_Y = 90 - (-1) = 91 \implies \text{element } \text{Pa} \text{ (protactinium)}$$
> Balanced equation: ${}^{234}_{90}\text{Th} \to {}^{234}_{91}\text{Pa} + {}^0_{-1}e + \bar{\nu}_e$.
>
> **Step 3. Solve part (c) ($\beta^+$ decay and electron capture).**
> For ${}^{18}_9\text{F}$ ($\beta^+$): $A_{Z_1} = 18 - 0 = 18$, $Z_{Z_1} = 9 - (+1) = 8 \implies {}^{18}_8\text{O}$.
> For ${}^7_4\text{Be}$ (EC): $A_{Z_2} = 7 + 0 = 7$, $Z_{Z_2} = 4 + (-1) = 3 \implies {}^7_3\text{Li}$.
>
> **Step 4. Solve part (d) (artificial transmutation of ${}^{27}_{13}\text{Al}$).**
> $$A_W = (27 + 4) - 30 = 1$$
> $$Z_W = (13 + 2) - 15 = 0 \implies {}^1_0\text{n} \text{ (neutron)}$$
> Balanced equation: ${}^{27}_{13}\text{Al} + {}^4_2\text{He} \to {}^{30}_{15}\text{P} + {}^1_0\text{n}$.
>
> > [!success] Answer
> > (a) ${}^{234}_{90}\text{Th}$; (b) ${}^{234}_{91}\text{Pa}$; (c) ${}^{18}_8\text{O}$ and ${}^7_3\text{Li}$; (d) ${}^1_0\text{n}$ (one neutron).

---

## 2. Kinetics of Radioactive Decay and Radiometric Dating

Every radioactive decay process follows **first-order kinetics** regardless of temperature, pressure, or chemical state, because nuclear energy barriers ($\sim\text{MeV}$) vastly exceed thermal molecular energies ($\sim 0.025\text{ eV}$) *(MESL Roadmap, Section 10.4, p. 562; [[M1C.4 Chemical Kinetics, Equilibrium, and Acid-Base Chemistry]])*.

### 2.1 First-order decay law, activity, and half-life

> [!info] Decay Constant ($\lambda$), Activity ($A$), and Half-Life ($t_{1/2}$)
> - **Decay constant ($\lambda$):** the probability per unit time that a given nucleus decays (units: $\text{s}^{-1}, \text{day}^{-1}, \text{yr}^{-1}$).
> - **Activity ($A$):** the instantaneous disintegration rate of a radioactive sample, directly proportional to the number of undecayed nuclei $N$:
> $$A = -\frac{dN}{dt} = \lambda N$$
> - **Half-life ($t_{1/2}$):** the constant time interval required for half of any initial number of radioactive nuclei $N_0$ (or mass $m_0$, or activity $A_0$) to decay.
>
> *(MESL Roadmap, Section 10.4, p. 562)*

Separating variables in $-dN/dt = \lambda N$ and integrating from $N_0$ at $t = 0$ to $N(t)$ at time $t$ gives the exponential decay law, its linearized form, and the half-life identity:

$$N(t) = N_0 e^{-\lambda t} \qquad \iff \qquad \ln\!\left(\frac{N_0}{N(t)}\right) = \lambda t$$

Setting $N(t_{1/2}) = N_0/2$ links $\lambda$ and $t_{1/2}$ directly:

$$\lambda t_{1/2} = \ln 2 \approx 0.69315 \implies \lambda = \frac{\ln 2}{t_{1/2}}, \qquad t_{1/2} = \frac{\ln 2}{\lambda}$$

Substituting $\lambda = (\ln 2)/t_{1/2}$ into $e^{-\lambda t}$ yields the convenient half-life power form, which applies identically to nucleus count $N$, undecayed isotope mass $m$, and sample activity $A = \lambda N$:

$$\frac{N(t)}{N_0} = \frac{m(t)}{m_0} = \frac{A(t)}{A_0} = e^{-\lambda t} = \left(\frac{1}{2}\right)^{t/t_{1/2}}$$

![[chem-6-02-radioactive-decay-curve.png|520]]
*First-order radioactive decay: exponential fraction remaining $N/N_0 = (1/2)^{t/t_{1/2}}$ versus daughter accumulation (left) and linearized semi-log plot $\ln(A/A_0) = -\lambda t$ for $^{14}\text{C}$ dating (right).*

> [!tip] Quick fact
> For a pure first-order radioactive nuclide, **half-life $t_{1/2}$ is constant**: after $n$ half-lives, exactly $(1/2)^n$ of the parent remains ($50\%$ at $1\,t_{1/2}$, $25\%$ at $2\,t_{1/2}$, $12.5\%$ at $3\,t_{1/2}$, $6.25\%$ at $4\,t_{1/2}$). Mean lifetime is $\tau = 1/\lambda = t_{1/2}/\ln 2 \approx 1.4427\,t_{1/2}$.

> [!example] Worked Example 2. Half-Life, Decay Constant, Remaining Mass, and Activity of ${}^{131}\text{I}$
> *(Board-format decay kinetics example aligned to MESL Roadmap, Section 10.4, p. 562)*
>
> A medical sample contains $m_0 = 20.0\text{ mg}$ of iodine-131 (${}^{131}_{53}\text{I}$, $t_{1/2} = 8.02\text{ days}$, isotopic molar mass $M = 130.91\text{ g/mol}$). Calculate (a) the decay constant $\lambda$ in $\text{day}^{-1}$ and $\text{s}^{-1}$, (b) the remaining mass after $24.06\text{ days}$ and after $30.0\text{ days}$, (c) the initial activity $A_0$ in $\text{Bq}$ and $\text{Ci}$ ($1\text{ Ci} = 3.7 \times 10^{10}\text{ Bq}$), and (d) the time required for the activity to drop to $1.0\%$ of $A_0$.
>
> **Basis:** Pure first-order decay; $N_A = 6.0221 \times 10^{23}\text{ mol}^{-1}$; $1\text{ day} = 86{,}400\text{ s}$.
>
> **Step 1. Compute decay constant $\lambda$ (Part a).**
> $$\lambda = \frac{\ln 2}{t_{1/2}} = \frac{0.69315}{8.02\text{ days}} = 0.086427\text{ day}^{-1}$$
> $$\lambda_s = \frac{0.69315}{(8.02\text{ days})(86{,}400\text{ s/day})} = \frac{0.69315}{692{,}928\text{ s}} = 1.0003 \times 10^{-6}\text{ s}^{-1}$$
>
> **Step 2. Compute remaining mass at $t = 24.06\text{ days}$ and $t = 30.0\text{ days}$ (Part b).**
> At $t = 24.06\text{ days}$, $n = \frac{24.06\text{ days}}{8.02\text{ days}} = 3.000$ half-lives:
> $$m(24.06\text{ d}) = (20.0\text{ mg})\left(\frac{1}{2}\right)^3 = \frac{20.0\text{ mg}}{8} = 2.50\text{ mg}$$
> At $t = 30.0\text{ days}$:
> $$m(30.0\text{ d}) = (20.0\text{ mg})\,e^{-(0.086427\text{ day}^{-1})(30.0\text{ days})} = (20.0\text{ mg})(0.07481) = 1.496\text{ mg}$$
>
> **Step 3. Find initial number of nuclei $N_0$ and initial activity $A_0$ (Part c).**
> $$N_0 = \frac{m_0}{M} N_A = \frac{20.0 \times 10^{-3}\text{ g}}{130.91\text{ g/mol}}\left(6.0221 \times 10^{23}\text{ nuclei/mol}\right) = 9.2007 \times 10^{19}\text{ nuclei}$$
> $$A_0 = \lambda_s N_0 = \left(1.0003 \times 10^{-6}\text{ s}^{-1}\right)\left(9.2007 \times 10^{19}\right) = 9.204 \times 10^{13}\text{ Bq}$$
> $$A_0\text{ (in Ci)} = \frac{9.204 \times 10^{13}\text{ Bq}}{3.7 \times 10^{10}\text{ Bq/Ci}} = 2{,}487\text{ Ci}$$
>
> **Step 4. Solve for time to reach $A/A_0 = 0.010$ (Part d).**
> $$t = \frac{\ln(A_0/A)}{\lambda} = \frac{\ln(1/0.010)}{0.086427\text{ day}^{-1}} = \frac{4.60517}{0.086427\text{ day}^{-1}} = 53.28\text{ days}$$
>
> > [!success] Answer
> > (a) $\lambda = 0.08643\text{ day}^{-1} = 1.000 \times 10^{-6}\text{ s}^{-1}$; (b) $2.50\text{ mg}$ at $24.06\text{ days}$, $1.50\text{ mg}$ at $30.0\text{ days}$; (c) $A_0 = 9.20 \times 10^{13}\text{ Bq} = 2{,}490\text{ Ci}$; (d) $t = 53.3\text{ days}$ ($\approx 6.64$ half-lives).

### 2.2 Radiometric dating ($^{14}\text{C}$ and $\text{U-Pb}$)

Radiometric dating uses a long-lived radioisotope as a clock by comparing the surviving parent quantity against either its initial equilibrium value or the accumulated stable daughter nuclide *(MESL Roadmap, Section 10.4, p. 562)*.

1. **Carbon-14 dating ($t_{1/2} = 5730\text{ yr}$):** Cosmic-ray neutrons convert atmospheric ${}^{14}_7\text{N}$ into radioactive ${}^{14}_6\text{C}$ (${}^{14}_7\text{N} + {}^1_0\text{n} \to {}^{14}_6\text{C} + {}^1_1\text{p}$). Living organisms exchange $\text{CO}_2$ with the atmosphere and maintain a nearly steady specific activity $A_0 \approx 15.3\text{ disintegrations}/(\text{min}\cdot\text{g C})$. Once an organism dies, intake stops and ${}^{14}\text{C}$ undergoes $\beta^-$ decay (${}^{14}_6\text{C} \to {}^{14}_7\text{N} + {}^0_{-1}e + \bar{\nu}_e$), giving age:
   $$t = \frac{t_{1/2}}{\ln 2}\ln\!\left(\frac{A_0}{A(t)}\right)$$
   Because activity falls below $0.2\%$ of $A_0$ after $\sim 9$ half-lives, radiocarbon dating is effective up to roughly $50{,}000\text{ yr}$.
2. **Uranium-lead ($\text{U-Pb}$) dating (${}^{238}\text{U} \to {}^{206}\text{Pb}$, $t_{1/2} = 4.468 \times 10^9\text{ yr}$):** For igneous rocks and minerals such as zircon ($\text{ZrSiO}_4$), which rejects lead upon crystallization, every radiogenic ${}^{206}\text{Pb}$ atom formed came from one decayed ${}^{238}\text{U}$ atom. Thus $N_0 = N_{\text{U}} + N_{\text{Pb}}$ (atom counts, **not** raw masses), giving:
   $$t = \frac{1}{\lambda}\ln\!\left(1 + \frac{N_{\text{Pb}}}{N_{\text{U}}}\right) = \frac{t_{1/2}}{\ln 2}\ln\!\left(1 + \frac{m_{\text{Pb}}/M_{\text{Pb}}}{m_{\text{U}}/M_{\text{U}}}\right)$$

> [!warning] Authority & Trap Flag: Atom Ratio vs. Mass Ratio in U-Pb Dating
> Each ${}^{238}\text{U}$ atom ($238.05\text{ g/mol}$) decays via $8\,\alpha$ and $6\,\beta^-$ steps into one ${}^{206}\text{Pb}$ atom ($205.97\text{ g/mol}$) and sheds $32\text{ u}$ of mass as helium nuclei. Plugging raw mass ratio $m_{\text{Pb}}/m_{\text{U}}$ directly into $\ln(1 + N_{\text{Pb}}/N_{\text{U}})$ underestimates the rock's age because $205.97 < 238.05$[^upb-mass-ratio]. Always convert masses to **moles (or atom counts)** first.

> [!example] Worked Example 3. Radiometric Dating with ${}^{14}\text{C}$ and ${}^{238}\text{U}\text{–}{}^{206}\text{Pb}$
> *(Board-format radiometric dating example aligned to MESL Roadmap, Section 10.4, p. 562)*
>
> (a) Charcoal recovered from an ancient hearth gives a specific ${}^{14}\text{C}$ activity of $10.2\text{ disintegrations}/(\text{min}\cdot\text{g C})$, while modern living wood gives $15.3\text{ disintegrations}/(\text{min}\cdot\text{g C})$. Find the age of the charcoal ($t_{1/2} = 5730\text{ yr}$).
> (b) A zircon crystal contains $1.20\text{ mg}$ of ${}^{238}\text{U}$ ($M = 238.05\text{ g/mol}$) and $0.350\text{ mg}$ of radiogenic ${}^{206}\text{Pb}$ ($M = 205.97\text{ g/mol}$). Assuming zero initial ${}^{206}\text{Pb}$ and a closed system, find the age of the crystal ($t_{1/2} = 4.468 \times 10^9\text{ yr}$).
>
> **Basis:** Closed-system first-order decay; convert masses in part (b) to moles before taking the daughter-to-parent ratio.
>
> **Step 1. Solve part (a) (${}^{14}\text{C}$ dating).**
> $$\lambda_{14} = \frac{\ln 2}{5730\text{ yr}} = 1.20968 \times 10^{-4}\text{ yr}^{-1}$$
> $$t = \frac{\ln(A_0/A)}{\lambda_{14}} = \frac{\ln(15.3 / 10.2)}{1.20968 \times 10^{-4}\text{ yr}^{-1}} = \frac{0.40547}{1.20968 \times 10^{-4}\text{ yr}^{-1}} = 3{,}352\text{ yr}$$
>
> **Step 2. Compute mole (atom) ratio $N_{\text{Pb}}/N_{\text{U}}$ in part (b).**
> $$\frac{N_{\text{Pb}}}{N_{\text{U}}} = \frac{m_{\text{Pb}}/M_{\text{Pb}}}{m_{\text{U}}/M_{\text{U}}} = \frac{0.350\text{ mg} / 205.97\text{ g/mol}}{1.20\text{ mg} / 238.05\text{ g/mol}} = \frac{1.6993 \times 10^{-3}}{5.0410 \times 10^{-3}} = 0.33709$$
>
> **Step 3. Solve for crystal age $t$ (Part b).**
> $$\lambda_{238} = \frac{\ln 2}{4.468 \times 10^9\text{ yr}} = 1.55136 \times 10^{-10}\text{ yr}^{-1}$$
> $$t = \frac{\ln(1 + 0.33709)}{1.55136 \times 10^{-10}\text{ yr}^{-1}} = \frac{0.29050}{1.55136 \times 10^{-10}\text{ yr}^{-1}} = 1.873 \times 10^9\text{ yr}$$
>
> > [!success] Answer
> > (a) The charcoal is **$3{,}350\text{ yr}$ old** ($3{,}352\text{ yr}$); (b) the zircon crystal is **$1.87 \times 10^9\text{ yr}$ ($1.87\text{ Gyr}$) old**.

---

## 3. Mass Defect, Nuclear Binding Energy, and Cross Sections

### 3.1 Mass defect and atomic-mass bookkeeping

Every bound nucleus weighs slightly less than the sum of its separated constituent nucleons. That difference is the **mass defect** ($\Delta m$), which represents the mass equivalent of the nuclear **binding energy** ($BE$) released when free protons and neutrons assemble into a nucleus *(MESL Roadmap, Section 10.4, p. 563)*.

> [!info] Mass Defect ($\Delta m$) and Nuclear Binding Energy ($BE$)
> - **Nuclear-mass form:**
> $$\Delta m = Z m_p + N m_n - m_{\text{nucleus}}$$
> - **Atomic-mass form (standard for tables):** Because mass tables list **neutral atomic masses** ($M_{\text{atom}} \approx m_{\text{nucleus}} + Z m_e$) rather than bare nuclear masses, substitute $m({}^1_1\text{H}) = m_p + m_e$ so the $Z$ electron masses cancel automatically:
> $$\Delta m = Z m({}^1_1\text{H}) + N m_n - M_{\text{atom}}$$
> - **Einstein mass-energy equivalence:**
> $$BE = \Delta m\,c^2, \qquad 1\text{ u} = 1.66054 \times 10^{-27}\text{ kg} \equiv 931.494\text{ MeV}$$
>
> *(MESL Roadmap, Section 10.4, p. 563; CODATA 2018 constants)*

Check that electron cancellation explicitly: $Z m({}^1_1\text{H}) + N m_n - M_{\text{atom}} = Z(m_p + m_e) + N m_n - (m_{\text{nucleus}} + Z m_e) = Z m_p + N m_n - m_{\text{nucleus}}$ (the $13.6\text{ eV}$ atomic electron binding energy is smaller than $10^{-5}\text{ MeV}$ and negligible). Using bare proton mass $m_p = 1.007276\text{ u}$ against a neutral atomic mass $M_{\text{atom}}$ introduces a false error of $Z m_e$, which reaches $0.050\text{ u}$ ($\approx 47\text{ MeV}$) for uranium!

| Reference Particle / Nuclide | Symbol | Exact Atomic or Particle Mass ($\text{u}$) | Notes |
|---|---|---|---|
| **Electron** | $e^-$ (${}^0_{-1}e$) | $0.0005486$ | Included in $M_{\text{atom}}$ |
| **Bare proton** | $p^+$ (${}^1_1\text{p}$) | $1.007276$ | Use ONLY with bare nuclear mass |
| **Protium atom** | ${}^1_1\text{H}$ | $1.007825$ | Use with tabulated neutral $M_{\text{atom}}$ |
| **Neutron** | $n^0$ (${}^1_0\text{n}$) | $1.008665$ | Uncharged; same in nuclear/atomic sums |

### 3.2 Binding energy per nucleon ($BE/A$)

Dividing total binding energy $BE$ by mass number $A$ gives the **binding energy per nucleon** ($BE/A$), the direct measure of nuclear stability. Plotting $BE/A$ against $A$ explains why both fusion and fission release nuclear energy *(MESL Roadmap, Section 10.4, p. 563)*:

![[chem-6-03-binding-energy-curve.png|520]]
*Binding energy per nucleon ($BE/A$) versus mass number $A$. Stability peaks around ${}^{56}\text{Fe}$ ($8.79\text{ MeV}$) and ${}^{62}\text{Ni}$ ($8.795\text{ MeV}$). Combining light nuclei (fusion) or splitting heavy nuclei (fission) moves products upward on the curve and releases the binding-energy difference.*

- **Light region ($A < 56$):** $BE/A$ rises steeply from $1.11\text{ MeV}$ in deuterium (${}^2\text{H}$) to a sharp local peak at doubly magic ${}^4\text{He}$ ($7.07\text{ MeV}$). Combining light nuclei (**fusion**) climbs this steep slope and releases several $\text{MeV}$ per nucleon.
- **Peak region ($A \approx 56\text{–}62$):** The most tightly bound nuclides are ${}^{62}\text{Ni}$ ($8.795\text{ MeV/nucleon}$) and ${}^{56}\text{Fe}$ ($8.790\text{ MeV/nucleon}$), with ${}^{58}\text{Fe}$ also at $8.792\text{ MeV/nucleon}$. Neither fission nor fusion of iron-group nuclei is exothermic.
- **Heavy region ($A > 62$):** Growing Coulomb repulsion among protons gradually lowers $BE/A$ to $7.59\text{ MeV/nucleon}$ at ${}^{235}\text{U}$. Splitting a heavy nucleus (**fission**) into fragments near $A \approx 90\text{–}140$ ($BE/A \approx 8.4\text{–}8.7\text{ MeV/nucleon}$) increases $BE/A$ by roughly $0.85\text{–}0.90\text{ MeV/nucleon}$ and releases $\sim 200\text{ MeV}$ per fission event.

> [!example] Worked Example 4. Mass Defect and Binding Energy per Nucleon of ${}^4_2\text{He}$ and ${}^{56}_{26}\text{Fe}$
> *(Board-format binding energy example aligned to MESL Roadmap, Section 10.4, p. 563)*
>
> Given neutral atomic masses $M({}^4_2\text{He}) = 4.002603\text{ u}$ and $M({}^{56}_{26}\text{Fe}) = 55.934938\text{ u}$, along with $m({}^1_1\text{H}) = 1.007825\text{ u}$, $m_n = 1.008665\text{ u}$, and $1\text{ u} = 931.494\text{ MeV}$, calculate the mass defect $\Delta m$, total binding energy $BE$, and binding energy per nucleon $BE/A$ for (a) helium-4 and (b) iron-56.
>
> **Basis:** Neutral atomic masses are given, so use $\Delta m = Z m({}^1_1\text{H}) + N m_n - M_{\text{atom}}$ so orbital electron masses cancel.
>
> **Step 1. Compute mass defect and binding energy of ${}^4_2\text{He}$ ($Z = 2, N = 2, A = 4$).**
> $$\Delta m_{\text{He}} = 2(1.007825\text{ u}) + 2(1.008665\text{ u}) - 4.002603\text{ u} = 4.032980\text{ u} - 4.002603\text{ u} = 0.030377\text{ u}$$
> $$\Delta m_{\text{He}}\text{ (kg)} = (0.030377\text{ u})\left(1.66054 \times 10^{-27}\text{ kg/u}\right) = 5.0442 \times 10^{-29}\text{ kg}$$
> $$BE_{\text{He}} = (0.030377\text{ u})(931.494\text{ MeV/u}) = 28.296\text{ MeV}$$
> $$\left(\frac{BE}{A}\right)_{\text{He}} = \frac{28.296\text{ MeV}}{4\text{ nucleons}} = 7.074\text{ MeV/nucleon}$$
>
> **Step 2. Compute mass defect and binding energy of ${}^{56}_{26}\text{Fe}$ ($Z = 26, N = 30, A = 56$).**
> $$\Delta m_{\text{Fe}} = 26(1.007825\text{ u}) + 30(1.008665\text{ u}) - 55.934938\text{ u}$$
> $$\Delta m_{\text{Fe}} = 26.203450\text{ u} + 30.259950\text{ u} - 55.934938\text{ u} = 0.528462\text{ u}$$
> $$BE_{\text{Fe}} = (0.528462\text{ u})(931.494\text{ MeV/u}) = 492.259\text{ MeV}$$
> $$\left(\frac{BE}{A}\right)_{\text{Fe}} = \frac{492.259\text{ MeV}}{56\text{ nucleons}} = 8.790\text{ MeV/nucleon}$$
>
> > [!success] Answer
> > (a) ${}^4_2\text{He}$: $\Delta m = 0.030377\text{ u}$ ($5.044 \times 10^{-29}\text{ kg}$), $BE = 28.30\text{ MeV}$, $BE/A = 7.074\text{ MeV/nucleon}$.
> > (b) ${}^{56}_{26}\text{Fe}$: $\Delta m = 0.52846\text{ u}$, $BE = 492.3\text{ MeV}$, $BE/A = 8.790\text{ MeV/nucleon}$.

### 3.3 Nuclear cross sections and neutron interactions

When a moving particle (such as a neutron) passes through target matter, the probability of a specific nuclear reaction does not equal the nucleus's geometric cross-sectional area $\pi R^2$; it depends on quantum wave mechanics, incident neutron energy, and nuclear resonances. Engineers express that effective target area as a **nuclear cross section** ($\sigma$).

> [!info] Nuclear Cross Section ($\sigma$) and Barn ($\text{b}$)
> **Nuclear cross section** ($\sigma$) is the effective target area presented by a single target nucleus (or atom) to an incident moving particle for a specified interaction.
>
> Formula: $\sigma_t = \sigma_a + \sigma_s$
>
> Units: $\text{m}^2$ or **barn ($\text{b}$)**, where $1\text{ b} = 10^{-28}\text{ m}^2 = 10^{-24}\text{ cm}^2$.
>
> *(Standard nuclear engineering definition; Curriculum Spine 10.4)*

The **total cross section** ($\sigma_t$) is the sum of two main channels:

1. **Scattering cross section ($\sigma_s$):** neutrons bounce off target nuclei (elastic or inelastic scattering), change direction, and lose kinetic energy; this collision process is how a **moderator** thermalizes fast neutrons.
2. **Absorption cross section ($\sigma_a$):** neutrons are captured by the target nucleus. Absorption governs whether a material is a **neutron absorber (poison)** (control rods: ${}^{10}\text{B}$ has $\sigma_a \approx 3840\text{ b}$ and ${}^{113}\text{Cd}$ has $\sigma_a \approx 20{,}600\text{ b}$ for thermal neutrons), undergoes **radiative capture** ($n,\gamma$), or triggers **fission** ($\sigma_f$ in ${}^{235}\text{U}$, where $\sigma_f \approx 585\text{ b}$ for $0.025\text{ eV}$ thermal neutrons versus $\sim 1\text{ b}$ for fast neutrons).

> [!tip] Quick fact
> **Neutron interaction scope:** Neutron interactions with a target nucleus include **scattering** (elastic/inelastic), **absorption/capture**, and **fission**. **Nuclear fusion is NOT a neutron interaction**; fusion requires overcoming electrostatic repulsion between two positively charged light nuclei.

---

## 4. Nuclear Fission, Fusion, Reactors, and Radiation Units

### 4.1 Induced fission and chain reactions

While some transuranic nuclides undergo rare spontaneous fission, power reactors rely on **induced fission** of fissile ${}^{235}_{92}\text{U}$ (or ${}^{239}_{94}\text{Pu}$) triggered by absorbing a slow (**thermal**, $\sim 0.025\text{ eV}$) neutron *(MESL Roadmap, Section 10.4, p. 563; Capote & Mandawe PPE, Ch. 14, pp. 573–574)*. Absorbing the neutron forms an excited compound nucleus ${}^{236}_{92}\text{U}^*$ that splits within $\sim 10^{-14}\text{ s}$ into two unequal fission fragments plus $2$ to $3$ prompt fast neutrons ($\sim 2\text{ MeV}$ each):

$${}^{235}_{92}\text{U} + {}^1_0\text{n} \to {}^{236}_{92}\text{U}^* \to {}^{141}_{56}\text{Ba} + {}^{92}_{36}\text{Kr} + 3\,{}^1_0\text{n} + Q$$

Across all fission product pairs, one ${}^{235}\text{U}$ fission releases an average of $\sim 200\text{ MeV}$ ($\sim 173\text{ MeV}$ in immediate kinetic energy and prompt $\gamma$/neutrons, plus $\sim 27\text{ MeV}$ from subsequent $\beta/\gamma$ decay of radioactive fission products and capture $\gamma$ rays) and an average of $\nu \approx 2.43$ prompt neutrons.[^fission-q-total]

![[chem-6-04-fission-chain-reaction.png|520]]
*Induced $^{235}\text{U}$ fission chain reaction: a thermal neutron splits $^{235}\text{U}$ via $^{236}\text{U}^*$, releasing fission fragments, $\sim 200\text{ MeV}$, and fast neutrons that are absorbed by control rods ($\text{B}/\text{Cd}$), lost/captured by $^{238}\text{U}$, or slowed by a moderator ($\text{H}_2\text{O}/\text{D}_2\text{O}/\text{C}$) to sustain $k_{\text{eff}} = 1$.*

Whether a fission chain reaction dies out, runs steadily, or escalates depends on **critical mass** (the minimum mass and geometry of fissile material for which neutron production balances neutron leakage and non-fission absorption) and the **effective multiplication factor** ($k_{\text{eff}}$):

$$k_{\text{eff}} = \frac{\text{neutrons inducing fission in generation } (i+1)}{\text{neutrons inducing fission in generation } i}$$

- **$k_{\text{eff}} < 1$ (Subcritical):** neutron population decays exponentially; chain reaction cannot self-sustain.
- **$k_{\text{eff}} = 1$ (Critical):** exactly one neutron from each fission triggers a subsequent fission; reactor thermal power stays constant.
- **$k_{\text{eff}} > 1$ (Supercritical):** neutron population and thermal power grow exponentially (controlled startup, or prompt-critical weapon excursion if uncontrolled).

### 4.2 Reactor core chemistry and physics

In a nuclear power plant, the reactor replaces the fossil-fuel boiler furnace while the balance of plant operates on a Rankine steam cycle *(Capote & Mandawe PPE, Ch. 14, p. 573)*. Four core materials control nuclear chemistry and neutron physics inside the vessel *(Capote & Mandawe PPE, Ch. 14, pp. 573–575)*:

1. **Nuclear fuel:** Sintered $\text{UO}_2$ ceramic pellets are typically enriched to $3\text{–}5\%\ {}^{235}\text{U}$ for light-water reactors (natural uranium contains only $0.72\%\ {}^{235}\text{U}$ and $99.27\%\ {}^{238}\text{U}$). Fertile ${}^{238}\text{U}$ is not fissile by thermal neutrons, but neutron capture converts it to fissile plutonium-239 (${}^{238}_{92}\text{U} + n \to {}^{239}_{92}\text{U} \xrightarrow{\beta^-} {}^{239}_{93}\text{Np} \xrightarrow{\beta^-} {}^{239}_{94}\text{Pu}$).
2. **Moderator:** A low-mass, low-absorption material slows $\sim 2\text{ MeV}$ fast neutrons down to $\sim 0.025\text{ eV}$ thermal energies via elastic collisions, where the ${}^{235}\text{U}$ fission cross section is large. Common moderators are **light water ($\text{H}_2\text{O}$)**, **heavy water ($\text{D}_2\text{O}$)** (low enough $\sigma_a$ to allow unenriched natural uranium fuel), **graphite ($\text{C}$)**, and **beryllium ($\text{Be}$)**.[^mod-913] Fast breeder reactors omit the moderator altogether and run on fast neutrons *(Capote & Mandawe PPE, Ch. 14, p. 574)*.
3. **Control rods:** Movable rods of high-absorption-cross-section elements (**boron $\text{B}$**, **cadmium $\text{Cd}$**, or **hafnium $\text{Hf}$**) insert into the core to absorb surplus neutrons and hold $k_{\text{eff}} = 1.00$ *(Capote & Mandawe PPE, Ch. 14, p. 573)*.
4. **Coolant and shielding:** Pressurized water ($\text{H}_2\text{O}$ in PWRs at $\sim 15\text{ MPa}$ with no core boiling; boiling $\text{H}_2\text{O}$ in BWRs at $\sim 7\text{ MPa}$), $\text{CO}_2/\text{He}$ gas, or liquid sodium removes fission heat, while a steel thermal shield protects the reactor vessel wall and thick concrete biological shielding protects operators.

For full plant layouts, cycle comparisons (PWR, BWR, gas-cooled, liquid-metal, and fast breeder reactors), and component tables, see [[P4C.13 Non-conventional and Nuclear Power Plants#8. Nuclear power plants|9.13, Section 8]].

> [!example] Worked Example 5. Fission $Q$-Value, Specific Energy, and Daily Fuel Burn of ${}^{235}\text{U}$
> *(Board-format nuclear fission calculation aligned to MESL Roadmap, Section 10.4, p. 563)*
>
> Consider the induced fission reaction ${}^{235}_{92}\text{U} + {}^1_0\text{n} \to {}^{141}_{56}\text{Ba} + {}^{92}_{36}\text{Kr} + 3\,{}^1_0\text{n}$ using neutral atomic masses $M({}^{235}\text{U}) = 235.043930\text{ u}$, $M({}^{141}\text{Ba}) = 140.914412\text{ u}$, $M({}^{92}\text{Kr}) = 91.926156\text{ u}$, and $m_n = 1.008665\text{ u}$ ($1\text{ u} = 931.494\text{ MeV}$; $1\text{ MeV} = 1.60218 \times 10^{-13}\text{ J}$). Compute:
> (a) the prompt energy $Q$ released per fission in $\text{MeV}$ and $\text{J}$,
> (b) the energy released per gram and per kilogram of fissioned ${}^{235}\text{U}$ (and its ratio to bituminous coal at $30\text{ MJ/kg}$), and
> (c) the mass of ${}^{235}\text{U}$ fissioned per day in a $1{,}000\text{ MW}_{\text{th}}$ reactor core based on this channel.
>
> **Basis:** Reactant and product atomic electron counts sum equally ($92 = 56 + 36$), so electron masses cancel cleanly in $\Delta m$; $1\text{ day} = 86{,}400\text{ s}$.
>
> **Step 1. Compute mass defect $\Delta m$ and $Q$ per fission event (Part a).**
> $$\Delta m = \left(M({}^{235}\text{U}) + m_n\right) - \left(M({}^{141}\text{Ba}) + M({}^{92}\text{Kr}) + 3m_n\right)$$
> $$\Delta m = (235.043930 + 1.008665) - (140.914412 + 91.926156 + 3.025995) = 236.052595 - 235.866563 = 0.186032\text{ u}$$
> $$Q = (0.186032\text{ u})(931.494\text{ MeV/u}) = 173.288\text{ MeV/fission}$$
> $$Q_{\text{J}} = (173.288\text{ MeV})\left(1.60218 \times 10^{-13}\text{ J/MeV}\right) = 2.7764 \times 10^{-11}\text{ J/fission}$$
>
> **Step 2. Compute energy released per gram and per kilogram of ${}^{235}\text{U}$ (Part b).**
> $$N_{1\text{ g}} = \frac{1.0\text{ g}}{235.0439\text{ g/mol}}\left(6.02214 \times 10^{23}\text{ atoms/mol}\right) = 2.5621 \times 10^{21}\text{ atoms/g}$$
> $$E_{\text{g}} = N_{1\text{ g}} Q_{\text{J}} = \left(2.5621 \times 10^{21}\text{ g}^{-1}\right)\left(2.7764 \times 10^{-11}\text{ J}\right) = 7.1135 \times 10^{10}\text{ J/g} = 71.13\text{ GJ/g}$$
> $$E_{\text{kg}} = 71.13\text{ TJ/kg} = 7.1135 \times 10^{13}\text{ J/kg}$$
> $$\text{Coal mass ratio} = \frac{7.1135 \times 10^{13}\text{ J/kg}}{3.0 \times 10^7\text{ J/kg}} \approx 2.37 \times 10^6\text{ times coal}$$
>
> **Step 3. Find daily ${}^{235}\text{U}$ consumption for $1{,}000\text{ MW}_{\text{th}}$ (Part c).**
> $$E_{\text{day}} = \left(1{,}000 \times 10^6\text{ J/s}\right)(86{,}400\text{ s/day}) = 8.640 \times 10^{13}\text{ J/day}$$
> $$m_{\text{day}} = \frac{8.640 \times 10^{13}\text{ J/day}}{7.1135 \times 10^{13}\text{ J/kg}} = 1.215\text{ kg/day}$$
>
> > [!success] Answer
> > (a) $Q = 173.3\text{ MeV}$ ($2.776 \times 10^{-11}\text{ J}$) per fission; (b) $71.1\text{ GJ/g}$ ($71.1\text{ TJ/kg}$), roughly $2.4 \times 10^6$ times coal; (c) $1.215\text{ kg/day}$ of ${}^{235}\text{U}$ fissioned (using full $\sim 200\text{ MeV/fission}$ recoverable reactor heat reduces this to $\sim 1.05\text{ kg/day}$).

### 4.3 Nuclear fusion

**Nuclear fusion** combines two light nuclei into a heavier, more tightly bound nucleus *(MESL Roadmap, Section 10.4, p. 563)*. The most accessible terrestrial fuel cycle reacts **deuterium** (${}^2_1\text{H}$) and **tritium** (${}^3_1\text{H}$):

$${}^2_1\text{H} + {}^3_1\text{H} \to {}^4_2\text{He} + {}^1_0\text{n} + 17.59\text{ MeV}$$

Because both reactants carry $+1$ electric charge, they must collide at extreme thermal speeds (temperatures exceeding $\sim 10^8\text{ K}$, forming an ionized **plasma**) to tunnel past the Coulomb barrier into the $\sim 1\text{ fm}$ range of the strong force. Magnetic confinement (tokamaks) or inertial laser compression sustains the plasma density and confinement time needed to satisfy the Lawson criterion.

> [!example] Worked Example 6. Deuterium-Tritium ($\text{D-T}$) Fusion $Q$-Value and Energy per Gram
> *(Board-format fusion energetics example aligned to MESL Roadmap, Section 10.4, p. 563)*
>
> Given atomic masses $M({}^2_1\text{H}) = 2.014102\text{ u}$, $M({}^3_1\text{H}) = 3.016049\text{ u}$, $M({}^4_2\text{He}) = 4.002603\text{ u}$, and $m_n = 1.008665\text{ u}$, calculate (a) the energy $Q$ released per $\text{D-T}$ fusion reaction in $\text{MeV}$ and $\text{J}$, and (b) the energy released per gram of stoichiometric $\text{D-T}$ fuel mixture and compare it against ${}^{235}\text{U}$ fission from Example 5.
>
> **Basis:** Total electron count is conserved ($1 + 1 = 2 + 0$), so atomic masses cancel electron mass cleanly; $1\text{ mole}$ of $\text{D-T}$ reaction events consumes $M_{\text{DT}} = M({}^2\text{H}) + M({}^3\text{H}) = 5.030151\text{ g}$.
>
> **Step 1. Compute mass defect $\Delta m$ and $Q$ per $\text{D-T}$ reaction (Part a).**
> $$\Delta m = (2.014102\text{ u} + 3.016049\text{ u}) - (4.002603\text{ u} + 1.008665\text{ u}) = 5.030151\text{ u} - 5.011268\text{ u} = 0.018883\text{ u}$$
> $$Q = (0.018883\text{ u})(931.494\text{ MeV/u}) = 17.589\text{ MeV}$$
> $$Q_{\text{J}} = (17.589\text{ MeV})\left(1.60218 \times 10^{-13}\text{ J/MeV}\right) = 2.8181 \times 10^{-12}\text{ J/reaction}$$
>
> **Step 2. Compute energy per gram of $\text{D-T}$ fuel and compare with fission (Part b).**
> $$E_{\text{g, DT}} = \frac{N_A}{M_{\text{DT}}} Q_{\text{J}} = \frac{6.02214 \times 10^{23}\text{ reactions/mol}}{5.03015\text{ g/mol}}\left(2.8181 \times 10^{-12}\text{ J}\right) = 3.3739 \times 10^{11}\text{ J/g} = 337.4\text{ GJ/g}$$
> $$\frac{E_{\text{g, DT}}}{E_{\text{g, fission}}} = \frac{337.39\text{ GJ/g}}{71.135\text{ GJ/g}} = 4.74$$
>
> > [!success] Answer
> > (a) $Q = 17.59\text{ MeV}$ ($2.818 \times 10^{-12}\text{ J}$) per event; (b) $337.4\text{ GJ/g}$ ($337.4\text{ TJ/kg}$), **$4.74\times$ higher energy per unit fuel mass** than ${}^{235}\text{U}$ fission.

### 4.4 Radiation units: activity, absorbed dose, and equivalent dose

Because biological tissue damage depends on both **energy deposited per kilogram** and **ionization density along the particle track**, radiological engineering separates radiation quantities into three tiers *(MESL Roadmap, Section 10.4, p. 563)*:

| Quantity | Physical Meaning | SI Unit | Traditional Unit | Exact Conversion |
|---|---|---|---|---|
| **Activity ($A$)** | Disintegrations per second ($\lambda N$) | **becquerel ($\text{Bq}$)** $= 1\text{ s}^{-1}$ | **curie ($\text{Ci}$)** | $1\text{ Ci} = 3.7 \times 10^{10}\text{ Bq}$ |
| **Absorbed dose ($D$)** | Ionizing energy deposited per unit mass ($E/m$) | **gray ($\text{Gy}$)** $= 1\text{ J/kg}$ | **rad** | $1\text{ Gy} = 100\text{ rad}$ ($1\text{ rad} = 0.01\text{ Gy}$) |
| **Equivalent dose ($H$)** | Biological damage weighted dose ($H = D \cdot w_R$) | **sievert ($\text{Sv}$)** $= 1\text{ J/kg}$ | **rem** | $1\text{ Sv} = 100\text{ rem}$ ($1\text{ rem} = 0.01\text{ Sv}$) |

> [!info] Radiation Weighting Factor ($w_R$, formerly Quality Factor $Q$)
> The **radiation weighting factor ($w_R$)** scales physical absorbed dose $D$ to biological equivalent dose $H = \sum_R w_R D_R$:
> - Photons ($X$-rays, $\gamma$ rays) and electrons ($\beta^-, \beta^+$): **$w_R = 1$** (so $1\text{ Gy} = 1\text{ Sv}$ and $1\text{ rad} = 1\text{ rem}$).
> - Protons and charged pions: **$w_R = 2$** (older textbooks quote $5$ for protons).
> - Neutrons: **$w_R = 5\text{ to }20$** depending on kinetic energy (peaks near $20$ around $1\text{ MeV}$).
> - Alpha particles ($\alpha$), fission fragments, heavy ions: **$w_R = 20$** (dense short-range ionization causes severe double-strand DNA damage if ingested or inhaled).
>
> *(ICRP Publication 103; Curriculum Spine 10.4)*

> [!tip] Quick fact
> Remember the prefix multiplier **100** between SI and traditional radiation dose units: $1\text{ Gy} = 100\text{ rad}$ and $1\text{ Sv} = 100\text{ rem}$. Both $\text{Gy}$ and $\text{Sv}$ share base dimensions $\text{J/kg}$, so never report equivalent dose in grays.

> [!example] Worked Example 7. Absorbed Dose and Equivalent Dose Unit Conversions
> *(Board-format radiation dosimetry example aligned to MESL Roadmap, Section 10.4, p. 563)*
>
> A $70.0\text{ kg}$ radiation technician receives a whole-body $\gamma$-ray energy deposition of $0.084\text{ J}$ ($w_R = 1$) alongside an accidental internal $\alpha$-particle absorbed dose of $0.0050\text{ Gy}$ ($w_R = 20$). Calculate (a) the $\gamma$ absorbed dose in $\text{Gy}$ and $\text{rad}$, (b) the $\gamma$ and $\alpha$ equivalent doses separately in $\text{Sv}$, $\text{mSv}$, and $\text{rem}$, and (c) the total equivalent dose in $\text{mSv}$ and $\text{rem}$.
>
> **Basis:** $D = E/m$; $H = D \cdot w_R$; $1\text{ Gy} = 100\text{ rad}$; $1\text{ Sv} = 100\text{ rem} = 1{,}000\text{ mSv}$.
>
> **Step 1. Compute $\gamma$ absorbed dose (Part a).**
> $$D_\gamma = \frac{E_\gamma}{m} = \frac{0.084\text{ J}}{70.0\text{ kg}} = 0.00120\text{ Gy} = 1.20\text{ mGy}$$
> $$D_\gamma\text{ (in rad)} = (0.00120\text{ Gy})(100\text{ rad/Gy}) = 0.120\text{ rad}$$
>
> **Step 2. Compute separate equivalent doses (Part b).**
> $$H_\gamma = D_\gamma w_{R,\gamma} = (0.00120\text{ Gy})(1) = 0.00120\text{ Sv} = 1.20\text{ mSv} = 0.120\text{ rem}$$
> $$H_\alpha = D_\alpha w_{R,\alpha} = (0.0050\text{ Gy})(20) = 0.1000\text{ Sv} = 100.0\text{ mSv} = 10.0\text{ rem}$$
>
> **Step 3. Sum total biological equivalent dose (Part c).**
> $$H_{\text{total}} = H_\gamma + H_\alpha = 1.20\text{ mSv} + 100.0\text{ mSv} = 101.2\text{ mSv} = 0.1012\text{ Sv}$$
> $$H_{\text{total}}\text{ (in rem)} = (0.1012\text{ Sv})(100\text{ rem/Sv}) = 10.12\text{ rem}$$
>
> > [!success] Answer
> > (a) $D_\gamma = 1.20 \times 10^{-3}\text{ Gy} = 0.120\text{ rad}$; (b) $H_\gamma = 1.20\text{ mSv}$ ($0.120\text{ rem}$) and $H_\alpha = 100.0\text{ mSv}$ ($10.0\text{ rem}$); (c) $H_{\text{total}} = 101.2\text{ mSv} = 10.12\text{ rem}$.

---

## 5. Self-checks

> [!question]- 1. A proton-rich nuclide lies below the belt of stability ($N/Z$ too low). How do $\beta^+$ emission and electron capture change $A$, $Z$, and $N$, and when is only electron capture possible?
> > [!success]- Answer
> > Both $\beta^+$ emission ($p \to n + e^+ + \nu_e$) and electron capture ($p + e^- \to n + \nu_e$) keep $A$ constant, decrease $Z$ by $1$, and increase $N$ by $1$ (shifting up-left toward the belt). When the parent-to-daughter atomic mass difference is less than $2m_e c^2 = 1.022\text{ MeV}$, $\beta^+$ emission is forbidden and only electron capture can occur.

> [!question]- 2. Strontium-90 ($t_{1/2} = 28.8\text{ yr}$) has an initial activity of $4.00\text{ Ci}$. What activity remains after $86.4\text{ yr}$, and how would heating the sample to $800\ ^\circ\text{C}$ change that time?
> > [!success]- Answer
> > $n = 86.4\text{ yr} / 28.8\text{ yr} = 3.00$ half-lives, so $A = 4.00\text{ Ci} \times (1/2)^3 = 0.500\text{ Ci}$. Heating to $800\ ^\circ\text{C}$ does **not** change $\lambda$, $t_{1/2}$, or the decay time because nuclear decay constants are independent of temperature and chemical state.

> [!question]- 3. Why does dividing the mass of radiogenic ${}^{206}\text{Pb}$ by the mass of ${}^{238}\text{U}$ directly in $t = \frac{1}{\lambda}\ln(1 + \text{ratio})$ produce the wrong age for a mineral?
> > [!success]- Answer
> > Each ${}^{238}\text{U}$ atom ($238.05\text{ u}$) converts into one lighter ${}^{206}\text{Pb}$ atom ($205.97\text{ u}$) after emitting $8\,\alpha$ particles ($32\text{ u}$). The decay law counts **nuclei (moles)**, not grams, so $N_{\text{Pb}}/N_{\text{U}} = (m_{\text{Pb}}/205.97)/(m_{\text{U}}/238.05)$. Using raw masses underestimates $N_{\text{Pb}}/N_{\text{U}}$ and gives too young an age.

> [!question]- 4. A student looks up the neutral atomic mass of ${}^{12}_6\text{C}$ ($12.000000\text{ u}$ exact) and concludes its mass defect is zero. Correct the calculation using $m({}^1_1\text{H}) = 1.007825\text{ u}$ and $m_n = 1.008665\text{ u}$.
> > [!success]- Answer
> > $12.000000\text{ u}$ is the **reference mass of the bound ${}^{12}\text{C}$ atom**, not the sum of its separated nucleons. Its mass defect is $\Delta m = 6(1.007825) + 6(1.008665) - 12.000000 = 0.098940\text{ u}$, which yields $BE = (0.098940)(931.494) = 92.16\text{ MeV}$ and $BE/A = 7.680\text{ MeV/nucleon}$.

> [!question]- 5. Which of the following is NOT a neutron-nucleus interaction: elastic scattering, radiative capture, induced fission, or nuclear fusion? Contrast the roles of a moderator and a control rod in a thermal reactor.
> > [!success]- Answer
> > **Nuclear fusion** is not a neutron interaction; fusion merges two light charged nuclei (such as ${}^2\text{H}$ and ${}^3\text{H}$). In a thermal reactor, the **moderator** ($\text{H}_2\text{O}$, $\text{D}_2\text{O}$, $\text{C}$) slows fast neutrons to thermal speeds via scattering with minimal absorption, whereas **control rods** ($\text{B}$, $\text{Cd}$, $\text{Hf}$) have high neutron absorption cross sections ($\sigma_a$) to absorb surplus neutrons and hold $k_{\text{eff}} = 1$.

> [!question]- 6. A worker receives an absorbed dose of $15.0\text{ mGy}$ from neutrons having a radiation weighting factor $w_R = 20$. Express the equivalent dose in $\text{mSv}$, $\text{Sv}$, and $\text{rem}$.
> > [!success]- Answer
> > $H = D \cdot w_R = (15.0\text{ mGy})(20) = 300\text{ mSv} = 0.300\text{ Sv}$. Since $1\text{ Sv} = 100\text{ rem}$, $H = (0.300\text{ Sv})(100\text{ rem/Sv}) = 30.0\text{ rem}$.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Balancing Nuclear Decay and Transmutation Equations
- **Spot it:** Nuclear reaction arrow with one missing nuclide/particle, or named decay sequence ("undergoes $2\,\alpha$ and $1\,\beta^-$ decays").
- **3-Minute Steps:**
  1. Write full ${}^A_Z\text{X}$ symbols for all named particles ($\alpha = {}^4_2\text{He}$, $\beta^- = {}^0_{-1}e$, $\beta^+ = {}^0_{+1}e$, $n = {}^1_0\text{n}$, $p = {}^1_1\text{p}$).
  2. Equate top numbers ($\sum A_{\text{left}} = \sum A_{\text{right}}$) to solve for $A$.
  3. Equate bottom numbers ($\sum Z_{\text{left}} = \sum Z_{\text{right}}$) to solve for $Z$; identify the element by $Z$.
- **Traps & conventions:** Treating $\beta^-$ as $Z = +1$ instead of $-1$; forgetting that electron capture adds ${}^0_{-1}e$ on the **reactant** side ($Z_{\text{daughter}} = Z_{\text{parent}} - 1$).
- **Sanity check:** Re-add all $A$ and $Z$ on left and right independently; in $\beta^-$ and $\beta^+$ decay, $A$ never changes.

### Pattern 2: Half-Life, Remaining Mass, and Activity
- **Spot it:** Given $t_{1/2}$ (or $\lambda$) and elapsed time $t$, asking for remaining mass/activity, decay constant, or time to reach a target fraction.
- **3-Minute Steps:**
  1. Check if $t/t_{1/2}$ is a clean integer or half-integer; if so, use $N/N_0 = (1/2)^{t/t_{1/2}}$ directly.
  2. Otherwise compute $\lambda = 0.69315 / t_{1/2}$ in matching time units and use $N = N_0 e^{-\lambda t}$ or $t = \ln(N_0/N)/\lambda$.
  3. If asked for activity $A$ in $\text{Bq}$, convert $t_{1/2}$ to **seconds**, find $N = (m/M)N_A$, compute $A = \lambda_s N$, and divide by $3.7 \times 10^{10}$ for $\text{Ci}$.
- **Traps & conventions:** Mixing days or years with $\text{Bq}$ ($\text{s}^{-1}$); confusing "fraction remaining" ($N/N_0$) with "fraction decayed" ($1 - N/N_0$).
- **Sanity check:** Every elapsed half-life cuts $N$, $m$, and $A$ in half; for $10\%$ remaining, $t \approx 3.32\,t_{1/2}$, and for $1\%$ remaining, $t \approx 6.64\,t_{1/2}$.

### Pattern 3: Radiometric Dating ($^{14}\text{C}$ and $\text{U-Pb}$)
- **Spot it:** Living vs. ancient ${}^{14}\text{C}$ activity, or rock/mineral containing parent ${}^{238}\text{U}$ and daughter ${}^{206}\text{Pb}$.
- **3-Minute Steps:**
  1. For ${}^{14}\text{C}$: plug specific activities into $t = (5730/\ln 2)\ln(A_0/A)$.
  2. For $\text{U-Pb}$: divide $m_{\text{Pb}}$ by $206$ and $m_{\text{U}}$ by $238$ **first** to get $N_{\text{Pb}}/N_{\text{U}}$, then evaluate $t = (t_{1/2}/\ln 2)\ln(1 + N_{\text{Pb}}/N_{\text{U}})$.
- **Traps & conventions:** Using mass ratio $m_{\text{Pb}}/m_{\text{U}}$ directly without molar-mass conversion; writing $\ln(N_{\text{Pb}}/N_{\text{U}})$ instead of $\ln(1 + N_{\text{Pb}}/N_{\text{U}})$.
- **Sanity check:** When $N_{\text{Pb}} = N_{\text{U}}$, exactly half the original uranium remains and $t = 1\,t_{1/2} = 4.468 \times 10^9\text{ yr}$.

### Pattern 4: Mass Defect, Binding Energy, and Reaction $Q$-Value
- **Spot it:** Given exact isotopic masses in $\text{u}$ (amu) and asked for $\Delta m$, $BE$, $BE/A$, or fission/fusion energy release $Q$.
- **3-Minute Steps:**
  1. For binding energy from neutral atomic masses: $\Delta m = Z m({}^1_1\text{H}) + N m_n - M_{\text{atom}}$.
  2. For reaction $Q$: $\Delta m = \sum M_{\text{reactants}} - \sum M_{\text{products}}$ (verify electron counts balance).
  3. Multiply $\Delta m\text{ (u)} \times 931.494\text{ MeV/u}$ (or $\Delta m\text{ (kg)} \times c^2$); for energy per gram, multiply $Q\text{ (J/event)}$ by $N_A / M_{\text{fuel}}$.
- **Traps & conventions:** Mixing bare proton mass $1.007276\text{ u}$ with neutral atomic masses $M_{\text{atom}}$ (use $m({}^1_1\text{H}) = 1.007825\text{ u}$ instead); subtracting products minus reactants and getting the wrong sign on exothermic $Q > 0$.
- **Sanity check:** $BE/A$ must fall between $1.1$ and $8.8\text{ MeV/nucleon}$ ($\sim 7.07$ for ${}^4\text{He}$, $\sim 8.79$ for ${}^{56}\text{Fe}$, $\sim 7.59$ for ${}^{235}\text{U}$); single fission yields $\sim 170\text{–}200\text{ MeV}$, and $\text{D-T}$ fusion yields $\sim 17.6\text{ MeV}$.

### Pattern 5: Radiation Dose Units ($\text{Gy}/\text{rad}$, $\text{Sv}/\text{rem}$)
- **Spot it:** Energy deposited $E$ in mass $m$, or conversions among $\text{Gy}$, $\text{rad}$, $\text{Sv}$, $\text{rem}$, and $w_R$.
- **3-Minute Steps:**
  1. Compute $D = E/m$ in $\text{J/kg} = \text{Gy}$; multiply by $100$ for $\text{rad}$.
  2. Multiply $D$ by $w_R$ ($1$ for $\gamma/\beta$, $20$ for $\alpha$) to get $H$ in $\text{Sv}$; multiply by $100$ for $\text{rem}$.
- **Traps & conventions:** Dividing by $100$ instead of multiplying when converting $\text{Gy} \to \text{rad}$ or $\text{Sv} \to \text{rem}$; forgetting $w_R = 20$ for $\alpha$ particles.
- **Sanity check:** Traditional units ($\text{rad}$, $\text{rem}$) are always $100\times$ larger in numerical value than SI units ($\text{Gy}$, $\text{Sv}$), and $H \ge D$ whenever $w_R \ge 1$.

---

## Appendix A. Formula sheet

| Quantity / Law | Equation | Symbols & Units |
|---|---|---|
| **Mass number** | $A = Z + N$ | $Z$ protons, $N$ neutrons (integer) |
| **Decay constant and half-life** | $\lambda = \dfrac{\ln 2}{t_{1/2}} \approx \dfrac{0.69315}{t_{1/2}}$ | $\lambda$ ($\text{s}^{-1}, \text{yr}^{-1}$), $t_{1/2}$ ($\text{s}, \text{yr}$) |
| **First-order decay law** | $N(t) = N_0 e^{-\lambda t} = N_0\!\left(\dfrac{1}{2}\right)^{t/t_{1/2}}$ | Applies identically to $N$, $m$, and $A$ |
| **Radioactive activity** | $A = \lambda N = \lambda \dfrac{m}{M} N_A$ | $A$ ($\text{Bq} = \text{s}^{-1}$); $1\text{ Ci} = 3.7 \times 10^{10}\text{ Bq}$ |
| **Radiometric age (activity)** | $t = \dfrac{t_{1/2}}{\ln 2}\ln\!\left(\dfrac{A_0}{A}\right)$ | ${}^{14}\text{C}$: $t_{1/2} = 5730\text{ yr}$ |
| **Radiometric age (parent-daughter)** | $t = \dfrac{t_{1/2}}{\ln 2}\ln\!\left(1 + \dfrac{N_{\text{daughter}}}{N_{\text{parent}}}\right)$ | $N$ in moles or atoms (not raw mass) |
| **Mass defect (atomic masses)** | $\Delta m = Z m({}^1_1\text{H}) + N m_n - M_{\text{atom}}$ | $m({}^1_1\text{H}) = 1.007825\text{ u}$, $m_n = 1.008665\text{ u}$ |
| **Mass-energy equivalence** | $E = \Delta m\,c^2$ | $1\text{ u} = 931.494\text{ MeV} = 1.66054 \times 10^{-27}\text{ kg}$ |
| **Reaction $Q$-value** | $Q = \left(\sum M_{\text{reactants}} - \sum M_{\text{products}}\right)(931.494\text{ MeV/u})$ | $Q > 0$ exothermic; $1\text{ MeV} = 1.60218 \times 10^{-13}\text{ J}$ |
| **Total nuclear cross section** | $\sigma_t = \sigma_a + \sigma_s$ | $1\text{ barn (b)} = 10^{-28}\text{ m}^2 = 10^{-24}\text{ cm}^2$ |
| **Multiplication factor** | $k_{\text{eff}} = N_{\text{fiss},i+1}/N_{\text{fiss},i}$ | $<1$ subcritical; $=1$ critical; $>1$ supercritical |
| **Absorbed dose** | $D = \dfrac{E}{m}$ | $1\text{ Gy} = 1\text{ J/kg} = 100\text{ rad}$ |
| **Equivalent dose** | $H = \sum D_R\,w_R$ | $1\text{ Sv} = 1\text{ J/kg} = 100\text{ rem}$ |

---

## Appendix B. Board traps

1. **Saying protons and neutrons are elementary particles.** The Standard Model has **12** true elementary fermions (**6 quarks + 6 leptons**); protons ($uud$) and neutrons ($udd$) are composite nucleons made of quarks.
2. **Writing ${}^0_{-1}e$ as $Z = +1$ in $\beta^-$ decay.** An emitted electron carries $-1$ charge, so balancing $\sum Z$ **increases** the daughter's atomic number by $1$ ($Z \to Z + 1$).
3. **Treating electron capture as an emission.** Electron capture places ${}^0_{-1}e$ on the **left (reactant)** side, so it reduces $Z$ by $1$ just like $\beta^+$ emission.
4. **Assuming temperature or pressure speeds up radioactive decay.** Nuclear decay constants $\lambda$ and half-lives $t_{1/2}$ are independent of temperature, pressure, and chemical bonding.
5. **Forgetting to convert $t_{1/2}$ to seconds when computing $\text{Bq}$ or $\text{Ci}$.** Because $1\text{ Bq} = 1\text{ s}^{-1}$, using $\lambda$ in $\text{day}^{-1}$ or $\text{yr}^{-1}$ inside $A = \lambda N$ gives wrong units by factors of $86{,}400$ or $3.156 \times 10^7$.
6. **Using raw mass ratio $m_{\text{Pb}}/m_{\text{U}}$ in $\text{U-Pb}$ dating.** Convert both masses to moles ($m/M$) before computing $N_{\text{Pb}}/N_{\text{U}}$; ${}^{206}\text{Pb}$ is lighter per atom than ${}^{238}\text{U}$.
7. **Mixing bare proton mass $m_p$ with neutral atomic masses $M_{\text{atom}}$.** Always pair neutral atomic masses $M_{\text{atom}}$ with $m({}^1_1\text{H}) = 1.007825\text{ u}$ so $Z m_e$ cancels.
8. **Claiming ${}^{12}\text{C}$ has zero mass defect because $M({}^{12}\text{C}) = 12.000000\text{ u}$.** Mass defect compares the bound atom against $6\,m({}^1_1\text{H}) + 6\,m_n = 12.098940\text{ u}$; the difference yields $\Delta m = 0.098940\text{ u}$ ($92.16\text{ MeV}$).
9. **Listing nuclear fusion as a neutron interaction.** Neutron interactions with target atoms comprise absorption (capture/fission) and scattering ($\sigma_t = \sigma_a + \sigma_s$); **fusion** joins two light nuclei instead of a neutron striking a target.
10. **Confusing calutron and isotron isotope separators.** A **calutron** separates ions by mass-to-charge ratio in a **magnetic field**, whereas an **isotron** sorts ions electrically by synchronized alternating/pulsed electric fields.
11. **Assuming control rods and moderators do the same job.** A **moderator** ($\text{H}_2\text{O}, \text{D}_2\text{O}, \text{C}$) slows fast neutrons with low absorption; **control rods** ($\text{B}, \text{Cd}, \text{Hf}$) have huge $\sigma_a$ and absorb neutrons to regulate $k_{\text{eff}}$.
12. **Inverting the factor of $100$ between SI and traditional dose units.** $1\text{ Gy} = 100\text{ rad}$ and $1\text{ Sv} = 100\text{ rem}$ (SI units are $100\times$ larger than $\text{rad}/\text{rem}$, so a numerical value in $\text{rad}$ or $\text{rem}$ is $100\times$ bigger).

---

## Appendix C. Source index

| Source | Section / Page | Coverage in This Pack |
|---|---|---|
| MESL Roadmap (`MESL ROADMAP.md`) | Section 10.4, p. 561 | Nuclear stability ($N/Z$), $\alpha/\beta^-/\beta^+/\gamma$ decay, electron capture, balancing nuclear equations, artificial transmutation (Section 1, Worked Example 1) |
| MESL Roadmap (`MESL ROADMAP.md`) | Section 10.4, p. 562 | First-order radioactive decay law, activity, half-life, ${}^{14}\text{C}$ and $\text{U-Pb}$ radiometric dating (Section 2, Worked Examples 2–3) |
| MESL Roadmap (`MESL ROADMAP.md`) | Section 10.4, p. 563 | Mass defect, $E = \Delta m c^2$, binding energy curve, nuclear cross sections, fission, fusion, radiation units $\text{Bq}, \text{Gy}, \text{Sv}$ (Sections 3–4, Worked Examples 4–7) |
| Capote & Mandawe PPE Reviewer | Ch. 14, pp. 573–575 | Nuclear power plant core physics, fuel, moderators, control rods, shielding, and cross-link to reactor hardware in [[P4C.13 Non-conventional and Nuclear Power Plants]] (Section 4.2) |

---

[^bi209-stability]: Bismuth-209 (${}^{209}_{83}\text{Bi}$) was long treated as the heaviest stable nuclide until $\alpha$-decay measurements in 2003 established $t_{1/2} \approx 1.9 \times 10^{19}\text{ yr}$ (more than $10^9$ times the age of the universe). In practice, $Z = 82$ (lead) marks the end of truly stable elements, and every nuclide above $Z = 82$ is radioactive.

[^upb-mass-ratio]: For example, in Worked Example 3b ($1.20\text{ mg}$ ${}^{238}\text{U}$ and $0.350\text{ mg}$ ${}^{206}\text{Pb}$), using the raw mass ratio $0.350/1.20 = 0.2917$ instead of the mole ratio $0.3371$ gives $t = \ln(1.2917)/\lambda = 1.650\text{ Gyr}$. That error understates the true $1.873\text{ Gyr}$ age by $223\text{ million years}$ ($11.9\%$).

[^fission-q-total]: The exact $Q$-value of ${}^{235}\text{U} + n \to {}^{141}\text{Ba} + {}^{92}\text{Kr} + 3\,n$ calculated in Worked Example 5 ($173.3\text{ MeV}$) is the prompt mass deficit of that specific neutron-rich fragment pair before ${}^{141}\text{Ba}$ and ${}^{92}\text{Kr}$ undergo subsequent $\beta^-$ decay chains toward stable isotopes (${}^{141}\text{Pr}$ and ${}^{92}\text{Zr}$). Including $\beta/\gamma$ decay heat and non-fission neutron capture $\gamma$ rays raises total recoverable thermal energy in a reactor to $\sim 200\text{ MeV/fission}$ ($\sim 82\text{ TJ/kg}$).

[^mod-913]: As flagged in [[P4C.13 Non-conventional and Nuclear Power Plants#8. Nuclear power plants|9.13, Section 8]], Capote & Mandawe (p. 573) list only carbon and beryllium as moderators. Most commercial power reactors worldwide use ordinary light water ($\text{H}_2\text{O}$, as in PWRs and BWRs) or heavy water ($\text{D}_2\text{O}$, as in CANDU reactors) alongside graphite-moderated designs.
