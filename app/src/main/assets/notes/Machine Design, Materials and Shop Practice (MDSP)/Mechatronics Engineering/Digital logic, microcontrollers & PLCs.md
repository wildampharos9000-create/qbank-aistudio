---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Mechatronics Engineering
topic: "Digital logic, microcontrollers & PLCs"
subtopic:
  - "Digital logic & embedded real-time control"
  - "PLC ladder logic, SCADA & fieldbuses"
concepts:
  - CMOS/TTL voltage thresholds, noise margins, binary, hexadecimal, two's complement signed arithmetic, BCD, and Gray code for absolute encoders
  - logic gates, Boolean algebra laws, De Morgan's theorems, SOP/POS forms, and 3-variable / 4-variable Karnaugh map minimization
  - latches, switch debouncing, edge-triggered flip-flops (D, JK, T), setup/hold timing, maximum clock frequency, shift registers, binary counters, and Moore vs. Mealy finite state machines
  - microcontroller Harvard vs. Von Neumann architecture, Flash/SRAM/EEPROM memory, memory-mapped registers, hardware timers, prescalers, PWM generation, SAR ADC conversion timing, and quadrature decoding
  - board-level serial buses including UART asynchronous framing, SPI full-duplex clocking, and I2C open-drain addressing
  - embedded real-time firmware architectures, bare-metal superloops vs. RTOS, priority inversion, discrete-time digital PID difference equations, conditional anti-windup clamping, and watchdog safety
  - industrial PLC modular hardware, 4-stage deterministic scan cycle, worst-case 2-scan I/O latency, high-speed counters, fail-safe NC field wiring, and 4-20 mA analog scaling
  - IEC 61131-3 programming languages, ladder logic (XIC, XIO, OTE, OTL/OTU), double-coil hazards, stop-dominant motor seal-in circuits, interlocking, TON/TOF/RTO timers, and CTU/CTD counters
  - ISA-95 automation pyramid, RS-232 vs. RS-485 differential signaling, Modbus RTU polling budgets, CAN, PROFINET, EtherCAT, SCADA/HMI historians, and OPC UA
sources:
  - "W. Bolton, Mechatronics: Electronic Control Systems in Mechanical and Electrical Engineering (7th ed., Pearson, 2019), Ch. 10, 11, 12, 13, 14, 15, 20, and 21"
  - "D.G. Alciatore & M.B. Histand, Introduction to Mechatronics and Measurement Systems (5th ed., McGraw-Hill, 2019), Ch. 6, 7, and 10"
  - "F.D. Petruzella, Programmable Logic Controllers (5th ed., McGraw-Hill, 2017), Ch. 1, 2, 5, 6, 7, 8, and 14"
  - "T.L. Floyd, Digital Fundamentals (11th ed., Pearson, 2015), Ch. 2, 3, 4, 7, and 8"
  - "S. Cetinkunt, Mechatronics with Experiments (2nd ed., Wiley, 2015), Ch. 8 and 9"
  - "CHED Memorandum Order No. 97, Series of 2017 (Policies, Standards and Guidelines for the BSME Program)"
status: unread
board-subject: MD
tags:
  - mechatronics
  - digital-logic
  - microcontrollers
  - plc
  - ladder-logic
  - scada
  - reading-pack
semester: 4th Year - 1st Semester
needs:
  - "[[Mechatronic architecture & interfacing]]"
---

# Digital logic, microcontrollers & PLCs

> [!abstract] Overview
> - **Section 1** establishes how digital hardware encodes machine states as voltage bands, develops binary, hexadecimal, two's complement, BCD, and Gray codes for encoders, and minimizes combinational safety interlocks with Boolean algebra and Karnaugh maps (Worked Example 1).
> - **Section 2** introduces sequential memory elements (SR latches for switch debouncing, edge-triggered D/JK/T flip-flops), derives maximum synchronous clock speed from setup, hold, and propagation delays, and structures cyclic machine control with counters and Moore/Mealy finite state machines (Worked Example 2).
> - **Section 3** examines microcontroller silicon architecture (Harvard buses, Flash, SRAM, memory-mapped registers), derives hardware timer and PWM frequency/resolution equations, and compares UART, SPI, and $\text{I}^2\text{C}$ serial links (Worked Example 3).
> - **Section 4** extends the real-time scheduling foundation from [[Mechatronic architecture & interfacing]] into embedded firmware design: bare-metal ISRs vs. RTOS tasks, priority inversion, discrete-time digital PID control, and conditional anti-windup clamping (Worked Example 4).
> - **Section 5** covers industrial Programmable Logic Controller (PLC) hardware, the 4-stage deterministic scan cycle, worst-case 2-scan I/O latency, fail-safe Normally Closed (NC) field wiring, and $4\text{--}20\text{ mA}$ analog engineering-unit scaling (Worked Example 5).
> - **Section 6** develops IEC 61131-3 programming and industrial ladder logic design: XIC/XIO/OTE instructions, double-coil hazards, stop-dominant motor seal-in circuits, interlocking, TON/TOF/RTO timers, and CTU/CTD batch counters (Worked Example 6).
> - **Section 7** maps factory-wide connectivity across the ISA-95 automation pyramid, contrasting RS-485 differential fieldbuses (Modbus RTU) with deterministic Industrial Ethernet (PROFINET, EtherCAT) and SCADA/OPC UA supervision (Worked Example 7).
> - **Section 8** provides seven folded self-checks, followed by the **Board-Exam Solving Guide (Under 3 Minutes)** and Appendices A through C.

**Sources.** Standard undergraduate mechatronics, digital electronics, and industrial automation textbooks cited by chapter: W. Bolton, *Mechatronics: Electronic Control Systems in Mechanical and Electrical Engineering* (7th ed., Pearson, 2019), cited as *(Bolton Ch. n)*; D.G. Alciatore and M.B. Histand, *Introduction to Mechatronics and Measurement Systems* (5th ed., McGraw-Hill, 2019), cited as *(Alciatore & Histand Ch. n)*; F.D. Petruzella, *Programmable Logic Controllers* (5th ed., McGraw-Hill, 2017), cited as *(Petruzella Ch. n)*; T.L. Floyd, *Digital Fundamentals* (11th ed., Pearson, 2015), cited as *(Floyd Ch. n)*; S. Cetinkunt, *Mechatronics with Experiments* (2nd ed., Wiley, 2015), cited as *(Cetinkunt Ch. n)*; and CHED Memorandum Order No. 97, s. 2017 *(CHED CMO 97)*.

**How to read this pack.** Sections 1 and 2 build the digital-circuit foundation (number codes, Boolean minimization, flip-flop timing, finite state machines). Sections 3 and 4 cover board-level microcontrollers and embedded control firmware. Sections 5 and 6 shift to factory-floor PLCs and ladder logic. Section 7 integrates individual controllers into plant-wide fieldbus and SCADA networks. Every worked example builds on the same physical interfaces and real-time timing quantities introduced in [[Mechatronic architecture & interfacing]].

**Assumed background.** Familiarity with the 8-stage closed-loop mechatronic signal chain, ADC quantization step ($\Delta V = V_{\text{ref}}/2^n$), $3.3\text{ V}/5\text{ V}$ vs. $24\text{ V}$ DC I/O, sinking/sourcing wiring, optocoupler isolation, and Rate-Monotonic CPU schedulability from [[Mechatronic architecture & interfacing]]; transistor switching and op-amps from [[Electronics & instrumentation devices]]; and control flow and call stacks from [[Programming, data structures & engineering computing]].

## 1. Number systems, binary codes, and combinational digital logic

Inside a CNC control cabinet or an automotive engine control unit, every sensor flag, encoder angle, and motor command travels as a voltage on copper traces surrounded by switching power electronics. Analog voltages drift with temperature and pick up electromagnetic interference directly as measurement error. Digital circuits defeat small noise spikes by splitting the supply voltage into two wide bands separated by a forbidden gap: any voltage above $V_{IH}$ is read cleanly as logic **1** (HIGH), and any voltage below $V_{IL}$ is read cleanly as logic **0** (LOW) *(Floyd Ch. 1; Alciatore & Histand Ch. 6)*.

### 1.1 Logic thresholds and noise margins

A driving gate guarantees its HIGH output stays at or above $V_{OH}$ and its LOW output stays at or below $V_{OL}$. The receiving gate recognizes any input at or above $V_{IH}$ as HIGH and any input at or below $V_{IL}$ as LOW. The gap between what the driver guarantees and what the receiver requires defines the **noise margins** *(Floyd Ch. 15; Alciatore & Histand Ch. 6)*:

$$NM_H = V_{OH} - V_{IH}, \qquad NM_L = V_{IL} - V_{OL}$$

For standard $3.3\text{ V}$ CMOS logic ($V_{OH} = 2.90\text{ V}$, $V_{IH} = 0.7\,V_{DD} = 2.31\text{ V}$, $V_{IL} = 0.3\,V_{DD} = 0.99\text{ V}$, $V_{OL} = 0.40\text{ V}$), both $NM_H$ and $NM_L$ equal $0.59\text{ V}$. Any induced transient smaller than $0.59\text{ V}$ is rejected completely without corrupting the logical bit. By contrast, $24\text{ V}$ DC industrial PLC inputs (IEC 61131-2 Type 1/3) require $V_{IH} \ge 15\text{ V}$ and $V_{IL} \le 5\text{ V}$, providing multi-volt noise immunity near welding robots and variable-frequency drives *(Bolton Ch. 10)*.

> [!tip] Quick fact
> Standard CMOS thresholds scale with supply voltage ($V_{IH} \approx 0.7\,V_{DD}$, $V_{IL} \approx 0.3\,V_{DD}$), whereas $5\text{ V}$ TTL thresholds are fixed ($V_{IH} = 2.0\text{ V}$, $V_{IL} = 0.8\text{ V}$). Driving a $5\text{ V}$ CMOS input directly from a $3.3\text{ V}$ MCU ($V_{OH} \le 3.3\text{ V} < 3.5\text{ V}$) violates $V_{IH}$ and requires a level shifter *(Alciatore & Histand Ch. 6)*.

### 1.2 Number systems and industrial codes

Mechanical engineers encounter five binary representations when configuring microcontrollers, optical encoders, and PLC registers *(Floyd Ch. 2; Bolton Ch. 10)*:

1. **Unsigned binary (base 2):** An $n$-bit unsigned word stores integers from $0$ to $2^n - 1$ (for example, a 12-bit ADC count spans $0$ to $4095$, matching the quantization formula in [[Mechatronic architecture & interfacing]]).
2. **Hexadecimal (base 16):** Groups four binary bits into a single character ($0\text{--}9$, $\text{A}\text{--}\text{F}$). Hardware datasheets and PLC memory maps write 16-bit and 32-bit register addresses in hex (prefix `0x`) because `0x40012C00` is compact and converts bit-for-bit without division.
3. **Two's complement (signed binary):** Represents positive and negative integers (such as bidirectional encoder velocity or signed PID error $e[k] = r[k] - y[k]$) using the same adder hardware as unsigned arithmetic. In an $n$-bit two's complement word, the most significant bit (MSB) carries negative weight $-2^{n-1}$, yielding the asymmetric range:
   $$-2^{n-1} \le x \le 2^{n-1} - 1$$
   For 8 bits, the range is $-128$ to $+127$; for 16 bits, $-32{,}768$ to $+32{,}767$. To negate a number in two's complement, invert every bit (one's complement) and add $1$.
4. **Binary-Coded Decimal (BCD):** Encodes each decimal digit ($0\text{--}9$) separately in 4 bits (`0000` to `1001`; codes `1010` through `1111` are unused). Industrial thumbwheel switches, 7-segment panel displays, and legacy PLC timers use BCD because decimal digits map directly to physical display segments.
5. **Gray code (unit-distance code):** Ordered so that **adjacent integer counts differ in exactly one bit**.

> [!info] Gray code
> **Gray code** is a reflected binary code in which any two consecutive numerical values differ by only a single bit flip.
>
> Optical absolute rotary encoders etch Gray code tracks onto their glass disks. In natural binary, transitioning from count $7$ (`0111`) to $8$ (`1000`) flips all four bits simultaneously; if mechanical misalignment causes one optical detector to switch microseconds early, the controller momentarily reads `1111` ($15$) or `0000` ($0$), which commands a violent servo jump. With Gray code, only one track changes at every boundary, so a slight sensor skew can at worst leave the reading at the old or new adjacent sector.
>
> Binary-to-Gray conversion: $G_{n-1} = B_{n-1}$, and $G_i = B_{i+1} \oplus B_i$ for $i = n-2, \dots, 0$.
>
> Gray-to-Binary conversion: $B_{n-1} = G_{n-1}$, and $B_i = B_{i+1} \oplus G_i$ for $i = n-2, \dots, 0$.
>
> *(Bolton Ch. 10; Floyd Ch. 2)*

### 1.3 Logic gates, Boolean algebra, and Karnaugh maps

Combinational logic outputs depend **only on the present inputs**, with no internal memory. Basic gates implement Boolean operations: **AND** ($A \cdot B$), **OR** ($A + B$), **NOT** ($\bar{A}$), **NAND** ($\overline{AB}$), **NOR** ($\overline{A+B}$), **XOR** ($A \oplus B = \bar{A}B + A\bar{B}$, output $1$ when inputs differ), and **XNOR** (equivalence, output $1$ when inputs match). **NAND** and **NOR** are **universal gates** because any Boolean function can be built exclusively from either gate type *(Floyd Ch. 3)*.

Two algebraic identities simplify hardware interlocks and convert between active-high and active-low logic, known as **De Morgan's theorems**:

$$\overline{A \cdot B} = \bar{A} + \bar{B}, \qquad \overline{A + B} = \bar{A} \cdot \bar{B}$$

Every truth table can be written in canonical **Sum-of-Products (SOP)** form by OR-ing the **minterms** (product terms where $F = 1$). Minimizing SOP expressions reduces gate count, PCB area, and propagation delay. A **Karnaugh map (K-map)** arranges minterms in a 2D grid whose rows and columns follow **Gray-code order** (`00, 01, 11, 10`) so geometrically adjacent cells (including wrap-around edges) differ by one variable. Grouping adjacent `1` cells into the largest power-of-two rectangles ($1, 2, 4, 8, \dots$) eliminates one variable per doubling of group size *(Floyd Ch. 4; Alciatore & Histand Ch. 6)*.

![[digital-logic-01-gates-kmap.webp|480]]
*Left: 3.3 V CMOS output/input voltage bands and noise margins ($NM_H = NM_L = 0.59\text{ V}$). Right: 3-variable Karnaugh map minimizing $F(A,B,C) = \sum m(1,3,5,6,7)$ into $F = C + AB$ for Worked Example 1. Drawn from Floyd Ch. 4 and Alciatore & Histand Ch. 6.*

> [!tip] Quick fact
> Every K-map group size must be an exact power of $2$ ($1, 2, 4, 8, 16$). Always circle **essential prime implicants** first (groups covering a `1` that no other valid group can reach), and remember that K-maps wrap around both horizontally (left-to-right columns) and vertically (top-to-bottom rows) *(Floyd Ch. 4)*.

> [!example] Worked Example 1. Absolute Encoder Gray Code, Two's Complement Error, and Interlock K-Map
> (a) A 4-bit absolute rotary encoder on an indexing table outputs Gray code `1101`. Determine the corresponding natural binary value, decimal sector number ($0\text{--}15$), and shaft angle in degrees. (b) Inside an 8-bit embedded controller, the position setpoint is $+45$ counts and the encoder feedback is $+63$ counts; express the signed error $e = 45 - 63 = -18$ in 8-bit two's complement binary and hexadecimal. (c) A hydraulic press alarm/override circuit activates ($F = 1$) for input minterms $F(A, B, C) = \sum m(1, 3, 5, 6, 7)$, where $A$ is over-pressure, $B$ is oil over-temperature, and $C$ is manual test/trip. Minimize $F$ using a 3-variable K-map. *(Adapted from Bolton Ch. 10 and Floyd Ch. 2, 4)*
>
> **Basis.** 4-bit full-circle resolution $= 360^\circ / 2^4 = 22.5^\circ/\text{sector}$; 8-bit two's complement sign-bit weight $-128$; SOP minimization on a 3-variable Gray-ordered K-map.
>
> **Step 1. Convert Gray code `1101` to natural binary and shaft angle.**
> Copy the MSB directly, then XOR each previous binary bit with the next Gray bit:
> $$B_3 = G_3 = 1$$
> $$B_2 = B_3 \oplus G_2 = 1 \oplus 1 = 0$$
> $$B_1 = B_2 \oplus G_1 = 0 \oplus 0 = 0$$
> $$B_0 = B_1 \oplus G_0 = 0 \oplus 1 = 1$$
> Thus binary $= (1001)_2 = 8 + 1 = 9_{10}$.
> $$\theta = 9 \times \frac{360^\circ}{16} = 9 \times 22.5^\circ = 202.50^\circ$$
>
> **Step 2. Encode $e = -18$ in 8-bit two's complement and hexadecimal.**
> Write $+18$ in 8-bit binary:
> $$+18_{10} = (0001\ 0010)_2$$
> Invert every bit (one's complement):
> $$\text{1's comp} = (1110\ 1101)_2$$
> Add $1$ to form two's complement:
> $$-18_{10} = (1110\ 1101)_2 + 1 = (1110\ 1110)_2$$
> Verification by bit weights: $-128 + 64 + 32 + 8 + 4 + 2 = -18$.
> Group into 4-bit nibbles for hex: `1110` $= \text{E}$, `1110` $= \text{E}$, giving `0xEE`.
>
> **Step 3. Minimize $F(A,B,C) = \sum m(1, 3, 5, 6, 7)$ on the K-map.**
> Plotting the minterms in the Gray-ordered map (Figure 1, right):
> - **Group 1 (4-cell quad):** covers $m_1(001)$, $m_3(011)$, $m_5(101)$, and $m_7(111)$. Both $A$ and $B$ change across this quad while $C = 1$ stays constant, yielding the term $C$.
> - **Group 2 (2-cell pair):** covers $m_6(110)$ and $m_7(111)$ (overlapping $m_7$ to maximize group size). Variable $C$ changes while $A = 1$ and $B = 1$ stay constant, yielding the term $AB$.
>
> Combining both essential prime implicants:
> $$F(A, B, C) = C + AB$$
> The minimized circuit needs only one 2-input AND gate and one 2-input OR gate instead of five 3-input AND gates.
>
> > [!success] Answer
> > (a) Binary `1001`, decimal sector $9$, shaft angle $\theta = 202.50^\circ$; (b) `11101110` (`0xEE`); (c) $F = C + AB$.

## 2. Sequential logic, flip-flops, counters, and finite state machines

A combinational gate forgets its inputs the instant a pushbutton is released. Real machines require **state memory**: a press must stay clamped after the momentary Start button opens, an encoder counter must accumulate net revolutions across both directions, and a packaging line must step cleanly from clamping to drilling to retracting. **Sequential logic circuits** add feedback storage elements so outputs depend on both present inputs and stored past state *(Floyd Ch. 7; Alciatore & Histand Ch. 6)*.

### 2.1 Latches, switch debouncing, and edge-triggered flip-flops

A **latch** is level-sensitive (transparent whenever its enable input is active), whereas a **flip-flop** is **edge-triggered**, sampling its data input only on a rising ($\uparrow$) or falling ($\downarrow$) clock transition. Mechanical pushbuttons and limit switches physically bounce for $2\text{ to }20\text{ ms}$ upon contact closure, and generates dozens of false logic pulses if wired directly to a counter. Passing a single-pole double-throw (SPDT) switch through a cross-coupled **SR NAND latch** (or an RC filter + Schmitt trigger, or a software debounce timer) locks onto the very first contact closure and ignores all subsequent bounces *(Alciatore & Histand Ch. 6; Bolton Ch. 11)*.

Four flip-flop behaviors appear throughout digital control hardware *(Floyd Ch. 7)*:

| Flip-flop type | Inputs | Next state $Q^+$ at active clock edge | Primary mechatronic use |
|---|---|---|---|
| **D (Data / Delay)** | $D$ | $Q^+ = D$ | Registers, pipeline stages, synchronizers, shift registers |
| **JK** | $J, K$ | $00$: hold; $01$: reset ($0$); $10$: set ($1$); $11$: toggle ($\bar{Q}$) | General sequential logic, programmable counters |
| **T (Toggle)** | $T$ | $T=0$: hold; $T=1$: toggle ($\bar{Q}$) | Frequency dividers ($\div 2$ per stage), binary counters |
| **SR (Set-Reset)** | $S, R$ | $00$: hold; $01$: $0$; $10$: $1$; $11$: invalid/forbidden | Hardware switch debouncing (as unclocked latch) |

### 2.2 Synchronous timing constraints and maximum clock frequency

In a synchronous digital system (including every microcontroller CPU and FPGA), a launching flip-flop feeds combinational logic that drives a capturing flip-flop on the same clock. Three physical timing parameters govern whether data transfers cleanly without **metastability** (an indeterminate voltage halfway between $0$ and $1$) *(Floyd Ch. 7; Cetinkunt Ch. 8)*:

- **Clock-to-Q propagation delay ($t_{cq}$):** time after the active clock edge until the launching flip-flop output $Q$ settles.
- **Setup time ($t_{su}$):** minimum time the input $D$ must remain stable **before** the capturing clock edge.
- **Hold time ($t_h$):** minimum time the input $D$ must remain stable **after** the capturing clock edge.

To prevent **setup-time violations**, the clock period $T_{\text{clk}}$ must exceed the worst-case (longest) combinational path delay plus any adverse clock skew $t_{\text{skew}}$:

$$T_{\text{clk}} \ge T_{\min} = t_{cq,\max} + t_{\text{comb,max}} + t_{su} + t_{\text{skew}}, \qquad f_{\max} = \frac{1}{T_{\min}}$$

To prevent **hold-time violations** (new data racing through too fast and overwriting the old bit during the hold window), the shortest path delay must satisfy:

$$t_{cq,\min} + t_{\text{comb,min}} \ge t_h + t_{\text{skew}}$$

Note an important distinction: slowing down the clock fixes a setup violation, but **changing the clock frequency never fixes a hold-time violation** because both sides of the hold inequality are independent of $T_{\text{clk}}$ *(Floyd Ch. 7)*.

### 2.3 Registers, counters, and finite state machines

Cascading $n$ D flip-flops on a shared clock creates an $n$-bit **parallel register** (storing a byte or word) or a **shift register** (moving bits serially from one flip-flop to the next on each clock edge, widely used for serial-to-parallel GPIO expansion and SPI transceivers). Cascading $n$ toggle flip-flops builds an $n$-bit **binary counter** with **modulus** $M = 2^n$ (counting $0$ to $2^n - 1$ before rolling over). In an **asynchronous (ripple) counter**, each stage clocks the next, so propagation delays add up ($n\,t_{pd}$) and create transient decode glitches. In a **synchronous counter**, every flip-flop shares the same master clock and updates simultaneously, which supports much higher frequencies *(Floyd Ch. 8; Bolton Ch. 11)*.

For cyclic machine sequencing, engineers formalize control logic as a **Finite State Machine (FSM)** containing a finite set of discrete states stored in a state register, input-driven transitions, and actuator outputs *(Cetinkunt Ch. 8; Alciatore & Histand Ch. 6)*:

> [!info] Moore vs. Mealy Finite State Machine
> A **Moore machine** produces outputs that depend **solely on the current state**, so outputs change synchronously only after a clock edge updates the state register. A **Mealy machine** produces outputs that depend on **both the current state and the present inputs**, allowing faster one-cycle reaction to inputs at the cost of propagating input glitches directly to outputs.
>
> Industrial machine controllers strongly favor **Moore machines** for actuator outputs because every state corresponds to a safe, known physical valve or motor configuration (for example, `S0: IDLE`, `S1: CLAMP`, `S2: DRILL`, `S3: RETRACT`), and noisy limit-switch transitions cannot momentarily chatter a solenoid between clock ticks.
>
> *(Cetinkunt Ch. 8; Floyd Ch. 8)*

![[digital-logic-02-flipflops-fsm.webp|480]]
*Left: Rising-edge D flip-flop timing diagram showing setup time ($t_{su}$), hold time ($t_h$), and clock-to-Q delay ($t_{cq}$). Right: 4-state Moore FSM for an automated pneumatic drill press with hardware safe-state override. Drawn from Floyd Ch. 7 and Cetinkunt Ch. 8.*

> [!tip] Quick fact
> An $n$-bit binary counter has $2^n$ distinct states and divides its input clock frequency by $2^n$ at the MSB output. To build a modulus-$M$ counter (for example, a decade counter with $M = 10$), you need at least $n = \lceil \log_2 M \rceil$ flip-flops ($n = 4$ for $M = 10$, truncating the unused states $10\text{--}15$) *(Floyd Ch. 8)*.

> [!example] Worked Example 2. Synchronous Timing Budget and 16-Bit Hardware Counter Overflow
> (a) A synchronous digital controller stage uses edge-triggered D flip-flops with $t_{cq,\max} = 6.5\text{ ns}$, $t_{cq,\min} = 4.0\text{ ns}$, $t_{su} = 3.5\text{ ns}$, and $t_h = 2.5\text{ ns}$. The combinational logic between flip-flops has $t_{\text{comb,max}} = 18.0\text{ ns}$ and $t_{\text{comb,min}} = 2.0\text{ ns}$, and worst-case clock skew is $t_{\text{skew}} = 1.0\text{ ns}$. Find the minimum clock period $T_{\min}$, maximum clock frequency $f_{\max}$, and verify whether the hold-time constraint is satisfied. (b) A 16-bit synchronous binary up-counter is driven by an $8\text{ MHz}$ system clock through a divide-by-$64$ prescaler. Determine the counter tick frequency, tick resolution in microseconds, and full overflow period in milliseconds. *(Adapted from Floyd Ch. 7, 8 and Bolton Ch. 11)*
>
> **Basis.** Worst-case adverse clock skew applied to both setup and hold equations; 16-bit unsigned counter modulus $M = 2^{16} = 65{,}536$.
>
> **Step 1. Compute minimum clock period and maximum clock frequency.**
> $$T_{\min} = t_{cq,\max} + t_{\text{comb,max}} + t_{su} + t_{\text{skew}} = 6.5\text{ ns} + 18.0\text{ ns} + 3.5\text{ ns} + 1.0\text{ ns} = 29.00\text{ ns}$$
> $$f_{\max} = \frac{1}{T_{\min}} = \frac{1}{29.00 \times 10^{-9}\text{ s}} = 34.48 \times 10^6\text{ Hz} = 34.48\text{ MHz}$$
>
> **Step 2. Check the hold-time constraint.**
> $$\text{Shortest path delay} = t_{cq,\min} + t_{\text{comb,min}} = 4.0\text{ ns} + 2.0\text{ ns} = 6.0\text{ ns}$$
> $$\text{Required hold window} = t_h + t_{\text{skew}} = 2.5\text{ ns} + 1.0\text{ ns} = 3.5\text{ ns}$$
> Because $6.0\text{ ns} \ge 3.5\text{ ns}$, the circuit satisfies the hold-time constraint with a positive margin of $2.5\text{ ns}$.
>
> **Step 3. Calculate 16-bit counter tick rate, resolution, and overflow period.**
> $$f_{\text{tick}} = \frac{f_{\text{clk}}}{P} = \frac{8 \times 10^6\text{ Hz}}{64} = 125{,}000\text{ Hz} = 125\text{ kHz}$$
> $$t_{\text{tick}} = \frac{1}{f_{\text{tick}}} = \frac{1}{125{,}000\text{ Hz}} = 8.00 \times 10^{-6}\text{ s} = 8.00\ \mu\text{s}$$
> $$T_{\text{overflow}} = \frac{2^{16}}{f_{\text{tick}}} = \frac{65{,}536}{125{,}000\text{ Hz}} = 0.524288\text{ s} = 524.288\text{ ms}$$
>
> > [!success] Answer
> > (a) $T_{\min} = 29.00\text{ ns}$, $f_{\max} = 34.48\text{ MHz}$, hold-time satisfied with $2.5\text{ ns}$ margin; (b) $f_{\text{tick}} = 125\text{ kHz}$, $t_{\text{tick}} = 8.00\ \mu\text{s}$, $T_{\text{overflow}} = 524.288\text{ ms}$.

## 3. Microcontroller architecture, memory, and hardware peripherals

Pop open a 3D printer control board, a brushless drone ESC, or an automotive ABS module, and you will find a single square plastic IC package (often $7\text{ mm} \times 7\text{ mm}$) doing the work of an entire rack of discrete logic chips. Unlike a desktop **microprocessor (MPU)** that needs external RAM, external flash chips, and external I/O bridges to function, a **microcontroller (MCU)** integrates a CPU core, non-volatile program memory, volatile data memory, timers, ADCs, PWM generators, and serial buses onto one piece of silicon *(Alciatore & Histand Ch. 7; Bolton Ch. 13)*.

### 3.1 Harvard vs. Von Neumann architecture and memory map

Most embedded microcontrollers (AVR, PIC, ARM Cortex-M) use a **Harvard architecture** (or modified Harvard), which provides **separate physical buses** for program instructions (in **Flash**) and runtime data (in **SRAM**). Because the CPU fetches the next machine instruction from Flash at the exact same clock cycle it reads or writes a sensor variable in SRAM, throughput doubles and deterministic single-cycle execution becomes possible. By contrast, a classic **Von Neumann architecture** shares one bus for both instructions and data, which creates a fetch/data bottleneck *(Bolton Ch. 13; Alciatore & Histand Ch. 7)*.

Three on-chip memory types serve distinct physical roles:
- **Flash (non-volatile):** retains compiled firmware and lookup tables when power is removed; written in pages during programming ($10^4\text{--}10^5$ erase cycles).
- **SRAM (volatile):** fast read/write storage for control-loop variables, sensor buffers, and the ISR call stack; clears on power loss.
- **EEPROM / FRAM (non-volatile, byte-addressable):** stores calibration offsets, PID gains, and machine cycle counters that survive power-down.

Every hardware peripheral (GPIO port, timer counter, ADC result, UART shift register) appears as a **memory-mapped register** at a fixed hexadecimal address. Setting a single bit in a `GPIO_ODR` register directly closes a CMOS transistor switch on that physical IC pin *(Alciatore & Histand Ch. 7)*.

### 3.2 Hardware timers, PWM generation, and quadrature decoding

Generating a $20\text{ kHz}$ motor PWM waveform in software (`delay_us()`) locks up the CPU and suffers severe timing jitter. Instead, microcontrollers offload waveform timing to dedicated **hardware timer peripherals** driven by the system clock $f_{\text{clk}}$ *(Bolton Ch. 14; Cetinkunt Ch. 9)*:

1. A programmable **prescaler** $P$ divides $f_{\text{clk}}$ down to the counter tick rate $f_{\text{tick}} = f_{\text{clk}} / P$.
2. The counter register `CNT` increments from $0$ up to the **Auto-Reload Register (`ARR`)**, then resets to $0$ on the next tick (total of $ARR + 1$ ticks per period).
3. A **Capture/Compare Register (`CCR`)** compares continuously against `CNT`: the PWM pin stays HIGH while `CNT < CCR` and drops LOW when `CNT >= CCR`.

This mechanism yields exact, jitter-free PWM frequency, duty cycle $D$, average motor voltage $V_{\text{avg}} = D\,V_{\text{bus}}$ (connecting directly to the H-bridge power stage in [[Mechatronic architecture & interfacing]]), and effective bit resolution:

$$f_{\text{PWM}} = \frac{f_{\text{clk}}}{P\,(ARR + 1)}, \qquad D = \frac{CCR}{ARR + 1}, \qquad N_{\text{PWM}} = \log_2(ARR + 1)\text{ bits}$$

Notice the fundamental **frequency-resolution trade-off**: raising $f_{\text{PWM}}$ (for example, pushing above the $20\text{ kHz}$ human hearing threshold to silence motor whine) forces a smaller $ARR$, which reduces the number of discrete duty-cycle steps $N_{\text{PWM}}$ unless $f_{\text{clk}}$ is increased *(Cetinkunt Ch. 9)*.

For motion feedback, modern MCUs also include **hardware quadrature encoder interfaces** inside their timer blocks. Wiring an incremental encoder's $A$ and $B$ channels directly to the timer pins automatically increments or decrements `CNT` on every rising and falling edge (**X4 decoding**, multiplying native PPR by $4$) with zero CPU overhead.

### 3.3 On-chip SAR ADC conversion timing

Most microcontrollers embed a 10-bit or 12-bit **Successive Approximation Register (SAR) ADC** behind an analog multiplexer. Before converting, an internal sample-and-hold capacitor charges for $N_{\text{samp}}$ ADC clock cycles (requiring low source impedance $R_{\text{out}}$ to avoid the loading error derived in Section 6.1 of [[Mechatronic architecture & interfacing]]); then the SAR binary-search engine resolves one bit per ADC clock cycle:

$$t_{\text{conv}} = \frac{N_{\text{samp}} + N_{\text{bits}} + 0.5}{f_{\text{ADC}}}$$

For example, a 12-bit SAR ADC clocked at $f_{\text{ADC}} = 12\text{ MHz}$ with $N_{\text{samp}} = 13.5$ sampling cycles completes one sample in $(13.5 + 12.5)/12\text{ MHz} = 2.17\ \mu\text{s}$ ($461\text{ kSPS}$), fast enough to feed a $10\text{ kHz}$ motor current loop via DMA without blocking the CPU *(Bolton Ch. 14)*.

### 3.4 Board-level serial communication: UART, SPI, and $\text{I}^2\text{C}$

Sensors (IMUs, pressure transducers, external ADCs) and motor driver ICs sit millimeters away on the same PCB. Rather than burning 16 parallel GPIO pins per chip, microcontrollers talk to them over three standard serial buses *(Alciatore & Histand Ch. 7; Bolton Ch. 15)*:

| Bus | Signal wires | Clocking & duplex | Typical speed | Addressing & key engineering trade-off |
|---|---|---|---|---|
| **UART** | 2 (`TX`, `RX`) + GND | Asynchronous (shared baud rate), full-duplex | $9.6\text{ kbps}$ to $1\text{ Mbps}$ | Point-to-point only; framed with 1 start bit, 8 data bits, optional parity, 1 stop bit (8N1 = $10\text{ bits/byte}$); clock mismatch must stay under $\approx 2\%$ |
| **SPI** | 4 (`SCLK`, `MOSI`, `MISO`, `CS`) | Synchronous (master clock), full-duplex | $1\text{ to }50\text{ MHz}$ | One dedicated Chip-Select (`CS`) pin per slave; fastest board-level bus for high-rate IMUs, external ADCs, and SD cards |
| **$\text{I}^2\text{C}$** | 2 (`SDA`, `SCL`) + GND | Synchronous, half-duplex, open-drain with pull-ups | $100\text{ kHz}$ (Std), $400\text{ kHz}$ (Fast), $1\text{ MHz}$ | 7-bit software address (up to 112 devices on 2 wires); built-in ACK bit per byte; pull-up resistors ($2.2\text{--}10\text{ k}\Omega$) + bus capacitance limit speed and cable length |

For asynchronous UART, the effective payload byte rate is always lower than the raw baud rate because of framing overhead:

$$R_{\text{byte}} = \frac{\text{Baud rate}}{N_{\text{bits/frame}}}, \qquad t_{\text{packet}} = \frac{N_{\text{bytes}} \times N_{\text{bits/frame}}}{\text{Baud rate}}$$

![[digital-logic-03-mcu-peripherals.webp|480]]
*Left: Harvard microcontroller architecture showing separate Flash instruction and SRAM data buses plus memory-mapped peripherals. Right: Hardware timer up-counter (`ARR = 3599`, `CCR = 1350`) generating a 20 kHz, 37.5% duty-cycle PWM waveform for Worked Example 3. Drawn from Bolton Ch. 13, 14 and Alciatore & Histand Ch. 7.*

> [!tip] Quick fact
> In 8N1 UART framing (8 data bits, No parity, 1 stop bit), every transmitted byte requires **10 bit times** (1 start bit + 8 data bits + 1 stop bit). Therefore, $115{,}200\text{ bps}$ delivers at most $11{,}520\text{ bytes/s}$, not $14{,}400\text{ bytes/s}$ ($115{,}200/8$) *(Alciatore & Histand Ch. 7)*.

> [!example] Worked Example 3. MCU Hardware Timer PWM Configuration and UART Telemetry Budget
> (a) A 32-bit ARM Cortex-M microcontroller clocked at $f_{\text{clk}} = 72\text{ MHz}$ drives a $24\text{ V}$ DC motor H-bridge with a hardware timer using prescaler $P = 1$. The designer wants an ultrasonic switching frequency of $f_{\text{PWM}} = 20\text{ kHz}$ to eliminate audible whine. Find the required Auto-Reload Register value `ARR`, the effective PWM resolution in bits, and the Compare Register value `CCR` needed to produce an average armature voltage of $V_{\text{avg}} = 9.00\text{ V}$. (b) The same MCU transmits 12-byte telemetry packets over UART at $115{,}200\text{ bps}$ (8N1 framing) at $500\text{ Hz}$. Calculate the single-packet transmission time and percentage UART bus utilization. *(Adapted from Bolton Ch. 14 and Alciatore & Histand Ch. 7)*
>
> **Basis.** Edge-aligned up-counting PWM timer; ideal H-bridge $V_{\text{avg}} = D\,V_{\text{bus}}$; 8N1 UART uses $10\text{ bits/byte}$.
>
> **Step 1. Compute `ARR` and PWM bit resolution.**
> $$ARR + 1 = \frac{f_{\text{clk}}}{P\,f_{\text{PWM}}} = \frac{72 \times 10^6\text{ Hz}}{(1)(20 \times 10^3\text{ Hz})} = 3600\text{ ticks}$$
> $$ARR = 3600 - 1 = 3599$$
> $$N_{\text{PWM}} = \log_2(3600) = \frac{\ln(3600)}{\ln(2)} = 11.81\text{ bits}$$
>
> **Step 2. Compute duty cycle and `CCR` for $V_{\text{avg}} = 9.00\text{ V}$.**
> $$D = \frac{V_{\text{avg}}}{V_{\text{bus}}} = \frac{9.00\text{ V}}{24.0\text{ V}} = 0.375 \quad (37.5\%)$$
> $$CCR = D\,(ARR + 1) = (0.375)(3600) = 1350$$
> (The PWM pin stays HIGH for $1350 / 72\text{ MHz} = 18.75\ \mu\text{s}$ and LOW for $31.25\ \mu\text{s}$ inside each $50\ \mu\text{s}$ period.)
>
> **Step 3. Compute UART packet transmission time and bus utilization.**
> $$R_{\text{byte}} = \frac{115{,}200\text{ bits/s}}{10\text{ bits/byte}} = 11{,}520\text{ bytes/s}$$
> $$t_{\text{packet}} = \frac{12\text{ bytes} \times 10\text{ bits/byte}}{115{,}200\text{ bits/s}} = \frac{120\text{ bits}}{115{,}200\text{ bits/s}} = 1.0417 \times 10^{-3}\text{ s} = 1.042\text{ ms}$$
> At $500\text{ packets/s}$ (one packet every $2.00\text{ ms}$):
> $$\text{Bus utilization} = \frac{t_{\text{packet}}}{T_{\text{pkt}}} \times 100\% = \frac{1.0417\text{ ms}}{2.00\text{ ms}} \times 100\% = 52.08\%$$
> The link is feasible (under $100\%$), leaving $47.92\%$ idle margin; using DMA for UART transmit ensures the CPU spends virtually zero cycles waiting for bytes to shift out.
>
> > [!success] Answer
> > (a) `ARR = 3599`, PWM resolution $= 11.81\text{ bits}$, `CCR = 1350` ($D = 37.5\%$); (b) $t_{\text{packet}} = 1.042\text{ ms}$, bus utilization $= 52.08\%$.

## 4. Embedded real-time firmware design and digital control implementation

Section 7 of [[Mechatronic architecture & interfacing]] established *why* motion controllers need hard real-time determinism and proved the Liu-Layland Rate-Monotonic schedulability bound $U = \sum (C_i / T_i) \le n(2^{1/n} - 1)$. Turning those timing budgets into reliable embedded C firmware requires choosing the right software architecture, protecting shared variables across interrupts, and discretizing continuous control laws without numerical overflow or integrator windup *(Cetinkunt Ch. 9; Bolton Ch. 21)*.

### 4.1 Bare-metal superloop + ISR vs. RTOS

Embedded firmware falls into two structural patterns *(Cetinkunt Ch. 9)*:

- **Bare-metal superloop + hardware ISRs:** A single `while(1)` background loop handles slow non-critical jobs (display updates, diagnostics, serial command parsing), while fixed-period hardware timer interrupts execute hard real-time control loops (ADC read, PID math, PWM update) with microsecond determinism. It uses minimal RAM and has zero OS overhead, and is standard on single-axis motor drives and appliance MCUs.
- **Real-Time Operating System (RTOS, such as FreeRTOS or Zephyr):** Splits complex firmware (motion control, Ethernet/CAN stack, logging, UI) into independent prioritized **tasks** scheduled preemptively by a tick timer. Tasks coordinate via **queues** (passing sensor packets safely) and **mutexes** (locking shared peripherals like an SPI bus).

Two classic software hazards cause field failures in real-time embedded systems:
1. **Shared-data corruption and missing `volatile`:** If an ISR updates a global variable `encoder_count` that the main loop reads, an optimizing compiler may cache `encoder_count` in a CPU register and never notice the ISR changed it unless declared `volatile`. Reading a multi-byte variable (like a 32-bit integer on an 8-bit MCU) mid-update causes a **torn read** unless briefly wrapped in an interrupt-disabled **critical section**.
2. **Priority inversion (RTOS):** Occurs when a **high-priority task** waits on a mutex currently held by a **low-priority task**, while a **medium-priority task** preempts the low-priority task indefinitely, and starves the high-priority control loop. Industrial RTOS mutexes prevent this via **priority inheritance**, temporarily boosting the low-priority mutex holder to the high-priority task's level until it releases the lock *(Cetinkunt Ch. 9)*.

### 4.2 Discrete-time digital PID control and anti-windup

Continuous-time PID control ($u(t) = K_p e(t) + K_i \int e(\tau)\,d\tau + K_d \frac{de}{dt}$) cannot run directly on a microcontroller that sees only discrete samples $e[k] = r[k] - y[k]$ spaced by sampling period $T_s$. Approximating the integral by backward rectangular (Euler) summation and the derivative by backward finite difference gives the standard **positional digital PID difference equation** *(Bolton Ch. 19; Cetinkunt Ch. 9)*:

$$P[k] = K_p\,e[k]$$

$$I[k] = I[k-1] + K_i\,T_s\,e[k]$$

$$D[k] = K_d\,\frac{e[k] - e[k-1]}{T_s}$$

$$u_{\text{raw}}[k] = P[k] + I[k] + D[k]$$

Three practical modifications separate textbook equations from working industrial firmware:
1. **Actuator saturation and anti-windup (clamping):** Physical PWM duty cycles cannot exceed $100\%$ (nor drop below $0\%$ on a unidirectional drive). If a large step setpoint saturates the output at $100\%$ while the integrator $I[k]$ keeps summing positive error every millisecond, $I[k]$ grows to an enormous value (**integrator windup**), which causes severe overshoot and slow recovery after the error crosses zero. **Conditional integration (clamping)** stops updating $I[k]$ whenever $u_{\text{raw}}[k]$ is saturated in the same direction as the error $e[k]$ *(Bolton Ch. 19)*.
2. **Derivative on measurement (avoiding derivative kick):** A sudden step change in setpoint $r[k]$ makes $e[k] - e[k-1]$ huge for one sample, which fires a violent $D[k]$ spike into the motor drive (**derivative kick**). Replacing $(e[k] - e[k-1])/T_s$ with $-(y[k] - y[k-1])/T_s$ (and adding a first-order low-pass filter on $D$) eliminates setpoint kick while keeping full damping against physical disturbances.
3. **Watchdog and fail-safe reset:** As noted in [[Mechatronic architecture & interfacing]], firmware must kick the hardware **watchdog timer (WDT)** only from the main supervisory loop (never blindly inside a timer ISR, because the main loop could freeze while the timer ISR keeps kicking the watchdog!). Hardware **brown-out detection (BOD)** holds the MCU in reset if $V_{DD}$ sags, and prevents erratic writes to Flash or motor drivers.

![[digital-logic-04-rtos-pid-flow.webp|480]]
*Left: Discrete-time digital PID block diagram with actuator saturation clamp and conditional anti-windup feedback freezing $I[k]$. Right: Step-by-step controller output ($P$, $D$, $u_{\text{raw}}$, and clamped $u_{\text{out}}$) for Worked Example 4. Drawn from Bolton Ch. 19 and Cetinkunt Ch. 9.*

> [!tip] Quick fact
> Never reset (kick) a hardware watchdog timer inside a periodic timer ISR. If the main control loop deadlocks while interrupts remain enabled, the ISR will keep kicking the watchdog forever and mask a completely frozen machine *(Cetinkunt Ch. 9)*.

> [!example] Worked Example 4. Discrete-Time Digital PID with Conditional Anti-Windup
> An embedded microcontroller regulates a DC heater-blower stage at a sampling rate of $500\text{ Hz}$ ($T_s = 2.0\text{ ms} = 0.002\text{ s}$) with gains $K_p = 4.5\text{ \%/unit}$, $K_i = 50.0\text{ \%/(unit}\cdot\text{s)}$, and $K_d = 0.005\text{ \%}\cdot\text{s/unit}$. The PWM duty output is clamped to $[0\%, 100\%]$ with conditional anti-windup (freezing the integral accumulator $I[k] = I[k-1]$ whenever $u_{\text{raw}}[k]$ exceeds $100\%$ with $e[k] > 0$, or drops below $0\%$ with $e[k] < 0$). Starting from rest ($e[0] = 0$, $I[0] = 0$), compute $P[k]$, $I[k]$, $D[k]$, $u_{\text{raw}}[k]$, and final clamped output $u_{\text{out}}[k]$ for the first three samples: $e[1] = 15.0$, $e[2] = 12.0$, and $e[3] = 8.0$. *(Adapted from Bolton Ch. 19 and Cetinkunt Ch. 9)*
>
> **Basis.** Backward Euler integral approximation; backward-difference derivative; conditional integration clamping on upper saturation ($100\%$).
>
> **Step 1. Evaluate sample $k = 1$ ($e[1] = 15.0$, $e[0] = 0$, $I[0] = 0$).**
> $$P[1] = K_p\,e[1] = (4.5)(15.0) = 67.50\%$$
> $$I_{\text{cand}}[1] = I[0] + K_i\,T_s\,e[1] = 0 + (50.0)(0.002\text{ s})(15.0) = 1.50\%$$
> $$D[1] = K_d\,\frac{e[1] - e[0]}{T_s} = (0.005\text{ s})\frac{15.0 - 0}{0.002\text{ s}} = 37.50\%$$
> $$u_{\text{raw}}[1] = 67.50\% + 1.50\% + 37.50\% = 106.50\%$$
> Because $u_{\text{raw}}[1] = 106.50\% > 100\%$ and $e[1] > 0$, the actuator saturates at $u_{\text{out}}[1] = 100.0\%$ and conditional anti-windup freezes the integrator at $I[1] = I[0] = 0.00\%$.
>
> **Step 2. Evaluate sample $k = 2$ ($e[2] = 12.0$, $e[1] = 15.0$, $I[1] = 0.00\%$).**
> $$P[2] = (4.5)(12.0) = 54.00\%$$
> $$I_{\text{cand}}[2] = 0.00\% + (50.0)(0.002\text{ s})(12.0) = 1.20\%$$
> $$D[2] = (0.005\text{ s})\frac{12.0 - 15.0}{0.002\text{ s}} = -7.50\%$$
> $$u_{\text{raw}}[2] = 54.00\% + 1.20\% - 7.50\% = 47.70\%$$
> Because $0\% < 47.70\% < 100\%$, the output is unsaturated: $u_{\text{out}}[2] = 47.70\%$ and the integrator accepts $I[2] = 1.20\%$.
>
> **Step 3. Evaluate sample $k = 3$ ($e[3] = 8.0$, $e[2] = 12.0$, $I[2] = 1.20\%$).**
> $$P[3] = (4.5)(8.0) = 36.00\%$$
> $$I_{\text{cand}}[3] = 1.20\% + (50.0)(0.002\text{ s})(8.0) = 2.00\%$$
> $$D[3] = (0.005\text{ s})\frac{8.0 - 12.0}{0.002\text{ s}} = -10.00\%$$
> $$u_{\text{raw}}[3] = 36.00\% + 2.00\% - 10.00\% = 28.00\%$$
> Unsaturated: $u_{\text{out}}[3] = 28.00\%$ and $I[3] = 2.00\%$. (Notice that the negative derivative terms at $k = 2$ and $k = 3$ act as predictive braking as the error drops toward zero.)
>
> > [!success] Answer
> > $k=1$: $u_{\text{out}} = 100.0\%$ (clamped from $106.50\%$, $I[1] = 0.00\%$); $k=2$: $u_{\text{out}} = 47.70\%$ ($I[2] = 1.20\%$); $k=3$: $u_{\text{out}} = 28.00\%$ ($I[3] = 2.00\%$).

## 5. Programmable Logic Controller (PLC) hardware and scan-cycle execution

Open a NEMA 12 control panel next to a bottling conveyor, an injection molder, or a plant boiler, and you will not find a bare microcontroller PCB with $3.3\text{ V}$ header pins. Instead, clipped onto a steel **35 mm DIN rail**, sits a rugged modular **Programmable Logic Controller (PLC)** with screw-terminal blocks wired straight to $24\text{ V}$ DC proximity switches, $120/230\text{ V}$ AC motor contactors, and $4\text{--}20\text{ mA}$ pressure transmitters. PLCs were invented in 1968 (General Motors / Modicon) specifically to replace cabinets filled with hundreds of hardwired electromagnetic relays that took weeks to rewire every time a production line changed *(Petruzella Ch. 1; Bolton Ch. 20)*.

### 5.1 Modular PLC hardware architecture

A rack-mounted or modular DIN-rail PLC consists of four physical subsystems joined by a high-speed **backplane bus** *(Petruzella Ch. 2; Bolton Ch. 20)*:

1. **Power supply module:** Converts plant $120/230\text{ V}$ AC into regulated $24\text{ V}$ DC (and $5\text{ V}$ internal backplane logic). It powers the PLC electronics only; field actuators (solenoids, contactors) normally use a separate $24\text{ V}$ DC field supply so an external short circuit cannot brown out the CPU.
2. **CPU module:** Runs the user program deterministically, manages memory (**Input Image Table**, **Output Image Table**, internal relay bits, timer/counter registers, and retentive data memory), and drives an internal hardware watchdog that drops all outputs to OFF if a scan overruns its timeout (typically $100\text{--}500\text{ ms}$).
3. **Discrete I/O modules:** Every input channel passes through an **optocoupler** (providing $1.5\text{--}2.5\text{ kV}$ galvanic isolation, identical in principle to Section 6.3 of [[Mechatronic architecture & interfacing]]) and an RC debounce filter ($1\text{--}10\text{ ms}$). Output modules come in three switching types:
   - **Transistor (DC only, sourcing PNP or sinking NPN):** Fast switching (kHz capable), no mechanical wear, $0.5\text{--}2\text{ A}$ per channel; used for DC solenoids and stepper pulses.
   - **Triac (AC only):** Solid-state AC switching ($24\text{--}240\text{ V}$ AC), no contact arcing, zero-crossing turn-off; used for AC solenoids and indicator lamps.
   - **Electromechanical relay (AC or DC):** Full galvanic isolation per contact, handles up to $2\text{--}5\text{ A}$ AC or DC, slowest switching ($5\text{--}15\text{ ms}$) and finite mechanical life ($10^5\text{--}10^6$ cycles).
4. **Analog and specialty I/O modules:** Multi-channel 12-bit to 16-bit ADC/DAC cards supporting $4\text{--}20\text{ mA}$, $0\text{--}10\text{ V}$, RTD/thermocouple inputs, plus **High-Speed Counter (HSC)** cards for quadrature encoders and flow-meter pulses faster than the PLC scan rate.

### 5.2 The deterministic PLC scan cycle and worst-case latency

Unlike an event-driven desktop program, a PLC executes an endless, deterministic **four-stage scan cycle** *(Petruzella Ch. 5; Bolton Ch. 20)*:

1. **Input Scan:** Copies the physical electrical state of every input terminal into the **Input Image Table** in RAM. Inputs are *not* sampled again mid-scan, so every rung sees a consistent snapshot.
2. **Program Scan:** Evaluates the user logic (ladder rungs or Structured Text) strictly **top-to-bottom, left-to-right**, reading from the Input Image Table and writing results into the **Output Image Table**.
3. **Output Scan:** Transfers the finalized Output Image Table to the physical output terminals all at once.
4. **Housekeeping:** Services HMI/SCADA communications, internal diagnostics, and resets the scan watchdog timer.

The total time for one loop is the **scan time** $T_{\text{scan}}$ (typically $1\text{ to }20\text{ ms}$, depending on program size and I/O count). Because physical inputs are sampled only once per scan, response latency depends on when an event arrives relative to the Input Scan *(Petruzella Ch. 5)*:

$$t_{\text{best}} = T_{\text{scan}} + t_{\text{in}} + t_{\text{out}}, \qquad t_{\text{worst}} = 2\,T_{\text{scan}} + t_{\text{in}} + t_{\text{out}}$$

where $t_{\text{in}}$ is the input module hardware filter delay and $t_{\text{out}}$ is the output module switching delay (relay pull-in or transistor turn-on). In the worst case, a sensor switches ON right *after* Scan 1's Input Scan closes; the CPU completely misses it during Scan 1, reads it at the start of Scan 2, and energizes the output at the end of Scan 2 (nearly two full scan periods later).

To guarantee that a PLC never misses a brief sensor pulse, both the pulse ON time and OFF time must exceed $T_{\text{scan}} + t_{\text{in}}$. For a $50\%$ duty-cycle square wave (such as a proximity sensor counting gear teeth), the maximum guaranteed detectable frequency on a standard discrete input is:

$$f_{\max,\text{PLC}} = \frac{1}{2\,(T_{\text{scan}} + t_{\text{in}})}$$

Any signal faster than $f_{\max,\text{PLC}}$ requires a **High-Speed Counter (HSC)** hardware module or an interrupt-driven immediate input *(Petruzella Ch. 5; Bolton Ch. 20)*.

### 5.3 Fail-safe NC field wiring and $4\text{--}20\text{ mA}$ analog scaling

Two industrial standards protect plants against broken wires and loose terminal screws *(Petruzella Ch. 6; Bolton Ch. 20)*:

- **Fail-safe Normally Closed (NC) wiring for Stop and Safety devices:** Physical Stop pushbuttons, Emergency-Stop mushrooms, thermal overload contacts, and high-level cutoffs are wired **Normally Closed (NC)** so $24\text{ V}$ flows continuously into the PLC input during normal operation (`1` = healthy/unpressed). If a technician presses Stop, **or if a wire vibrates loose or a fuse blows**, the input drops to $0\text{ V}$ (`0`) and shuts the machine down safely. Wiring a Stop button Normally Open (NO) is dangerous because a broken wire makes the Stop button dead while the machine keeps running.
- **Live-zero $4\text{--}20\text{ mA}$ analog loops:** Current loops are immune to cable resistance voltage drop ($I$ is constant along a series loop). Setting zero engineering scale at $4\text{ mA}$ instead of $0\text{ mA}$ gives a built-in diagnostic: $4\text{ mA}$ means $0\%$ reading, whereas $0\text{ mA}$ (or $< 3.5\text{ mA}$) immediately flags a broken sensor wire or dead transmitter. Linear scaling from raw ADC integer count $N_{\text{raw}}$ (spanning $N_{\min}$ to $N_{\max}$) to engineering units $E$ (spanning $E_{\min}$ to $E_{\max}$) uses:

$$E = E_{\min} + \left(\frac{N_{\text{raw}} - N_{\min}}{N_{\max} - N_{\min}}\right)(E_{\max} - E_{\min})$$

![[digital-logic-05-plc-scan-cycle.webp|480]]
*Left: Four-stage deterministic PLC scan cycle using Input and Output Image Tables. Right: Worst-case 2-scan I/O response latency decomposition ($t_{\text{worst}} = 25.0\text{ ms}$) for Worked Example 5. Drawn from Petruzella Ch. 5 and Bolton Ch. 20.*

> [!tip] Quick fact
> In a $4\text{--}20\text{ mA}$ industrial loop, $4\text{ mA}$ is $0\%$ of span, $12\text{ mA}$ is $50\%$ of span, and $20\text{ mA}$ is $100\%$ of span. Any reading below $3.5\text{ mA}$ indicates an open wire or power failure, and any reading above $20.5\text{ mA}$ indicates an over-range fault or short circuit *(Petruzella Ch. 2; Bolton Ch. 20)*.

> [!example] Worked Example 5. PLC Scan Latency, Maximum Input Frequency, and $4\text{--}20\text{ mA}$ Scaling
> (a) A plant PLC has a total scan time $T_{\text{scan}} = 8.5\text{ ms}$, a discrete input hardware filter delay $t_{\text{in}} = 3.0\text{ ms}$, and an electromechanical relay output delay $t_{\text{out}} = 5.0\text{ ms}$. Determine the best-case response time, worst-case response time, and maximum guaranteed frequency of a $50\%$ duty-cycle proximity sensor wired to a standard discrete input. (b) A $4\text{--}20\text{ mA}$ pressure transmitter calibrated for $0\text{ to }16.0\text{ bar}$ is wired to a 12-bit PLC analog input card whose raw integer range is $0\text{ to }4095$ across $4\text{--}20\text{ mA}$. When the PLC reads raw count $N_{\text{raw}} = 2457$, calculate the loop current in mA and the measured pipeline pressure in bar. *(Adapted from Petruzella Ch. 2, 5 and Bolton Ch. 20)*
>
> **Basis.** Standard synchronous PLC scan without immediate I/O interrupts; linear 12-bit analog scaling ($N_{\min} = 0$, $N_{\max} = 4095$).
>
> **Step 1. Compute best-case and worst-case I/O response times.**
> $$t_{\text{best}} = T_{\text{scan}} + t_{\text{in}} + t_{\text{out}} = 8.5\text{ ms} + 3.0\text{ ms} + 5.0\text{ ms} = 16.5\text{ ms}$$
> $$t_{\text{worst}} = 2\,T_{\text{scan}} + t_{\text{in}} + t_{\text{out}} = 2(8.5\text{ ms}) + 3.0\text{ ms} + 5.0\text{ ms} = 25.0\text{ ms}$$
>
> **Step 2. Compute the maximum guaranteed $50\%$ duty-cycle input frequency.**
> $$f_{\max,\text{PLC}} = \frac{1}{2\,(T_{\text{scan}} + t_{\text{in}})} = \frac{1}{2\,(8.5\text{ ms} + 3.0\text{ ms})} = \frac{1}{0.023\text{ s}} = 43.48\text{ Hz}$$
> (If a shaft encoder or flowmeter generates pulses above $43\text{ Hz}$, it must be moved to a High-Speed Counter module.)
>
> **Step 3. Scale raw count $N_{\text{raw}} = 2457$ to loop current and pressure.**
> $$\text{Fraction of span} = \frac{N_{\text{raw}} - N_{\min}}{N_{\max} - N_{\min}} = \frac{2457 - 0}{4095 - 0} = 0.6000 \quad (60.00\%)$$
> $$I_{\text{loop}} = 4.0\text{ mA} + (0.6000)(20.0 - 4.0\text{ mA}) = 4.0 + 9.60 = 13.60\text{ mA}$$
> $$P = 0.0\text{ bar} + (0.6000)(16.0 - 0.0\text{ bar}) = 9.60\text{ bar}$$
>
> > [!success] Answer
> > (a) $t_{\text{best}} = 16.5\text{ ms}$, $t_{\text{worst}} = 25.0\text{ ms}$, $f_{\max,\text{PLC}} = 43.48\text{ Hz}$; (b) $I_{\text{loop}} = 13.60\text{ mA}$, $P = 9.60\text{ bar}$.

## 6. IEC 61131-3 programming and PLC ladder logic design

International standard **IEC 61131-3** unifies PLC programming across vendors (Siemens, Allen-Bradley/Rockwell, Mitsubishi, Omron) under five languages *(Bolton Ch. 20; Petruzella Ch. 14)*:

- **Ladder Diagram (LD):** Graphical contacts and coils modeled directly on electrical relay schematics; dominant for discrete machine interlocks and maintenance troubleshooting.
- **Function Block Diagram (FBD):** Graphical signal-flow blocks (PID loops, filters, comparators); preferred for continuous process control.
- **Structured Text (ST):** High-level Pascal/C-like text language (`IF ... THEN`, `FOR`, math formulas); preferred for complex arithmetic, recipe arrays, and communication parsing.
- **Sequential Function Chart (SFC):** Graphical state-and-transition flowchart (directly analogous to the Moore FSM of Section 2.3); preferred for multi-step batch sequences.
- **Instruction List (IL):** Low-level assembly-like text language (deprecated in IEC 61131-3 Edition 3).

### 6.1 Core ladder instructions and the double-coil hazard

Every ladder rung stretches between a left power rail (`L1`) and a right rail (`L2`). Logical continuity flows left-to-right through input conditions to energize an output coil on the right *(Petruzella Ch. 5, 6)*:

| Symbol | Allen-Bradley / IEC name | Logical behavior (evaluating a bit in memory) |
|---|---|---|
| `-\| \|-` | **XIC** (Examine If Closed) / NO contact | **TRUE** when the referenced memory bit is `1` |
| `-\|/\|-` | **XIO** (Examine If Open) / NC contact | **TRUE** when the referenced memory bit is `0` |
| `-( )-` | **OTE** (Output Energize) / Coil | Writes `1` to bit when rung is TRUE, and writes `0` when rung is FALSE |
| `-(L)-` / `-(S)-` | **OTL** (Latch) / **Set** | Writes `1` when rung is TRUE; stays `1` (retentive) when rung turns FALSE |
| `-(U)-` / `-(R)-` | **OTU** (Unlatch) / **Reset** | Writes `0` when rung is TRUE; required to clear a latched bit |

**The Double-Coil Syndrome:** Never assign two separate `OTE` coils to the **same physical output address** (for example, `O:0/0` on Rung 2 and again on Rung 9). Because the PLC solves rungs top-to-bottom and writes the Output Image Table to hardware only during the Output Scan, **the last rung always overwrites the earlier rung**, so Rung 2 has no physical effect. Combine all conditions that turn on `O:0/0` into parallel branches feeding a single `OTE` coil *(Petruzella Ch. 6)*.

### 6.2 Standard industrial ladder patterns: seal-in, interlocking, timers, and counters

1. **Stop-dominant motor seal-in (holding) circuit:** A momentary NO `Start_PB` energizes `Motor_Run`, and an auxiliary `XIC` contact of `Motor_Run` wired in parallel around `Start_PB` seals the circuit closed after the button is released. The physically **NC** `Stop_PB` and thermal overload `OL_OK` sit in series **outside** the parallel Start/Seal-in branch, programmed as **XIC (`-| |-`)** instructions! Why **XIC** for a physically **NC** button? Because when nobody is pressing the NC Stop button, $24\text{ V}$ is present at the PLC terminal (`I:0/1 = 1`), so an **XIC** instruction evaluates TRUE and lets the motor run; pressing Stop (or breaking the wire) drops `I:0/1` to `0`, which turns XIC FALSE and stops the motor immediately *(Petruzella Ch. 6; Bolton Ch. 20)*.
2. **Mutually exclusive interlocking (Forward/Reverse):** To prevent a three-phase reversing motor starter from closing both Forward and Reverse contactors simultaneously (a dead phase-to-phase short circuit), place an `XIO` of `Rev_Out` in series with `Fwd_Out` and an `XIO` of `Fwd_Out` in series with `Rev_Out` in software, **and** back it up with a physical mechanical/electrical interlock between the two contactor coils.
3. **PLC Timers (`TON`, `TOF`, `RTO`):** Each timer holds a **Time Base** (e.g., $1\text{ ms}$, $10\text{ ms}$, or $1\text{ s}$), a **Preset (`PRE`)**, an **Accumulated value (`ACC`)**, and three status bits: **Enable (`EN`)**, **Timer Timing (`TT`)**, and **Done (`DN`)** *(Petruzella Ch. 7)*:
   - **TON (Timer On-Delay):** Begins counting when the rung becomes TRUE (`EN = 1`, `TT = 1`). When `ACC == PRE`, `DN` turns `1` (`TT` drops to `0`). If the rung goes FALSE at any point, `ACC` immediately resets to `0` and `DN` turns `0`.
   - **TOF (Timer Off-Delay):** When the rung turns TRUE, `DN` turns `1` immediately. When the rung turns **FALSE**, the timer starts counting (`TT = 1`) while holding `DN = 1` until `ACC == PRE`, at which point `DN` drops to `0` (ideal for cooling-fan run-on after a spindle stops).
   - **RTO (Retentive Timer On):** Counts like a `TON`, but **retains `ACC`** when the rung goes FALSE (or across power cycles) until cleared by an explicit `RES` instruction (ideal for cumulative machine maintenance hour-meters).
4. **PLC Counters (`CTU`, `CTD`):** **Count Up (`CTU`)** increments `ACC` by $1$ on every **false-to-true rising edge** of its rung (never continuously while held TRUE!) and sets `DN = 1` once `ACC >= PRE`. **Count Down (`CTD`)** decrements `ACC` on each rising edge. Both require a `RES` instruction to reset `ACC` to $0$ *(Petruzella Ch. 8)*.

![[digital-logic-06-ladder-timers.webp|480]]
*Left: Stop-dominant motor seal-in ladder rung using XIC instructions for physically NC Stop and overload contacts. Right: Timing waveforms comparing TON (On-Delay `.TT` and `.DN`) against TOF (Off-Delay `.DN` hold) for a preset delay `PRE`. Drawn from Petruzella Ch. 6, 7 and Bolton Ch. 20.*

> [!tip] Quick fact
> The single most common PLC exam and commissioning mistake is using an `XIO` (`-|/|-`) instruction for a physically Normally Closed (NC) Stop button. A physically NC Stop button already sends `1` when unpressed, so it requires an **XIC (`-| |-`)** instruction in ladder logic to stay TRUE while running *(Petruzella Ch. 6)*.

> [!example] Worked Example 6. Automated Bottle-Cartoning Conveyor Ladder Logic and Cycle Sizing
> On a bottling line, a conveyor belt runs at $v = 0.40\text{ m/s}$ carrying bottles spaced $s = 0.25\text{ m}$ center-to-center past a photoelectric sensor (`Bottle_Sens`). A PLC counts $12$ bottles into a carton using a `CTU` counter (`C5:0`). When the 12th bottle arrives (`C5:0/DN = 1`), the conveyor stops, a `TON` timer (`T4:0`, $10\text{ ms}$ time base) waits $0.50\text{ s}$ for the last bottle to settle, and then a pneumatic pusher cylinder extends for $1.50\text{ s}$ controlled by a `TOF` timer (`T4:1`, $10\text{ ms}$ time base) to eject the full carton before resetting the counter and restarting the belt. Determine: (a) the required `PRE` values for `C5:0`, `T4:0`, and `T4:1`; (b) the Boolean ladder equations for `Belt_Run`, `T4:0`, and `Pusher_Sol`; and (c) the total cycle time per carton and hourly production rate in cartons/h. *(Adapted from Petruzella Ch. 7, 8)*
>
> **Basis.** Steady belt speed; negligible pneumatic valve transit time beyond the $1.50\text{ s}$ hold; `Sys_Run` is a Stop-dominant latched system-enable bit.
>
> **Step 1. Compute counter and timer presets.**
> - Carton count preset: `C5:0.PRE = 12` (increments on each rising edge of `Bottle_Sens`).
> - Settling `TON` preset ($10\text{ ms} = 0.01\text{ s}$ time base):
> $$\text{PRE}_{\text{TON}} = \frac{t_{\text{settle}}}{\text{Time base}} = \frac{0.50\text{ s}}{0.01\text{ s/tick}} = 50\text{ ticks}$$
> - Pusher extension `TOF` preset ($10\text{ ms}$ time base):
> $$\text{PRE}_{\text{TOF}} = \frac{t_{\text{push}}}{\text{Time base}} = \frac{1.50\text{ s}}{0.01\text{ s/tick}} = 150\text{ ticks}$$
>
> **Step 2. Write the Boolean ladder logic equivalents.**
> - Conveyor belt runs when the system is enabled and the carton is not yet full (nor ejecting):
> $$\text{Belt\_Run} = \text{Sys\_Run} \cdot \overline{\text{C5:0/DN}} \cdot \overline{\text{T4:1/DN}}$$
> - Settling timer `T4:0` (TON) runs whenever `C5:0/DN` is `1`.
> - When `T4:0/DN` turns `1`, it triggers a one-scan pulse to `T4:1` (TOF) and executes `RES C5:0` (clearing `C5:0/DN` to `0`, which drops the `T4:1` input rung so `T4:1` holds `T4:1/DN = 1` for $1.50\text{ s}$):
> $$\text{Pusher\_Sol} = \text{T4:1/DN}$$
>
> **Step 3. Compute bottle arrival rate, cycle time, and hourly throughput.**
> $$r_{\text{bottle}} = \frac{v}{s} = \frac{0.40\text{ m/s}}{0.25\text{ m/bottle}} = 1.60\text{ bottles/s}$$
> $$t_{\text{fill}} = \frac{12\text{ bottles}}{1.60\text{ bottles/s}} = 7.50\text{ s}$$
> $$t_{\text{cycle}} = t_{\text{fill}} + t_{\text{settle}} + t_{\text{push}} = 7.50\text{ s} + 0.50\text{ s} + 1.50\text{ s} = 9.50\text{ s/carton}$$
> $$\text{Throughput} = \frac{3600\text{ s/h}}{9.50\text{ s/carton}} = 378.9\text{ cartons/h}$$
>
> > [!success] Answer
> > (a) `C5:0.PRE = 12`, `T4:0.PRE = 50`, `T4:1.PRE = 150`; (b) $\text{Belt\_Run} = \text{Sys\_Run}\cdot\overline{\text{C5:0/DN}}\cdot\overline{\text{T4:1/DN}}$, $\text{Pusher\_Sol} = \text{T4:1/DN}$; (c) $t_{\text{cycle}} = 9.50\text{ s}$, throughput $= 378.9\text{ cartons/h}$.

## 7. Industrial communication fieldbuses, SCADA, and the automation pyramid

A modern manufacturing plant or power station holds dozens of PLCs, variable-frequency drives (VFDs), smart flowmeters, and servo amplifiers spread across hundreds of meters. Running individual $4\text{--}20\text{ mA}$ and $24\text{ V}$ copper pairs from every drive back to a central control room requires massive cable trays and thousands of error-prone terminal screws. **Industrial fieldbuses** and **Industrial Ethernet** replace bundles of point-to-point wires with a single daisy-chained cable carrying digital setpoints, real-time status words, and fault diagnostics *(Bolton Ch. 15, 20; Petruzella Ch. 14)*.

### 7.1 The ISA-95 automation pyramid and SCADA/HMI

Factory networks follow the five-level **ISA-95 (Purdue) hierarchy** *(Bolton Ch. 15; Petruzella Ch. 14)*:

- **Level 0 (Field level):** Physical sensors, encoders, actuators, and valves ($4\text{--}20\text{ mA}$, $24\text{ V}$ DC, IO-Link).
- **Level 1 (Control level):** Embedded MCUs, servo/VFD drives, and PLCs executing hard real-time loops ($\mu\text{s}$ to $\text{ms}$).
- **Level 2 (Supervisory level):** **HMI (Human-Machine Interface)** local touchpanels and **SCADA (Supervisory Control and Data Acquisition)** servers that poll PLCs/RTUs, render plant graphics, log historical trends (**Historians**), and manage operator alarms ($100\text{ ms}$ to seconds).
- **Level 3 (Manufacturing Execution System, MES):** Production scheduling, batch traceability, and OEE (Overall Equipment Effectiveness) tracking.
- **Level 4 (Enterprise Resource Planning, ERP):** Plant-wide inventory, orders, and financial systems.

Modern Level 2/3 integration relies on **OPC UA (Open Platform Communications Unified Architecture)**, a vendor-neutral, encrypted client-server protocol that lets any SCADA or historian read tagged PLC data without proprietary drivers. Security best practice isolates plant Operational Technology (OT, Levels 0–2) from corporate IT (Level 4) through a firewalled **Demilitarized Zone (DMZ)** so office malware cannot reach live machinery *(Petruzella Ch. 14)*.

### 7.2 Physical layers: RS-232 vs. RS-485 differential signaling

Board-level UART ($3.3\text{ V}$) and desktop **RS-232** ($\pm 12\text{ V}$ single-ended relative to ground) fail on factory floors beyond $\approx 15\text{ m}$ because motor currents create ground-potential differences between cabinets and induce noise directly onto the signal wire. Industrial serial networks therefore use **RS-485 (EIA-485)** *(Bolton Ch. 15; Alciatore & Histand Ch. 7)*:

- **Differential twisted pair (`D+`, `D-`):** The transmitter drives equal-and-opposite voltages on two twisted wires. Because electromagnetic interference induces virtually the same noise voltage $V_{\text{noise}}$ on both tightly twisted conductors, the receiver subtracts them:
  $$V_{\text{diff}} = (V_{D+} + V_{\text{noise}}) - (V_{D-} + V_{\text{noise}}) = V_{D+} - V_{D-}$$
  canceling common-mode noise cleanly over cable runs up to **$1200\text{ m}$** (at $\le 100\text{ kbps}$) and supporting multi-drop daisy chains of $32$ standard unit loads (up to $256$ with fractional-load transceivers).
- **Characteristic impedance termination:** Install **$120\ \Omega$ termination resistors** across `D+` and `D-` at the **two physical ends of the trunk cable only** (never at intermediate nodes) to match the twisted pair's $120\ \Omega$ characteristic impedance and prevent high-frequency signal reflections.

### 7.3 Comparing industrial fieldbuses and Industrial Ethernet

| Protocol | Physical layer | Typical speed | Determinism & key engineering role |
|---|---|---|---|
| **Modbus RTU** | RS-485 (half-duplex, 2-wire) | $9.6\text{ to }115.2\text{ kbps}$ | Master/slave (client/server) polling with CRC-16 check; universal low-cost link for VFDs, power meters, and temperature controllers |
| **Modbus TCP** | Standard Ethernet (TCP/IP) | $100\text{ Mbps}$ | Simple SCADA-to-PLC data exchange; non-deterministic (not for closed-loop motion) |
| **CAN / CANopen** | Differential 2-wire ($120\ \Omega$) | $125\text{ kbps}$ to $1\text{ Mbps}$ | Multi-master with non-destructive bitwise ID arbitration (lowest ID wins); automotive ECUs, mobile hydraulics, and robotic joints |
| **PROFINET / EtherNet/IP** | Industrial Ethernet | $100\text{ Mbps}$ to $1\text{ Gbps}$ | Factory-wide PLC I/O and drive networking (PROFINET IRT achieves sub-ms deterministic sync) |
| **EtherCAT** | Industrial Ethernet | $100\text{ Mbps}$ | "Processing on the fly": one Ethernet frame visits every slave drive in microseconds with $< 1\ \mu\text{s}$ distributed-clock jitter; multi-axis CNC and robotics |

For a half-duplex **Modbus RTU** network on RS-485 (using standard 11-bit framing: 1 start + 8 data + 1 even parity + 1 stop, and the mandatory $3.5$-character silent inter-frame gap $t_{3.5}$), the total polling cycle time across $N_{\text{slaves}}$ devices is *(Bolton Ch. 15)*:

$$t_{\text{char}} = \frac{N_{\text{bits/char}}}{\text{Baud rate}}, \qquad T_{\text{poll}} = N_{\text{slaves}}\,\Big[(N_{\text{req}} + N_{\text{resp}})\,t_{\text{char}} + t_{\text{turn}} + t_{3.5}\Big]$$

![[digital-logic-07-automation-pyramid-bus.webp|480]]
*Left: Five-level ISA-95 industrial automation pyramid from field devices to ERP. Right: Daisy-chained RS-485 differential bus with $120\ \Omega$ end terminations illustrating common-mode EMI cancellation for Worked Example 7. Drawn from Bolton Ch. 15 and Petruzella Ch. 14.*

> [!tip] Quick fact
> On an RS-485 daisy chain, install $120\ \Omega$ termination resistors at the **two physical ends of the bus only**. Placing termination resistors at intermediate nodes drops the net bus impedance well below $60\ \Omega$, overloads the transceiver drivers, and degrades signal amplitude *(Bolton Ch. 15)*.

> [!example] Worked Example 7. RS-485 Modbus RTU Bus Polling Cycle Time
> A central PLC polls $N_{\text{slaves}} = 12$ Variable Frequency Drives (VFDs) over a 2-wire half-duplex RS-485 Modbus RTU bus running at $19{,}200\text{ bps}$ with standard Modbus 11-bit framing (1 start bit, 8 data bits, 1 even parity bit, 1 stop bit). Each poll consists of an $8$-byte master request (Read Holding Registers), a $t_{\text{turn}} = 10.0\text{ ms}$ slave processing turnaround delay, a $13$-byte slave response (carrying 4 speed/current registers plus CRC-16), and a mandatory $3.5$-character silent inter-frame gap $t_{3.5}$. Determine: (a) the single-character transmission time $t_{\text{char}}$ and silent gap $t_{3.5}$; (b) the total time per VFD transaction; and (c) the full 12-drive polling period $T_{\text{poll}}$ and refresh rate $f_{\text{poll}}$. *(Adapted from Bolton Ch. 15)*
>
> **Basis.** Half-duplex sequential polling (no overlapping frames); zero transmission retries; constant $t_{\text{turn}} = 10.0\text{ ms}$ per drive.
>
> **Step 1. Compute character transmission time and $3.5$-character silent interval.**
> $$t_{\text{char}} = \frac{11\text{ bits/char}}{19{,}200\text{ bits/s}} = 5.729 \times 10^{-4}\text{ s} = 0.5729\text{ ms}$$
> $$t_{3.5} = 3.5 \times 0.5729\text{ ms} = 2.005\text{ ms}$$
>
> **Step 2. Compute request time, response time, and per-slave transaction time.**
> $$t_{\text{req}} = (8\text{ chars})(0.5729\text{ ms/char}) = 4.583\text{ ms}$$
> $$t_{\text{resp}} = (13\text{ chars})(0.5729\text{ ms/char}) = 7.448\text{ ms}$$
> $$t_{\text{slave}} = t_{\text{req}} + t_{\text{turn}} + t_{\text{resp}} + t_{3.5} = 4.583 + 10.000 + 7.448 + 2.005 = 24.036\text{ ms}$$
>
> **Step 3. Compute full 12-slave polling period and refresh frequency.**
> $$T_{\text{poll}} = 12 \times 24.036\text{ ms} = 288.44\text{ ms}$$
> $$f_{\text{poll}} = \frac{1}{T_{\text{poll}}} = \frac{1}{0.28844\text{ s}} = 3.47\text{ Hz}$$
> At $3.47\text{ Hz}$ ($288\text{ ms}$ refresh), Modbus RTU is completely adequate for SCADA monitoring and VFD speed setpoints on pumps and conveyors, but far too slow for closed-loop servo synchronization (which requires EtherCAT or PROFINET IRT at $\ge 1\text{ kHz}$).
>
> > [!success] Answer
> > (a) $t_{\text{char}} = 0.5729\text{ ms}$, $t_{3.5} = 2.005\text{ ms}$; (b) $t_{\text{slave}} = 24.04\text{ ms}$; (c) $T_{\text{poll}} = 288.44\text{ ms}$ ($f_{\text{poll}} = 3.47\text{ Hz}$).

## 8. Self-checks

> [!question]- 1. Why do absolute optical rotary encoders encode disk tracks in Gray code rather than natural binary?
> > [!success]- Answer
> > In natural binary, transitions such as $7$ (`0111`) to $8$ (`1000`) flip multiple bits simultaneously; slight optical misalignment causes transient false readings far from the true angle (such as `1111` or `0000`). In Gray code, adjacent positions differ in exactly one bit, so sensor skew can only produce the old or new adjacent sector.

> [!question]- 2. A synchronous digital pipeline fails a **hold-time** check by $0.8\text{ ns}$. Will cutting the clock frequency in half fix the failure?
> > [!success]- Answer
> > No. The hold-time inequality ($t_{cq,\min} + t_{\text{comb,min}} \ge t_h + t_{\text{skew}}$) does not contain the clock period $T_{\text{clk}}$. Lowering clock frequency fixes setup-time violations, whereas hold-time violations require adding delay buffers on the fast data path or reducing clock skew.

> [!question]- 3. You increase an MCU motor timer's PWM frequency from $10\text{ kHz}$ to $40\text{ kHz}$ while keeping the timer clock fixed. How many bits of PWM duty-cycle resolution do you lose?
> > [!success]- Answer
> > You lose exactly $2\text{ bits}$ of resolution. Quadrupling $f_{\text{PWM}}$ divides $(ARR + 1)$ by $4$, and $\log_2(1/4) = -2\text{ bits}$.

> [!question]- 4. What is **priority inversion** in an RTOS, and how does priority inheritance resolve it?
> > [!success]- Answer
> > Priority inversion occurs when a high-priority task blocks waiting for a mutex held by a low-priority task, while a medium-priority task preempts the low-priority task indefinitely. Priority inheritance temporarily elevates the low-priority mutex holder to the waiting high-priority task's priority so it finishes quickly and releases the mutex.

> [!question]- 5. A machine operator reports that pressing the physically Normally Closed (NC) Stop pushbutton *starts* the conveyor instead of stopping it. What ladder programming mistake caused this?
> > [!success]- Answer
> > The programmer used an `XIO` (`-|/|-`) instruction instead of an `XIC` (`-| |-`) instruction for the NC Stop input. Because an unpressed NC switch sends `1` to the PLC, `XIO` evaluates FALSE until the operator presses Stop and opens the circuit (`0`).

> [!question]- 6. A PLC analog card reads $0.0\text{ mA}$ from a $4\text{--}20\text{ mA}$ level transmitter calibrated for $0\text{--}10\text{ m}$. Does this mean the tank is empty?
> > [!success]- Answer
> > No. An empty tank ($0\text{ m}$) corresponds to the live-zero baseline of $4.0\text{ mA}$. A reading of $0.0\text{ mA}$ (below $3.5\text{ mA}$) indicates an open wire, blown loop fuse, or dead transmitter.

> [!question]- 7. Why can an RS-485 Modbus RTU link run $1000\text{ m}$ across a noisy factory floor where RS-232 fails beyond $15\text{ m}$?
> > [!success]- Answer
> > RS-485 transmits a balanced differential voltage ($V_{D+} - V_{D-}$) on a twisted pair terminated at both ends with $120\ \Omega$, so electromagnetic noise picked up equally on both wires cancels out at the receiver. RS-232 is single-ended relative to ground, so induced noise and ground-potential differences add directly to the signal.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Binary, Gray Code, Two's Complement, and K-Map Minimization
- **Spot it:** Encoder Gray-to-binary angle conversion, signed $n$-bit negative integer encoding, or truth table / minterm list $\sum m(\dots)$ to simplify.
- **3-Minute Steps:**
  1. **Gray to Binary:** Copy MSB ($B_{n-1} = G_{n-1}$); XOR each result bit with the next Gray bit ($B_i = B_{i+1} \oplus G_i$).
  2. **Two's Complement:** Write $|x|$ in $n$ bits, invert all bits, add $1$. Verify using MSB weight $-2^{n-1}$.
  3. **K-Map:** Label columns in Gray order (`00, 01, 11, 10`), place `1`s, circle largest power-of-two rectangles (including edge wraps), drop variables that change inside each group.
- **Traps & conventions:** Never label K-map columns `00, 01, 10, 11`; never group $3$ or $6$ cells. Remember $n$-bit two's complement range is $[-2^{n-1},\; 2^{n-1}-1]$, not $[-2^{n-1}+1,\; 2^{n-1}]$.
- **Sanity check:** Plug one minterm ($F=1$) and one non-minterm ($F=0$) into your minimized Boolean expression.

### Pattern 2: Synchronous Flip-Flop Timing and Counter Modulus
- **Spot it:** Given $t_{cq}$, $t_{\text{comb}}$, $t_{su}$, $t_h$, $t_{\text{skew}}$ asking for $f_{\max}$ or hold check; or given $n$-bit counter, clock $f_{\text{clk}}$, and prescaler $P$.
- **3-Minute Steps:**
  1. Sum maximum delays for period: $T_{\min} = t_{cq,\max} + t_{\text{comb,max}} + t_{su} + t_{\text{skew}}$, then $f_{\max} = 1/T_{\min}$.
  2. Check hold independently: $t_{cq,\min} + t_{\text{comb,min}} \ge t_h + t_{\text{skew}}$.
  3. For counter overflow: $f_{\text{tick}} = f_{\text{clk}}/P$, $T_{\text{overflow}} = 2^n / f_{\text{tick}}$.
- **Traps & conventions:** Convert nanoseconds ($10^{-9}\text{ s}$) cleanly to MHz ($f_{\max}[\text{MHz}] = 1000 / T_{\min}[\text{ns}]$). Hold time $t_h$ NEVER enters the $T_{\min}$ equation.
- **Sanity check:** Typical industrial logic $T_{\min}$ is $5\text{--}50\text{ ns}$ ($20\text{--}200\text{ MHz}$); a 16-bit counter has $65{,}536$ states.

### Pattern 3: MCU Hardware Timer PWM and UART Throughput
- **Spot it:** MCU clock $f_{\text{clk}}$, prescaler $P$, target $f_{\text{PWM}}$ and $V_{\text{avg}}$ (asking for `ARR`, `CCR`, bit resolution); or UART baud rate and packet size.
- **3-Minute Steps:**
  1. $ARR + 1 = f_{\text{clk}} / (P\,f_{\text{PWM}})$, then $ARR = (ARR+1) - 1$.
  2. $N_{\text{PWM}} = \log_2(ARR + 1)$; $D = V_{\text{avg}} / V_{\text{bus}}$; $CCR = D\,(ARR + 1)$.
  3. For UART: $N_{\text{bits/byte}} = 1 + N_{\text{data}} + N_{\text{parity}} + N_{\text{stop}}$ ($10$ for 8N1, $11$ for 8E1); $t_{\text{pkt}} = N_{\text{bytes}} N_{\text{bits/byte}} / \text{Baud}$.
- **Traps & conventions:** Do not divide baud rate by $8$ (forgetting start/stop bits); do not forget `ARR` is zero-indexed ($ARR = \text{ticks} - 1$).
- **Sanity check:** $0 \le CCR \le ARR$; UART bus utilization must stay $< 100\%$.

### Pattern 4: PLC Scan Latency and $4\text{--}20\text{ mA}$ Analog Scaling
- **Spot it:** Given $T_{\text{scan}}$, $t_{\text{in}}$, $t_{\text{out}}$ asking for worst-case latency or max input frequency; or raw ADC count / mA asking for pressure, temperature, or level.
- **3-Minute Steps:**
  1. $t_{\text{best}} = T_{\text{scan}} + t_{\text{in}} + t_{\text{out}}$; $t_{\text{worst}} = 2\,T_{\text{scan}} + t_{\text{in}} + t_{\text{out}}$.
  2. $f_{\max,\text{PLC}} = \frac{1}{2(T_{\text{scan}} + t_{\text{in}})}$.
  3. Analog scaling: compute fraction $f = \frac{I - 4}{16} = \frac{N_{\text{raw}} - N_{\min}}{N_{\max} - N_{\min}}$, then $E = E_{\min} + f\,(E_{\max} - E_{\min})$.
- **Traps & conventions:** Never divide by $20\text{ mA}$ for $4\text{--}20\text{ mA}$ loops; the active span is $16\text{ mA}$ ($20 - 4$). Check if $I < 3.5\text{ mA}$ (wire break fault).
- **Sanity check:** At $12\text{ mA}$, $f = 0.50$ (exact midpoint of engineering range).

### Pattern 5: Ladder Logic Timers/Counters and RS-485 Modbus Polling
- **Spot it:** Conveyor timing with `TON`/`TOF`/`CTU` presets, Stop-dominant seal-in logic, or $N$ slaves polled over RS-485 at a given baud rate.
- **3-Minute Steps:**
  1. Timer preset: $\text{PRE} = t_{\text{delay}} / \text{Time base}$.
  2. Verify Stop-dominant rung: `(Start + Seal) * Stop_NC * OL_NC`, using `XIC` for physically NC Stop.
  3. Modbus RTU poll: $t_{\text{char}} = 11 / \text{Baud}$, $t_{3.5} = 3.5\,t_{\text{char}}$, $T_{\text{poll}} = N_{\text{slaves}}[(N_{\text{req}} + N_{\text{resp}})t_{\text{char}} + t_{\text{turn}} + t_{3.5}]$.
- **Traps & conventions:** `TON` delays turning ON (resets immediately on FALSE); `TOF` turns ON immediately and delays turning OFF. Standard Modbus RTU framing is **11 bits/char** (8E1 or 8N2), not 10.
- **Sanity check:** Total RS-485 poll time for $10\text{--}20$ slaves at $19.2\text{ kbps}$ is typically $200\text{--}500\text{ ms}$ ($2\text{--}5\text{ Hz}$).

## Appendix A. Formula Sheet

### Digital logic, codes, and sequential timing

| Relation | Formula | Symbols and units |
|---|---|---|
| Logic noise margins | $NM_H = V_{OH} - V_{IH},\quad NM_L = V_{IL} - V_{OL}$ | $V$: volts ($\text{V}$) |
| $n$-bit unsigned & two's complement range | $[0,\; 2^n - 1],\quad [-2^{n-1},\; 2^{n-1} - 1]$ | $n$: bit width |
| Gray $\leftrightarrow$ Binary conversion | $G_i = B_{i+1} \oplus B_i;\quad B_i = B_{i+1} \oplus G_i$ ($B_{n-1}=G_{n-1}$) | $\oplus$: XOR |
| De Morgan's theorems | $\overline{A\cdot B} = \bar{A} + \bar{B},\quad \overline{A + B} = \bar{A}\cdot\bar{B}$ | Boolean literals |
| Synchronous max clock frequency | $T_{\min} = t_{cq,\max} + t_{\text{comb,max}} + t_{su} + t_{\text{skew}},\quad f_{\max} = 1/T_{\min}$ | $t$: $\text{ns}$; $f$: $\text{MHz}$ |
| Synchronous hold-time check | $t_{cq,\min} + t_{\text{comb,min}} \ge t_h + t_{\text{skew}}$ | Independent of $T_{\text{clk}}$ |
| $n$-bit counter overflow period | $f_{\text{tick}} = f_{\text{clk}}/P,\quad T_{\text{overflow}} = 2^n / f_{\text{tick}}$ | $P$: prescaler; $T$: $\text{s}$ |

### Microcontrollers, digital PID, and serial links

| Relation | Formula | Symbols and units |
|---|---|---|
| Hardware timer PWM frequency & duty | $f_{\text{PWM}} = \frac{f_{\text{clk}}}{P(ARR+1)},\quad D = \frac{CCR}{ARR+1},\quad N_{\text{PWM}} = \log_2(ARR+1)$ | $f$: $\text{Hz}$; $N_{\text{PWM}}$: bits |
| SAR ADC conversion time | $t_{\text{conv}} = (N_{\text{samp}} + N_{\text{bits}} + 0.5)/f_{\text{ADC}}$ | $t_{\text{conv}}$: $\text{s}$ |
| UART payload rate & packet time | $R_{\text{byte}} = \frac{\text{Baud}}{N_{\text{bits/frame}}},\quad t_{\text{pkt}} = \frac{N_{\text{bytes}} N_{\text{bits/frame}}}{\text{Baud}}$ | 8N1 = $10$, 8E1 = $11$ bits/frame |
| Discrete-time PID (backward Euler) | $u[k] = K_p e[k] + \big(I[k-1] + K_i T_s e[k]\big) + K_d \frac{e[k]-e[k-1]}{T_s}$ | $T_s$: sample period ($\text{s}$) |

### PLCs and industrial fieldbuses

| Relation | Formula | Symbols and units |
|---|---|---|
| PLC best- & worst-case I/O latency | $t_{\text{best}} = T_{\text{scan}} + t_{\text{in}} + t_{\text{out}},\quad t_{\text{worst}} = 2T_{\text{scan}} + t_{\text{in}} + t_{\text{out}}$ | $t$: $\text{ms}$ |
| Max guaranteed $50\%$-duty PLC input freq | $f_{\max,\text{PLC}} = \frac{1}{2(T_{\text{scan}} + t_{\text{in}})}$ | $f$: $\text{Hz}$ |
| Linear analog scaling ($4\text{--}20\text{ mA}$ / ADC) | $E = E_{\min} + \frac{I - 4}{16}(E_{\max} - E_{\min}) = E_{\min} + \frac{N_{\text{raw}} - N_{\min}}{N_{\max} - N_{\min}}(E_{\max} - E_{\min})$ | $I$: $\text{mA}$; $E$: eng. units |
| RS-485 Modbus RTU polling period | $T_{\text{poll}} = N_{\text{slaves}}\big[(N_{\text{req}}+N_{\text{resp}})t_{\text{char}} + t_{\text{turn}} + 3.5\,t_{\text{char}}\big]$ | $t_{\text{char}} = 11/\text{Baud}$ |

## Appendix B. Board Traps

1. **Gray-code K-map column order:** Labeling 3- or 4-variable K-map columns `00, 01, 10, 11` instead of `00, 01, 11, 10` destroys adjacency and produces invalid Boolean simplifications.
2. **Mixing 3.3 V MCU outputs with 5 V CMOS inputs:** Standard 5 V CMOS requires $V_{IH} = 0.7(5) = 3.5\text{ V}$, so a $3.3\text{ V}$ MCU cannot reliably drive it HIGH without a level shifter (even though $5\text{ V}$ TTL at $V_{IH} = 2.0\text{ V}$ accepts $3.3\text{ V}$).
3. **Including hold time $t_h$ in $f_{\max}$:** Only $t_{cq,\max}$, $t_{\text{comb,max}}$, $t_{su}$, and $t_{\text{skew}}$ set $T_{\min}$. Hold time is a separate clock-independent race condition check.
4. **Forgetting zero-indexing in MCU `ARR`:** A timer counting $0$ to `ARR` executes `ARR + 1` ticks per cycle. Setting `ARR = 3600` instead of `3599` creates a subtle frequency error.
5. **Dividing UART baud rate by 8 instead of 10 or 11:** Start, stop, and parity bits consume $20\%\text{--}27\%$ of serial bandwidth. Ignoring framing overhead underestimates packet transmission time and bus utilization.
6. **Kicking a hardware watchdog inside a timer ISR:** A deadlocked main loop fails to trigger a reset if an independent timer interrupt keeps resetting the watchdog counter.
7. **Integrator windup under actuator saturation:** Letting $I[k]$ accumulate while PWM is already clamped at $100\%$ causes massive overshoot when the setpoint is reached; always apply conditional clamping.
8. **Using `XIO` for a physically NC Stop button:** A physically NC Stop pushbutton sends logic `1` at rest, so ladder logic must use an **XIC (`-| |-`)** contact for fail-safe operation.
9. **Double-coil syndrome in ladder logic:** Driving the same output address with two `OTE` coils in different rungs causes only the last rung to control the physical terminal during the Output Scan.
10. **Assuming a PLC scan catches fast encoder pulses:** Any pulse train faster than $1/[2(T_{\text{scan}} + t_{\text{in}})]$ aliases or drops counts on standard discrete inputs; use a High-Speed Counter (HSC) card.
11. **Dividing $4\text{--}20\text{ mA}$ current by $20\text{ mA}$:** The live-zero baseline is $4\text{ mA}$, so the active span is $16\text{ mA}$ ($12\text{ mA} = 50\%$, not $60\%$).
12. **Terminating intermediate RS-485 nodes:** Placing $120\ \Omega$ resistors at every slave instead of only the two physical trunk ends overloads RS-485 line drivers and corrupts communications.

## Appendix C. Source Index and Figure Specifications

### Reference mapping

| Source | Chapters / Scope | Pack sections fed |
|---|---|---|
| W. Bolton, *Mechatronics* (7th ed., 2019) | Ch. 10–15, 19–21 (Digital logic, MCUs, serial buses, digital PID, PLCs, industrial comms) | Sections 1–7, Worked Examples 1–7 |
| D.G. Alciatore & M.B. Histand, *Introduction to Mechatronics* (5th ed., 2019) | Ch. 6–7, 10 (Digital circuits, microcontrollers, interfacing) | Sections 1–3, 7, Worked Examples 1, 3 |
| F.D. Petruzella, *Programmable Logic Controllers* (5th ed., 2017) | Ch. 1–2, 5–8, 14 (PLC hardware, scan cycle, ladder logic, timers, counters, SCADA/networks) | Sections 5–7, Worked Examples 5–7 |
| T.L. Floyd, *Digital Fundamentals* (11th ed., 2015) | Ch. 2–4, 7–8 (Number codes, Boolean/K-maps, flip-flops, counters) | Sections 1–2, Worked Examples 1–2 |
| S. Cetinkunt, *Mechatronics with Experiments* (2nd ed., 2015) | Ch. 8–9 (FSMs, real-time embedded firmware, digital PID) | Sections 2–4, Worked Example 4 |
| CHED CMO No. 97, s. 2017 | BSME Elective A: Mechatronics Engineering syllabus | Frontmatter, scope alignment |

### Figure manifest (`Images/`)

| Figure file | Embedded in | Content & source basis |
|---|---|---|
| `digital-logic-01-gates-kmap.webp` | Section 1.3 | 3.3 V CMOS voltage thresholds and noise margins + 3-variable Gray-ordered K-map for Worked Example 1 (Floyd Ch. 4, pp. 188-224; Alciatore & Histand Ch. 6). |
| `digital-logic-02-flipflops-fsm.webp` | Section 2.3 | Rising-edge D flip-flop setup/hold/clk-to-Q timing diagram + 4-state Moore FSM for automated pneumatic drill cycle (Floyd Ch. 7; Cetinkunt Ch. 8). |
| `digital-logic-03-mcu-peripherals.webp` | Section 3.4 | Harvard microcontroller architecture block diagram + 20 kHz, 37.5% duty hardware timer PWM waveform for Worked Example 3 (Bolton Ch. 13, 14). |
| `digital-logic-04-rtos-pid-flow.webp` | Section 4.2 | Discrete-time digital PID block structure with conditional anti-windup clamping + step-by-step output plot for Worked Example 4 (Bolton Ch. 19; Cetinkunt Ch. 9). |
| `digital-logic-05-plc-scan-cycle.webp` | Section 5.3 | Four-stage deterministic PLC scan cycle + worst-case 2-scan I/O latency timeline ($25.0\text{ ms}$) for Worked Example 5 (Petruzella Ch. 5; Bolton Ch. 20). |
| `digital-logic-06-ladder-timers.webp` | Section 6.2 | Stop-dominant motor seal-in ladder rung (fail-safe NC Stop) + TON vs. TOF timing waveforms (Petruzella Ch. 6, 7; Bolton Ch. 20). |
| `digital-logic-07-automation-pyramid-bus.webp` | Section 7.3 | Five-level ISA-95 automation pyramid + $120\ \Omega$-terminated RS-485 differential bus illustrating common-mode EMI cancellation (Bolton Ch. 15; Petruzella Ch. 14). |
