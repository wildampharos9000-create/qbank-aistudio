---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Mechanics of Deformable Bodies
topic: "Simple stress & strain"
subtopic:
  - Stress states
concepts:
  - plane stress and the stress transformation equations
  - stress on an inclined plane, uniaxial and biaxial
  - principal stresses and principal planes
  - maximum in-plane shear stress and absolute maximum shear stress
  - Mohr's circle for stress
  - plane strain transformation and Mohr's circle for strain
  - generalized Hooke's law in plane stress
  - strain rosettes, 45 degree and 60 degree
  - theories of failure, Rankine, Tresca, St. Venant, Haigh, von Mises
  - equivalent twisting moment and equivalent bending moment
sources:
  - "Khurmi and Gupta, A Textbook of Machine Design, Ch. 5 Torsional and Bending Stresses in Machine Parts, Arts. 5.6 to 5.14, pp. 145-159 (Examples 5.13 to 5.18)"
  - "Hibbeler, Mechanics of Materials, Ch. 9 Stress Transformation and Ch. 10 Strain Transformation (cited by chapter only)"
  - "Pytel and Singer, Strength of Materials, chapter on stress at a point and Mohr's circle (cited by chapter only)"
status: unread
board-subject: MD
tags:
  - mechanics-of-deformable-bodies
  - reading-pack
  - stress-transformation
  - mohrs-circle
  - principal-stress
  - strain-rosette
  - failure-theories
semester: 3rd Year - 1st Semester
needs:
  - "[[Combined Loadings and Thin-Walled Pressure Vessels]]"
  - "[[Plane and Spherical Trigonometry]]"
---

# Stress and Strain Transformation

> [!abstract] Overview
> - **Section 1:** plane stress, the stress transformation equations from a wedge in equilibrium, and the stress on an inclined plane of an axial bar or a biaxial element.
> - **Section 2:** principal stresses, principal planes, the maximum in-plane shear stress and the three Khurmi examples that apply them to shafts and cranks.
> - **Section 3:** Mohr's circle: the construction in six steps, the reading rules, and the special states (uniaxial, pure shear, equal biaxial).
> - **Section 4:** the third dimension, the three principal circles and the absolute maximum shear stress.
> - **Section 5:** strain transformation, Mohr's circle for strain, plane stress against plane strain, and the generalized Hooke's law that joins strain to stress.
> - **Section 6:** strain gage rosettes, the 45 degree rectangular and the 60 degree delta, from three readings to principal strains and stresses.
> - **Section 7:** theories of failure (Rankine, Tresca or Guest, St. Venant, Haigh, von Mises), Khurmi Examples 5.16 to 5.18, and the equivalent twisting and bending moments of a shaft.
> - **Worked examples:** sixteen, three of them Khurmi's own for principal stresses and three for failure theories, every number recomputed in Python.

**Sources.** S. Khurmi and J. K. Gupta, *A Textbook of Machine Design*, Chapter 5, Arts. 5.6 to 5.14, cited *(Khurmi p. n)* with the printed page. Hibbeler, *Mechanics of Materials*, Chapters 9 and 10, and Pytel and Singer, *Strength of Materials*, supply the transformation equations, Mohr's circle, strain transformation and rosettes that Khurmi does not carry; they are cited by chapter only. Khurmi's equivalent twisting and bending moments belong to his shaft chapter (Chapter 14), which is not among the sources of this pack; they are derived here from the failure theories and used in [[Shaft Design]]. The remaining worked examples are board-style problems built on the relations of the section they sit in.

**How to read this pack.** Sections 1 to 3 are the whole of two-dimensional stress and are read in order: the equations (Section 1), what they give at the extremes (Section 2), and the same content as a picture (Section 3). Section 4 adds the third principal stress. Sections 5 and 6 repeat the argument for strain, where the geometry is identical. Section 7 uses the principal stresses to decide whether a member yields. The recurring problem types are collected in the Board-Exam Solving Guide near the end.

**Assumed background.** Stress, strain, Hooke's law and the elastic constants ([[Stress, Strain and Mechanical Properties]]), axial stress ([[Axial Loading]]), the torsion formula ([[Torsion]]), the flexure formula ([[Bending]]) and the shear formula ([[Transverse Shear]]), because each of those supplies the $\sigma$ and $\tau$ that are transformed here. Thin-walled vessels and eccentric loading produce the combined states used in this pack and are developed in [[Combined Loadings and Thin-Walled Pressure Vessels]]. Trigonometric identities and force equilibrium come from [[Statics of Rigid Bodies Overview|Statics of Rigid Bodies]]. Buckling is a failure of a different kind and is in [[Columns and Struts]]; deflection is in [[Deflection of Beams]]. The course map is [[Mechanics of Deformable Bodies Overview|Mechanics of Deformable Bodies]].

---

## 1. Plane stress and the transformation equations

### 1.1 Stress at a point and plane stress

The stress at a point is not one number. It depends on the orientation of the plane through the point, and the formulas $\sigma=P/A$, $\tau=T\rho/J$, $\sigma=My/I$ and $\tau=VQ/It$ each give the stress on **one particular plane** (a cross-section). A member can fail on another plane, so the stresses on all planes through the point must be found from the few that are known.

> [!info] Plane stress
> A body is in **plane stress** when every stress component that has a $z$ subscript is zero: $\sigma_z=\tau_{xz}=\tau_{yz}=0$. The state is then described by three numbers, $\sigma_x$, $\sigma_y$ and $\tau_{xy}$ on an element whose faces are normal to $x$ and $y$.
>
> Where it occurs: any point on the **free surface** of a body with no load on that surface (the outside of a shaft, the top and bottom faces of a beam flange, the wall of a thin vessel).
>
> Equilibrium of moments on the element requires $\tau_{xy}=\tau_{yx}$ (complementary shear).
>
> *(Hibbeler, Ch. 9)*

> [!tip] Quick fact
> - Sign convention used in this pack: **tension is positive**; a shear stress is positive when it points in the $+y$ direction on the $+x$ face (and then in the $-x$ direction on the $+y$ face). The angle $\theta$ is measured **counterclockwise** from the $x$ axis to the new $x'$ axis, which is the normal of the plane being examined.
> - The state is **uniaxial**, **biaxial** or **triaxial** according to whether one, two or three principal stresses are non-zero.
> - Whatever the orientation, $\sigma_x+\sigma_y=\sigma_{x'}+\sigma_{y'}$ (the sum of the normal stresses on perpendicular planes is constant).

![[3.7-01-stress-element-wedge.png|640]]
*Fig. 1. Left: stress element with all components in their positive sense. Right: wedge cut at angle $\theta$ for the force balance of Section 1.2. Hibbeler, Ch. 9, redrawn.*

### 1.2 Derivation by equilibrium of a wedge

Cut the element along a plane whose normal $x'$ makes the angle $\theta$ with the $x$ axis, and keep the wedge (Fig. 1, right). Let the slanted face have area $dA$. The vertical face then has area $dA\cos\theta$ and the horizontal face $dA\sin\theta$. The forces are stress times area, and the wedge is in equilibrium.

Summing forces in the $x'$ direction (normal to the slanted face):

$$\sigma_{x'}\,dA=\sigma_x\,dA\cos\theta\cos\theta+\sigma_y\,dA\sin\theta\sin\theta+\tau_{xy}\,dA\cos\theta\sin\theta+\tau_{xy}\,dA\sin\theta\cos\theta$$

Summing forces in the $y'$ direction (along the slanted face) gives the shear stress in the same way. Using $\cos^2\theta=\tfrac12(1+\cos2\theta)$, $\sin^2\theta=\tfrac12(1-\cos2\theta)$ and $2\sin\theta\cos\theta=\sin2\theta$:

> [!info] Stress transformation equations (plane stress)
> $$\sigma_{x'}=\frac{\sigma_x+\sigma_y}{2}+\frac{\sigma_x-\sigma_y}{2}\cos2\theta+\tau_{xy}\sin2\theta$$
> $$\tau_{x'y'}=-\frac{\sigma_x-\sigma_y}{2}\sin2\theta+\tau_{xy}\cos2\theta$$
> $$\sigma_{y'}=\sigma_x+\sigma_y-\sigma_{x'}\qquad(\text{the plane at }\theta+90^\circ)$$
>
> $\sigma_{y'}$ comes from the same equation with $\theta+90^\circ$ (cosine and sine of $2\theta$ change sign).
>
> *(Hibbeler, Ch. 9; the equivalent form in Khurmi Art. 5.7, p. 146, measures the angle from the $\sigma_2$ direction[^khurmi-angle])*

The equations come from equilibrium alone; no material property enters, so they hold for any material. They depend on $2\theta$, so the stresses repeat every $180^\circ$, and a $90^\circ$ rotation exchanges $\sigma_{x'}$ and $\sigma_{y'}$.

### 1.3 Stress on an inclined plane of an axial bar

For a bar carrying $\sigma_x=\sigma$ and nothing else ($\sigma_y=\tau_{xy}=0$), the equations reduce to the relations of [[Stress, Strain and Mechanical Properties]]. Let $\theta$ be the angle between the plane's **normal** and the bar axis (the same angle as between the plane and the cross-section):

$$\sigma_\theta=\sigma\cos^2\theta\qquad\tau_\theta=\frac{\sigma}{2}\sin2\theta$$

The shear stress is largest, $\sigma/2$, at $\theta=45^\circ$, where the normal stress is also $\sigma/2$. This is why a ductile steel tension specimen yields along lines at about 45 degrees to the axis.

![[3.7-02-uniaxial-inclined-plane.png|560]]
*Fig. 2. Normal and shear stress on the inclined plane of a bar at $\sigma=150$ MPa. The shear peaks at 45 degrees. Computed from $\sigma\cos^2\theta$ and $\tfrac{\sigma}{2}\sin2\theta$.*

For a **biaxial** element with principal stresses $\sigma_1$ and $\sigma_2$ and no shear, take $x$ along $\sigma_1$:

$$\sigma_\theta=\sigma_1\cos^2\theta+\sigma_2\sin^2\theta\qquad\tau_\theta=\frac{\sigma_1-\sigma_2}{2}\sin2\theta$$

> [!tip] Quick fact
> - Axial bar: $\tau_{\max}=\sigma/2$ at 45 degrees; the plane parallel to the load ($\theta=90^\circ$) is unstressed.
> - Shear stresses on perpendicular planes are equal and opposite, $\tau_{x'y'}(\theta+90^\circ)=-\tau_{x'y'}(\theta)$.

> [!example] Worked Example 1. Stress on a plane through a general plane-stress element
> At a point of a machine member $\sigma_x=100$ MPa, $\sigma_y=20$ MPa and $\tau_{xy}=40$ MPa. Find the normal and shear stresses on the plane whose normal is at $\theta=30^\circ$ counterclockwise from $x$. *(Board-style, built on Hibbeler Ch. 9.)* This state is used again in Sections 2 to 4.
>
> **Basis:** plane stress, sign convention of Section 1.1.
>
> **Step 1. The averages.**
> $\dfrac{\sigma_x+\sigma_y}{2}=\dfrac{100+20}{2}=60\ \text{MPa}$ and $\dfrac{\sigma_x-\sigma_y}{2}=\dfrac{100-20}{2}=40\ \text{MPa}$
>
> **Step 2. The angle.** $2\theta=60^\circ$, $\cos60^\circ=0.5$, $\sin60^\circ=0.8660$
>
> **Step 3. Normal stress.**
> $\sigma_{x'}=60+40(0.5)+40(0.8660)=60+20+34.64=114.64\ \text{MPa}$
>
> **Step 4. Shear stress.**
> $\tau_{x'y'}=-40(0.8660)+40(0.5)=-34.64+20=-14.64\ \text{MPa}$
>
> **Step 5. Check.** The perpendicular plane carries $\sigma_{y'}=120-114.64=5.36$ MPa, and the equation at $\theta=120^\circ$ gives $60+40\cos240^\circ+40\sin240^\circ=60-20-34.64=5.36$ MPa.
>
> > [!success] Answer
> > $\sigma_{x'}=114.6$ MPa (tension), $\tau_{x'y'}=-14.6$ MPa (negative: it points opposite to the positive $y'$ direction), $\sigma_{y'}=5.4$ MPa.

> [!example] Worked Example 2. Inclined plane of an axial bar
> A bar of cross-section 400 mm$^2$ carries an axial pull of 60 kN. Find (a) the normal and shear stresses on a plane whose normal is at 30 degrees to the axis, (b) the maximum shear stress, and (c) the angles of the planes on which the shear stress is 50 MPa. *(Board-style, relations of Section 1.3.)*
>
> **Step 1. Axial stress.** $\sigma=\dfrac{P}{A}=\dfrac{60\,000\ \text{N}}{400\ \text{mm}^2}=150\ \text{MPa}$
>
> **Step 2. Plane at 30 degrees.**
> $\sigma_\theta=150\cos^2 30^\circ=150(0.75)=112.5\ \text{MPa}$
> $\tau_\theta=\dfrac{150}{2}\sin60^\circ=75(0.8660)=64.95\ \text{MPa}$
>
> **Step 3. Maximum shear.** $\tau_{\max}=\dfrac{\sigma}{2}=75\ \text{MPa}$, on planes at 45 degrees.
>
> **Step 4. Shear of 50 MPa.** $\sin2\theta=\dfrac{2(50)}{150}=0.6667$, so $2\theta=41.81^\circ$ or $138.19^\circ$ and $\theta=20.9^\circ$ or $69.1^\circ$.
>
> > [!success] Answer
> > (a) 112.5 MPa normal, 64.95 MPa shear; (b) 75 MPa at 45 degrees; (c) $\theta=20.9^\circ$ and $69.1^\circ$.

---

## 2. Principal stresses and maximum shear stress

### 2.1 Principal planes and principal stresses

The normal stress $\sigma_{x'}$ of Section 1.2 varies continuously with $\theta$, so it has a maximum and a minimum. Setting $d\sigma_{x'}/d\theta=0$ gives the same condition as setting $\tau_{x'y'}=0$:

$$\tan2\theta_p=\frac{2\tau_{xy}}{\sigma_x-\sigma_y}$$

> [!info] Principal planes and principal stresses
> The **principal planes** are the two perpendicular planes through a point on which the shear stress is zero. The normal stresses on them are the **principal stresses**, the algebraic maximum $\sigma_1$ and minimum $\sigma_2$ of all normal stresses at the point.
>
> $$\sigma_{1,2}=\frac{\sigma_x+\sigma_y}{2}\pm\sqrt{\left(\frac{\sigma_x-\sigma_y}{2}\right)^2+\tau_{xy}^2}$$
>
> Khurmi writes the same result as $\sigma_{t1,2}=\tfrac12(\sigma_1+\sigma_2)\pm\tfrac12\sqrt{(\sigma_1-\sigma_2)^2+4\tau^2}$ for stresses $\sigma_1,\sigma_2$ and shear $\tau$ *(Khurmi p. 147, eqs. iv and v)*. For direct stress in one plane only ($\sigma_2=0$) it becomes $\sigma_{t1,2}=\tfrac12\sigma_1\pm\tfrac12\sqrt{\sigma_1^2+4\tau^2}$ *(Khurmi p. 148)*.
>
> *(Hibbeler, Ch. 9; Khurmi pp. 146-148)*

Two angles satisfy the tangent condition, $2\theta_p$ and $2\theta_p+180^\circ$, so the principal planes are $90^\circ$ apart. To decide **which** principal stress acts on which plane, substitute $\theta_p$ into the $\sigma_{x'}$ equation (the value it returns is the principal stress on that plane), or note that $\sigma_1$ lies on the plane nearer to the direction of the larger normal stress when there is a shear.

### 2.2 Maximum in-plane shear stress

The shear stress is largest where $d\tau_{x'y'}/d\theta=0$:

$$\tau_{\max}=\sqrt{\left(\frac{\sigma_x-\sigma_y}{2}\right)^2+\tau_{xy}^2}=\frac{\sigma_1-\sigma_2}{2}\qquad\tan2\theta_s=-\frac{\sigma_x-\sigma_y}{2\tau_{xy}}$$

The planes of maximum shear are at $45^\circ$ to the principal planes ($\theta_s=\theta_p\pm45^\circ$), because $\tan2\theta_s$ is the negative reciprocal of $\tan2\theta_p$. On these planes the normal stress is not zero but the average, $\sigma_{\text{avg}}=\tfrac12(\sigma_x+\sigma_y)$ *(Khurmi p. 147, $\tau_{\max}=\tfrac12(\sigma_{t1}-\sigma_{t2})$)*.

![[3.7-03-principal-and-shear-elements.png|680]]
*Fig. 3. The state of Worked Example 1 on three elements: as given, rotated to the principal planes (no shear), and rotated 45 degrees further to the planes of maximum in-plane shear. Computed.*

> [!tip] Quick fact
> - $\sigma_1+\sigma_2=\sigma_x+\sigma_y$; $\ \sigma_1\sigma_2=\sigma_x\sigma_y-\tau_{xy}^2$.
> - On the principal planes the shear stress is **zero**; on the planes of maximum shear the normal stress is the **average**, $(\sigma_x+\sigma_y)/2$.
> - Principal planes and maximum-shear planes are $45^\circ$ apart.
> - In pure shear ($\sigma_x=\sigma_y=0$) the principal stresses are $\pm\tau$ on planes at $45^\circ$, which is why a twisted brittle shaft cracks along a helix ([[Torsion]]).
> - If $\sigma_2$ comes out with a sign opposite to $\sigma_1$, the point is in tension and compression at once; Khurmi's note: when $\tau\neq0$, $\sqrt{\sigma^2+4\tau^2}>\sigma$, so $\sigma_{t2}$ has the **opposite sign** to $\sigma_{t1}$ *(Khurmi p. 148)*.

Applied to Worked Example 1: $\tan2\theta_p=\dfrac{2(40)}{80}=1$, so $\theta_p=22.5^\circ$; $C=60$ MPa, $R=\sqrt{40^2+40^2}=56.57$ MPa, $\sigma_1=116.57$ MPa, $\sigma_2=3.43$ MPa and $\tau_{\max}=56.57$ MPa on planes at $-22.5^\circ$ and $67.5^\circ$. Substituting $\theta=22.5^\circ$ in the $\sigma_{x'}$ equation returns $116.57$ MPa, so $\sigma_1$ acts on the $22.5^\circ$ plane.

### 2.3 Principal stresses in shafts and crank pins

In a shaft the stress at a point is usually a net direct stress $\sigma$ (axial load plus bending, with signs) and a torsional shear $\tau$, with the other normal stress zero. Khurmi's rule *(Art. 5.8, p. 148)* is $\sigma_{t(\max)}=\tfrac{\sigma_t}{2}+\tfrac12\sqrt{\sigma_t^2+4\tau^2}$ (and the same with $\sigma_c$ for compression), $\tau_{\max}=\tfrac12\sqrt{\sigma^2+4\tau^2}$; when $\tau=0$ the maximum stress is the direct stress. The inputs come from [[Axial Loading]], [[Bending]] and [[Torsion]].

> [!example] Worked Example 3. Hollow shaft under torque, thrust and bending (Khurmi Example 5.13, pp. 148-149)
> A hollow shaft of 40 mm outer diameter and 25 mm inner diameter carries a twisting moment of 120 N$\cdot$m, an axial thrust of 10 kN and a bending moment of 80 N$\cdot$m. Find the maximum compressive stress and the maximum shear stress.
>
> **Step 1. Section properties.**
> $A=\dfrac{\pi}{4}(40^2-25^2)=765.8\ \text{mm}^2$
> $Z=\dfrac{\pi}{32}\dfrac{40^4-25^4}{40}=5324\ \text{mm}^3$
> $J/c=\dfrac{\pi}{16}\dfrac{40^4-25^4}{40}=10\,649\ \text{mm}^3$
>
> **Step 2. Direct and shear stresses.**
> $\sigma_o=\dfrac{10\,000}{765.8}=13.06\ \text{MPa}$ (compression)
> $\sigma_b=\dfrac{80\,000}{5324}=15.03\ \text{MPa}$ (compression)
> $\sigma_c=15.03+13.06=28.08\ \text{MPa}$
> $\tau=\dfrac{120\,000}{10\,649}=11.27\ \text{MPa}$
>
> **Step 3. Principal and shear stresses.**
> $\sigma_{c(\max)}=\dfrac{28.08}{2}+\dfrac12\sqrt{28.08^2+4(11.27)^2}=14.04+18.00=32.05\ \text{MPa}$
> $\tau_{\max}=\dfrac12\sqrt{28.08^2+4(11.27)^2}=18.00\ \text{MPa}$
>
> > [!success] Answer
> > Maximum compressive stress 32.05 MPa; maximum shear stress 18.0 MPa. Khurmi prints 32.035 and 18 MPa, from the rounded section properties $A=766$ mm$^2$ and $Z=5325$ mm$^3$.

> [!example] Worked Example 4. Stresses at two points of a loaded shaft (Khurmi Example 5.14, pp. 149-151)
> A 50 mm shaft carries a transverse load of 3 kN at a distance $x=250$ mm from the section considered, a pure torque of 1000 N$\cdot$m and an axial pull of 15 kN. Find the principal stresses and the maximum shear at A (the point of maximum bending tension) and B (the opposite point, in bending compression).
>
> **Step 1. Stresses.**
> $A=\dfrac{\pi}{4}(50)^2=1963.5\ \text{mm}^2$, $\sigma_o=\dfrac{15\,000}{1963.5}=7.64\ \text{MPa}$ (tension)
> $M=3000(250)=750\,000\ \text{N}\cdot\text{mm}$, $Z=\dfrac{\pi}{32}(50)^3=12\,272\ \text{mm}^3$, $\sigma_b=61.12\ \text{MPa}$
> $\tau=\dfrac{16(1\times10^6)}{\pi(50)^3}=40.74\ \text{MPa}$
>
> **Step 2. Point A, net direct stress.** $\sigma_A=61.12+7.64=68.75$ MPa (tension).
> $\sqrt{\sigma_A^2+4\tau^2}=\sqrt{68.75^2+4(40.74)^2}=106.62$
> $\sigma_{\max}=34.38+53.31=87.69\ \text{MPa}$, $\sigma_{\min}=34.38-53.31=-18.93\ \text{MPa}$, $\tau_{\max}=53.31\ \text{MPa}$
>
> **Step 3. Point B, net direct stress.** $\sigma_B=-(61.12-7.64)=-53.48$ MPa (compression).
> $\sqrt{53.48^2+4(40.74)^2}=97.47$
> $\sigma_{\max}=-26.74-48.73=-75.47\ \text{MPa}$ (compression), $\sigma_{\min}=-26.74+48.73=+21.99\ \text{MPa}$ (tension), $\tau_{\max}=48.73\ \text{MPa}$
>
> > [!success] Answer
> > Point A: 87.69 MPa tension, 18.93 MPa compression, $\tau_{\max}=53.3$ MPa. Point B: 75.47 MPa compression, 21.99 MPa tension, $\tau_{\max}=48.7$ MPa. Khurmi prints 87.67, 18.93, 75.46 and 22 MPa, from rounding in the intermediate steps. The Mohr circles of both points are in Fig. 6.

> [!example] Worked Example 5. Crankshaft at the bearing (Khurmi Example 5.15, pp. 151-152)
> An overhung crank with a pin carries a tangential load of 15 kN on the pin. The crankshaft has $d=80$ mm, the load is $x=120$ mm from the bearing centre and acts at a lever arm $y=140$ mm from the shaft axis. Find the maximum principal stress and the maximum shear stress at the centre of the bearing.
>
> **Step 1. Loads at the section.**
> $M=Wx=15\,000(120)=1.8\times10^6\ \text{N}\cdot\text{mm}$, $T=Wy=15\,000(140)=2.1\times10^6\ \text{N}\cdot\text{mm}$
>
> **Step 2. Stresses.**
> $\sigma_b=\dfrac{32M}{\pi d^3}=\dfrac{32(1.8\times10^6)}{\pi(80)^3}=35.81\ \text{MPa}$
> $\tau=\dfrac{16T}{\pi d^3}=\dfrac{16(2.1\times10^6)}{\pi(80)^3}=20.89\ \text{MPa}$
>
> **Step 3. Principal and maximum shear stress.**
> $\sqrt{35.81^2+4(20.89)^2}=55.03$
> $\sigma_{\max}=17.90+27.51=45.42\ \text{MPa}$, $\tau_{\max}=27.51\ \text{MPa}$
>
> > [!success] Answer
> > Maximum principal stress 45.4 MPa; maximum shear stress 27.5 MPa. Khurmi prints 45.4 and 27.5.

---

## 3. Mohr's circle for stress

The transformation equations are the parametric equations of a circle: $\left(\sigma_{x'}-\sigma_{\text{avg}}\right)^2+\tau_{x'y'}^2=R^2$ with $\sigma_{\text{avg}}=\tfrac{\sigma_x+\sigma_y}{2}$ and $R=\sqrt{\left(\tfrac{\sigma_x-\sigma_y}{2}\right)^2+\tau_{xy}^2}$. **Mohr's circle** is that circle drawn on axes of normal stress and shear stress; it gives the principal stresses, the maximum shear and the stress on any plane by geometry. *(Hibbeler, Ch. 9; Pytel and Singer)*

### 3.1 Construction in six steps

> [!info] Mohr's circle construction
> 1. Draw axes $\sigma$ (horizontal, tension to the right) and $\tau$.
> 2. Plot **X** $=(\sigma_x,\ \tau_{xy})$, the stresses on the $x$ face, and **Y** $=(\sigma_y,\ -\tau_{xy})$, the stresses on the $y$ face.
> 3. Join X and Y by a straight line. It crosses the $\sigma$ axis at the centre $C=\sigma_{\text{avg}}$ and is a **diameter**.
> 4. Draw the circle about C through X and Y; its radius is $R$.
> 5. The points where the circle cuts the $\sigma$ axis are the principal stresses, $\sigma_{1}=C+R$ and $\sigma_2=C-R$; the top and bottom points have $|\tau|=R=\tau_{\max}$.
> 6. A plane rotated by $\theta$ on the element corresponds to the diameter rotated by $2\theta$ on the circle, **in the same sense**. The end of the rotated diameter gives $(\sigma_{x'},\tau_{x'y'})$ and the other end $(\sigma_{y'},\tau_{y'x'})$.
>
> The angle from CX to the $\sigma_1$ axis is $2\theta_p$.

> [!warning] Convention split on the $\tau$ axis
> Textbooks differ on the direction in which $\tau$ is plotted. This pack plots **$\tau_{xy}$ positive downward** (the choice of several textbooks), so that a counterclockwise rotation $\theta$ of the element is a counterclockwise $2\theta$ on the page; the figures show the axis. Some books plot positive shear upward and call a clockwise shear positive. The answers that matter, $\sigma_1$, $\sigma_2$, $\tau_{\max}$, $R$ and the centre, are the same in every convention, and only the sense of the angle needs care. Draw the element beside the circle and check the sense by one plane.

![[3.7-04-mohr-circle-construction.png|620]]
*Fig. 4. Mohr's circle of Worked Example 1 ($\sigma_x=100$, $\sigma_y=20$, $\tau_{xy}=40$ MPa), with the principal stresses, the maximum shear and the plane at $\theta=30^\circ$ (orange). Computed.*

> [!tip] Quick fact
> - **Radius** $=\tau_{\max,\text{in-plane}}$; **centre** $=\frac{\sigma_x+\sigma_y}{2}$; the ends of a diameter are stresses on two perpendicular planes; circle angles are double the element angles.

### 3.2 Special states

![[3.7-05-special-state-circles.png|700]]
*Fig. 5. Three limiting circles. Uniaxial tension (left), pure shear (centre) and equal biaxial or hydrostatic stress (right). Computed.*

- **Uniaxial tension** $\sigma$: the circle passes through the origin with diameter $\sigma$, so $\tau_{\max}=\sigma/2$ and $\sigma_{\theta}=\sigma\cos^2\theta$ lies on it (Section 1.3).
- **Pure shear** $\tau$: the circle is centred on the origin with radius $\tau$, so $\sigma_1=+\tau$, $\sigma_2=-\tau$ at $45^\circ$ (the twisted shaft).
- **Equal biaxial** ($\sigma_x=\sigma_y$, $\tau_{xy}=0$): the circle shrinks to a **point**; every plane carries the same normal stress and no in-plane shear. A sphere under internal pressure is in this state.
- **Equal and opposite** normal stresses, $\sigma_x=-\sigma_y=\sigma$: a circle centred on the origin, equivalent to pure shear rotated $45^\circ$ with $\tau_{\max}=\sigma$.

> [!example] Worked Example 6. A state with compression, solved by Mohr's circle
> At a point $\sigma_x=-60$ MPa, $\sigma_y=40$ MPa and $\tau_{xy}=-30$ MPa. Find the principal stresses, the maximum shear stress and the stresses on the plane at $\theta=20^\circ$. *(Board-style, Hibbeler Ch. 9 method.)*
>
> **Step 1. Centre and radius.**
> $C=\dfrac{-60+40}{2}=-10\ \text{MPa}$; $\dfrac{\sigma_x-\sigma_y}{2}=-50\ \text{MPa}$
> $R=\sqrt{(-50)^2+(-30)^2}=58.31\ \text{MPa}$
>
> **Step 2. Principal stresses.**
> $\sigma_1=-10+58.31=48.31\ \text{MPa}$, $\sigma_2=-10-58.31=-68.31\ \text{MPa}$, $\tau_{\max}=58.31\ \text{MPa}$
>
> **Step 3. Principal angle.** $\tan2\theta_p=\dfrac{2(-30)}{-60-40}=0.6$ with the numerator and denominator both negative, so $2\theta_p=-149.04^\circ$ (third quadrant) and $\theta_p=-74.5^\circ$. Check: $\sigma_{x'}=-10-50\cos(-149.04^\circ)-30\sin(-149.04^\circ)=-10+42.86+15.45=48.31$ MPa, so $\sigma_1$ acts on the plane with normal at $-74.5^\circ$.
>
> **Step 4. The plane at 20 degrees.** $2\theta=40^\circ$.
> $\sigma_{x'}=-10-50\cos40^\circ-30\sin40^\circ=-10-38.30-19.28=-67.59\ \text{MPa}$
> $\tau_{x'y'}=+50\sin40^\circ-30\cos40^\circ=32.14-22.98=9.16\ \text{MPa}$
> $\sigma_{y'}=-20-(-67.59)=47.59\ \text{MPa}$
>
> > [!success] Answer
> > $\sigma_1=48.3$ MPa, $\sigma_2=-68.3$ MPa, $\tau_{\max}=58.3$ MPa; on the $20^\circ$ plane $\sigma=-67.6$ MPa and $\tau=9.2$ MPa.

![[3.7-12-mohr-circle-negative-state.png|600]]
*Fig. 6a. Mohr's circle of Worked Example 6. The $20^\circ$ plane is the diameter rotated $40^\circ$ counterclockwise from XY. Computed.*

> [!example] Worked Example 7. Mohr's circles of the two shaft points of Khurmi Example 5.14
> Draw Mohr's circles for point A ($\sigma=68.75$ MPa, $\tau=40.74$ MPa) and point B ($\sigma=-53.48$ MPa, $\tau=40.74$ MPa) of Worked Example 4, and read the principal stresses. *(Khurmi pp. 149-151, circles added.)*
>
> **Point A.** $C=34.38$ MPa, $R=\sqrt{34.38^2+40.74^2}=53.31$ MPa; the circle cuts the axis at $87.69$ and $-18.93$ MPa. **Point B.** $C=-26.74$ MPa, $R=\sqrt{26.74^2+40.74^2}=48.73$ MPa; the axis crossings are $21.99$ and $-75.47$ MPa. In both circles Y plots on the $\tau$ axis because $\sigma_y=0$.
>
> > [!success] Answer
> > A: $\sigma_1=87.69$, $\sigma_2=-18.93$ MPa, $R=\tau_{\max}=53.31$ MPa, $\theta_p=24.9^\circ$ to the shaft axis. B: $\sigma_1=21.99$, $\sigma_2=-75.47$ MPa, $R=48.73$ MPa. For the same sense of torque, B has $\theta_p=61.6^\circ$ from $\tan2\theta_p=2\tau/\sigma_x$ taken in the second quadrant.

![[3.7-06-khurmi-shaft-point-circles.png|700]]
*Fig. 6. Mohr's circles for points A and B of Khurmi Example 5.14. Each circle passes through $(0,\pm40.74)$ because one normal stress is zero. Computed from Khurmi p. 150.*

---

## 4. Three-dimensional stress and the absolute maximum shear stress

A real point has three principal stresses on three mutually perpendicular principal planes. In plane stress the third is the zero normal stress on the free surface, and **zero must be included** in ranking the three. Mohr's circle for the 3D state is three circles on the three differences (Fig. 7); the largest, on $\tfrac12(\sigma_{\max}-\sigma_{\min})$, governs. *(Hibbeler, Ch. 9)*

> [!info] Absolute maximum shear stress
> $$\tau_{\text{abs}}=\frac{\sigma_{\max}-\sigma_{\min}}{2}$$
> with the three principal stresses ranked as signed numbers, zero included. For a plane-stress point with in-plane principals $\sigma_1\ge\sigma_2$:
> - $\sigma_1,\ \sigma_2$ **of opposite sign**: $\tau_{\text{abs}}=\tfrac12(\sigma_1-\sigma_2)=R$, the in-plane maximum.
> - $\sigma_1,\ \sigma_2$ **of the same sign**: the zero principal stress is the extreme, so $\tau_{\text{abs}}=\tfrac12\sigma_{\text{larger}}$, which **exceeds** the in-plane radius.
>
> The planes of $\tau_{\text{abs}}$ are at $45^\circ$ to the two principal planes involved. *(Hibbeler, Ch. 9)*

![[3.7-07-three-dimensional-mohr.png|700]]
*Fig. 7. The three principal circles for two plane-stress states. Left: state of Worked Example 1, both in-plane principals positive. Right: opposite signs, $\sigma_x=80$, $\sigma_y=-40$, $\tau_{xy}=30$ MPa. Computed.*

> [!example] Worked Example 8. In-plane versus absolute maximum shear
> Find the in-plane maximum shear and the absolute maximum shear for (a) the state of Worked Example 1, (b) $\sigma_x=80$, $\sigma_y=-40$, $\tau_{xy}=30$ MPa, and (c) the outside surface of a thin cylindrical vessel of mean radius 500 mm and wall 10 mm at 2 MPa, where $\sigma_1=pr/t$ and $\sigma_2=pr/2t$ ([[Combined Loadings and Thin-Walled Pressure Vessels]]). *(Board-style, Hibbeler Ch. 9.)*
>
> **(a)** $\sigma_1=116.57$, $\sigma_2=3.43$, $\sigma_3=0$ MPa. In-plane: $\tfrac12(116.57-3.43)=56.57$ MPa. Absolute: $\tfrac12(116.57-0)=58.28$ MPa.
>
> **(b)** $C=20$ MPa, $R=\sqrt{60^2+30^2}=67.08$ MPa, so $\sigma_1=87.08$, $\sigma_2=-47.08$ MPa, opposite signs. Absolute $=$ in-plane $=67.08$ MPa.
>
> **(c)** $\sigma_1=\dfrac{2(500)}{10}=100$ MPa, $\sigma_2=50$ MPa, $\sigma_3\approx0$ (outer surface, atmospheric pressure). In-plane: $\tfrac12(100-50)=25$ MPa. Absolute: $\tfrac12(100-0)=50$ MPa, twice the in-plane value.
>
> > [!success] Answer
> > (a) 56.6 MPa in-plane, 58.3 MPa absolute. (b) 67.1 MPa for both. (c) 25 MPa in-plane, 50 MPa absolute.

---

## 5. Strain transformation

### 5.1 Plane strain and its equations

> [!info] Plane strain
> A body is in **plane strain** when all strain components with a $z$ subscript are zero: $\varepsilon_z=\gamma_{xz}=\gamma_{yz}=0$. The state is $(\varepsilon_x,\ \varepsilon_y,\ \gamma_{xy})$.
>
> **Plane stress and plane strain are different states.** In plane stress $\sigma_z=0$ but $\varepsilon_z=-\nu(\sigma_x+\sigma_y)/E\neq0$; in plane strain $\varepsilon_z=0$ but $\sigma_z\neq0$ (a long dam or a long cylinder held at the ends). Strain gages on a free surface measure the in-plane strains of a **plane stress** state, and $\varepsilon_z$ is not zero.
>
> *(Hibbeler, Ch. 10)*

The geometry of deformation of a small element is the same geometry as the equilibrium of the wedge, so the strain transformation equations have the form of the stress equations with $\sigma\to\varepsilon$ and $\tau\to\gamma/2$:

$$\varepsilon_{x'}=\frac{\varepsilon_x+\varepsilon_y}{2}+\frac{\varepsilon_x-\varepsilon_y}{2}\cos2\theta+\frac{\gamma_{xy}}{2}\sin2\theta$$
$$\frac{\gamma_{x'y'}}{2}=-\frac{\varepsilon_x-\varepsilon_y}{2}\sin2\theta+\frac{\gamma_{xy}}{2}\cos2\theta$$

The **engineering** shear strain $\gamma$ is twice the tensor shear strain, so the halved value $\gamma/2$ plays the role of $\tau$. Forgetting the factor 2 is the commonest error in this topic.

> [!tip] Quick fact
> - Principal strains: $\varepsilon_{1,2}=\dfrac{\varepsilon_x+\varepsilon_y}{2}\pm\sqrt{\left(\dfrac{\varepsilon_x-\varepsilon_y}{2}\right)^2+\left(\dfrac{\gamma_{xy}}{2}\right)^2}$, with $\tan2\theta_p=\dfrac{\gamma_{xy}}{\varepsilon_x-\varepsilon_y}$.
> - Maximum in-plane shear strain: $\gamma_{\max}=2R=\varepsilon_1-\varepsilon_2$, on planes $45^\circ$ from the principal directions, with normal strain $\tfrac12(\varepsilon_x+\varepsilon_y)$.
> - For an isotropic material in the elastic range the principal **strain** and principal **stress** directions coincide.

### 5.2 Mohr's circle for strain

Mohr's circle for strain is built exactly as in Section 3.1 with the horizontal axis $\varepsilon$ and the vertical axis $\gamma/2$: plot $X=(\varepsilon_x,\ \gamma_{xy}/2)$ and $Y=(\varepsilon_y,\ -\gamma_{xy}/2)$, draw the circle on XY as diameter, and read $\varepsilon_{1,2}$ at the axis crossings and $\gamma_{\max}/2$ as the radius.

![[3.7-08-mohr-circle-strain.png|620]]
*Fig. 8. Mohr's circle of strain for $\varepsilon_x=600$, $\varepsilon_y=-200$, $\gamma_{xy}=400$ microstrain (Worked Example 9). The vertical axis is $\gamma/2$. Computed.*

### 5.3 Generalized Hooke's law in plane stress

For an isotropic linear material ([[Stress, Strain and Mechanical Properties]]), in plane stress:

$$\varepsilon_x=\frac{\sigma_x-\nu\sigma_y}{E},\quad \varepsilon_y=\frac{\sigma_y-\nu\sigma_x}{E},\quad \varepsilon_z=-\frac{\nu}{E}(\sigma_x+\sigma_y),\quad \gamma_{xy}=\frac{\tau_{xy}}{G},\quad G=\frac{E}{2(1+\nu)}$$

Inverted, the in-plane stresses from the measured strains:

$$\sigma_x=\frac{E}{1-\nu^2}(\varepsilon_x+\nu\varepsilon_y),\quad\sigma_y=\frac{E}{1-\nu^2}(\varepsilon_y+\nu\varepsilon_x),\quad\tau_{xy}=G\gamma_{xy}$$

Two facts follow. A gage cannot read stress; the **strains are measured and the stresses are computed** with $E$ and $\nu$. And a state of uniaxial stress still has a lateral strain $\varepsilon_y=-\nu\varepsilon_x$, so a zero strain in one direction does not mean zero stress in that direction.

> [!example] Worked Example 9. Strain transformation, principal strains and stresses
> A surface element of a steel member ($E=200$ GPa, $\nu=0.3$) has $\varepsilon_x=600\ \mu$, $\varepsilon_y=-200\ \mu$ and $\gamma_{xy}=400\ \mu$ ($1\ \mu=10^{-6}$). Find (a) the principal strains and their direction, (b) the maximum in-plane shear strain, (c) the strains on the plane at $\theta=30^\circ$, and (d) the principal stresses. *(Board-style, Hibbeler Ch. 10 method.)*
>
> **(a)** $\varepsilon_{\text{avg}}=\dfrac{600-200}{2}=200\ \mu$; $\dfrac{\varepsilon_x-\varepsilon_y}{2}=400\ \mu$; $\dfrac{\gamma_{xy}}{2}=200\ \mu$
> $R=\sqrt{400^2+200^2}=447.2\ \mu$, so $\varepsilon_1=647.2\ \mu$ and $\varepsilon_2=-247.2\ \mu$
> $\tan2\theta_p=\dfrac{400}{800}=0.5$, $2\theta_p=26.57^\circ$, $\theta_p=13.28^\circ$ (to $\varepsilon_1$)
>
> **(b)** $\gamma_{\max}=2R=894.4\ \mu$, on planes at $13.28^\circ+45^\circ=58.28^\circ$.
>
> **(c)** $2\theta=60^\circ$:
> $\varepsilon_{x'}=200+400\cos60^\circ+200\sin60^\circ=200+200+173.2=573.2\ \mu$
> $\dfrac{\gamma_{x'y'}}{2}=-400\sin60^\circ+200\cos60^\circ=-346.4+100=-246.4\ \mu$, so $\gamma_{x'y'}=-492.8\ \mu$
> $\varepsilon_{y'}=400-573.2=-173.2\ \mu$
>
> **(d)** In-plane stresses: $\sigma_x=\dfrac{200\,000}{1-0.09}(600-0.3\cdot200)\times10^{-6}=219\,780(540)\times10^{-6}=118.7$ MPa, $\sigma_y=219\,780(-200+180)\times10^{-6}=-4.4$ MPa, $G=76\,923$ MPa, $\tau_{xy}=76\,923(400\times10^{-6})=30.77$ MPa. Then $C=57.14$ MPa, $R=68.80$ MPa, $\sigma_1=125.9$ MPa, $\sigma_2=-11.7$ MPa, at the same $13.28^\circ$ as the principal strains. The out-of-plane strain is $\varepsilon_z=-\dfrac{0.3}{0.7}(400)\times10^{-6}=-171.4\ \mu$ (for plane stress, $\varepsilon_z=-\frac{\nu}{1-\nu}(\varepsilon_x+\varepsilon_y)$).
>
> > [!success] Answer
> > (a) $\varepsilon_1=647.2\ \mu$, $\varepsilon_2=-247.2\ \mu$ at $13.28^\circ$; (b) $\gamma_{\max}=894.4\ \mu$; (c) $\varepsilon_{x'}=573.2\ \mu$, $\gamma_{x'y'}=-492.8\ \mu$, $\varepsilon_{y'}=-173.2\ \mu$; (d) $\sigma_1=125.9$ MPa, $\sigma_2=-11.7$ MPa.

---

## 6. Strain rosettes

A strain gage measures the normal strain along **one** direction. The state of plane strain needs three numbers, $\varepsilon_x$, $\varepsilon_y$ and $\gamma_{xy}$, and there is no gage for shear strain. A **strain rosette** is three gages at known angles on the same point; the three normal strains in three directions fix all three components. The equation for a normal strain in any direction $\theta$, with the three readings, is three linear equations in $\varepsilon_x,\varepsilon_y,\gamma_{xy}$. *(Hibbeler, Ch. 10)*

![[3.7-09-strain-rosettes.png|640]]
*Fig. 9. The 45 degree rectangular rosette and the 60 degree delta rosette, with the reductions for $\varepsilon_x$, $\varepsilon_y$ and $\gamma_{xy}$. Hibbeler, Ch. 10, redrawn.*

> [!info] Rosette reductions
> **Rectangular (45 degree) rosette**, gages $a$, $b$, $c$ at $0^\circ$, $45^\circ$, $90^\circ$ from $x$:
> $$\varepsilon_x=\varepsilon_a,\qquad\varepsilon_y=\varepsilon_c,\qquad\gamma_{xy}=2\varepsilon_b-\varepsilon_a-\varepsilon_c$$
> **Delta (60 degree) rosette**, gages $a$, $b$, $c$ at $0^\circ$, $60^\circ$, $120^\circ$:
> $$\varepsilon_x=\varepsilon_a,\qquad\varepsilon_y=\frac{2(\varepsilon_b+\varepsilon_c)-\varepsilon_a}{3},\qquad\gamma_{xy}=\frac{2(\varepsilon_b-\varepsilon_c)}{\sqrt3}$$
> Then principal strains and directions from Section 5.1 and stresses from Section 5.3.

> [!tip] Quick fact
> - The middle gage $b$ of the rectangular rosette gives the shear strain: $\gamma_{xy}=2\varepsilon_b-(\varepsilon_a+\varepsilon_c)$.
> - If a rectangular rosette is read $\varepsilon_b=\tfrac12(\varepsilon_a+\varepsilon_c)$ there is no shear strain in the $xy$ axes and $\varepsilon_a$, $\varepsilon_c$ are principal.
> - A gage on a free surface gives plane-stress strains; compute the stress with $E/(1-\nu^2)$, not $E$.

> [!example] Worked Example 10. Rectangular rosette
> A 45 degree rosette on the surface of a steel part ($E=200$ GPa, $\nu=0.3$) reads $\varepsilon_a=700\ \mu$, $\varepsilon_b=400\ \mu$, $\varepsilon_c=-300\ \mu$. Find the principal strains, their direction from gage $a$, and the principal stresses. *(Board-style, Hibbeler Ch. 10.)*
>
> **Step 1. Components.** $\varepsilon_x=700\ \mu$, $\varepsilon_y=-300\ \mu$, $\gamma_{xy}=2(400)-700+300=400\ \mu$
>
> **Step 2. Principal strains.** $C=200\ \mu$, $R=\sqrt{500^2+200^2}=538.5\ \mu$; $\varepsilon_1=738.5\ \mu$, $\varepsilon_2=-338.5\ \mu$; $\tan2\theta_p=\dfrac{400}{1000}=0.4$, $2\theta_p=21.80^\circ$, $\theta_p=10.90^\circ$.
>
> **Step 3. Stresses.** $\sigma_x=219\,780(700-90)\times10^{-6}=134.1$ MPa, $\sigma_y=219\,780(-300+210)\times10^{-6}=-19.8$ MPa, $\tau_{xy}=76\,923(400)\times10^{-6}=30.77$ MPa
> $C=57.14$ MPa, $R=\sqrt{76.92^2+30.77^2}=82.85$ MPa, so $\sigma_1=140.0$ MPa, $\sigma_2=-25.7$ MPa.
>
> > [!success] Answer
> > $\varepsilon_1=738.5\ \mu$, $\varepsilon_2=-338.5\ \mu$ at $10.9^\circ$ from gage $a$; $\sigma_1=140.0$ MPa, $\sigma_2=-25.7$ MPa.

> [!example] Worked Example 11. Delta rosette
> A 60 degree delta rosette reads $\varepsilon_a=500\ \mu$, $\varepsilon_b=-100\ \mu$, $\varepsilon_c=300\ \mu$ (gages at $0^\circ$, $60^\circ$, $120^\circ$). Find the principal strains, the principal direction from gage $a$ and the principal stresses for steel with $\nu=0.3$ and $E=200$ GPa. *(Board-style.)*
>
> **Step 1. Components.**
> $\varepsilon_x=500\ \mu$
> $\varepsilon_y=\dfrac{2(-100+300)-500}{3}=-33.3\ \mu$
> $\gamma_{xy}=\dfrac{2(-100-300)}{\sqrt3}=-461.9\ \mu$
> Check: $\varepsilon_x+\varepsilon_y=466.7\ \mu=\tfrac23(500-100+300)$.
>
> **Step 2. Principal strains.** $C=233.3\ \mu$, $R=\sqrt{266.7^2+230.9^2}=352.8\ \mu$, so $\varepsilon_1=586.1\ \mu$, $\varepsilon_2=-119.4\ \mu$, $\gamma_{\max}=705.5\ \mu$; $\tan2\theta_p=\dfrac{-461.9}{533.3}$, $2\theta_p=-40.89^\circ$, $\theta_p=-20.4^\circ$ (clockwise from gage $a$).
>
> **Step 3. Stresses.** $\sigma_x=219\,780(500-10)\times10^{-6}=107.7$ MPa, $\sigma_y=219\,780(-33.3+150)\times10^{-6}=25.6$ MPa, $\tau_{xy}=76\,923(-461.9)\times10^{-6}=-35.5$ MPa. $C=66.67$ MPa, $R=54.27$ MPa, $\sigma_1=120.9$ MPa, $\sigma_2=12.4$ MPa.
>
> > [!success] Answer
> > $\varepsilon_1=586.1\ \mu$, $\varepsilon_2=-119.4\ \mu$ at $-20.4^\circ$ from gage $a$; $\sigma_1=120.9$ MPa, $\sigma_2=12.4$ MPa.

---

## 7. Theories of failure

A tension test gives one number, the yield strength $S_y$ (or the ultimate strength $S_u$ of a brittle material). A machine member carries two or three principal stresses at once, and the question is which combination of them is equivalent to the test. A **theory of failure** is the rule that reduces a state $(\sigma_1,\sigma_2,\sigma_3)$ to a single equivalent stress to compare with the test strength. *(Khurmi Art. 5.9, p. 152)*

> [!info] Limiting strength and factor of safety
> For a **ductile** material the limiting strength is the yield stress $S_y$, taken equal in tension and compression; for a **brittle** material it is the ultimate stress $S_u$ in tension or compression. Dividing by the factor of safety $N$ gives the allowable value, and the factor of safety achieved by a state is $N=S_y/\sigma_{\text{eq}}$.
>
> *(Khurmi p. 152)*

### 7.1 The five theories

> [!info] Maximum normal stress theory (Rankine)
> Failure occurs when the **maximum principal stress** reaches the limiting strength in simple tension: $\sigma_1=\dfrac{S_y}{N}$ (ductile) or $\dfrac{S_u}{N}$ (brittle). It ignores shear and is not used for ductile materials; it suits **brittle** materials, which are weak in tension and relatively strong in shear. *(Khurmi Art. 5.10, pp. 152-153)*

> [!info] Maximum shear stress theory (Guest, Tresca)
> Failure occurs when the **maximum shear stress** reaches the shear stress at yield in simple tension, $\tau_y=S_y/2$: $\tau_{\max}=\dfrac{S_y}{2N}$. With the ranked principal stresses (zero included, Section 4) this is $\sigma_{\max}-\sigma_{\min}=S_y/N$. It is mostly used for **ductile** materials and is slightly conservative. *(Khurmi Art. 5.11, p. 153)*

> [!info] Maximum strain theory (St. Venant)
> Failure occurs when the maximum principal **strain** reaches the strain at yield in tension: $\sigma_1-\nu\sigma_2=\dfrac{S_y}{N}$. It gives reliable results only in particular cases and is not generally used. *(Khurmi Art. 5.12, pp. 153-154, with $1/m=\nu$)*

> [!info] Maximum strain energy theory (Haigh, Beltrami)
> Failure occurs when the **strain energy per unit volume** reaches the value at yield in tension. With $U=\dfrac{1}{2E}(\sigma_1^2+\sigma_2^2-2\nu\sigma_1\sigma_2)$ the condition is $\sigma_1^2+\sigma_2^2-2\nu\sigma_1\sigma_2=\left(\dfrac{S_y}{N}\right)^2$. *(Khurmi Art. 5.13, p. 154)*

> [!info] Maximum distortion energy theory (Hencky, von Mises)
> Failure occurs when the **distortion (shear) strain energy per unit volume**, the total strain energy less the part due to uniform stress, reaches the value at yield in tension. For plane stress:
> $$\sigma_1^2-\sigma_1\sigma_2+\sigma_2^2=\left(\frac{S_y}{N}\right)^2\quad\Longleftrightarrow\quad\sigma_{\text{vm}}=\sqrt{\sigma_x^2-\sigma_x\sigma_y+\sigma_y^2+3\tau_{xy}^2}=\frac{S_y}{N}$$
> It is the theory that fits tests on ductile metals best and is used in place of the strain energy theory. It predicts the same yield as the **octahedral shear stress theory**, the two being one criterion in two forms.[^khurmi-vm] *(Khurmi Art. 5.14, p. 154)*

> [!tip] Quick fact
> - **Brittle** material: Rankine (maximum normal stress, with $S_u$). **Ductile** material: Tresca (conservative) or von Mises (accurate).
> - Von Mises $=$ distortion energy $=$ octahedral shear stress; Tresca $=$ Guest $=$ maximum shear.
> - Pure shear $\tau$ yields at $\tau_y=0.5S_y$ (Tresca) or $0.577S_y$ (von Mises); von Mises is $15.5$ % less conservative.
> - In uniaxial tension all five theories reduce to $\sigma=S_y$; they differ only when a second principal stress is present.
> - For a **thin tube** with $\sigma_1,\sigma_2$ of the same sign the Tresca stress is $\sigma_1$ (not $\sigma_1-\sigma_2$), because $\sigma_3=0$ is the minimum (Section 4).

### 7.2 Yield loci

For plane stress the criteria are curves in the $(\sigma_1,\sigma_2)$ plane (Fig. 10). **Rankine** is a square of side $2S_y$; **Tresca** is the hexagon formed by cutting the square along the diagonals of the second and fourth quadrants; **von Mises** is the ellipse through the six corners of the hexagon and outside it elsewhere. A state inside the curve does not yield. Where the signs are opposite, Rankine allows much more than Tresca, which is why it is unsafe for ductile materials.

![[3.7-10-failure-loci-principal-plane.png|520]]
*Fig. 10. Yield loci in the principal-stress plane, scaled by $S_y$. Two states of Worked Example 12 are marked. Computed.*

For a point on a shaft surface with bending stress $\sigma$ and torsional shear $\tau$ (principal stresses from Section 2.1), the same three criteria reduce to a single equation each:

$$\text{Rankine: }\ \frac{\sigma}{2}+\sqrt{\frac{\sigma^2}{4}+\tau^2}=S_y\qquad\text{Tresca: }\ \sigma^2+4\tau^2=S_y^2\qquad\text{von Mises: }\ \sigma^2+3\tau^2=S_y^2$$

![[3.7-11-failure-loci-bending-torsion.png|520]]
*Fig. 11. The three criteria on the shear-versus-bending plane of a shaft. Pure torsion yields at $0.5S_y$ (Tresca) or $0.577S_y$ (von Mises). Computed.*

> [!example] Worked Example 12. One state, three theories
> A ductile steel ($S_y=240$ MPa) carries principal stresses (a) $\sigma_1=100$, $\sigma_2=-60$ MPa, and (b) $\sigma_1=80$, $\sigma_2=20$ MPa. Find the factor of safety against yielding by each theory. *(Board-style.)*
>
> **(a) Opposite signs.**
> Rankine: $N=\dfrac{240}{100}=2.40$
> Tresca: $\sigma_{\max}-\sigma_{\min}=100-(-60)=160$, $N=\dfrac{240}{160}=1.50$
> von Mises: $\sigma_{\text{vm}}=\sqrt{100^2-100(-60)+60^2}=\sqrt{19\,600}=140.0$, $N=\dfrac{240}{140.0}=1.71$
>
> **(b) Same sign.**
> Rankine: $N=\dfrac{240}{80}=3.00$
> Tresca: with $\sigma_3=0$, the largest difference is $80-0=80$, so $N=\dfrac{240}{80}=3.00$
> von Mises: $\sigma_{\text{vm}}=\sqrt{80^2-80(20)+20^2}=\sqrt{5200}=72.1$, $N=\dfrac{240}{72.1}=3.33$
>
> > [!success] Answer
> > (a) Rankine 2.40, Tresca 1.50, von Mises 1.71. (b) Rankine 3.00, Tresca 3.00, von Mises 3.33. In (a) Rankine overstates the factor of safety by 60 % against Tresca; Tresca is the lowest in both.

> [!example] Worked Example 13. Bolt diameter by five theories (Khurmi Example 5.16, pp. 155-156)
> The load on a bolt is an axial pull of 10 kN with a transverse shear force of 5 kN. Find the diameter according to the five theories for a permissible tensile stress at the elastic limit of 100 MPa and $\nu=0.3$.
>
> **Step 1. Stresses on the cross-section.**
> $\sigma=\dfrac{10\,000}{\frac{\pi}{4}d^2}=\dfrac{12\,732}{d^2}$ and $\tau=\dfrac{5000}{\frac{\pi}{4}d^2}=\dfrac{6366}{d^2}$ (MPa, with $d$ in mm)
>
> **Step 2. Principal stresses.** With $\sigma_2=0$ in Khurmi's form, $\sqrt{\sigma^2+4\tau^2}=\dfrac{18\,006}{d^2}$:
> $\sigma_1=\dfrac{6366+9003}{d^2}=\dfrac{15\,369}{d^2}$, $\sigma_2=\dfrac{6366-9003}{d^2}=-\dfrac{2637}{d^2}$, $\tau_{\max}=\dfrac{9003}{d^2}$
>
> **Step 3. Each theory against 100 MPa.**
> 1. Maximum principal stress: $\dfrac{15\,369}{d^2}=100$, $d=\sqrt{153.69}=12.40$ mm
> 2. Maximum shear stress: $\dfrac{9003}{d^2}=\dfrac{100}{2}$, $d=\sqrt{180.06}=13.42$ mm
> 3. Maximum principal strain: $\dfrac{15\,369+0.3(2637)}{d^2}=100$, $d=\sqrt{161.60}=12.71$ mm
> 4. Maximum strain energy: $\sigma_1^2+\sigma_2^2-2(0.3)\sigma_1\sigma_2=100^2$ gives $\dfrac{236.2\times10^6+6.95\times10^6+24.32\times10^6}{d^4}=10^4$, $d=\sqrt[4]{26\,750}=12.79$ mm
> 5. Maximum distortion energy: $\sigma_{\text{vm}}=\dfrac{1}{d^2}\sqrt{12\,732^2+3(6366)^2}=\dfrac{16\,842}{d^2}=100$, $d=\sqrt{168.42}=12.98$ mm
>
> > [!success] Answer
> > Rankine 12.40 mm, Tresca 13.42 mm, St. Venant 12.71 mm, Haigh 12.79 mm, von Mises 12.98 mm. Khurmi prints 12.4, 13.42, 12.7, 12.78 and **13.4** mm; the last is wrong (see the footnote on Art. 5.14). The governing (largest) size for a ductile bolt is Tresca, 13.42 mm.

> [!example] Worked Example 14. Shaft under bending and torque, two theories (Khurmi Example 5.17, pp. 157-158)
> A steel shaft of yield strength 700 MPa carries a bending moment of 10 kN$\cdot$m and a torque of 30 kN$\cdot$m. With $N=2$, $E=210$ GPa and $\nu=0.25$, find the diameter by the maximum shear stress theory and the maximum strain energy theory.
>
> **Step 1. Stresses in terms of $d$ (N and mm).**
> $\sigma=\dfrac{32M}{\pi d^3}=\dfrac{101.86\times10^6}{d^3}$, $\tau=\dfrac{16T}{\pi d^3}=\dfrac{152.79\times10^6}{d^3}$
> $\sqrt{\sigma^2+4\tau^2}=\dfrac{322.1\times10^6}{d^3}$
> $\sigma_1=\dfrac{211.98\times10^6}{d^3}$, $\sigma_2=-\dfrac{110.12\times10^6}{d^3}$, $\tau_{\max}=\dfrac{161.05\times10^6}{d^3}$
>
> **Step 2. Maximum shear stress theory.** $\tau_{\max}=\dfrac{S_y}{2N}=\dfrac{700}{4}=175$ MPa:
> $d^3=\dfrac{161.05\times10^6}{175}=920\,300$, $d=97.3$ mm
>
> **Step 3. Maximum strain energy theory.** $\sigma_1^2+\sigma_2^2-2(0.25)\sigma_1\sigma_2=\left(\dfrac{700}{2}\right)^2=122\,500$:
> $\dfrac{(44\,937+12\,127+11\,672)\times10^{12}}{d^6}=122\,500$, $d^6=0.5611\times10^{12}$, $d=90.8$ mm
>
> > > [!success] Answer
> > Maximum shear stress theory $d=97.3$ mm (Khurmi 97.2); maximum strain energy theory $d=90.8$ mm. For comparison, von Mises gives $\sigma_{\text{vm}}=283.6\times10^6/d^3=350$ MPa and $d=93.2$ mm, between the two.

> [!example] Worked Example 15. Maximum torque on a shaft carrying a given bending moment (Khurmi Example 5.18, pp. 158-159)
> A mild steel shaft of 50 mm diameter carries a bending moment of 2000 N$\cdot$m and a torque $T$. The yield point in tension is 200 MPa. Find the largest $T$ that does not cause yielding by (1) the maximum principal stress theory, (2) the maximum shear stress theory and (3) the maximum distortion energy theory.
>
> **Step 1. Bending stress.** $Z=\dfrac{\pi}{32}(50)^3=12\,272\ \text{mm}^3$, $\sigma=\dfrac{2\times10^6}{12\,272}=162.97\ \text{MPa}$; torsional shear $\tau=\dfrac{16T}{\pi(50)^3}=40.74\times10^{-6}\,T$ MPa ($T$ in N$\cdot$mm).
>
> **Step 2. Each theory** (with $S_y=200$ MPa):
> 1. Rankine: $\sigma_1=\dfrac{\sigma}{2}+\sqrt{\dfrac{\sigma^2}{4}+\tau^2}=200$, so $\tau^2=200^2-200\sigma=7405$, $\tau=86.05$ MPa, $T=\dfrac{86.05}{40.74\times10^{-6}}=2.112\times10^6\ \text{N}\cdot\text{mm}$
> 2. Tresca: $\sigma^2+4\tau^2=200^2$, so $\tau^2=\dfrac{40\,000-26\,560}{4}=3360$, $\tau=57.97$ MPa, $T=1.423\times10^6\ \text{N}\cdot\text{mm}$
> 3. von Mises: $\sigma^2+3\tau^2=200^2$, so $\tau^2=\dfrac{13\,440}{3}=4480$, $\tau=66.93$ MPa, $T=1.643\times10^6\ \text{N}\cdot\text{mm}$
>
> > [!success] Answer
> > $T=2112$ N$\cdot$m (maximum principal stress), $1423$ N$\cdot$m (maximum shear stress), $1643$ N$\cdot$m (maximum distortion energy). Khurmi prints 2118, 1426 and 1647 N$\cdot$m, from using $\sigma=163$ MPa and rounded constants, a difference of 0.3 %. The order Tresca (lowest) $<$ von Mises $<$ Rankine (highest) is the same as in Fig. 11.[^khurmi-round]

### 7.3 Equivalent twisting moment and equivalent bending moment

A shaft usually carries a bending moment $M$ and a torque $T$ together; the stresses at the surface are $\sigma=32M/\pi d^3$ and $\tau=16T/\pi d^3$ (Khurmi Examples 5.17 and 5.18 above). Substituting these into the failure criteria gives a single moment for each theory, so that a diameter follows from one cube-root formula.

> [!info] Equivalent twisting moment (maximum shear stress theory)
> The maximum shear stress at the surface is $\tau_{\max}=\tfrac12\sqrt{\sigma^2+4\tau^2}=\dfrac{16}{\pi d^3}\sqrt{M^2+T^2}$, which is the shear stress of a torque
> $$T_e=\sqrt{M^2+T^2}\qquad\tau_{\max}=\frac{16\,T_e}{\pi d^3},\quad d=\sqrt[3]{\frac{16\,T_e}{\pi\,\tau_{\text{all}}}}\quad\text{with }\tau_{\text{all}}=\frac{S_y}{2N}$$
> Used for **ductile** shafts. *(Derived from Khurmi Art. 5.11 and the equivalent-moment definitions of his shaft chapter; applications in [[Shaft Design]])*

> [!info] Equivalent bending moment (maximum normal stress theory)
> The principal stress is $\sigma_1=\tfrac12\sigma+\tfrac12\sqrt{\sigma^2+4\tau^2}=\dfrac{16}{\pi d^3}\left(M+\sqrt{M^2+T^2}\right)$, which is the bending stress of a moment
> $$M_e=\tfrac12\left(M+\sqrt{M^2+T^2}\right)=\tfrac12\left(M+T_e\right)\qquad\sigma_1=\frac{32\,M_e}{\pi d^3},\quad d=\sqrt[3]{\frac{32\,M_e}{\pi\,\sigma_{\text{all}}}}$$
> Used for **brittle** shafts. *(Derived from Khurmi Art. 5.10)*

Von Mises gives the equivalent bending moment $M_{\text{vm}}=\sqrt{M^2+\tfrac34T^2}$, since $\sigma_{\text{vm}}=\dfrac{32}{\pi d^3}\sqrt{M^2+\tfrac34T^2}$. Compared with $T_e$ on the same $32/\pi d^3$ scale, $M_{\text{vm}}\le T_e$, and the difference is largest in pure torsion, where $M_{\text{vm}}=0.866\,T$ against $T_e=T$ (13.4 % lower).

> [!tip] Quick fact
> - $T_e$ pairs with the constant **16** and the **shear** stress; $M_e$ pairs with **32** and the **tensile** stress. For pure bending ($T=0$): $T_e=M$ and $M_e=M$.
> - $M_e=\tfrac12(M+T_e)$: the half is the term most often dropped.
> - $M_e\le T_e$ always; $M_e=T_e$ only when $T=0$.
> - When shock and fatigue factors $k_m$ and $k_t$ are given, apply them to $M$ and $T$ before combining: $T_e=\sqrt{(k_mM)^2+(k_tT)^2}$ ([[Shaft Design]], [[Variable Stresses and Fatigue]]).

> [!example] Worked Example 16. Shaft diameter from $T_e$, $M_e$ and the von Mises moment
> A ductile steel shaft ($S_y=250$ MPa, $N=2$) carries a bending moment of 1200 N$\cdot$m and a torque of 1600 N$\cdot$m. Find the diameter by the maximum shear stress theory, and compare with the maximum normal stress and distortion energy theories. *(Board-style, relations of Section 7.3.)*
>
> **Step 1. Equivalent moments.**
> $T_e=\sqrt{1200^2+1600^2}=2000\ \text{N}\cdot\text{m}$
> $M_e=\tfrac12(1200+2000)=1600\ \text{N}\cdot\text{m}$
> $M_{\text{vm}}=\sqrt{1200^2+0.75(1600)^2}=1833\ \text{N}\cdot\text{m}$
>
> **Step 2. Allowable stresses.** $\sigma_{\text{all}}=\dfrac{250}{2}=125$ MPa; $\tau_{\text{all}}=\dfrac{125}{2}=62.5$ MPa
>
> **Step 3. Diameters.**
> Tresca: $d=\sqrt[3]{\dfrac{16(2000\times10^3)}{\pi(62.5)}}=\sqrt[3]{162\,975}=54.6\ \text{mm}$
> Rankine: $d=\sqrt[3]{\dfrac{32(1600\times10^3)}{\pi(125)}}=50.7\ \text{mm}$
> von Mises: $d=\sqrt[3]{\dfrac{32(1833\times10^3)}{\pi(125)}}=53.1\ \text{mm}$
>
> > [!success] Answer
> > $d=54.6$ mm by the maximum shear stress theory ($T_e=2000$ N$\cdot$m), the governing value for a ductile shaft; the von Mises diameter is 53.1 mm and the Rankine diameter 50.7 mm, which is not used for ductile steel.

---

## 8. Self-checks

> [!question]- 1. A thin-walled cylindrical vessel has hoop stress 100 MPa and longitudinal stress 50 MPa on the outer surface. A student says the maximum shear stress is 25 MPa. What is missing?
> > [!success]- Answer
> > The third principal stress, zero on the free outer surface. Ranked as 100, 50, 0, the absolute maximum shear is $\tfrac12(100-0)=50$ MPa. The in-plane value 25 MPa is the radius of the circle through 100 and 50 and is not the largest circle (Section 4).

> [!question]- 2. The principal stresses at a point are $+60$ MPa and $+20$ MPa. What is the Mohr circle's relation to the origin, and what is the largest shear stress?
> > [!success]- Answer
> > The whole circle lies to the right of the origin (it does not contain it). The in-plane radius is 20 MPa, but the absolute maximum shear is $\tfrac12(60-0)=30$ MPa.

> [!question]- 3. A rectangular rosette reads $\varepsilon_a=\varepsilon_c=300\ \mu$ and $\varepsilon_b=300\ \mu$. What is the state of strain?
> > [!success]- Answer
> > $\gamma_{xy}=2(300)-300-300=0$ and $\varepsilon_x=\varepsilon_y=300\ \mu$: an equal biaxial state, Mohr's circle is a point, and the strain is $300\ \mu$ in every direction.

> [!question]- 4. Von Mises predicts yield in pure shear at $0.577S_y$ and Tresca at $0.5S_y$. Which is right for steel, and what does that say about using Tresca?
> > [!success]- Answer
> > Tests on ductile metals fall near the von Mises value (about $0.577S_y$), so Tresca is the conservative theory (its allowable shear stress is lower by the ratio $0.5/0.577$, up to 13.4 %), and the usual choice when a margin is wanted without the extra arithmetic.

> [!question]- 5. In which situation is $\sigma_x=E\varepsilon_x$ correct, and by how much does it fail in a biaxial state of equal stresses?
> > [!success]- Answer
> > Only when $\sigma_y=0$. For equal biaxial stress $\varepsilon=\sigma(1-\nu)/E$, so $\sigma=E\varepsilon/(1-\nu)$; for $\nu=0.3$ the stress is $1/0.7=1.43$ times $E\varepsilon$.

> [!question]- 6. A shaft carries $M$ and $T$. Why is the equivalent bending moment $M_e$ always smaller than the equivalent twisting moment $T_e$, and why are they not interchangeable in one formula?
> > [!success]- Answer
> > $M_e=\tfrac12(M+T_e)\le T_e$ because $M\le T_e$. They belong to different theories and different stresses: $T_e$ goes with the allowable shear stress and the constant 16, $M_e$ with the allowable tensile stress and the constant 32.

---

## Board-Exam Solving Guide (Under 3 Minutes)

The bank's questions on this lesson fall into six types: inclined-plane stresses, principal stresses and Mohr's circle numbers (SI and ksi both appear), absolute shear from three principals, the equivalent moments of a shaft ($M$ and $T$ in N$\cdot$m or in$\cdot$lb), failure theories (theory by material; factor of safety from two principals) and, rarely, strain rosettes. The scan found no rosette or plane-strain card, so Pattern 5 rests on the standard texts.

### Pattern 1. Stress on an inclined plane

**Spot it:** "normal stress on an oblique plane", "plane inclined at $\theta$ with the cross-section", "stress on a plane at 30 degrees", "maximum shear stress in a tension member".

**3-Minute Steps:**
1. Axial bar: $\sigma=P/A$; $\sigma_\theta=\sigma\cos^2\theta$, $\tau_\theta=\tfrac{\sigma}{2}\sin2\theta$ with $\theta$ from the **normal** to the axis.
2. General state: $\sigma_{x'}=\tfrac{\sigma_x+\sigma_y}{2}+\tfrac{\sigma_x-\sigma_y}{2}\cos2\theta+\tau_{xy}\sin2\theta$; $\tau_{x'y'}=-\tfrac{\sigma_x-\sigma_y}{2}\sin2\theta+\tau_{xy}\cos2\theta$.
3. Find the perpendicular plane by $\sigma_{y'}=\sigma_x+\sigma_y-\sigma_{x'}$ as a check.

**Traps and conventions:** $\theta$ measured from the cross-section plane versus from the plane's normal (the plane at 30 degrees from the axis has $\theta=60^\circ$ in $\cos^2\theta$); $2\theta$ in the trig; compressive stresses with their signs; degrees not radians.

**Sanity check:** $|\tau|\le\sigma/2$ for an axial bar, and $\sigma_{x'}+\sigma_{y'}=\sigma_x+\sigma_y$.

### Pattern 2. Principal stresses, maximum shear, Mohr's circle numbers

**Spot it:** "principal stresses", "maximum shear stress", "radius of Mohr's circle", "minimum principal stress", "$\sigma_x$, $\sigma_y$ and a torsional shear of".

**3-Minute Steps:**
1. Centre $C=\tfrac12(\sigma_x+\sigma_y)$; half-difference $D=\tfrac12(\sigma_x-\sigma_y)$.
2. Radius $R=\sqrt{D^2+\tau_{xy}^2}$ (this is $\tau_{\max}$ in plane).
3. $\sigma_1=C+R$, $\sigma_2=C-R$.
4. Angle: $2\theta_p=\arctan2(2\tau_{xy},\ \sigma_x-\sigma_y)$; the planes of maximum shear are $45^\circ$ from it.
5. For a shaft: $\sigma$ is the **net** direct stress (bending $\pm$ axial) and $\tau=16T/\pi d^3$; with $\sigma_y=0$, $R=\tfrac12\sqrt{\sigma^2+4\tau^2}$.

**Traps and conventions:** the radius is $\sqrt{D^2+\tau^2}$, not $D+\tau$; the problem's units may be ksi (keep them, no conversion needed); the quadrant of $2\theta_p$; "minimum principal stress" means the algebraic minimum, so a tensile $\sigma_x$ with a large torque gives a **compressive** $\sigma_2$.

**Sanity check:** $\sigma_1+\sigma_2=\sigma_x+\sigma_y$ and $\sigma_1\sigma_2=\sigma_x\sigma_y-\tau^2$; $R\ge|D|$.

### Pattern 3. Absolute maximum shear stress

**Spot it:** "principal stresses are $+300$, $-500$ and $+450$ kPa", "thin cylinder maximum shear", "triaxial", "absolute maximum".

**3-Minute Steps:**
1. List the three principal stresses with signs, **adding zero** if the state is plane stress.
2. $\tau_{\text{abs}}=\tfrac12(\sigma_{\max}-\sigma_{\min})$.
3. Same-sign in-plane principals: the answer is $\tfrac12$ of the larger one.

**Traps and conventions:** forgetting the zero; the in-plane radius is the answer only when the in-plane principals have opposite signs; mixing absolute value with algebraic order.

**Sanity check:** never smaller than the in-plane radius.

### Pattern 4. Equivalent twisting and bending moments of a shaft

**Spot it:** "equivalent twisting moment", "equivalent bending moment", "shaft subjected to bending moment $M$ and torque $T$", "equivalent bending stress".

**3-Minute Steps:**
1. $T_e=\sqrt{M^2+T^2}$ with $M$ and $T$ in the **same** unit.
2. $M_e=\tfrac12(M+T_e)$.
3. Stress or size: $\tau=16T_e/\pi d^3$ (ductile, with $\tau_{\text{all}}=S_y/2N$); $\sigma=32M_e/\pi d^3$ (brittle).
4. If $k_m$, $k_t$ are given, multiply $M$ and $T$ by them first.
5. Power input: $T=9549\,P_{\text{kW}}/n$ N$\cdot$m, or $63\,025\,\text{hp}/n$ lb$\cdot$in.

**Traps and conventions:** 16 with $T_e$ and shear, 32 with $M_e$ and tension; the half in $M_e$; $M_e\le T_e$; N$\cdot$mm in the stress formula but N$\cdot$m in the moment; the "equivalent bending stress" of a card is $32M_e/\pi d^3$ with $M_e$, not $32M/\pi d^3$.

**Sanity check:** $T_e\ge\max(M,T)$ and $M_e$ lies between $M$ and $T_e$.

### Pattern 5. Strain transformation and rosettes

**Spot it:** "strain gage rosette", "readings at 0, 45 and 90 degrees" (or 0, 60, 120), "principal strains", "in microstrain".

**3-Minute Steps:**
1. 45 degree: $\varepsilon_x=\varepsilon_a$, $\varepsilon_y=\varepsilon_c$, $\gamma_{xy}=2\varepsilon_b-\varepsilon_a-\varepsilon_c$.
2. 60 degree: $\varepsilon_x=\varepsilon_a$, $\varepsilon_y=\tfrac13[2(\varepsilon_b+\varepsilon_c)-\varepsilon_a]$, $\gamma_{xy}=\tfrac{2}{\sqrt3}(\varepsilon_b-\varepsilon_c)$.
3. Circle: centre $\tfrac12(\varepsilon_x+\varepsilon_y)$, radius $\sqrt{\left(\tfrac{\varepsilon_x-\varepsilon_y}{2}\right)^2+\left(\tfrac{\gamma_{xy}}{2}\right)^2}$.
4. Stresses: $\sigma_x=\tfrac{E}{1-\nu^2}(\varepsilon_x+\nu\varepsilon_y)$, $\tau_{xy}=G\gamma_{xy}$, $G=\tfrac{E}{2(1+\nu)}$.

**Traps and conventions:** halving $\gamma$ for the circle; microstrain $\times10^{-6}$; $E$ in the same units as the stress wanted; plane-stress surface so $\varepsilon_z\ne0$.

**Sanity check:** $\varepsilon_x+\varepsilon_y=\varepsilon_1+\varepsilon_2$ and, for the delta rosette, $\varepsilon_a+\varepsilon_b+\varepsilon_c=\tfrac32(\varepsilon_x+\varepsilon_y)$.

### Pattern 6. Failure theories

**Spot it:** "theory of failure for ductile materials", "Rankine", "Guest", "factor of safety against yielding", "principal stresses of 60 and 30 units, yield stress 210".

**3-Minute Steps:**
1. Match theory to material: brittle $\to$ Rankine (maximum normal stress); ductile $\to$ Guest or Tresca (maximum shear) or von Mises (distortion energy); von Mises = octahedral shear = distortion energy.
2. Principal stresses with the third (zero) included.
3. Tresca: $N=S_y/(\sigma_{\max}-\sigma_{\min})$. Von Mises: $\sigma_{\text{vm}}=\sqrt{\sigma_1^2-\sigma_1\sigma_2+\sigma_2^2}$ (or $\sqrt{\sigma^2+3\tau^2}$), $N=S_y/\sigma_{\text{vm}}$. Rankine: $N=S_y/\sigma_1$ (or $S_u/\sigma_1$).
4. Size from a given $N$: Section 7.3.

**Traps and conventions:** if the problem names no theory, **read the material**; the Tresca ranking includes zero (a thin tube with 60 and 30 gives $60-0$, not $60-30$); $\tau_y=S_y/2$ for Tresca but $0.577S_y$ for von Mises; Khurmi's printed distortion-energy formula carries a stray factor of 2 (footnote).

**Sanity check:** $N_{\text{Tresca}}\le N_{\text{von Mises}}\le1.155\,N_{\text{Tresca}}$.

---

## Appendix A. Formula sheet

**Plane-stress transformation** (tension positive, $\theta$ counterclockwise from $x$):

| Quantity | Formula |
|---|---|
| Normal stress | $\sigma_{x'}=\tfrac{\sigma_x+\sigma_y}{2}+\tfrac{\sigma_x-\sigma_y}{2}\cos2\theta+\tau_{xy}\sin2\theta$ |
| Shear stress | $\tau_{x'y'}=-\tfrac{\sigma_x-\sigma_y}{2}\sin2\theta+\tau_{xy}\cos2\theta$ |
| Invariant | $\sigma_x+\sigma_y=\sigma_{x'}+\sigma_{y'}=\sigma_1+\sigma_2$ |
| Axial bar | $\sigma_\theta=\sigma\cos^2\theta$, $\ \tau_\theta=\tfrac{\sigma}{2}\sin2\theta$ |
| Principal angle | $\tan2\theta_p=\dfrac{2\tau_{xy}}{\sigma_x-\sigma_y}$ |
| Principal stresses | $\sigma_{1,2}=\tfrac{\sigma_x+\sigma_y}{2}\pm R$ |
| Mohr's circle | centre $\tfrac{\sigma_x+\sigma_y}{2}$, radius $R=\sqrt{\left(\tfrac{\sigma_x-\sigma_y}{2}\right)^2+\tau_{xy}^2}$ |
| Maximum in-plane shear | $\tau_{\max}=R=\tfrac{\sigma_1-\sigma_2}{2}$ at $\theta_p\pm45^\circ$, with $\sigma=\sigma_{\text{avg}}$ |
| Absolute maximum shear | $\tau_{\text{abs}}=\tfrac12(\sigma_{\max}-\sigma_{\min})$, zero included |

**Strain**

| Quantity | Formula |
|---|---|
| Normal strain | $\varepsilon_{x'}=\tfrac{\varepsilon_x+\varepsilon_y}{2}+\tfrac{\varepsilon_x-\varepsilon_y}{2}\cos2\theta+\tfrac{\gamma_{xy}}{2}\sin2\theta$ |
| Shear strain | $\tfrac{\gamma_{x'y'}}{2}=-\tfrac{\varepsilon_x-\varepsilon_y}{2}\sin2\theta+\tfrac{\gamma_{xy}}{2}\cos2\theta$ |
| Principal strains | $\varepsilon_{1,2}=\tfrac{\varepsilon_x+\varepsilon_y}{2}\pm\sqrt{\left(\tfrac{\varepsilon_x-\varepsilon_y}{2}\right)^2+\left(\tfrac{\gamma_{xy}}{2}\right)^2}$, $\ \tan2\theta_p=\tfrac{\gamma_{xy}}{\varepsilon_x-\varepsilon_y}$ |
| Rosette 45 deg | $\varepsilon_x=\varepsilon_a$, $\varepsilon_y=\varepsilon_c$, $\gamma_{xy}=2\varepsilon_b-\varepsilon_a-\varepsilon_c$ |
| Rosette 60 deg | $\varepsilon_x=\varepsilon_a$, $\varepsilon_y=\tfrac{2(\varepsilon_b+\varepsilon_c)-\varepsilon_a}{3}$, $\gamma_{xy}=\tfrac{2(\varepsilon_b-\varepsilon_c)}{\sqrt3}$ |
| Plane-stress Hooke | $\varepsilon_x=\tfrac{\sigma_x-\nu\sigma_y}{E}$, $\varepsilon_z=-\tfrac{\nu}{E}(\sigma_x+\sigma_y)$, $\gamma_{xy}=\tfrac{\tau_{xy}}{G}$ |
| Inverse | $\sigma_x=\tfrac{E}{1-\nu^2}(\varepsilon_x+\nu\varepsilon_y)$, $\ G=\tfrac{E}{2(1+\nu)}$ |

**Failure criteria** (limit $S_y/N$ for ductile, $S_u/N$ for brittle Rankine):

| Theory | Condition |
|---|---|
| Maximum normal stress (Rankine) | $\sigma_1=S/N$ |
| Maximum shear stress (Guest, Tresca) | $\sigma_{\max}-\sigma_{\min}=S_y/N$; $\ \tau_{\max}=S_y/2N$ |
| Maximum strain (St. Venant) | $\sigma_1-\nu\sigma_2=S_y/N$ |
| Maximum strain energy (Haigh) | $\sigma_1^2+\sigma_2^2-2\nu\sigma_1\sigma_2=(S_y/N)^2$ |
| Distortion energy (von Mises) | $\sigma_1^2-\sigma_1\sigma_2+\sigma_2^2=(S_y/N)^2$; $\ \sqrt{\sigma^2+3\tau^2}=S_y/N$ |

**Shaft, combined bending and torsion:** $\sigma=\tfrac{32M}{\pi d^3}$, $\tau=\tfrac{16T}{\pi d^3}$; $T_e=\sqrt{M^2+T^2}$ ($\tau=16T_e/\pi d^3$); $M_e=\tfrac12(M+T_e)$ ($\sigma=32M_e/\pi d^3$); $M_{\text{vm}}=\sqrt{M^2+\tfrac34T^2}$ ($\sigma=32M_{\text{vm}}/\pi d^3$).

---

## Appendix B. Board traps

1. **$\theta$ and $2\theta$.** The transformation equations use $2\theta$; the angle on Mohr's circle is double the angle on the element.
2. **Which angle $\theta$ is.** For an inclined bar section, $\theta$ is measured from the cross-section plane or from the axis according to the book. $\cos^2\theta$ is correct only when $\theta$ is the angle between the plane's **normal** and the axis.
3. **Radius is $\sqrt{D^2+\tau^2}$**, not the sum of the two.
4. **Quadrant of $2\theta_p$.** Use $\arctan2$ or the sketch; a plain $\arctan$ is wrong when $\sigma_x<\sigma_y$.
5. **Sign of $\tau$ on the circle.** Plot Y with $-\tau_{xy}$; conventions on the vertical axis differ between books, but $\sigma_1$, $\sigma_2$ and $R$ are the same in all of them.
6. **Zero is a principal stress** in plane stress. Absolute maximum shear and Tresca use it.
7. **The in-plane maximum shear is not the absolute maximum** when $\sigma_1$ and $\sigma_2$ share a sign. Khurmi's $\tau_{\max}=\tfrac12\sqrt{\sigma^2+4\tau^2}$ is correct where $\sigma_2$ is negative, as in his examples.
8. **Shear strain is halved on the circle.** The vertical axis of the strain circle is $\gamma/2$.
9. **$\sigma=E\varepsilon$ only in uniaxial stress.** Use $E/(1-\nu^2)$ for a plane-stress surface with two strains.
10. **Rankine for ductile steel is unsafe** in a tension-compression state (Section 7.2); the theory suits brittle materials.
11. **Distortion energy has $-\sigma_1\sigma_2$, not $-2\sigma_1\sigma_2$.** Khurmi's printed Art. 5.14 shows 2 and gives the Tresca value.[^khurmi-vm]
12. **Tresca limit in shear is $S_y/2$**; von Mises is $0.577S_y$ (15.5 % higher).
13. **Equivalent moments.** $T_e$ with 16 and shear, $M_e$ with 32 and tension, and the half in $M_e=\tfrac12(M+T_e)$.

---

## Appendix C. Source index

**Khurmi and Gupta, *A Textbook of Machine Design*, Chapter 5 (printed pages; PDF page = printed page + 13)**

| Printed pages | Content | Used in |
|---|---|---|
| 145 | Art. 5.6 principal stresses and principal planes (definition) | 2.1 |
| 146-147 | Art. 5.7 principal stresses for bi-axial stress, equations (i) to (vi) | 1.2, 2.1, 2.2 |
| 148 | Art. 5.8 application of principal stresses; maximum tensile, compressive and shear stress for shafts | 2.3 |
| 148-149 | Example 5.13 hollow shaft with torque, thrust and bending | Worked Example 3 |
| 149-151 | Example 5.14 stresses at A and B of a loaded shaft | Worked Examples 4 and 7 |
| 151-152 | Example 5.15 overhung crankshaft | Worked Example 5 |
| 152-154 | Arts. 5.9 to 5.14 failure theories | 7.1 |
| 155-156 | Example 5.16 bolt diameter by five theories | Worked Example 13 |
| 157-158 | Example 5.17 shaft diameter by two theories | Worked Example 14 |
| 158-159 | Example 5.18 maximum torque by three theories | Worked Example 15 |
| 160 onward | Art. 5.15 eccentric loading and later articles | not used here (see [[Combined Loadings and Thin-Walled Pressure Vessels]]) |

**Hibbeler, *Mechanics of Materials*, Chapter 9, Stress Transformation, and Chapter 10, Strain Transformation.** Plane-stress transformation equations, principal stresses, maximum in-plane and absolute shear, Mohr's circle, plane strain, strain rosettes, theories of failure: used in Sections 1 and 3 to 7. Cited by chapter only; page and equation numbers were not checked against the book in the cloud.

**Pytel and Singer, *Strength of Materials*.** Stress at a point, Mohr's circle: used in Sections 2 and 3. Cited by chapter only; page numbers were not checked.

**Khurmi and Gupta, Chapter 14 (Shafts).** The equivalent moments of Section 7.3 are derived here from Arts. 5.10 and 5.11; the chapter was not among the sources and no page is cited. Shock and fatigue factors are in [[Shaft Design]].

**Not drawn from a source.** Worked Examples 1, 2, 6, 8, 9, 10, 11, 12 and 16 are board-style problems built on the relations of the section they sit in; their numbers are the pack's own and were recomputed in Python.

[^khurmi-angle]: Khurmi's Fig. 5.15 measures $\theta$ from the direction of $\sigma_2$ and prints the oblique-plane stresses in his eqs. (i) and (ii) in terms of his own sense of $\tau$ and $\theta$; the scan does not allow every sign of eq. (i) to be confirmed. The equations of this pack are the standard ones of Hibbeler Ch. 9. They reproduce Khurmi's principal-stress equations (iv) and (v), the maximum shear (vi), $\tan2\theta=2\tau/(\sigma_1-\sigma_2)$ and the results of Examples 5.13 to 5.15 exactly. *(Khurmi p. 146)*

[^khurmi-vm]: Art. 5.14 prints the distortion-energy condition as $\sigma_{t1}^2+\sigma_{t2}^2-2\sigma_{t1}\sigma_{t2}=(\sigma_{yt}/FS)^2$ and Example 5.16, part 5, uses it to get $d=13.4$ mm. The left side with the factor 2 equals $(\sigma_{t1}-\sigma_{t2})^2$, which is the **Tresca** condition and reproduces the 13.42 mm of part 2. The correct distortion-energy form has the product term once, $\sigma_1^2+\sigma_2^2-\sigma_1\sigma_2$; it gives $\sigma_{\text{vm}}=16\,842/d^2$ and $d=12.98$ mm. Example 5.18, part 3, uses the correct form. *(Khurmi pp. 154 and 156)*

[^khurmi-round]: Khurmi's Example 5.18 results (2118, 1426 and 1647 N$\cdot$m) differ from the exact 2112, 1423 and 1643 N$\cdot$m by at most 0.3 %, because the printed solution rounds $\sigma=162.97$ to 163 MPa and $Z=12\,272$ to 12 273 mm$^3$. The method and the ranking are unchanged. Example 5.17 shows a similar rounding (97.2 mm printed, 97.3 mm exact). *(Khurmi pp. 157-159)*
