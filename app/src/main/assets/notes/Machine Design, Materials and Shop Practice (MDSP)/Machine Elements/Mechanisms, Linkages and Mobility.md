---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Machine Elements
topic: "Mechanisms & kinematics of machinery"
subtopic:
  - Kinematic fundamentals
  - Linkages
  - Linkages & four-bar
  - Intermittent & special mechanisms
concepts:
  - Links, pairs, chains, mechanism, machine, structure
  - Gruebler and Kutzbach mobility; paradoxes and idle freedoms
  - Grashof's law and its classes; inversions of the four-bar and slider-crank
  - Quick return, Scotch yoke, Oldham coupling
  - Straight-line, toggle, steering, Geneva, ratchet, Hooke's and CV joints
sources:
  - "Norton, Design of Machinery, Ch. 1 to 3 (by chapter)"
  - "Uicker, Pennock and Shigley; Myszka; Khurmi and Gupta, Theory of Machines (by chapter)"
  - "Francis, MDSP Practice Problems 1 (Feb 2006), Nos. 48 to 52, 57 to 59"
status: unread
board-subject: MD
tags:
  - mechanisms
  - mobility
  - grashof
  - four-bar
  - quick-return
  - hookes-joint
  - geneva
semester: 3rd Year - 2nd Semester
needs:
  - "[[Vectors and Kinematics]]"
  - "[[Plane and Solid Geometry (Mensuration)]]"
---

# Mechanisms, Linkages and Mobility

> [!abstract] Overview
> - **Sections 1 to 4:** machine, mechanism and structure; links, pairs and chains; pure rolling contact of cylinders; mobility by Gruebler and Kutzbach with paradoxes and idle freedoms.
> - **Sections 5 to 7:** the four-bar, Grashof's law and its inversions; inversions of the slider-crank (quick return) and double-slider chains.
> - **Sections 8 to 11:** straight-line, toggle, steering, Geneva, ratchet, indexing, Hooke's and CV joints.
> - **Worked examples** are checked in Python; Francis Nos. 48 to 52 and 57 to 59 are answered directly.

**Sources.** The pack is built from four standard texts cited by chapter only: Robert L. Norton, *Design of Machinery*; Uicker, Pennock and Shigley, *Theory of Machines and Mechanisms*; Myszka, *Machines and Mechanisms*; and Khurmi and Gupta, *Theory of Machines*. Philippine board material is the review lecture of Engr. Jose R. Francisco (Feb 2006), cited *(Francis No. n)* with the item number of the staged excerpt. Section 11 follows the treatment of Hooke's joint in Khurmi and Gupta and in Uicker. No page numbers are given; the chapter references follow the usual editions (Appendix C).

**How to read this pack.** Sections 1, 2, 5 and 6 to 11 are description with a few formulas; the board asks them as definitions. Sections 3, 4 and the numeric parts of 5, 6 and 9 to 11 are calculation, collected with 10-second triggers in the Solving Guide.

**Assumed background.** Trigonometry on triangles (the cosine law), friction angle ([[Dry Friction and Applications]]), two-force members ([[Structural Analysis (Trusses, Frames, and Machines)]]) and rigid-body kinematics ([[Dynamics of Rigid Bodies Overview]]). Later packs: [[Position, Velocity and Acceleration Analysis]], [[Cams and Followers]], [[Gears and Gear Trains]], [[Force Analysis, Balancing and Flywheels]]; component strength in [[Keys and Couplings]], [[Levers]], [[Power Screws]].

> [!info] Notation used in all five Machine Elements packs
> | Symbol | Meaning |
> |---|---|
> | $N$ | number of links, **frame included** (many Philippine texts write $L$; this course keeps $L$ for a link length) |
> | $J_1$, $J_2$ | number of lower pairs (one-freedom joints) and higher pairs (two-freedom joints) in a planar mechanism |
> | $M$ | mobility, the number of degrees of freedom |
> | link 1, 2, 3, 4 | frame (ground), input (crank), coupler (floating link), output (rocker or follower) |
> | $L_1$ to $L_4$ | lengths of those links; the pins are $O_2$ and $O_4$ on the frame, $A$ between links 2 and 3, $B$ between 3 and 4 |
> | $s,\ l,\ p,\ q$ | shortest, longest and the two intermediate link lengths (Grashof's law) |
> | $\theta_2,\theta_3,\theta_4$ | link angles measured counterclockwise from the frame line $O_2O_4$ |
> | $\omega,\ \alpha$ | angular velocity, angular acceleration (rad/s, rad/s$^2$) |
> | $\gamma$ | transmission angle (used from [[Position, Velocity and Acceleration Analysis]]); $\mu$ is reserved for friction |
> | $Q$ | time ratio (slow stroke time over quick stroke time) |
> | $\beta$ | angle between the shafts of a Hooke's joint |
> | $\delta_i,\ \delta_o$ | steering angles of the inner and outer wheel |
> | $\phi$ | pressure angle of a cam or a gear tooth ([[Cams and Followers]], [[Gears and Gear Trains]]) |
>
> *(Norton, Ch. 2, for the link-numbering and angle conventions)*

---

## 1. Machines, mechanisms and structures

Kinematics is the study of motion **without reference to the forces** that cause it; kinetics adds the forces. Kinematics of machinery asks how the parts of a machine move relative to one another, and the answer starts from a small set of definitions that the board asks word for word *(Uicker, Ch. 1; Khurmi TOM, introduction)*.

> [!info] Link
> A **link** is a rigid body, or a body treated as rigid, that carries one or more joints by which it connects to other bodies. In the board's wording it is "one of the rigid members joined together to form a kinematic chain", or a rigid intermediate connector that can push or pull, such as the connecting rod of a steam engine. A **joint** is the permanent contact between two links; the relative motion the joint permits is the **joint variable**.
>
> Links are named by the number of joints they carry: **binary** (2), **ternary** (3), **quaternary** (4).
>
> *(Norton, Ch. 2; Uicker, Ch. 1)*

![[8.1-01-link-types.png|560]]
*Fig. 1. Binary, ternary and quaternary links. Norton, Ch. 2.*

A link need not be a stiff bar. The definition admits a **flexible connector** that is assumed inextensible and carries tension only: a belt, rope or chain, which older texts call a **band**. A fluid column in a hydraulic linkage behaves the same way. Springs are not links; they are force elements.

> [!info] Frame, driver, follower
> The **frame** supports the moving parts and fixes their paths; all motion is measured relative to it. The **driver** causes motion, the **follower** is moved. A **crank** turns fully about a fixed pivot, a **rocker** oscillates, and the **coupler** floats between them. *(Uicker, Ch. 1)*

### 1.1 Machine, mechanism and structure

The three terms differ by what the assembly does with motion and load.

> [!info] Mechanism, machine, structure
> - A **mechanism** is a combination of rigid bodies so arranged that the motion of one **compels** the motion of the others, according to a law that depends on the arrangement. Its job is to transform motion.
> - A **machine** is a combination of mechanisms that **transforms, transmits or uses energy, load or motion** *(Francis No. 57 to 59)*; an older wording is "a combination of resistant bodies so arranged that by their means the mechanical forces of nature can be compelled to produce some effect or work, accompanied by certain determinate motions".
> - A **structure** is a combination of resistant bodies capable of transmitting forces or carrying loads but with **no relative motion** between its parts.
> - A **mechanical system** is, in Francis's phrase, a synergistic collection of machine elements; **design** is the transformation of concepts into machinery *(Francis No. 57 to 59)*.
>
> *(Uicker, Ch. 1; Khurmi TOM)*

The practical test between the first and third is the mobility count of Section 4: $M\ge 1$ with one link fixed is a mechanism, $M=0$ a structure (a truss is the standard example), and $M<0$ a **statically indeterminate** structure. A mechanism turns into a machine when forces and energy flow through it; the four-bar linkage of a windshield wiper is a mechanism, the wiper with its motor is a machine.

> [!tip] Quick fact
> - **Mechanism:** compelled relative motion, motion transformed. **Machine:** energy, load or motion transformed, transmitted or used. **Structure:** load carried, no relative motion.
> - **Kinematics** is motion without forces; **kinetics** includes the forces; **statics** is the no-motion case.
> - A kinematic chain becomes a mechanism **when one link is fixed** (the board's wording).

### 1.2 Types of motion the board names

The board names **rectilinear translation** (every point on a straight path, as the piston of an engine), **rotation** about a fixed axis, **helical motion** (rotation with uniform translation along the axis; a point at fixed distance from the axis traces a helix), **plane motion** (translation plus rotation, as the connecting rod) and **retarded motion** (velocity diminishing with time).

A body is **completely constrained** if it has one possible motion for a given input (a slider in a rectangular guide), **incompletely constrained** if the motion depends on the direction of the applied force (a shaft in a circular hole can both turn and slide), and **successfully constrained** if a force or a spring, not geometry alone, keeps it in contact (a cam follower held by a spring) *(Khurmi TOM)*.

---

## 2. Kinematic pairs and chains

> [!info] Kinematic pair
> A **kinematic pair** is a connection of two links that permits relative motion. The board's definition: a pair has **two elements that allow relative motion**. Pairs divide by the nature of the contact *(Uicker, Ch. 1; Reuleaux's classification)*:
>
> - A **lower pair** has **surface contact** between the two elements. In Reuleaux's description one element not only forms the envelope of the other but encloses it, the two forms being geometrically identical, one solid and one hollow.
> - A **higher pair** has **point or line contact**: the elements do not enclose each other.
>
> *(Norton, Ch. 2; Khurmi TOM)*

![[8.1-02-lower-pairs.png|600]]
*Fig. 2. The six lower pairs with their freedom $f$. Norton, Ch. 2 (Reuleaux's six).*

The six lower pairs are the **revolute** (turning, pin) pair, the **prismatic** (sliding) pair, the **screw** (helical) pair, the **cylindrical** pair, the **spherical** pair and the **planar** pair. A revolute, prismatic or screw pair allows one freedom $f=1$; the cylindrical pair $f=2$ (rotation and translation along the same axis); the spherical and planar pairs $f=3$. In a planar mechanism only the revolute and prismatic pairs occur, and both are one-freedom joints.

| Pair | Contact | Freedom $f$ | Examples |
|---|---|---|---|
| Revolute (turning) | surface | 1 | shaft turning in a bearing, crank pin |
| Prismatic (sliding) | surface | 1 | piston in a cylinder, crosshead in guides |
| Screw (helical) | surface | 1 | lead screw and nut (rotation and advance are tied by the lead) |
| Cylindrical | surface | 2 | a sleeve that both turns and slides on a shaft |
| Spherical | surface | 3 | ball-and-socket, automobile ball joint |
| Planar | surface | 3 | a block on a flat table |
| Higher pair | point or line | 2 (planar) | cam and follower, gear teeth, wheel on a rail |

> [!tip] Quick fact
> - **Lower pairs:** surface contact; **a shaft revolving in a bearing is a lower (turning) pair**. **Higher pairs:** point or line contact; a **cam with a roller follower** and **tooth gearing** are higher pairs.
> - The **slider-crank chain** contains three turning pairs and one sliding pair; the **elliptical trammel** two turning and two sliding pairs; a **pantograph** and the **four-bar** only lower pairs; the **Scott Russell** mechanism sliding and turning pairs.
> - A kinematic chain needs a **minimum of 4 links and 4 turning pairs** to be a closed one-freedom mechanism with all lower pairs.

### 2.1 Closure of a pair

A pair keeps its two elements together in one of two ways. **Form closure** (self-closed pair) holds them by geometry: a shaft in a bearing cannot separate. **Force closure** (force-closed pair) needs an external force, a spring or gravity: a cam follower is held on the cam by a spring, a flat-faced follower by its weight. A force-closed pair works only while the force is present; loss of closure shows up as the follower leaving the cam *(Norton, Ch. 2; treated with cams in [[Cams and Followers]])*.

### 2.2 Kinematic chains

> [!info] Kinematic chain, mechanism, inversion
> A **kinematic chain** is an assembly of links and joints. A chain is **closed** if every link is connected to at least two others (the links form one or more loops) and **open** if not (a robot arm). Fixing one link of a one-freedom chain makes it a **mechanism**. Fixing a different link of the same chain gives a different mechanism, an **inversion** of the chain. A chain of $N$ links therefore has $N$ inversions; some are geometrically identical.
>
> *(Norton, Ch. 2; Khurmi TOM)*

The **four-bar chain** (four links, four revolute joints) and the **slider-crank chain** (three revolutes and a prism) each have four inversions; Sections 5 to 7 draw them. Chains of more links include the **Watt** and **Stephenson** six-bars (two forms of the one-freedom six-bar chain) and sixteen eight-bar forms *(Norton, Ch. 2)*.

The relation between links and joints in a closed chain follows from the loop count. A chain with $J$ joints (all one-freedom) and $N$ links has $J-N+1$ independent loops. For a chain of mobility one the mobility count of Section 4 gives $3(N-1)-2J=1$, hence

$$J=\tfrac32N-2\qquad\text{or}\qquad N=\tfrac23(J+2)$$

so $N$ must be **even** (4, 6, 8, ...) when all joints are lower pairs and $M=1$; the bank states it as $L=\tfrac23(J+2)$ with $L$ the number of links.

The **pantograph** is a four-bar parallelogram of links with one point fixed and a tracing point on another link; it copies a path to a different scale and, with one pivot fixed, has mobility two (Example 3h). Pulleys change the direction of an applied tensile force; the dividing head does indexing in a machine tool (Section 10).

---

## 3. Pure rolling contact: friction wheels

Two cylinders pressed together and turning without slip form a higher pair with line contact: the surface speeds at the contact line are equal. This is the oldest way to transmit motion between parallel shafts, and the bank sets many problems on it. Gears ([[Gears and Gear Trains]]) replace the friction with teeth but keep the same pitch-circle kinematics.

> [!info] Rolling-contact relations
> For cylinders of diameters $D_1$, $D_2$ turning at speeds $N_1$, $N_2$ without slip:
>
> $$\omega_1r_1=\omega_2r_2\qquad\Rightarrow\qquad\frac{N_1}{N_2}=\frac{D_2}{D_1}$$
>
> The **speed ratio** is the inverse of the diameter ratio. Center distance $C$:
>
> $$C=\frac{D_1+D_2}{2}\ \text{(external contact, opposite rotation)}\qquad C=\frac{D_2-D_1}{2}\ \text{(internal contact, same rotation)}$$
>
> For a **chain** A-B-C-... each wheel touching the next, the span between two end wheels **includes every intermediate diameter**: $C_{AC}=r_A+2r_B+r_C$.
>
> *(Uicker, Ch. 1; Khurmi TOM, friction wheels)*

![[8.1-03-rolling-cylinders.png|600]]
*Fig. 3. External, internal and chained contact; the span of a chain counts the middle wheel in full. Uicker, Ch. 1.*

> [!example] Worked Example 1. Two rolling cylinders in the three board forms (board-style problems built on the relations above)
> (a) Two parallel shafts are connected by cylinders in pure rolling contact turning in the **same direction** with a speed ratio $N_1/N_2=2.75$; the smaller cylinder is 22 cm in diameter. Find the center distance.
> (b) Two cylinders rolling in **opposite directions** have a speed ratio of 3; the driver is 10 in in diameter. Find the center distance.
> (c) Two cylinders rolling in the same direction have a speed ratio of 2.5 and a center distance of 50 cm. Find the diameter of the larger cylinder.
>
> **Basis:** diameters are inversely proportional to speeds; same direction means internal contact.
>
> **(a)** The larger cylinder turns slower, so $D_2=2.75(22)=60.5$ cm.
>
> $C=(D_2-D_1)/2=(60.5-22)/2=19.25$ cm
>
> **(b)** The driver is faster, hence smaller: $D_2=3(10)=30$ in.
>
> $C=(10+30)/2=20$ in
>
> **(c)** $D_2=2.5D_1$ and $C=(D_2-D_1)/2=0.75D_1=50$ cm, so $D_1=66.67$ cm.
>
> $D_2=2.5(66.67)=166.67$ cm
>
> > [!success] Answer
> > (a) 19.25 cm; (b) 20 in; (c) 166.67 cm.

> [!example] Worked Example 2. Chains of rolling cylinders (board-style problems)
> (a) Cylinders A, B, C in a row turn at speeds 4:2:1; A is 10 cm in diameter. Find A to C.
> (b) Four cylinders A, B, C, D in a row, speed ratio 5:3:1:4, A to C 70 in. Find the diameter of D.
>
> **Basis:** diameters are proportional to $1/\text{speed}$; the span from A to C passes through B, so $C_{AC}=r_A+2r_B+r_C$ in the same row.
>
> **(a)** $D\propto 1/4:1/2:1=1:2:4$, so $D_A=10$, $D_B=20$, $D_C=40$ cm.
>
> $C_{AC}=5+20+20=45$ cm
>
> **(b)** $D\propto 1/5:1/3:1:1/4$; multiply by 60: $12:20:60:15$. In these units $C_{AC}=\tfrac12(12)+20+\tfrac12(60)=56$.
>
> The unit is $70/56=1.25$ in, so $D_D=15(1.25)=18.75$ in.
>
> > [!success] Answer
> > (a) 45 cm; (b) 18.75 in.

> [!warning] Trap: a chain is not a pair
> Treating A to C as $(D_A+D_C)/2$ ignores the middle wheel. Whenever three or more cylinders are named, draw them in a row and add every intermediate diameter.

**Evans friction cones** (two frustums of cones) give a variable velocity ratio between parallel shafts.

---

## 4. Mobility: degrees of freedom of a mechanism

The **mobility** $M$ of a mechanism is the number of independent inputs needed to fix the position of every link, that is, its degrees of freedom. It is found by counting freedoms and subtracting constraints *(Norton, Ch. 2; Uicker, Ch. 1)*.

### 4.1 Gruebler's and Kutzbach's criteria

A free rigid body in a plane has three freedoms (two translations and a rotation). A mechanism of $N$ links with the frame fixed has $N-1$ moving links and so $3(N-1)$ freedoms before any joint is added. A lower pair (revolute or prismatic) allows only one of the three relative motions and therefore removes **2** freedoms; a higher pair removes **1**.

> [!info] Gruebler's equation (planar mobility)
> $$M=3(N-1)-2J_1-J_2$$
>
> $N$ = number of links including the frame; $J_1$ = number of one-freedom joints (revolute, prismatic); $J_2$ = number of two-freedom (higher) joints, such as a cam contact, a gear mesh or a pin in a slot. Units: dimensionless. The Philippine texts print it with $L$ for links, $j$ for joints and $h$ for higher pairs: $M=3(L-1)-2j-h$.
>
> *(Norton, Ch. 2; Khurmi TOM)*

> [!info] Kutzbach's equation (general and spatial mobility)
> For a joint of freedom $f_i$ the number of constraints is $\lambda-f_i$, with $\lambda=3$ for planar and $\lambda=6$ for spatial motion:
>
> $$M=\lambda(N-1)-\sum_i(\lambda-f_i)\ =\ \lambda(N-1-J)+\sum_i f_i$$
>
> Spatial, with $J_k$ joints of freedom $k$: $M=6(N-1)-5J_1-4J_2-3J_3-2J_4-J_5$. Planar, putting $f=1$ for $J_1$ joints and $f=2$ for $J_2$ joints, the equation reduces to Gruebler's.
>
> *(Norton, Ch. 2; Uicker, Ch. 1)*

The result is read as follows: $M\ge2$ needs $M$ separate inputs (a five-bar needs two motors); $M=1$ is the **constrained mechanism** with one input; $M=0$ is a **structure** (a statically determinate truss has $M=0$); $M<0$ is a **preloaded** or statically indeterminate structure.

### 4.2 Counting rules

1. **Count the frame** as a link, once, however many parts it has.
2. A pin common to $k$ links counts as $k-1$ revolute joints ($k=3$: two joints, as at the fixed pivot of the Peaucellier cell).
3. A slider counts as a prismatic joint ($J_1$); the slider block is a link.
4. A **pin in a slot**, a **cam contact** and a **gear mesh** are two-freedom contacts, each one $J_2$.
5. A **roller** on a cam is a separate link whose spin is an idle freedom (Section 4.5).
6. A wheel rolling without slip on an otherwise free surface counts as a one-freedom joint in Norton; a gear mesh or cam contact, where sliding occurs, is always $J_2$.[^rolling-joint]

![[8.1-04-mobility-examples.png|640]]
*Fig. 4. Six drawn mechanisms counted in Worked Example 3. Norton, Ch. 2; the coupled-wheel drive is the classic paradox.*

> [!example] Worked Example 3. Mobility of drawn linkages (Fig. 4, with the Peaucellier cell of Fig. 10)
> Find $M$ for (a) the four-bar, (b) the slider-crank, (c) the five-bar, (d) the coupled drive wheels (three equal parallel cranks joined by one coupling rod), (e) a cam with a roller follower, (f) a gear pair, (g) the Peaucellier-Lipkin cell, (h) a pantograph with one pivot fixed.
>
> **Basis:** Gruebler, $M=3(N-1)-2J_1-J_2$.
>
> | Mechanism | $N$ | $J_1$ | $J_2$ | $M=3(N-1)-2J_1-J_2$ |
> |---|---|---|---|---|
> | (a) four-bar | 4 | 4 | 0 | $9-8=1$ |
> | (b) slider-crank | 4 | 4 (three R, one P) | 0 | $9-8=1$ |
> | (c) five-bar | 5 | 5 | 0 | $12-10=2$ |
> | (d) coupled wheels | 5 | 6 | 0 | $12-12=0$ |
> | (e) roller cam | 4 (frame, cam, follower, roller) | 3 (cam pivot, guide, roller pin) | 1 | $9-6-1=2$ |
> | (f) gear pair | 3 | 2 | 1 | $6-4-1=1$ |
> | (g) Peaucellier cell | 8 | 10 | 0 | $21-20=1$ |
> | (h) pantograph | 5 (frame plus four bars) | 5 | 0 | $12-10=2$ |
>
> For (g) the joints are: the pivot $O$ where the frame, $OA$ and $OB$ meet (3 links, 2 joints), the crank pivot $C$ (1), pin $A$ (2), pin $B$ (2), corner $P$ where the crank joins the rhombus (2) and corner $Q$ (1): $2+1+2+2+2+1=10$.
>
> > [!success] Answer
> > $M=1$ for (a), (b), (f), (g); $M=2$ for (c), (e), (h) as counted; $M=0$ for (d) although the linkage moves; (e) has one idle freedom, so the **useful** mobility is 1.

### 4.4 Paradoxes: when the count is wrong

Gruebler's equation assumes the constraints are independent. When a special geometry makes two joints impose the same constraint, the real mobility **exceeds** the count by the number of redundant constraints.

> [!warning] Paradox 1. Coupled drive wheels
> A locomotive's driving wheels turn together because a coupling rod joins crank pins that are equal in radius and the same distance apart as the axles. Counting the frame, three wheels (cranks) and the coupling rod gives $N=5$ and $J_1=6$, hence $M=0$: a structure. The linkage turns freely because the cranks are equal and the rod length equals the axle spacing, so the parts form parallelograms; the third crank is a redundant constraint. Remove one wheel and the count is $M=1$ with the same motion. The motion is **fragile**: a small error in length or in axle spacing makes the wheels bind, so such linkages need slack in the bearings or one link made flexible.
>
> *(Norton, Ch. 2)*

> [!warning] Paradoxes 2 and 3. Spatial and rolling cases
> A **Hooke's joint** has four links and four revolute joints, so Kutzbach gives $M=6(3)-5(4)=-2$, yet it turns with one freedom because its four axes meet at a point (Section 11); Bennett's spatial four-bar also moves with a negative count. Two friction wheels on fixed shafts count $M=6-4-2=0$ if the rolling contact is a full joint, yet they turn: the fixed center distance already supplies the no-penetration constraint. Counting the contact as one higher-pair constraint ($J_2=1$) gives $M=1$.[^rolling-joint]
>
> *(Uicker, Ch. 1; Norton, Ch. 2)*

### 4.5 Idle freedoms

An **idle freedom** is a freedom that does not affect the output motion. It is counted by the equation but it is not needed to run the mechanism.

- **Roller follower:** the roller spin adds one to the count (Fig. 4e); fixing the roller to the follower gives the working mobility $M=1$.
- **Spherical-ended link:** an R-S-S-R four-bar has $M=6(3)-5(2)-3(2)=2$; the second freedom is the idle spin of the coupler about its own axis.

---

## 5. The four-bar linkage and Grashof's law

The four-bar linkage is the simplest closed chain of lower pairs with $M=1$, and every other linkage in this pack is a four-bar in some disguise. The notation of Fig. 5 is used in all five Machine Elements packs.

![[8.1-05-four-bar-notation.png|620]]
*Fig. 5. Four-bar notation (left) and the two limit positions of a crank-rocker as triangles (right). Norton, Ch. 2.*

Link 1 is the frame, link 2 the **input** pivoted at $O_2$, link 3 the **coupler** floating between pins $A$ and $B$, and link 4 the **output** pivoted at $O_4$. Link angles $\theta_2$, $\theta_3$, $\theta_4$ are measured counterclockwise from the frame line.

### 5.1 Statement of the law

> [!info] Grashof's law
> For a planar four-bar linkage, the sum of the **shortest** and **longest** link lengths cannot be greater than the sum of the other two if there is to be **continuous relative rotation** between two members:
>
> $$s+l\le p+q$$
>
> $s$ = shortest, $l$ = longest, $p$ and $q$ = the other two. Units: any length unit, the same for all. The inequality uses lengths only; it says nothing about the quality of the motion.
>
> *(Norton, Ch. 2; Francis No. 51: the statement as printed answers "Grashof's law")*

A four-bar that satisfies the law (with $s+l<p+q$) is a **Grashof mechanism**: one of its links can make a full rotation relative to the other three *(Francis No. 48)*.

### 5.2 Why the inequality holds

Suppose link 2 (length $a=L_2$) is to rotate fully. Crank and coupler become collinear twice per turn, and each time the pins $O_2$, $B$, $O_4$ form a **triangle** (Fig. 5, right). With $c=L_3$, $b=L_4$, $g=L_1$:

- extended ($B$ at distance $a+c$ from $O_2$): sides $a+c$, $b$, $g$, so $a+c\le b+g$;
- folded ($B$ at distance $c-a$): sides $c-a$, $b$, $g$, so $g\le(c-a)+b$ and $b\le(c-a)+g$, that is $a+g\le b+c$ and $a+b\le c+g$.

Adding the inequalities in pairs gives $a\le b$, $a\le g$ and $a\le c$: **the rotating link is the shortest**, and it plus the longest cannot exceed the sum of the other two, $s+l\le p+q$. If an inequality fails, a limit triangle cannot form, the linkage locks, and no link turns fully. Equality collapses the triangle: all four links are collinear at that instant (change point).

### 5.3 The classes

A four-bar belongs to one of three cases, and for $s+l<p+q$ the class is fixed by **which link is the frame** *(Norton, Ch. 2)*.

| Condition | Frame is | Class (what turns fully) | Francis term |
|---|---|---|---|
| $s+l<p+q$ | **adjacent** to the shortest (two choices) | **crank-rocker**: the shortest link is the crank | Grashof mechanism |
| $s+l<p+q$ | the **shortest** link | **double-crank** (drag-link): both links at the frame rotate fully | drag-link mechanism *(No. 49)* |
| $s+l<p+q$ | **opposite** the shortest (shortest is the coupler) | **double-rocker** (Grashof): both frame links oscillate, the coupler rotates fully | Grashof mechanism |
| $s+l>p+q$ | any | **triple-rocker** (non-Grashof): no link rotates fully, all three moving links rock | non-Grashof |
| $s+l=p+q$ | any | **change-point**: Grashof behavior with the collinear position as a branch point | special case |

In the crank-rocker the shortest link is the crank turning fully, the coupler floats and the other frame-pivoted link rocks. The four inversions of one Grashof chain are therefore: two crank-rockers (frame on either side of $s$), one double-crank and one double-rocker, as Fig. 6 shows for $s=40$, $q=80$, $p=70$, $l=100$.

![[8.1-06-grashof-inversions.png|640]]
*Fig. 6. The four inversions of one Grashof chain ($s+l=140<p+q=150$). Norton, Ch. 2.*

> [!tip] Quick fact
> - **Crank-rocker:** $s$ turns, frame adjacent to $s$. **Drag link:** frame is $s$ (both side cranks turn fully, *Francis No. 49*). **Double rocker:** frame opposite $s$.
> - **Quick-return** mechanism: an oscillating link or slider that moves forward slowly and returns quickly at constant input speed *(Francis No. 50)*.

#### Change-point mechanisms

If $s+l=p+q$ the four links can lie **collinear** and the output direction is then undetermined. Common cases are the **parallelogram** (equal opposite links, equal crank speeds) and the **deltoid**. A flywheel or a second linkage 90 degrees out of phase carries it through, as the coupling rod of a locomotive does *(Norton, Ch. 2)*.

> [!note] Philippine wording
> The board's "**Grashof mechanism**" is Norton's Class I ($s+l<p+q$); "drag-link" is the double crank. The textbooks name the same linkages by what the frame-pivoted links do.[^grashof-names]

> [!example] Worked Example 4. Grashof classification and inversion (board-style problems built on Grashof's law)
> Classify each four-bar and name the mechanism for the frame stated. Lengths in cm, in the order $L_1$ (frame), $L_2$, $L_3$, $L_4$.
>
> Sets $(L_1,L_2,L_3,L_4)$ in cm: (a) 55, 20, 60, 50; (b) 40, 80, 100, 70; (c) 100, 70, 40, 80; (d) 60, 40, 70, 50; (e) 30, 50, 45, 40.
>
> **Basis:** find $s$ and $l$ from the four lengths, then compare $s+l$ with $p+q$ and locate $s$ relative to the frame.
>
> **(a)** $s=20$ (link 2, adjacent to the frame), $l=60$: $s+l=80<p+q=105$. **Crank-rocker**; link 2 is the crank.
>
> **(b)** $s=40=L_1$ is the frame: $s+l=140<150$. **Double-crank** (drag-link).
>
> **(c)** $s=40=L_3$ is the coupler, opposite the frame: $140<150$. **Double-rocker** (Grashof).
>
> **(d)** $s=40$ (link 2), $l=70$: $110$ against $p+q=60+50=110$. **Change-point**.
>
> **(e)** $s=30$ (frame), $l=50$: $80<p+q=85$. **Double-crank**.
>
> > [!success] Answer
> > (a) crank-rocker; (b) double-crank; (c) double-rocker; (d) change-point; (e) double-crank.

### 5.4 Instant centers: the term and its Francis item

> [!info] Instant center (centro)
> The **instant center** (instantaneous center of velocity, centro, virtual center) of two bodies in relative plane motion is a point common to both at which their velocities are **equal**; relative to one body, the other turns about that point at that instant. A mechanism of $N$ links has $N(N-1)/2$ instant centers, so a four-bar has 6 and a six-bar 15. For a four-bar the instant center of the coupler relative to the frame lies at the **intersection of the lines of the two links hinged to the frame**.
>
> *(Uicker, Ch. 1; developed in [[Position, Velocity and Acceleration Analysis]])*

The Francis item *(No. 52)* asks which statement is **not** true of an instant center, and the false one is that it is "a point in one body about which another body does **not** rotate".[^ic-francis]

---

## 6. The slider-crank chain and its inversions

The **slider-crank chain** has four links joined by three turning pairs and one sliding pair: link 1 the frame, link 2 the **crank**, link 3 the **connecting rod** and link 4 the **slider** (crosshead or piston). It is the mechanism of the reciprocating engine and compressor and, by inversion, of most quick-return drives *(Norton, Ch. 2; Khurmi TOM)*.

In the **in-line** slider-crank the line of slider travel passes through the crank pivot, and the stroke is exactly twice the crank length: $s=2r$ (a 4 in stroke means a 2 in crank). With an **offset** $e$ between that line and the crank pivot, the stroke is larger than $2r$ and the two strokes take unequal times (Section 6.3).

> [!tip] Quick fact
> - Slider-crank chain: **three turning pairs and one sliding pair**. In-line stroke $=2r$. Equivalent four-bar: a slider is a rocker of infinite length.
> - Every inversion of the slider-crank has the same four links; only the **fixed link** changes.
> - The same chain with the sliding pair replaced by a long rocker is a crank-rocker: see Section 5.

### 6.1 The four inversions

![[8.1-07-slider-crank-inversions.png|640]]
*Fig. 7. Inversions of the slider-crank chain by fixed link: frame, crank, connecting rod, slider. Khurmi TOM, simple mechanisms; Norton, Ch. 2.*

| Fixed link | Mechanism | Where it is used |
|---|---|---|
| Link 1, the frame | original slider-crank | reciprocating engine, compressor |
| Link 2, the crank | **Whitworth quick return**; **rotary engine** | slotting machine (slotter); Gnome-type rotary engine |
| Link 3, the connecting rod | **crank and slotted lever** quick return; **oscillating cylinder** engine | shaping machine (shaper); small oscillating steam engines |
| Link 4, the slider | pendulum pump, **hand pump** | hand-operated pumps |

> [!note] Numbering of the inversions
> The books number the inversions in different orders. Khurmi calls "first" the frame fixed, "second" the crank, "third" the connecting rod and "fourth" the slider; other texts permute the numbers. State a mechanism by **which link is fixed**, never by the ordinal.[^inversion-numbering]

> [!tip] Quick fact
> - The **Whitworth** quick return is the **most widely used in slotters**; the **crank and slotted lever** is the shaper's mechanism. Both are inversions of the single slider-crank chain.
> - **Coriolis** acceleration appears in these two mechanisms because the slider moves along a rotating link ([[Position, Velocity and Acceleration Analysis]]).
> - **Quick return** is used in a shaper and in a slotter, to save time on the **return** stroke.

### 6.2 Quick-return mechanisms

A **quick-return** mechanism drives a tool or ram so that the working (cutting) stroke takes longer than the return stroke while the input turns at constant speed *(Francis No. 50)*. The **time ratio**

$$Q=\frac{\text{time of cutting (forward) stroke}}{\text{time of return stroke}}=\frac{\text{crank angle during cutting}}{\text{crank angle during return}}$$

is always greater than one. If the crank angle during the return is $\alpha$, then $Q=(360^\circ-\alpha)/\alpha$ and $\alpha=360^\circ/(Q+1)$.

![[8.1-08-quick-return.png|640]]
*Fig. 8. Crank and slotted lever (left) and Whitworth (right): the angle $\alpha$ swept by the crank during the return stroke follows from one right triangle. Khurmi TOM; Norton, Ch. 2.*

**Crank and slotted lever.** The crank pivot $C$ is at distance $d$ from the lever pivot $O$, and the crank radius $r<d$, so the lever **oscillates**. The lever reaches a limit when it is **tangent** to the crank circle: the triangle $O$-pin-$C$ has a right angle at the pin. The crank angle between the two limit positions on the side facing $O$ is

$$\alpha=2\arccos\frac{r}{d}\qquad\Longleftrightarrow\qquad\cos\frac{\alpha}{2}=\frac{r}{d}$$

and it is the **return** stroke, because with the pin near $O$ the lever turns faster. The lever swings through $2\arcsin(r/d)$, and a ram pin at radius $R$ from $O$ moves a stroke of about $2R\sin\beta$ with $\sin\beta=r/d$, so **the ram stroke is proportional to the crank radius**: a larger crank pin radius lengthens the stroke *(Khurmi TOM)*.

**Whitworth.** The fixed link $d=O_1O_2$ is **shorter** than the crank radius $r$, so both the driving crank and the slotted link rotate fully (this is the drag-link case of Section 5). The slotted link is horizontal at the two limits of the ram, and

$$\cos\frac{\alpha}{2}=\frac{d}{r}$$

with $\alpha$ the crank angle on the side of the slotted-link pivot, again the return stroke. For $d\to0$, $\alpha=180^\circ$ and $Q=1$; as $d\to r$, $\alpha\to0$ and $Q\to\infty$.

> [!tip] Quick fact
> - **Slotted lever:** $\cos(\alpha/2)=r/d$. **Whitworth:** $\cos(\alpha/2)=d/r$. Both: $Q=(360^\circ-\alpha)/\alpha$.
> - **Board convention:** the usual ratio of forward to return stroke time in a shaper's quick-return is **3:2** ($Q=1.5$, $\alpha=144^\circ$, $r/d=0.309$). The geometry allows any ratio; 3:2 is the textbook value.[^q-ratio]
> - Ram stroke in a shaper is proportional to the **crank (pin) length**; the automatic table feed, driven through a ratchet by an adjustable crank pin, is increased by moving the pin **away from the center** of the crank disc.

> [!example] Worked Example 5. Crank and slotted lever: time ratio, cutting time and stroke (board-style problem built on Section 6.2)
> A shaper has $d=150$ mm, crank radius $r=60$ mm, lever length to the ram pin $R=400$ mm and a crank speed of 30 rpm. Find (a) the crank angle for the return stroke, (b) the time ratio, (c) the cutting and return times per stroke, (d) the ram stroke. (e) What $r/d$ gives a 3:2 ratio?
>
> **Basis:** tangent limits; the ram link is long enough that the stroke equals the chord $2R\sin\beta$.
>
> **(a)** $\alpha=2\arccos(r/d)=2\arccos(60/150)=2(66.42^\circ)=132.84^\circ$
>
> **(b)** $Q=(360-132.84)/132.84=227.16/132.84=1.710$
>
> **(c)** One cycle takes $60/30=2.00$ s.
>
> Cutting: $\dfrac{227.16}{360}(2.00)=1.262$ s. Return: $\dfrac{132.84}{360}(2.00)=0.738$ s.
>
> **(d)** $\sin\beta=r/d=0.40$, so stroke $=2R\sin\beta=2(400)(0.40)=320$ mm.
>
> **(e)** $Q=3/2$ gives $\alpha=144^\circ$ and $r/d=\cos72^\circ=0.3090$.
>
> > [!success] Answer
> > $\alpha=132.84^\circ$; $Q=1.71$; cutting 1.262 s, return 0.738 s; stroke 320 mm; $r/d=0.309$ for 3:2. A simulation of the lever angle over a full revolution gives the same two arcs.

### 6.3 Offset slider-crank

If the slider line is offset by $e$ from the crank pivot, the extreme slider positions are the collinear positions of crank and rod, at distances $l+r$ and $l-r$ from the pivot along the rod's line. Those two lines are not 180 degrees apart; they make angles $\gamma_1=\arcsin\frac{e}{l+r}$ and $\gamma_2=\arcsin\frac{e}{l-r}$ with the slider line. The crank turns through $180^\circ\pm\delta$ between limits with $\delta=\gamma_2-\gamma_1$:

$$Q=\frac{180^\circ+\delta}{180^\circ-\delta}\qquad\text{stroke}=\sqrt{(l+r)^2-e^2}-\sqrt{(l-r)^2-e^2}$$

---

## 7. The double-slider chain and its inversions

The **double-slider chain** has two sliding pairs and two turning pairs. Three inversions are in use, distinguished by which link carries what *(Khurmi TOM; Norton, Ch. 2)*.

![[8.1-09-double-slider-inversions.png|640]]
*Fig. 9. Elliptical trammel, Scotch yoke and Oldham coupling. Khurmi TOM; Uicker, Ch. 1.*

| Inversion | Fixed link carries | Output |
|---|---|---|
| **Elliptical trammel** | both sliding pairs (crossed slots) | a point on the link traces an ellipse; the mid-point traces a circle |
| **Scotch yoke** | one turning pair and one sliding pair | the yoke reciprocates in **simple harmonic motion** |
| **Oldham coupling** | both turning pairs (two shafts) | an intermediate disc joins two parallel, offset shafts at **equal angular speed** |

**Elliptical trammel.** A link of length $L$ with its ends in two perpendicular slots: a point at distance $m$ and $n=L-m$ from the ends has $x=n\cos\theta$, $y=m\sin\theta$, an ellipse of semi-axes $n$ and $m$ (a circle at the mid-point). $M=1$.

**Scotch yoke.** A crank pin sliding in a yoke slot gives simple harmonic motion: $x=r\cos\theta$, $v=-r\omega\sin\theta$, $a=-r\omega^2\cos\theta$; peaks $r\omega$ and $r\omega^2$. There is no connecting-rod angularity.

**Oldham coupling.** Two parallel shafts offset by $e$ carry flanges with a diametral slot each. An intermediate disc has a tongue on each face, the tongues at right angles, one in each slot. The tongue lines pass through the two shaft axes and are perpendicular, so by Thales' theorem the disc centre $C$ lies on the circle of diameter $e$ through both axes. Both shafts turn at the **same** angular speed, and the disc centre moves round its circle at **twice** that speed; its peak speed, which is also the peak sliding speed in a slot, is

$$v_{\max}=\frac{e}{2}(2\omega)=\omega e$$

> [!example] Worked Example 6. Scotch yoke and Oldham coupling at 300 rpm (board-style problem built on Section 7)
> (a) A Scotch yoke has crank radius $r=50$ mm at 300 rpm. Find the peak yoke velocity and acceleration. (b) An Oldham coupling joins shafts offset by $e=40$ mm at 300 rpm. Find the peak sliding speed of the disc centre.
>
> **Basis:** $\omega=2\pi(300)/60=31.416$ rad/s.
>
> **(a)** $v_{\max}=r\omega=0.050(31.416)=1.571$ m/s
>
> $a_{\max}=r\omega^2=0.050(31.416)^2=49.35$ m/s$^2$
>
> **(b)** $v_{\max}=\omega e=31.416(0.040)=1.257$ m/s
>
> > [!success] Answer
> > Scotch yoke: 1.571 m/s and 49.35 m/s$^2$. Oldham: 1.257 m/s. The Oldham coupling transmits torque and **tolerates parallel misalignment** but not angular misalignment; its component strength is in [[Keys and Couplings]].

---

## 8. Straight-line mechanisms

For two centuries engineers had no way to cut a true plane or guide a piston rod in a straight line except by a **sliding pair**, whose wear is a problem. A **straight-line mechanism** guides a point on a straight line using only turning pairs, either **exactly** or **approximately** *(Norton, Ch. 2; Khurmi TOM)*.

| Type | Mechanism | Remarks |
|---|---|---|
| Exact | **Peaucellier-Lipkin** | 8 links; revolute joints only |
| Exact | **Hart's inversor** | a crossed parallelogram; fewer links than Peaucellier |
| Exact | **Scott Russell** | 4 links; one slider; the free end is exact |
| Approximate | **Watt** | rocker-rocker four-bar, coupler mid-point, figure-eight |
| Approximate | **Chebyshev** | double-rocker with ratio $4:5:2:5$ |
| Approximate | **Roberts** | isosceles-triangle coupler |
| Approximate | **Hoeken** | crank-rocker; straight run for about half the crank turn |

### 8.1 Peaucellier-Lipkin cell: an inversor

The Peaucellier cell is built from a **rhombus** $PAQB$ of four equal links of length $b$, and two equal links $OA=OB=a$ with $a>b$ pivoted at the fixed point $O$. The points $O$, $P$, $Q$ always lie on one line, and by the geometry of the rhombus

$$OP\cdot OQ=a^2-b^2=\text{constant}$$

so $P$ and $Q$ are **inverse points** about $O$. A crank $CP$ with $CO=CP$ pivoted at a fixed point $C$ makes $P$ move on a circle through $O$; the inverse of a circle through the center of inversion is a **straight line**, so $Q$ moves on a straight line perpendicular to $OC$ at distance $(a^2-b^2)/(2\,CO)$ from $O$.

![[8.1-10-exact-straight-line.png|640]]
*Fig. 10. Peaucellier-Lipkin cell (left) and Scott Russell mechanism (right). Khurmi TOM; Norton, Ch. 2.*

The cell has $N=8$ links and $J=10$ joints, $M=1$ (Worked Example 3g).

### 8.2 Scott Russell mechanism

A link $AB$ has a slider at $A$ moving on a straight line through the fixed point $O$; the mid-point $C$ of $AB$ is joined to $O$ by a link $OC$ equal to $AC=CB$. Since $C$ is the center of a circle through $A$, $B$ and $O$, the angle $AOB$ is a right angle (the angle in a semicircle), so **$B$ moves on the line through $O$ perpendicular to the path of $A$**. This is exact. The mechanism has sliding and turning pairs, and the **elliptical trammel** (Section 7) is the same chain with the second slider added.

### 8.3 Watt, Chebyshev and Hoeken: approximate lines

A four-bar coupler curve is of sixth degree, so it can have a segment that is nearly straight, and the three classical choices of dimension are shown in Fig. 11.

![[8.1-11-approximate-straight-line.png|660]]
*Fig. 11. Coupler curves of the Chebyshev, Watt and Hoeken four-bars; the working segment is the nearly straight portion. Norton, Ch. 2 and 3.*

- **Watt:** equal rockers, short coupler, longer frame; the coupler mid-point traces a **figure-eight** with a nearly straight central part. With rockers 1, coupler 0.5 and frame 1.6, $s+l=2.1>p+q=2$ (a triple-rocker), and over half a rocker length the path departs from its best-fit line by about 3 percent of the travel.
- **Chebyshev:** frame 4, rockers 5 and 5, coupler 2, tracer at the coupler mid-point; $s+l=7<p+q=9$, a Grashof double-rocker. Over a run of 1.0 centered on the peak ($\sqrt{24}=4.899$) the path drops 0.028, about 2.8 percent of the run.
- **Hoeken:** frame 2, crank 1, coupler and rocker 2.5, tracer on the coupler extended to 5 from the crank pin. It is a Grashof crank-rocker; for about 58 percent of the crank turn the tracer stays within 0.01 crank lengths of the line, over about 4.4 crank lengths, while the crank turns continuously.

---

## 9. Toggle and steering mechanisms

### 9.1 Toggle mechanism

A **toggle** is a linkage used near its **dead-center** position, where two links become collinear and a small input force produces a very large output force, at the cost of a very small output travel. The standard form is two equal links pinned at a **knee**, with the load $F$ applied at the knee perpendicular to the line of the ends (Fig. 12).

![[8.1-12-toggle.png|620]]
*Fig. 12. Toggle with knee load $F$; the mechanical advantage grows without limit as $\alpha\to0$. Norton, Ch. 2.*

Each link carries a compressive force $T$ along its axis, at angle $\alpha$ to the line of the output. The knee gives $F=2T\sin\alpha$, the output is $P=T\cos\alpha$, and so

$$P=\frac{F}{2\tan\alpha}\qquad\text{mechanical advantage}\quad \frac{P}{F}=\frac{1}{2\tan\alpha}$$

which is infinite at $\alpha=0$; the limit in practice is link elasticity and pin friction (rock crushers, toggle clamps, presses). The transmission angle is the subject of [[Position, Velocity and Acceleration Analysis]].

### 9.2 Steering mechanisms

When a vehicle turns at low speed, no wheel may slip sideways. This requires the **axes of all four wheels to meet at one point**, the instantaneous center, which lies on the extension of the rear axle (Fig. 13, left). The front wheel on the inside of the turn must therefore steer through a larger angle than the outer one.

![[8.1-13-steering.png|660]]
*Fig. 13. The condition for correct steering (left) and the error of the Ackermann trapezoid compared with it (right). Khurmi TOM, steering gears.*

> [!info] Fundamental condition for correct steering
> $$\cot\delta_o-\cot\delta_i=\frac{b}{\ell}$$
>
> $\delta_i$, $\delta_o$ = steering angles of the inner and outer front wheels from straight ahead; $b$ = distance between the two front-wheel pivots (the track measured between the steering pivots); $\ell$ = wheelbase. Units: angles in degrees, $b$ and $\ell$ in the same length unit. The radius of the path of the center of the rear axle is $R=\ell/\tan\delta_i+b/2$ (for pivots at the wheel centers).
>
> *(Khurmi TOM, steering gears)*

Two mechanisms realize it:

- **Davis steering gear:** a cross-link moved by **sliding pairs** between the steering arms; it satisfies the condition **exactly at every angle** and so is theoretically correct, but sliding joints wear and make the gear heavy and less used.
- **Ackermann steering gear:** a four-bar trapezoid of the front axle, the track arms and the tie rod, with **only turning pairs**; it satisfies the condition exactly **straight ahead** and approximately elsewhere. The arms are set so that, extended, they meet at the **center of the rear axle**, which makes the arm angle (from the longitudinal line) $\arctan\bigl(\tfrac{b/2}{\ell}\bigr)$; the right panel of Fig. 13 shows the error that remains.

> [!example] Worked Example 7. Steering angles and turning radius (board-style problem built on Section 9.2)
> A car has wheelbase $\ell=2.8$ m and pivot spacing $b=1.4$ m. When the inner wheel is steered $25^\circ$, find the outer wheel angle and the radius of the path of the rear-axle center.
>
> **Basis:** $\cot\delta_o-\cot\delta_i=b/\ell=0.5$.
>
> **(a)** $\cot\delta_o=\cot25^\circ+0.5=2.1445+0.5=2.6445$, so $\delta_o=\arctan(1/2.6445)=20.71^\circ$.
>
> $R=\dfrac{\ell}{\tan\delta_i}+\dfrac b2=\dfrac{2.8}{0.46631}+0.7=6.005+0.7=6.705$ m
>
> > [!success] Answer
> > $\delta_o=20.71^\circ$, $R=6.705$ m.

---

## 10. Intermittent motion: Geneva wheel, ratchet and indexing

An **intermittent-motion** mechanism turns its output through a fixed angle, then holds it still (**dwell**) while the input continues. Three are standard: the Geneva wheel, the ratchet and pawl, and the indexing head built on a worm and index plate *(Norton, Ch. 2; Khurmi TOM)*.

### 10.1 Geneva wheel (Maltese cross)

A continuously rotating **driving crank** carries a pin that enters a radial slot of the **Geneva wheel**, turns it through $360^\circ/n$ for each crank revolution ($n$ = number of slots), then leaves; a circular **locking arc** on the crank disc holds the wheel still until the next entry. The pin enters the slot **tangentially**, which makes the entry free of shock in velocity.

![[8.1-14-geneva.png|640]]
*Fig. 14. Four-slot external Geneva wheel (left) and the angular-speed ratio of the wheel for $n=4,6,8$ (right). Norton, Ch. 2; Khurmi TOM.*

With center distance $C$ and $\lambda=\sin(\pi/n)$ (the slots must meet the crank circle at a right angle):

> [!info] Geneva wheel relations
> $$a=C\sin\frac{\pi}{n}\qquad b=C\cos\frac{\pi}{n}\qquad \text{crank turn during indexing}=180^\circ-\frac{360^\circ}{n}$$
>
> $$\frac{\text{time of indexing}}{\text{time of one cycle}}=\frac{n-2}{2n}\qquad\qquad \frac{\omega_2}{\omega_1}=\frac{\lambda(\cos\varphi-\lambda)}{1-2\lambda\cos\varphi+\lambda^2}\qquad \left(\frac{\omega_2}{\omega_1}\right)_{\max}=\frac{\lambda}{1-\lambda}$$
>
> $a$ = crank (pin) radius; $b$ = distance from the wheel center to the bottom of a slot; $n\ge3$ = number of slots; $\varphi$ = crank angle from the line of centers (zero at mid-index). Units: lengths in mm, angles in degrees, speeds in rad/s.
>
> *(Norton, Ch. 2; checked numerically)*

The wheel starts and stops with zero speed and peaks at $\lambda/(1-\lambda)$ at mid-index: 6.46 for $n=3$, 2.41 for $n=4$, 1.00 for $n=6$, 0.62 for $n=8$ times the crank speed.

> [!example] Worked Example 8. Geneva wheel (board-style problem built on Section 10.1)
> A six-slot external Geneva wheel has $C=100$ mm and is driven at 60 rpm. Find the crank radius, the slot-bottom distance, the indexing and dwell times, and the largest angular speed of the wheel. Repeat the speed for $n=4$.
>
> **Basis:** $\lambda=\sin(\pi/6)=0.5$; $\omega_1=2\pi(60)/60=6.283$ rad/s; cycle time 1.000 s.
>
> $a=100(0.5)=50$ mm; $b=100\cos30^\circ=86.60$ mm
>
> Crank turn during indexing: $180-360/6=120^\circ$. Indexing time $=\dfrac{n-2}{2n}(1.000)=\dfrac{4}{12}=0.3333$ s; dwell $0.6667$ s. The wheel moves $60^\circ$ per cycle.
>
> $\omega_{2,\max}=\omega_1\dfrac{\lambda}{1-\lambda}=6.283\dfrac{0.5}{0.5}=6.283$ rad/s (60 rpm)
>
> For $n=4$: $\lambda=0.7071$, $\lambda/(1-\lambda)=2.414$, so $\omega_{2,\max}=15.17$ rad/s.
>
> > [!success] Answer
> > $a=50$ mm, $b=86.60$ mm; index 0.333 s, dwell 0.667 s; $\omega_{2,\max}=6.283$ rad/s. For four slots the peak is 2.414 times the crank speed, 15.17 rad/s.

### 10.2 Ratchet and pawl

A **ratchet** is a toothed wheel with a **pawl** (a pivoted catch) that lets it turn one way and locks the other. The teeth have a **radial or inclined face** that the pawl bears against and a **ramp** that lifts the pawl as the wheel turns freely. Types: external and internal wheels, single and double pawls, and reversible pawls. The ratchet advances in steps of one tooth pitch; the drive pawl is moved by a lever or a crank.

![[8.1-15-ratchet.png|640]]
*Fig. 15. Ratchet and pawl (left) and the holding condition for a radial-face tooth (right). Uicker, Ch. 1; statics of a two-force member with friction.*

The pawl is a two-force member, so its force lies along the line from tip to pivot and must stay within the friction cone ($\rho=\arctan\mu$) about the tooth-face normal ([[Dry Friction and Applications]]). With the pivot level with the tip or slightly inside it the tip is drawn into the root; displaced outward beyond the cone the pawl ejects.

> [!tip] Quick fact
> The **ratchet screw** of a micrometer slips at a set torque and so keeps the **measuring pressure constant**.

### 10.3 Indexing with a dividing head

A **dividing head** turns a workpiece through a fraction of a turn so that equally spaced flats, slots or gear teeth can be cut. Its worm-and-worm-wheel gives a **40:1** ratio: 40 turns of the index crank turn the spindle once.

> [!info] Simple indexing
> $$T=\frac{40}{N}$$
>
> $T$ = turns of the index crank to cut $N$ divisions on the workpiece. $T$ is expressed as whole turns plus a fraction: the fraction is set on a hole circle of the index plate, by counting holes. Units: turns. In **compound indexing**, two movements of the crank in different hole circles are combined; in **differential indexing** the index plate is geared to the spindle.
>
> *(shop practice; Machine Shop Theory)*

> [!example] Worked Example 9. Indexing for a nine-flat polygon (board-style problem built on Section 10.3)
> A polygon with 9 flats is milled on a dividing head with a 40:1 ratio. Find the crank motion, given hole circles of 27, 36 and 47 holes.
>
> **Basis:** $T=40/N=40/9=4\tfrac49$ turns.
>
> $\tfrac49=\dfrac{12}{27}$, so use the 27-hole circle.
>
> > [!success] Answer
> > 4 full turns and 12 holes on the 27-hole circle (the 36-hole circle would give 16 holes, also valid; the 47-hole circle does not divide).

---

## 11. Universal joints and constant-velocity joints

### 11.1 Hooke's joint

A **Hooke's (Cardan, universal) joint** connects two **intersecting** shafts whose axes make an angle $\beta$ with each other. Each shaft ends in a **yoke** (fork), and a **cross** (spider) with two perpendicular arms joins them, one arm in each yoke's bearings. It is a **spatial** mechanism with four revolute joints (Paradox 2, Section 4.4).

![[8.1-16-hooke-joint.png|680]]
*Fig. 16. Hooke's joint, its driven-shaft speed ratio and its angular error for $\beta=10^\circ$, $20^\circ$ and $30^\circ$. Khurmi TOM, Hooke's joint; Uicker, Ch. 1.*

Take the driving angle $\theta_1$ to be zero when the **driving yoke lies in the plane of the two shafts**. The two arms of the cross stay perpendicular, which gives the relation between the driving and driven angles $\theta_1$ and $\theta_2$ of the shafts, and differentiating,

> [!info] Hooke's joint relations
> $$\tan\theta_1=\cos\beta\,\tan\theta_2\qquad\frac{\omega_2}{\omega_1}=\frac{\cos\beta}{1-\cos^2\theta_1\sin^2\beta}$$
>
> $$\left(\frac{\omega_2}{\omega_1}\right)_{\max}=\frac{1}{\cos\beta}\ (\theta_1=0^\circ,180^\circ)\qquad\left(\frac{\omega_2}{\omega_1}\right)_{\min}=\cos\beta\ (\theta_1=90^\circ,270^\circ)$$
>
> $$\frac{\omega_{2,\max}-\omega_{2,\min}}{\omega_1}=\sin\beta\tan\beta\qquad\tan\Delta\theta_{\max}=\frac{1-\cos\beta}{2\sqrt{\cos\beta}}$$
>
> $$\frac{\alpha_2}{\omega_1^2}=-\frac{\cos\beta\sin^2\beta\sin2\theta_1}{\left(1-\cos^2\theta_1\sin^2\beta\right)^2}$$
>
> $\beta$ = angle between the shafts (zero when they are collinear); $\omega_1$ = constant driving speed; $\Delta\theta=\theta_2-\theta_1$ = angular error. The driven shaft speeds up and slows down **twice per revolution**; the **mean speed is $\omega_1$**. By conservation of power the driven torque varies inversely with speed.
>
> *(Khurmi TOM; Uicker, Ch. 1; relations checked numerically)*

The driven shaft therefore speeds up to $\omega_1/\cos\beta$ and slows to $\omega_1\cos\beta$. The variation grows rapidly with $\beta$: about 3 percent at $10^\circ$, 12.4 percent at $20^\circ$ and 28.9 percent at $30^\circ$ of $\omega_1$. Since $T_1\omega_1=T_2\omega_2$ (no friction), the torque on the driven shaft swings between $T_1\cos\beta$ and $T_1/\cos\beta$, and the fluctuating angular acceleration $\alpha_2$ loads the driven masses with inertia torques proportional to $\omega_1^2$ ([[Force Analysis, Balancing and Flywheels]]).

> [!example] Worked Example 10. Hooke's joint speed variation (board-style problem built on Section 11.1)
> A Hooke's joint with $\beta=15^\circ$ runs with the driving shaft at 1000 rpm. Find (a) the maximum and minimum driven speeds and their difference, (b) the driven speed when $\theta_1=30^\circ$, (c) the largest angular error, (d) the largest shaft angle for which the speed fluctuation $\sin\beta\tan\beta$ does not exceed 5 percent.
>
> **Basis:** $\cos15^\circ=0.96593$, $\sin15^\circ=0.25882$.
>
> **(a)** $n_{2,\max}=1000/0.96593=1035.3$ rpm; $n_{2,\min}=1000(0.96593)=965.9$ rpm.
>
> Difference $=1035.3-965.9=69.4$ rpm $=\sin\beta\tan\beta\,(1000)=0.06935(1000)$.
>
> **(b)** $\dfrac{\omega_2}{\omega_1}=\dfrac{0.96593}{1-\cos^230^\circ\sin^215^\circ}=\dfrac{0.96593}{1-0.75(0.06699)}=\dfrac{0.96593}{0.94975}=1.0170$, so $n_2=1017.0$ rpm.
>
> **(c)** $\Delta\theta_{\max}=0.993^\circ$; **(d)** $\beta=12.76^\circ$.
>
> > [!success] Answer
> > (a) 1035.3 rpm, 965.9 rpm, 69.4 rpm (6.9 percent); (b) 1017.0 rpm; (c) $0.993^\circ$; (d) $12.76^\circ$.

### 11.2 Double Hooke's joint

Two Hooke's joints in series with an **intermediate shaft** cancel the speed variation if two conditions hold: the intermediate shaft makes **equal angles** with the input and output shafts ($\beta_1=\beta_2$), and the **two yokes on the intermediate shaft lie in the same plane**. The first joint's fluctuation is then exactly offset by the second, and the output turns at the input speed **at every instant**. The Z arrangement (input and output shafts parallel, Fig. 17) and the W arrangement (both shafts inclined to the same side of the intermediate shaft) both qualify. A numerical check over a full turn at $\beta=25^\circ$ gives an output angle equal to the input angle to rounding error. If the yokes are placed 90 degrees apart, the variations add instead of cancel.

![[8.1-17-double-hooke-cv.png|640]]
*Fig. 17. Double Hooke's joint in the Z arrangement (left) and the principle of a constant-velocity joint (right). Khurmi TOM; Uicker, Ch. 1.*

### 11.3 Constant-velocity (CV) joints

A **constant-velocity (homokinetic) joint** transmits equal angular speed at a shaft angle. All of them work on one geometric principle: the points that transmit the drive between the two shafts (balls, rollers or pins) lie in the **plane that bisects the angle between the shafts**, so each is the same distance from both axes and the two shafts see the same instantaneous speed (Fig. 17, right).

Rzeppa (balls in curved tracks of a cage, fixed joint at the wheel end), tripod (plunging joint at the gearbox end) and double Cardan (two close-coupled Hooke's joints with a centering device) all rest on this principle.

---

## 12. Self-checks

> [!question]- 2. The sum of the shortest and longest link of a four-bar is 130 mm; the other two are 60 and 70 mm. The frame is the shortest link. Which mechanism, and which links rotate fully?
> > [!success]- Answer
> > $s+l=130=p+q=130$: a **change-point** mechanism. The frame is the shortest link, so both frame-pivoted links rotate fully (a double-crank or drag-link), but at the collinear position the motion is not determined without a flywheel or another linkage. For $s+l<p+q$ it would be an ordinary drag-link.

> [!question]- 3. A shaper's ram stroke is lengthened by 20 percent without changing the lever. What must be changed, and how does the time ratio respond?
> > [!success]- Answer
> > The stroke is $2R\sin\beta$ with $\sin\beta=r/d$, so it is proportional to the crank radius $r$ at fixed $d$ and $R$: increase $r$ by 20 percent. The angle $\alpha=2\arccos(r/d)$ then **decreases**, so the time ratio $Q=(360-\alpha)/\alpha$ **increases**. With $r/d$ going from 0.309 to 0.371, $\alpha$ falls from $144.0^\circ$ to $136.5^\circ$ and $Q$ rises from 1.50 to 1.64.

> [!question]- 5. Three cylinders A, B, C in a row have speeds 3:2:4 and AC is 40 in. Why is $D_B=25.26$ in and not $18.95$ in?
> > [!success]- Answer
> > $D\propto 1/3:1/2:1/4=4:6:3$ (times 12). The span is $r_A+2r_B+r_C=\tfrac12(4)+6+\tfrac12(3)=9.5$ units $=40$ in, so a unit is 4.2105 in and $D_B=6(4.2105)=25.26$ in. The value 18.95 results from taking only the end cylinders $(D_A+D_C)/2$ with $B$ ignored.


---

## Board-Exam Solving Guide (Under 3 Minutes)

The bank for this topic is mostly **terms and definitions** (about two cards in three), with a recurring set of **numeric types**: mobility counts, links for a given mobility, rolling cylinders, Grashof class, the quick-return time ratio, Hooke's joint, Geneva and indexing, with a few particle-kinematics items that belong to dynamics ([[Dynamics of Rigid Bodies Overview]]). Units are mixed (mm, in, cm, ft, rpm, rad/s). Each pattern below gives the trigger, the steps, the traps and a sanity check.

### Pattern 0. Term recognition: match the key phrase

**Spot it:** a definition stem ("a combination of...", "a pair where...", "which of the following is...") with one noun to supply.

| Key phrase in the stem | Answer |
|---|---|
| rigid member joined to form a chain; rigid connector that can push or pull | **link** |
| flexible, inextensible, carries pull only | **band** (belt, rope, chain) |
| combination of mechanisms that transforms, transmits or uses energy, load or motion | **machine** |
| resistant bodies, load carried, **no relative motion** | **structure** |
| chain with one link fixed | **mechanism** |
| surface contact, enclosing element | **lower pair** (turning, sliding, screw) |
| point or line contact | **higher pair** (cam, gear teeth, wheel on rail) |
| minimum for a closed chain | **4 links and 4 turning pairs** |
| four-bar, one link can fully rotate; shortest + longest vs the other two | **Grashof mechanism**; **Grashof's law** |
| Grashof four-bar, shortest link fixed, both cranks turn fully | **drag-link** (double crank) |

**3-Minute Steps:** (1) Underline the noun asked for. (2) Match the key phrase. (3) For "which is a higher pair" pick the **gear or cam** option (Hart's, Thomson, McInnes mechanisms are lower-pair linkages). (4) For "instant center is not..." pick the statement that says another body **does not** rotate about it.

**Traps & conventions:** "Grashof mechanism" in the board means Class I ($s+l<p+q$) [^grashof-names]; "drag-link" names only the double crank.

**Sanity check:** a definition that mentions **no relative motion** is a structure, whatever it is called.

### Pattern 1. Mobility, and links or joints for a stated mobility

**Spot it:** "degrees of freedom", "Gruebler", "how many links", a figure with pins and sliders.

**3-Minute Steps:** (1) $N$ includes the frame. (2) $J_1$: every pin ($k$ links at a pin gives $k-1$) and slider. (3) $J_2$: cam, gear mesh, pin in slot. (4) $M=3(N-1)-2J_1-J_2$. For a stated $M$ solve for the unknown: $N=(M+2J+3)/3$; for $M=1$, $N=\tfrac23(J+2)$.

**Traps & conventions:** forgetting the frame; a three-link pin counted once; a gear mesh counted as $J_1$; trusting $M=0$ for a linkage that moves (equal parallel cranks); texts print $L$, $j$, $h$ for $N$, $J_1$, $J_2$.

**Sanity check:** four-bar and slider-crank 1, five-bar 2, truss 0; 8 links with 10 joints gives 1; 14 joints with $M=2$ gives 11 links.

### Pattern 2. Rolling cylinders and chains

**Spot it:** "pure rolling contact", "speed ratio", "center distance", cylinders A:B:C:D.

**3-Minute Steps:** (1) Diameters are inversely proportional to speeds: write $1/\text{speed}$. (2) Scale to whole numbers. (3) Same direction $C=(D_2-D_1)/2$; opposite $C=(D_1+D_2)/2$. (4) In a row add every intermediate diameter, $C_{AC}=r_A+2r_B+r_C$. (5) Solve the unit.

**Traps:** speed ratio used as diameter ratio; the middle cylinder forgotten.

**Sanity check:** the faster wheel is the smaller.

### Pattern 3. Grashof class

**Spot it:** four link lengths, "which type of mechanism".

**3-Minute Steps:** (1) Sort $s\le p\le q\le l$. (2) Compare $s+l$ with $p+q$; greater means triple-rocker. (3) Otherwise: $s$ adjacent to the frame crank-rocker, $s$ the frame drag-link, $s$ opposite double-rocker; equality is change-point.

**Traps:** the law tells whether a link rotates fully; it does not rate the motion.

**Sanity check:** the frame is always in one of the three roles.

### Pattern 4. Quick-return ratio

**Spot it:** "shaper", "slotter", "forward to return", lengths $r$, $d$ or $e$.

**3-Minute Steps:** (1) Slotted lever $\alpha=2\arccos(r/d)$; Whitworth $\alpha=2\arccos(d/r)$; offset slider-crank $Q=(180^\circ+\delta)/(180^\circ-\delta)$. (2) $Q=(360^\circ-\alpha)/\alpha$. (3) Times from the cycle time $60/N$ s. (4) Lever-ram stroke $\approx2Rr/d$.

**Traps & conventions:** the board's usual shaper ratio is 3:2 ($\alpha=144^\circ$); the cutting stroke is the longer; stroke is set by the crank radius; Whitworth on slotters, slotted lever on shapers.[^q-ratio]

**Sanity check:** $Q>1$, and $r/d\to0$ gives $Q\to1$.

### Pattern 5. Hooke's joint

**Spot it:** "universal joint", shaft angle $\beta$, speed variation.

**3-Minute Steps:** (1) $n_{\max}=n_1/\cos\beta$, $n_{\min}=n_1\cos\beta$. (2) Variation $n_1\sin\beta\tan\beta$. (3) At a given angle $\omega_2/\omega_1=\cos\beta/(1-\cos^2\theta_1\sin^2\beta)$. (4) $T_2=T_1\omega_1/\omega_2$. (5) A double joint needs equal angles and the intermediate yokes in one plane.

**Traps:** wrong $\theta_1$ reference swaps maximum and minimum; $\beta$ is not the included angle.

**Sanity check:** about 12 percent variation at $20^\circ$.

### Pattern 6. Geneva, indexing, toggle, steering

**Spot it:** "Geneva", "dividing head 40:1", "toggle", "wheelbase".

**3-Minute Steps:** Geneva: indexing fraction $(n-2)/2n$, $\omega_{2,\max}=\omega_1\lambda/(1-\lambda)$ with $\lambda=\sin(\pi/n)$. Indexing $T=40/N$ as turns plus holes. Toggle $P=F/(2\tan\alpha)$. Steering $\cot\delta_o-\cot\delta_i=b/\ell$. In-line slider-crank stroke $2r$. A toggle bar on a screw jack gives effort $Wp/(\eta\,2\pi L)$, 223.4 N for 20 kN, 8 mm pitch, 380 mm, $\eta=0.30$ ([[Power Screws]]).

**Traps:** the dwell is the remainder; efficiency multiplies the useful work.

**Sanity check:** four slots index in a quarter of the cycle.

---

## Appendix A. Formula sheet

**Mobility**

$$M=3(N-1)-2J_1-J_2\qquad M=6(N-1)-5J_1-4J_2-3J_3-2J_4-J_5\ (\text{spatial})\qquad N=\tfrac23(J+2)\ (M=1)$$

$N$ links including frame; $J_k$ joints with $k$ freedoms (spatial), $J_1$, $J_2$ (planar); instant centers $N(N-1)/2$.

**Rolling cylinders**

$$\frac{N_1}{N_2}=\frac{D_2}{D_1}\qquad C=\frac{D_1+D_2}{2}\ (\text{ext.})\qquad C=\frac{D_2-D_1}{2}\ (\text{int.})\qquad C_{AC}=r_A+2r_B+r_C$$

**Grashof**

$$s+l\le p+q\qquad Q_{\text{crank-rocker}}=\frac{180^\circ+\Delta}{180^\circ-\Delta}\qquad \cos\theta_B=\frac{g^2+d^2-b^2}{2gd}\ (d=L_2\pm L_3)$$

**Slider-crank and quick return**

$$\text{stroke}=2r\ (e=0)\qquad\text{stroke}=\sqrt{(l+r)^2-e^2}-\sqrt{(l-r)^2-e^2}$$

$$Q=\frac{360^\circ-\alpha}{\alpha}\qquad\cos\frac\alpha2=\frac rd\ (\text{slotted lever})\qquad\cos\frac\alpha2=\frac dr\ (\text{Whitworth})\qquad Q=\frac{180^\circ+\delta}{180^\circ-\delta}\ (\text{offset})$$

**Double slider**

$$x=r\cos\theta,\ v=-r\omega\sin\theta,\ a=-r\omega^2\cos\theta\ (\text{Scotch yoke})\qquad v_{\max}=\omega e\ (\text{Oldham})$$

**Other**

$$OP\cdot OQ=a^2-b^2\quad P=\frac{F}{2\tan\alpha}\quad\cot\delta_o-\cot\delta_i=\frac b\ell\quad T=\frac{40}{N}\quad\left(\frac{\omega_2}{\omega_1}\right)_{\max}=\frac{\lambda}{1-\lambda}\quad\frac{\omega_2}{\omega_1}=\frac{\cos\beta}{1-\cos^2\theta_1\sin^2\beta}$$

---

## Appendix B. Board traps

1. **Frame counted?** $N$ in Gruebler includes the frame. Leaving it out lowers $M$ by 3.
2. **Pin shared by three links** is two joints, not one.
3. **Gear mesh, cam contact, pin in slot:** $J_2$ with one constraint, not $J_1$; roller spin is idle.
4. **$M=0$ is not always a structure:** equal parallel cranks (coupled wheels) move despite the count.
5. **Grashof is a lengths test.** It says nothing of transmission angle or dead centers; equality is the change-point case, not a Grashof-safe case.
6. **Which link is fixed** decides the inversion; the books number the slider-crank inversions differently.[^inversion-numbering]
7. **Board "Grashof mechanism"** = $s+l<p+q$; "drag-link" is the double-crank inversion.[^grashof-names]
8. **Instant center:** it is a point about which another body **does** turn; the Francis false statement says it does not.[^ic-francis]

---

## Appendix C. Source index

None of the standard texts could be checked page by page; every reference is by chapter and printed page numbers were **not checked**. The Francis excerpt is a text file without pages and is cited by item number.

- **Norton, *Design of Machinery*,** Ch. 1 (definitions), Ch. 2 (pairs, mobility, Grashof, inversions, toggle, Geneva, straight lines), Ch. 3 (coupler curves): Sections 1 to 8, 10.
- **Uicker, Pennock and Shigley, *Theory of Machines and Mechanisms*,** kinematic fundamentals chapters: Sections 1 to 4, 11.
- **Myszka, *Machines and Mechanisms*,** introductory chapters: consistency check on Sections 1, 2, 4, 5.
- **Khurmi and Gupta, *Theory of Machines*,** chapters on introduction and simple mechanisms: Sections 2, 6 to 9, 11.
- **Francis, *MDSP Practice Problems 1*:** Nos. 48 and 51 (Section 5.1), 49 (5.3), 50 (6.2), 52 (5.4), 57 to 59 (1.1); Nos. 34 to 47 (flywheel, gears) are not used here, see [[Gears and Gear Trains]] and [[Force Analysis, Balancing and Flywheels]].

[^rolling-joint]: Norton counts a no-slip rolling contact (a wheel on a plane) as a full joint, but a gear mesh or cam contact, where sliding occurs, as a half joint. For friction wheels on fixed shafts the fixed center distance already supplies the penetration constraint, so the full-joint count gives $M=0$ and the higher-pair count the correct $M=1$. Khurmi's $h$ corresponds to $J_2$. *(Norton, Ch. 2; Khurmi TOM)*

[^grashof-names]: The board item calls any four-bar in which one link can rotate fully a "Grashof mechanism" and the shortest-link-fixed case a "drag-link mechanism"; Norton and Khurmi use crank-rocker, double-crank, double-rocker and Classes I to III. *(Francis No. 48, 49; Norton, Ch. 2)*

[^inversion-numbering]: Khurmi numbers the slider-crank inversions "first" (frame fixed), "second" (crank fixed: Whitworth, rotary engine), "third" (connecting rod fixed: slotted lever, oscillating cylinder) and "fourth" (slider fixed: hand pump); other texts number them in other orders, so a card that asks for "the second inversion" should be answered with the fixed link in mind. *(Khurmi TOM; Norton, Ch. 2)*

[^q-ratio]: Board cards give the usual shaper ratio of forward to return stroke as 3:2, that is $Q=1.5$ and $r/d=0.309$. This is a typical design value, not a law: with $r/d=0.4$ the ratio is 1.71 (Worked Example 5). The cards do not state whether the ratio is forward:return or return:forward; the cutting stroke is the longer one.

[^ic-francis]: Francis No. 52 keys option b, "a point in one body about which another body does not rotate". The instant center is the point about which the other body **does** rotate at that instant, with no relative velocity there; the statement is therefore the untrue one and the key is correct.
