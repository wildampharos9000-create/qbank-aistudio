---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Vibration Engineering
semester: 3rd Year - 1st Semester
topic: "SDOF, MDOF, continuous & diagnostics"
subtopic:
  - "Free & harmonically excited SDOF systems"
  - "2-DOF/MDOF, vibration absorbers & isolation"
  - "Machinery fault diagnostics (FFT, unbalance, bearings)"
concepts:
  - periodic forcing, Fourier series superposition, and harmonic resonance
  - unit impulse response, Duhamel convolution integral, step dynamic load factor, and shock response spectrum
  - Lagrange's equations, Rayleigh dissipation function, and generalized coordinates
  - 2-DOF free vibration, static vs dynamic coordinate coupling, principal coordinates, and beat phenomenon
  - undamped Frahm dynamic vibration absorber, anti-resonance, split-peak hazard, and Den Hartog optimal damped absorber
  - MDOF generalized eigenvalue problem, mass and stiffness orthogonality, and modal matrix normalization
  - modal decoupling of free and forced vibration, and Rayleigh proportional damping
  - approximate MDOF methods (Rayleigh's quotient, Dunkerley's bound, Stodola-Vianello matrix iteration, Holzer's torsional method)
  - 1D wave equation for taut strings, longitudinal bars, and torsional circular shafts
  - Euler-Bernoulli transverse beam vibration, boundary-condition frequency equations, and Rayleigh-Ritz approximation
  - FFT vibration spectrum, Nyquist sampling, RMS velocity severity, and ISO 20816-3 zones
  - rotating machinery fault diagnostics (1X unbalance, 2X misalignment, looseness, oil whirl/whip, GMF sidebands, rolling-element bearing BPFO/BPFI/BSF/FTF)
sources:
  - "Rao, Singiresu S., Vibration of Continuous Systems (2nd ed., John Wiley & Sons, 2019), Sec. 1.10-1.11 (pp. 24-28), Sec. 2.1.3-2.2.6 (pp. 41-60), Ch. 8-11 (pp. 209-355)"
  - "Rao, Singiresu S., Mechanical Vibrations (6th ed., Pearson, 2017), Ch. 4-6, 8-10 (cited by section)"
  - "Thomson, W. T. & Dahleh, M. D., Theory of Vibration with Applications (5th ed., Prentice Hall, 1998), Ch. 4-8 (cited by section)"
  - "Den Hartog, J. P., Mechanical Vibrations (4th ed., Dover, 1985), Ch. 3 Dynamic Vibration Absorbers (cited by section)"
  - "Yelve, N. P. & Naskar, S. (eds.), Vibration Engineering: Modeling, Simulation, Experimentation, and Applications (CRC Press, 2024), Ch. 1 (pp. 1-11)"
  - "ISO 20816-3:2022, Mechanical vibration - Measurement and evaluation of machine vibration - Part 3: Industrial machinery with a power rating above 15 kW and operating speeds between 120 r/min and 30 000 r/min"
status: unread
board-subject: MD
tags:
  - vibration-engineering
  - mdof
  - modal-analysis
  - dynamic-absorber
  - continuous-systems
  - euler-bernoulli-beam
  - fft-diagnostics
  - bearing-faults
  - reading-pack
needs:
  - "[[Vibrations]]"
  - "[[Advanced math- matrices, vectors & complex numbers]]"
---

# SDOF, MDOF, continuous & diagnostics

> [!abstract] Overview
> - **Section 1 (General SDOF forcing):** periodic forcing by Fourier series superposition, unit impulse response $h(t)$, Duhamel's convolution integral, sudden step dynamic load factor ($\text{DLF} = 2$ undamped limit), and the Shock Response Spectrum (Worked Example 1).
> - **Section 2 (2-DOF systems and coordinate coupling):** Lagrange's equations with Rayleigh's dissipation function, static vs. dynamic coupling in $[K]$ and $[M]$, natural frequencies and mode shapes, nodal points, and the weakly coupled beat phenomenon (Worked Example 2).
> - **Section 3 (Dynamic vibration absorbers and control):** undamped Frahm absorber tuning ($\omega_a = \omega$), anti-resonance force cancellation, split-peak hazard, Den Hartog fixed-points optimal damped absorber, and passive vs. active control (Worked Example 3).
> - **Section 4 (MDOF modal analysis and approximate methods):** generalized eigenvalue problem $([K] - \omega^2[M])\mathbf{X} = \mathbf{0}$, mass and stiffness orthogonality, modal uncoupling of free and forced response, Rayleigh proportional damping, and Rayleigh, Dunkerley, matrix iteration, and Holzer approximations (Worked Examples 4 and 5).
> - **Section 5 (Continuous 1D wave systems):** unified 1D wave PDE for taut strings, longitudinal bars, and torsional circular shafts across fixed-fixed, fixed-free, and free-free boundary conditions, plus lumped-mass accuracy comparison (Worked Example 6).
> - **Section 6 (Euler-Bernoulli beams and Rayleigh-Ritz):** fourth-order bending vibration PDE, standard boundary-condition roots $\beta_n L$, eigenfunction orthogonality, and Rayleigh's quotient upper bound on $\omega_1$ (Worked Example 7).
> - **Section 7 (Machinery condition monitoring and FFT diagnostics):** time waveform vs. FFT spectrum, ISO 20816-3 severity zones, spectral fault signatures (unbalance, misalignment, looseness, oil whirl/whip, gear mesh sidebands), and rolling-element bearing defect frequencies BPFO, BPFI, BSF, and FTF (Worked Example 8).
> - **Section 8 and Guides:** seven folded self-checks, a 3-minute Board-Exam Solving Guide, grouped formula sheet (Appendix A), board traps (Appendix B), and source index with figure inventory (Appendix C).

**Sources.** Primary continuous and MDOF derivations come from Singiresu S. Rao, *Vibration of Continuous Systems* (2nd ed., John Wiley & Sons, 2019), Sections 1.10 to 1.11 (pp. 24 to 28), Sections 2.1.3 to 2.2.6 (pp. 41 to 60), and Chapters 8 to 11 (pp. 209 to 355), cited as *(Rao 2019, Sec. n.m, p. k)*. Discrete MDOF, absorber, and diagnostics methods follow Singiresu S. Rao, *Mechanical Vibrations* (6th ed., Pearson, 2017), Chapters 4 to 6 and 8 to 10 *(Rao MV, Sec. n.m)*; W. T. Thomson and M. D. Dahleh, *Theory of Vibration with Applications* (5th ed., Prentice Hall, 1998) *(Thomson & Dahleh, Sec. n.m)*; J. P. Den Hartog, *Mechanical Vibrations* (4th ed., Dover, 1985) *(Den Hartog, Sec. n.m)*; N. P. Yelve and S. Naskar (eds.), *Vibration Engineering* (CRC Press, 2024), Chapter 1 (pp. 1 to 11) *(Yelve & Naskar 2024, Ch. 1, p. k)*; and *ISO 20816-3:2022* *(ISO 20816-3)*.

**How to read this pack.** Section 1 completes the single-degree-of-freedom (SDOF) theory started in [[Vibrations]] by lifting the restriction to pure sinusoidal forcing. Sections 2 through 4 scale the matrix eigenvalue methods from [[Advanced math- matrices, vectors & complex numbers|Advanced math: matrices, vectors & complex numbers]] to 2-DOF absorbers and general $n$-DOF modal analysis. Sections 5 and 6 pass to the continuum limit (infinite degrees of freedom) for bars, shafts, and beams. Section 7 translates those natural frequencies and forcing harmonics into plant-floor FFT diagnostics.

**Assumed background.** Free undamped and damped SDOF vibration, harmonic magnification factor $M(r)$, phase lag $\phi(r)$, critical speed, and transmissibility $T_r$ from [[Vibrations]]; matrix multiplication, determinants, symmetric eigenvalues, eigenvectors, and the Spectral Theorem from [[Advanced math- matrices, vectors & complex numbers|Advanced math: matrices, vectors & complex numbers]]; and Laplace transforms of derivatives and convolution from [[Laplace Transforms]].

---

## 1. General SDOF forcing: periodic, impulse, and transient response

In [[Vibrations]], every forced-vibration problem assumed a pure cosine load $F(t) = F_0\cos(\omega t)$. Real machines rarely push that cleanly. A reciprocating compressor fires sharp pressure pulses every revolution, a punch press delivers a brief rectangular hammer blow, and a check valve slamming shut applies a sudden step pressure to a pipe hanger. Because the linear SDOF equation $m\ddot{x} + c\dot{x} + kx = F(t)$ obeys **superposition**, any general load can be handled in two ways: split a periodic load into harmonic sinusoids (Fourier series), or split a transient shock into infinitesimal impulses (Duhamel's convolution integral). *(Rao 2019, Sec. 1.10, p. 24; Sec. 2.1.3, p. 41)*

### 1.1 Periodic forcing and Fourier series superposition

A periodic force $F(t + T) = F(t)$ with fundamental period $T$ and fundamental circular frequency $\omega = 2\pi / T$ decomposes into a constant mean term plus an infinite sum of integer harmonics *(Rao 2019, Sec. 1.10, pp. 24 to 25)*:

$$F(t) = \frac{a_0}{2} + \sum_{n=1}^{\infty} \left( a_n \cos n\omega t + b_n \sin n\omega t \right)$$

where the Fourier coefficients are:

$$a_0 = \frac{2}{T}\int_0^T F(t)\,dt, \qquad a_n = \frac{2}{T}\int_0^T F(t)\cos(n\omega t)\,dt, \qquad b_n = \frac{2}{T}\int_0^T F(t)\sin(n\omega t)\,dt$$

Because the system is linear, each harmonic term drives its own steady-state response independently using the complex frequency response $H(in\omega)$ and frequency ratio $r_n = n\omega / \omega_n$ established in [[Vibrations]] Section 5 *(Rao 2019, Sec. 2.1.2, p. 41; Rao MV, Sec. 4.2)*:

$$x_p(t) = \frac{a_0}{2k} + \sum_{n=1}^{\infty} \frac{1}{k\sqrt{(1 - r_n^2)^2 + (2\zeta r_n)^2}} \left[ a_n \cos(n\omega t - \phi_n) + b_n \sin(n\omega t - \phi_n) \right]$$

with phase lag $\phi_n = \tan^{-1}\!\left(\dfrac{2\zeta r_n}{1 - r_n^2}\right)$ for each $n$-th harmonic.

> [!tip] Quick fact
> A non-sinusoidal periodic force can trigger **resonance** even when its fundamental frequency $\omega$ sits well below $\omega_n$. Whenever any nonzero harmonic satisfies $n\omega = \omega_n$ (for example, the 2nd or 3rd harmonic of a reciprocating engine), $r_n = 1$ and that harmonic term amplifies by $1/(2\zeta)$. *(Rao MV, Sec. 4.2)*

### 1.2 Unit impulse response and Duhamel's convolution integral

When a load does not repeat (a forge hammer impact, seismic blast, or valve slam), Fourier series does not apply. Instead, slice the force-time curve $F(\tau)$ into narrow vertical strips of width $d\tau$. Each strip delivers an infinitesimal **impulse** $dJ = F(\tau)\,d\tau$ at instant $t = \tau$. By Newton's impulse-momentum theorem, an instantaneous impulse $J$ applied to a resting mass $m$ imparts an immediate initial velocity $\dot{x}(0^+) = J/m$ with zero initial displacement $x(0^+) = 0$. *(Rao 2019, Sec. 2.1.3, pp. 41 to 42)*

> [!info] Unit impulse response function $h(t)$
> The **unit impulse response function** $h(t)$ is the displacement response of an initially resting SDOF system ($x_0 = 0$, $\dot{x}_0 = 0$) to a unit Dirac impulse $F(t) = \delta(t)$ applied at $t = 0$.
>
> For an underdamped system ($\zeta < 1$), taking the Laplace transform of $m\ddot{x} + c\dot{x} + kx = \delta(t)$ gives $X(s) = \dfrac{1/m}{(s + \zeta\omega_n)^2 + \omega_d^2}$, whose inverse transform is the decaying free-vibration sine wave starting from velocity $1/m$.
>
> Formula: $h(t) = \dfrac{1}{m\omega_d} e^{-\zeta\omega_n t}\sin(\omega_d t)$ for $t \ge 0$ (and $h(t) = 0$ for $t < 0$)
>
> Units: $\text{m}/(\text{N}\cdot\text{s}) = \text{s/kg}$
>
> *(Rao 2019, Sec. 2.1.3, Example 2.1, pp. 42 to 43)*[^rao-h-norm]

An impulse slice $F(\tau)\,d\tau$ acting at time $\tau$ produces a response increment $dx(t) = F(\tau)\,h(t - \tau)\,d\tau$ at any later time $t > \tau$. Integrating over all slices from $\tau = 0$ to $\tau = t$ yields **Duhamel's convolution integral** *(Rao 2019, Sec. 2.1.3, Eq. 2.57, p. 42)*:

$$x(t) = \int_0^t F(\tau)\,h(t - \tau)\,d\tau = \frac{1}{m\omega_d} \int_0^t F(\tau)\,e^{-\zeta\omega_n(t-\tau)}\sin\!\left[\omega_d(t - \tau)\right] d\tau$$

If the system also carries nonzero initial conditions $x_0$ and $\dot{x}_0$, add the free-vibration homogeneous response from [[Vibrations]] Section 4.1 directly onto the integral.

### 1.3 Sudden step loading, dynamic load factor, and shock response spectrum

Applying Duhamel's integral to a **sudden constant step force** $F(t) = F_0$ for $t \ge 0$ (with zero initial conditions) gives the classic step response *(Thomson & Dahleh, Sec. 4.2; Rao MV, Sec. 4.5)*:

$$x(t) = \frac{F_0}{k} \left[ 1 - e^{-\zeta\omega_n t}\left( \cos\omega_d t + \frac{\zeta}{\sqrt{1 - \zeta^2}}\sin\omega_d t \right) \right]$$

For an undamped system ($\zeta = 0$), this simplifies to $x(t) = \dfrac{F_0}{k}(1 - \cos\omega_n t)$. At $\omega_n t = \pi$, the cosine reaches $-1$, so the peak dynamic displacement is $x_{\max} = \dfrac{2F_0}{k} = 2x_{\text{st}}$. A load dropped suddenly onto a structure produces **twice the static deflection and twice the static stress** of the same load applied gradually.

> [!info] Dynamic Load Factor (DLF) and Shock Response Spectrum (SRS)
> The **Dynamic Load Factor** (also called the dynamic magnification factor for transients) is the ratio of the peak dynamic displacement during or after a transient pulse to the static displacement under the pulse's peak force $F_0$: $\text{DLF} = x_{\max} / (F_0 / k)$.
>
> A **Shock Response Spectrum (SRS)** plots the maximum response ($\text{DLF}$ or peak acceleration) of an SDOF oscillator against the ratio of pulse duration to natural period, $t_d / T_n$. For very short pulses ($t_d \ll T_n$), response depends only on the total impulse area $J = \int F\,dt$ (impulse-controlled); for long pulses ($t_d \gg T_n$), $\text{DLF} \to 2$ for a steep step or $\text{DLF} \to 1$ for a slow ramp.
>
> Formula (damped step peak): $\text{DLF}_{\text{step}} = 1 + \exp\!\left(-\dfrac{\zeta\pi}{\sqrt{1 - \zeta^2}}\right)$ at $t_p = \dfrac{\pi}{\omega_d}$.
>
> *(Thomson & Dahleh, Sec. 4.3 to 4.4; Rao MV, Sec. 4.5 to 4.6)*

> [!tip] Quick fact
> Sudden step load on an undamped SDOF system: $\text{DLF} = 2.0$. Adding $\zeta = 0.10$ drops the peak overshoot to $\text{DLF} = 1.73$; at $\zeta = 0.707$, overshoot falls to just $4.3\%$ ($\text{DLF} = 1.043$). *(Thomson & Dahleh, Sec. 4.2)*

![[vib2-01-duhamel-impulse-step.webp|480]]
*(a) Duhamel convolution slices an arbitrary shock force $F(\tau)$ into impulses $F(\tau)\,d\tau$ that each trigger a shifted impulse response $h(t-\tau)$. (b) Normalized SDOF unit-step response $kx(t)/F_0$ across damping ratios $\zeta$ with the $\text{DLF} = 2$ undamped overshoot limit marked. Computed from Rao 2019, Sec. 2.1.3.*

> [!example] Worked Example 1. Impulse and step response of a damped machine mount (adapted from Rao 2019, Example 2.1)
> A precision punch table of mass $m = 50\ \text{kg}$ rests on spring-damper mounts with total stiffness $k = 20{,}000\ \text{N/m}$ and viscous damping $c = 200\ \text{N}\cdot\text{s/m}$. Starting from rest ($x_0 = \dot{x}_0 = 0$), compute: (a) the peak displacement and time to peak under a sharp hammer impulse of $J = 15\ \text{N}\cdot\text{s}$, and (b) the peak displacement and dynamic load factor if a constant vertical load $F_0 = 1000\ \text{N}$ is dropped suddenly onto the table.
>
> **Basis:** Linear underdamped SDOF viscous model; zero initial conditions.
>
> **Step 1. Natural frequency, damping ratio, and damped frequency.**
> $$\omega_n = \sqrt{\frac{k}{m}} = \sqrt{\frac{20{,}000\ \text{N/m}}{50\ \text{kg}}} = 20.00\ \text{rad/s}$$
> $$c_c = 2\sqrt{km} = 2\sqrt{(20{,}000\ \text{N/m})(50\ \text{kg})} = 2000\ \text{N}\cdot\text{s/m}$$
> $$\zeta = \frac{c}{c_c} = \frac{200\ \text{N}\cdot\text{s/m}}{2000\ \text{N}\cdot\text{s/m}} = 0.100$$
> $$\omega_d = \omega_n\sqrt{1 - \zeta^2} = (20.00\ \text{rad/s})\sqrt{1 - 0.100^2} = 19.900\ \text{rad/s}$$
>
> **Step 2. Part (a): Impulse response peak.**
> For an impulse $J$, $x(t) = J\,h(t) = \dfrac{J}{m\omega_d}e^{-\zeta\omega_n t}\sin(\omega_d t)$. Setting $\dot{x}(t_p) = 0$ gives $\tan(\omega_d t_p) = \dfrac{\sqrt{1 - \zeta^2}}{\zeta}$:
> $$t_p = \frac{1}{\omega_d}\tan^{-1}\!\left(\frac{\sqrt{1 - \zeta^2}}{\zeta}\right) = \frac{1}{19.900\ \text{rad/s}}\tan^{-1}\!\left(\frac{0.99499}{0.100}\right) = \frac{1.4706\ \text{rad}}{19.900\ \text{rad/s}} = 0.07390\ \text{s}$$
> $$x_{\max,\text{imp}} = \frac{15\ \text{N}\cdot\text{s}}{(50\ \text{kg})(19.900\ \text{rad/s})} e^{-(0.100)(20.00)(0.07390)} \sin(1.4706\ \text{rad}) = (0.015075\ \text{m})(0.86260)(0.99499) = 0.01294\ \text{m} = 12.94\ \text{mm}$$
>
> **Step 3. Part (b): Sudden step response peak and DLF.**
> $$x_{\text{st}} = \frac{F_0}{k} = \frac{1000\ \text{N}}{20{,}000\ \text{N/m}} = 0.0500\ \text{m} = 50.00\ \text{mm}$$
> $$t_{p,\text{step}} = \frac{\pi}{\omega_d} = \frac{\pi}{19.900\ \text{rad/s}} = 0.1579\ \text{s}$$
> $$\text{DLF}_{\text{step}} = 1 + \exp\!\left(-\frac{\zeta\pi}{\sqrt{1 - \zeta^2}}\right) = 1 + \exp\!\left(-\frac{0.100\pi}{0.99499}\right) = 1 + 0.7292 = 1.729$$
> $$x_{\max,\text{step}} = (50.00\ \text{mm})(1.7292) = 86.46\ \text{mm}$$
>
> > [!success] Answer
> > (a) Impulse peak: $x_{\max} = 12.94\ \text{mm}$ at $t_p = 0.0739\ \text{s}$. (b) Sudden step peak: $\text{DLF} = 1.729$ and $x_{\max} = 86.46\ \text{mm}$ (occurring at $t_p = 0.1579\ \text{s}$).

---

## 2. Two-degree-of-freedom (2-DOF) systems and coordinate coupling

Picture a car chassis supported on front and rear coil springs, or two flywheels connected along a steel drive shaft. A single displacement coordinate can no longer specify the configuration: the car can both bounce vertically ($x$) and pitch nose-up or nose-down ($\theta$); the two flywheels can twist by independent angles ($\theta_1, \theta_2$). Because two independent coordinates are required to describe the instantaneous geometry, the system has **two degrees of freedom (2-DOF)**, produces **two coupled differential equations**, and possesses **two natural frequencies** ($\omega_1, \omega_2$) and **two normal mode shapes**. *(Rao MV, Sec. 5.1 to 5.3; Thomson & Dahleh, Sec. 5.1)*

### 2.1 Lagrange's equations and the Rayleigh dissipation function

Drawing free-body diagrams and tracking internal constraint forces becomes error-prone on geared rotors, double pendulums, or bounce-pitch frames. **Lagrange's equations** bypass all internal reaction forces by working directly with scalar kinetic energy $T$, potential energy $V$, and Rayleigh's dissipation function $D$ expressed in generalized coordinates $q_1, q_2, \dots, q_n$ *(Rao MV, Sec. 6.6; Thomson & Dahleh, Sec. 7.3)*:

$$\frac{d}{dt}\!\left(\frac{\partial T}{\partial \dot{q}_i}\right) - \frac{\partial T}{\partial q_i} + \frac{\partial D}{\partial \dot{q}_i} + \frac{\partial V}{\partial q_i} = Q_i, \qquad i = 1, 2, \dots, n$$

where $Q_i$ is the generalized non-conservative external force (found from virtual work $\delta W = \sum Q_i \delta q_i$) and Rayleigh's dissipation function for linear viscous dampers $c_k$ is:

$$D = \frac{1}{2}\sum_k c_k (\dot{\Delta}_k)^2$$

with $\dot{\Delta}_k$ denoting the relative velocity across damper $k$. For small linear oscillations about static equilibrium, $T = \frac{1}{2}\dot{\mathbf{q}}^T [M]\dot{\mathbf{q}}$, $D = \frac{1}{2}\dot{\mathbf{q}}^T [C]\dot{\mathbf{q}}$, and $V = \frac{1}{2}\mathbf{q}^T [K]\mathbf{q}$, which automatically guarantees that $[M]$, $[C]$, and $[K]$ are **symmetric matrices** ($m_{ij} = m_{ji}$, $k_{ij} = k_{ji}$).

> [!tip] Quick fact
> Symmetry of $[M]$ and $[K]$ is guaranteed by quadratic energy forms $T = \frac{1}{2}\dot{\mathbf{q}}^T[M]\dot{\mathbf{q}}$ and $V = \frac{1}{2}\mathbf{q}^T[K]\mathbf{q}$ (and by Maxwell's reciprocity theorem). If your assembled stiffness or mass matrix is asymmetric in physical coordinates, check a sign error before computing eigenvalues. *(Rao MV, Sec. 6.4 to 6.6)*

### 2.2 Coordinate coupling: static, dynamic, and principal coordinates

For a general undamped 2-DOF system in coordinates $\mathbf{q} = \{q_1, q_2\}^T$:

$$\begin{bmatrix} m_{11} & m_{12} \\ m_{12} & m_{22} \end{bmatrix} \begin{Bmatrix} \ddot{q}_1 \\ \ddot{q}_2 \end{Bmatrix} + \begin{bmatrix} k_{11} & k_{12} \\ k_{12} & k_{22} \end{bmatrix} \begin{Bmatrix} q_1 \\ q_2 \end{Bmatrix} = \begin{Bmatrix} 0 \\ 0 \end{Bmatrix}$$

> [!info] Static vs. dynamic coordinate coupling
> **Static (elastic) coupling** occurs when off-diagonal stiffness terms are nonzero ($k_{12} \neq 0$): holding $q_2$ displaced exerts a static restoring force in the $q_1$ direction. **Dynamic (inertial) coupling** occurs when off-diagonal mass terms are nonzero ($m_{12} \neq 0$): accelerating $q_2$ produces an inertial force along $q_1$.
>
> Coupling is a property of the **chosen coordinate system**, not an intrinsic property of the physical hardware. Choosing coordinates at the center of mass eliminates dynamic coupling ($m_{12} = 0$); choosing **principal (modal) coordinates** eliminates both static and dynamic coupling simultaneously.
>
> *(Rao MV, Sec. 5.5; Thomson & Dahleh, Sec. 5.2)*

### 2.3 Free vibration, normal modes, and the beat phenomenon

Assuming synchronous harmonic motion $\mathbf{q}(t) = \mathbf{U}\cos(\omega t + \phi)$ converts the coupled ODEs into the $2 \times 2$ homogeneous algebraic system:

$$\begin{bmatrix} k_{11} - \omega^2 m_{11} & k_{12} - \omega^2 m_{12} \\ k_{12} - \omega^2 m_{12} & k_{22} - \omega^2 m_{22} \end{bmatrix} \begin{Bmatrix} U_1 \\ U_2 \end{Bmatrix} = \begin{Bmatrix} 0 \\ 0 \end{Bmatrix}$$

Setting the determinant to zero produces a quadratic **frequency (characteristic) equation** in $\omega^2$ with two real non-negative roots $\omega_1^2 \le \omega_2^2$. Substituting each $\omega_i$ back into either row yields the **amplitude ratio** (mode shape):

$$r_i = \frac{U_2^{(i)}}{U_1^{(i)}} = -\frac{k_{11} - \omega_i^2 m_{11}}{k_{12} - \omega_i^2 m_{12}}, \qquad i = 1, 2$$

In **Mode 1** (lower frequency $\omega_1$), the two masses typically move **in phase** (same sign), so the coupling spring stretches little and potential energy stays low. In **Mode 2** (higher frequency $\omega_2$), the masses move **out of phase** (opposite signs), compressing and stretching the coupling spring heavily and creating a stationary **node** (a point of zero displacement) along the elastic link between them.

When two identical oscillators ($\omega_0 = \sqrt{k/m}$) are linked by a weak coupling spring $k_c \ll k$, their two natural frequencies sit close together: $\omega_1 = \sqrt{k/m}$ and $\omega_2 = \sqrt{(k + 2k_c)/m}$. Displacing mass 1 while holding mass 2 at rest excites both modes equally, and the resulting superposition produces **beating**:

$$x_1(t) = x_0 \cos\!\left(\frac{\omega_2 - \omega_1}{2}t\right)\cos\!\left(\frac{\omega_2 + \omega_1}{2}t\right), \qquad x_2(t) = x_0 \sin\!\left(\frac{\omega_2 - \omega_1}{2}t\right)\sin\!\left(\frac{\omega_2 + \omega_1}{2}t\right)$$

Energy sloshes completely from mass 1 to mass 2 and back at the beat period $T_b = \dfrac{2\pi}{\omega_2 - \omega_1}$. *(Thomson & Dahleh, Sec. 5.1; Rao MV, Sec. 5.3)*

![[vib2-02-2dof-modes-and-coupling.webp|480]]
*(a) Three-spring 2-DOF system and its two normal modes (in-phase Mode 1 vs. out-of-phase Mode 2 with a stationary node inside $k_2$). (b) Weakly coupled beat phenomenon showing periodic energy transfer between two identical oscillators. Computed from Rao 2019, Sec. 2.2.*

> [!example] Worked Example 2. 2-DOF bounce and pitch of a vehicle chassis via Lagrange's equations
> A simplified car chassis of mass $m = 1200\ \text{kg}$ and centroidal radius of gyration $r_G = 1.1\ \text{m}$ is supported on front and rear suspension springs $k_1 = 36{,}000\ \text{N/m}$ (at $l_1 = 1.2\ \text{m}$ ahead of the CG) and $k_2 = 40{,}000\ \text{N/m}$ (at $l_2 = 1.5\ \text{m}$ behind the CG). Using vertical CG displacement $x$ (positive upward) and small pitch angle $\theta$ (positive nose-down, lifting the rear) as generalized coordinates: (a) derive $[M]$ and $[K]$ via Lagrange's equations, (b) find the two natural frequencies in Hz, and (c) find the mode shapes and nodal locations.
>
> **Basis:** Rigid-body small-angle linearization ($\sin\theta \approx \theta$); undamped free vibration.
>
> **Step 1. Mass moment of inertia and energy expressions.**
> $$J_G = m r_G^2 = (1200\ \text{kg})(1.1\ \text{m})^2 = 1452\ \text{kg}\cdot\text{m}^2$$
> $$T = \frac{1}{2}m\dot{x}^2 + \frac{1}{2}J_G\dot{\theta}^2$$
> Front spring upward deflection is $x - l_1\theta$; rear spring upward deflection is $x + l_2\theta$:
> $$V = \frac{1}{2}k_1(x - l_1\theta)^2 + \frac{1}{2}k_2(x + l_2\theta)^2$$
>
> **Step 2. Lagrange's equations and system matrices.**
> Applying $\frac{d}{dt}\left(\frac{\partial T}{\partial \dot{q}_i}\right) + \frac{\partial V}{\partial q_i} = 0$ for $q_1 = x$ and $q_2 = \theta$:
> $$m\ddot{x} + (k_1 + k_2)x + (k_2 l_2 - k_1 l_1)\theta = 0$$
> $$J_G\ddot{\theta} + (k_2 l_2 - k_1 l_1)x + (k_1 l_1^2 + k_2 l_2^2)\theta = 0$$
> Computing the stiffness entries:
> $$k_{11} = 36{,}000 + 40{,}000 = 76{,}000\ \text{N/m}$$
> $$k_{12} = (40{,}000)(1.5) - (36{,}000)(1.2) = 60{,}000 - 43{,}200 = 16{,}800\ \text{N}$$
> $$k_{22} = (36{,}000)(1.2)^2 + (40{,}000)(1.5)^2 = 51{,}840 + 90{,}000 = 141{,}840\ \text{N}\cdot\text{m}$$
> Because $m_{12} = 0$ and $k_{12} = 16{,}800\ \text{N} \neq 0$, this coordinate choice has pure **static coupling** (no dynamic coupling).
>
> **Step 3. Characteristic equation and natural frequencies.**
> $$\det\begin{bmatrix} 76{,}000 - 1200\omega^2 & 16{,}800 \\ 16{,}800 & 141{,}840 - 1452\omega^2 \end{bmatrix} = 0$$
> Dividing row 1 by $1200$ and row 2 by $1452$ gives $(63.333 - \omega^2)(97.686 - \omega^2) - (14.000)(11.570) = 0$:
> $$\omega^4 - 161.019\omega^2 + 6024.8 = 0$$
> $$\omega^2 = \frac{161.019 \pm \sqrt{161.019^2 - 4(6024.8)}}{2} = \frac{161.019 \pm 42.755}{2}$$
> $$\omega_1^2 = 59.132\ \text{rad}^2/\text{s}^2 \implies \omega_1 = 7.690\ \text{rad/s}, \quad f_1 = \frac{7.690}{2\pi} = 1.224\ \text{Hz}$$
> $$\omega_2^2 = 101.887\ \text{rad}^2/\text{s}^2 \implies \omega_2 = 10.094\ \text{rad/s}, \quad f_2 = \frac{10.094}{2\pi} = 1.607\ \text{Hz}$$
>
> **Step 4. Mode shapes and nodal points.**
> From row 1, $\dfrac{\Theta}{X} = -\dfrac{k_{11} - m\omega^2}{k_{12}}$. A point at distance $s$ behind the CG has zero vertical motion when $X + s\Theta = 0$, or $s_{\text{node}} = -X/\Theta$:
> $$\text{Mode 1:}\quad \frac{\Theta^{(1)}}{X^{(1)}} = -\frac{76{,}000 - 1200(59.132)}{16{,}800} = -0.3001\ \text{rad/m} \implies s_{\text{node},1} = +3.33\ \text{m (behind CG, bounce-dominated)}$$
> $$\text{Mode 2:}\quad \frac{\Theta^{(2)}}{X^{(2)}} = -\frac{76{,}000 - 1200(101.887)}{16{,}800} = +2.754\ \text{rad/m} \implies s_{\text{node},2} = -0.363\ \text{m (ahead of CG, pitch-dominated)}$$
>
> > [!success] Answer
> > $[M] = \text{diag}(1200\ \text{kg},\, 1452\ \text{kg}\cdot\text{m}^2)$, $[K] = \begin{bmatrix} 76{,}000 & 16{,}800 \\ 16{,}800 & 141{,}840 \end{bmatrix}$. Natural frequencies: $f_1 = 1.224\ \text{Hz}$ (bounce mode, node $3.33\ \text{m}$ behind CG) and $f_2 = 1.607\ \text{Hz}$ (pitch mode, node $0.363\ \text{m}$ ahead of CG).

---

## 3. Dynamic vibration absorbers and vibration control

Suppose a constant-speed industrial blower or reciprocating compressor vibrates violently because its operating speed $\omega$ sits right on its structural natural frequency $\omega_1 = \sqrt{k_1/m_1}$. Changing the motor speed is ruled out by process requirements, and stiffening the foundation is too expensive. A **dynamic vibration absorber** (also called a **tuned mass damper**, TMD) solves the problem by bolting a small secondary mass-spring pair ($m_2, k_2$) directly onto the vibrating machine ($m_1, k_1$). The machine becomes a 2-DOF system whose second mass oscillates out of phase with the forcing load and pushes back against the excitation so the primary machine stands still. *(Den Hartog, Sec. 3.2 to 3.3; Rao MV, Sec. 9.11)*

### 3.1 Undamped Frahm dynamic vibration absorber

When a harmonic force $F_0\cos(\omega t)$ drives the primary mass $m_1$, the steady-state 2-DOF amplitude equations are:

$$\begin{bmatrix} k_1 + k_2 - m_1\omega^2 & -k_2 \\ -k_2 & k_2 - m_2\omega^2 \end{bmatrix} \begin{Bmatrix} X_1 \\ X_2 \end{Bmatrix} = \begin{Bmatrix} F_0 \\ 0 \end{Bmatrix}$$

Solving by Cramer's rule from [[Advanced math- matrices, vectors & complex numbers|Advanced math: matrices, vectors & complex numbers]] Section 1.4 yields the steady-state amplitudes *(Rao MV, Sec. 9.11; Den Hartog, Sec. 3.2)*:

$$X_1 = \frac{(k_2 - m_2\omega^2)F_0}{(k_1 + k_2 - m_1\omega^2)(k_2 - m_2\omega^2) - k_2^2}, \qquad X_2 = \frac{k_2 F_0}{(k_1 + k_2 - m_1\omega^2)(k_2 - m_2\omega^2) - k_2^2}$$

Look at the numerator of $X_1$: whenever the absorber's standalone natural frequency $\omega_a = \sqrt{k_2/m_2}$ matches the excitation frequency $\omega$, the factor $(k_2 - m_2\omega^2)$ vanishes identically. The primary mass stops completely ($X_1 = 0$, called **anti-resonance**), while the absorber mass moves with finite steady amplitude:

$$X_2 = -\frac{F_0}{k_2} \quad \text{at } \omega = \omega_a = \sqrt{\frac{k_2}{m_2}}$$

Physically, the absorber spring exerts a force $k_2 X_2 = -F_0$ on the primary mass that cancels the external excitation force at every instant.

> [!warning] Split-peak hazard of an undamped absorber
> Adding the absorber turns a 1-DOF peak at $\omega_1$ into **two new resonant peaks**, $\Omega_1 < \omega_1 < \Omega_2$, where the denominator of $X_1$ vanishes. For a tuned absorber ($\omega_a = \omega_1$) with mass ratio $\mu = m_2 / m_1$:
>
> $$\left(\frac{\Omega_{1,2}}{\omega_1}\right)^2 = \left(1 + \frac{\mu}{2}\right) \mp \sqrt{\mu + \frac{\mu^2}{4}}$$
>
> A tiny absorber mass ($\mu = 0.01$) leaves the two new resonances dangerously close ($\Omega_1 = 0.95\omega_1$, $\Omega_2 = 1.05\omega_1$), so a slight grid-frequency drift throws the machine into severe resonance. Typical industrial designs use $\mu = 0.05$ to $0.25$ to open a safe operating notch, or add damping for variable-speed machines. *(Den Hartog, Sec. 3.2; Rao MV, Sec. 9.11)*

### 3.2 Damped dynamic vibration absorber (Den Hartog optimal tuning)

When a machine runs across a range of speeds (or starts up slowly through $\Omega_1$), an undamped absorber's infinite split peaks are unacceptable. Placing a viscous damper $c_2$ in parallel with $k_2$ caps both peaks. J. P. Den Hartog proved that all frequency-response curves $|X_1/X_{\text{st}}|$ for a fixed mass ratio $\mu = m_2/m_1$ and tuning ratio $f = \omega_a / \omega_1$ pass through two invariant **fixed points** $P$ and $Q$ regardless of $c_2$. Equalizing the heights of $P$ and $Q$ and making the response curve horizontal at those points gives the **Den Hartog optimal tuning formulas** *(Den Hartog, Sec. 3.3; Rao MV, Sec. 9.11)*:

$$f_{\text{opt}} = \frac{\omega_a}{\omega_1} = \frac{1}{1 + \mu}, \qquad \zeta_{\text{opt}} = \frac{c_2}{2m_2\omega_1} = \sqrt{\frac{3\mu}{8(1 + \mu)^3}}, \qquad \left|\frac{X_1}{X_{\text{st}}}\right|_{\max,\text{opt}} = \sqrt{1 + \frac{2}{\mu}}$$

> [!tip] Quick fact
> For a Den Hartog damped absorber, the optimal absorber natural frequency is always tuned **slightly below** the primary natural frequency ($f_{\text{opt}} = \frac{1}{1+\mu} < 1$), not equal to it. Note the damping-ratio convention: Den Hartog defines $\zeta_2 = c_2 / (2m_2\omega_1)$ using the primary frequency $\omega_1$. *(Den Hartog, Sec. 3.3)*

### 3.3 Passive, semi-active, and active vibration control

| Control Strategy | Mechanism & Hardware | Strengths | Limitations |
|---|---|---|---|
| **Passive** | Elastomeric isolators, coil springs, Frahm/Den Hartog TMDs, constrained-layer damping | No external power, high reliability, unconditionally stable | Fixed tuning; ineffective if operating frequency drifts widely |
| **Semi-active** | Magnetorheological (MR) or electrorheological (ER) dampers, variable-orifice valves | Low power (watts), adapts damping in milliseconds, cannot inject destabilizing energy | Can only dissipate energy, cannot apply arbitrary opposing force |
| **Active** | Accelerometer sensors + controller + piezoelectric, hydraulic, or voice-coil actuators | Suppresses broadband and low-frequency vibrations; adapts to changing loads | High cost, external power required, risk of control-loop instability |

*(Rao MV, Sec. 9.12; Yelve & Naskar 2024, Ch. 3)*

![[vib2-03-dynamic-vibration-absorber.webp|480]]
*Primary mass magnification $|X_1/X_{\mathrm{st}}|$ versus frequency ratio $r = \omega/\omega_1$ for a bare SDOF system ($\zeta_1 = 0.05$), an undamped Frahm absorber ($\mu = 0.05$, showing the $X_1 = 0$ anti-resonance notch and two split peaks), and a Den Hartog optimally damped absorber capping both peaks at $\sqrt{1 + 2/\mu} = 6.40$. Computed from Den Hartog, Sec. 3.2 to 3.3.*

> [!example] Worked Example 3. Sizing a Frahm absorber and Den Hartog damped upgrade for a compressor
> A reciprocating compressor of mass $m_1 = 200\ \text{kg}$ runs at a constant speed of $N = 1200\ \text{rpm}$ and sits directly at resonance ($\omega_1 = \omega$) under a vertical harmonic unbalance force of amplitude $F_0 = 500\ \text{N}$. (a) Design an undamped Frahm absorber whose steady-state stroke does not exceed $X_2 = 5\ \text{mm}$, and find the two new split resonant speeds in rpm. (b) If the compressor is converted to variable-speed drive using the same absorber mass $m_2$, compute the Den Hartog optimal spring stiffness $k_{2,\text{opt}}$, damping coefficient $c_{2,\text{opt}}$, and capped peak magnification.
>
> **Basis:** Undamped primary system; Den Hartog fixed-points optimization for part (b).
>
> **Step 1. Operating frequency and primary stiffness.**
> $$\omega = \frac{2\pi N}{60} = \frac{2\pi(1200\ \text{rpm})}{60\ \text{s/min}} = 40\pi = 125.66\ \text{rad/s}\quad (f = 20.0\ \text{Hz})$$
> $$k_1 = m_1 \omega^2 = (200\ \text{kg})(125.664\ \text{rad/s})^2 = 3.1583 \times 10^6\ \text{N/m} = 3.158\ \text{MN/m}$$
>
> **Step 2. Part (a): Absorber stiffness, mass, and split resonant speeds.**
> From $|X_2| = F_0 / k_2 \le 0.005\ \text{m}$:
> $$k_2 = \frac{F_0}{X_{2,\max}} = \frac{500\ \text{N}}{0.005\ \text{m}} = 100{,}000\ \text{N/m} = 100.0\ \text{kN/m}$$
> Tuning $\omega_a = \sqrt{k_2/m_2} = \omega$:
> $$m_2 = \frac{k_2}{\omega^2} = \frac{100{,}000\ \text{N/m}}{(125.664\ \text{rad/s})^2} = 6.333\ \text{kg}$$
> $$\mu = \frac{m_2}{m_1} = \frac{6.3326\ \text{kg}}{200\ \text{kg}} = 0.03166\ (3.17\%)$$
> Split resonant frequency ratios:
> $$\left(\frac{\Omega_{1,2}}{\omega_1}\right)^2 = 1 + \frac{0.03166}{2} \mp \sqrt{0.03166 + \frac{0.03166^2}{4}} = 1.01583 \mp 0.17864$$
> $$\frac{\Omega_1}{\omega_1} = \sqrt{0.83719} = 0.9150 \implies N_1 = (0.9150)(1200\ \text{rpm}) = 1098\ \text{rpm}$$
> $$\frac{\Omega_2}{\omega_1} = \sqrt{1.19447} = 1.0929 \implies N_2 = (1.0929)(1200\ \text{rpm}) = 1312\ \text{rpm}$$
>
> **Step 3. Part (b): Den Hartog optimal damped parameters.**
> $$f_{\text{opt}} = \frac{1}{1 + \mu} = \frac{1}{1 + 0.03166} = 0.9693$$
> $$\zeta_{\text{opt}} = \sqrt{\frac{3(0.03166)}{8(1.03166)^3}} = \sqrt{\frac{0.09499}{8.7842}} = 0.1040$$
> $$k_{2,\text{opt}} = m_2 (f_{\text{opt}}\omega_1)^2 = (6.3326\ \text{kg})(0.9693 \times 125.664\ \text{rad/s})^2 = 93{,}960\ \text{N/m} = 93.96\ \text{kN/m}$$
> $$c_{2,\text{opt}} = 2\zeta_{\text{opt}}m_2\omega_1 = 2(0.1040)(6.3326\ \text{kg})(125.664\ \text{rad/s}) = 165.5\ \text{N}\cdot\text{s/m}$$
> $$\left|\frac{X_1}{X_{\text{st}}}\right|_{\max} = \sqrt{1 + \frac{2}{0.03166}} = \sqrt{64.17} = 8.01$$
>
> > [!success] Answer
> > (a) Undamped Frahm absorber: $k_2 = 100.0\ \text{kN/m}$, $m_2 = 6.333\ \text{kg}$ ($\mu = 3.17\%$); split resonances at $1098\ \text{rpm}$ and $1312\ \text{rpm}$. (b) Den Hartog optimal damped absorber: $k_{2,\text{opt}} = 93.96\ \text{kN/m}$, $c_{2,\text{opt}} = 165.5\ \text{N}\cdot\text{s/m}$. That design caps peak magnification at $8.01$.

---

## 4. Multi-degree-of-freedom (MDOF) modal analysis and approximate methods

An $n$-story industrial steel frame, a multi-rotor steam turbine shaft, or a finite-element mesh of a turbine blade requires $n$ coupled coordinates:

$$[M]\ddot{\mathbf{x}} + [C]\dot{\mathbf{x}} + [K]\mathbf{x} = \mathbf{F}(t)$$

Solving $n$ coupled second-order ODEs directly in physical coordinates is algebraically messy. **Modal analysis** applies the symmetric Spectral Theorem from [[Advanced math- matrices, vectors & complex numbers|Advanced math: matrices, vectors & complex numbers]] Section 2.3 to rotate the problem into **modal coordinates** $\boldsymbol{\eta}(t)$, splitting the coupled $n$-DOF system into $n$ completely independent SDOF oscillators that you already know how to solve. *(Rao 2019, Sec. 2.2, pp. 43 to 54)*

### 4.1 Generalized eigenvalue problem and mode orthogonality

For undamped free vibration ($[C] = [0]$, $\mathbf{F} = \mathbf{0}$), substituting $\mathbf{x}(t) = \mathbf{X}\cos(\omega t + \phi)$ yields the **generalized eigenvalue problem** *(Rao 2019, Sec. 2.2.1, Eq. 2.71, p. 45)*:

$$([K] - \omega^2[M])\mathbf{X} = \mathbf{0} \quad \Longleftrightarrow \quad [M]^{-1}[K]\mathbf{X} = \omega^2\mathbf{X}$$

In flexibility form (useful when influence coefficients $a_{ij}$ are easier to measure than stiffnesses), multiplying by $[K]^{-1} = [a]$ gives the dynamical matrix $[D] = [a][M]$:

$$[D]\mathbf{X} = \frac{1}{\omega^2}\mathbf{X}$$

Because $[M]$ is symmetric positive definite and $[K]$ is symmetric positive semidefinite, all $n$ eigenvalues $\omega_1^2 \le \omega_2^2 \le \dots \le \omega_n^2$ are real and non-negative, and any two distinct eigenvectors $\mathbf{X}^{(i)}$ and $\mathbf{X}^{(j)}$ ($\omega_i \neq \omega_j$) satisfy **weighted orthogonality** with respect to both $[M]$ and $[K]$ *(Rao 2019, Sec. 2.2.2, pp. 46 to 47)*:

$$\mathbf{X}^{(i)T}[M]\mathbf{X}^{(j)} = 0, \qquad \mathbf{X}^{(i)T}[K]\mathbf{X}^{(j)} = 0 \qquad (i \neq j)$$

Scaling each eigenvector so that $\mathbf{X}^{(i)T}[M]\mathbf{X}^{(i)} = 1$ (**mass-normalization** or $[M]$-orthonormalization) and stacking them as columns of the **modal matrix** $[X] = [\mathbf{X}^{(1)}\ \mathbf{X}^{(2)}\ \cdots\ \mathbf{X}^{(n)}]$ produces two diagonal identities simultaneously *(Rao 2019, Sec. 2.2.3, Eqs. 2.86 to 2.87, p. 47)*:

$$[X]^T [M] [X] = [I], \qquad [X]^T [K] [X] = [\Lambda] = \text{diag}(\omega_1^2, \omega_2^2, \dots, \omega_n^2)$$

> [!tip] Quick fact
> Eigenvectors of $[M]^{-1}[K]$ are **not** ordinarily Euclidean-orthogonal ($\mathbf{X}^{(i)T}\mathbf{X}^{(j)} \neq 0$) unless $[M]$ is a scalar multiple of the identity matrix. They are **mass-orthogonal** ($\mathbf{X}^{(i)T}[M]\mathbf{X}^{(j)} = 0$) and **stiffness-orthogonal** ($\mathbf{X}^{(i)T}[K]\mathbf{X}^{(j)} = 0$). *(Rao 2019, Sec. 2.2.2, p. 46)*

### 4.2 Modal uncoupling and Rayleigh proportional damping

Introduce the **expansion theorem** transformation $\mathbf{x}(t) = [X]\boldsymbol{\eta}(t)$, substitute into the equation of motion, and premultiply by $[X]^T$. For an undamped system, the equations uncouple immediately into $n$ independent SDOF modal equations *(Rao 2019, Sec. 2.2.3 to 2.2.4, pp. 47 to 53)*:

$$\ddot{\eta}_i(t) + \omega_i^2 \eta_i(t) = N_i(t), \qquad N_i(t) = \mathbf{X}^{(i)T}\mathbf{F}(t), \qquad i = 1, 2, \dots, n$$

with modal initial conditions extracted cleanly using $[X]^T[M][X] = [I]$ (which avoids matrix inversion):

$$\boldsymbol{\eta}(0) = [X]^T [M] \mathbf{x}(0), \qquad \dot{\boldsymbol{\eta}}(0) = [X]^T [M] \dot{\mathbf{x}}(0)$$

For a damped system, $[X]^T[C][X]$ is diagonal **if and only if** damping satisfies Caughey's condition, whose standard engineering case is **Rayleigh (proportional) damping** *(Rao 2019, Sec. 2.2.5, pp. 53 to 54)*:

$$[C] = \alpha [M] + \beta [K]$$

where $\alpha$ ($\text{s}^{-1}$) and $\beta$ ($\text{s}$) are real constants. Premultiplying by $[X]^T$ and postmultiplying by $[X]$ gives $[X]^T[C][X] = \text{diag}(\alpha + \beta\omega_i^2) = \text{diag}(2\zeta_i\omega_i)$, which yields $n$ uncoupled damped SDOF equations:

$$\ddot{\eta}_i(t) + 2\zeta_i\omega_i\dot{\eta}_i(t) + \omega_i^2\eta_i(t) = N_i(t), \qquad \zeta_i = \frac{\alpha}{2\omega_i} + \frac{\beta\omega_i}{2}$$

Notice the physical behavior of $\zeta_i(\omega_i)$: the mass-proportional term $\alpha/(2\omega_i)$ damps low-frequency modes heavily, while the stiffness-proportional term $\beta\omega_i/2$ damps high-frequency modes heavily. Given target damping ratios $\zeta_1, \zeta_2$ at two reference frequencies $\omega_1, \omega_2$, you solve two linear equations for $\alpha$ and $\beta$. When damping is non-proportional (for instance, a single discrete oil damper attached to one floor), modal coordinates remain coupled and the system is solved in $2n$-dimensional **state space** *(Rao 2019, Sec. 2.2.6, pp. 54 to 60)*.

### 4.3 Approximate and numerical MDOF methods

Solving a polynomial characteristic equation of degree $n \ge 3$ by hand is impractical. Four classical methods estimate natural frequencies without expanding $\det([K] - \omega^2[M]) = 0$:

1. **Rayleigh's quotient (guaranteed upper bound on $\omega_1^2$).** Equating maximum kinetic and potential energy for any admissible trial mode shape $\mathbf{u}$ gives *(Rao MV, Sec. 7.2)*:
   $$R(\mathbf{u}) = \frac{\mathbf{u}^T [K] \mathbf{u}}{\mathbf{u}^T [M] \mathbf{u}} \ge \omega_1^2$$
   Because $R(\mathbf{u})$ is **stationary** near an exact eigenvector, even a rough trial vector (such as the static deflection curve) gives $\omega_1$ accurate to within $1\%$ to $5\%$, and always on the **high** side.
2. **Dunkerley's formula (guaranteed lower bound on $\omega_1$).** From the trace of the flexibility-mass matrix $[D] = [a][M]$ ($\sum_{i=1}^n \frac{1}{\omega_i^2} = \sum_{i=1}^n m_i a_{ii}$), dropping the smaller higher-mode terms gives *(Rao MV, Sec. 7.3)*:
   $$\frac{1}{\omega_1^2} \le \sum_{i=1}^n m_i a_{ii} = \sum_{i=1}^n \frac{1}{\omega_{ii}^2}$$
   Together, Dunkerley (lower bound) and Rayleigh (upper bound) **bracket the true fundamental frequency** tightly: $\omega_{1,\text{Dunkerley}} \le \omega_1 \le \omega_{1,\text{Rayleigh}}$.
3. **Stodola-Vianello matrix iteration (power method).** Repeatedly multiplying an initial guess $\mathbf{u}_0$ by $[D] = [a][M]$ converges to the **dominant eigenvalue** $1/\omega_1^2$ and fundamental mode shape $\mathbf{X}^{(1)}$. Iterating with $[M]^{-1}[K]$ instead converges to the **highest** frequency $\omega_n^2$. Higher intermediate modes are extracted by matrix deflation (sweeping out lower modes using orthogonality). *(Rao MV, Sec. 7.4)*
4. **Holzer's method (multi-rotor torsional shafts).** For an unrestrained $n$-disk torsional shaft (engine crankshaft + flywheel + propeller), guess a trial frequency $\omega$, set $\theta_1 = 1\ \text{rad}$, and march disk-by-disk along the shaft computing inertia torque $J_i\omega^2\theta_i$ and twist $\theta_{i+1} = \theta_i - \frac{1}{k_{ti}}\sum_{j=1}^i J_j\omega^2\theta_j$. At a true natural frequency, the **residual torque** after the last disk equals zero ($\sum_{i=1}^n J_i\omega^2\theta_i = 0$). *(Rao MV, Sec. 7.5; Thomson & Dahleh, Sec. 8.3)*

![[vib2-04-mdof-modal-decoupling.webp|480]]
*(a) Modal transformation $\mathbf{x} = [X]\boldsymbol{\eta}$ uncouples an $n$-DOF matrix system into $n$ independent SDOF modal oscillators. (b) Rayleigh proportional damping curve $\zeta(\omega) = \alpha/(2\omega) + \beta\omega/2$ calibrated to $2.0\%$ at $\omega_1$ and $\omega_2$ from Worked Example 5. Computed from Rao 2019, Sec. 2.2.5.*

> [!example] Worked Example 4. Free vibration of a 2-DOF system by modal analysis (Rao 2019, Example 2.2, pp. 49 to 51)
> A three-spring 2-DOF system (as in Figure 2a) has $m_1 = 2\ \text{kg}$, $m_2 = 5\ \text{kg}$, $k_1 = 10\ \text{N/m}$, $k_2 = 20\ \text{N/m}$, and $k_3 = 5\ \text{N/m}$. Find the free-vibration response $x_1(t)$ and $x_2(t)$ for initial conditions $x_1(0) = 0.1\ \text{m}$, $x_2(0) = 0$, $\dot{x}_1(0) = 0$, and $\dot{x}_2(0) = 5\ \text{m/s}$.
>
> **Basis:** Undamped linear 2-DOF system; mass-normalized modal matrix $[X]$.
>
> **Step 1. System matrices and eigenvalue problem.**
> $$[M] = \begin{bmatrix} 2 & 0 \\ 0 & 5 \end{bmatrix}\ \text{kg}, \qquad [K] = \begin{bmatrix} k_1+k_2 & -k_2 \\ -k_2 & k_2+k_3 \end{bmatrix} = \begin{bmatrix} 30 & -20 \\ -20 & 25 \end{bmatrix}\ \text{N/m}$$
> $$\det([K] - \omega^2[M]) = (30 - 2\omega^2)(25 - 5\omega^2) - (-20)^2 = 10\omega^4 - 200\omega^2 + 350 = 0$$
> Dividing by $10$ gives $\omega^4 - 20\omega^2 + 35 = 0$:
> $$\omega_1^2 = 10 - \sqrt{65} = 1.9377\ \text{rad}^2/\text{s}^2 \implies \omega_1 = 1.3920\ \text{rad/s}$$
> $$\omega_2^2 = 10 + \sqrt{65} = 18.0623\ \text{rad}^2/\text{s}^2 \implies \omega_2 = 4.2500\ \text{rad/s}$$
>
> **Step 2. Mode shapes and mass-normalization.**
> From $(30 - 2\omega_i^2)X_1^{(i)} - 20 X_2^{(i)} = 0$:
> $$\text{Mode 1:}\quad \frac{X_2^{(1)}}{X_1^{(1)}} = \frac{30 - 2(1.9377)}{20} = +1.30623 \implies \mathbf{u}^{(1)} = \begin{Bmatrix} 1 \\ 1.30623 \end{Bmatrix}$$
> $$\text{Mode 2:}\quad \frac{X_2^{(2)}}{X_1^{(2)}} = \frac{30 - 2(18.0623)}{20} = -0.30623 \implies \mathbf{u}^{(2)} = \begin{Bmatrix} 1 \\ -0.30623 \end{Bmatrix}$$
> Normalizing so $\mathbf{X}^{(i)T}[M]\mathbf{X}^{(i)} = 1$:
> $$c_1 = \frac{1}{\sqrt{2(1)^2 + 5(1.30623)^2}} = \frac{1}{\sqrt{10.5311}} = 0.30815\ \text{kg}^{-1/2}$$
> $$c_2 = \frac{1}{\sqrt{2(1)^2 + 5(-0.30623)^2}} = \frac{1}{\sqrt{2.4689}} = 0.63643\ \text{kg}^{-1/2}$$
> $$[X] = \begin{bmatrix} 0.30815 & 0.63643 \\ 0.40251 & -0.19489 \end{bmatrix}\ \text{kg}^{-1/2}$$
>
> **Step 3. Modal initial conditions and uncoupled modal response.**[^rao-ex22-misprint]
> $$\boldsymbol{\eta}(0) = [X]^T[M]\mathbf{x}(0) = \begin{bmatrix} 0.30815 & 0.40251 \\ 0.63643 & -0.19489 \end{bmatrix} \begin{bmatrix} 2 & 0 \\ 0 & 5 \end{bmatrix} \begin{Bmatrix} 0.1 \\ 0 \end{Bmatrix} = \begin{Bmatrix} 0.061630 \\ 0.127286 \end{Bmatrix}\ \text{m}\cdot\text{kg}^{1/2}$$
> $$\dot{\boldsymbol{\eta}}(0) = [X]^T[M]\dot{\mathbf{x}}(0) = \begin{bmatrix} 0.30815 & 0.40251 \\ 0.63643 & -0.19489 \end{bmatrix} \begin{bmatrix} 2 & 0 \\ 0 & 5 \end{bmatrix} \begin{Bmatrix} 0 \\ 5 \end{Bmatrix} = \begin{Bmatrix} 10.0628 \\ -4.8723 \end{Bmatrix}\ \text{m}\cdot\text{kg}^{1/2}/\text{s}$$
> Using $\eta_i(t) = \eta_i(0)\cos\omega_i t + \dfrac{\dot{\eta}_i(0)}{\omega_i}\sin\omega_i t$:
> $$\eta_1(t) = 0.061630\cos(1.3920 t) + 7.2289\sin(1.3920 t)$$
> $$\eta_2(t) = 0.127286\cos(4.2500 t) - 1.1464\sin(4.2500 t)$$
>
> **Step 4. Transform back to physical coordinates $\mathbf{x}(t) = [X]\boldsymbol{\eta}(t)$.**
> $$x_1(t) = 0.01899\cos(1.3920 t) + 2.2276\sin(1.3920 t) + 0.08101\cos(4.2500 t) - 0.7296\sin(4.2500 t)\ \text{m}$$
> $$x_2(t) = 0.02481\cos(1.3920 t) + 2.9097\sin(1.3920 t) - 0.02481\cos(4.2500 t) + 0.2234\sin(4.2500 t)\ \text{m}$$
> Sanity check at $t = 0$: $x_1(0) = 0.01899 + 0.08101 = 0.1000\ \text{m}$ and $x_2(0) = 0.02481 - 0.02481 = 0\ \text{m}$.
>
> > [!success] Answer
> > $\omega_1 = 1.3920\ \text{rad/s}$, $\omega_2 = 4.2500\ \text{rad/s}$; physical responses $x_1(t)$ and $x_2(t)$ are given in Step 4 above.

> [!example] Worked Example 5. Bracketing $\omega_1$ (Dunkerley vs. Rayleigh) and Rayleigh damping on a 3-DOF frame
> A 3-story shear frame has equal floor masses $m_1 = m_2 = m_3 = 1000\ \text{kg}$ and equal interstory stiffnesses $k_1 = k_2 = k_3 = 1.0 \times 10^6\ \text{N/m}$, giving $[K] = 10^6 \begin{bmatrix} 2 & -1 & 0 \\ -1 & 2 & -1 \\ 0 & -1 & 1 \end{bmatrix}\ \text{N/m}$ and flexibility matrix $[a] = [K]^{-1} = 10^{-6} \begin{bmatrix} 1 & 1 & 1 \\ 1 & 2 & 2 \\ 1 & 2 & 3 \end{bmatrix}\ \text{m/N}$. (a) Bracket the fundamental frequency $\omega_1$ using Dunkerley's lower bound and Rayleigh's quotient with a linear trial vector $\mathbf{u} = \{1, 2, 3\}^T$, and compare against the exact $\omega_1 = 14.073\ \text{rad/s}$. (b) Find Rayleigh damping constants $\alpha, \beta$ that assign $\zeta_1 = \zeta_2 = 2.0\%$ at $\omega_1 = 14.073\ \text{rad/s}$ and $\omega_2 = 39.433\ \text{rad/s}$, and compute the resulting $\zeta_3$ at $\omega_3 = 56.982\ \text{rad/s}$.
>
> **Basis:** Lumped 3-DOF shear building; proportional damping $[C] = \alpha[M] + \beta[K]$.
>
> **Step 1. Dunkerley lower bound.**
> $$\frac{1}{\omega_{1,D}^2} = \sum_{i=1}^3 m_i a_{ii} = (1000\ \text{kg})(1 + 2 + 3)(10^{-6}\ \text{m/N}) = 6.000 \times 10^{-3}\ \text{s}^2$$
> $$\omega_{1,D} = \frac{1}{\sqrt{6.000 \times 10^{-3}\ \text{s}^2}} = 12.91\ \text{rad/s}\quad (-8.27\%\ \text{below exact})$$
>
> **Step 2. Rayleigh upper bound with $\mathbf{u} = \{1, 2, 3\}^T$.**
> $$\mathbf{u}^T [K] \mathbf{u} = (10^6\ \text{N/m})\left[ k_1(1)^2 + k_2(2-1)^2 + k_3(3-2)^2 \right] = 3.000 \times 10^6\ \text{N}\cdot\text{m}$$
> $$\mathbf{u}^T [M] \mathbf{u} = (1000\ \text{kg})(1^2 + 2^2 + 3^2) = 14{,}000\ \text{kg}\cdot\text{m}^2$$
> $$\omega_{1,R} = \sqrt{\frac{3.000 \times 10^6}{14{,}000}} = 14.64\ \text{rad/s}\quad (+4.01\%\ \text{above exact})$$
> The exact value $\omega_1 = 14.073\ \text{rad/s}$ sits cleanly inside $[12.91,\, 14.64]\ \text{rad/s}$.
>
> **Step 3. Rayleigh damping constants $\alpha$ and $\beta$.**
> From $\zeta_i = \dfrac{\alpha}{2\omega_i} + \dfrac{\beta\omega_i}{2}$ with $\zeta_1 = \zeta_2 = 0.020$:
> $$\beta = \frac{2(\zeta_2\omega_2 - \zeta_1\omega_1)}{\omega_2^2 - \omega_1^2} = \frac{2(0.020)(39.433 - 14.073)}{39.433^2 - 14.073^2} = \frac{1.0144}{1356.9} = 7.476 \times 10^{-4}\ \text{s}$$
> $$\alpha = 2\omega_1\zeta_1 - \beta\omega_1^2 = 2(14.073)(0.020) - (7.476 \times 10^{-4})(14.073)^2 = 0.5629 - 0.1481 = 0.4149\ \text{s}^{-1}$$
> $$\zeta_3 = \frac{0.4149}{2(56.982)} + \frac{(7.476 \times 10^{-4})(56.982)}{2} = 0.00364 + 0.02130 = 0.02494 = 2.49\%$$
>
> > [!success] Answer
> > (a) Bracket: $12.91\ \text{rad/s} \le \omega_1 \le 14.64\ \text{rad/s}$ (exact $14.073\ \text{rad/s}$). (b) $\alpha = 0.4149\ \text{s}^{-1}$, $\beta = 7.476 \times 10^{-4}\ \text{s}$. These values give $\zeta_3 = 2.49\%$.

---

## 5. Continuous systems: 1D wave equation (strings, bars, and torsional shafts)

Lumped models concentrate all mass into discrete blocks and all elasticity into massless springs. A steel drill string, an aircraft wing spar, or a marine propeller shaft cannot always be lumped that way: every millimeter of metal carries both inertia and elastic restoring force at the same time. Because the displacement $u(x, t)$ varies continuously along the length $x$, the system has **infinite degrees of freedom**, obeys a **partial differential equation (PDE)** instead of an ODE, and possesses an infinite ladder of discrete natural frequencies $\omega_1 < \omega_2 < \omega_3 < \dots$ and continuous **eigenfunctions** (mode shapes) $W_n(x)$. *(Rao 2019, Sec. 1.5, pp. 12 to 15; Ch. 8 to 10)*

### 5.1 Unified 1D wave equation across three physical systems

Three classical mechanical systems share the **exact same second-order 1D wave equation**, differing only in the physical meaning of the field variable $u(x, t)$ and the wave propagation speed $c$:

$$\frac{\partial^2 u}{\partial t^2} = c^2 \frac{\partial^2 u}{\partial x^2}$$

| Physical System | Field Variable $u(x,t)$ | Restoring Rigidity | Inertia Density | Wave Speed $c$ | Rao 2019 Reference |
|---|---|---|---|---|---|
| **Taut string** | Transverse deflection $w(x,t)$ | Tension $P$ (N) | Mass/length $\rho_L$ (kg/m) | $c = \sqrt{\dfrac{P}{\rho_L}}$ | Ch. 8, Sec. 8.2 (pp. 209 to 213) |
| **Longitudinal bar** | Axial displacement $u(x,t)$ | Axial rigidity $EA$ (N) | Mass/length $\rho A$ (kg/m) | $c = \sqrt{\dfrac{E}{\rho}}$ | Ch. 9, Sec. 9.2 (pp. 239 to 241) |
| **Circular torsional shaft** | Twist angle $\theta(x,t)$ | Torsional rigidity $GJ$ ($\text{N}\cdot\text{m}^2$) | Polar inertia/length $\rho J$ ($\text{kg}\cdot\text{m}$) | $c = \sqrt{\dfrac{G}{\rho}}$ | Ch. 10, Sec. 10.2 (pp. 277 to 279) |

> [!tip] Quick fact
> For a uniform longitudinal bar ($c = \sqrt{E/\rho}$) and a uniform circular torsional shaft ($c = \sqrt{G/\rho}$), the cross-sectional area $A$ and polar moment $J$ **cancel out completely**. A thick steel rod and a thin steel wire of the same length and boundary conditions have the exact same axial and torsional natural frequencies. *(Rao 2019, Sec. 9.3, p. 242; Sec. 10.3, p. 282)*

### 5.2 Separation of variables and boundary conditions

Assuming separable synchronous motion $u(x, t) = W(x)T(t)$ splits the wave PDE into two ODEs linked by the separation constant $-\omega^2$ *(Rao 2019, Sec. 8.5, p. 221; Sec. 9.3, p. 241)*:

$$\frac{d^2 T}{dt^2} + \omega^2 T = 0, \qquad \frac{d^2 W}{dx^2} + \left(\frac{\omega}{c}\right)^2 W = 0$$

The spatial general solution is $W(x) = A\cos\!\left(\dfrac{\omega x}{c}\right) + B\sin\!\left(\dfrac{\omega x}{c}\right)$. Applying the physical conditions at the ends $x = 0$ and $x = L$ selects the discrete eigenvalues $\omega_n$:
- **Fixed (geometric / essential) boundary:** displacement is zero ($W = 0$).
- **Free (natural / force) boundary:** axial force $EA\frac{\partial u}{\partial x} = 0$ or torque $GJ\frac{\partial \theta}{\partial x} = 0$, which requires zero slope ($\frac{dW}{dx} = 0$).

| Boundary Conditions | Frequency Equation | Natural Frequencies $\omega_n$ ($n = 1, 2, 3, \dots$) | Mode Shape $W_n(x)$ |
|---|---|---|---|
| **Fixed-Fixed** | $\sin(\omega L / c) = 0$ | $\omega_n = \dfrac{n\pi c}{L}$ ($f_n = \dfrac{nc}{2L}$) | $\sin\!\left(\dfrac{n\pi x}{L}\right)$ |
| **Fixed-Free** | $\cos(\omega L / c) = 0$ | $\omega_n = \dfrac{(2n - 1)\pi c}{2L}$ ($f_n = \dfrac{(2n-1)c}{4L}$) | $\sin\!\left(\dfrac{(2n-1)\pi x}{2L}\right)$ |
| **Free-Free** | $\sin(\omega L / c) = 0$ | $\omega_0 = 0$ (rigid body); $\omega_n = \dfrac{n\pi c}{L}$ | $\cos\!\left(\dfrac{n\pi x}{L}\right)$ |
| **Fixed at $x=0$, tip mass $M$ at $x=L$** | $\alpha\tan\alpha = \dfrac{m_{\text{bar}}}{M}$ | $\omega_n = \dfrac{\alpha_n c}{L}$ (transcendental roots $\alpha_n$) | $\sin\!\left(\dfrac{\alpha_n x}{L}\right)$ |

*(Rao 2019, Sec. 8.5, p. 223; Sec. 9.3, pp. 242 to 248; Sec. 10.3, pp. 283 to 286)*

Notice that a **fixed-free** bar carries only **odd harmonics** ($1f_1, 3f_1, 5f_1, \dots$), and its fundamental frequency $f_1 = c/(4L)$ is exactly **half** that of a fixed-fixed or free-free bar of the same length ($f_1 = c/(2L)$). In the tip-mass case ($\alpha\tan\alpha = m_{\text{bar}}/M$), when the tip mass dominates ($M \gg m_{\text{bar}}$), $\alpha_1 \ll 1$ and $\tan\alpha_1 \approx \alpha_1$, recovering the familiar SDOF formula $\omega_1 \approx \sqrt{\dfrac{EA/L}{M + \frac{1}{3}m_{\text{bar}}}}$ from [[Vibrations]] Section 2.3!

![[vib2-05-wave-equation-modes.webp|480]]
*First three normalized spatial mode shapes $W_1(x), W_2(x), W_3(x)$ of the 1D wave equation for fixed-fixed, fixed-free, and free-free boundary conditions. Computed from Rao 2019, Ch. 8 to 10.*

> [!example] Worked Example 6. Longitudinal and torsional natural frequencies of a steel shaft
> A uniform steel rod of length $L = 2.0\ \text{m}$ has $E = 200\ \text{GPa}$, $G = 80\ \text{GPa}$, and density $\rho = 7850\ \text{kg/m}^3$. Compute: (a) the longitudinal and torsional wave speeds $c_{\text{long}}$ and $c_{\text{tors}}$, (b) the first two longitudinal natural frequencies and the fundamental torsional natural frequency when fixed at one end and free at the other, (c) the fundamental longitudinal frequency if both ends are free, and (d) the percentage error of the lumped SDOF $\frac{1}{3}$-mass rule for the fixed-free longitudinal fundamental.
>
> **Basis:** Elementary 1D wave theory; uniform linear elastic steel; circular cross section for torsion.
>
> **Step 1. Longitudinal and torsional wave speeds.**
> $$c_{\text{long}} = \sqrt{\frac{E}{\rho}} = \sqrt{\frac{200 \times 10^9\ \text{N/m}^2}{7850\ \text{kg/m}^3}} = 5047.5\ \text{m/s}$$
> $$c_{\text{tors}} = \sqrt{\frac{G}{\rho}} = \sqrt{\frac{80 \times 10^9\ \text{N/m}^2}{7850\ \text{kg/m}^3}} = 3192.4\ \text{m/s}$$
>
> **Step 2. Part (b): Fixed-free longitudinal and torsional frequencies.**
> For fixed-free boundaries, $f_n = \dfrac{(2n - 1)c}{4L}$:
> $$f_{1,\text{long}} = \frac{(1)(5047.5\ \text{m/s})}{4(2.0\ \text{m})} = 630.9\ \text{Hz}, \qquad f_{2,\text{long}} = 3 f_{1,\text{long}} = 1892.8\ \text{Hz}$$
> $$f_{1,\text{tors}} = \frac{(1)(3192.4\ \text{m/s})}{4(2.0\ \text{m})} = 399.0\ \text{Hz}$$
>
> **Step 3. Part (c): Free-free fundamental longitudinal frequency.**
> Excluding the rigid-body mode $f_0 = 0$, the first elastic mode ($n = 1$) uses $f_1 = \dfrac{c}{2L}$:
> $$f_{1,\text{free-free}} = \frac{5047.5\ \text{m/s}}{2(2.0\ \text{m})} = 1261.9\ \text{Hz}$$
>
> **Step 4. Part (d): Comparison with lumped SDOF $\frac{1}{3}$-mass approximation.**
> Treating the bar as a spring $k = EA/L$ carrying $m_{\text{eq}} = \frac{1}{3}\rho A L$ gives $\omega_{1,\text{lump}} = \sqrt{\dfrac{EA/L}{\rho A L/3}} = \dfrac{\sqrt{3}\,c_{\text{long}}}{L}$:
> $$f_{1,\text{lump}} = \frac{\sqrt{3}(5047.5\ \text{m/s})}{2\pi(2.0\ \text{m})} = 695.7\ \text{Hz}$$
> $$\text{Error} = \frac{695.7 - 630.9}{630.9} \times 100\% = +10.3\%$$
> Notice that $\sqrt{3} = 1.732$ exceeds $\pi/2 = 1.571$ by $+10.3\%$: the lumped model assumes a linear displacement profile (an artificial constraint), so Rayleigh's principle guarantees it overestimates $\omega_1$.
>
> > [!success] Answer
> > (a) $c_{\text{long}} = 5047.5\ \text{m/s}$, $c_{\text{tors}} = 3192.4\ \text{m/s}$. (b) Fixed-free: $f_{1,\text{long}} = 630.9\ \text{Hz}$, $f_{2,\text{long}} = 1892.8\ \text{Hz}$, $f_{1,\text{tors}} = 399.0\ \text{Hz}$. (c) Free-free: $f_{1,\text{long}} = 1261.9\ \text{Hz}$. (d) Lumped $\frac{1}{3}$-mass rule gives $695.7\ \text{Hz}$ ($+10.3\%$ overestimate).

---

## 6. Continuous systems: Euler-Bernoulli beams and Rayleigh-Ritz approximation

Unlike a bar stretching axially, a beam or rotating shaft vibrating transversely resists **bending curvature**, not simple slope. From mechanics of materials, the internal bending moment is $M = EI\frac{\partial^2 w}{\partial x^2}$ and the transverse shear force is $V = \frac{\partial M}{\partial x} = \frac{\partial}{\partial x}\!\left(EI\frac{\partial^2 w}{\partial x^2}\right)$. Taking the net vertical force on a differential beam slice $dx$ gives a **fourth-order spatial PDE**. Because bending stiffness scales with the fourth spatial derivative, higher beam modes stiffen rapidly as $\omega_n \propto (\beta_n L)^2$ rather than linearly. *(Rao 2019, Sec. 11.2, pp. 323 to 331)*

### 6.1 Euler-Bernoulli beam PDE and separation of variables

Neglecting shear deformation and rotary inertia (valid for slender beams where length-to-depth $L/h > 10$), the free transverse vibration of a uniform Euler-Bernoulli beam obeys *(Rao 2019, Sec. 11.2 to 11.4, pp. 324 to 332)*:

$$EI\frac{\partial^4 w}{\partial x^4} + \rho A \frac{\partial^2 w}{\partial t^2} = 0$$

Separating variables $w(x, t) = W(x)T(t)$ with $T(t) = A\cos\omega t + B\sin\omega t$ produces the fourth-order spatial eigenvalue ODE:

$$\frac{d^4 W}{dx^4} - \beta^4 W = 0, \qquad \beta^4 = \frac{\rho A \omega^2}{EI}$$

Because $\beta^4$ yields four roots ($\pm\beta$ and $\pm i\beta$), the general spatial mode shape combines circular and hyperbolic functions (from [[Advanced math- matrices, vectors & complex numbers|Advanced math: matrices, vectors & complex numbers]] Section 6.1):

$$W(x) = C_1\cos(\beta x) + C_2\sin(\beta x) + C_3\cosh(\beta x) + C_4\sinh(\beta x)$$

Once four boundary conditions determine the dimensionless eigenvalues $\beta_n L$, every natural frequency follows from a single scaling law *(Rao 2019, Sec. 11.5, p. 332)*:

$$\omega_n = (\beta_n L)^2 \sqrt{\frac{EI}{\rho A L^4}}, \qquad f_n = \frac{(\beta_n L)^2}{2\pi}\sqrt{\frac{EI}{\rho A L^4}}$$

> [!tip] Quick fact
> Transverse beam natural frequencies scale with length as $f_n \propto 1/L^2$ (cutting a beam's span in half **quadruples** its bending natural frequency), whereas 1D longitudinal and torsional bar frequencies scale as $f_n \propto 1/L$ (halving length only doubles them). *(Rao 2019, Sec. 11.5, p. 332)*

### 6.2 Standard beam boundary conditions and frequency roots

At any beam end, two boundary conditions apply:
- **Simply supported (pinned):** $W = 0$ and $W'' = 0$ (zero deflection, zero bending moment).
- **Fixed (clamped):** $W = 0$ and $W' = 0$ (zero deflection, zero slope).
- **Free:** $W'' = 0$ and $W''' = 0$ (zero bending moment, zero shear force).

| End Conditions | Frequency Equation | $\beta_1 L$ | $\beta_2 L$ | $\beta_3 L$ | $(\beta_1 L)^2$ | Ratios $\omega_2/\omega_1$, $\omega_3/\omega_1$ |
|---|---|---|---|---|---|---|
| **Simply supported (pinned-pinned)** | $\sin(\beta L) = 0$ | $\pi = 3.1416$ | $2\pi = 6.2832$ | $3\pi = 9.4248$ | $9.8696$ | $4.000,\ 9.000$ |
| **Cantilever (fixed-free)** | $\cos(\beta L)\cosh(\beta L) + 1 = 0$ | $1.8751$ | $4.6941$ | $7.8548$ | $3.5160$ | $6.267,\ 17.547$ |
| **Fixed-Fixed** | $\cos(\beta L)\cosh(\beta L) - 1 = 0$ | $4.7300$ | $7.8532$ | $10.9956$ | $22.373$ | $2.757,\ 5.404$ |
| **Free-Free** (elastic modes) | $\cos(\beta L)\cosh(\beta L) - 1 = 0$ | $4.7300$ | $7.8532$ | $10.9956$ | $22.373$ | $2.757,\ 5.404$ |
| **Fixed-Pinned** | $\tan(\beta L) - \tanh(\beta L) = 0$ | $3.9266$ | $7.0686$ | $10.2102$ | $15.418$ | $3.241,\ 6.761$ |

*(Rao 2019, Sec. 11.5.1 to 11.5.5, pp. 333 to 344; verified numerically in Python)*

Notice two striking features in this table. First, **fixed-fixed** and **free-free** beams share the exact same nonzero elastic natural frequencies (free-free adds two rigid-body zero-frequency modes: translation and rotation). Second, for a **cantilever** beam, the second mode sits at $6.27\times$ the fundamental frequency, whereas for a simply supported beam the modes follow the exact squares $1 : 4 : 9 : n^2$.

### 6.3 Orthogonality of eigenfunctions and the Rayleigh / Rayleigh-Ritz method

Just as MDOF eigenvectors are orthogonal with respect to $[M]$ and $[K]$, uniform beam eigenfunctions $W_m(x)$ and $W_n(x)$ ($\omega_m \neq \omega_n$) satisfy **integral orthogonality** *(Rao 2019, Sec. 11.6, pp. 345 to 347)*:

$$\int_0^L \rho A\, W_m(x) W_n(x)\,dx = 0, \qquad \int_0^L EI\, W_m''(x) W_n''(x)\,dx = 0 \qquad (m \neq n)$$

When a beam has variable cross section $I(x)$ or carries attached masses and springs, exact closed-form PDE solutions disappear. **Rayleigh's energy method** equates maximum bending strain energy $V_{\max} = \frac{1}{2}\int_0^L EI(W'')^2\,dx$ to maximum kinetic energy $T_{\max} = \frac{1}{2}\omega^2\int_0^L \rho A W^2\,dx$ using any admissible trial shape $W(x)$ that satisfies the **geometric** (deflection and slope) boundary conditions *(Rao 2019, Sec. 5.5.3, p. 140; Rao MV, Sec. 8.8)*:

$$\omega_1^2 \le R[W] = \frac{\int_0^L EI(x)\,[W''(x)]^2\,dx}{\int_0^L \rho A(x)\,[W(x)]^2\,dx}$$

The **Rayleigh-Ritz method** extends this by taking a linear combination $W(x) = \sum_{j=1}^{N} c_j \phi_j(x)$ of $N$ admissible basis functions and setting $\partial R / \partial c_j = 0$, which reduces the continuous PDE directly to an $N \times N$ symmetric matrix eigenvalue problem $([K] - \omega^2[M])\mathbf{c} = \mathbf{0}$ (the foundation of the Finite Element Method in Rao 2019 Ch. 18).

![[vib2-06-beam-modes-and-roots.webp|480]]
*First three normalized transverse bending mode shapes $W_1(x), W_2(x), W_3(x)$ for (a) a simply supported Euler-Bernoulli beam and (b) a cantilever beam, labeled with their $\beta_n L$ roots. Computed from Rao 2019, Sec. 11.5.*

> [!example] Worked Example 7. Exact vs. Rayleigh-quotient frequencies of a steel cantilever beam
> A uniform steel cantilever beam of length $L = 1.2\ \text{m}$ has a rectangular cross section of width $b = 50\ \text{mm}$ and height $h = 20\ \text{mm}$ ($E = 200\ \text{GPa}$, $\rho = 7850\ \text{kg/m}^3$). (a) Compute the first two exact transverse bending natural frequencies $f_1$ and $f_2$. (b) Estimate $f_1$ using Rayleigh's quotient with the uniform-load static deflection shape $W(\xi) = 6\xi^2 - 4\xi^3 + \xi^4$ (where $\xi = x/L$), and compute the percentage error.
>
> **Basis:** Slender Euler-Bernoulli beam ($L/h = 60 \gg 10$); bending about the weaker horizontal neutral axis ($I = bh^3/12$).
>
> **Step 1. Section properties and frequency scale factor.**
> $$A = bh = (0.050\ \text{m})(0.020\ \text{m}) = 1.000 \times 10^{-3}\ \text{m}^2$$
> $$I = \frac{bh^3}{12} = \frac{(0.050\ \text{m})(0.020\ \text{m})^3}{12} = 3.3333 \times 10^{-8}\ \text{m}^4$$
> $$\sqrt{\frac{EI}{\rho A L^4}} = \sqrt{\frac{(200 \times 10^9\ \text{N/m}^2)(3.3333 \times 10^{-8}\ \text{m}^4)}{(7850\ \text{kg/m}^3)(1.000 \times 10^{-3}\ \text{m}^2)(1.2\ \text{m})^4}} = \sqrt{\frac{6666.7}{16.278}} = 20.238\ \text{rad/s}$$
>
> **Step 2. Part (a): Exact Euler-Bernoulli frequencies.**
> Using $\beta_1 L = 1.8751$ and $\beta_2 L = 4.6941$ from the cantilever table:
> $$\omega_1 = (1.8751)^2 (20.238\ \text{rad/s}) = (3.5160)(20.238) = 71.16\ \text{rad/s} \implies f_1 = \frac{71.16}{2\pi} = 11.32\ \text{Hz}$$
> $$\omega_2 = (4.6941)^2 (20.238\ \text{rad/s}) = (22.035)(20.238) = 445.9\ \text{rad/s} \implies f_2 = \frac{445.9}{2\pi} = 70.97\ \text{Hz}$$
>
> **Step 3. Part (b): Rayleigh's quotient with static trial shape.**
> With $\xi = x/L$, $W(\xi) = 6\xi^2 - 4\xi^3 + \xi^4$ satisfies $W(0) = 0$ and $W'(0) = 0$. Its second derivative is $W''(x) = \dfrac{1}{L^2}(12 - 24\xi + 12\xi^2) = \dfrac{12}{L^2}(1 - \xi)^2$:
> $$\int_0^1 [12(1 - \xi)^2]^2\,d\xi = 144 \int_0^1 (1 - \xi)^4\,d\xi = \frac{144}{5} = 28.800$$
> $$\int_0^1 (6\xi^2 - 4\xi^3 + \xi^4)^2\,d\xi = \frac{104}{45} = 2.3111$$
> $$(\beta_{1,R} L)^2 = \sqrt{\frac{28.800}{2.3111}} = \sqrt{12.4615} = 3.5301$$
> $$\omega_{1,R} = (3.5301)(20.238\ \text{rad/s}) = 71.44\ \text{rad/s} \implies f_{1,R} = \frac{71.44}{2\pi} = 11.37\ \text{Hz}$$
> $$\text{Error} = \frac{11.37 - 11.32}{11.32} \times 100\% = +0.40\%$$
>
> > [!success] Answer
> > (a) Exact cantilever frequencies: $f_1 = 11.32\ \text{Hz}$ and $f_2 = 70.97\ \text{Hz}$. (b) Rayleigh's quotient yields $f_{1,R} = 11.37\ \text{Hz}$ (an upper-bound overestimate of just $+0.40\%$).

---

## 7. Machinery condition monitoring and FFT fault diagnostics

On a plant floor, you cannot disassemble a 250 kW boiler feed pump every month to inspect its bearings and couplings. **Condition-based maintenance** reads a machine's health while it runs by mounting a piezoelectric **accelerometer** (covered in [[Vibrations]] Section 7.2) on each bearing housing in the horizontal (H), vertical (V), and axial (A) directions, digitizing the signal, and transforming it from the time domain into the frequency domain via the **Fast Fourier Transform (FFT)**. Every mechanical defect stamps a distinct frequency signature onto the spectrum. *(Rao MV, Sec. 10.6 to 10.8; Yelve & Naskar 2024, Ch. 1, pp. 1 to 11)*

### 7.1 Time waveform, FFT spectrum, and RMS velocity severity

A raw time waveform mixes every vibration source (unbalance, gear mesh, bearing impacts, and structural noise) into one tangled trace. An FFT analyzer splits that trace into discrete frequency bins of width $\Delta f = 1 / T_{\text{rec}}$ (where $T_{\text{rec}}$ is the total sampling window). To prevent high-frequency components from folding down as false low-frequency peaks (**aliasing**), the sampling rate $f_s$ must satisfy the **Nyquist-Shannon sampling theorem**:

$$f_s > 2 f_{\max} \qquad (\text{industrial analyzers typically use } f_s \ge 2.56 f_{\max})$$

Among the three kinematic metrics (displacement, velocity, acceleration), **broadband RMS velocity** ($v_{\text{rms}}$ in $\text{mm/s}$, integrated from the accelerometer signal over $10\ \text{Hz}$ to $1000\ \text{Hz}$) is the universal plant severity indicator because dynamic stress in a vibrating component is directly proportional to vibration velocity across the medium-frequency band ($10$ to $1000\ \text{Hz}$). Displacement dominates low-frequency faults ($< 10\ \text{Hz}$); acceleration dominates high-frequency bearing and gear impacts ($> 1000\ \text{Hz}$). *(Rao MV, Sec. 10.7; ISO 20816-3)*

### 7.2 ISO 20816-3 vibration severity zones

*ISO 20816-3* (which replaced *ISO 10816-3* as the governing industrial rotating-machinery standard)[^iso-10816] grades broadband RMS velocity into four operating zones:
- **Zone A:** Newly commissioned machinery (good).
- **Zone B:** Acceptable for unrestricted long-term operation (satisfactory).
- **Zone C:** Unsatisfactory for continuous operation; schedule corrective maintenance (alert).
- **Zone D:** Severe vibration capable of causing imminent mechanical damage; shut down (danger).

| ISO 20816-3 Machine Group & Support | Zone A/B Limit (mm/s RMS) | Zone B/C Alert Limit (mm/s RMS) | Zone C/D Danger Limit (mm/s RMS) |
|---|---|---|---|
| **Group 2** (medium machines, $15$ to $300\ \text{kW}$, rigid support) | $1.4$ | $2.8$ | $4.5$ |
| **Group 2** (medium machines, $15$ to $300\ \text{kW}$, flexible support) | $2.3$ | $4.5$ | $7.1$ |
| **Group 1** (large machines, $> 300\ \text{kW}$, rigid support) | $2.3$ | $4.5$ | $7.1$ |
| **Group 1** (large machines, $> 300\ \text{kW}$, flexible support) | $3.5$ | $7.1$ | $11.0$ |

*(ISO 20816-3:2022, Annex A, Table A.1)*

> [!tip] Quick fact
> When evaluating a medium industrial motor or pump ($15$ to $300\ \text{kW}$) bolted to a rigid concrete base, **$2.8\ \text{mm/s}$ RMS** is the ISO 20816-3 Zone B/C alert boundary and **$4.5\ \text{mm/s}$ RMS** is the Zone C/D danger boundary. *(ISO 20816-3)*

### 7.3 Spectral fault signatures of rotating machinery

Denote the shaft running speed in Hz as $1\times = N / 60$. The diagnostic table below maps the six classic plant-floor faults to their FFT frequency signatures and phase/directional clues:

| Fault Mechanism | Dominant FFT Peaks | Directional & Phase Signature | Physical Cause |
|---|---|---|---|
| **Mass unbalance** | Strong $1\times$ radial; low harmonics | Radial (H, V) $\gg$ Axial; $90^\circ$ phase difference between H and V; amplitude $\propto N^2$ | Eccentric center of mass ($F_0 = m_0 e \omega^2$) |
| **Shaft misalignment** | High $1\times$ and $2\times$ (sometimes $3\times$) | **High Axial** vibration ($\ge 50\%$ of radial); **$180^\circ$ phase shift** across coupling | Angular or parallel offset forces coupling twice per rev |
| **Mechanical looseness** | Rich harmonics $1\times, 2\times, 3\times, \dots, 8\times$ and half-orders ($0.5\times, 1.5\times$) | Directional (highest in direction of loose foot/bolt); unstable phase | Impacting/clipping of waveform creates broad harmonic comb |
| **Oil whirl / oil whip** (journal bearings) | **Sub-synchronous** peak at **$0.42\times$ to $0.48\times$** | Radial; in fluid-film bearings, whirl tracks $0.45\times$ until locking onto $f_{n1}$ (**oil whip**) | Self-excited hydrodynamic oil-wedge circulation at average oil speed ($\approx 0.45\omega$) |
| **Gear mesh defect** | **GMF** $= Z_p f_p = Z_g f_g$ plus **sidebands** at $\text{GMF} \pm k f_{\text{shaft}}$ | Radial and axial; sideband spacing identifies **which shaft** carries the cracked/eccentric gear | Tooth-impact modulation once per revolution of the faulty gear |
| **Rolling-element bearing defect** | Non-integer multiples: **BPFO, BPFI, BSF, FTF** and harmonics | Radial; BPFI carries $1\times$ sidebands as inner race rotates through load zone | Ball/roller strikes spall on raceway at fixed kinematic rate |

*(Rao MV, Sec. 10.8; Yelve & Naskar 2024, Ch. 1, pp. 1 to 11)*

> [!note] Journal bearing condition monitoring (Yelve & Naskar 2024, Ch. 1)
> Fluid-film journal bearings contain no rolling elements and produce no BPFO or BPFI peaks. Instead, bearing wear, excessive radial clearance, and lubricant viscosity drop alter the hydrodynamic oil-film stiffness and damping. That change excites **sub-synchronous oil whirl** ($0.42\times$ to $0.48\times$) and higher shaft-speed harmonics ($2\times, 3\times$) when shaft-to-bush rub begins. Orbit plots from orthogonal proximity probes detect the transition from a smooth circular orbit to an inward-looped figure-eight whirl orbit before seizure occurs. *(Yelve & Naskar 2024, Ch. 1, pp. 1 to 11)*

### 7.4 Rolling-element bearing defect frequencies and failure stages

For a rolling-element bearing with $N_b$ balls/rollers, ball diameter $B_d$, pitch diameter $P_d$, contact angle $\phi$, stationary outer race, and inner race rotating at shaft frequency $f_r = N/60$, pure rolling kinematics yields four exact **characteristic fault frequencies** *(Rao MV, Sec. 10.8)*:

$$\text{FTF} = \frac{f_r}{2}\left(1 - \frac{B_d}{P_d}\cos\phi\right) \qquad \text{(Fundamental Train / Cage Frequency)}$$

$$\text{BPFO} = \frac{N_b f_r}{2}\left(1 - \frac{B_d}{P_d}\cos\phi\right) = N_b \cdot \text{FTF} \qquad \text{(Ball Pass Frequency Outer Race)}$$

$$\text{BPFI} = \frac{N_b f_r}{2}\left(1 + \frac{B_d}{P_d}\cos\phi\right) \qquad \text{(Ball Pass Frequency Inner Race)}$$

$$\text{BSF} = \frac{P_d}{2 B_d} f_r \left[ 1 - \left(\frac{B_d}{P_d}\cos\phi\right)^2 \right] \qquad \text{(Ball Spin Frequency)}$$

Notice the sanity identity: $\text{BPFO} + \text{BPFI} = N_b f_r$ (always exact, because every ball passes both a fixed outer-race point and a rotating inner-race point in combined relative revolution!). Because a defect on a ball strikes **both** races once per ball spin, ball defects often show strongly at $2 \times \text{BSF}$.

Bearing degradation progresses through **four diagnostic stages**:
1. **Stage 1 (microscopic subsurface fatigue):** ultrasonic acoustic emission ($20$ to $60\ \text{kHz}$); normal velocity FFT looks completely clean.
2. **Stage 2 (tiny spall):** impacts ring the bearing's own natural frequency ($500$ to $2000\ \text{Hz}$); **high-frequency envelope demodulation** extracts BPFO/BPFI sidebands early.
3. **Stage 3 (visible raceway spalling):** discrete BPFO/BPFI/BSF peaks and their harmonics rise directly in the standard velocity FFT spectrum.
4. **Stage 4 (severe wear / imminent seizure):** discrete bearing peaks blur into a **raised broadband noise floor** ("haystack") as radial clearance grows and metal rubs; immediate shutdown is required.

![[vib2-07-fft-fault-diagnostics.webp|480]]
*Annotated FFT vibration spectrum for a 1780 RPM motor driving a 24-tooth pinion on 6208 ball bearings (Worked Example 8) with peaks for $0.45\times$ oil whirl, $1\times$ unbalance, $2\times$ misalignment, $1\times$ and $2\times$ BPFO outer-race bearing peaks, and GMF with $\pm 1\times$ sidebands against the ISO 20816-3 Zone B/C alert line.*

> [!example] Worked Example 8. FFT fault-frequency audit for a motor-gearbox train
> A 4-pole induction motor running at $N = 1780\ \text{rpm}$ drives a single-stage spur gearbox (input pinion $Z_p = 24$ teeth, output gear $Z_g = 72$ teeth). The input shaft is supported by 6208 deep-groove ball bearings ($N_b = 9$, $B_d = 11.906\ \text{mm}$, $P_d = 60.0\ \text{mm}$, contact angle $\phi = 0^\circ$). (a) Compute $1\times$, $2\times$, the oil-whirl band (for reference), all four bearing defect frequencies (FTF, BPFO, BPFI, BSF), the gear mesh frequency (GMF), and the input-shaft sidebands around GMF. (b) A maintenance FFT spectrum shows dominant radial peaks at $107.0\ \text{Hz}$, $214.0\ \text{Hz}$, and $321.0\ \text{Hz}$ (with overall velocity $3.6\ \text{mm/s}$ RMS on a rigid base). Diagnose the fault and ISO 20816-3 severity zone.
>
> **Basis:** Pure rolling bearing kinematics (stationary outer race); Group 2 medium machine on rigid support (ISO 20816-3).
>
> **Step 1. Shaft speeds and geometry ratio.**
> $$f_r = 1\times = \frac{1780\ \text{rpm}}{60\ \text{s/min}} = 29.667\ \text{Hz}, \qquad 2\times = 59.33\ \text{Hz}$$
> $$\text{Oil-whirl reference band } (0.42\times \text{ to } 0.48\times) = 12.46\ \text{Hz to } 14.24\ \text{Hz}$$
> $$\frac{B_d}{P_d}\cos\phi = \frac{11.906\ \text{mm}}{60.0\ \text{mm}}\cos(0^\circ) = 0.19843$$
>
> **Step 2. Bearing defect frequencies (6208 bearing).**
> $$\text{FTF} = \frac{29.667\ \text{Hz}}{2}(1 - 0.19843) = 11.89\ \text{Hz}\ (0.401\times)$$
> $$\text{BPFO} = \frac{9(29.667\ \text{Hz})}{2}(1 - 0.19843) = 107.01\ \text{Hz}\ (3.607\times)$$
> $$\text{BPFI} = \frac{9(29.667\ \text{Hz})}{2}(1 + 0.19843) = 159.99\ \text{Hz}\ (5.393\times)$$
> $$\text{BSF} = \frac{60.0\ \text{mm}}{2(11.906\ \text{mm})}(29.667\ \text{Hz})\left[1 - (0.19843)^2\right] = 71.81\ \text{Hz}\ (2.421\times)$$
> Sanity check: $\text{BPFO} + \text{BPFI} = 107.01 + 159.99 = 267.00\ \text{Hz} = 9 \times 29.667\ \text{Hz} = N_b f_r$.
>
> **Step 3. Gear mesh frequency and sidebands.**
> $$\text{GMF} = Z_p f_r = (24)(29.667\ \text{Hz}) = 712.00\ \text{Hz}$$
> $$f_{\text{out}} = f_r \frac{Z_p}{Z_g} = (29.667\ \text{Hz})\frac{24}{72} = 9.889\ \text{Hz}$$
> $$\text{GMF} \pm 1\times = 712.00 \pm 29.67 = 682.33\ \text{Hz}\ \text{and}\ 741.67\ \text{Hz}$$
>
> **Step 4. Part (b): Fault diagnosis and ISO 20816-3 grading.**
> The measured peaks $107.0\ \text{Hz}$, $214.0\ \text{Hz}$, and $321.0\ \text{Hz}$ match $1\times\text{BPFO}$, $2\times\text{BPFO}$, and $3\times\text{BPFO}$ exactly. That match identifies a **Stage 3 outer-race spall** on the 6208 input-shaft bearing. Because $3.6\ \text{mm/s}$ RMS sits between $2.8\ \text{mm/s}$ and $4.5\ \text{mm/s}$ (Group 2, rigid support), the machine is in **ISO Zone C (Alert)**: schedule bearing replacement at the next planned outage.
>
> > [!success] Answer
> > (a) $1\times = 29.67\ \text{Hz}$, $\text{FTF} = 11.89\ \text{Hz}$, $\text{BPFO} = 107.01\ \text{Hz}$, $\text{BPFI} = 159.99\ \text{Hz}$, $\text{BSF} = 71.81\ \text{Hz}$, $\text{GMF} = 712.00\ \text{Hz}$ (sidebands $682.33\ \text{Hz}, 741.67\ \text{Hz}$). (b) Stage 3 **outer-race bearing defect** ($1\times, 2\times, 3\times\text{BPFO}$); **ISO 20816-3 Zone C (Alert)** at $3.6\ \text{mm/s}$ RMS.

---

## 8. Self-checks

> [!question]- 1. A reciprocating pump runs at $600\ \text{rpm}$ ($10\ \text{Hz}$), while its pipe support has a fundamental natural frequency of $30\ \text{Hz}$. Can the pump still excite resonance in the support?
> > [!success]- Answer
> > Yes. A reciprocating pump produces a non-sinusoidal periodic pressure pulse whose Fourier series contains integer harmonics at $10\ \text{Hz}, 20\ \text{Hz}, 30\ \text{Hz}, \dots$. Its 3rd harmonic ($3\omega = 30\ \text{Hz}$) matches $\omega_n$ ($r_3 = 1$) and excites harmonic resonance unless that harmonic's Fourier coefficient is zero.

> [!question]- 2. A heavy crate of weight $W$ is released from just touching a vertical spring platform (zero initial velocity, undamped). What is the maximum spring force developed?
> > [!success]- Answer
> > $2W$. Releasing $W$ suddenly from zero deflection is an undamped step load $F_0 = W$, whose dynamic load factor is $\text{DLF} = 2.0$. Thus $x_{\max} = 2W/k$ and $F_{\text{spring},\max} = k x_{\max} = 2W$.

> [!question]- 3. Why does a 2-DOF vehicle model using CG bounce $x$ and pitch $\theta$ have static coupling ($k_{12} \neq 0$) when $k_1 l_1 \neq k_2 l_2$, and what happens if $k_1 l_1 = k_2 l_2$?
> > [!success]- Answer
> > A pure vertical displacement $x$ creates unequal spring forces at different moment arms ($k_1 l_1$ vs. $k_2 l_2$). That imbalance produces a net pitching moment $k_{12} x = (k_2 l_2 - k_1 l_1)x$. If $k_1 l_1 = k_2 l_2$, then $k_{12} = 0$ and $m_{12} = 0$: bounce and pitch uncouple completely into pure principal coordinates.

> [!question]- 4. An engineer bolts an undamped Frahm absorber with $\mu = 0.02$ onto a variable-speed fan that sweeps from $800\ \text{rpm}$ to $1600\ \text{rpm}$ to cure a resonance at $1200\ \text{rpm}$. Why will this fail in operation?
> > [!success]- Answer
> > An undamped absorber eliminates vibration only at the single tuned speed ($1200\ \text{rpm}$) while creating two new undamped resonant peaks ($\Omega_1 \approx 1118\ \text{rpm}$ and $\Omega_2 \approx 1288\ \text{rpm}$) inside the fan's operating speed range. A variable-speed fan requires a **Den Hartog damped absorber** tuned to $f_{\text{opt}} = 1/(1+\mu)$ with optimal damping $\zeta_{\text{opt}}$.

> [!question]- 5. In a 3-DOF lumped system, Dunkerley's formula gives $12.9\ \text{rad/s}$ and Rayleigh's quotient with a trial vector gives $14.6\ \text{rad/s}$. Which direction does each approximation err, and can the true $\omega_1$ be $15.0\ \text{rad/s}$?
> > [!success]- Answer
> > Dunkerley always underestimates $\omega_1$ (lower bound) because it drops positive $1/\omega_2^2, 1/\omega_3^2$ terms; Rayleigh always overestimates $\omega_1$ (upper bound) because imposing a trial shape adds artificial constraint. Therefore the true $\omega_1$ must lie in $[12.9,\, 14.6]\ \text{rad/s}$ and **cannot** be $15.0\ \text{rad/s}$.

> [!question]- 6. Two identical steel bars of length $L$ are clamped at one end and free at the other. If you double the length to $2L$, by what factor does (a) the fundamental longitudinal frequency and (b) the fundamental transverse bending frequency change?
> > [!success]- Answer
> > (a) Longitudinal frequency scales as $1/L$, so doubling $L$ divides $f_{1,\text{long}}$ by **$2$** (half). (b) Euler-Bernoulli bending frequency scales as $1/L^2$, so doubling $L$ divides $f_{1,\text{bend}}$ by **$4$** (one-quarter).

> [!question]- 7. A motor-pump train at $1800\ \text{rpm}$ ($30\ \text{Hz}$) shows strong $30\ \text{Hz}$ and $60\ \text{Hz}$ peaks with high axial vibration and a $180^\circ$ axial phase reversal across the coupling. Unbalance or misalignment?
> > [!success]- Answer
> > **Shaft misalignment.** Pure mass unbalance produces a dominant $1\times$ radial peak with minimal axial vibration and a $90^\circ$ H-to-V phase shift. High axial vibration paired with $1\times / 2\times$ peaks and a $180^\circ$ phase shift across the coupling is the textbook signature of misalignment.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Transient step overshoot or impulse peak (SDOF)
- **Spot it:** Keywords "suddenly applied constant force", "dropped from zero height", "impulse $J$ in $\text{N}\cdot\text{s}$", or "dynamic load factor".
- **3-Minute Steps:**
  1. Compute $\omega_n = \sqrt{k/m}$, $\zeta = c/(2\sqrt{km})$, and $\omega_d = \omega_n\sqrt{1-\zeta^2}$.
  2. For a sudden step $F_0$: $x_{\text{st}} = F_0/k$, $\text{DLF} = 1 + \exp(-\zeta\pi/\sqrt{1-\zeta^2})$ (or $2.0$ if undamped), $x_{\max} = \text{DLF}\cdot x_{\text{st}}$.
  3. For an impulse $J$: initial velocity is $v_0 = J/m$; if undamped, $x_{\max} = J/(m\omega_n)$.
- **Traps & conventions:** Do not confuse impulse $J = F\Delta t$ ($\text{N}\cdot\text{s}$) with peak force $F_0$ ($\text{N}$).
- **Sanity check:** For any damped sudden step, $1.0 < \text{DLF} < 2.0$.

### Pattern 2: 2-DOF natural frequencies and mode shapes
- **Spot it:** Two masses with two or three springs, two-rotor shaft, or bounce-and-pitch rigid body.
- **3-Minute Steps:**
  1. Assemble symmetric $2\times 2$ $[M]$ and $[K]$ (using $T$ and $V$ via Lagrange if rotational or geared).
  2. Expand $\det([K] - \omega^2[M]) = 0$ into $a(\omega^2)^2 + b(\omega^2) + c = 0$ and solve with the quadratic formula.
  3. Plug $\omega_1^2$ and $\omega_2^2$ back into row 1 to get $U_2/U_1 = -(k_{11} - m_{11}\omega^2)/(k_{12} - m_{12}\omega^2)$.
- **Traps & conventions:** Watch the sign on off-diagonal $k_{12}$ (negative for a coupling spring between $x_1$ and $x_2$). Remember to take the square root of $\omega^2$ and divide by $2\pi$ if asked for Hz.
- **Sanity check:** Mode 1 (lower $\omega_1$) is in-phase; Mode 2 (higher $\omega_2$) is out-of-phase. Check $\mathbf{u}^{(1)T}[M]\mathbf{u}^{(2)} = 0$.

### Pattern 3: Dynamic vibration absorber (Frahm or Den Hartog)
- **Spot it:** "Tuned mass damper", "absorber mass $m_2$ and spring $k_2$", "stop vibration at speed $N$", or "split resonant frequencies".
- **3-Minute Steps:**
  1. Convert speed to $\omega = 2\pi N / 60$.
  2. For Frahm undamped sizing from max absorber stroke $X_2$: $k_2 = F_0 / X_2$, then $m_2 = k_2 / \omega^2$, then $\mu = m_2 / m_1$.
  3. Split resonances: $(\Omega_{1,2}/\omega_1)^2 = (1 + \mu/2) \mp \sqrt{\mu + \mu^2/4}$.
  4. For Den Hartog damped tuning: $f_{\text{opt}} = 1/(1+\mu)$, $\zeta_{\text{opt}} = \sqrt{3\mu / [8(1+\mu)^3]}$, peak $M = \sqrt{1 + 2/\mu}$.
- **Traps & conventions:** In Den Hartog's formula, $c_2 = 2\zeta_{\text{opt}}m_2\omega_1$ uses primary frequency $\omega_1$, not $\omega_a$.
- **Sanity check:** $\Omega_1 < \omega_1 < \Omega_2$, and $\Omega_1\Omega_2 = \omega_1^2$ when $\omega_a = \omega_1$.

### Pattern 4: MDOF Dunkerley and Rayleigh bounds
- **Spot it:** 3-DOF frame or multi-mass shaft asking for an estimate or bracket of the fundamental frequency $\omega_1$.
- **3-Minute Steps:**
  1. Dunkerley lower bound: $\omega_{1,D} = 1 / \sqrt{\sum m_i a_{ii}}$.
  2. Rayleigh upper bound: pick a smooth trial vector $\mathbf{u}$ (e.g., $\{1,2,3\}^T$ or static deflections) and compute $\omega_{1,R} = \sqrt{(\mathbf{u}^T[K]\mathbf{u})/(\mathbf{u}^T[M]\mathbf{u})}$.
- **Traps & conventions:** Dunkerley uses the diagonal of the **flexibility** matrix $[a] = [K]^{-1}$, not $[K]$ itself.
- **Sanity check:** $\omega_{1,D}$ must always be strictly smaller than $\omega_{1,R}$.

### Pattern 5: Continuous 1D wave and Euler-Bernoulli beam natural frequencies
- **Spot it:** "Uniform bar", "torsional shaft", "taut string", "cantilever beam", or "simply supported beam" with $E, G, \rho, I, A, L$.
- **3-Minute Steps:**
  1. Identify wave (2nd-order) vs. bending (4th-order):
     - String/bar/shaft: compute $c = \sqrt{P/\rho_L}$, $\sqrt{E/\rho}$, or $\sqrt{G/\rho}$; then $f_1 = c/(2L)$ (fixed-fixed or free-free) or $f_1 = c/(4L)$ (fixed-free).
     - Beam: pick $\beta_n L$ from boundary conditions ($\pi$ pinned-pinned, $1.8751$ cantilever, $4.7300$ fixed-fixed/free-free, $3.9266$ fixed-pinned) and compute $f_n = \frac{(\beta_n L)^2}{2\pi}\sqrt{EI/(\rho A L^4)}$.
- **Traps & conventions:** Convert $E, G$ from GPa to Pa ($10^9$), and dimensions $b, h$ from mm to m ($10^{-3}$) before computing $I = bh^3/12$ and $A = bh$.
- **Sanity check:** Typical steel wave speeds are $c_{\text{long}} \approx 5050\ \text{m/s}$ and $c_{\text{tors}} \approx 3190\ \text{m/s}$.

### Pattern 6: FFT bearing and gearbox fault frequencies
- **Spot it:** Shaft rpm $N$, bearing geometry ($N_b, B_d, P_d, \phi$), gear tooth counts ($Z_p, Z_g$), or measured FFT peak frequencies.
- **3-Minute Steps:**
  1. Compute $f_r = N/60$ ($1\times$) and $\gamma = (B_d/P_d)\cos\phi$.
  2. $\text{FTF} = 0.5 f_r(1 - \gamma)$, $\text{BPFO} = N_b \cdot \text{FTF}$, $\text{BPFI} = 0.5 N_b f_r(1 + \gamma)$, $\text{BSF} = \frac{P_d}{2B_d}f_r(1 - \gamma^2)$.
  3. $\text{GMF} = Z_p f_p = Z_g f_g$; sidebands sit at $\text{GMF} \pm k f_{\text{shaft}}$.
- **Traps & conventions:** Keep $B_d$ and $P_d$ in the same unit (mm/mm is fine since it is a ratio). Match fault frequency to the shaft rpm of that specific gear or bearing (input vs. output shaft).
- **Sanity check:** $\text{BPFO} + \text{BPFI}$ must equal $N_b f_r$ exactly, and $\text{BPFO} < \text{BPFI}$ always.

---

## Appendix A. Formula sheet

### General SDOF forcing (periodic & transient)

| Quantity | Formula | Units / Notes |
|---|---|---|
| Unit impulse response ($\zeta < 1$) | $h(t) = \dfrac{1}{m\omega_d}e^{-\zeta\omega_n t}\sin(\omega_d t)$ | $\text{m}/(\text{N}\cdot\text{s})$, $t \ge 0$ |
| Duhamel convolution integral | $x(t) = \int_0^t F(\tau)h(t - \tau)\,d\tau$ | Zero initial conditions |
| Damped step response DLF | $\text{DLF}_{\text{step}} = 1 + \exp\!\left(-\dfrac{\zeta\pi}{\sqrt{1-\zeta^2}}\right)$ | $\text{DLF} = 2$ if $\zeta = 0$; peak at $t_p = \pi/\omega_d$ |
| Periodic Fourier harmonic response | $X_n = \dfrac{\sqrt{a_n^2 + b_n^2}}{k\sqrt{(1 - r_n^2)^2 + (2\zeta r_n)^2}}$ | $r_n = n\omega/\omega_n$ |

### 2-DOF, absorbers, and MDOF modal analysis

| Quantity | Formula | Units / Notes |
|---|---|---|
| Lagrange's equation | $\dfrac{d}{dt}\!\left(\dfrac{\partial T}{\partial \dot{q}_i}\right) - \dfrac{\partial T}{\partial q_i} + \dfrac{\partial D}{\partial \dot{q}_i} + \dfrac{\partial V}{\partial q_i} = Q_i$ | $D = \frac{1}{2}\sum c_k \dot{\Delta}_k^2$ |
| Frahm absorber tuning & stroke | $\omega_a = \sqrt{\dfrac{k_2}{m_2}} = \omega,\quad |X_2| = \dfrac{F_0}{k_2}$ | $X_1 = 0$ at $\omega = \omega_a$ |
| Frahm split resonances ($\omega_a = \omega_1$) | $\left(\dfrac{\Omega_{1,2}}{\omega_1}\right)^2 = 1 + \dfrac{\mu}{2} \mp \sqrt{\mu + \dfrac{\mu^2}{4}}$ | $\mu = m_2/m_1$ |
| Den Hartog optimal absorber | $f_{\text{opt}} = \dfrac{1}{1+\mu},\quad \zeta_{\text{opt}} = \sqrt{\dfrac{3\mu}{8(1+\mu)^3}}$ | Peak $|X_1/X_{\text{st}}| = \sqrt{1 + 2/\mu}$ |
| MDOF eigenvalue problem | $([K] - \omega^2[M])\mathbf{X} = \mathbf{0}$ | $[X]^T[M][X] = [I]$, $[X]^T[K][X] = [\omega_i^2]$ |
| Modal initial conditions | $\boldsymbol{\eta}(0) = [X]^T[M]\mathbf{x}(0),\quad \dot{\boldsymbol{\eta}}(0) = [X]^T[M]\dot{\mathbf{x}}(0)$ | $\mathbf{x}(t) = [X]\boldsymbol{\eta}(t)$ |
| Rayleigh proportional damping | $[C] = \alpha[M] + \beta[K],\quad \zeta_i = \dfrac{\alpha}{2\omega_i} + \dfrac{\beta\omega_i}{2}$ | $\alpha$ ($\text{s}^{-1}$), $\beta$ ($\text{s}$) |
| Rayleigh & Dunkerley bounds | $\dfrac{1}{\sum m_i a_{ii}} \le \omega_1^2 \le \dfrac{\mathbf{u}^T[K]\mathbf{u}}{\mathbf{u}^T[M]\mathbf{u}}$ | Lower bound $\le \omega_1^2 \le$ upper bound |

### Continuous systems (1D wave & Euler-Bernoulli beams)

| Quantity | Formula | Units / Notes |
|---|---|---|
| 1D wave PDE & speeds | $\dfrac{\partial^2 u}{\partial t^2} = c^2\dfrac{\partial^2 u}{\partial x^2}$ | $c = \sqrt{P/\rho_L}$ (string), $\sqrt{E/\rho}$ (bar), $\sqrt{G/\rho}$ (shaft) |
| 1D wave natural frequencies | $f_n = \dfrac{nc}{2L}$ (fixed-fixed, free-free); $f_n = \dfrac{(2n-1)c}{4L}$ (fixed-free) | Hz; $n = 1, 2, 3, \dots$ |
| Euler-Bernoulli beam PDE | $EI\dfrac{\partial^4 w}{\partial x^4} + \rho A\dfrac{\partial^2 w}{\partial t^2} = 0$ | Slender beam ($L/h > 10$) |
| Beam natural frequencies | $\omega_n = (\beta_n L)^2\sqrt{\dfrac{EI}{\rho A L^4}}$ | $\beta_1 L = \pi$ (SS), $1.8751$ (cant.), $4.7300$ (FF/FrFr), $3.9266$ (FP) |
| Continuous Rayleigh quotient | $\omega_1^2 \le \dfrac{\int_0^L EI(W'')^2\,dx}{\int_0^L \rho A W^2\,dx}$ | Admissible $W(x)$ satisfies geometric BCs |

### Machinery FFT diagnostics

| Quantity | Formula | Units / Notes |
|---|---|---|
| Nyquist criterion & FFT bin | $f_s > 2f_{\max},\quad \Delta f = \dfrac{1}{T_{\text{rec}}}$ | Hz |
| Shaft speed & Gear Mesh | $f_r = 1\times = \dfrac{N}{60},\quad \text{GMF} = Z_p f_p = Z_g f_g$ | Sidebands at $\text{GMF} \pm k f_{\text{shaft}}$ |
| Bearing FTF & BPFO | $\text{FTF} = \dfrac{f_r}{2}\left(1 - \dfrac{B_d}{P_d}\cos\phi\right),\quad \text{BPFO} = N_b \cdot \text{FTF}$ | Stationary outer race |
| Bearing BPFI & BSF | $\text{BPFI} = \dfrac{N_b f_r}{2}\left(1 + \dfrac{B_d}{P_d}\cos\phi\right),\quad \text{BSF} = \dfrac{P_d}{2B_d}f_r\left[1 - \left(\dfrac{B_d}{P_d}\cos\phi\right)^2\right]$ | Check $\text{BPFO} + \text{BPFI} = N_b f_r$ |

---

## Appendix B. Board traps

1. **Assuming a periodic force only resonates when $\omega = \omega_n$.** Any nonzero Fourier harmonic $n\omega = \omega_n$ triggers resonance.
2. **Using $\text{DLF} = 1$ for a suddenly dropped weight.** A sudden undamped step load produces **twice** the static deflection and stress ($\text{DLF} = 2$).
3. **Confusing static and dynamic coupling.** Static coupling lives in off-diagonal $[K]$ ($k_{12} \neq 0$); dynamic coupling lives in off-diagonal $[M]$ ($m_{12} \neq 0$). Both depend on your choice of coordinates.
4. **Assuming an undamped Frahm absorber works on variable-speed machines.** It creates two new undamped resonances $\Omega_1 < \omega_1 < \Omega_2$ right beside the old peak.
5. **Using $\omega_a$ instead of $\omega_1$ in Den Hartog's damping formula.** Den Hartog defines $\zeta_2 = c_2 / (2m_2\omega_1)$, referenced to the primary natural frequency $\omega_1$.
6. **Checking $\mathbf{X}^{(1)T}\mathbf{X}^{(2)} = 0$ on MDOF mode shapes.** Generalized eigenvectors are orthogonal with respect to $[M]$ and $[K]$, not Euclidean dot products, unless $[M] = m[I]$.
7. **Forgetting to divide by $m$ in $h(t)$ when comparing textbooks.** Rao (2019) defines $F(t) = f(t)/m$ and writes $h(t) = \frac{1}{\omega_d}e^{-\zeta\omega_n t}\sin\omega_d t$; when forcing is in Newtons ($f(t)$), the $1/m$ factor must be included.
8. **Plugging $[K]$ instead of $[K]^{-1}$ into Dunkerley's formula.** Dunkerley sums $m_i a_{ii}$ using the **flexibility** influence coefficients $a_{ii}$ (m/N) rather than stiffnesses $k_{ii}$ (N/m).
9. **Scaling a beam's natural frequency as $1/L$ instead of $1/L^2$.** Bars and shafts scale as $1/L$, whereas Euler-Bernoulli beams scale as $1/L^2$.
10. **Using $f_1 = c/(2L)$ for a fixed-free rod or shaft.** Fixed-free 1D wave systems have a quarter-wavelength fundamental ($f_1 = c/(4L)$) and only odd harmonics ($1, 3, 5, \dots$).
11. **Confusing oil whirl ($0.42\times$ to $0.48\times$) with cage frequency FTF ($\approx 0.40\times$).** Oil whirl occurs only in fluid-film journal bearings; FTF occurs in rolling-element bearings and usually appears as sidebands around BPFO or BSF rather than a standalone high-amplitude sub-synchronous peak.
12. **Mixing input and output shaft speeds when reading GMF sidebands.** Both gears share one GMF, but sideband spacing $\Delta f$ equals the running speed of the **specific faulty gear's shaft**.

---

## Appendix C. Source index

### Rao, *Vibration of Continuous Systems* (2nd ed., Wiley, 2019)

| Section / Pages | Content | Where used |
|---|---|---|
| Sec. 1.10 to 1.11 (pp. 24 to 28) | Periodic functions, Fourier series, Fourier integrals | Section 1.1 |
| Sec. 2.1.2 to 2.1.3 (pp. 41 to 43) | Complex frequency response $H(i\omega)$, Duhamel's convolution integral, Example 2.1 | Sections 1.1, 1.2, Worked Example 1 |
| Sec. 2.2.1 to 2.2.6 (pp. 43 to 60) | MDOF eigenvalue problem, orthogonality, modal analysis, Example 2.2, proportional & general damping | Section 4, Worked Example 4 |
| Ch. 5, Sec. 5.5.3 (p. 140) | Rayleigh-Ritz variational approximation | Section 6.3 |
| Ch. 8 (pp. 209 to 235) | Transverse vibration of taut strings, separation of variables | Section 5.1, 5.2 |
| Ch. 9 (pp. 239 to 255) | Longitudinal vibration of uniform bars, boundary conditions, end mass | Section 5.1, 5.2, Worked Example 6 |
| Ch. 10 (pp. 277 to 295) | Torsional vibration of circular shafts | Section 5.1, 5.2, Worked Example 6 |
| Ch. 11 (pp. 323 to 355) | Euler-Bernoulli beam PDE, five boundary conditions, mode orthogonality | Section 6.1 to 6.3, Worked Example 7 |

### Supplementary textbooks and standards

| Source | Sections / Clauses | Where used |
|---|---|---|
| Rao, *Mechanical Vibrations* (6e, Pearson, 2017) | Ch. 4 to 10 (Fourier, 2-DOF, Lagrange, Rayleigh/Dunkerley/Holzer, absorbers, diagnostics) | Sections 1 to 4, 7 |
| Thomson & Dahleh, *Theory of Vibration with Applications* (5e, 1998) | Ch. 4 to 8 (step DLF, SRS, 2-DOF beating, Lagrange, Holzer) | Sections 1.3, 2.3, 4.3 |
| Den Hartog, *Mechanical Vibrations* (4e, Dover, 1985) | Sec. 3.2 to 3.3 (Frahm absorber, fixed-points optimal damped absorber) | Section 3.1, 3.2, Worked Example 3 |
| Yelve & Naskar (eds.), *Vibration Engineering* (CRC Press, 2024) | Ch. 1 (pp. 1 to 11, journal bearing vibration condition monitoring), Ch. 3 (vibration control) | Sections 3.3, 7.3 |
| *ISO 20816-3:2022* | Annex A, Table A.1 (industrial rotating machinery severity zones A to D) | Section 7.2, Worked Example 8 |

### Figure inventory (`Images/`)

| File | Section | Description & Data Basis |
|---|---|---|
| `vib2-01-duhamel-impulse-step.webp` | Section 1 | Duhamel impulse-train decomposition and normalized SDOF unit-step DLF curves for $\zeta = 0$ to $1.0$ |
| `vib2-02-2dof-modes-and-coupling.webp` | Section 2 | 2-DOF three-spring schematic with Mode 1 / Mode 2 vectors and weakly coupled beat time traces |
| `vib2-03-dynamic-vibration-absorber.webp` | Section 3 | Primary mass magnification $|X_1/X_{\mathrm{st}}|$ comparing bare SDOF, Frahm absorber, and Den Hartog optimal absorber ($\mu = 0.05$) |
| `vib2-04-mdof-modal-decoupling.webp` | Section 4 | Modal uncoupling schematic $\mathbf{x} = [X]\boldsymbol{\eta}$ and Rayleigh proportional damping curve $\zeta(\omega)$ from Worked Example 5 |
| `vib2-05-wave-equation-modes.webp` | Section 5 | First three normalized spatial mode shapes $W_n(x)$ for fixed-fixed, fixed-free, and free-free 1D wave systems |
| `vib2-06-beam-modes-and-roots.webp` | Section 6 | First three Euler-Bernoulli transverse beam mode shapes for simply supported and cantilever beams with $\beta_n L$ roots |
| `vib2-07-fft-fault-diagnostics.webp` | Section 7 | Annotated FFT velocity spectrum for Worked Example 8 (1780 RPM motor, 6208 bearing, 24-tooth pinion) with ISO 20816-3 Zone B/C line |

[^rao-h-norm]: In *Vibration of Continuous Systems* (2nd ed., 2019, Eq. 2.58, p. 42), Rao divides the equation of motion by $m$ first, defining $F(t) = f(t)/m$ and writing $h(t) = \frac{1}{\omega_d}e^{-\zeta\omega_n t}\sin\omega_d t$. When the forcing function $F(t)$ is kept in Newtons (as in *Mechanical Vibrations* 6e and standard board problems), the unit impulse response carries the factor $1/m$: $h(t) = \frac{1}{m\omega_d}e^{-\zeta\omega_n t}\sin\omega_d t$.
[^rao-ex22-misprint]: In Rao (2019, Example 2.2, Eq. E2.2.14, p. 51), the printed initial modal displacement vector is $\{0.61630,\ 1.27286\}^T$, which is off by a factor of $10$ (multiplying by $x_1(0) = 1.0$ instead of $0.1\ \text{m}$). The subsequent equations (E2.2.17) and (E2.2.18) use the correct values $\{0.061630,\ 0.127286\}^T$, as verified above.
[^iso-10816]: *ISO 20816-3:2022* supersedes *ISO 10816-3* (vibration measured on non-rotating parts) and *ISO 7919-3* (shaft vibration) by consolidating both into one standard while retaining the familiar Zone A/B/C/D RMS velocity thresholds for Group 1 and Group 2 industrial machines. Older Philippine board reviewers still cite *ISO 10816-3*; the numerical boundaries for Group 2 rigid ($1.4 / 2.8 / 4.5\ \text{mm/s}$) and flexible ($2.3 / 4.5 / 7.1\ \text{mm/s}$) supports are unchanged.
