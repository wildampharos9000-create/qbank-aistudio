---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Mechatronics Engineering
topic: "Robotics kinematics, dynamics & control"
subtopic:
  - "Manipulator forward/inverse kinematics & Jacobian"
  - "Trajectory planning & motion/force control"
concepts:
  - robot anatomy, revolute and prismatic joints, Gruebler-Kutzbach spatial mobility and workspace
  - standard manipulator configurations (Cartesian, cylindrical, spherical, SCARA, articulated, parallel delta)
  - accuracy, repeatability, encoder-to-tip resolution and gearbox backlash
  - spatial pose, 3D rotation matrices, Euler and roll-pitch-yaw angles, gimbal lock and homogeneous transformations
  - Denavit-Hartenberg (DH) convention, standard vs modified DH parameters and forward kinematics
  - inverse kinematics, multiple geometric branches (elbow-up vs elbow-down) and Pieper spherical-wrist decoupling
  - differential kinematics, analytical and geometric Jacobians, singularities and manipulability
  - static force-torque duality (tau = J^T F) from virtual work
  - Euler-Lagrange manipulator dynamics (M(q)qdd + C(q,qd)qd + G(q) = tau) and reflected motor inertia
  - joint-space and Cartesian-space trajectory planning (cubic, quintic and trapezoidal LSPB profiles)
  - independent joint PD/PID control with gravity compensation, computed-torque control and impedance/hybrid force control
sources:
  - "John J. Craig, Introduction to Robotics: Mechanics and Control (4th ed., Pearson), Ch. 1-9, 11"
  - "Mark W. Spong, Seth Hutchinson & M. Vidyasagar, Robot Modeling and Control (2nd ed., Wiley), Ch. 1-8"
  - "Bruno Siciliano, Lorenzo Sciavicco, Luigi Villani & Giuseppe Oriolo, Robotics: Modelling, Planning and Control (Springer), Ch. 1-4, 7-9"
  - "Saeed B. Niku, Introduction to Robotics: Analysis, Control, Applications (3rd ed., Wiley), Ch. 1-6"
  - "W. Bolton, Mechatronics: Electronic Control Systems in Mechanical and Electrical Engineering (6th ed., Pearson), Ch. 9, 19"
  - "CHED Memorandum Order No. 97, s. 2017 (BSME Mechatronics Engineering elective syllabus)"
status: unread
board-subject: MD
tags:
  - mechatronics-engineering
  - robotics-kinematics-dynamics-control
  - reading-pack
semester: 4th Year - 1st Semester
needs:
  - "[[Position, Velocity and Acceleration Analysis]]"
  - "[[Control systems]]"
  - "[[Actuators, power electronics & drives]]"
---

# Robotics kinematics, dynamics & control

> [!abstract] Overview
> - **Section 1 (Robot anatomy, mobility and workspace):** Open kinematic chains versus closed linkages, revolute and prismatic joints, spatial Gruebler-Kutzbach mobility, standard industrial configurations, and accuracy versus repeatability (Worked Example 1).
> - **Section 2 (Spatial descriptions and homogeneous transformations):** 3D rotation matrices, extrinsic versus intrinsic composition, roll-pitch-yaw angles, $4 \times 4$ homogeneous transformation matrices, and closed-form inversion (Worked Example 2).
> - **Section 3 (Denavit-Hartenberg convention and forward kinematics):** Standard DH frame assignment, the four link parameters ($a_i, \alpha_i, d_i, \theta_i$), standard versus modified DH conventions, and forward kinematics of planar and SCARA arms (Worked Example 3).
> - **Section 4 (Inverse kinematics and spherical-wrist decoupling):** Geometric and algebraic inverse solutions for 2R and 3R planar arms, elbow-up versus elbow-down branches, reachability bounds, and Pieper's spherical-wrist decoupling for 6-DOF robots (Worked Example 4).
> - **Section 5 (Differential kinematics, Jacobian and static forces):** Analytical and geometric Jacobians, kinematic singularities, Yoshikawa manipulability, and static force-torque duality $\boldsymbol{\tau} = J^T \mathbf{F}$ (Worked Example 5).
> - **Section 6 (Manipulator dynamics and trajectory planning):** Euler-Lagrange equations $M(\mathbf{q})\ddot{\mathbf{q}} + C(\mathbf{q},\dot{\mathbf{q}})\dot{\mathbf{q}} + \mathbf{G}(\mathbf{q}) = \boldsymbol{\tau}$, reflected rotor inertia suppression of coupling, cubic and quintic polynomials, and trapezoidal LSPB profiles (Worked Example 6).
> - **Section 7 (Robot motion and force control):** Independent joint PD control with gravity compensation, critically damped tuning to avoid collision overshoot, computed-torque feedback linearization, hybrid position/force control, and impedance control (Worked Example 7).
> - **Section 8 and study aids:** Seven folded self-checks, the **Board-Exam Solving Guide (Under 3 Minutes)**, Appendix A (Formula Sheet), Appendix B (Board Traps), and Appendix C (Source Index and Figure Specifications).

**Sources.** John J. Craig, *Introduction to Robotics: Mechanics and Control* (4th ed., Pearson), Ch. 1 to 9 and 11, cited as *(Craig Ch. n)*; Mark W. Spong, Seth Hutchinson, and M. Vidyasagar, *Robot Modeling and Control* (2nd ed., Wiley), Ch. 1 to 8, cited as *(Spong et al. Ch. n)*; Bruno Siciliano, Lorenzo Sciavicco, Luigi Villani, and Giuseppe Oriolo, *Robotics: Modelling, Planning and Control* (Springer), Ch. 1 to 4 and 7 to 9, cited as *(Siciliano et al. Ch. n)*; Saeed B. Niku, *Introduction to Robotics: Analysis, Control, Applications* (3rd ed., Wiley), Ch. 1 to 6, cited as *(Niku Ch. n)*; W. Bolton, *Mechatronics: Electronic Control Systems in Mechanical and Electrical Engineering* (6th ed., Pearson), Ch. 9 and 19, cited as *(Bolton Ch. n)*; and CHED Memorandum Order No. 97, Series of 2017, cited as *(CHED CMO 97 s. 2017)*. Worked examples are board-format problems built directly on these governing relations.

**How to read this pack.** Sections 1 through 4 establish the geometry of serial manipulators: how links connect, how 3D frames transform, and how joint angles map to end-effector pose and back. Section 5 connects joint velocities and torques to Cartesian tip velocity and force through the Jacobian matrix. Sections 6 and 7 bring in mass, inertia, smooth time profiles, and closed-loop feedback control.

**Assumed background.** Planar linkage kinematics, vector loops, and loop differentiation from [[Position, Velocity and Acceleration Analysis]]; transfer functions, canonical second-order step response ($\zeta, \omega_n$), steady-state error, and PID control actions from [[Control systems]]; and servomotors, cascaded servo loops, encoder resolution, reflected inertia ($J_{\text{ref}} = J_L / N_g^2$), and gearbox efficiency from [[Actuators, power electronics & drives]].

## 1. Robot anatomy, configurations, mobility and workspace

An industrial 6-axis articulated robot arm sits bolted to a steel floor pedestal inside a fenced welding cell. Its base turret swivels around a vertical axis, a heavy cast-aluminum upper arm pitches at the shoulder, a forearm swings from the elbow, and a compact three-axis wrist at the far end twists a MIG welding torch or pneumatic gripper into position. Inside each joint housing sits a permanent-magnet synchronous servomotor, an optical encoder, a fail-safe electromagnetic brake, and a zero-backlash harmonic or cycloidal gearhead with a reduction ratio $N_g$ between $50:1$ and $160:1$. Without a rigid base and a known geometric model of every link and joint, the controller cannot translate a CAD weld seam in space into the six motor shaft angles required to trace it *(Craig Ch. 1, pp. 1-18; Spong et al. Ch. 1)*.

### 1.1 Open kinematic chains, joints and spatial mobility

In [[Position, Velocity and Acceleration Analysis]], planar linkages such as the four-bar and slider-crank form **closed kinematic chains** driven by a single input crank. A serial robot manipulator is an **open kinematic chain**: rigid **links** (numbered $0$ for the fixed base up to $n$ for the end-effector flange) are joined end-to-end by **joints** (numbered $1$ to $n$), with an independent actuator driving every joint.

> [!info] Degrees of freedom (DOF) and joint types
> The **degrees of freedom (DOF)** of a manipulator equal the number of independent scalar variables required to specify the position and orientation of every link in the mechanism. Industrial robots almost exclusively use two 1-DOF lower-pair joints:
> - **Revolute joint (R):** Permits pure rotation about a single joint axis; its joint variable is an angle $\theta_i$ (rad or deg).
> - **Prismatic joint (P):** Permits pure linear translation along a single sliding axis; its joint variable is a linear displacement $d_i$ (m or mm).
>
> *(Spong et al. Ch. 1; Niku Ch. 1)*

To position and orient a rigid end effector arbitrarily in three-dimensional space requires **6 DOF**: three coordinates $(x, y, z)$ for position and three independent angles (such as roll, pitch, and yaw) for orientation. A manipulator with fewer than 6 DOF (such as a 4-DOF SCARA) is restricted to a subspace of poses. A manipulator with more than 6 DOF (such as a 7-DOF collaborative arm) is **kinematically redundant**, meaning it can hold a fixed end-effector pose while reconfiguring its elbow to avoid an obstacle.

For a general spatial mechanism with $N$ total links (including the fixed base) and $J$ joints where joint $i$ permits $f_i$ degrees of freedom, the **spatial Gruebler-Kutzbach mobility formula** gives:

$$M = 6(N - 1) - \sum_{i=1}^{J} (6 - f_i)$$

For an open serial chain made solely of $n$ revolute and prismatic joints ($f_i = 1$ for every joint, $J = n$, and $N = n + 1$ links including the ground base), the formula reduces to:

$$M = 6n - 5n = n$$

Every 1-DOF joint in a serial open chain adds exactly one degree of freedom to the robot, provided the joint axes are not geometrically collinear *(Siciliano et al. Ch. 1; Spong et al. Ch. 1)*.

> [!tip] Quick fact
> Arbitrary 3D positioning and orientation of a rigid tool requires **6 DOF** (3 position + 3 orientation). In a serial open chain of $n$ revolute or prismatic joints, $N = n + 1$ links and mobility is always $M = n$.

### 1.2 Standard industrial manipulator configurations

The first three joints of a serial manipulator (the **arm** or **regional structure**) determine the shape of its reachable volume, while the final two or three joints (the **wrist**) orient the tool.

| Configuration | First 3 joints | Workspace shape | Mechanical strengths and trade-offs | Primary industrial applications |
|---|---|---|---|---|
| **Cartesian (Gantry)** | PPP | Rectangular box | Highest structural stiffness, constant kinematics ($J = I$), no gravity coupling on horizontal axes; large floor footprint | CNC gantries, 3D printers, heavy palletizing, coordinate measuring machines |
| **Cylindrical** | RPP | Hollow cylinder | Simple radial and vertical reach, moderate stiffness; limited dexterity around obstacles | Machine tending, die-casting unloading, spot welding |
| **Spherical (Polar)** | RRP | Hollow spherical shell | Long radial reach from a compact base; telescopic boom inertia varies strongly with extension | Foundry handling, forging, legacy Unimate arms |
| **SCARA** | RRP (or RRPR) | Cylindrical annulus | Very stiff vertically (resists insertion force), compliant horizontally for peg-in-hole assembly; fast cycle times | PCB assembly, electronics pick-and-place, screwdriving |
| **Articulated (6R)** | RRR (+ 3R wrist) | Near-spherical shell | Highest workspace-to-footprint ratio and dexterity; lowest stiffness, complex nonlinear dynamics | Arc/spot welding, spray painting, sealing, assembly |
| **Parallel (Delta / Stewart)** | Closed chains | Dome / limited tilt | Motors mounted on fixed base so moving mass is tiny; ultra-high acceleration and stiffness, small workspace | High-speed food/pharma packaging (Delta), flight simulators (Stewart) |

*(Craig Ch. 1; Niku Ch. 1; Bolton Ch. 19)*

### 1.3 Workspace, accuracy, repeatability and resolution

> [!info] Reachable workspace versus dexterous workspace
> The **reachable workspace** is the set of all 3D points the end-effector reference point can touch in at least one orientation. The **dexterous workspace** is the subset of points the end effector can reach from *all* possible orientations. The dexterous workspace is always a subset of the reachable workspace.
>
> *(Craig Ch. 1; Spong et al. Ch. 1)*

Three performance metrics describe positioning quality and are frequently confused on engineering exams:

- **Control resolution** is the smallest incremental move the robot's sensors and drives can command. Connecting directly to the encoder and gear-ratio equations in [[Actuators, power electronics & drives]], a motor-mounted encoder with $N_{\text{cpr}}$ counts per revolution driving a revolute joint through gear ratio $N_g$ produces an angular joint resolution $\Delta\theta_{\text{joint}} = 2\pi / (N_{\text{cpr}} N_g)$. At full arm reach $L$, the linear tip resolution is $\Delta s = L\,\Delta\theta_{\text{joint}}$.
- **Repeatability** is the radius of the scatter cluster when the robot returns to the *same* previously taught point over many cycles. Industrial articulated arms typically achieve repeatability of $\pm 0.02\text{ to }\pm 0.10\text{ mm}$ because joint encoders and zero-backlash harmonic drives return to the same motor counts consistently.
- **Accuracy** is the distance between a *newly commanded* mathematical coordinate $(x, y, z)$ and the actual physical point reached. Accuracy is always worse than repeatability (often $0.2\text{ to }1.0\text{ mm}$ before calibration) because structural link deflection under payload, machining tolerances on link lengths, thermal expansion, and gearbox backlash shift the physical tip away from the ideal kinematic model *(Niku Ch. 1; Craig Ch. 1)*.

![[rob-01-configurations-and-workspace.webp|480]]
*SCARA (RRP) kinematic skeleton and annular workspace (a), stiffness versus dexterity trade-off across standard topologies (b), and high repeatability with poor accuracy on a commanded target (c). Based on Craig Ch. 1 and Niku Ch. 1.*

> [!tip] Quick fact
> An industrial robot is almost always **more repeatable than accurate** (repeatability $\approx \pm 0.02\text{ to }0.10\text{ mm}$, accuracy $\approx 0.2\text{ to }1.0\text{ mm}$). That is why factories "teach" weld points physically with a teach pendant rather than relying solely on uncalibrated CAD coordinates.

> [!example] Worked Example 1. Spatial mobility, tip resolution and backlash error *(Board-format worked example)*
> (a) Verify the degrees of freedom of a 6R articulated robot arm and a 4-DOF RRPR SCARA manipulator using the spatial Gruebler-Kutzbach equation. (b) The base revolute joint of an articulated arm carries a 16-bit absolute optical encoder on the motor shaft and drives the shoulder through an $N_g = 80:1$ gearhead. At full horizontal reach $L = 1.20\text{ m}$, calculate the linear tip resolution $\Delta s_{\text{res}}$ in micrometers. (c) If the gearhead has an output backlash of $1.5\text{ arcmin}$, calculate the worst-case linear tip positioning error $\Delta s_{\text{bl}}$ in millimeters at full reach and compare it to the encoder resolution.
>
> **Basis.** Rigid links; all joints are 1-DOF lower pairs ($f_i = 1$); $1\text{ arcmin} = (1/60)^\circ$.
>
> **Step 1. Spatial Gruebler-Kutzbach mobility**
> For the 6R articulated arm ($N = 7$ links including base, $J = 6$ joints with $f_i = 1$):
> $$M_{6\text{R}} = 6(7 - 1) - 6(6 - 1) = 36 - 30 = 6\text{ DOF}$$
> For the 4-DOF RRPR SCARA ($N = 5$ links including base, $J = 4$ joints with $f_i = 1$):
> $$M_{\text{SCARA}} = 6(5 - 1) - 4(6 - 1) = 24 - 20 = 4\text{ DOF}$$
>
> **Step 2. Angular and linear tip resolution from the 16-bit encoder**
> $$N_{\text{cpr}} = 2^{16} = 65\,536\text{ counts/rev}$$
> $$\Delta\theta_{\text{motor}} = \frac{2\pi\text{ rad}}{65\,536} = 9.5874 \times 10^{-5}\text{ rad}$$
> $$\Delta\theta_{\text{joint}} = \frac{\Delta\theta_{\text{motor}}}{N_g} = \frac{9.5874 \times 10^{-5}\text{ rad}}{80} = 1.1984 \times 10^{-6}\text{ rad} \quad (6.866 \times 10^{-5}{}^\circ)$$
> $$\Delta s_{\text{res}} = L\,\Delta\theta_{\text{joint}} = (1.20\text{ m})(1.1984 \times 10^{-6}\text{ rad}) = 1.438 \times 10^{-6}\text{ m} = 1.44\ \mu\text{m}$$
>
> **Step 3. Worst-case tip error from gearbox backlash**
> $$\Delta\theta_{\text{bl}} = 1.5\text{ arcmin} \times \frac{1^\circ}{60\text{ arcmin}} \times \frac{\pi\text{ rad}}{180^\circ} = 4.3633 \times 10^{-4}\text{ rad}$$
> $$\Delta s_{\text{bl}} = L\,\Delta\theta_{\text{bl}} = (1.20\text{ m})(4.3633 \times 10^{-4}\text{ rad}) = 5.236 \times 10^{-4}\text{ m} = 0.524\text{ mm}$$
>
> > [!success] Answer
> > (a) $M_{6\text{R}} = 6\text{ DOF}$ and $M_{\text{SCARA}} = 4\text{ DOF}$; (b) encoder tip resolution $\Delta s_{\text{res}} = 1.44\ \mu\text{m}$; (c) backlash tip error $\Delta s_{\text{bl}} = 0.524\text{ mm}$, which is $364\times$ larger than the encoder resolution and explains why industrial robots require near-zero-backlash harmonic or cycloidal reducers.

## 2. Spatial descriptions, rotation matrices and homogeneous transformations

In [[Position, Velocity and Acceleration Analysis]], every planar link stayed in a single $xy$-plane, so a complex exponential $r\,e^{j\theta}$ carried both length and angle. A 3D robot arm moves out of the plane: its gripper can translate along $x, y, z$ and pitch, roll, or yaw simultaneously. To track a weld point or camera target across moving links without losing track of coordinate axes, robotics replaces 2D complex numbers with $3 \times 3$ **rotation matrices** and $4 \times 4$ **homogeneous transformation matrices** *(Craig Ch. 2; Spong et al. Ch. 2)*.

### 2.1 Rotation matrices and orthogonality

Attach a right-handed Cartesian frame $\{B\}$ to a rigid body and compare its unit axes $(\hat{\mathbf{x}}_B, \hat{\mathbf{y}}_B, \hat{\mathbf{z}}_B)$ against a fixed reference frame $\{A\}$. Stacking the coordinates of $\{B\}$'s unit axes expressed in frame $\{A\}$ as columns forms the $3 \times 3$ **rotation matrix** ${}^A R_B$:

$${}^A R_B = \begin{bmatrix} {}^A\hat{\mathbf{x}}_B & {}^A\hat{\mathbf{y}}_B & {}^A\hat{\mathbf{z}}_B \end{bmatrix} = \begin{bmatrix} \hat{\mathbf{x}}_B \cdot \hat{\mathbf{x}}_A & \hat{\mathbf{y}}_B \cdot \hat{\mathbf{x}}_A & \hat{\mathbf{z}}_B \cdot \hat{\mathbf{x}}_A \\ \hat{\mathbf{x}}_B \cdot \hat{\mathbf{y}}_A & \hat{\mathbf{y}}_B \cdot \hat{\mathbf{y}}_A & \hat{\mathbf{z}}_B \cdot \hat{\mathbf{y}}_A \\ \hat{\mathbf{x}}_B \cdot \hat{\mathbf{z}}_A & \hat{\mathbf{y}}_B \cdot \hat{\mathbf{z}}_A & \hat{\mathbf{z}}_B \cdot \hat{\mathbf{z}}_A \end{bmatrix}$$

> [!info] Special Orthogonal Group $SO(3)$
> Every valid 3D rotation matrix $R \in SO(3)$ has orthonormal columns and rows and preserves handedness:
> $$R^T R = R R^T = I_3 \quad \implies \quad R^{-1} = R^T, \qquad \det(R) = +1$$
> Inverting a rotation never requires matrix Gaussian elimination: you simply take the transpose (${}^B R_A = ({}^A R_B)^T$).
>
> *(Spong et al. Ch. 2; Craig Ch. 2)*

The three **elementary (principal-axis) rotation matrices** for counterclockwise rotations (right-hand rule) about the $x$, $y$, and $z$ axes are:

$$R_x(\phi) = \begin{bmatrix} 1 & 0 & 0 \\ 0 & \cos\phi & -\sin\phi \\ 0 & \sin\phi & \cos\phi \end{bmatrix}, \quad R_y(\theta) = \begin{bmatrix} \cos\theta & 0 & \sin\theta \\ 0 & 1 & 0 \\ -\sin\theta & 0 & \cos\theta \end{bmatrix}, \quad R_z(\psi) = \begin{bmatrix} \cos\psi & -\sin\psi & 0 \\ \sin\psi & \cos\psi & 0 \\ 0 & 0 & 1 \end{bmatrix}$$

Notice the sign pattern in $R_y(\theta)$: the $+\sin\theta$ sits in row 1, column 3 (opposite to $R_x$ and $R_z$) because the cyclic right-hand order is $z \times x = y$.

### 2.2 Composition order, Euler/RPY angles and gimbal lock

Unlike 2D angles, **3D rotations do not commute** ($R_1 R_2 \neq R_2 R_1$). The multiplication order follows one strict rule:

- **Post-multiply (right-multiply)** when each successive rotation is taken about an axis of the **current (moving) frame** (intrinsic rotations, such as Z-Y-Z Euler angles): $R = R_{z}(\alpha) R_{y'}(\beta) R_{z''}(\gamma)$.
- **Pre-multiply (left-multiply)** when each successive rotation is taken about an axis of the **fixed (base) frame** (extrinsic rotations, such as X-Y-Z fixed Roll-Pitch-Yaw): starting with roll $\gamma$ about fixed $x_0$, then pitch $\beta$ about fixed $y_0$, then yaw $\alpha$ about fixed $z_0$ gives $R_{\text{RPY}} = R_z(\alpha) R_y(\beta) R_x(\gamma)$.

Because a rotation matrix has 9 entries tied together by 6 orthogonality constraints, it holds only **3 independent orientation parameters**. Three-angle sets (Euler angles or Roll-Pitch-Yaw) are compact for operators, but every three-angle representation suffers from a **representation singularity** called **gimbal lock**: for ZYX RPY angles, when pitch $\beta = \pm 90^\circ$, the first and third rotation axes align and only the sum or difference $(\alpha \pm \gamma)$ is uniquely defined. Modern robot controllers therefore interpolate 3D orientations internally using **unit quaternions** (4 parameters with $q_0^2 + q_1^2 + q_2^2 + q_3^2 = 1$) to avoid gimbal lock *(Craig Ch. 2; Siciliano et al. Ch. 2)*.

> [!tip] Quick fact
> **Multiplication order rule:** Rotate about the **current (moving)** frame $\implies$ **post-multiply** (on the right). Rotate about the **fixed (base)** frame $\implies$ **pre-multiply** (on the left). Matrix inversion of any rotation is just its transpose: $R^{-1} = R^T$.

### 2.3 Homogeneous transformation matrices

When frame $\{B\}$ is both rotated by ${}^A R_B$ and translated so its origin sits at ${}^A\mathbf{p}_B$ relative to $\{A\}$, a point $P$ with local coordinates ${}^B\mathbf{p}$ maps into frame $\{A\}$ by:

$${}^A\mathbf{p} = {}^A R_B\,{}^B\mathbf{p} + {}^A\mathbf{p}_B$$

Appending a trailing $1$ to every 3D position vector ($\tilde{\mathbf{p}} = [p_x, p_y, p_z, 1]^T$) packs rotation and translation into a single $4 \times 4$ **homogeneous transformation matrix** ${}^A T_B \in SE(3)$:

$${}^A T_B = \begin{bmatrix} {}^A R_B & {}^A\mathbf{p}_B \\ \mathbf{0}_{1\times 3} & 1 \end{bmatrix} \quad \implies \quad \begin{bmatrix} {}^A\mathbf{p} \\ 1 \end{bmatrix} = {}^A T_B \begin{bmatrix} {}^B\mathbf{p} \\ 1 \end{bmatrix}$$

Two properties make $4 \times 4$ homogeneous matrices the universal bookkeeping tool of robotics:

1. **Chaining:** Multiple link transformations multiply directly left-to-right with adjacent indices canceling: ${}^0 T_n = {}^0 T_1\,{}^1 T_2 \cdots {}^{n-1} T_n$.
2. **Closed-form inverse:** Because ${}^A R_B^{-1} = {}^A R_B^T$, the inverse transform ${}^B T_A = ({}^A T_B)^{-1}$ requires no $4 \times 4$ matrix inversion:

$${}^B T_A = ({}^A T_B)^{-1} = \begin{bmatrix} {}^A R_B^T & -{}^A R_B^T\,{}^A\mathbf{p}_B \\ \mathbf{0}_{1\times 3} & 1 \end{bmatrix}$$

Notice the common trap: the translation column of $T^{-1}$ is $-R^T \mathbf{p}$, **never** $-\mathbf{p}$ *(Craig Ch. 2; Spong et al. Ch. 2)*.

![[rob-02-frames-and-transformations.webp|480]]
*Rigid-body coordinate transformation between base frame $\{0\}$ and rotated/translated tool frame $\{B\}$, showing ${}^0\mathbf{p} = {}^0R_B\,{}^B\mathbf{p} + {}^0\mathbf{p}_B$. Based on Craig Ch. 2.*

> [!example] Worked Example 2. Forward and inverse 3D homogeneous transformation *(Board-format worked example)*
> A robot tool frame $\{B\}$ is rotated by $+60^\circ$ about the base $z_0$-axis and its origin is located at ${}^0\mathbf{p}_B = [0.40,\ 0.25,\ 0.30]^T\text{ m}$ in base frame $\{0\}$. (a) Construct the homogeneous transformation matrix ${}^0 T_B$. (b) A vision sensor on the tool detects a bolt hole at ${}^B\mathbf{p} = [0.20,\ -0.10,\ 0.05]^T\text{ m}$ in frame $\{B\}$; find its coordinates ${}^0\mathbf{p}$ in the base frame. (c) Compute the inverse transform ${}^B T_0$ and express a base fixture point ${}^0\mathbf{q} = [0.60,\ 0.50,\ 0.10]^T\text{ m}$ in tool frame $\{B\}$.
>
> **Basis.** Right-handed Cartesian frames; $\cos 60^\circ = 0.50000$, $\sin 60^\circ = 0.86603$.
>
> **Step 1. Build ${}^0 T_B$**
> $${}^0 T_B = \begin{bmatrix} \cos 60^\circ & -\sin 60^\circ & 0 & 0.40 \\ \sin 60^\circ & \cos 60^\circ & 0 & 0.25 \\ 0 & 0 & 1 & 0.30 \\ 0 & 0 & 0 & 1 \end{bmatrix} = \begin{bmatrix} 0.50000 & -0.86603 & 0 & 0.40 \\ 0.86603 & 0.50000 & 0 & 0.25 \\ 0 & 0 & 1 & 0.30 \\ 0 & 0 & 0 & 1 \end{bmatrix}$$
>
> **Step 2. Map bolt hole ${}^B\mathbf{p}$ into base frame $\{0\}$**
> $${}^0 p_x = (0.50000)(0.20\text{ m}) + (-0.86603)(-0.10\text{ m}) + 0 + 0.40\text{ m} = 0.10000 + 0.08660 + 0.40 = 0.5866\text{ m}$$
> $${}^0 p_y = (0.86603)(0.20\text{ m}) + (0.50000)(-0.10\text{ m}) + 0 + 0.25\text{ m} = 0.17321 - 0.05000 + 0.25 = 0.3732\text{ m}$$
> $${}^0 p_z = (1)(0.05\text{ m}) + 0.30\text{ m} = 0.3500\text{ m}$$
>
> **Step 3. Closed-form inverse ${}^B T_0$ and fixture coordinates ${}^B\mathbf{q}$**
> $${}^B\mathbf{p}_0 = -{}^0 R_B^T\,{}^0\mathbf{p}_B = -\begin{bmatrix} 0.50000 & 0.86603 & 0 \\ -0.86603 & 0.50000 & 0 \\ 0 & 0 & 1 \end{bmatrix} \begin{bmatrix} 0.40 \\ 0.25 \\ 0.30 \end{bmatrix} = \begin{bmatrix} -0.41651 \\ +0.22141 \\ -0.30000 \end{bmatrix}\text{ m}$$
> $${}^B q_x = (0.50000)(0.60) + (0.86603)(0.50) - 0.41651 = 0.30000 + 0.43301 - 0.41651 = 0.3165\text{ m}$$
> $${}^B q_y = (-0.86603)(0.60) + (0.50000)(0.50) + 0.22141 = -0.51962 + 0.25000 + 0.22141 = -0.0482\text{ m}$$
> $${}^B q_z = (1)(0.10) - 0.30 = -0.2000\text{ m}$$
>
> > [!success] Answer
> > (b) ${}^0\mathbf{p} = [0.587,\ 0.373,\ 0.350]^T\text{ m}$; (c) ${}^B\mathbf{p}_0 = [-0.417,\ 0.221,\ -0.300]^T\text{ m}$ and ${}^B\mathbf{q} = [0.317,\ -0.048,\ -0.200]^T\text{ m}$.

## 3. Denavit-Hartenberg (DH) convention and forward kinematics

To place one arbitrary 3D coordinate frame relative to another takes 6 parameters (3 translations + 3 rotations). For a 6-axis robot arm, assigning frames haphazardly would require tracking $6 \times 6 = 36$ geometric constants. In 1955, Jacques Denavit and Richard Hartenberg showed that if you align each frame's $z$-axis with a joint axis and its $x$-axis along the common perpendicular (common normal) between adjacent joint axes, **only 4 parameters per link** are needed: two constant link dimensions and two joint alignment variables *(Spong et al. Ch. 3; Siciliano et al. Ch. 2)*.

### 3.1 Standard DH frame assignment and link parameters

> [!info] Standard Denavit-Hartenberg (DH) parameters
> Under the **Standard DH convention** (Spong, Siciliano, Niku), frame $\{i-1\}$ has its $z_{i-1}$-axis along Joint $i$, and frame $\{i\}$ has its $z_i$-axis along Joint $i+1$, with $x_i$ pointing along the common normal from $z_{i-1}$ to $z_i$. Four parameters define the transformation ${}^{i-1}A_i$ from frame $\{i-1\}$ to frame $\{i\}$:
> - **Link length ($a_i$):** Distance from $z_{i-1}$ to $z_i$ measured along $x_i$ (constant for rigid link $i$).
> - **Link twist ($\alpha_i$):** Angle from $z_{i-1}$ to $z_i$ measured about $x_i$ (constant for rigid link $i$).
> - **Link offset ($d_i$):** Distance from $x_{i-1}$ to $x_i$ measured along $z_{i-1}$ (**variable** if joint $i$ is prismatic, constant if revolute).
> - **Joint angle ($\theta_i$):** Angle from $x_{i-1}$ to $x_i$ measured about $z_{i-1}$ (**variable** if joint $i$ is revolute, constant if prismatic).
>
> *(Spong et al. Ch. 3; Niku Ch. 2)*

Two geometric constraints must hold for every adjacent frame pair $\{i-1\}$ and $\{i\}$:
1. $x_i$ is perpendicular to $z_{i-1}$ ($x_i \perp z_{i-1}$).
2. $x_i$ intersects $z_{i-1}$.

Because each elementary motion is applied in the current frame (post-multiplication), the single-link **Standard DH transformation matrix** ${}^{i-1}A_i$ is the product of four elementary transforms:

$${}^{i-1}A_i = \text{Rot}_{z,\theta_i}\,\text{Trans}_{z,d_i}\,\text{Trans}_{x,a_i}\,\text{Rot}_{x,\alpha_i}$$

Multiplying those four $4 \times 4$ matrices yields the standard formula (abbreviating $c\theta_i = \cos\theta_i$, $s\theta_i = \sin\theta_i$, $c\alpha_i = \cos\alpha_i$, $s\alpha_i = \sin\alpha_i$):

$${}^{i-1}A_i = \begin{bmatrix} c\theta_i & -s\theta_i c\alpha_i & s\theta_i s\alpha_i & a_i c\theta_i \\ s\theta_i & c\theta_i c\alpha_i & -c\theta_i s\alpha_i & a_i s\theta_i \\ 0 & s\alpha_i & c\alpha_i & d_i \\ 0 & 0 & 0 & 1 \end{bmatrix}$$

> [!warning] Convention split: Standard DH (Spong/Niku) versus Modified DH (Craig)
> Two DH conventions exist in robotics textbooks and must never be mixed inside one problem:
> - **Standard DH (Spong, Siciliano, Niku, primary convention here):** Frame $\{i\}$ attaches to the *distal* end of link $i$ ($z_{i-1}$ on joint $i$); transform order is $\text{Rot}_{z,\theta_i}\text{Trans}_{z,d_i}\text{Trans}_{x,a_i}\text{Rot}_{x,\alpha_i}$.
> - **Modified (Proximal) DH (Craig Ch. 3):** Frame $\{i\}$ attaches to the *proximal* end of link $i$ ($z_i$ on joint $i$); transform order is $\text{Rot}_{x,\alpha_{i-1}}\text{Trans}_{x,a_{i-1}}\text{Rot}_{z,\theta_i}\text{Trans}_{z,d_i}$, which puts $a_{i-1}$ in the $(1,4)$ slot and $-s\alpha_{i-1}d_i$ in the $(2,4)$ slot.
>
> Both conventions produce the exact same end-effector pose ${}^0T_n$ when used consistently, but plugging a Craig DH table into the Standard DH matrix gives wrong coordinates *(Spong et al. Ch. 3; Craig Ch. 3)*.

### 3.2 Forward kinematics of planar and SCARA manipulators

**Forward kinematics (FK)** computes the end-effector pose ${}^0T_n(\mathbf{q})$ from known joint variables $\mathbf{q} = [q_1, \dots, q_n]^T$ by multiplying the link matrices in order:

$${}^0T_n(\mathbf{q}) = {}^0A_1(q_1)\,{}^1A_2(q_2)\cdots {}^{n-1}A_n(q_n) = \begin{bmatrix} \mathbf{n} & \mathbf{s} & \mathbf{a} & \mathbf{p}_e \\ 0 & 0 & 0 & 1 \end{bmatrix}$$

where $\mathbf{p}_e = [p_x, p_y, p_z]^T$ is the end-effector position and the three columns $\mathbf{n}$ (normal), $\mathbf{s}$ (sliding/orientation), and $\mathbf{a}$ (approach, along the tool axis $z_n$) define tool orientation.

For the canonical **2R planar manipulator** ($a_1 = L_1, a_2 = L_2$, $\alpha_1 = \alpha_2 = 0$, $d_1 = d_2 = 0$), multiplying ${}^0A_1\,{}^1A_2$ gives:

$$x = L_1 \cos\theta_1 + L_2 \cos(\theta_1 + \theta_2), \qquad y = L_1 \sin\theta_1 + L_2 \sin(\theta_1 + \theta_2), \qquad \phi = \theta_1 + \theta_2$$

Notice how this matches the open-chain half of the vector loop $a\,e^{j\theta_2} + b\,e^{j\theta_3}$ in [[Position, Velocity and Acceleration Analysis]], except that robotic joint angles $\theta_2$ are measured **relative to the previous link** ($\theta_1 + \theta_2$ is the absolute angle of link 2), whereas Norton's four-bar angles $\theta_3$ are measured relative to the global horizontal axis.

![[rob-03-dh-parameters-and-fk.webp|480]]
*Standard DH link geometry showing $z_{i-1}$, $z_i$, common normal $x_i$, and parameters $(a_i, \alpha_i, d_i, \theta_i)$ (a), alongside the top view of the 3-DOF SCARA manipulator in Worked Example 3 (b). Based on Spong et al. Ch. 3.*

> [!tip] Quick fact
> In Standard DH forward kinematics, the first three entries of column 4 of ${}^{i-1}A_i$ are always $[a_i\cos\theta_i,\ a_i\sin\theta_i,\ d_i]^T$, and the link twist $\alpha_i$ appears only in columns 2 and 3.

> [!example] Worked Example 3. Standard DH table and forward kinematics of a 3-DOF RRP SCARA *(Board-format worked example)*
> A 3-DOF RRP SCARA robot has base column height $d_1 = 0.40\text{ m}$ (upward along $+z_0$), horizontal link lengths $a_1 = 0.45\text{ m}$ and $a_2 = 0.35\text{ m}$, and a vertical downward-extending prismatic quill (joint 3, variable $d_3 > 0$ moving downward). Because $z_2$ points downward along the quill while $z_0$ and $z_1$ point upward, link 2 has twist $\alpha_2 = 180^\circ$. (a) Write the Standard DH parameter table. (b) Compute ${}^0A_1$, ${}^1A_2$, ${}^2A_3$, and the end-effector pose ${}^0T_3$ at $\theta_1 = 30^\circ$, $\theta_2 = 45^\circ$, and $d_3 = 0.12\text{ m}$.
>
> **Basis.** Standard DH convention (Spong et al. Ch. 3); $\cos 30^\circ = 0.86603$, $\sin 30^\circ = 0.50000$, $\cos 45^\circ = \sin 45^\circ = 0.70711$, $\cos 180^\circ = -1$, $\sin 180^\circ = 0$.
>
> **Step 1. Standard DH parameter table**
> | Link $i$ | $a_i$ (m) | $\alpha_i$ (deg) | $d_i$ (m) | $\theta_i$ (deg) | Joint type |
> |---|---|---|---|---|---|
> | 1 | $0.45$ | $0^\circ$ | $0.40$ | $\theta_1 = 30^\circ$ | Revolute (R) |
> | 2 | $0.35$ | $180^\circ$ | $0$ | $\theta_2 = 45^\circ$ | Revolute (R) |
> | 3 | $0$ | $0^\circ$ | $d_3 = 0.12$ | $0^\circ$ | Prismatic (P) |
>
> **Step 2. Evaluate individual link matrices**
> $${}^0A_1 = \begin{bmatrix} 0.86603 & -0.50000 & 0 & 0.38971 \\ 0.50000 & 0.86603 & 0 & 0.22500 \\ 0 & 0 & 1 & 0.40000 \\ 0 & 0 & 0 & 1 \end{bmatrix}, \quad {}^1A_2 = \begin{bmatrix} 0.70711 & 0.70711 & 0 & 0.24749 \\ 0.70711 & -0.70711 & 0 & 0.24749 \\ 0 & 0 & -1 & 0 \\ 0 & 0 & 0 & 1 \end{bmatrix}$$
> $${}^2A_3 = \begin{bmatrix} 1 & 0 & 0 & 0 \\ 0 & 1 & 0 & 0 \\ 0 & 0 & 1 & 0.12000 \\ 0 & 0 & 0 & 1 \end{bmatrix}$$
>
> **Step 3. Chain multiplication ${}^0T_3 = {}^0A_1\,{}^1A_2\,{}^2A_3$**
> Note $\theta_1 + \theta_2 = 75^\circ$, with $\cos 75^\circ = 0.25882$ and $\sin 75^\circ = 0.96593$:
> $${}^0T_3 = \begin{bmatrix} 0.25882 & 0.96593 & 0 & 0.48030 \\ 0.96593 & -0.25882 & 0 & 0.56307 \\ 0 & 0 & -1 & 0.28000 \\ 0 & 0 & 0 & 1 \end{bmatrix}$$
>
> **Step 4. Closed-form verification**
> $$x = (0.45\text{ m})\cos 30^\circ + (0.35\text{ m})\cos 75^\circ = 0.38971 + 0.09059 = 0.4803\text{ m}$$
> $$y = (0.45\text{ m})\sin 30^\circ + (0.35\text{ m})\sin 75^\circ = 0.22500 + 0.33807 = 0.5631\text{ m}$$
> $$z = d_1 - d_3 = 0.40\text{ m} - 0.12\text{ m} = 0.2800\text{ m}$$
>
> > [!success] Answer
> > End-effector position is $(x, y, z) = (0.480,\ 0.563,\ 0.280)\text{ m}$, with tool approach vector $\mathbf{a} = [0,\ 0,\ -1]^T$ pointing vertically downward toward the worktable.

## 4. Inverse kinematics, multiple solutions and spherical-wrist decoupling

Forward kinematics always has a single, unique answer: plug joint angles into matrix products and read off the gripper pose. Factory tasks run in reverse. The PLC or vision system hands the robot a target pickup coordinate $(x, y, z)$ and gripper orientation ${}^0R_e$, and the controller must solve nonlinear trigonometric equations for the joint variables $\mathbf{q}$. This **inverse kinematics (IK)** problem is harder for three reasons: (1) a target outside the workspace has **no solution**, (2) a target inside the workspace usually has **multiple valid configurations** (such as elbow-up and elbow-down), and (3) a general 6R arm without special geometry has no closed-form analytical solution *(Craig Ch. 4; Spong et al. Ch. 3)*.

### 4.1 Analytical inverse kinematics of the 2R planar manipulator

Given link lengths $L_1, L_2$ and a desired tip coordinate $(x, y)$, square and add the forward kinematic equations $x = L_1 c_1 + L_2 c_{12}$ and $y = L_1 s_1 + L_2 s_{12}$:

$$r^2 = x^2 + y^2 = L_1^2 + L_2^2 + 2 L_1 L_2 \cos\theta_2$$

Solving for $\cos\theta_2$ gives the **Law of Cosines** relation:

$$D = \cos\theta_2 = \frac{x^2 + y^2 - L_1^2 - L_2^2}{2 L_1 L_2}$$

A real solution exists **if and only if** $|D| \le 1$, which is equivalent to the annular workspace condition $|L_1 - L_2| \le \sqrt{x^2 + y^2} \le L_1 + L_2$. Rather than using $\arccos(D)$ (which loses the sign of $\theta_2$ and becomes numerically inaccurate near $\theta_2 = 0$ or $\pi$), robotics always computes $\theta_2$ with the two-argument arctangent `atan2`:

$$\sin\theta_2 = \pm\sqrt{1 - D^2} \quad \implies \quad \theta_2 = \text{atan2}\!\left(\pm\sqrt{1 - D^2},\ D\right)$$

The $+$ sign yields the **elbow-down** branch ($\theta_2 > 0$, counterclockwise bend), and the $-$ sign yields the **elbow-up** branch ($\theta_2 < 0$, clockwise bend). For each $\theta_2$, expanding $c_{12}$ and $s_{12}$ yields $\theta_1$ uniquely:

$$\theta_1 = \text{atan2}(y, x) - \text{atan2}(L_2 \sin\theta_2,\ L_1 + L_2 \cos\theta_2)$$

This geometric method extends directly to a **3R planar manipulator** with desired pose $(x, y, \phi)$: subtract link 3 first to find the wrist pin coordinates $x_w = x - L_3 \cos\phi$ and $y_w = y - L_3 \sin\phi$, solve the 2R problem for $(\theta_1, \theta_2)$, and recover $\theta_3 = \phi - \theta_1 - \theta_2$ *(Spong et al. Ch. 3; Craig Ch. 4)*.

### 4.2 Pieper's kinematic decoupling for 6-DOF industrial arms

Almost every 6-axis industrial robot (PUMA 560, FANUC, ABB, KUKA) is mechanically built with a **spherical wrist**: the last three revolute joint axes ($z_3, z_4, z_5$) intersect at a single **wrist center point** $\mathbf{p}_w$. **Pieper's theorem** guarantees that any 6-DOF manipulator with three consecutive intersecting axes has a closed-form inverse kinematics solution by **kinematic decoupling** into two smaller 3-DOF subproblems:

1. **Inverse position (joints 1, 2, 3):** Given desired end-effector position $\mathbf{p}_e$, tool approach unit vector $\mathbf{a}_e$ (column 3 of ${}^0R_6$), and flange-to-tip distance $d_6$, locate the wrist center directly:
   $$\mathbf{p}_w = \mathbf{p}_e - d_6 \mathbf{a}_e$$
   Because wrist rotations about $\mathbf{p}_w$ do not move $\mathbf{p}_w$, joints $(q_1, q_2, q_3)$ are solved purely from $\mathbf{p}_w$ using planar geometry.
2. **Inverse orientation (joints 4, 5, 6):** Once $(q_1, q_2, q_3)$ are known, compute ${}^0R_3(q_1, q_2, q_3)$ and isolate the required wrist rotation matrix:
   $${}^3R_6 = ({}^0R_3)^T\,{}^0R_6$$
   Then extract $(\theta_4, \theta_5, \theta_6)$ directly from ${}^3R_6$ using standard Z-Y-Z Euler angle formulas *(Spong et al. Ch. 3; Siciliano et al. Ch. 2)*.

![[rob-04-inverse-kinematics-branches.webp|480]]
*Two distinct inverse-kinematics branches (elbow-down and elbow-up) of the 2R planar manipulator reaching target $P(0.55, 0.35)\text{ m}$ inside its annular workspace (Worked Example 4). Based on Spong et al. Ch. 3.*

> [!tip] Quick fact
> Always use `atan2(y, x)` instead of `arccos` or `arctan(y/x)` in inverse kinematics: `atan2` preserves all four quadrants, handles vertical angles ($x = 0$) without division by zero, and explicitly separates elbow-up ($\theta_2 < 0$) from elbow-down ($\theta_2 > 0$).

> [!example] Worked Example 4. 2R planar inverse kinematics (both branches) *(Board-format worked example)*
> A 2R planar robot arm has link lengths $L_1 = 0.50\text{ m}$ and $L_2 = 0.40\text{ m}$. (a) Check whether the target point $P(x, y) = (0.55,\ 0.35)\text{ m}$ lies inside the reachable workspace. (b) Solve for both the elbow-down ($\theta_2 > 0$) and elbow-up ($\theta_2 < 0$) joint-angle pairs $(\theta_1, \theta_2)$ in degrees. (c) Verify both branches by substituting back into the forward kinematics.
>
> **Basis.** Counterclockwise positive angles from $+x$; link 2 angle $\theta_2$ measured relative to link 1 extension.
>
> **Step 1. Workspace reachability check**
> $$r_{\min} = |L_1 - L_2| = |0.50 - 0.40| = 0.10\text{ m}, \qquad r_{\max} = L_1 + L_2 = 0.50 + 0.40 = 0.90\text{ m}$$
> $$r^2 = x^2 + y^2 = (0.55\text{ m})^2 + (0.35\text{ m})^2 = 0.3025 + 0.1225 = 0.4250\text{ m}^2 \implies r = 0.6519\text{ m}$$
> Since $0.10\text{ m} \le 0.6519\text{ m} \le 0.90\text{ m}$, the point is strictly inside the reachable workspace.
>
> **Step 2. Solve $\theta_2$ via Law of Cosines and `atan2`**
> $$D = \cos\theta_2 = \frac{r^2 - L_1^2 - L_2^2}{2 L_1 L_2} = \frac{0.4250 - 0.2500 - 0.1600}{2(0.50)(0.40)} = \frac{0.0150}{0.4000} = 0.03750$$
> $$\sin\theta_2 = \pm\sqrt{1 - (0.03750)^2} = \pm\sqrt{0.998594} = \pm 0.99930$$
> $$\theta_{2,\text{down}} = \text{atan2}(+0.99930,\ 0.03750) = +87.85^\circ, \qquad \theta_{2,\text{up}} = \text{atan2}(-0.99930,\ 0.03750) = -87.85^\circ$$
>
> **Step 3. Solve $\theta_1$ for each branch**
> First, $\text{atan2}(y, x) = \text{atan2}(0.35, 0.55) = 32.471^\circ$.
> *Elbow-down ($\theta_2 = +87.85^\circ$):*
> $$k_1 = L_1 + L_2 \cos\theta_2 = 0.50 + (0.40)(0.03750) = 0.5150\text{ m}, \qquad k_2 = L_2 \sin\theta_2 = (0.40)(0.99930) = +0.39972\text{ m}$$
> $$\theta_{1,\text{down}} = 32.471^\circ - \text{atan2}(0.39972,\ 0.5150) = 32.471^\circ - 37.817^\circ = -5.35^\circ$$
> *Elbow-up ($\theta_2 = -87.85^\circ$):*
> $$k_1 = 0.5150\text{ m}, \qquad k_2 = -0.39972\text{ m}$$
> $$\theta_{1,\text{up}} = 32.471^\circ - \text{atan2}(-0.39972,\ 0.5150) = 32.471^\circ - (-37.817^\circ) = +70.29^\circ$$
>
> **Step 4. Forward-kinematics check**
> *Elbow-down ($\theta_1 + \theta_2 = 82.505^\circ$):* $x = 0.50\cos(-5.346^\circ) + 0.40\cos(82.505^\circ) = 0.4978 + 0.0522 = 0.550\text{ m}$; $y = 0.50\sin(-5.346^\circ) + 0.40\sin(82.505^\circ) = -0.0466 + 0.3966 = 0.350\text{ m}$.
> *Elbow-up ($\theta_1 + \theta_2 = -17.563^\circ$):* $x = 0.50\cos(70.288^\circ) + 0.40\cos(-17.563^\circ) = 0.1686 + 0.3814 = 0.550\text{ m}$; $y = 0.50\sin(70.288^\circ) + 0.40\sin(-17.563^\circ) = 0.4707 - 0.1207 = 0.350\text{ m}$.
>
> > [!success] Answer
> > (a) Reachable ($r = 0.652\text{ m} \in [0.10, 0.90]\text{ m}$); (b) Elbow-down: $(\theta_1, \theta_2) = (-5.35^\circ,\ +87.85^\circ)$; Elbow-up: $(\theta_1, \theta_2) = (+70.29^\circ,\ -87.85^\circ)$.

## 5. Differential kinematics, the Jacobian, singularities and static forces

In [[Position, Velocity and Acceleration Analysis]], differentiating the closed vector-loop equation mapped crank angular speed $\omega_2$ to coupler and output velocities. For an open serial robot, differentiating the forward kinematics maps the vector of joint velocities $\dot{\mathbf{q}} = [\dot{q}_1, \dots, \dot{q}_n]^T$ to the end-effector's linear and angular velocity twist $\boldsymbol{\xi} = [\mathbf{v}_e^T,\ \boldsymbol{\omega}_e^T]^T$ through a configuration-dependent matrix called the **manipulator Jacobian** $J(\mathbf{q})$ *(Spong et al. Ch. 4; Siciliano et al. Ch. 3)*.

### 5.1 Analytical and geometric Jacobians

> [!info] Manipulator Jacobian ($J(\mathbf{q})$)
> The **Jacobian matrix** $J(\mathbf{q})$ is the linear transformation relating joint-space velocities $\dot{\mathbf{q}}$ to end-effector Cartesian velocities at a given configuration $\mathbf{q}$:
> $$\begin{bmatrix} \mathbf{v}_e \\ \boldsymbol{\omega}_e \end{bmatrix} = J(\mathbf{q})\,\dot{\mathbf{q}} = \begin{bmatrix} J_v(\mathbf{q}) \\ J_\omega(\mathbf{q}) \end{bmatrix} \dot{\mathbf{q}}$$
> where $J(\mathbf{q})$ is $6 \times n$ for a spatial manipulator (or $2 \times 2$ for planar position-only 2R analysis).
>
> *(Spong et al. Ch. 4; Craig Ch. 5)*

Two equivalent ways produce $J(\mathbf{q})$:

1. **Analytical differentiation (planar / simple arms):** Take partial derivatives of the forward kinematic equations $x(\mathbf{q}), y(\mathbf{q})$ with respect to each joint variable. For the 2R planar arm ($x = L_1 c_1 + L_2 c_{12}$, $y = L_1 s_1 + L_2 s_{12}$):
   $$J(\mathbf{q}) = \begin{bmatrix} \dfrac{\partial x}{\partial \theta_1} & \dfrac{\partial x}{\partial \theta_2} \\[6pt] \dfrac{\partial y}{\partial \theta_1} & \dfrac{\partial y}{\partial \theta_2} \end{bmatrix} = \begin{bmatrix} -L_1 s_1 - L_2 s_{12} & -L_2 s_{12} \\ L_1 c_1 + L_2 c_{12} & L_2 c_{12} \end{bmatrix}$$
2. **Geometric Jacobian (general 3D arms):** Assemble column $i$ directly from the DH joint axis unit vector $\mathbf{z}_{i-1}$ and origin $\mathbf{p}_{i-1}$ (both expressed in base frame $\{0\}$):
   - If joint $i$ is **revolute (R):** $J_{v,i} = \mathbf{z}_{i-1} \times (\mathbf{p}_e - \mathbf{p}_{i-1})$ and $J_{\omega,i} = \mathbf{z}_{i-1}$.
   - If joint $i$ is **prismatic (P):** $J_{v,i} = \mathbf{z}_{i-1}$ and $J_{\omega,i} = \mathbf{0}$.

Notice the direct link to rigid-body kinematics: $\mathbf{v} = \boldsymbol{\omega} \times \mathbf{r}$ for a revolute joint produces the cross-product column $\mathbf{z}_{i-1} \times (\mathbf{p}_e - \mathbf{p}_{i-1})$, while a prismatic joint contributes pure linear speed along $\mathbf{z}_{i-1}$ with zero angular velocity.

### 5.2 Kinematic singularities and manipulability

To command a straight-line weld at Cartesian speed $\mathbf{v}_e$, the controller must invert the Jacobian: $\dot{\mathbf{q}} = J^{-1}(\mathbf{q})\mathbf{v}_e$ (for a square $n \times n$ Jacobian). A **kinematic singularity** occurs at any joint configuration $\mathbf{q}$ where $J(\mathbf{q})$ loses rank ($\det J(\mathbf{q}) = 0$ for a square Jacobian).

For the 2R planar manipulator, the determinant simplifies cleanly via the sine difference identity:

$$\det J(\mathbf{q}) = (-L_1 s_1 - L_2 s_{12})(L_2 c_{12}) - (-L_2 s_{12})(L_1 c_1 + L_2 c_{12}) = L_1 L_2 (c_1 s_{12} - s_1 c_{12}) = L_1 L_2 \sin\theta_2$$

Singularity occurs at $\theta_2 = 0^\circ$ (arm fully stretched) or $\theta_2 = 180^\circ$ (arm folded back on itself). Physically, at a **boundary singularity** ($\theta_2 = 0^\circ$ or $180^\circ$), the tip cannot move radially outward or inward, so commanding even a small radial velocity demands **infinite joint speeds** ($\dot{\mathbf{q}} = J^{-1}\mathbf{v}_e \to \infty$) and trips servo overspeed faults. On 6-DOF arms, **internal singularities** also arise inside the workspace, most famously **wrist lock** ($\theta_5 = 0^\circ$), where joint axes $z_3$ and $z_5$ align coaxially and spin rapidly in opposite directions without changing tool orientation.

The scalar **Yoshikawa manipulability index** measures how far a posture sits from singularity:

$$w(\mathbf{q}) = \sqrt{\det\!\left(J(\mathbf{q}) J^T(\mathbf{q})\right)} \quad \text{(reduces to } |\det J(\mathbf{q})| \text{ when } J \text{ is square)}$$

For the 2R arm, $w(\mathbf{q}) = L_1 L_2 |\sin\theta_2|$, which peaks at $\theta_2 = \pm 90^\circ$ (the most dexterous posture) and drops to $0$ at $\theta_2 = 0^\circ, 180^\circ$ *(Siciliano et al. Ch. 3; Spong et al. Ch. 4)*.

### 5.3 Static force-torque duality

When a stationary robot presses against a workpiece with steady Cartesian force/moment wrench $\mathbf{F}$, what joint torques $\boldsymbol{\tau}$ must the actuators hold? By the **principle of virtual work**, the virtual work done by the joint actuators equals the virtual work done by the end effector on the environment:

$$\delta W = \boldsymbol{\tau}^T \delta\mathbf{q} - \mathbf{F}^T \delta\mathbf{x} = 0$$

Substituting the differential relation $\delta\mathbf{x} = J(\mathbf{q})\,\delta\mathbf{q}$ gives $(\boldsymbol{\tau}^T - \mathbf{F}^T J(\mathbf{q}))\,\delta\mathbf{q} = 0$ for every virtual displacement $\delta\mathbf{q}$, yielding the **static force-torque duality**:

$$\boldsymbol{\tau} = J^T(\mathbf{q})\,\mathbf{F}$$

Notice two physical consequences:
- **Transpose, never inverse:** Mapping tip force to joint torque uses $J^T$ (always well-defined even at singularities!), whereas mapping tip velocity to joint velocity uses $J^{-1}$.
- **Velocity-force trade-off:** Along a singular direction where velocity vanishes, the arm behaves like a rigid column with infinite mechanical advantage and can support large external forces with near-zero joint torque *(Craig Ch. 5; Spong et al. Ch. 4)*.

![[rob-05-jacobian-and-singularity.webp|480]]
*Velocity manipulability ellipses for a 2R manipulator at its most dexterous posture $\theta_2 = 90^\circ$ (a) versus a near-singular posture $\theta_2 = 15^\circ$ where radial velocity narrows (b), with tip force mapping $\boldsymbol{\tau} = J^T\mathbf{F}$. Based on Siciliano et al. Ch. 3.*

> [!tip] Quick fact
> Memorize the dual pair: **velocities** map forward by $\mathbf{v} = J\dot{\mathbf{q}}$, while **static forces** map backward by $\boldsymbol{\tau} = J^T\mathbf{F}$. For a 2R planar arm, $\det J = L_1 L_2 \sin\theta_2$, which is independent of $\theta_1$ and vanishes at $\theta_2 = 0^\circ$ and $180^\circ$.

> [!example] Worked Example 5. 2R Jacobian, velocity mapping, manipulability and static torques *(Board-format worked example)*
> A 2R planar manipulator ($L_1 = 0.50\text{ m}$, $L_2 = 0.40\text{ m}$) is at $\theta_1 = 30^\circ$ and $\theta_2 = 60^\circ$. (a) Compute the $2 \times 2$ Jacobian matrix $J(\mathbf{q})$ and its manipulability $|\det J|$. (b) Find the end-effector linear velocity $\mathbf{v}_e$ when $\dot{\theta}_1 = 1.5\text{ rad/s}$ and $\dot{\theta}_2 = -0.8\text{ rad/s}$. (c) Find the joint velocities $\dot{\mathbf{q}}$ required to move the tip horizontally at $\mathbf{v}_{\text{des}} = [0.30,\ 0]^T\text{ m/s}$. (d) Find the static joint torques $\boldsymbol{\tau}$ required for the tip to exert a steady force $\mathbf{F} = [50,\ -20]^T\text{ N}$ on a fixture (neglecting link weight).
>
> **Basis.** $\theta_1 = 30^\circ$ ($c_1 = 0.86603$, $s_1 = 0.50000$), $\theta_1 + \theta_2 = 90^\circ$ ($c_{12} = 0$, $s_{12} = 1$).
>
> **Step 1. Jacobian $J(\mathbf{q})$ and manipulability $|\det J|$**
> $$J_{11} = -L_1 s_1 - L_2 s_{12} = -(0.50)(0.50000) - (0.40)(1) = -0.2500 - 0.4000 = -0.6500\text{ m}$$
> $$J_{12} = -L_2 s_{12} = -(0.40)(1) = -0.4000\text{ m}$$
> $$J_{21} = L_1 c_1 + L_2 c_{12} = (0.50)(0.86603) + (0.40)(0) = +0.43301\text{ m}, \qquad J_{22} = L_2 c_{12} = 0\text{ m}$$
> $$J(\mathbf{q}) = \begin{bmatrix} -0.6500 & -0.4000 \\ 0.43301 & 0 \end{bmatrix}\text{ m}$$
> $$\det J = (-0.6500)(0) - (-0.4000)(0.43301) = +0.17321\text{ m}^2 \quad (\text{check: } L_1 L_2 \sin 60^\circ = (0.20)(0.86603) = 0.17321\text{ m}^2)$$
>
> **Step 2. Forward tip velocity $\mathbf{v}_e = J\dot{\mathbf{q}}$**
> $$v_x = (-0.6500\text{ m})(1.5\text{ rad/s}) + (-0.4000\text{ m})(-0.8\text{ rad/s}) = -0.9750 + 0.3200 = -0.6550\text{ m/s}$$
> $$v_y = (0.43301\text{ m})(1.5\text{ rad/s}) + (0)(-0.8\text{ rad/s}) = +0.6495\text{ m/s}$$
> $$|\mathbf{v}_e| = \sqrt{(-0.6550)^2 + (0.6495)^2} = 0.9224\text{ m/s}$$
>
> **Step 3. Inverse velocity $\dot{\mathbf{q}} = J^{-1}\mathbf{v}_{\text{des}}$**
> $$J^{-1} = \frac{1}{0.17321}\begin{bmatrix} 0 & 0.4000 \\ -0.43301 & -0.6500 \end{bmatrix} \implies \dot{\theta}_1 = \frac{(0)(0.30) + (0.40)(0)}{0.17321} = 0\text{ rad/s}$$
> $$\dot{\theta}_2 = \frac{(-0.43301)(0.30\text{ m/s}) + (-0.6500)(0)}{0.17321\text{ m}^2} = -0.7500\text{ rad/s}$$
> *(Physical check: since link 2 is vertical at $\theta_1 + \theta_2 = 90^\circ$, rotating joint 2 alone at $-0.75\text{ rad/s}$ sweeps the tip strictly horizontally at $v_x = -(0.40)(-0.75) = +0.30\text{ m/s}$.)*
>
> **Step 4. Static joint torques $\boldsymbol{\tau} = J^T\mathbf{F}$**
> $$\tau_1 = J_{11} F_x + J_{21} F_y = (-0.6500\text{ m})(50\text{ N}) + (0.43301\text{ m})(-20\text{ N}) = -32.50 - 8.660 = -41.16\text{ N}\cdot\text{m}$$
> $$\tau_2 = J_{12} F_x + J_{22} F_y = (-0.4000\text{ m})(50\text{ N}) + (0)(-20\text{ N}) = -20.00\text{ N}\cdot\text{m}$$
>
> > [!success] Answer
> > (a) $|\det J| = 0.173\text{ m}^2$; (b) $\mathbf{v}_e = [-0.655,\ +0.650]^T\text{ m/s}$ ($|\mathbf{v}_e| = 0.922\text{ m/s}$); (c) $\dot{\mathbf{q}} = [0,\ -0.750]^T\text{ rad/s}$; (d) $\boldsymbol{\tau} = [-41.2,\ -20.0]^T\text{ N}\cdot\text{m}$.

## 6. Manipulator dynamics and trajectory planning

Kinematics tells a robot where to go, but it ignores mass, gravity, and inertia. When a 6-axis robot swings a 15 kg welding gun across an automotive body at $2\text{ m/s}$, the shoulder motor does not see a fixed load inertia: extending the elbow increases the shoulder's moment of inertia by several times, swinging both links simultaneously generates Coriolis and centrifugal reaction torques, and lifting the arm against gravity demands continuous holding torque. **Manipulator dynamics** gives the exact joint torques needed to size the servomotors from [[Actuators, power electronics & drives]], and **trajectory planning** shapes smooth position, velocity, and acceleration curves so those torques stay inside motor and gearbox limits *(Craig Ch. 6 and 7; Spong et al. Ch. 6 and 7)*.

### 6.1 Euler-Lagrange formulation and canonical manipulator equation

Instead of cutting every joint open to draw 3D free-body diagrams and eliminate unknown internal reaction forces (the Newton-Euler approach), the **Euler-Lagrange method** builds equations of motion directly from scalar energy. Define the **Lagrangian** $\mathcal{L}(\mathbf{q}, \dot{\mathbf{q}}) = K(\mathbf{q}, \dot{\mathbf{q}}) - U(\mathbf{q})$, where $K$ is total kinetic energy and $U$ is total gravitational potential energy. For each generalized coordinate $q_i$:

$$\frac{d}{dt}\left(\frac{\partial \mathcal{L}}{\partial \dot{q}_i}\right) - \frac{\partial \mathcal{L}}{\partial q_i} = \tau_i \qquad (i = 1, \dots, n)$$

Expanding the Euler-Lagrange derivatives for any $n$-DOF rigid serial manipulator produces the **canonical manipulator dynamic equation**:

$$M(\mathbf{q})\,\ddot{\mathbf{q}} + C(\mathbf{q}, \dot{\mathbf{q}})\,\dot{\mathbf{q}} + \mathbf{G}(\mathbf{q}) = \boldsymbol{\tau} - J^T(\mathbf{q})\mathbf{F}_{\text{ext}}$$

Each matrix carries a distinct physical meaning:
- **$M(\mathbf{q})$ (Inertia matrix, $n \times n$):** Symmetric ($M = M^T$) and positive definite ($\dot{\mathbf{q}}^T M \dot{\mathbf{q}} > 0$ for all $\dot{\mathbf{q}} \neq \mathbf{0}$). Diagonal entries $M_{ii}$ give each joint's effective inertia; off-diagonal entries $M_{ij}$ capture inertial coupling (accelerating link 2 reacts back onto joint 1).
- **$C(\mathbf{q}, \dot{\mathbf{q}})\dot{\mathbf{q}}$ (Centrifugal and Coriolis vector, $n \times 1$):** Quadratic in joint velocities: terms proportional to $\dot{q}_j^2$ are **centrifugal torques**; cross terms proportional to $\dot{q}_i \dot{q}_j$ ($i \neq j$) are **Coriolis torques** (the multi-link counterpart of the Coriolis acceleration in [[Position, Velocity and Acceleration Analysis]]).
- **$\mathbf{G}(\mathbf{q})$ (Gravity torque vector, $n \times 1$):** Equal to $\partial U / \partial \mathbf{q}$; depends only on configuration $\mathbf{q}$ and is independent of velocity and acceleration.

For a vertical-plane 2R manipulator with point masses $m_1$ at the tip of $L_1$ and $m_2$ at the tip of $L_2$ (moving in the $xy$ vertical plane with gravity $-g\hat{\mathbf{y}}$), the explicit dynamic terms are:

$$M_{11} = (m_1 + m_2)L_1^2 + m_2 L_2^2 + 2 m_2 L_1 L_2 \cos\theta_2, \qquad M_{12} = M_{21} = m_2 L_2^2 + m_2 L_1 L_2 \cos\theta_2, \qquad M_{22} = m_2 L_2^2$$

$$C_1 = -m_2 L_1 L_2 \sin\theta_2\,(2\dot{\theta}_1\dot{\theta}_2 + \dot{\theta}_2^2), \qquad C_2 = +m_2 L_1 L_2 \sin\theta_2\,\dot{\theta}_1^2$$

$$G_1 = (m_1 + m_2)g L_1 \cos\theta_1 + m_2 g L_2 \cos(\theta_1 + \theta_2), \qquad G_2 = m_2 g L_2 \cos(\theta_1 + \theta_2)$$

Connecting directly to gearbox reflection in [[Actuators, power electronics & drives]], when joint $i$ is driven by a servomotor with rotor inertia $J_{m,i}$ through a speed reducer of ratio $N_{g,i}$ and efficiency $\eta_{g,i}$, the link inertia seen at the motor shaft divides by $N_{g,i}^2$, while the motor torque required is:

$$\tau_{m,i} = J_{m,i} N_{g,i} \ddot{q}_i + \frac{\tau_i}{N_{g,i} \eta_{g,i}}$$

At high gear ratios ($N_g = 50\text{ to }160$), the reflected link inertia $M_{ii}/N_g^2$ and nonlinear coupling terms $C_i/N_g$ shrink by $N_g^2$ and $N_g$ compared to the constant rotor inertia $J_m$, which is why geared industrial robots behave far more linearly than direct-drive arms *(Spong et al. Ch. 7; Craig Ch. 6)*.

> [!tip] Quick fact
> The manipulator inertia matrix $M(\mathbf{q})$ is always **symmetric and positive definite**. High gear ratios ($N_g \ge 50$) divide link inertia and inertial coupling by $N_g^2$ at the motor shaft so each axis can run a simpler decentralized joint controller.

### 6.2 Joint-space versus Cartesian-space trajectory planning

A **path** is a purely geometric locus of points; a **trajectory** attaches a time law $\mathbf{q}(t)$ specifying position, velocity, and acceleration at every instant.

- **Joint-space trajectories** interpolate directly between initial joint angles $\mathbf{q}_0$ and final joint angles $\mathbf{q}_f$ (using IK only at the endpoints). They are computationally cheap and immune to internal singularities, so factories use them for fast point-to-point moves.
- **Cartesian-space trajectories** interpolate straight lines or arcs in $(x, y, z)$ and solve IK at every millisecond servo tick. They are mandatory for welding seams, glue dispensing, and laser cutting, but can fail if the straight line passes near a singularity.

Two joint-space time laws dominate industrial robotics:

1. **Cubic polynomial (4 boundary conditions: $q_0, q_f, \dot{q}_0, \dot{q}_f$):** Gives smooth position and continuous parabolic velocity, with linear acceleration (discontinuous jerk at $t = 0$ and $t = t_f$). For a rest-to-rest move ($\dot{q}_0 = \dot{q}_f = 0$) over duration $t_f$ with $\Delta q = q_f - q_0$:
   $$q(t) = q_0 + \frac{3\Delta q}{t_f^2}\,t^2 - \frac{2\Delta q}{t_f^3}\,t^3, \qquad \dot{q}_{\max} = \frac{3|\Delta q|}{2 t_f}\text{ (at } t = t_f/2\text{)}, \qquad \ddot{q}_{\max} = \frac{6|\Delta q|}{t_f^2}\text{ (at } t = 0, t_f\text{)}$$
   Adding two more constraints ($\ddot{q}_0 = \ddot{q}_f = 0$) produces a **quintic (5th-order) polynomial**, which keeps acceleration zero at the endpoints and eliminates torque step shocks.
2. **Trapezoidal velocity profile / Linear Segment with Parabolic Blends (LSPB):** Accelerates at constant $+\ddot{q}_b$ for blend time $t_b$, cruises at constant velocity $v_c = \ddot{q}_b t_b$, and decelerates at $-\ddot{q}_b$ for $t_b$. A symmetric trapezoidal profile exists **if and only if** the chosen blend acceleration exceeds the triangular-profile minimum:
   $$\ddot{q}_b \ge \ddot{q}_{\min} = \frac{4|\Delta q|}{t_f^2}, \qquad t_b = \frac{t_f}{2} - \frac{1}{2}\sqrt{\frac{t_f^2 \ddot{q}_b - 4|\Delta q|}{\ddot{q}_b}}$$
   *(Craig Ch. 7; Spong et al. Ch. 5)*

![[rob-06-trajectory-profiles.webp|480]]
*Comparison of cubic polynomial and trapezoidal (LSPB) rest-to-rest trajectories for a $15^\circ \to 75^\circ$ joint move in $2.0\text{ s}$ (Worked Example 6), showing position, velocity, and acceleration profiles. Based on Craig Ch. 7.*

> [!example] Worked Example 6. Joint-space trajectory planning and 2R Euler-Lagrange torques *(Board-format worked example)*
> **Part A (Trajectory):** A robot joint moves from rest at $q_0 = 15^\circ$ to rest at $q_f = 75^\circ$ in $t_f = 2.0\text{ s}$. (a) Find the cubic polynomial coefficients $a_0, a_1, a_2, a_3$, peak velocity, and peak acceleration. (b) For a trapezoidal (LSPB) profile over the same move and duration, compute the minimum feasible acceleration $\ddot{q}_{\min}$; if $\ddot{q}_b = 80^\circ/\text{s}^2$ is chosen, find blend time $t_b$ and cruise velocity $v_c$.
> **Part B (Dynamics):** A vertical-plane 2R arm ($L_1 = 0.50\text{ m}$, $L_2 = 0.40\text{ m}$, lumped tip masses $m_1 = 4.0\text{ kg}$, $m_2 = 2.5\text{ kg}$, $g = 9.81\text{ m/s}^2$) passes through $\theta_1 = 30^\circ$, $\theta_2 = 60^\circ$ with $\dot{\theta}_1 = 1.0\text{ rad/s}$, $\dot{\theta}_2 = 0.5\text{ rad/s}$, $\ddot{\theta}_1 = 2.0\text{ rad/s}^2$, and $\ddot{\theta}_2 = -1.0\text{ rad/s}^2$. Compute the joint torques $\tau_1$ and $\tau_2$, and find the joint-1 motor torque $\tau_{m1}$ if driven through an $N_g = 50:1$, $\eta_g = 0.85$ gearhead by a motor of rotor inertia $J_m = 2.0 \times 10^{-4}\text{ kg}\cdot\text{m}^2$.
>
> **Basis.** Rigid links; lumped tip-mass Euler-Lagrange model; $\theta_1 + \theta_2 = 90^\circ$ so $\cos(\theta_1+\theta_2) = 0$.
>
> **Step 1. Cubic polynomial trajectory (Part A)**
> $$\Delta q = 75^\circ - 15^\circ = 60^\circ, \qquad a_0 = 15^\circ, \qquad a_1 = 0$$
> $$a_2 = \frac{3(60^\circ)}{(2.0\text{ s})^2} = 45.0^\circ/\text{s}^2, \qquad a_3 = -\frac{2(60^\circ)}{(2.0\text{ s})^3} = -15.0^\circ/\text{s}^3$$
> $$\dot{q}_{\max} = \frac{3(60^\circ)}{2(2.0\text{ s})} = 45.0^\circ/\text{s}\ (0.785\text{ rad/s}), \qquad \ddot{q}_{\max} = \frac{6(60^\circ)}{(2.0\text{ s})^2} = 90.0^\circ/\text{s}^2\ (1.571\text{ rad/s}^2)$$
>
> **Step 2. Trapezoidal LSPB trajectory (Part A)**
> $$\ddot{q}_{\min} = \frac{4(60^\circ)}{(2.0\text{ s})^2} = 60.0^\circ/\text{s}^2$$
> With $\ddot{q}_b = 80.0^\circ/\text{s}^2 > 60.0^\circ/\text{s}^2$:
> $$t_b = \frac{2.0}{2} - \frac{1}{2}\sqrt{\frac{(2.0)^2(80.0) - 4(60.0)}{80.0}} = 1.0 - 0.5\sqrt{\frac{80.0}{80.0}} = 0.500\text{ s}$$
> $$v_c = \ddot{q}_b t_b = (80.0^\circ/\text{s}^2)(0.500\text{ s}) = 40.0^\circ/\text{s}$$
>
> **Step 3. 2R inertia, Coriolis/centrifugal and gravity terms (Part B)**
> Note $m_1 + m_2 = 6.5\text{ kg}$, $L_1^2 = 0.25\text{ m}^2$, $L_2^2 = 0.16\text{ m}^2$, $L_1 L_2 = 0.20\text{ m}^2$, $\cos 60^\circ = 0.5$, $\sin 60^\circ = 0.86603$, $\cos 30^\circ = 0.86603$, $\cos 90^\circ = 0$:
> $$M_{11} = (6.5)(0.25) + (2.5)(0.16) + 2(2.5)(0.20)(0.5) = 1.625 + 0.400 + 0.500 = 2.525\text{ kg}\cdot\text{m}^2$$
> $$M_{12} = (2.5)(0.16) + (2.5)(0.20)(0.5) = 0.400 + 0.250 = 0.650\text{ kg}\cdot\text{m}^2, \qquad M_{22} = (2.5)(0.16) = 0.400\text{ kg}\cdot\text{m}^2$$
> $$C_1 = -(2.5)(0.20)(0.86603)\bigl[2(1.0)(0.5) + (0.5)^2\bigr] = (-0.43301)(1.25) = -0.5413\text{ N}\cdot\text{m}$$
> $$C_2 = +(2.5)(0.20)(0.86603)(1.0)^2 = +0.4330\text{ N}\cdot\text{m}$$
> $$G_1 = (6.5)(9.81)(0.50)(0.86603) + 0 = 27.611\text{ N}\cdot\text{m}, \qquad G_2 = (2.5)(9.81)(0.40)(0) = 0\text{ N}\cdot\text{m}$$
>
> **Step 4. Total joint torques and joint-1 motor torque**
> $$\tau_1 = (2.525)(2.0) + (0.650)(-1.0) - 0.5413 + 27.611 = 5.050 - 0.650 - 0.5413 + 27.611 = 31.47\text{ N}\cdot\text{m}$$
> $$\tau_2 = (0.650)(2.0) + (0.400)(-1.0) + 0.4330 + 0 = 1.300 - 0.400 + 0.4330 = 1.333\text{ N}\cdot\text{m}$$
> $$\tau_{m1} = J_m N_g \ddot{\theta}_1 + \frac{\tau_1}{N_g \eta_g} = (2.0 \times 10^{-4})(50)(2.0) + \frac{31.47\text{ N}\cdot\text{m}}{(50)(0.85)} = 0.0200 + 0.7405 = 0.7605\text{ N}\cdot\text{m}$$
>
> > [!success] Answer
> > Part A: $q(t) = 15 + 45 t^2 - 15 t^3\text{ (deg)}$, $\dot{q}_{\max} = 45.0^\circ/\text{s}$, $\ddot{q}_{\max} = 90.0^\circ/\text{s}^2$; LSPB $\ddot{q}_{\min} = 60.0^\circ/\text{s}^2$, $t_b = 0.500\text{ s}$, $v_c = 40.0^\circ/\text{s}$. Part B: $\tau_1 = 31.5\text{ N}\cdot\text{m}$, $\tau_2 = 1.33\text{ N}\cdot\text{m}$, and motor torque $\tau_{m1} = 0.761\text{ N}\cdot\text{m}$.

## 7. Robot motion control, computed-torque and force/impedance control

This section connects the linear control theory of [[Control systems]] and the cascaded servo hardware of [[Actuators, power electronics & drives]] directly to the nonlinear robot dynamics of Section 6. The controller's job is to compute motor torques $\boldsymbol{\tau}(t)$ at $1\text{ to }4\text{ kHz}$ so that joint angles $\mathbf{q}(t)$ track the planned trajectory $\mathbf{q}_d(t)$ without colliding with fixtures or shattering fragile workpieces *(Craig Ch. 9 and 11; Spong et al. Ch. 8)*.

### 7.1 Independent joint PD control and gravity compensation

When a robot uses high gear ratios ($N_g \ge 50$), each motor shaft sees an almost constant effective inertia $J_{\text{eq}} = J_m + J_L / N_g^2$ and effective damping $B_{\text{eq}}$, with gravity and coupling acting as a small load disturbance torque $\tau_d = \tau_g / N_g$. Treating each axis as a single-input, single-output (SISO) second-order plant:

$$J_{\text{eq}} \ddot{\theta}_m + B_{\text{eq}} \dot{\theta}_m + \tau_d = \tau_m$$

Applying a **proportional-derivative (PD) controller** $\tau_m = K_p(\theta_{m,d} - \theta_m) - K_d \dot{\theta}_m$ gives the closed-loop characteristic polynomial (matching the canonical second-order form in [[Control systems]]):

$$J_{\text{eq}} s^2 + (B_{\text{eq}} + K_d) s + K_p = 0 \quad \Longleftrightarrow \quad s^2 + 2\zeta\omega_n s + \omega_n^2 = 0$$

Equating coefficients gives direct gain-tuning formulas for any desired natural frequency $\omega_n$ and damping ratio $\zeta$:

$$K_p = J_{\text{eq}} \omega_n^2, \qquad K_d = 2\zeta\omega_n J_{\text{eq}} - B_{\text{eq}}$$

Why do robot engineers almost always tune joints for **critical damping ($\zeta = 1.0$)** rather than the $\zeta \approx 0.5\text{ to }0.7$ common in process loops? Because an underdamped robot arm approaching a steel fixture or CNC chuck will **overshoot** its target and crash into the workpiece. Setting $\zeta = 1.0$ yields the fastest possible settling with **zero overshoot**.

A pure PD controller holding a vertical arm against constant gravity torque $\tau_d = \tau_g / N_g$ leaves a finite **steady-state gravity droop** (proportional offset from [[Control systems]]):

$$e_{ss,\text{motor}} = \frac{\tau_d}{K_p} = \frac{\tau_g}{N_g K_p} \quad \implies \quad e_{ss,\text{link}} = \frac{e_{ss,\text{motor}}}{N_g} = \frac{\tau_g}{N_g^2 K_p}$$

Two methods eliminate this droop: (1) adding an integral term (PID), which can slow response and cause integrator windup, or (2) **PD control with gravity compensation**, which adds the known feedforward gravity vector $\mathbf{G}(\mathbf{q})$ directly to the torque command:

$$\boldsymbol{\tau} = K_p \mathbf{e} + K_d \dot{\mathbf{e}} + \mathbf{G}(\mathbf{q})$$

By Lyapunov's stability theorem (Takegaki-Arimoto theorem), PD + gravity compensation is **globally asymptotically stable** for any positive-definite $K_p, K_d$ matrices and achieves zero steady-state setpoint error without an integrator *(Spong et al. Ch. 8; Siciliano et al. Ch. 8)*.

### 7.2 Computed-torque control (inverse dynamics feedback linearization)

For high-speed direct-drive robots ($N_g = 1$) or fast articulated arms where Coriolis and varying inertia dominate, independent joint PD gains cannot keep the same $\zeta$ and $\omega_n$ across the workspace. **Computed-torque control** (also called **inverse dynamics control**) uses an internal model $(\hat{M}, \hat{C}, \hat{\mathbf{G}})$ inside the controller to cancel the nonlinear arm dynamics exactly:

$$\boldsymbol{\tau} = \hat{M}(\mathbf{q})\bigl(\ddot{\mathbf{q}}_d + K_v \dot{\mathbf{e}} + K_p \mathbf{e}\bigr) + \hat{C}(\mathbf{q}, \dot{\mathbf{q}})\dot{\mathbf{q}} + \hat{\mathbf{G}}(\mathbf{q})$$

where $\mathbf{e} = \mathbf{q}_d - \mathbf{q}$. Substituting this control law into the true arm dynamics $M\ddot{\mathbf{q}} + C\dot{\mathbf{q}} + \mathbf{G} = \boldsymbol{\tau}$ (assuming $\hat{M} = M$, $\hat{C} = C$, $\hat{\mathbf{G}} = \mathbf{G}$) cancels $C\dot{\mathbf{q}}$ and $\mathbf{G}$, divides out $M(\mathbf{q})$, and leaves an exact, decoupled, linear second-order error equation for every joint:

$$\ddot{\mathbf{e}} + K_v \dot{\mathbf{e}} + K_p \mathbf{e} = \mathbf{0}$$

Setting diagonal matrices $K_p = \omega_n^2 I$ and $K_v = 2\zeta\omega_n I$ (with $\zeta = 1.0$) guarantees identical critically damped tracking at every posture and speed across the entire workspace *(Craig Ch. 9; Spong et al. Ch. 8)*.

### 7.3 Contact tasks: hybrid position/force and impedance control

Pure position control works only in free space. The moment a stiff robot gripper pushes a bearing into a housing or polishes a turbine blade, the steel environment has stiffness $K_{\text{env}} \approx 10^5\text{ to }10^6\text{ N/m}$. A tiny $0.5\text{ mm}$ position error generates $50\text{ to }500\text{ N}$ of contact force and can jam the part or damage the tool. Two interaction control architectures solve contact tasks:

> [!info] Hybrid position/force control versus impedance control
> - **Hybrid position/force control:** Splits Cartesian task space into orthogonal subspaces using a diagonal **selection matrix** $S$ ($s_{ii} = 1$ for position-controlled axes, $0$ for force-controlled axes). For polishing a flat horizontal table ($xy$-plane), the robot runs position control along $x$ and $y$ (tangent to the surface) and closed-loop force control (using a 6-axis wrist force-torque sensor) along $z$ (normal to the surface).
> - **Impedance (and stiffness) control:** Instead of commanding force directly, the controller makes the robot tip behave like a programmable mechanical mass-spring-damper against the environment:
>   $$\mathbf{F}_{\text{contact}} = M_e(\ddot{\mathbf{x}}_d - \ddot{\mathbf{x}}) + B_e(\dot{\mathbf{x}}_d - \dot{\mathbf{x}}) + K_e(\mathbf{x}_d - \mathbf{x})$$
>   In steady contact ($\dot{\mathbf{x}} = \ddot{\mathbf{x}} = \mathbf{0}$), contact force is bounded safely by $\mathbf{F} = K_e(\mathbf{x}_d - \mathbf{x})$ using virtual stiffness $K_e$.
>
> *(Craig Ch. 11; Siciliano et al. Ch. 9)*

![[rob-07-control-architectures.webp|480]]
*Computed-torque (inverse dynamics) control block diagram canceling nonlinear arm dynamics (a), and joint step response comparing critically damped PD + gravity compensation ($\zeta = 1.0$), underdamped collision overshoot ($\zeta = 0.5$), and PD-only gravity droop (b). Based on Craig Ch. 9 and Spong et al. Ch. 8.*

> [!tip] Quick fact
> Robot joints are normally tuned for **critical damping ($\zeta = 1.0$, $K_v = 2\omega_n$, $K_p = \omega_n^2$)** so the end effector settles fast with **zero overshoot** and never crashes into a fixture. For contact assembly, **hybrid control** separates position and force along orthogonal axes, while **impedance control** regulates dynamic stiffness $K_e$.

> [!example] Worked Example 7. Critically damped PD tuning, gravity droop and impedance contact force *(Board-format worked example)*
> A single geared robot axis has motor rotor inertia $J_m = 3.0 \times 10^{-4}\text{ kg}\cdot\text{m}^2$, reflected viscous damping $B_{\text{eq}} = 0.0020\text{ N}\cdot\text{m}\cdot\text{s/rad}$, link inertia $J_L = 0.45\text{ kg}\cdot\text{m}^2$, and a lossless gearhead of ratio $N_g = 30:1$. (a) Compute the total effective inertia $J_{\text{eq}}$ at the motor shaft. (b) Design motor-side PD gains $K_p$ and $K_d$ for a critically damped closed-loop response ($\zeta = 1.0$) with natural frequency $\omega_n = 15\text{ rad/s}$. (c) If the arm holds a horizontal posture with link gravity torque $\tau_g = 12.0\text{ N}\cdot\text{m}$, calculate the steady-state link angle droop (in degrees) without gravity compensation, and state what happens when gravity compensation is added. (d) During a surface-finishing pass, the arm switches to Cartesian impedance control with virtual normal stiffness $K_e = 2000\text{ N/m}$. If the virtual reference penetrates a rigid workpiece surface by $\Delta x = 4.0\text{ mm}$, find the steady contact force $F_{\text{contact}}$.
>
> **Basis.** Rigid transmission; lossless gearhead ($\eta_g = 1$); motor-side SISO model $J_{\text{eq}}\ddot{\theta}_m + B_{\text{eq}}\dot{\theta}_m = \tau_m - \tau_g/N_g$.
>
> **Step 1. Effective inertia $J_{\text{eq}}$ at the motor shaft**
> $$J_{\text{ref}} = \frac{J_L}{N_g^2} = \frac{0.45\text{ kg}\cdot\text{m}^2}{30^2} = 5.00 \times 10^{-4}\text{ kg}\cdot\text{m}^2$$
> $$J_{\text{eq}} = J_m + J_{\text{ref}} = 3.0 \times 10^{-4} + 5.0 \times 10^{-4} = 8.00 \times 10^{-4}\text{ kg}\cdot\text{m}^2$$
>
> **Step 2. Critically damped PD gains ($\zeta = 1.0$, $\omega_n = 15\text{ rad/s}$)**
> $$K_p = J_{\text{eq}} \omega_n^2 = (8.00 \times 10^{-4}\text{ kg}\cdot\text{m}^2)(15\text{ rad/s})^2 = 0.1800\text{ N}\cdot\text{m/rad}$$
> $$K_d = 2\zeta\omega_n J_{\text{eq}} - B_{\text{eq}} = 2(1.0)(15)(8.00 \times 10^{-4}) - 0.0020 = 0.0240 - 0.0020 = 0.0220\text{ N}\cdot\text{m}\cdot\text{s/rad}$$
>
> **Step 3. Steady-state gravity droop without versus with gravity compensation**
> $$\tau_d = \frac{\tau_g}{N_g} = \frac{12.0\text{ N}\cdot\text{m}}{30} = 0.400\text{ N}\cdot\text{m}$$
> $$e_{ss,\text{motor}} = \frac{\tau_d}{K_p} = \frac{0.400\text{ N}\cdot\text{m}}{0.1800\text{ N}\cdot\text{m/rad}} = 2.222\text{ rad}$$
> $$e_{ss,\text{link}} = \frac{e_{ss,\text{motor}}}{N_g} = \frac{2.222\text{ rad}}{30} = 0.07407\text{ rad} = 4.24^\circ$$
> Adding feedforward gravity compensation $\tau_{\text{ff}} = \tau_g / N_g = 0.400\text{ N}\cdot\text{m}$ cancels $\tau_d$ identically and drives steady-state droop to $e_{ss,\text{link}} = 0^\circ$.
>
> **Step 4. Steady impedance contact force**
> $$F_{\text{contact}} = K_e\,\Delta x = (2000\text{ N/m})(0.0040\text{ m}) = 8.00\text{ N}$$
>
> > [!success] Answer
> > (a) $J_{\text{eq}} = 8.00 \times 10^{-4}\text{ kg}\cdot\text{m}^2$; (b) $K_p = 0.180\text{ N}\cdot\text{m/rad}$, $K_d = 0.0220\text{ N}\cdot\text{m}\cdot\text{s/rad}$; (c) $e_{ss,\text{link}} = 4.24^\circ$ without compensation, $0^\circ$ with gravity compensation; (d) $F_{\text{contact}} = 8.00\text{ N}$.

## 8. Self-checks

> [!question]- 1. A 6-axis robot repeats a taught welding point within $\pm 0.04\text{ mm}$, yet misses a newly uploaded CAD coordinate by $0.65\text{ mm}$. Which specification is tight and which is loose, and why?
> > [!success]- Answer
> > **Repeatability** ($\pm 0.04\text{ mm}$) is tight, while **accuracy** ($0.65\text{ mm}$) is loose. Encoders and zero-backlash harmonic drives return reliably to the same joint counts (high repeatability), whereas unmodeled link deflection, machining tolerances, and thermal drift shift the true tip away from the ideal kinematic model (lower accuracy).

> [!question]- 2. Given ${}^0 T_B = \begin{bmatrix} R & \mathbf{p} \\ \mathbf{0}^T & 1 \end{bmatrix}$, why is the translation column of ${}^B T_0 = ({}^0 T_B)^{-1}$ equal to $-R^T \mathbf{p}$ rather than $-\mathbf{p}$?
> > [!success]- Answer
> > Because $\mathbf{p}$ is expressed in frame $\{0\}$, whereas ${}^B T_0$ requires the origin of $\{0\}$ expressed in frame $\{B\}$. Negating $\mathbf{p}$ reverses the arrow from $O_B$ to $O_0$, and pre-multiplying by $R^T = {}^B R_0$ rotates that vector into frame $\{B\}$'s axes.

> [!question]- 3. A 2R planar manipulator has $L_1 = 0.60\text{ m}$ and $L_2 = 0.40\text{ m}$. What is its reachable annular workspace, at what elbow angle $\theta_2$ is its manipulability $|\det J|$ maximized, and what is that maximum value?
> > [!success]- Answer
> > Reachable annulus: $r_{\min} = |0.60 - 0.40| = 0.20\text{ m}$ to $r_{\max} = 0.60 + 0.40 = 1.00\text{ m}$. Since $|\det J| = L_1 L_2 |\sin\theta_2|$, manipulability is maximized at $\theta_2 = \pm 90^\circ$ with $|\det J|_{\max} = (0.60)(0.40)(1) = 0.240\text{ m}^2$.

> [!question]- 4. Why can a 6-DOF robot with a spherical wrist be solved in closed form while a general 6R robot with offset wrist axes requires iterative numerical inverse kinematics?
> > [!success]- Answer
> > By **Pieper's theorem**, three intersecting wrist axes decouple position from orientation: the wrist center $\mathbf{p}_w = \mathbf{p}_e - d_6 \mathbf{a}_e$ depends only on the first three joints $(q_1, q_2, q_3)$, and once those are solved, the last three joints $(q_4, q_5, q_6)$ reduce to a 3-angle Euler extraction from ${}^3 R_6 = ({}^0 R_3)^T\,{}^0 R_6$.

> [!question]- 5. A joint must move $\Delta q = 90^\circ$ from rest to rest in $t_f = 1.5\text{ s}$ using a symmetric trapezoidal (LSPB) velocity profile. What is the minimum blend acceleration $\ddot{q}_{\min}$ below which no trapezoidal profile exists?
> > [!success]- Answer
> > $\ddot{q}_{\min} = 4|\Delta q| / t_f^2 = 4(90^\circ)/(1.5\text{ s})^2 = 160^\circ/\text{s}^2$. Below $160^\circ/\text{s}^2$, the joint cannot reach $90^\circ$ in $1.5\text{ s}$ even with a triangular velocity profile ($t_b = t_f/2$).

> [!question]- 6. If a robot axis uses an $N_g = 100:1$ harmonic drive, by what factor does the link's configuration-dependent inertia $M_{ii}(\mathbf{q})$ shrink when reflected to the motor shaft?
> > [!success]- Answer
> > By $N_g^2 = 100^2 = 10\,000\times$. Because reflected inertia scales as $1/N_g^2$, the constant motor rotor inertia $J_m$ dominates the motor shaft dynamics and suppresses nonlinear link coupling.

> [!question]- 7. Why does a pure position controller fail when inserting a tight steel peg into a rigid hole, and how does impedance control prevent jamming?
> > [!success]- Answer
> > Against a rigid wall ($K_{\text{env}} \sim 10^6\text{ N/m}$), sub-millimeter alignment error causes a pure position controller to ramp torque to maximum and generates destructive contact forces. Impedance control replaces infinite stiffness with a programmable finite stiffness $K_e$ and damping $B_e$, bounding contact force to $F = K_e \Delta x$ so the peg slides compliantly into the chamfer.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Mobility, tip resolution and backlash error
- **Spot it:** Given number of links/joints, encoder bits or CPR, gear ratio $N_g$, arm reach $L$, or gearbox backlash in arcminutes.
- **3-Minute Steps:**
  1. For serial open chains of $n$ 1-DOF joints, $M = n$ (verify with $M = 6(N-1) - \sum(6 - f_i)$ where $N = n + 1$).
  2. Compute joint angle step $\Delta\theta_{\text{joint}} = 2\pi / (N_{\text{cpr}} N_g)$ (or convert arcmin to rad via $\div 60 \times \pi/180$).
  3. Multiply by full reach: $\Delta s = L\,\Delta\theta_{\text{joint}}$.
- **Traps & conventions:** Always convert degrees or arcminutes to **radians** before multiplying by reach $L$. Use $2^b$ counts/rev for a $b$-bit absolute encoder.
- **Sanity check:** A 16-bit encoder on an $80:1$ reducer yields $\sim 1\text{ to }2\ \mu\text{m}$ resolution, whereas $1\text{ to }2\text{ arcmin}$ backlash is $0.3\text{ to }0.7\text{ mm}$ ($>100\times$ larger).

### Pattern 2: 3D homogeneous transformation and inverse
- **Spot it:** Given frame rotation angle(s) and origin translation ${}^0\mathbf{p}_B$, asked for ${}^0\mathbf{p}$ or inverse coordinates ${}^B\mathbf{q}$.
- **3-Minute Steps:**
  1. Build ${}^0 R_B$ using $R_x, R_y, R_z$ (post-multiply for moving axes; pre-multiply for fixed axes).
  2. Forward map: ${}^0\mathbf{p} = {}^0 R_B\,{}^B\mathbf{p} + {}^0\mathbf{p}_B$.
  3. Inverse map: ${}^B\mathbf{p}_0 = -{}^0 R_B^T\,{}^0\mathbf{p}_B$, then ${}^B\mathbf{q} = {}^0 R_B^T\,{}^0\mathbf{q} + {}^B\mathbf{p}_0 = {}^0 R_B^T({}^0\mathbf{q} - {}^0\mathbf{p}_B)$.
- **Traps & conventions:** Never use $-\mathbf{p}$ as the translation column of $T^{-1}$; never swap the signs in $R_y(\theta)$ ($+\sin\theta$ is in row 1, col 3).
- **Sanity check:** Check that $\|{}^0\mathbf{p} - {}^0\mathbf{p}_B\| = \|{}^B\mathbf{p}\|$ (rigid rotation preserves Euclidean length).

### Pattern 3: Standard DH forward kinematics
- **Spot it:** Given a DH table $(a_i, \alpha_i, d_i, \theta_i)$ or link lengths of a 2R/3R/SCARA arm, asked for $(x, y, z)$ and orientation.
- **3-Minute Steps:**
  1. Confirm convention: Standard DH puts $[a_i c\theta_i,\ a_i s\theta_i,\ d_i]^T$ in column 4 of ${}^{i-1}A_i$.
  2. Multiply ${}^0 T_n = {}^0 A_1 \cdots {}^{n-1} A_n$ (for planar/SCARA arms, shortcut $x = a_1 c_1 + a_2 c_{12}$, $y = a_1 s_1 + a_2 s_{12}$, $z = d_1 - d_3$ if $\alpha_2 = 180^\circ$).
  3. Read position from column 4 and tool approach vector $\mathbf{a}$ from column 3.
- **Traps & conventions:** Do not mix Standard DH (Spong/Niku) with Modified DH (Craig). Remember $\theta_2$ is **relative** to link 1, so link 2's absolute angle is $\theta_1 + \theta_2$.
- **Sanity check:** $\sqrt{x^2 + y^2} \le a_1 + a_2$ for a 2R/SCARA planar projection.

### Pattern 4: 2R planar inverse kinematics
- **Spot it:** Given $L_1, L_2$ and target $(x, y)$, asked for $(\theta_1, \theta_2)$ (elbow-up and elbow-down).
- **3-Minute Steps:**
  1. Compute $r^2 = x^2 + y^2$ and $D = (r^2 - L_1^2 - L_2^2)/(2 L_1 L_2)$; verify $|D| \le 1$.
  2. Compute $\theta_2 = \text{atan2}(\pm\sqrt{1 - D^2},\ D)$ ($+$ elbow-down, $-$ elbow-up).
  3. Compute $\theta_1 = \text{atan2}(y, x) - \text{atan2}(L_2 \sin\theta_2,\ L_1 + L_2 \cos\theta_2)$.
- **Traps & conventions:** Using $\arccos(D)$ alone drops the elbow-up branch ($\theta_2 < 0$). Always check quadrant of $(x, y)$ with `atan2(y, x)`.
- **Sanity check:** Plug $(\theta_1, \theta_2)$ back into $L_1 c_1 + L_2 c_{12}$ and $L_1 s_1 + L_2 s_{12}$ to confirm exact match with $(x, y)$.

### Pattern 5: Jacobian, singularity and static joint torques
- **Spot it:** Given $L_1, L_2, \theta_1, \theta_2$, joint speeds $\dot{\mathbf{q}}$ or tip force $\mathbf{F}$, asked for $\mathbf{v}_e$, singularities, or static torques $\boldsymbol{\tau}$.
- **3-Minute Steps:**
  1. Write $J = \begin{bmatrix} -L_1 s_1 - L_2 s_{12} & -L_2 s_{12} \\ L_1 c_1 + L_2 c_{12} & L_2 c_{12} \end{bmatrix}$ and $\det J = L_1 L_2 \sin\theta_2$.
  2. Forward velocity: $\mathbf{v}_e = J\dot{\mathbf{q}}$; inverse velocity: $\dot{\mathbf{q}} = J^{-1}\mathbf{v}_e$ (only if $\det J \neq 0$).
  3. Static torques: $\boldsymbol{\tau} = J^T\mathbf{F}$.
- **Traps & conventions:** Never use $J^{-1}\mathbf{F}$ for static torque (it is $J^T\mathbf{F}$!). Remember $\dot{\theta}$ must be in **rad/s** to get $\mathbf{v}_e$ in m/s.
- **Sanity check:** Check power balance: $\boldsymbol{\tau}^T \dot{\mathbf{q}} = \mathbf{F}^T \mathbf{v}_e$ (units $\text{N}\cdot\text{m/s} = \text{W}$).

### Pattern 6: Trajectory profiles and critically damped PD tuning
- **Spot it:** Given rest-to-rest move $(q_0 \to q_f, t_f)$ for cubic/LSPB, or joint inertia $(J_m, J_L, N_g, B_{\text{eq}})$ and desired $(\zeta, \omega_n)$.
- **3-Minute Steps:**
  1. Cubic: $a_2 = 3\Delta q/t_f^2$, $a_3 = -2\Delta q/t_f^3$, $\dot{q}_{\max} = 1.5|\Delta q|/t_f$, $\ddot{q}_{\max} = 6|\Delta q|/t_f^2$.
  2. LSPB: check $\ddot{q}_b \ge 4|\Delta q|/t_f^2$; then $t_b = \frac{1}{2}t_f - \frac{1}{2}\sqrt{(t_f^2 \ddot{q}_b - 4|\Delta q|)/\ddot{q}_b}$ and $v_c = \ddot{q}_b t_b$.
  3. PD tuning: $J_{\text{eq}} = J_m + J_L/N_g^2$, $K_p = J_{\text{eq}}\omega_n^2$, $K_d = 2\zeta\omega_n J_{\text{eq}} - B_{\text{eq}}$; gravity droop $e_{ss,\text{link}} = \tau_g / (N_g^2 K_p)$.
- **Traps & conventions:** Convert degrees to radians before multiplying by inertia $J$ (in $\text{kg}\cdot\text{m}^2$) to compute torques in $\text{N}\cdot\text{m}$.
- **Sanity check:** For a valid LSPB, $0 < t_b \le t_f/2$, and $v_c$ is always smaller than the cubic peak velocity $1.5|\Delta q|/t_f$ when $t_b < t_f/3$.

## Appendix A. Formula Sheet

### Anatomy, spatial transforms and kinematics
| Relation | Formula | Symbols and SI units |
|---|---|---|
| Spatial Gruebler-Kutzbach mobility | $M = 6(N - 1) - \sum_{i=1}^J (6 - f_i)$ | $N$ links (incl. base), $J$ joints, $f_i$ joint DOF |
| Encoder tip resolution | $\Delta s = L \cdot \dfrac{2\pi}{N_{\text{cpr}} N_g}$ | $L$ reach (m), $N_{\text{cpr}}$ counts/rev, $N_g$ gear ratio |
| Orthogonal rotation matrix | $R^{-1} = R^T,\quad \det(R) = +1$ | $R \in SO(3)$, dimensionless |
| Homogeneous point map | ${}^A\mathbf{p} = {}^A R_B\,{}^B\mathbf{p} + {}^A\mathbf{p}_B$ | ${}^A\mathbf{p}, {}^B\mathbf{p}$ position vectors (m) |
| Inverse homogeneous transform | $T^{-1} = \begin{bmatrix} R^T & -R^T\mathbf{p} \\ \mathbf{0}^T & 1 \end{bmatrix}$ | $T \in SE(3)$ |
| Standard DH link transform | ${}^{i-1}A_i = \text{Rot}_{z,\theta_i}\text{Trans}_{z,d_i}\text{Trans}_{x,a_i}\text{Rot}_{x,\alpha_i}$ | $a_i, d_i$ (m); $\alpha_i, \theta_i$ (rad) |
| 2R planar forward kinematics | $x = L_1 c_1 + L_2 c_{12},\quad y = L_1 s_1 + L_2 s_{12}$ | $L_1, L_2$ (m); $\theta_1, \theta_2$ (rad) |
| 2R planar inverse kinematics | $D = \dfrac{x^2+y^2-L_1^2-L_2^2}{2L_1 L_2},\quad \theta_2 = \text{atan2}(\pm\sqrt{1-D^2}, D)$ | $|D| \le 1$; $+$ elbow-down, $-$ elbow-up |
| Spherical wrist center (Pieper) | $\mathbf{p}_w = \mathbf{p}_e - d_6 \mathbf{a}_e,\quad {}^3R_6 = ({}^0R_3)^T\,{}^0R_6$ | $d_6$ wrist-to-tip distance (m) |

### Differential kinematics, dynamics, trajectories and control
| Relation | Formula | Symbols and SI units |
|---|---|---|
| Velocity mapping & Jacobian | $\boldsymbol{\xi} = J(\mathbf{q})\dot{\mathbf{q}}$; revolute col $i$: $\begin{bmatrix} \mathbf{z}_{i-1}\times(\mathbf{p}_e-\mathbf{p}_{i-1}) \\ \mathbf{z}_{i-1} \end{bmatrix}$ | $\dot{\mathbf{q}}$ (rad/s or m/s), $\mathbf{v}_e$ (m/s), $\boldsymbol{\omega}_e$ (rad/s) |
| 2R determinant / manipulability | $\det J = L_1 L_2 \sin\theta_2,\quad w = \sqrt{\det(JJ^T)}$ | Singular at $\theta_2 = 0^\circ, 180^\circ$ |
| Static force-torque duality | $\boldsymbol{\tau} = J^T(\mathbf{q})\mathbf{F}$ | $\boldsymbol{\tau}$ ($\text{N}\cdot\text{m}$ or N), $\mathbf{F}$ (N, $\text{N}\cdot\text{m}$) |
| Euler-Lagrange dynamics | $M(\mathbf{q})\ddot{\mathbf{q}} + C(\mathbf{q},\dot{\mathbf{q}})\dot{\mathbf{q}} + \mathbf{G}(\mathbf{q}) = \boldsymbol{\tau} - J^T\mathbf{F}_{\text{ext}}$ | $M$ ($\text{kg}\cdot\text{m}^2$), $C\dot{\mathbf{q}}, \mathbf{G}, \boldsymbol{\tau}$ ($\text{N}\cdot\text{m}$) |
| Cubic trajectory (rest-to-rest) | $q(t) = q_0 + \dfrac{3\Delta q}{t_f^2}t^2 - \dfrac{2\Delta q}{t_f^3}t^3$ | $\dot{q}_{\max} = \dfrac{3|\Delta q|}{2t_f},\quad \ddot{q}_{\max} = \dfrac{6|\Delta q|}{t_f^2}$ |
| Trapezoidal LSPB blend | $\ddot{q}_{\min} = \dfrac{4|\Delta q|}{t_f^2},\quad t_b = \dfrac{t_f}{2} - \dfrac{1}{2}\sqrt{\dfrac{t_f^2\ddot{q}_b - 4|\Delta q|}{\ddot{q}_b}}$ | $v_c = \ddot{q}_b t_b$ |
| Geared joint PD gains | $J_{\text{eq}} = J_m + \dfrac{J_L}{N_g^2},\quad K_p = J_{\text{eq}}\omega_n^2,\quad K_d = 2\zeta\omega_n J_{\text{eq}} - B_{\text{eq}}$ | $\zeta = 1.0$ (critically damped) |
| PD gravity droop (no comp.) | $e_{ss,\text{link}} = \dfrac{\tau_g}{N_g^2 K_p}$ | $\tau_g$ link gravity torque ($\text{N}\cdot\text{m}$) |
| Computed-torque control law | $\boldsymbol{\tau} = \hat{M}(\ddot{\mathbf{q}}_d + K_v\dot{\mathbf{e}} + K_p\mathbf{e}) + \hat{C}\dot{\mathbf{q}} + \hat{\mathbf{G}}$ | $\ddot{\mathbf{e}} + K_v\dot{\mathbf{e}} + K_p\mathbf{e} = \mathbf{0}$ |
| Steady impedance contact force | $\mathbf{F}_{\text{contact}} = K_e(\mathbf{x}_d - \mathbf{x})$ | $K_e$ virtual stiffness (N/m) |

## Appendix B. Board Traps

1. **Confusing repeatability with accuracy:** Industrial robots have much tighter repeatability ($\pm 0.02\text{ to }0.10\text{ mm}$) than accuracy ($0.2\text{ to }1.0\text{ mm}$), never the reverse.
2. **Forgetting to convert degrees or arcminutes to radians:** Computing tip arc error $\Delta s = L\,\Delta\theta$ or linear velocity $v = L\dot{\theta}$ with $\Delta\theta$ in degrees inflates the answer by $57.3\times$.
3. **Wrong sign in $R_y(\theta)$:** Unlike $R_x$ and $R_z$, the elementary y-axis rotation matrix places $+\sin\theta$ in row 1, column 3 and $-\sin\theta$ in row 3, column 1.
4. **Swapping pre-multiplication and post-multiplication:** Fixed-frame (extrinsic) rotations pre-multiply on the left; current-frame (intrinsic) rotations post-multiply on the right.
5. **Inverting a homogeneous matrix with $-\mathbf{p}$:** The translation vector of $T^{-1}$ is $-R^T\mathbf{p}$, not $-\mathbf{p}$.
6. **Mixing Standard DH (Spong/Niku) and Modified DH (Craig):** Their frame origins and multiplication orders differ; plugging a Craig table into a Standard DH matrix yields wrong coordinates.
7. **Treating robotic $\theta_2$ as a global angle:** In DH notation, $\theta_2$ is measured relative to link 1's extension, so link 2's orientation is $\theta_1 + \theta_2$ (unlike Norton's global four-bar angle $\theta_3$ in [[Position, Velocity and Acceleration Analysis]]).
8. **Using $\arccos(D)$ instead of `atan2` in inverse kinematics:** $\arccos$ returns only $[0, \pi]$, dropping the elbow-up solution ($\theta_2 < 0$).
9. **Using $J^{-1}\mathbf{F}$ instead of $J^T\mathbf{F}$ for static torques:** Velocities map via $J$ (and $J^{-1}$), while static forces map via the transpose $J^T$.
10. **Assuming $\det J$ depends on base angle $\theta_1$:** For a 2R arm, $\det J = L_1 L_2 \sin\theta_2$ depends only on the elbow angle $\theta_2$; rotating the base rotates the whole arm without changing manipulability.
11. **Choosing an LSPB acceleration below $4|\Delta q|/t_f^2$:** The discriminant $t_f^2 \ddot{q}_b - 4|\Delta q|$ becomes negative so the move cannot finish in time $t_f$.
12. **Tuning a robot joint for $\zeta < 1$ near rigid fixtures:** Underdamped gains produce overshoot (e.g., $16.3\%$ at $\zeta = 0.5$) and can drive the end effector into the workpiece; tune for $\zeta = 1.0$.

## Appendix C. Source Index and Figure Specifications

### Source mapping

| Source | Chapters / Scope | Sections fed |
|---|---|---|
| John J. Craig, *Introduction to Robotics: Mechanics and Control* (4th ed., Pearson) | Ch. 1 (Introduction), Ch. 2 (Spatial Descriptions), Ch. 3 (Manipulator Kinematics, Modified DH note), Ch. 4 (Inverse Kinematics), Ch. 5 (Jacobians & Static Forces), Ch. 6 (Dynamics), Ch. 7 (Trajectory Generation), Ch. 9 (Linear/Nonlinear Control), Ch. 11 (Force Control) | Sections 1 to 7, Appendices A and B |
| Mark W. Spong, Seth Hutchinson & M. Vidyasagar, *Robot Modeling and Control* (2nd ed., Wiley) | Ch. 1 (Intro & Mobility), Ch. 2 (Rigid Motions), Ch. 3 (Standard DH & Pieper Decoupling), Ch. 4 (Velocity Kinematics & Singularity), Ch. 5 (Trajectories), Ch. 7 (Euler-Lagrange Dynamics), Ch. 8 (Independent Joint & Inverse Dynamics Control) | Sections 1 to 7, Appendices A and B |
| Bruno Siciliano et al., *Robotics: Modelling, Planning and Control* (Springer) | Ch. 1 to 4 (Kinematics, Manipulability, Trajectories), Ch. 7 to 9 (Dynamics, Motion Control, Interaction/Impedance Control) | Sections 1, 2, 4, 5, 7 |
| Saeed B. Niku, *Introduction to Robotics: Analysis, Control, Applications* (3rd ed., Wiley) | Ch. 1 (Anatomy, Workspace, Accuracy/Repeatability), Ch. 2 (Standard DH), Ch. 3 (Differential Motion) | Sections 1, 3, 5 |
| W. Bolton, *Mechatronics* (6th ed., Pearson) | Ch. 9 (Actuators & Drives), Ch. 19 (Mechatronic Systems & Robotics) | Sections 1, 6, 7 |
| CHED Memorandum Order No. 97, s. 2017 | BSME Suggested Elective A: Mechatronics Engineering syllabus | Scope & alignment |

### Figure inventory (`Images/`)

| File | Embedded in | Description and data basis |
|---|---|---|
| `rob-01-configurations-and-workspace.webp` | Section 1.3 | SCARA (RRP) kinematic skeleton and annular workspace, stiffness vs dexterity comparison across topologies, and accuracy vs repeatability target diagram (Craig Ch. 1; Niku Ch. 1). |
| `rob-02-frames-and-transformations.webp` | Section 2.3 | 2D projection of base frame $\{0\}$ to rotated/translated tool frame $\{B\}$ illustrating ${}^0\mathbf{p} = {}^0R_B\,{}^B\mathbf{p} + {}^0\mathbf{p}_B$ (Craig Ch. 2). |
| `rob-03-dh-parameters-and-fk.webp` | Section 3.2 | Standard DH link parameter geometry $(a_i, \alpha_i, d_i, \theta_i)$ alongside top-view kinematic plot of the 3-DOF SCARA in Worked Example 3 (Spong et al. Ch. 3). |
| `rob-04-inverse-kinematics-branches.webp` | Section 4.2 | 2R planar manipulator annular workspace ($0.10 \le r \le 0.90\text{ m}$) with elbow-down and elbow-up solutions reaching $P(0.55, 0.35)\text{ m}$ (Worked Example 4; Spong et al. Ch. 3). |
| `rob-05-jacobian-and-singularity.webp` | Section 5.3 | Velocity manipulability ellipses at $\theta_2 = 90^\circ$ (dexterous) vs $\theta_2 = 15^\circ$ (near-singular boundary narrowing) and static tip force vector $\mathbf{F}$ (Siciliano et al. Ch. 3). |
| `rob-06-trajectory-profiles.webp` | Section 6.2 | Computed position, velocity, and acceleration curves comparing cubic polynomial and trapezoidal LSPB profiles for Worked Example 6 ($15^\circ \to 75^\circ$ in $2.0\text{ s}$; Craig Ch. 7). |
| `rob-07-control-architectures.webp` | Section 7.3 | Computed-torque (inverse dynamics) control block diagram and normalized joint step responses comparing $\zeta = 1.0$, $\zeta = 0.5$, and PD-only gravity droop (Worked Example 7; Craig Ch. 9). |
