---
type: index
generated: topic_web
---

# Topic Web Roadmap

Every topic placed after the topics it needs. Built by `QBank App\tools\topic_web.py` from the `needs:` list in each reading pack and from `QBANK\TOPIC WEB.md` (topics with no pack yet). Do not edit by hand: change a pack's `needs:` and run the program again.

Level 0 needs nothing in the vault. A topic's level is one more than the highest level among the topics it needs, so anything on one level can be read once the levels above it are done. By board group: [[MESL Topic Web]] · [[PIPE Topic Web]] · [[MDSP Topic Web]].

Placed: 376 topics (210 with a pack, 79 planned, 87 optional). Packs not placed yet (no `needs:`): 0.

## Next to write

Planned required topics whose needs all have packs:

- **Matrix Algebra, Determinants, Eigenvalues, and Linear Systems** (Advanced Mathematics for ME)
- **Number Systems, Binary Arithmetic, Boolean Algebra, and Flowcharting** (Computer Fundamentals and Programming)
- **Algebraic Word Problems and Rate-Mixture-Clock Modeling** (General Mathematics)
- **Logarithms, Exponents, Binomial Theorem, and Number Theory** (General Mathematics)
- **Transcendental Functions - Trigonometric, Exponential, Logarithmic, and Hyperbolic Derivatives** (Calculus 1)
- **Gas Laws, Non-Ideal Gas Chemistry, and Solution Concentrations (Molarity, Molality, Normality)** (Chemistry for Engineers)
- **Combinatorics - Permutations, Combinations, and Counting Principles** (Engineering Data Analysis)
- **Engineering Contracts, Government Procurement (RA 9184), and Professional Liability** (ME Laws, Ethics, Codes and Standards)
- **Philippine Mechanical Code Technical Rules and Environmental Statutes (RA 8749, RA 9275, RA 9003)** (ME Laws, Ethics, Codes and Standards)
- **DC Network Theorems, Kirchhoff's Laws, Capacitors, Inductors, and Magnetic Circuits** (Basic Electrical Engineering)

## Level 0

| Topic | Course | Group | Needs | Pack |
|---|---|---|---|---|
| [[Limits and Continuity]] | Calculus 1 | MESL | nothing | yes |
| [[Matter, Atomic Structure, Periodicity, and Chemical Bonding]] | Chemistry for Engineers | MESL | nothing | yes |
| [[Computer fundamentals]] | Computer Fundamentals and Programming | MESL | nothing | yes |
| [[Foundations of Engineering Management]] | Engineering Management | MESL | nothing | yes |
| [[Algebra and Equations]] | General Mathematics | MESL | nothing | yes |
| [[ME laws, codes & professional practice]] | ME Laws, Ethics, Codes and Standards | MESL | nothing | yes |
| [[Introduction, Systems, and Basic Concepts]] | Thermodynamics 1 | PIPE | nothing | yes |

## Level 1

| Topic | Course | Group | Needs | Pack |
|---|---|---|---|---|
| Matrix Algebra, Determinants, Eigenvalues, and Linear Systems | Advanced Mathematics for ME | MESL | [[Algebra and Equations]] | planned |
| [[Differentiation Fundamentals and Techniques]] | Calculus 1 | MESL | [[Limits and Continuity]] | yes |
| [[Chemical Equations, Stoichiometry, Gases, and Solutions]] | Chemistry for Engineers | MESL | [[Matter, Atomic Structure, Periodicity, and Chemical Bonding]], [[Algebra and Equations]] | yes |
| [[Hydrocarbons, Engineering Materials, and Fuels]] | Chemistry for Engineers | MESL | [[Matter, Atomic Structure, Periodicity, and Chemical Bonding]] | yes |
| [[Nuclear Chemistry and Radiochemistry]] | Chemistry for Engineers | MESL | [[Matter, Atomic Structure, Periodicity, and Chemical Bonding]], [[Algebra and Equations]] | yes |
| Number Systems, Binary Arithmetic, Boolean Algebra, and Flowcharting | Computer Fundamentals and Programming | MESL | [[Computer fundamentals]], [[Algebra and Equations]] | planned |
| [[Programming, data structures & engineering computing]] | Computer Fundamentals and Programming | MESL | [[Computer fundamentals]], [[Algebra and Equations]] | yes |
| [[Organizing, Staffing and Leading]] | Engineering Management | MESL | [[Foundations of Engineering Management]] | yes |
| Algebraic Word Problems and Rate-Mixture-Clock Modeling | General Mathematics | MESL | [[Algebra and Equations]] | planned |
| Logarithms, Exponents, Binomial Theorem, and Number Theory | General Mathematics | MESL | [[Algebra and Equations]] | planned |
| [[Plane and Spherical Trigonometry]] | General Mathematics | MESL | [[Algebra and Equations]] | yes |
| [[Sequences, Series, and Progressions]] | General Mathematics | MESL | [[Algebra and Equations]] | yes |
| [[RA 8495, contracts & international codes]] | ME Laws, Ethics, Codes and Standards | MESL | [[ME laws, codes & professional practice]] | yes |
| [[Units, Dimensions, Conversions, and Measurement]] | Physics for Engineers | MESL | [[Algebra and Equations]] | yes |
| [[Fluid Properties and Fundamentals]] | Fluid Mechanics | PIPE | [[Introduction, Systems, and Basic Concepts]] | yes |
| [[Temperature and the Zeroth Law]] | Thermodynamics 1 | PIPE | [[Introduction, Systems, and Basic Concepts]] | yes |

## Level 2

| Topic | Course | Group | Needs | Pack |
|---|---|---|---|---|
| [[Advanced math- matrices, vectors & complex numbers]] | Advanced Mathematics for ME | MESL | [[Algebra and Equations]], [[Plane and Spherical Trigonometry]] | yes |
| [[Electrical fundamentals & circuits]] | Basic Electrical Engineering | MESL | [[Algebra and Equations]], [[Units, Dimensions, Conversions, and Measurement]] | yes |
| [[OSH legislation, HIRAC & industrial hygiene]] | Basic Occupational Safety and Health | MESL | [[ME laws, codes & professional practice]], [[Chemical Equations, Stoichiometry, Gases, and Solutions]] | yes |
| [[Curve Sketching, Rates and Optimization]] | Calculus 1 | MESL | [[Differentiation Fundamentals and Techniques]] | yes |
| [[Differential Geometry of Plane Curves and Foundational Theorems]] | Calculus 1 | MESL | [[Differentiation Fundamentals and Techniques]] | yes |
| [[Differentials, Newton-Raphson and Indeterminate Forms]] | Calculus 1 | MESL | [[Differentiation Fundamentals and Techniques]] | yes |
| [[Partial Differentiation]] | Calculus 1 | MESL | [[Differentiation Fundamentals and Techniques]] | yes |
| Transcendental Functions - Trigonometric, Exponential, Logarithmic, and Hyperbolic Derivatives | Calculus 1 | MESL | [[Differentiation Fundamentals and Techniques]], [[Plane and Spherical Trigonometry]] | planned |
| [[Energy, Thermochemistry, and Chemical Thermodynamics]] | Chemistry for Engineers | MESL | [[Chemical Equations, Stoichiometry, Gases, and Solutions]] | yes |
| Gas Laws, Non-Ideal Gas Chemistry, and Solution Concentrations (Molarity, Molality, Normality) | Chemistry for Engineers | MESL | [[Chemical Equations, Stoichiometry, Gases, and Solutions]] | planned |
| Polymer Chemistry, Lubricants, and Industrial Surfactants (optional) | Chemistry for Engineers | MESL | [[Hydrocarbons, Engineering Materials, and Fuels]] | optional |
| Scientific Python, MATLAB, and Engineering Simulation Workflows (optional) | Computer Fundamentals and Programming | MESL | [[Programming, data structures & engineering computing]] | optional |
| Combinatorics - Permutations, Combinations, and Counting Principles | Engineering Data Analysis | MESL | [[Algebra and Equations]], [[Sequences, Series, and Progressions]] | planned |
| [[Probability & statistics]] | Engineering Data Analysis | MESL | [[Algebra and Equations]], [[Sequences, Series, and Progressions]] | yes |
| [[Time Value of Money, Interest and Cash Flow Equivalence]] | Engineering Economics | MESL | [[Algebra and Equations]], [[Sequences, Series, and Progressions]] | yes |
| [[Analytic Geometry]] | General Mathematics | MESL | [[Algebra and Equations]], [[Plane and Spherical Trigonometry]] | yes |
| Cryptography, Modular Number Theory, and Error-Correcting Codes (optional) | General Mathematics | MESL | Logarithms, Exponents, Binomial Theorem, and Number Theory | optional |
| [[Plane and Solid Geometry (Mensuration)]] | General Mathematics | MESL | [[Algebra and Equations]], [[Plane and Spherical Trigonometry]] | yes |
| Engineering Contracts, Government Procurement (RA 9184), and Professional Liability | ME Laws, Ethics, Codes and Standards | MESL | [[RA 8495, contracts & international codes]] | planned |
| Philippine Mechanical Code Technical Rules and Environmental Statutes (RA 8749, RA 9275, RA 9003) | ME Laws, Ethics, Codes and Standards | MESL | [[RA 8495, contracts & international codes]] | planned |
| [[Vectors and Kinematics]] | Physics for Engineers | MESL | [[Units, Dimensions, Conversions, and Measurement]], [[Plane and Spherical Trigonometry]], [[Differentiation Fundamentals and Techniques]] | yes |
| [[Dimensional Analysis and Similitude]] | Fluid Mechanics | PIPE | [[Fluid Properties and Fundamentals]] | yes |
| [[Properties of Pure Compressible Substances]] | Thermodynamics 1 | PIPE | [[Temperature and the Zeroth Law]] | yes |

## Level 3

| Topic | Course | Group | Needs | Pack |
|---|---|---|---|---|
| [[Engineering drawing & standards]] | Engineering Drawing | MDSP | [[Plane and Solid Geometry (Mensuration)]] | yes |
| [[Mechanisms, Linkages and Mobility]] | Machine Elements | MDSP | [[Vectors and Kinematics]], [[Plane and Solid Geometry (Mensuration)]] | yes |
| [[Atomic Structure, Bonding and Crystallography]] | Materials Science and Engineering | MDSP | [[Matter, Atomic Structure, Periodicity, and Chemical Bonding]], [[Plane and Solid Geometry (Mensuration)]] | yes |
| DC Network Theorems, Kirchhoff's Laws, Capacitors, Inductors, and Magnetic Circuits | Basic Electrical Engineering | MESL | [[Electrical fundamentals & circuits]] | planned |
| [[Electronics & instrumentation devices]] | Basic Electronics | MESL | [[Electrical fundamentals & circuits]] | yes |
| Semiconductor Diodes, Rectifiers, Power Supplies, and Transistors (BJT and FET) | Basic Electronics | MESL | [[Electrical fundamentals & circuits]] | planned |
| Automatic Differentiation and Sensitivity Analysis in Engineering (optional) | Calculus 1 | MESL | [[Partial Differentiation]], [[Differentials, Newton-Raphson and Indeterminate Forms]] | optional |
| Calculus of Variations and the Brachistochrone Problem (optional) | Calculus 1 | MESL | [[Curve Sketching, Rates and Optimization]] | optional |
| [[Foundations of Integration]] | Calculus 2 | MESL | [[Differentiation Fundamentals and Techniques]], [[Differentials, Newton-Raphson and Indeterminate Forms]] | yes |
| [[Chemical Kinetics, Equilibrium, and Acid-Base Chemistry]] | Chemistry for Engineers | MESL | [[Chemical Equations, Stoichiometry, Gases, and Solutions]], [[Energy, Thermochemistry, and Chemical Thermodynamics]] | yes |
| Annuities, Perpetuities, Capitalized Cost, and Bond Valuation | Engineering Economics | MESL | [[Time Value of Money, Interest and Cash Flow Equivalence]] | planned |
| [[Evaluating Engineering Alternatives]] | Engineering Economics | MESL | [[Time Value of Money, Interest and Cash Flow Equivalence]] | yes |
| Engineering Microeconomics - Supply, Demand, Market Structures, and Business Organizations | Engineering Management | MESL | [[Foundations of Engineering Management]], [[Time Value of Money, Interest and Cash Flow Equivalence]] | planned |
| Conic Sections and General Second-Degree Curves | General Mathematics | MESL | [[Analytic Geometry]] | planned |
| Non-Euclidean Geometry and Projective Transformations (optional) | General Mathematics | MESL | [[Plane and Solid Geometry (Mensuration)]], [[Analytic Geometry]] | optional |
| Forensic Engineering, Expert Witness Practice, and Failure Investigation Ethics (optional) | ME Laws, Ethics, Codes and Standards | MESL | Engineering Contracts, Government Procurement (RA 9184), and Professional Liability | optional |
| Patent Law, Trade Secrets, and Engineering Intellectual Property Strategy (optional) | ME Laws, Ethics, Codes and Standards | MESL | Engineering Contracts, Government Procurement (RA 9184), and Professional Liability | optional |
| [[Newton's Laws of Motion and Particle Dynamics]] | Physics for Engineers | MESL | [[Vectors and Kinematics]] | yes |
| [[Force Vectors and Particle Equilibrium]] | Statics of Rigid Bodies | MESL | [[Vectors and Kinematics]], [[Plane and Spherical Trigonometry]] | yes |
| [[Equations of State; Ideal and Real Gases]] | Thermodynamics 1 | PIPE | [[Properties of Pure Compressible Substances]] | yes |

## Level 4

| Topic | Course | Group | Needs | Pack |
|---|---|---|---|---|
| [[2D CAD fundamentals]] | Computer-Aided Drafting | MDSP | [[Engineering drawing & standards]] | yes |
| [[Projections, sections & working drawings]] | Engineering Drawing | MDSP | [[Engineering drawing & standards]] | yes |
| [[Imperfections and Diffusion in Solids]] | Materials Science and Engineering | MDSP | [[Atomic Structure, Bonding and Crystallography]], [[Energy, Thermochemistry, and Chemical Thermodynamics]] | yes |
| [[Mechatronic architecture & interfacing]] | Mechatronics Engineering | MDSP | [[Electronics & instrumentation devices]], [[Programming, data structures & engineering computing]] | yes |
| [[Hand tools & bench work]] | Workshop Theory and Practice | MDSP | [[Engineering drawing & standards]] | yes |
| Single-Phase and Balanced Three-Phase AC Circuits, Phasors, and Power Factor | Basic Electrical Engineering | MESL | DC Network Theorems, Kirchhoff's Laws, Capacitors, Inductors, and Magnetic Circuits, [[Plane and Spherical Trigonometry]] | planned |
| Operational Amplifiers, Thyristors (SCR and TRIAC), and Digital Logic Gates | Basic Electronics | MESL | Semiconductor Diodes, Rectifiers, Power Supplies, and Transistors (BJT and FET) | planned |
| Printed Circuit Board Layout, EMI Shielding, and Sensor Wiring Noise (optional) | Basic Electronics | MESL | [[Electronics & instrumentation devices]] | optional |
| [[Parametric and Polar Calculus]] | Calculus 2 | MESL | [[Differentiation Fundamentals and Techniques]], [[Foundations of Integration]] | yes |
| [[Sequences and Infinite Series]] | Calculus 2 | MESL | [[Limits and Continuity]], [[Differentials, Newton-Raphson and Indeterminate Forms]], [[Foundations of Integration]] | yes |
| [[Techniques of Integration]] | Calculus 2 | MESL | [[Foundations of Integration]] | yes |
| [[Electrochemistry and Corrosion]] | Chemistry for Engineers | MESL | [[Chemical Kinetics, Equilibrium, and Acid-Base Chemistry]] | yes |
| [[Water and Environmental Chemistry]] | Chemistry for Engineers | MESL | [[Chemical Kinetics, Equilibrium, and Acid-Base Chemistry]] | yes |
| [[ODE Fundamentals and Qualitative Analysis]] | Differential Equations | MESL | [[Differentiation Fundamentals and Techniques]], [[Foundations of Integration]] | yes |
| [[Kinematics of particles]] | Dynamics of Rigid Bodies | MESL | [[Vectors and Kinematics]], [[Differentiation Fundamentals and Techniques]], [[Foundations of Integration]] | yes |
| Random Variables and Discrete-Continuous Probability Distributions | Engineering Data Analysis | MESL | [[Probability & statistics]], [[Foundations of Integration]] | planned |
| [[Statistical inference, regression & DOE]] | Engineering Data Analysis | MESL | [[Probability & statistics]], [[Foundations of Integration]] | yes |
| [[Depreciation, Depletion and Taxes]] | Engineering Economics | MESL | [[Evaluating Engineering Alternatives]] | yes |
| [[Decision Making and Planning]] | Engineering Management | MESL | [[Foundations of Engineering Management]], [[Evaluating Engineering Alternatives]] | yes |
| [[Oscillations, Mechanical Waves, and Sound]] | Physics for Engineers | MESL | [[Newton's Laws of Motion and Particle Dynamics]], [[Plane and Spherical Trigonometry]] | yes |
| [[Work, Energy, Power, and Linear Momentum]] | Physics for Engineers | MESL | [[Newton's Laws of Motion and Particle Dynamics]], [[Foundations of Integration]] | yes |
| [[Force System Resultants]] | Statics of Rigid Bodies | MESL | [[Force Vectors and Particle Equilibrium]] | yes |
| [[Fluid Statics]] | Fluid Mechanics | PIPE | [[Fluid Properties and Fundamentals]], [[Foundations of Integration]] | yes |
| [[Energy, Work, Heat, and the First Law for Closed Systems]] | Thermodynamics 1 | PIPE | [[Properties of Pure Compressible Substances]], [[Equations of State; Ideal and Real Gases]], [[Foundations of Integration]] | yes |

## Level 5

| Topic | Course | Group | Needs | Pack |
|---|---|---|---|---|
| [[3D parametric & assembly modeling]] | Computer-Aided Drafting | MDSP | [[Projections, sections & working drawings]], [[2D CAD fundamentals]] | yes |
| Descriptive Geometry, Intersections, and Sheet-Metal Developments | Engineering Drawing | MDSP | [[Projections, sections & working drawings]] | planned |
| Dimensioning Conventions, Welding-Fastener Symbols, and Assembly Working Drawings | Engineering Drawing | MDSP | [[Projections, sections & working drawings]] | planned |
| Industrial Design Sketching, Exploded Technical Illustrations, and Patent Drawings (optional) | Engineering Drawing | MDSP | [[Projections, sections & working drawings]] | optional |
| [[Position, Velocity and Acceleration Analysis]] | Machine Elements | MDSP | [[Mechanisms, Linkages and Mobility]], [[Kinematics of particles]] | yes |
| [[Measuring tools & metrology]] | Machine Shop Theory | MDSP | [[Hand tools & bench work]], [[Units, Dimensions, Conversions, and Measurement]] | yes |
| [[Digital logic, microcontrollers & PLCs]] | Mechatronics Engineering | MDSP | [[Mechatronic architecture & interfacing]] | yes |
| [[Sensors, encoders & signal conditioning]] | Mechatronics Engineering | MDSP | [[Mechatronic architecture & interfacing]] | yes |
| Bench Layout, Marking Out, Hand Threading (Taps and Dies), and Precision Fitting | Workshop Theory and Practice | MDSP | [[Hand tools & bench work]], [[Units, Dimensions, Conversions, and Measurement]] | planned |
| Rigging Hardware, Slings, Hoist Signals, and Heavy Shop Handling (optional) | Workshop Theory and Practice | MDSP | [[Hand tools & bench work]], [[Force Vectors and Particle Equilibrium]] | optional |
| Workshop Joining, Sheet-Metal Benchwork, Blacksmithing, and Patternmaking | Workshop Theory and Practice | MDSP | [[Hand tools & bench work]] | planned |
| Complex Numbers, Analytic Functions, and Residue Calculus | Advanced Mathematics for ME | MESL | [[Plane and Spherical Trigonometry]], [[Techniques of Integration]] | planned |
| Numerical Methods for Roots, Linear Systems, Interpolation, and Quadrature | Advanced Mathematics for ME | MESL | Matrix Algebra, Determinants, Eigenvalues, and Linear Systems, [[Differentials, Newton-Raphson and Indeterminate Forms]], [[Techniques of Integration]] | planned |
| Electrical Grounding, Arc-Flash Hazards, and Overcurrent Protection Basics (optional) | Basic Electrical Engineering | MESL | Single-Phase and Balanced Three-Phase AC Circuits, Phasors, and Power Factor | optional |
| Harmonics, Power Quality, and Non-Linear Industrial Loads (optional) | Basic Electrical Engineering | MESL | Single-Phase and Balanced Three-Phase AC Circuits, Phasors, and Power Factor | optional |
| Switched-Mode Power Supplies and Inverter Topologies (optional) | Basic Electronics | MESL | Operational Amplifiers, Thyristors (SCR and TRIAC), and Digital Logic Gates | optional |
| [[Fire protection & industrial safety]] | Basic Occupational Safety and Health | MESL | [[OSH legislation, HIRAC & industrial hygiene]], [[Energy, Thermochemistry, and Chemical Thermodynamics]], [[Fluid Statics]], [[Hand tools & bench work]] | yes |
| Workplace Safety, Machine Guarding, Lockout-Tagout (LOTO), and Confined Spaces | Basic Occupational Safety and Health | MESL | [[OSH legislation, HIRAC & industrial hygiene]], [[Hand tools & bench work]] | planned |
| [[Applications of Integration]] | Calculus 2 | MESL | [[Foundations of Integration]], [[Techniques of Integration]] | yes |
| Elliptic Integrals and Nonelementary Engineering Functions (optional) | Calculus 2 | MESL | [[Techniques of Integration]], [[Sequences and Infinite Series]] | optional |
| Fractional Calculus and Memory-Dependent Viscoelastic Models (optional) | Calculus 2 | MESL | [[Techniques of Integration]], [[Sequences and Infinite Series]] | optional |
| Battery Chemistry, Fuel Cells, and Solid-State Electrolytes (optional) | Chemistry for Engineers | MESL | [[Electrochemistry and Corrosion]] | optional |
| Machine Learning and Surrogate Modeling for Mechanical Systems (optional) | Computer Fundamentals and Programming | MESL | [[Programming, data structures & engineering computing]], [[Statistical inference, regression & DOE]] | optional |
| Single-Phase and Three-Phase Transformers - Equivalent Circuits, Regulation, and Efficiency | DC and AC Machinery | MESL | Single-Phase and Balanced Three-Phase AC Circuits, Phasors, and Power Factor | planned |
| [[First-Order ODEs]] | Differential Equations | MESL | [[ODE Fundamentals and Qualitative Analysis]], [[Techniques of Integration]], [[Partial Differentiation]] | yes |
| Formation of ODEs by Elimination of Arbitrary Constants and Orthogonal Trajectories | Differential Equations | MESL | [[ODE Fundamentals and Qualitative Analysis]] | planned |
| [[Numerical Methods for ODEs]] | Differential Equations | MESL | [[ODE Fundamentals and Qualitative Analysis]], [[Differentials, Newton-Raphson and Indeterminate Forms]] | yes |
| [[Kinetics, work-energy & momentum]] | Dynamics of Rigid Bodies | MESL | [[Kinematics of particles]], [[Newton's Laws of Motion and Particle Dynamics]], [[Work, Energy, Power, and Linear Momentum]] | yes |
| Particle Kinetics - Work, Energy, Power, and Conservation | Dynamics of Rigid Bodies | MESL | [[Kinematics of particles]], [[Work, Energy, Power, and Linear Momentum]] | planned |
| Bayesian Inference, Markov Chains, and Monte Carlo Simulation (optional) | Engineering Data Analysis | MESL | Random Variables and Discrete-Continuous Probability Distributions, [[Statistical inference, regression & DOE]] | optional |
| Weibull Reliability Modeling and Survival Analysis of Machine Parts (optional) | Engineering Data Analysis | MESL | [[Statistical inference, regression & DOE]] | optional |
| [[Financial Accounting and Capital Financing]] | Engineering Economics | MESL | [[Time Value of Money, Interest and Cash Flow Equivalence]], [[Depreciation, Depletion and Taxes]] | yes |
| [[Replacement, Breakeven and Risk]] | Engineering Economics | MESL | [[Evaluating Engineering Alternatives]], [[Depreciation, Depletion and Taxes]] | yes |
| [[Controlling and Project Management]] | Engineering Management | MESL | [[Decision Making and Planning]], [[Organizing, Staffing and Leading]] | yes |
| Acoustics, Noise Propagation, and Architectural Sound Attenuation (optional) | Physics for Engineers | MESL | [[Oscillations, Mechanical Waves, and Sound]] | optional |
| Electrostatics, Electric Fields, Capacitance, and Direct-Current Physics | Physics for Engineers | MESL | [[Work, Energy, Power, and Linear Momentum]], [[Foundations of Integration]] | planned |
| Geometric and Physical Optics, Wave Interference, and Modern Physics | Physics for Engineers | MESL | [[Oscillations, Mechanical Waves, and Sound]] | planned |
| [[Heat, Kinetic Theory, and Thermodynamics (Physics Level)]] | Physics for Engineers | MESL | [[Work, Energy, Power, and Linear Momentum]] | yes |
| [[Rotational Motion, Static Equilibrium, Elasticity, and Gravitation]] | Physics for Engineers | MESL | [[Work, Energy, Power, and Linear Momentum]] | yes |
| [[Equilibrium of Rigid Bodies]] | Statics of Rigid Bodies | MESL | [[Force System Resultants]] | yes |
| [[Fuels and Their Properties]] | Combustion Engineering | PIPE | [[Hydrocarbons, Engineering Materials, and Fuels]], [[Equations of State; Ideal and Real Gases]], [[Energy, Work, Heat, and the First Law for Closed Systems]] | yes |
| [[First Law for Open Systems (Control Volumes)]] | Thermodynamics 1 | PIPE | [[Energy, Work, Heat, and the First Law for Closed Systems]] | yes |

## Level 6

| Topic | Course | Group | Needs | Pack |
|---|---|---|---|---|
| Production Drawing Generation, Bill of Materials (BOM), and PDM Revision Control | Computer-Aided Drafting | MDSP | [[3D parametric & assembly modeling]], Dimensioning Conventions, Welding-Fastener Symbols, and Assembly Working Drawings | planned |
| Piping Isometrics, P&ID Drafting Symbols, and Plant Layout Drawings (optional) | Engineering Drawing | MDSP | Dimensioning Conventions, Welding-Fastener Symbols, and Assembly Working Drawings | optional |
| [[Cams and Followers]] | Machine Elements | MDSP | [[Position, Velocity and Acceleration Analysis]], [[Differentiation Fundamentals and Techniques]] | yes |
| [[Gears and Gear Trains]] | Machine Elements | MDSP | [[Position, Velocity and Acceleration Analysis]], [[Rotational Motion, Static Equilibrium, Elasticity, and Gravitation]] | yes |
| Kinematic Synthesis of Four-Bar Linkages and Compliant Mechanisms (optional) | Machine Elements | MDSP | [[Position, Velocity and Acceleration Analysis]] | optional |
| [[Tolerances, fits & standards]] | Machine Shop Theory | MDSP | [[Measuring tools & metrology]] | yes |
| CAN Bus, Industrial Ethernet, and Real-Time Embedded RTOS Control (optional) | Mechatronics Engineering | MDSP | [[Digital logic, microcontrollers & PLCs]] | optional |
| Tool Sharpening, Drill-Point Grinding, and Hand-Tool Restoration (optional) | Workshop Theory and Practice | MDSP | Bench Layout, Marking Out, Hand Threading (Taps and Dies), and Precision Fitting | optional |
| Ergonomics, Human Factors Engineering, and Biomechanical Load Limits (optional) | Basic Occupational Safety and Health | MESL | [[OSH legislation, HIRAC & industrial hygiene]], [[Equilibrium of Rigid Bodies]] | optional |
| Process Safety Management (PSM), HAZOP, and Dust-Vapor Explosion Prevention (optional) | Basic Occupational Safety and Health | MESL | [[Fire protection & industrial safety]], Workplace Safety, Machine Guarding, Lockout-Tagout (LOTO), and Confined Spaces | optional |
| Engineering Applications of Integration - Work, Fluid Force, Moments, and Pappus-Guldinus | Calculus 2 | MESL | [[Applications of Integration]] | planned |
| [[Multiple Integrals]] | Calculus 2 | MESL | [[Partial Differentiation]], [[Applications of Integration]] | yes |
| [[DC & AC machinery]] | DC and AC Machinery | MESL | [[Electrical fundamentals & circuits]], [[Rotational Motion, Static Equilibrium, Elasticity, and Gravitation]] | yes |
| [[Applications of First-Order ODEs]] | Differential Equations | MESL | [[First-Order ODEs]] | yes |
| [[Higher-Order Linear ODEs]] | Differential Equations | MESL | [[First-Order ODEs]] | yes |
| Linear and Angular Impulse, Momentum, and Impact (Coefficient of Restitution) | Dynamics of Rigid Bodies | MESL | Particle Kinetics - Work, Energy, Power, and Conservation | planned |
| Planar Kinematics of Rigid Bodies - Instantaneous Centers and Relative Motion | Dynamics of Rigid Bodies | MESL | [[Kinematics of particles]], [[Rotational Motion, Static Equilibrium, Elasticity, and Gravitation]] | planned |
| Project Finance, Power Purchase Agreements (PPAs), and Infrastructure Valuation (optional) | Engineering Economics | MESL | [[Financial Accounting and Capital Financing]], [[Replacement, Breakeven and Risk]] | optional |
| Real Options Valuation and Monte Carlo Risk Analysis in Capital Budgeting (optional) | Engineering Economics | MESL | [[Replacement, Breakeven and Risk]], [[Probability & statistics]] | optional |
| [[Managing Engineering Operations and Innovation]] | Engineering Management | MESL | [[Controlling and Project Management]] | yes |
| Project Scheduling (CPM and PERT), Operations, and Inventory Control (EOQ) | Engineering Management | MESL | [[Controlling and Project Management]], [[Probability & statistics]] | planned |
| [[Fluid Mechanics (Physics Level)]] | Physics for Engineers | MESL | [[Rotational Motion, Static Equilibrium, Elasticity, and Gravitation]] | yes |
| Laser Physics, Photonics, and Optical Metrology Principles (optional) | Physics for Engineers | MESL | Geometric and Physical Optics, Wave Interference, and Modern Physics | optional |
| Magnetism, Electromagnetic Induction, and Maxwell's Equations | Physics for Engineers | MESL | Electrostatics, Electric Fields, Capacitance, and Direct-Current Physics | planned |
| [[Dry Friction and Applications]] | Statics of Rigid Bodies | MESL | [[Equilibrium of Rigid Bodies]] | yes |
| [[Internal Forces, Beams, and Cables]] | Statics of Rigid Bodies | MESL | [[Equilibrium of Rigid Bodies]], [[Foundations of Integration]] | yes |
| [[Principle of Virtual Work and Stability]] | Statics of Rigid Bodies | MESL | [[Equilibrium of Rigid Bodies]], [[Differentials, Newton-Raphson and Indeterminate Forms]] | yes |
| [[Structural Analysis (Trusses, Frames, and Machines)]] | Statics of Rigid Bodies | MESL | [[Equilibrium of Rigid Bodies]] | yes |
| [[Combustion and Flue Gas Analysis]] | Combustion Engineering | PIPE | [[Fuels and Their Properties]], [[Chemical Equations, Stoichiometry, Gases, and Solutions]], [[First Law for Open Systems (Control Volumes)]] | yes |
| Thermochemistry of Reacting Systems, Heating Values, and Adiabatic Flame Temperature | Combustion Engineering | PIPE | [[Fuels and Their Properties]], [[Energy, Thermochemistry, and Chemical Thermodynamics]], [[First Law for Open Systems (Control Volumes)]] | planned |
| [[Fluid Kinematics, Bernoulli, Energy and Momentum]] | Fluid Mechanics | PIPE | [[Fluid Statics]], [[First Law for Open Systems (Control Volumes)]], [[Partial Differentiation]] | yes |
| Steady-State Conduction and Thermal Resistance Networks | Heat Transfer | PIPE | [[Energy, Work, Heat, and the First Law for Closed Systems]], [[First-Order ODEs]] | planned |
| [[The Second Law of Thermodynamics]] | Thermodynamics 1 | PIPE | [[First Law for Open Systems (Control Volumes)]] | yes |

## Level 7

| Topic | Course | Group | Needs | Pack |
|---|---|---|---|---|
| [[Specialized CAD & GD&T]] | Computer-Aided Drafting | MDSP | [[3D parametric & assembly modeling]], [[Tolerances, fits & standards]] | yes |
| Epicyclic (Planetary) Gear Trains, Differentials, and Intermittent Mechanisms | Machine Elements | MDSP | [[Gears and Gear Trains]] | planned |
| Coordinate Measuring Machines (CMM), Optical Comparators, and Laser Interferometry (optional) | Machine Shop Theory | MDSP | [[Measuring tools & metrology]], [[Tolerances, fits & standards]] | optional |
| [[Stress, Strain and Mechanical Properties]] | Mechanics of Deformable Bodies | MDSP | [[Equilibrium of Rigid Bodies]], [[Internal Forces, Beams, and Cables]] | yes |
| [[Actuators, power electronics & drives]] | Mechatronics Engineering | MDSP | [[DC & AC machinery]], [[Electronics & instrumentation devices]] | yes |
| [[Fourier analysis, PDEs & numerical methods]] | Advanced Mathematics for ME | MESL | [[Higher-Order Linear ODEs]], [[Advanced math- matrices, vectors & complex numbers]] | yes |
| Vector Calculus - Gradient, Divergence, Curl, and Line-Surface Integrals | Advanced Mathematics for ME | MESL | [[Partial Differentiation]], [[Multiple Integrals]], [[Vectors and Kinematics]] | planned |
| [[Power transmission & distribution]] | DC and AC Machinery | MESL | [[DC & AC machinery]] | yes |
| Three-Phase Induction and Synchronous Machines, Motor Starting, and Selection | DC and AC Machinery | MESL | [[DC & AC machinery]], Single-Phase and Three-Phase Transformers - Equivalent Circuits, Regulation, and Efficiency | planned |
| [[Applications of Higher-Order ODEs]] | Differential Equations | MESL | [[Higher-Order Linear ODEs]] | yes |
| [[Laplace Transforms]] | Differential Equations | MESL | [[Techniques of Integration]], [[Higher-Order Linear ODEs]] | yes |
| [[Series Solutions and Special Functions]] | Differential Equations | MESL | [[Sequences and Infinite Series]], [[Higher-Order Linear ODEs]] | yes |
| [[Systems of ODEs]] | Differential Equations | MESL | [[Higher-Order Linear ODEs]] | yes |
| Lean Six Sigma, Theory of Constraints, and Kaizen Shop-Floor Systems (optional) | Engineering Management | MESL | [[Managing Engineering Operations and Innovation]] | optional |
| Supply Chain Resilience, ERP Systems, and Engineering Maintenance Economics (optional) | Engineering Management | MESL | Project Scheduling (CPM and PERT), Operations, and Inventory Control (EOQ) | optional |
| Catenary Suspension Cables, Arch Thrust Lines, and Tensegrity Structures (optional) | Statics of Rigid Bodies | MESL | [[Internal Forces, Beams, and Cables]], [[Principle of Virtual Work and Stability]] | optional |
| [[Centroids, Center of Gravity, and Moments of Inertia]] | Statics of Rigid Bodies | MESL | [[Applications of Integration]], [[Multiple Integrals]], [[Force System Resultants]] | yes |
| Graphic Statics and Funicular Polygon Structural Design (optional) | Statics of Rigid Bodies | MESL | [[Structural Analysis (Trusses, Frames, and Machines)]] | optional |
| Shear and Bending Moment Diagrams for Determinate Beams | Statics of Rigid Bodies | MESL | [[Internal Forces, Beams, and Cables]] | planned |
| Chemical Kinetics of Flame Propagation, Detonation, and Knocking (optional) | Combustion Engineering | PIPE | Thermochemistry of Reacting Systems, Heating Values, and Adiabatic Flame Temperature | optional |
| Industrial Burners, Solid-Liquid-Gas Firing Systems, and Flue-Gas Emission Control | Combustion Engineering | PIPE | [[Combustion and Flue Gas Analysis]] | planned |
| Process Instrumentation, Sensors, Transmitters, and Final Control Valves | Control Engineering | PIPE | [[Electronics & instrumentation devices]], [[Fluid Kinematics, Bernoulli, Energy and Momentum]] | planned |
| [[Turbomachinery Fundamentals]] | Fluid Machineries | PIPE | [[Fluid Kinematics, Bernoulli, Energy and Momentum]], [[Dimensional Analysis and Similitude]] | yes |
| [[External Flow, Boundary Layers, Drag and Lift]] | Fluid Mechanics | PIPE | [[Fluid Kinematics, Bernoulli, Energy and Momentum]], [[Dimensional Analysis and Similitude]] | yes |
| Linear and Angular Momentum in Control Volumes (Jets, Vanes, and Pipe Bends) | Fluid Mechanics | PIPE | [[Fluid Kinematics, Bernoulli, Energy and Momentum]] | planned |
| [[Pipe Flow, Losses and Networks]] | Fluid Mechanics | PIPE | [[Fluid Kinematics, Bernoulli, Energy and Momentum]], [[Dimensional Analysis and Similitude]] | yes |
| Extended Surfaces (Fins) and Transient Conduction (Biot and Heisler) | Heat Transfer | PIPE | Steady-State Conduction and Thermal Resistance Networks, [[Higher-Order Linear ODEs]] | planned |
| Thermal Radiation, Blackbody Laws, and View Factor Enclosures | Heat Transfer | PIPE | Steady-State Conduction and Thermal Resistance Networks | planned |
| [[Entropy]] | Thermodynamics 1 | PIPE | [[The Second Law of Thermodynamics]], [[Foundations of Integration]] | yes |

## Level 8

| Topic | Course | Group | Needs | Pack |
|---|---|---|---|---|
| Generative Design, Topology Optimization, and Lattice Modeling (optional) | Computer-Aided Drafting | MDSP | [[Specialized CAD & GD&T]] | optional |
| Reverse Engineering with 3D Laser Scanning and Point-Cloud Mesh Surfacing (optional) | Computer-Aided Drafting | MDSP | [[Specialized CAD & GD&T]] | optional |
| Spatial Mechanisms, Universal Joints (Cardan Error), and Constant-Velocity Drives (optional) | Machine Elements | MDSP | Epicyclic (Planetary) Gear Trains, Differentials, and Intermittent Mechanisms | optional |
| [[Mechanical Properties, Dislocations and Strengthening]] | Materials Science and Engineering | MDSP | [[Imperfections and Diffusion in Solids]], [[Stress, Strain and Mechanical Properties]] | yes |
| [[Axial Loading]] | Mechanics of Deformable Bodies | MDSP | [[Stress, Strain and Mechanical Properties]] | yes |
| [[Bending]] | Mechanics of Deformable Bodies | MDSP | [[Internal Forces, Beams, and Cables]], [[Centroids, Center of Gravity, and Moments of Inertia]], [[Stress, Strain and Mechanical Properties]] | yes |
| [[Torsion]] | Mechanics of Deformable Bodies | MDSP | [[Stress, Strain and Mechanical Properties]], [[Centroids, Center of Gravity, and Moments of Inertia]] | yes |
| Pneumatic and Hydraulic Fluid Power Circuits and Electro-Pneumatic Actuation | Mechatronics Engineering | MDSP | [[Actuators, power electronics & drives]], [[Pipe Flow, Losses and Networks]], [[Digital logic, microcontrollers & PLCs]] | planned |
| Tensor Calculus for Continuum Mechanics (optional) | Advanced Mathematics for ME | MESL | Vector Calculus - Gradient, Divergence, Curl, and Line-Surface Integrals, Matrix Algebra, Determinants, Eigenvalues, and Linear Systems | optional |
| Wavelets, Fast Fourier Transform Algorithms, and Digital Signal Filtering (optional) | Advanced Mathematics for ME | MESL | [[Fourier analysis, PDEs & numerical methods]] | optional |
| Industrial Substation Switchgear, Protective Relays, and Emergency Generator Paralleling (optional) | DC and AC Machinery | MESL | [[Power transmission & distribution]] | optional |
| Variable Frequency Drives (VFDs), Soft Starters, and Motor Harmonics (optional) | DC and AC Machinery | MESL | Three-Phase Induction and Synchronous Machines, Motor Starting, and Selection | optional |
| Nonlinear Dynamics, Phase Portraits, Bifurcations, and Chaos (optional) | Differential Equations | MESL | [[Systems of ODEs]] | optional |
| Perturbation Methods and Asymptotic Approximations in Mechanics (optional) | Differential Equations | MESL | [[Series Solutions and Special Functions]] | optional |
| [[Rotation & rigid-body dynamics]] | Dynamics of Rigid Bodies | MESL | [[Kinetics, work-energy & momentum]], [[Centroids, Center of Gravity, and Moments of Inertia]] | yes |
| Hydrogen, Ammonia, and Synthetic Low-Carbon Fuel Combustion (optional) | Combustion Engineering | PIPE | Industrial Burners, Solid-Liquid-Gas Firing Systems, and Flue-Gas Emission Control | optional |
| [[Control systems]] | Control Engineering | PIPE | [[Laplace Transforms]], [[Electrical fundamentals & circuits]] | yes |
| [[Compressors]] | Fluid Machineries | PIPE | [[Turbomachinery Fundamentals]], [[Equations of State; Ideal and Real Gases]], [[First Law for Open Systems (Control Volumes)]], [[Entropy]] | yes |
| [[Fans and Blowers]] | Fluid Machineries | PIPE | [[Turbomachinery Fundamentals]], [[Pipe Flow, Losses and Networks]] | yes |
| [[Pumps]] | Fluid Machineries | PIPE | [[Turbomachinery Fundamentals]], [[Pipe Flow, Losses and Networks]] | yes |
| Computational Fluid Dynamics (CFD) Discretization and Turbulence Modeling (optional) | Fluid Mechanics | PIPE | [[External Flow, Boundary Layers, Drag and Lift]], [[Fourier analysis, PDEs & numerical methods]] | optional |
| [[Fluid Statics, Flow and Pipe Losses]] | Fluid Mechanics | PIPE | [[Fluid Statics]], [[Pipe Flow, Losses and Networks]] | yes |
| [[Open Channel Flow and Flow Measurement]] | Fluid Mechanics | PIPE | [[Fluid Kinematics, Bernoulli, Energy and Momentum]], [[Pipe Flow, Losses and Networks]] | yes |
| Water Hammer, Pressure Surge Transients, and Slurry-Two-Phase Pipe Flow (optional) | Fluid Mechanics | PIPE | [[Pipe Flow, Losses and Networks]] | optional |
| [[Conduction, Convection, Radiation and Heat Exchangers]] | Heat Transfer | PIPE | [[First Law for Open Systems (Control Volumes)]], [[Pipe Flow, Losses and Networks]], [[External Flow, Boundary Layers, Drag and Lift]], [[First-Order ODEs]] | yes |
| Forced and Natural Convection Correlations | Heat Transfer | PIPE | Steady-State Conduction and Thermal Resistance Networks, [[Pipe Flow, Losses and Networks]], [[External Flow, Boundary Layers, Drag and Lift]] | planned |
| [[Energy storage & grid integration]] | Renewable Energy and Energy Management | PIPE | [[Power transmission & distribution]], [[Electrochemistry and Corrosion]] | yes |
| Exergy, Availability, Irreversibility, and Second-Law Efficiency | Thermodynamics 1 | PIPE | [[Entropy]], [[First Law for Open Systems (Control Volumes)]] | planned |
| Statistical Thermodynamics and Microscopic Origins of Entropy (optional) | Thermodynamics 1 | PIPE | [[Entropy]], [[Probability & statistics]] | optional |
| [[Thermodynamic Properties and Processes of Gases and Vapors]] | Thermodynamics 1 | PIPE | [[Equations of State; Ideal and Real Gases]], [[Energy, Work, Heat, and the First Law for Closed Systems]], [[Entropy]] | yes |
| [[Gas Power Cycles]] | Thermodynamics 2 | PIPE | [[Equations of State; Ideal and Real Gases]], [[First Law for Open Systems (Control Volumes)]], [[Entropy]] | yes |
| [[Introductory Compressible Flow]] | Thermodynamics 2 | PIPE | [[First Law for Open Systems (Control Volumes)]], [[Fluid Kinematics, Bernoulli, Energy and Momentum]], [[Entropy]] | yes |
| Non-Reacting Gas Mixtures (Dalton and Amagat Laws) | Thermodynamics 2 | PIPE | [[Equations of State; Ideal and Real Gases]], [[Entropy]] | planned |
| [[Refrigeration and Heat Pump Cycles]] | Thermodynamics 2 | PIPE | [[Properties of Pure Compressible Substances]], [[First Law for Open Systems (Control Volumes)]], [[The Second Law of Thermodynamics]], [[Entropy]] | yes |
| [[Thermodynamic Property Relations]] | Thermodynamics 2 | PIPE | [[Entropy]], [[Partial Differentiation]] | yes |
| [[Vapor and Combined Power Cycles]] | Thermodynamics 2 | PIPE | [[Properties of Pure Compressible Substances]], [[Entropy]] | yes |

## Level 9

| Topic | Course | Group | Needs | Pack |
|---|---|---|---|---|
| [[Force Analysis, Balancing and Flywheels]] | Machine Elements | MDSP | [[Position, Velocity and Acceleration Analysis]], [[Rotation & rigid-body dynamics]] | yes |
| [[Machine tools & operations]] | Machine Shop Theory | MDSP | [[Tolerances, fits & standards]], [[Mechanical Properties, Dislocations and Strengthening]] | yes |
| Metal Cutting Mechanics, Tool Geometry, Tool Materials, and Cutting Fluids | Machine Shop Theory | MDSP | [[Tolerances, fits & standards]], [[Mechanical Properties, Dislocations and Strengthening]] | planned |
| [[Bulk Deformation and Metal Forming]] | Manufacturing and Industrial Processes | MDSP | [[Mechanical Properties, Dislocations and Strengthening]] | yes |
| [[Phase Diagrams, Phase Transformations and Heat Treatment]] | Materials Science and Engineering | MDSP | [[Imperfections and Diffusion in Solids]], [[Mechanical Properties, Dislocations and Strengthening]] | yes |
| Polymers, Ceramics, Glasses, Refractories, and Composite Materials | Materials Science and Engineering | MDSP | [[Atomic Structure, Bonding and Crystallography]], [[Mechanical Properties, Dislocations and Strengthening]] | planned |
| [[Deflection of Beams]] | Mechanics of Deformable Bodies | MDSP | [[Bending]], [[Foundations of Integration]], [[Techniques of Integration]] | yes |
| [[Transverse Shear]] | Mechanics of Deformable Bodies | MDSP | [[Bending]] | yes |
| [[Robotics kinematics, dynamics & control]] | Mechatronics Engineering | MDSP | [[Position, Velocity and Acceleration Analysis]], [[Control systems]], [[Actuators, power electronics & drives]] | yes |
| [[Vibrations]] | Vibration Engineering | MDSP | [[Rotation & rigid-body dynamics]], [[Applications of Higher-Order ODEs]] | yes |
| Gyroscopic Motion and 3D Euler Equations of Rigid Bodies (optional) | Dynamics of Rigid Bodies | MESL | [[Rotation & rigid-body dynamics]] | optional |
| Lagrangian and Hamiltonian Analytical Mechanics (optional) | Dynamics of Rigid Bodies | MESL | [[Rotation & rigid-body dynamics]], [[Partial Differentiation]] | optional |
| Moist Air Thermodynamics and Reading the Psychrometric Chart | Air-conditioning and Ventilation Systems | PIPE | Non-Reacting Gas Mixtures (Dalton and Amagat Laws), [[Properties of Pure Compressible Substances]] | planned |
| [[Psychrometrics and Air Conditioning Processes]] | Air-conditioning and Ventilation Systems | PIPE | [[Equations of State; Ideal and Real Gases]], [[First Law for Open Systems (Control Volumes)]], [[Conduction, Convection, Radiation and Heat Exchangers]] | yes |
| [[Modeling, stability & PID controllers]] | Control Engineering | PIPE | [[Control systems]], [[Systems of ODEs]] | yes |
| Compressor Surge, Choke Maps, and Anti-Surge Control Loops (optional) | Fluid Machineries | PIPE | [[Compressors]], [[Control systems]] | optional |
| [[Hydraulic Turbines]] | Fluid Machineries | PIPE | [[Turbomachinery Fundamentals]], [[Open Channel Flow and Flow Measurement]] | yes |
| [[Positive Displacement Pumps]] | Fluid Machineries | PIPE | [[Pumps]] | yes |
| Pump Cavitation, NPSH, System Head Curves, and Series-Parallel Operation | Fluid Machineries | PIPE | [[Pumps]] | planned |
| Boiling, Condensation, and Heat Exchanger Sizing (LMTD and Effectiveness-NTU) | Heat Transfer | PIPE | Forced and Natural Convection Correlations, Thermal Radiation, Blackbody Laws, and View Factor Enclosures, [[Properties of Pure Compressible Substances]] | planned |
| [[Diesel Power Plants]] | Power Plant Design with Renewable Energy | PIPE | [[Gas Power Cycles]], [[Combustion and Flue Gas Analysis]], [[Conduction, Convection, Radiation and Heat Exchangers]] | yes |
| [[Draft Systems and Chimneys]] | Power Plant Design with Renewable Energy | PIPE | [[Combustion and Flue Gas Analysis]], [[Fans and Blowers]] | yes |
| [[Gas Turbine Power Plants]] | Power Plant Design with Renewable Energy | PIPE | [[Gas Power Cycles]], [[Compressors]], [[Combustion and Flue Gas Analysis]] | yes |
| [[Introduction to Power Plants]] | Power Plant Design with Renewable Energy | PIPE | [[Vapor and Combined Power Cycles]], [[Gas Power Cycles]] | yes |
| Thermodynamic Bridge to Refrigeration - Refrigerant Tables, p-h Charts, and Subcooling-Superheating | Refrigeration Systems | PIPE | [[Properties of Pure Compressible Substances]], [[Thermodynamic Property Relations]], [[Refrigeration and Heat Pump Cycles]] | planned |
| [[Vapor Compression Refrigeration]] | Refrigeration Systems | PIPE | [[Refrigeration and Heat Pump Cycles]], [[Conduction, Convection, Radiation and Heat Exchangers]] | yes |
| Green Hydrogen Electrolyzers, Ammonia Carriers, and Power-to-X Systems (optional) | Renewable Energy and Energy Management | PIPE | [[Energy storage & grid integration]] | optional |
| Non-Equilibrium Thermodynamics and Finite-Time Heat Engine Limits (optional) | Thermodynamics 1 | PIPE | Exergy, Availability, Irreversibility, and Second-Law Efficiency | optional |
| Cogeneration, Binary Vapor, Stirling-Ericsson, and Jet Propulsion Cycles | Thermodynamics 2 | PIPE | [[Gas Power Cycles]], [[Vapor and Combined Power Cycles]], [[Introductory Compressible Flow]] | planned |
| Equations of State for Real Fluid Mixtures and Fugacity-Activity Models (optional) | Thermodynamics 2 | PIPE | [[Thermodynamic Property Relations]], Non-Reacting Gas Mixtures (Dalton and Amagat Laws) | optional |
| Supersonic Aerothermodynamics, Oblique Shocks, and Fanno-Rayleigh Duct Flow (optional) | Thermodynamics 2 | PIPE | [[Introductory Compressible Flow]] | optional |

## Level 10

| Topic | Course | Group | Needs | Pack |
|---|---|---|---|---|
| Drilling, Boring, Reaming, Shaping, Planing, and Broaching | Machine Shop Theory | MDSP | Metal Cutting Mechanics, Tool Geometry, Tool Materials, and Cutting Fluids | planned |
| Lathe Construction, Turning Operations, Taper Turning, and Screw Thread Cutting | Machine Shop Theory | MDSP | Metal Cutting Mechanics, Tool Geometry, Tool Materials, and Cutting Fluids | planned |
| Milling Operations, Dividing-Head Indexing, Grinding, and CNC Fundamentals | Machine Shop Theory | MDSP | Metal Cutting Mechanics, Tool Geometry, Tool Materials, and Cutting Fluids | planned |
| [[Advanced Joining and Welding Processes]] | Manufacturing and Industrial Processes | MDSP | [[Phase Diagrams, Phase Transformations and Heat Treatment]], [[Conduction, Convection, Radiation and Heat Exchangers]] | yes |
| [[Metal Casting Processes]] | Manufacturing and Industrial Processes | MDSP | [[Phase Diagrams, Phase Transformations and Heat Treatment]], [[Fluid Properties and Fundamentals]], [[Conduction, Convection, Radiation and Heat Exchangers]] | yes |
| [[Sheet Metal Forming Processes]] | Manufacturing and Industrial Processes | MDSP | [[Bulk Deformation and Metal Forming]] | yes |
| [[Engineering Materials and Corrosion]] | Materials Science and Engineering | MDSP | [[Phase Diagrams, Phase Transformations and Heat Treatment]], [[Electrochemistry and Corrosion]] | yes |
| Ferrous and Non-Ferrous Alloys - AISI-SAE Steel Numbering, Cast Irons, and Tool Steels | Materials Science and Engineering | MDSP | [[Phase Diagrams, Phase Transformations and Heat Treatment]] | planned |
| [[Columns and Struts]] | Mechanics of Deformable Bodies | MDSP | [[Axial Loading]], [[Deflection of Beams]] | yes |
| [[Combined Loadings and Thin-Walled Pressure Vessels]] | Mechanics of Deformable Bodies | MDSP | [[Axial Loading]], [[Torsion]], [[Bending]], [[Transverse Shear]] | yes |
| Curved Beams, Unsymmetric Bending, and Shear Center of Thin-Walled Sections (optional) | Mechanics of Deformable Bodies | MDSP | [[Bending]], [[Transverse Shear]] | optional |
| Machine Vision, Edge AI Inspection, and Collaborative Robotics (Cobots) (optional) | Mechatronics Engineering | MDSP | [[Robotics kinematics, dynamics & control]], [[Sensors, encoders & signal conditioning]] | optional |
| Forced SDOF Vibration, Transmissibility, Isolation, and Shaft Critical Speed | Vibration Engineering | MDSP | [[Vibrations]] | planned |
| [[SDOF, MDOF, continuous & diagnostics]] | Vibration Engineering | MDSP | [[Vibrations]], [[Advanced math- matrices, vectors & complex numbers]] | yes |
| Thermal Comfort, Indoor Air Quality, and Cooling-Heating Load Estimation | Air-conditioning and Ventilation Systems | PIPE | [[Psychrometrics and Air Conditioning Processes]], [[Conduction, Convection, Radiation and Heat Exchangers]] | planned |
| Distributed Control Systems (DCS), Industrial SCADA, and Safety Instrumented Systems (optional) | Control Engineering | PIPE | Process Instrumentation, Sensors, Transmitters, and Final Control Valves, [[Modeling, stability & PID controllers]] | optional |
| Frequency-Domain Analysis - Bode Plots, Nyquist Stability, and State-Space Control | Control Engineering | PIPE | [[Modeling, stability & PID controllers]] | planned |
| Pump and Fan Acceptance Testing (HI and AMCA Standards) and Troubleshooting (optional) | Fluid Machineries | PIPE | Pump Cavitation, NPSH, System Head Curves, and Series-Parallel Operation, [[Fans and Blowers]] | optional |
| Heat Pipes, Vapor Chambers, and Electronics Thermal Management (optional) | Heat Transfer | PIPE | Boiling, Condensation, and Heat Exchanger Sizing (LMTD and Effectiveness-NTU) | optional |
| Pinch Analysis and Heat Exchanger Network Synthesis (optional) | Heat Transfer | PIPE | Boiling, Condensation, and Heat Exchanger Sizing (LMTD and Effectiveness-NTU) | optional |
| [[Hydroelectric Power Plants]] | Power Plant Design with Renewable Energy | PIPE | [[Hydraulic Turbines]], [[Open Channel Flow and Flow Measurement]] | yes |
| [[Machine Foundations]] | Power Plant Design with Renewable Energy | PIPE | [[Vibrations]], [[Centroids, Center of Gravity, and Moments of Inertia]] | yes |
| [[Variable Load Problems]] | Power Plant Design with Renewable Energy | PIPE | [[Introduction to Power Plants]] | yes |
| Cold Storage, Ice Plants, and Refrigeration Load Estimation | Refrigeration Systems | PIPE | [[Vapor Compression Refrigeration]], [[Conduction, Convection, Radiation and Heat Exchangers]] | planned |
| [[Multi-Stage, Cascade, and Absorption Refrigeration]] | Refrigeration Systems | PIPE | [[Vapor Compression Refrigeration]] | yes |
| Refrigerants - ASHRAE Numbering, Properties, Safety Groups, Brines, and Phase-Out Protocols | Refrigeration Systems | PIPE | Thermodynamic Bridge to Refrigeration - Refrigerant Tables, p-h Charts, and Subcooling-Superheating, [[Hydrocarbons, Engineering Materials, and Fuels]] | planned |
| Refrigeration Compressors, Condensers, and Evaporators | Refrigeration Systems | PIPE | [[Vapor Compression Refrigeration]], [[Compressors]] | planned |
| [[Energy resources & Philippine framework]] | Renewable Energy and Energy Management | PIPE | [[Introduction to Power Plants]] | yes |
| Facility Utility Billing, Power Factor Correction, and Thermal Energy Baselines | Renewable Energy and Energy Management | PIPE | [[Power transmission & distribution]], [[Evaluating Engineering Alternatives]], [[Introduction to Power Plants]] | planned |

## Level 11

| Topic | Course | Group | Needs | Pack |
|---|---|---|---|---|
| [[Welded Joints]] | Machine Design 2 | MDSP | [[Combined Loadings and Thin-Walled Pressure Vessels]], [[Advanced Joining and Welding Processes]] | yes |
| Multi-Axis CAM Toolpaths, High-Speed Machining, and Chatter Suppression (optional) | Machine Shop Theory | MDSP | Milling Operations, Dividing-Head Indexing, Grinding, and CNC Fundamentals | optional |
| Non-Destructive Testing (NDT), Weld-Casting Inspection, and Metrology Quality Control | Manufacturing and Industrial Processes | MDSP | [[Advanced Joining and Welding Processes]], [[Metal Casting Processes]], [[Measuring tools & metrology]] | planned |
| [[Powder Metallurgy, Polymer, and Composite Processing]] | Manufacturing and Industrial Processes | MDSP | [[Engineering Materials and Corrosion]] | yes |
| [[Production Systems and Process Selection]] | Manufacturing and Industrial Processes | MDSP | [[Engineering Materials and Corrosion]] | yes |
| Fractography, Metallographic Failure Analysis, and Creep-Rupture Life (optional) | Materials Science and Engineering | MDSP | Ferrous and Non-Ferrous Alloys - AISI-SAE Steel Numbering, Cast Irons, and Tool Steels, [[Engineering Materials and Corrosion]] | optional |
| Shape-Memory Alloys, Superalloys, and Nanostructured Coatings (optional) | Materials Science and Engineering | MDSP | [[Engineering Materials and Corrosion]], Polymers, Ceramics, Glasses, Refractories, and Composite Materials | optional |
| [[Stress and Strain Transformation]] | Mechanics of Deformable Bodies | MDSP | [[Combined Loadings and Thin-Walled Pressure Vessels]], [[Plane and Spherical Trigonometry]] | yes |
| Multi-DOF Modal Analysis, Tuned Vibration Absorbers, and Machinery Fault Diagnostics | Vibration Engineering | MDSP | Forced SDOF Vibration, Transmissibility, Isolation, and Shaft Critical Speed, [[Advanced math- matrices, vectors & complex numbers]] | planned |
| Air Distribution, Ductwork Design, and Industrial Exhaust Ventilation | Air-conditioning and Ventilation Systems | PIPE | Thermal Comfort, Indoor Air Quality, and Cooling-Heating Load Estimation, [[Fans and Blowers]], [[Pipe Flow, Losses and Networks]] | planned |
| HVAC System Configurations - Unitary, All-Air (CAV and VAV), and Chilled-Water Hydronics | Air-conditioning and Ventilation Systems | PIPE | Thermal Comfort, Indoor Air Quality, and Cooling-Heating Load Estimation, [[Vapor Compression Refrigeration]] | planned |
| Model Predictive Control (MPC), Cascade Loops, and Feedforward Boiler Control (optional) | Control Engineering | PIPE | Frequency-Domain Analysis - Bode Plots, Nyquist Stability, and State-Space Control | optional |
| [[Power Plant Economics]] | Power Plant Design with Renewable Energy | PIPE | [[Variable Load Problems]], [[Evaluating Engineering Alternatives]], [[Depreciation, Depletion and Taxes]] | yes |
| Cryogenics, Claude-Linde Gas Liquefaction, and Air Separation Plants (optional) | Refrigeration Systems | PIPE | [[Multi-Stage, Cascade, and Absorption Refrigeration]] | optional |
| Expansion Devices, Refrigerant Controls, Valves, and System Servicing | Refrigeration Systems | PIPE | [[Vapor Compression Refrigeration]], Refrigeration Compressors, Condensers, and Evaporators | planned |
| Transcritical CO2 (R-744) and Industrial Ammonia Booster Systems (optional) | Refrigeration Systems | PIPE | [[Multi-Stage, Cascade, and Absorption Refrigeration]], Refrigerants - ASHRAE Numbering, Properties, Safety Groups, Brines, and Phase-Out Protocols | optional |
| [[Solar energy engineering]] | Renewable Energy and Energy Management | PIPE | [[Energy resources & Philippine framework]], [[Conduction, Convection, Radiation and Heat Exchangers]] | yes |
| [[Wind energy engineering]] | Renewable Energy and Energy Management | PIPE | [[Energy resources & Philippine framework]], [[External Flow, Boundary Layers, Drag and Lift]] | yes |

## Level 12

| Topic | Course | Group | Needs | Pack |
|---|---|---|---|---|
| [[Introduction to Machine Design]] | Machine Design 1 | MDSP | [[Stress and Strain Transformation]], [[Engineering Materials and Corrosion]] | yes |
| [[Tolerances and Manufacturing Allowances]] | Machine Design 1 | MDSP | [[Tolerances, fits & standards]], [[Production Systems and Process Selection]] | yes |
| [[Non-Traditional Machining and Additive Manufacturing]] | Manufacturing and Industrial Processes | MDSP | [[Production Systems and Process Selection]], [[Machine tools & operations]] | yes |
| [[Surface Engineering, Automation, and Quality Systems]] | Manufacturing and Industrial Processes | MDSP | [[Production Systems and Process Selection]], [[Probability & statistics]] | yes |
| Strain Energy, Castigliano's Theorem, Impact Loading, and Static Failure Theories | Mechanics of Deformable Bodies | MDSP | [[Stress and Strain Transformation]], [[Deflection of Beams]] | planned |
| Experimental Modal Testing, Accelerometer Signal Processing, and Acoustic Emissions (optional) | Vibration Engineering | MDSP | Multi-DOF Modal Analysis, Tuned Vibration Absorbers, and Machinery Fault Diagnostics | optional |
| Rotordynamics, Campbell Diagrams, and Oil-Whip Instability (optional) | Vibration Engineering | MDSP | Multi-DOF Modal Analysis, Tuned Vibration Absorbers, and Machinery Fault Diagnostics | optional |
| Cleanroom HVAC, Hospital Isolation Pressurization, and HEPA Filtration (optional) | Air-conditioning and Ventilation Systems | PIPE | Air Distribution, Ductwork Design, and Industrial Exhaust Ventilation | optional |
| Desiccant Dehumidification, Chilled Beams, and District Cooling Plants (optional) | Air-conditioning and Ventilation Systems | PIPE | HVAC System Configurations - Unitary, All-Air (CAV and VAV), and Chilled-Water Hydronics | optional |
| [[Material Handling Systems]] | Industrial Plant Engineering | PIPE | [[Work, Energy, Power, and Linear Momentum]], [[Production Systems and Process Selection]] | yes |
| [[Plant Site Selection, Layout, and Building Utilities]] | Industrial Plant Engineering | PIPE | [[Managing Engineering Operations and Innovation]], [[Production Systems and Process Selection]] | yes |
| Grid Stability, Governor Droop, Black-Start Procedures, and Dispatch Economics (optional) | Power Plant Design with Renewable Energy | PIPE | [[Power Plant Economics]], [[Power transmission & distribution]] | optional |
| [[Energy management & auditing]] | Renewable Energy and Energy Management | PIPE | [[Power Plant Economics]], [[Vapor Compression Refrigeration]], [[Psychrometrics and Air Conditioning Processes]] | yes |

## Level 13

| Topic | Course | Group | Needs | Pack |
|---|---|---|---|---|
| Combined Stress, Notch Sensitivity, Stress Concentrations, and Failure Theories in Design | Machine Design 1 | MDSP | [[Introduction to Machine Design]], [[Stress and Strain Transformation]] | planned |
| [[Screws and Fasteners]] | Machine Design 1 | MDSP | [[Introduction to Machine Design]], [[Axial Loading]] | yes |
| [[Variable Stresses and Fatigue]] | Machine Design 1 | MDSP | [[Introduction to Machine Design]] | yes |
| [[Flywheels]] | Machine Design 2 | MDSP | [[Force Analysis, Balancing and Flywheels]], [[Introduction to Machine Design]] | yes |
| Lubricants, Viscosity Grades, Additives, and Hydrodynamic-Boundary Regimes | Machine Design 2 | MDSP | [[Fluid Properties and Fundamentals]], [[Introduction to Machine Design]] | planned |
| [[Pressure Vessels]] | Machine Design 2 | MDSP | [[Combined Loadings and Thin-Walled Pressure Vessels]], [[Introduction to Machine Design]] | yes |
| Design for Manufacturability and Assembly (DFMA) and Cost-Driven Process Tolerance (optional) | Manufacturing and Industrial Processes | MDSP | [[Production Systems and Process Selection]], [[Tolerances and Manufacturing Allowances]] | optional |
| Semiconductor Wafer Microfabrication and Precision Cleanroom Manufacturing (optional) | Manufacturing and Industrial Processes | MDSP | [[Non-Traditional Machining and Additive Manufacturing]], [[Surface Engineering, Automation, and Quality Systems]] | optional |
| Contact Mechanics (Hertzian Stress), Plastic Hinge Limit Analysis, and Viscoelastic Creep (optional) | Mechanics of Deformable Bodies | MDSP | Strain Energy, Castigliano's Theorem, Impact Loading, and Static Failure Theories | optional |
| Microgrid Dispatch Optimization, Net Metering, and Philippine WESM Market Operations (optional) | Renewable Energy and Energy Management | PIPE | [[Energy storage & grid integration]], [[Energy management & auditing]] | optional |

## Level 14

| Topic | Course | Group | Needs | Pack |
|---|---|---|---|---|
| [[Cotter and Knuckle Joints]] | Machine Design 1 | MDSP | [[Introduction to Machine Design]], [[Transverse Shear]], [[Screws and Fasteners]] | yes |
| Fracture Mechanics, Crack Growth (Paris Law), and Damage-Tolerant Design (optional) | Machine Design 1 | MDSP | [[Variable Stresses and Fatigue]] | optional |
| [[Mechanical Springs]] | Machine Design 1 | MDSP | [[Variable Stresses and Fatigue]], [[Torsion]] | yes |
| [[Power Screws]] | Machine Design 1 | MDSP | [[Screws and Fasteners]], [[Dry Friction and Applications]] | yes |
| [[Shaft Design]] | Machine Design 1 | MDSP | [[Variable Stresses and Fatigue]], [[Torsion]], [[Bending]] | yes |
| ASME Section VIII Pressure Vessel Nozzle Reinforcement and Saddle Support Design (optional) | Machine Design 2 | MDSP | [[Pressure Vessels]], [[Welded Joints]] | optional |
| [[Riveted Joints]] | Machine Design 2 | MDSP | [[Combined Loadings and Thin-Walled Pressure Vessels]], [[Screws and Fasteners]] | yes |
| [[Piping Systems]] | Industrial Plant Engineering | PIPE | [[Pipe Flow, Losses and Networks]], [[Pressure Vessels]] | yes |

## Level 15

| Topic | Course | Group | Needs | Pack |
|---|---|---|---|---|
| Finite Element Stress Analysis (FEA) Verification, Mesh Convergence, and Singularity Pitfalls (optional) | Machine Design 1 | MDSP | Combined Stress, Notch Sensitivity, Stress Concentrations, and Failure Theories in Design, [[Shaft Design]] | optional |
| [[Keys and Couplings]] | Machine Design 1 | MDSP | [[Shaft Design]] | yes |
| [[Clutches]] | Machine Design 2 | MDSP | [[Dry Friction and Applications]], [[Shaft Design]] | yes |
| [[Flat Belt Drives and Pulleys]] | Machine Design 2 | MDSP | [[Dry Friction and Applications]], [[Shaft Design]] | yes |
| [[Rolling Contact Bearings]] | Machine Design 2 | MDSP | [[Variable Stresses and Fatigue]], [[Shaft Design]] | yes |
| [[Sliding Contact Bearings]] | Machine Design 2 | MDSP | [[Fluid Properties and Fundamentals]], [[Shaft Design]] | yes |
| [[Spur Gears]] | Machine Design 2 | MDSP | [[Gears and Gear Trains]], [[Variable Stresses and Fatigue]], [[Shaft Design]] | yes |
| [[Air Compressors]] | Industrial Plant Engineering | PIPE | [[Compressors]], [[Piping Systems]] | yes |
| Industrial Steam Distribution, Steam Traps, Flash Recovery, and Condensate Return | Industrial Plant Engineering | PIPE | [[Piping Systems]], [[Properties of Pure Compressible Substances]] | planned |
| [[Industrial Water Supply, Fire Protection, and Wastewater]] | Industrial Plant Engineering | PIPE | [[Piping Systems]], [[Pumps]], [[Water and Environmental Chemistry]] | yes |
| Pipe Stress Analysis, Thermal Expansion Loops, and ASME B31.1-B31.3 Flexibility (optional) | Industrial Plant Engineering | PIPE | [[Piping Systems]], [[Combined Loadings and Thin-Walled Pressure Vessels]] | optional |
| [[Steam Power Plant Layout, Circuits and Components]] | Power Plant Design with Renewable Energy | PIPE | [[Introduction to Power Plants]], [[Piping Systems]] | yes |

## Level 16

| Topic | Course | Group | Needs | Pack |
|---|---|---|---|---|
| Adhesive Bonding, Interference Shrink Fits, and Snap-Fit Joint Design (optional) | Machine Design 1 | MDSP | [[Tolerances and Manufacturing Allowances]], [[Keys and Couplings]] | optional |
| [[Brakes]] | Machine Design 2 | MDSP | [[Clutches]], [[Conduction, Convection, Radiation and Heat Exchangers]], [[Flat Belt Drives and Pulleys]], [[Shaft Design]], [[Keys and Couplings]] | yes |
| [[Helical, Bevel and Worm Gears]] | Machine Design 2 | MDSP | [[Spur Gears]] | yes |
| [[Internal Combustion Engine Parts]] | Machine Design 2 | MDSP | [[Shaft Design]], [[Gas Power Cycles]], [[Sliding Contact Bearings]] | yes |
| [[Levers]] | Machine Design 2 | MDSP | [[Bending]], [[Introduction to Machine Design]], [[Shaft Design]], [[Keys and Couplings]], [[Cotter and Knuckle Joints]] | yes |
| Tribology, Elastohydrodynamic Lubrication (EHL), and Surface Wear Mechanisms (optional) | Machine Design 2 | MDSP | Lubricants, Viscosity Grades, Additives, and Hydrodynamic-Boundary Regimes, [[Sliding Contact Bearings]], [[Rolling Contact Bearings]] | optional |
| [[V-belt, Rope and Chain Drives]] | Machine Design 2 | MDSP | [[Flat Belt Drives and Pulleys]] | yes |
| Wire Ropes, Hoisting Drums, Sheaves, and Roller Chain Drives | Machine Design 2 | MDSP | [[Flat Belt Drives and Pulleys]], [[Variable Stresses and Fatigue]] | planned |
| [[Compressed Air and Industrial Gas Systems]] | Industrial Plant Engineering | PIPE | [[Air Compressors]], [[Piping Systems]] | yes |
| [[Industrial Energy Management and Maintenance Engineering]] | Industrial Plant Engineering | PIPE | [[Piping Systems]], [[Steam Power Plant Layout, Circuits and Components]], [[Managing Engineering Operations and Innovation]] | yes |
| [[Unit Operations and Industrial Process Equipment]] | Industrial Plant Engineering | PIPE | [[Fluid Properties and Fundamentals]], [[Pipe Flow, Losses and Networks]], [[Steam Power Plant Layout, Circuits and Components]] | yes |
| [[Combined Cycle Power Plants]] | Power Plant Design with Renewable Energy | PIPE | [[Gas Turbine Power Plants]], [[Steam Power Plant Layout, Circuits and Components]] | yes |
| [[Non-conventional and Nuclear Power Plants]] | Power Plant Design with Renewable Energy | PIPE | [[Nuclear Chemistry and Radiochemistry]], [[Steam Power Plant Layout, Circuits and Components]] | yes |
| [[Steam Generators (Boilers)]] | Power Plant Design with Renewable Energy | PIPE | [[Steam Power Plant Layout, Circuits and Components]], [[Combustion and Flue Gas Analysis]], [[Conduction, Convection, Radiation and Heat Exchangers]] | yes |

## Level 17

| Topic | Course | Group | Needs | Pack |
|---|---|---|---|---|
| Gearbox System Layout, Housing Stiffness, Thermal Rating, and Seal Selection (optional) | Machine Design 2 | MDSP | [[Helical, Bevel and Worm Gears]], [[Rolling Contact Bearings]] | optional |
| [[Major Process Industries and Industrial Plants]] | Industrial Plant Engineering | PIPE | [[Unit Operations and Industrial Process Equipment]], [[Steam Power Plant Layout, Circuits and Components]] | yes |
| Reliability-Centered Maintenance (RCM), Root Cause Failure Analysis, and Turnaround Planning (optional) | Industrial Plant Engineering | PIPE | [[Industrial Energy Management and Maintenance Engineering]] | optional |
| Boiler Water Treatment, Deaeration, Blowdown, and Steam Purity Control | Power Plant Design with Renewable Energy | PIPE | [[Water and Environmental Chemistry]], [[Steam Generators (Boilers)]] | planned |
| Carbon Capture, Utilization, and Storage (CCUS) in Thermal Power Plants (optional) | Power Plant Design with Renewable Energy | PIPE | [[Combined Cycle Power Plants]] | optional |
| [[Steam Prime Movers (Nozzles, Turbines and Engines)]] | Power Plant Design with Renewable Energy | PIPE | [[Steam Generators (Boilers)]], [[Introductory Compressible Flow]] | yes |
| [[Nuclear energy & advanced reactors]] | Renewable Energy and Energy Management | PIPE | [[Non-conventional and Nuclear Power Plants]] | yes |

## Level 18

| Topic | Course | Group | Needs | Pack |
|---|---|---|---|---|
| [[Condensers, Cooling Towers and Feedwater Pumps]] | Power Plant Design with Renewable Energy | PIPE | [[Steam Prime Movers (Nozzles, Turbines and Engines)]], [[Psychrometrics and Air Conditioning Processes]], [[Pumps]] | yes |
| Supercritical Steam Cycles, Ultra-Supercritical Metallurgy, and Sliding-Pressure Operation (optional) | Power Plant Design with Renewable Energy | PIPE | [[Steam Generators (Boilers)]], [[Steam Prime Movers (Nozzles, Turbines and Engines)]] | optional |

## Level 19

| Topic | Course | Group | Needs | Pack |
|---|---|---|---|---|
| [[Geothermal Power Plants]] | Power Plant Design with Renewable Energy | PIPE | [[Introduction to Power Plants]], [[Properties of Pure Compressible Substances]], [[Vapor and Combined Power Cycles]], [[Steam Prime Movers (Nozzles, Turbines and Engines)]], [[Condensers, Cooling Towers and Feedwater Pumps]] | yes |

## Level 20

| Topic | Course | Group | Needs | Pack |
|---|---|---|---|---|
| [[Micro-hydro, geothermal, biomass & ocean energy]] | Renewable Energy and Energy Management | PIPE | [[Hydroelectric Power Plants]], [[Geothermal Power Plants]], [[Combustion and Flue Gas Analysis]] | yes |

