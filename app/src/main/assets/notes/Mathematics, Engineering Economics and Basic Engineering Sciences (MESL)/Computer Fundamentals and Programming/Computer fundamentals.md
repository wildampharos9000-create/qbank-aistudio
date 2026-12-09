---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: Computer Fundamentals and Programming
topic: "Computer fundamentals"
subtopic:
  - "Hardware & Systems"
  - "Number Systems & Data Representation"
  - "Boolean Logic & Problem Solving"
concepts:
  - Von Neumann architecture, CPU (ALU, Control Unit, registers), system buses, fetch-decode-execute cycle
  - CPU clock frequency, clock period, CPI, execution time, MIPS, and addressable memory
  - Memory hierarchy, volatile vs non-volatile memory (SRAM, DRAM, ROM, Flash, SSD, HDD)
  - Effective memory access time (EMAT) and SI decimal vs IEC binary storage prefixes
  - System software, operating systems, CPU scheduling (FCFS and SJF), and application software
  - Programming language generations (1GL to 5GL), ALGOL, FORTRAN, COBOL, C, MATLAB, and Python
  - Language translators (assembler, compiler, interpreter, and bytecode runtime)
  - Positional number systems (binary, octal, decimal, duodecimal, hexadecimal) and base conversions
  - Binary arithmetic, signed integers (sign-magnitude, one's complement, two's complement), and signed overflow
  - IEEE 754 floating-point representation, ASCII, and Unicode (UTF-8)
  - Boolean algebra, logic gates (AND, OR, NOT, NAND, NOR, XOR, XNOR), De Morgan's theorems, and Karnaugh maps
  - Algorithms, Knuth's five properties, structured control structures, ISO 5807 flowcharts, trace tables, and Big-O complexity
sources:
  - "Brookshear & Brylow, Computer Science: An Overview (13th ed.), Ch. 1, 2, 3, and 5 (cited by chapter)"
  - "Stallings, Computer Organization and Architecture (11th ed.), Ch. 3, 4, 5, and 10 (cited by chapter)"
  - "Mano & Ciletti, Digital Design (6th ed.), Ch. 1, 2, and 3 (cited by chapter)"
  - "IEEE Std 754-2019 (IEEE Standard for Floating-Point Arithmetic)"
  - "ISO/IEC 5807:1985 (Information Processing: Documentation Symbols and Conventions for Data, Program and System Flowcharts)"
  - "CHED Memorandum Order No. 97, Series of 2017 (Policies, Standards and Guidelines for the BSME Program)"
status: unread
board-subject: MESL
tags:
  - computer-fundamentals
  - number-systems
  - boolean-algebra
  - computer-architecture
  - algorithms
  - reading-pack
semester: 2nd Year - 2nd Semester
needs: []
---

# Computer fundamentals

> [!abstract] Overview
> - **Section 1** covers computer hardware and the Von Neumann architecture: CPU internals (ALU, Control Unit, registers), the three system buses, the fetch-decode-execute cycle, and CPU performance calculations (clock period, execution time, MIPS, and addressable memory; Worked Example 1).
> - **Section 2** develops the memory hierarchy, volatile versus non-volatile memory technologies (SRAM, DRAM, ROM, NAND Flash, SSD, HDD), effective memory access time (EMAT), and SI decimal versus IEC binary storage prefixes (Worked Example 2).
> - **Section 3** explains software layers, operating system functions, CPU scheduling metrics (FCFS vs. SJF turnaround and waiting time), programming language generations (FORTRAN, ALGOL, COBOL, C, MATLAB, Python), and language translators (assembler, compiler, interpreter; Worked Example 3).
> - **Section 4** builds positional number systems (binary, octal, decimal, duodecimal, hexadecimal), polynomial expansion, repeated division and multiplication conversions, and direct power-of-two grouping (Worked Example 4).
> - **Section 5** covers binary arithmetic, signed integer encodings (sign-magnitude, one's complement, two's complement), overflow detection, IEEE 754 single-precision floating-point encoding, and ASCII/UTF-8 character codes (Worked Example 5).
> - **Section 6** develops Boolean algebra, digital logic gates (basic, universal NAND/NOR, exclusive XOR/XNOR), De Morgan's theorems, canonical forms, and 3-variable Karnaugh map simplification (Worked Example 6).
> - **Section 7** presents algorithms, Knuth's five properties, structured control flow (sequence, selection, iteration), ISO/IEC 5807 flowchart symbols, dry-run trace tables, and introductory Big-O time complexity (Worked Example 7).
> - **Section 8** provides seven folded self-checks, followed by the **Board-Exam Solving Guide (Under 3 Minutes)** and Appendices A through C.

**Sources.** Standard undergraduate references cited by chapter, section, and page: Brookshear and Brylow, *Computer Science: An Overview* (13th ed.), cited as *(Brookshear Ch. n, Sec. n.m)*; Stallings, *Computer Organization and Architecture* (11th ed.), cited as *(Stallings Ch. n, pp. 1-2)*; Mano and Ciletti, *Digital Design* (6th ed.), cited as *(Mano Ch. n)*; *IEEE Std 754-2019*; *ISO/IEC 5807:1985*; and *CHED Memorandum Order No. 97, Series of 2017* (BSME curriculum). Appendix C maps each reference and lists the figure specifications.

**How to read this pack.** Sections 1, 2, 3, and 7 pair foundational terminology (volatile memory, operating systems, ALGOL, translators, algorithms) with short quantitative calculations (execution time, addressable memory, EMAT, scheduling turnaround, loop counts). Sections 4, 5, and 6 are procedural and computational (base conversions, two's complement arithmetic, IEEE 754 bit encoding, Boolean reduction, and K-maps). Work through each example by hand before opening the answer box.

**Assumed background.** None. This is a Level 0 pack that builds binary arithmetic, computer architecture, Boolean logic, and algorithmic flow from basic algebra and exponents. It supplies the foundation for [[Programming, data structures & engineering computing]] and [[Mechatronic architecture & interfacing]].

## 1. Computer hardware and the Von Neumann architecture

Inside any desktop workstation or industrial PLC cabinet sits a fiberglass printed circuit board (the **motherboard**) carrying copper trace bundles, a silicon microprocessor seated under an aluminum heat sink, slotted memory modules (**RAM**), and peripheral connectors for storage drives, sensors, and displays. Electrical pulses travel along those copper traces at a fraction of the speed of light, carrying binary voltages that represent both the numbers being computed and the instructions telling the processor what to do next. Without a coordinated bus structure and a master timing clock, the processor could neither fetch instructions from memory nor exchange measurements with external machinery.

### 1.1 Stored-program architecture and the CPU

In 1945, John von Neumann and collaborators formalized the **stored-program computer**: program instructions and numerical data reside together in the same addressable main memory and travel to the processor over a shared bus *(Stallings Ch. 3; Brookshear Ch. 2)*. Because instructions are stored as ordinary binary words in memory, a machine can switch from solving a heat-transfer matrix to controlling a CNC mill simply by loading a different program into RAM, rather than rewiring physical cables.

> [!info] Von Neumann architecture
> **Von Neumann architecture** is a computer organization in which a single main memory stores both program instructions and data, accessed sequentially by a Central Processing Unit (CPU) over a shared system bus.
>
> Contrast: a **Harvard architecture** (common in embedded microcontrollers and digital signal processors) physically separates instruction memory and data memory with separate buses so the processor can fetch an instruction and read data in the same clock cycle.
>
> *(Stallings Ch. 3; Brookshear Ch. 2)*

> [!tip] Quick fact
> The **Von Neumann bottleneck** is the throughput limit caused by instructions and data competing for the same memory bus, because the CPU cannot fetch an instruction and read or write a data operand on that single bus simultaneously *(Stallings Ch. 3)*.

![[cf-01-von-neumann-architecture.webp|480]]
*Von Neumann architecture showing the CPU (Control Unit, ALU, and registers), shared main memory, I/O subsystem, and the three system buses. Drawn from Stallings Ch. 3 and Brookshear Ch. 2.*

Inside the **Central Processing Unit (CPU)**, three functional subsystems cooperate on every machine instruction *(Stallings Ch. 3; Brookshear Ch. 2)*:

- **Arithmetic Logic Unit (ALU):** the combinational digital circuitry that performs integer arithmetic (addition, subtraction, multiplication, division), bitwise logic (AND, OR, NOT, XOR), bit shifts, and magnitude comparisons.
- **Control Unit (CU):** the sequencing circuitry that fetches each instruction, decodes its operation code (**opcode**), and issues timed electrical control signals to steer data between registers, the ALU, memory, and I/O ports.
- **Registers:** a small bank of high-speed flip-flop storage cells built directly inside the CPU die. Key special-purpose registers include the **Program Counter (PC)** (holds the memory address of the next instruction to fetch), the **Instruction Register (IR)** (holds the binary instruction currently being decoded), the **Memory Address Register (MAR)** (holds the target address placed onto the address bus), the **Memory Data Register (MDR)** or **Memory Buffer Register (MBR)** (buffers the word read from or written to memory), and the **Accumulator (AC)** or general-purpose registers (hold working operands and ALU results).

### 1.2 System buses and addressable memory

A **system bus** is a parallel set of conducting lines linking the CPU, main memory, and I/O modules. Its lines divide into three functional groups *(Stallings Ch. 3)*:

| Bus | Direction | What it carries | Engineering consequence of bus width |
|---|---|---|---|
| **Address bus** | Unidirectional (CPU to Memory / I/O) | Binary address of the target memory cell or I/O port | An $n$-bit address bus uniquely identifies $2^n$ locations |
| **Data bus** | Bidirectional | Actual instruction words and data operands | Width (e.g., 32-bit or 64-bit) sets how many bits transfer per bus cycle |
| **Control bus** | Bidirectional (individual lines are directional) | Read/Write strobes, system clock, interrupt requests, bus grant, reset | Coordinates timing and prevents bus contention |

Because each line on an $n$-bit address bus carries either $0$ or $1$, the bus can output $2^n$ distinct binary addresses. In a **byte-addressable** machine (the standard convention where each unique address points to $1\ \text{byte} = 8\ \text{bits}$), the maximum addressable memory capacity is:

$$M_{\max} = 2^n\ \text{bytes}$$

where $n$ is the address-bus width in bits *(Stallings Ch. 3)*. For example, a 32-bit address bus addresses $2^{32}\ \text{bytes} = 4\ \text{GiB}$ directly; exceeding 4 GiB of physical RAM required moving to wider address buses (such as 36-bit to 48-bit physical addressing in 64-bit CPUs).

> [!tip] Quick fact
> Useful binary powers for address-bus problems: $2^{10} = 1\ \text{KiB}$, $2^{16} = 64\ \text{KiB}$, $2^{20} = 1\ \text{MiB}$, $2^{24} = 16\ \text{MiB}$, $2^{30} = 1\ \text{GiB}$, and $2^{32} = 4\ \text{GiB}$ *(Stallings Ch. 3)*.

### 1.3 The fetch-decode-execute cycle and CPU performance

Every program runs as a repeating sequence called the **machine cycle** (or **fetch-decode-execute cycle**), paced by a quartz-crystal **system clock** *(Brookshear Ch. 2; Stallings Ch. 3)*:

1. **Fetch:** the CU copies the PC into the MAR, asserts a Memory Read on the control bus, loads the returned instruction from the MDR into the IR, and increments the PC to point to the next sequential instruction.
2. **Decode:** the CU inspects the opcode and operand fields inside the IR to determine which operation to perform and which registers or memory addresses are involved.
3. **Execute:** the CU activates the required data paths so the ALU computes the result, transfers data to or from memory, or updates the PC (for a branch or jump instruction).

If the system clock oscillates at frequency $f$ (in hertz, $\text{Hz} = \text{cycles/s}$), the duration of a single clock tick is the **clock cycle time** (clock period):

$$T_{\text{cycle}} = \frac{1}{f}$$

Complex instructions often take multiple clock cycles to complete. If a program executes an **instruction count** $\text{IC}$ with an average **cycles per instruction** $\text{CPI}$, the total **CPU execution time** is *(Stallings Ch. 2)*:

$$T_{\text{exec}} = \text{IC} \times \text{CPI} \times T_{\text{cycle}} = \frac{\text{IC} \times \text{CPI}}{f}$$

Processor instruction throughput is sometimes quoted in **MIPS** (**Millions of Instructions Per Second**):

$$\text{MIPS} = \frac{\text{IC}}{T_{\text{exec}} \times 10^6} = \frac{f}{\text{CPI} \times 10^6}$$

> [!note] Clock speed alone does not measure performance
> A higher clock frequency $f$ reduces $T_{\text{exec}}$ only if $\text{IC}$ and $\text{CPI}$ do not increase proportionally. A processor running at $3.0\ \text{GHz}$ with $\text{CPI} = 3.0$ completes fewer instructions per second than a $2.4\ \text{GHz}$ processor with $\text{CPI} = 1.5$ running the same instruction set *(Stallings Ch. 2)*.

> [!example] Worked Example 1. CPU execution time, MIPS, and addressable memory (Board-style)
> An embedded industrial controller runs at a clock frequency of $f = 2.4\ \text{GHz}$ and has a 28-bit address bus on a byte-addressable memory architecture. A control routine executes $\text{IC} = 6.0 \times 10^6$ instructions with an average $\text{CPI} = 2.5\ \text{cycles/instruction}$. Compute: (a) the clock cycle time in nanoseconds, (b) the routine execution time in milliseconds, (c) the throughput in MIPS, and (d) the maximum addressable memory in MiB.
>
> **Basis:** Standard CPU timing equations and byte-addressable binary capacity ($1\ \text{MiB} = 2^{20}\ \text{bytes}$) *(Stallings Ch. 2, 3)*.
>
> **Step 1. Clock cycle time $T_{\text{cycle}}$**
>
> $$T_{\text{cycle}} = \frac{1}{f} = \frac{1}{2.4 \times 10^9\ \text{s}^{-1}} = 4.1667 \times 10^{-10}\ \text{s} = 0.417\ \text{ns}$$
>
> **Step 2. Program execution time $T_{\text{exec}}$**
>
> $$T_{\text{exec}} = \frac{\text{IC} \times \text{CPI}}{f} = \frac{(6.0 \times 10^6\ \text{instr})(2.5\ \text{cycles/instr})}{2.4 \times 10^9\ \text{cycles/s}} = 6.25 \times 10^{-3}\ \text{s} = 6.25\ \text{ms}$$
>
> **Step 3. Throughput in MIPS**
>
> $$\text{MIPS} = \frac{f}{\text{CPI} \times 10^6} = \frac{2.4 \times 10^9\ \text{cycles/s}}{(2.5\ \text{cycles/instr})(10^6)} = 960\ \text{MIPS}$$
>
> **Step 4. Maximum addressable memory $M_{\max}$**
>
> $$M_{\max} = 2^{28}\ \text{bytes} = \frac{2^{28}\ \text{bytes}}{2^{20}\ \text{bytes/MiB}} = 2^{8}\ \text{MiB} = 256\ \text{MiB}$$
>
> > [!success] Answer
> > (a) $T_{\text{cycle}} = 0.417\ \text{ns}$; (b) $T_{\text{exec}} = 6.25\ \text{ms}$; (c) $\text{MIPS} = 960\ \text{MIPS}$; (d) $M_{\max} = 256\ \text{MiB}$.

## 2. Memory hierarchy, storage technologies, and data units

A computer cannot be built out of a single memory technology because fast silicon memory cells consume large die area and high cost per bit, whereas high-capacity non-volatile storage is thousands to millions of times slower than the CPU clock. Engineers resolve this physical trade-off by stacking memory in a **memory hierarchy**: tiny, ultra-fast volatile storage sits closest to the ALU, backed by progressively larger, slower, cheaper storage tiers further away *(Stallings Ch. 4; Brookshear Ch. 1)*.

### 2.1 The memory hierarchy and principle of locality

A hierarchy works because real programs obey the **principle of locality**: if a program accesses a memory address now, it will likely access the same address again soon (**temporal locality**, such as loop counters) and nearby addresses shortly afterward (**spatial locality**, such as sequential array elements) *(Stallings Ch. 4)*. Keeping active blocks in fast **cache memory** lets the CPU see near-cache speed at near-DRAM cost.

![[cf-02-memory-hierarchy.webp|480]]
*Five-tier computer memory hierarchy showing access latency, typical capacity, cost per bit, and the boundary between volatile and non-volatile storage. Drawn from Stallings Ch. 4 and Brookshear Ch. 1.*

### 2.2 Volatile versus non-volatile memory technologies

A fundamental classification tested on engineering exams is whether a memory device retains its stored bits when electrical power is removed *(Brookshear Ch. 1; Stallings Ch. 5)*.

> [!info] Volatile memory
> **Volatile memory** is semiconductor memory that requires continuous electrical power to retain stored data; all contents are lost when power is turned off.
>
> Examples: CPU registers, **SRAM** (cache memory), and **DRAM** (main system RAM).
>
> *(Brookshear Ch. 1; Stallings Ch. 5)*

> [!info] Non-volatile memory
> **Non-volatile memory** retains stored instructions and data even when electrical power is removed.
>
> Examples: **ROM** (Mask ROM, PROM, EPROM, EEPROM), **NAND Flash** (SSDs, USB drives, SD cards), magnetic **Hard Disk Drives (HDD)**, and optical discs (CD/DVD/Blu-ray).
>
> *(Brookshear Ch. 1; Stallings Ch. 5)*

| Technology | Volatility | Physical storage element | Typical role | Key engineering trait |
|---|---|---|---|---|
| **SRAM** (Static RAM) | Volatile | 6-transistor bistable flip-flop per bit | L1, L2, L3 CPU cache | Very fast (0.5 to 15 ns); no refresh needed; high cost and area per bit |
| **DRAM** (Dynamic RAM) | Volatile | 1 transistor + 1 microscopic capacitor per bit | Main memory (DDR4/DDR5) | High density, lower cost; capacitor leaks charge and requires periodic refresh every few ms |
| **ROM / PROM / EPROM / EEPROM** | Non-volatile | Hardwired masks, fusible links, or floating-gate charges | Firmware (BIOS/UEFI), embedded tables | Read-mostly; EEPROM is electrically erasable byte by byte |
| **NAND Flash (SSD)** | Non-volatile | Floating-gate or charge-trap MOSFET arrays | Secondary storage, OS drive | No moving parts; block-level erase; faster and more shock-resistant than HDD |
| **Magnetic HDD** | Non-volatile | Magnetized domains on spinning platters | Bulk secondary storage | Mechanical seek and rotational latency (5 to 10 ms); lowest cost per gigabyte for large drives |

> [!tip] Quick fact
> **RAM** (Random Access Memory) is **volatile**; **ROM** (Read-Only Memory), **Flash/SSD**, and **HDD** are **non-volatile**. DRAM must be refreshed periodically because its storage capacitors leak charge, whereas SRAM holds its state as long as power stays on *(Stallings Ch. 5)*.

### 2.3 Effective memory access time (EMAT)

When the CPU requests a memory word, it checks the fast cache first. The fraction of accesses found in the cache is the **hit ratio** $h$ ($0 \le h \le 1$), and the remaining fraction $(1 - h)$ is the **miss ratio**. Let $t_c$ be the cache access time and $t_m$ be the main memory (DRAM) access time *(Stallings Ch. 4)*.

Two lookup conventions appear in textbooks and board problems:

- **Sequential (hierarchical) lookup (standard modern convention):** on a cache miss, the cache must finish its check ($t_c$) before main memory is queried ($t_m$), so a miss takes $t_c + t_m$:

$$T_{\text{eff}} = h\,t_c + (1 - h)(t_c + t_m) = t_c + (1 - h)\,t_m$$

- **Simultaneous (parallel) lookup (older simplified convention):** the CPU starts accessing cache and main memory at the same instant, so a miss takes only $t_m$:

$$T_{\text{eff, parallel}} = h\,t_c + (1 - h)\,t_m$$

> [!warning] Convention split on EMAT
> Always check whether a problem states sequential (hierarchical) or simultaneous lookup. If unspecified, **sequential lookup** $T_{\text{eff}} = t_c + (1 - h)\,t_m$ is the standard architecture formula *(Stallings Ch. 4)*; check the parallel form only if the problem explicitly states simultaneous access.

### 2.4 Data units and SI decimal versus IEC binary prefixes

Digital storage builds upward from a single binary digit *(Brookshear Ch. 1)*:

- **Bit (b):** one binary digit, either $0$ or $1$.
- **Nibble:** $4\ \text{bits}$ (exact width of one hexadecimal digit).
- **Byte (B):** $8\ \text{bits}$ (standard unit of addressable memory; holds $2^8 = 256$ distinct values).
- **Word:** the native bit width handled by a CPU's registers and ALU in one operation (typically 32 bits = 4 bytes or 64 bits = 8 bytes on modern processors).

Storage manufacturers and networking standards use **SI decimal prefixes** (powers of $10^3 = 1{,}000$), whereas operating systems and memory chips address cells in **IEC binary prefixes** (powers of $2^{10} = 1{,}024$):

| Prefix Level | SI Decimal Unit | Exact Bytes (SI) | IEC Binary Unit | Exact Bytes (IEC) | Ratio (SI / IEC) |
|---|---|---|---|---|---|
| Kilo / Kibi | $1\ \text{KB}$ | $10^3 = 1{,}000$ | $1\ \text{KiB}$ | $2^{10} = 1{,}024$ | $0.9766$ |
| Mega / Mebi | $1\ \text{MB}$ | $10^6$ | $1\ \text{MiB}$ | $2^{20} = 1{,}048{,}576$ | $0.9537$ |
| Giga / Gibi | $1\ \text{GB}$ | $10^9$ | $1\ \text{GiB}$ | $2^{30} = 1{,}073{,}741{,}824$ | $0.9313$ |
| Tera / Tebi | $1\ \text{TB}$ | $10^{12}$ | $1\ \text{TiB}$ | $2^{40} = 1{,}099{,}511{,}627{,}776$ | $0.9095$ |

> [!tip] Quick fact
> Uppercase **B** means **bytes** and lowercase **b** means **bits** ($1\ \text{B} = 8\ \text{b}$). A $100\ \text{Mbps}$ network link transfers at most $100 / 8 = 12.5\ \text{MB/s}$ *(Brookshear Ch. 1)*.

> [!example] Worked Example 2. Effective memory access time and drive capacity conversion (Board-style)
> (a) A processor has an L1 cache with access time $t_c = 3.0\ \text{ns}$, a main DRAM access time of $t_m = 65.0\ \text{ns}$, and a hit ratio of $h = 92\%$. Compute the effective memory access time $T_{\text{eff}}$ assuming sequential (hierarchical) lookup, and compare it with the simultaneous lookup value.
> (b) A solid-state drive is labeled $500\ \text{GB}$ using SI decimal prefixes ($1\ \text{GB} = 10^9\ \text{bytes}$). What capacity does an operating system report in binary gibibytes ($\text{GiB}$)?
>
> **Basis:** Sequential and simultaneous EMAT relations *(Stallings Ch. 4)*; $1\ \text{GiB} = 2^{30}\ \text{bytes} = 1{,}073{,}741{,}824\ \text{bytes}$.
>
> **Step 1. Sequential (hierarchical) EMAT**
>
> $$T_{\text{eff}} = t_c + (1 - h)\,t_m = 3.0\ \text{ns} + (1 - 0.92)(65.0\ \text{ns}) = 3.0\ \text{ns} + 5.2\ \text{ns} = 8.20\ \text{ns}$$
>
> **Step 2. Simultaneous (parallel) EMAT for comparison**
>
> $$T_{\text{eff, parallel}} = h\,t_c + (1 - h)\,t_m = (0.92)(3.0\ \text{ns}) + (0.08)(65.0\ \text{ns}) = 2.76\ \text{ns} + 5.20\ \text{ns} = 7.96\ \text{ns}$$
>
> **Step 3. Convert $500\ \text{GB}$ (SI) to $\text{GiB}$ (IEC)**
>
> $$C_{\text{GiB}} = \frac{500 \times 10^9\ \text{bytes}}{2^{30}\ \text{bytes/GiB}} = \frac{500{,}000{,}000{,}000}{1{,}073{,}741{,}824}\ \text{GiB} = 465.66\ \text{GiB}$$
>
> > [!success] Answer
> > (a) $T_{\text{eff}} = 8.20\ \text{ns}$ (sequential lookup) or $7.96\ \text{ns}$ (simultaneous lookup); (b) $465.66\ \text{GiB}$.

## 3. System software, operating systems, and language translators

Bare hardware executes only raw binary machine opcodes. To make a computer usable for engineering design, numerical simulation, and everyday work, software is organized into layers that isolate users and application programs from low-level hardware details *(Brookshear Ch. 3)*.

### 3.1 Software layers and operating system functions

When power is applied to a motherboard, permanent **firmware** stored in non-volatile flash ROM (**BIOS** or modern **UEFI**) runs a Power-On Self-Test (**POST**), initializes memory and peripheral controllers, and hands control to a **bootloader** that loads the **Operating System (OS)** kernel into RAM *(Brookshear Ch. 3)*.

> [!info] Operating system (OS)
> An **operating system** is the core system software that manages hardware resources (CPU time, memory, storage, I/O devices) and provides common services and a controlled execution environment for application programs.
>
> Examples: Linux, Windows, macOS, and real-time operating systems (RTOS) used in industrial controllers.
>
> *(Brookshear Ch. 3)*

An operating system performs five primary jobs *(Brookshear Ch. 3; Stallings Ch. 8)*:

1. **Process management and CPU scheduling:** tracks active programs (**processes**), switches the CPU among them (**context switching**), and selects which ready process runs next.
2. **Memory management:** allocates RAM regions to processes, enforces memory protection so one program cannot corrupt another, and implements **virtual memory** (using disk space as an extension of RAM via fixed-size **pages**).
3. **File system management:** organizes raw disk blocks into named files, directories, and access permissions.
4. **Device and I/O management:** communicates with hardware peripherals through specialized **device drivers** and **interrupt handlers**.
5. **Security and user interface:** authenticates users, enforces privilege levels (kernel mode vs. user mode), and provides a command-line shell or graphical user interface (GUI).

![[cf-03-software-layers-translators.webp|480]]
*(a) Layered computer software stack from physical hardware to engineering applications; (b) comparison of compiled and interpreted translation pipelines. Drawn from Brookshear Ch. 3 and Ch. 6.*

In CPU scheduling, two fundamental performance metrics evaluate how well a scheduling policy serves a batch of processes *(Stallings Ch. 8)*:

- **Turnaround time ($\text{TAT}$):** total time from process arrival to completion: $\text{TAT} = t_{\text{completion}} - t_{\text{arrival}}$.
- **Waiting time ($\text{WT}$):** total time spent waiting in the ready queue before or between CPU bursts: $\text{WT} = \text{TAT} - t_{\text{burst}}$.

Common scheduling algorithms include **First-Come, First-Served (FCFS)** (non-preemptive queue order; suffers from the **convoy effect** when a long job blocks short jobs), **Shortest Job First (SJF)** (minimizes average waiting time among non-preemptive policies), and **Round-Robin (RR)** (gives every process a fixed **time quantum** in cyclic order for interactive fairness).

### 3.2 Programming language generations and landmark languages

Programming languages evolved across five generations, moving progressively farther from raw hardware circuits and closer to mathematical and human notation *(Brookshear Ch. 6)*:

| Generation | Name | Key characteristics | Examples |
|---|---|---|---|
| **1GL** | Machine language | Pure binary bit patterns (`0` and `1`) executed directly by the CPU; hardware-specific and error-prone | Native x86 or ARM binary opcodes |
| **2GL** | Assembly language | Human-readable **mnemonics** (`MOV`, `ADD`, `JMP`) with a 1-to-1 correspondence to machine instructions | x86 Assembly, ARM Assembly |
| **3GL** | High-level procedural / OOP languages | Hardware-independent syntax using algebraic expressions, loops, and functions | FORTRAN, ALGOL, COBOL, C, C++, Java, Python, MATLAB |
| **4GL** | Non-procedural / declarative languages | Specifies *what* result is wanted rather than step-by-step control flow | SQL, R, report generators |
| **5GL** | Constraint and logic languages | Problem solving via rules, facts, and constraint solvers | Prolog, Mercury |

> [!tip] Quick fact
> Classic historical language acronyms tested on engineering board exams: **FORTRAN** (*Formula Translation*, 1957, first widely used scientific/engineering high-level language), **ALGOL** (*Algorithmic Language*, 1958, introduced block structure and recursive procedures), and **COBOL** (*Common Business-Oriented Language*, 1959, designed for business data processing) *(Brookshear Ch. 6)*.

### 3.3 Language translators: assembler, compiler, and interpreter

Because a CPU executes only 1GL machine code, programs written in 2GL or 3GL must be translated before execution *(Brookshear Ch. 6)*:

> [!info] Compiler vs. interpreter vs. assembler
> - An **assembler** translates 2GL assembly mnemonics into 1GL machine code (object file).
> - A **compiler** translates an entire 3GL source program into a standalone machine-code executable before the program runs (e.g., C, C++, FORTRAN).
> - An **interpreter** reads, translates, and executes 3GL source statements one line or block at a time at runtime without producing a standalone native executable (e.g., classic scripting shells; modern Python and Java use a **hybrid** pipeline that compiles source to intermediate **bytecode** executed by a virtual machine or JIT compiler).
>
> *(Brookshear Ch. 6)*

| Property | Compiler | Interpreter |
|---|---|---|
| **Translation timing** | Entire source file before execution | Line by line (or bytecode block) during execution |
| **Execution speed** | Fast (CPU runs native binary directly) | Slower (translation overhead occurs during execution) |
| **Error reporting** | Lists all syntax errors found during compilation before any code runs | Halts immediately upon encountering the first syntax or runtime error |
| **Runtime dependency** | Standalone executable runs without the compiler | Target machine must have the interpreter or runtime installed |

> [!example] Worked Example 3. FCFS versus SJF CPU scheduling metrics (Board-style)
> Three engineering calculation jobs arrive simultaneously at $t = 0\ \text{ms}$ in the order $P_1$ (burst $10\ \text{ms}$), $P_2$ (burst $4\ \text{ms}$), and $P_3$ (burst $6\ \text{ms}$). Compute the average waiting time and average turnaround time under (a) First-Come, First-Served (FCFS) and (b) non-preemptive Shortest Job First (SJF).
>
> **Basis:** All arrival times $t_{\text{arrival}} = 0\ \text{ms}$; $\text{TAT} = t_{\text{completion}} - t_{\text{arrival}}$; $\text{WT} = \text{TAT} - t_{\text{burst}}$ *(Stallings Ch. 8)*.
>
> **Step 1. FCFS execution schedule ($P_1 \to P_2 \to P_3$)**
> - $P_1$: starts $0\ \text{ms}$, completes $10\ \text{ms}$ $\implies \text{WT}_1 = 0\ \text{ms}$, $\text{TAT}_1 = 10\ \text{ms}$.
> - $P_2$: starts $10\ \text{ms}$, completes $14\ \text{ms}$ $\implies \text{WT}_2 = 10\ \text{ms}$, $\text{TAT}_2 = 14\ \text{ms}$.
> - $P_3$: starts $14\ \text{ms}$, completes $20\ \text{ms}$ $\implies \text{WT}_3 = 14\ \text{ms}$, $\text{TAT}_3 = 20\ \text{ms}$.
>
> $$\overline{\text{WT}}_{\text{FCFS}} = \frac{0 + 10 + 14}{3}\ \text{ms} = 8.00\ \text{ms}$$
>
> $$\overline{\text{TAT}}_{\text{FCFS}} = \frac{10 + 14 + 20}{3}\ \text{ms} = 14.67\ \text{ms}$$
>
> **Step 2. SJF execution schedule ($P_2 \to P_3 \to P_1$, ordered by burst $4, 6, 10\ \text{ms}$)**
> - $P_2$: starts $0\ \text{ms}$, completes $4\ \text{ms}$ $\implies \text{WT}_2 = 0\ \text{ms}$, $\text{TAT}_2 = 4\ \text{ms}$.
> - $P_3$: starts $4\ \text{ms}$, completes $10\ \text{ms}$ $\implies \text{WT}_3 = 4\ \text{ms}$, $\text{TAT}_3 = 10\ \text{ms}$.
> - $P_1$: starts $10\ \text{ms}$, completes $20\ \text{ms}$ $\implies \text{WT}_1 = 10\ \text{ms}$, $\text{TAT}_1 = 20\ \text{ms}$.
>
> $$\overline{\text{WT}}_{\text{SJF}} = \frac{0 + 4 + 10}{3}\ \text{ms} = 4.67\ \text{ms}$$
>
> $$\overline{\text{TAT}}_{\text{SJF}} = \frac{4 + 10 + 20}{3}\ \text{ms} = 11.33\ \text{ms}$$
>
> > [!success] Answer
> > (a) FCFS: $\overline{\text{WT}} = 8.00\ \text{ms}$, $\overline{\text{TAT}} = 14.67\ \text{ms}$; (b) SJF: $\overline{\text{WT}} = 4.67\ \text{ms}$, $\overline{\text{TAT}} = 11.33\ \text{ms}$ (SJF cuts average waiting time by $3.33\ \text{ms}$).

## 4. Positional number systems and base conversions

Digital circuits represent data in **binary (base 2)** because distinguishing just two physical voltage bands (for example, $0\ \text{V}$ for logic `0` and $+3.3\ \text{V}$ for logic `1`) gives the widest possible immunity against electrical noise and component drift. Distinguishing ten voltage levels inside a single wire would shrink noise margins by an order of magnitude and make billion-transistor chips unreliable. Human engineers, however, find long strings of ones and zeros cumbersome to inspect, so **octal (base 8)** and **hexadecimal (base 16)** serve as compact shorthand notations that map cleanly onto groups of 3 or 4 binary bits *(Mano Ch. 1; Brookshear Ch. 1)*.

### 4.1 Positional notation and common bases

In any **positional number system** with **radix (base)** $r$, a number with $m$ integer digits and $k$ fractional digits has a unique decimal value given by its **polynomial expansion** *(Mano Ch. 1)*:

$$N_r = (d_{m-1} d_{m-2} \cdots d_1 d_0 . d_{-1} d_{-2} \cdots d_{-k})_r = \sum_{i=-k}^{m-1} d_i\, r^i$$

where every digit $d_i$ satisfies $0 \le d_i \le r - 1$. The leftmost non-zero digit carries the largest weight and is the **Most Significant Digit (MSD)** (or **MSB** in binary); the rightmost digit is the **Least Significant Digit (LSD)** (or **LSB**).

| System | Base ($r$) | Valid Digits | Grouping to Binary | Primary Use |
|---|---|---|---|---|
| **Binary** | 2 | `0, 1` | 1 bit | Internal digital hardware and machine code |
| **Octal** | 8 | `0` to `7` | 3 bits ($2^3 = 8$) | Unix file permissions (`chmod 755`), legacy minicomputers |
| **Decimal** | 10 | `0` to `9` | Not a power of 2 | Everyday engineering calculations |
| **Duodecimal** | 12 | `0` to `9, A(10), B(11)` | Not a power of 2 | Board-exam general base conversion exercises |
| **Hexadecimal** | 16 | `0` to `9, A(10)` to `F(15)` | 4 bits ($2^4 = 16$) | Memory addresses (`0xC15A0000`), RGB colors, machine dumps |

> [!tip] Quick fact
> Hexadecimal letter values: $\text{A} = 10$, $\text{B} = 11$, $\text{C} = 12$, $\text{D} = 13$, $\text{E} = 14$, $\text{F} = 15$. Every single hex digit equals exactly one 4-bit nibble (`0000` to `1111`) *(Mano Ch. 1)*.

### 4.2 Converting between decimal and any base $r$

- **Any base $r$ to Decimal:** evaluate the polynomial expansion $\sum d_i r^i$ directly.
- **Decimal integer to Base $r$ (repeated division):** divide the integer repeatedly by $r$ and record each remainder until the quotient reaches $0$. Read the remainders **from bottom (last remainder = MSD) to top (first remainder = LSD)** *(Mano Ch. 1)*.
- **Decimal fraction to Base $r$ (repeated multiplication):** multiply the fractional part repeatedly by $r$, record the integer part generated at each step, and continue with only the remaining fractional part until it reaches $0$ (or the required precision). Read the recorded integer parts **from top (first digit = $d_{-1}$) to bottom** *(Mano Ch. 1)*.

### 4.3 Direct binary, octal, and hexadecimal grouping

Because $8 = 2^3$ and $16 = 2^4$, converting between binary and octal or hexadecimal requires **no division or multiplication** *(Mano Ch. 1)*:

- **Binary $\leftrightarrow$ Octal:** starting at the radix point, partition integer bits into groups of **3** moving left (pad with leading zeros) and fractional bits into groups of **3** moving right (pad with trailing zeros). Replace each 3-bit group with its octal digit (`0` to `7`).
- **Binary $\leftrightarrow$ Hexadecimal:** partition into groups of **4** moving outward from the radix point (pad with leading or trailing zeros as needed). Replace each 4-bit nibble with its hex digit (`0` to `F`).
- **Octal $\leftrightarrow$ Hexadecimal:** convert through binary as a two-step bridge (expand each octal digit to 3 bits, then regroup into 4-bit hex nibbles, or vice versa).

![[cf-04-base-conversion-map.webp|480]]
*Direct power-of-two grouping of the 12-bit binary integer $(101101101110)_2$ into 3-bit octal groups ($5556_8$) and 4-bit hexadecimal groups ($\text{B6E}_{16}$). Drawn from Mano Ch. 1.*

> [!example] Worked Example 4. Multi-base conversions with integers and fractions (Board-style)
> Perform the following conversions: (a) $(110101.101)_2$ to decimal; (b) $(157.375)_{10}$ to binary and hexadecimal; (c) $(2\text{B}7)_{12}$ (duodecimal, where $\text{A}=10$, $\text{B}=11$) to decimal.
>
> **Basis:** Positional polynomial expansion, repeated division/multiplication, and 4-bit hex grouping *(Mano Ch. 1)*.
>
> **Step 1. Part (a): $(110101.101)_2$ to decimal**
>
> $$N_{10} = 1(2^5) + 1(2^4) + 0(2^3) + 1(2^2) + 0(2^1) + 1(2^0) + 1(2^{-1}) + 0(2^{-2}) + 1(2^{-3})$$
>
> $$N_{10} = 32 + 16 + 0 + 4 + 0 + 1 + 0.5 + 0 + 0.125 = 53.625_{10}$$
>
> **Step 2. Part (b): Integer part $157_{10}$ to binary by repeated division by 2**
> - $157 \div 2 = 78$ remainder $1$ (LSB)
> - $78 \div 2 = 39$ remainder $0$
> - $39 \div 2 = 19$ remainder $1$
> - $19 \div 2 = 9$ remainder $1$
> - $9 \div 2 = 4$ remainder $1$
> - $4 \div 2 = 2$ remainder $0$
> - $2 \div 2 = 1$ remainder $0$
> - $1 \div 2 = 0$ remainder $1$ (MSB)
>
> Reading remainders from bottom to top gives $157_{10} = (10011101)_2$.
>
> **Step 3. Part (b): Fractional part $0.375_{10}$ to binary by repeated multiplication by 2**
> - $0.375 \times 2 = 0.750 \implies \text{integer } 0$
> - $0.750 \times 2 = 1.500 \implies \text{integer } 1$
> - $0.500 \times 2 = 1.000 \implies \text{integer } 1$ (fraction reaches $0$, stop)
>
> Reading integer parts from top to bottom gives $0.375_{10} = (0.011)_2$, so $157.375_{10} = (10011101.011)_2$.
>
> **Step 4. Part (b): Group binary into 4-bit nibbles for hexadecimal**
>
> $$(1001\ 1101 . 0110)_2 = (9\text{D}.6)_{16}$$
>
> Check: $9(16) + 13(1) + 6(16^{-1}) = 144 + 13 + 0.375 = 157.375_{10}$.
>
> **Step 5. Part (c): Duodecimal $(2\text{B}7)_{12}$ to decimal**
>
> $$N_{10} = 2(12^2) + 11(12^1) + 7(12^0) = 2(144) + 132 + 7 = 288 + 132 + 7 = 427_{10}$$
>
> > [!success] Answer
> > (a) $53.625_{10}$; (b) $(10011101.011)_2 = (9\text{D}.6)_{16}$; (c) $427_{10}$.

## 5. Binary arithmetic, signed integers, floating-point, and character codes

Inside an ALU, every piece of information (negative temperatures, decimal stresses, and text characters) must be encoded strictly as fixed-width bit strings. Choosing the right encoding determines how simple the adder hardware can be and how accurately real engineering measurements are stored *(Stallings Ch. 10; Brookshear Ch. 1)*.

### 5.1 Signed integer representations and two's complement

To store both positive and negative integers in an $n$-bit register, the leftmost bit (MSB) is the sign indicator (`0` for non-negative, `1` for negative). Three historical conventions exist *(Mano Ch. 1; Stallings Ch. 10)*:

| Format ($n$ bits) | How $-x$ is formed | Zero representation | Exact range ($n$-bit) | 8-bit range |
|---|---|---|---|---|
| **Sign-Magnitude** | Flip only the MSB | Two zeros: `+0` (`0000...0`) and `-0` (`1000...0`) | $-(2^{n-1}-1)$ to $+(2^{n-1}-1)$ | $-127$ to $+127$ |
| **One's Complement** | Invert every bit (bitwise NOT) | Two zeros: `+0` (`0000...0`) and `-0` (`1111...1`) | $-(2^{n-1}-1)$ to $+(2^{n-1}-1)$ | $-127$ to $+127$ |
| **Two's Complement** | Invert every bit and add $1$ | **Single zero** (`0000...0`) | $-2^{n-1}$ to $+(2^{n-1}-1)$ | $-128$ to $+127$ |

Modern CPUs universally use **two's complement** for two hardware reasons *(Stallings Ch. 10)*:

1. **Unique zero:** eliminating `-0` avoids extra zero-comparison circuitry and adds one extra negative value ($-2^{n-1}$, such as `10000000` $= -128$ in 8 bits).
2. **Unified addition and subtraction:** subtracting $B$ from $A$ is executed by the exact same binary adder circuit as addition via $A - B = A + (-B)$, and any carry out of the MSB is discarded.

> [!info] Signed overflow in two's complement
> **Signed overflow** occurs when the true mathematical result of an $n$-bit signed operation falls outside $[-2^{n-1},\ +(2^{n-1}-1)]$.
>
> Detection rule: adding two numbers of **opposite signs cannot overflow**. Adding two positive numbers overflows if the result's MSB is `1` (negative); adding two negative numbers overflows if the result's MSB is `0` (positive). Equivalently in hardware, overflow occurs if and only if the carry into the MSB differs from the carry out of the MSB ($C_{\text{in}} \oplus C_{\text{out}} = 1$).
>
> *(Stallings Ch. 10; Mano Ch. 1)*

> [!tip] Quick fact
> Fast mental shortcut for negating a binary number in **two's complement**: copy all bits from right to left up to and including the **first `1`**, then flip every bit to its left. For example, $+54 = 00110110_2 \implies -54 = 11001010_2$ *(Mano Ch. 1)*.

### 5.2 IEEE 754 floating-point representation

Fixed-point integers cannot represent both the mass of an electron ($9.11 \times 10^{-31}\ \text{kg}$) and the Young's modulus of steel ($2.0 \times 10^{11}\ \text{Pa}$) in the same 32-bit word. **IEEE Std 754-2019** solves this using binary scientific notation with three packed bit fields: a **Sign bit ($S$)**, a **Biased Exponent ($E$)**, and a **Fraction / Mantissa ($F$)** *(IEEE Std 754-2019; Stallings Ch. 10)*:

| Format | Total Bits | Sign ($S$) | Exponent ($E$) | Exponent Bias | Fraction ($F$) | Approx. Decimal Precision |
|---|---|---|---|---|---|---|
| **Single precision (`float`)** | 32 bits | 1 bit | 8 bits | $127$ | 23 bits | $\approx 7$ significant digits |
| **Double precision (`double`)** | 64 bits | 1 bit | 11 bits | $1023$ | 52 bits | $\approx 15$ to $17$ significant digits |

For any **normalized** floating-point number ($0 < E < 255$ in single precision), the leading `1.` before the binary point is **implicit (hidden)** and not stored. That convention adds one extra bit of precision. The represented value is:

$$V = (-1)^S \times (1.F)_2 \times 2^{E - \text{bias}}$$

where $E = e + \text{bias}$ is stored as an unsigned integer so floating-point magnitudes can be compared in hardware without separate sign logic for exponents. Special reserved exponent bit patterns encode exact zero ($E = 0, F = 0$), subnormal numbers ($E = 0, F \ne 0$), infinities $\pm\infty$ ($E = \text{all 1s}, F = 0$), and **NaN** (Not a Number, $E = \text{all 1s}, F \ne 0$, such as $0/0$ or $\sqrt{-1}$) *(IEEE Std 754-2019)*.

![[cf-05-twos-complement-ieee754.webp|480]]
*(a) 4-bit two's complement number wheel illustrating unique zero and the $+7 \leftrightarrow -8$ signed overflow boundary; (b) IEEE 754 single-precision 32-bit layout populated for $-13.625_{10} = \text{0xC15A0000}$. Drawn from Stallings Ch. 10 and IEEE Std 754-2019.*

### 5.3 Character encoding: ASCII and Unicode (UTF-8)

Text characters are stored by assigning each symbol an integer code point *(Brookshear Ch. 1)*:

- **ASCII (American Standard Code for Information Interchange):** a **7-bit** code defining $2^7 = 128$ characters (codes `0` to `127`), including control codes (`0` to `31`), space (`32`), digits `'0'` to `'9'` (`48` to `57`), uppercase `'A'` to `'Z'` (`65` to `90`), and lowercase `'a'` to `'z'` (`97` to `122`). Note that lowercase and uppercase English letters differ by exactly $32 = 2^5$ (a single bit flip).
- **UTF-8 and Unicode:** Unicode assigns a unique code point to over 150,000 characters across world scripts and mathematical symbols. **UTF-8** encodes Unicode in variable-length sequences of **1 to 4 bytes**; every 7-bit ASCII character maps to its identical 1-byte UTF-8 code (`0xxxxxxx`) for full backward compatibility.

> [!example] Worked Example 5. Two's complement arithmetic, overflow, and IEEE 754 encoding (Board-style)
> (a) Using 8-bit two's complement arithmetic, compute $37 - 54$, then test whether $+85 + (+60)$ causes signed overflow.
> (b) Encode $-13.625_{10}$ into IEEE 754 single-precision (32-bit) binary and 8-digit hexadecimal.
>
> **Basis:** 8-bit two's complement range $[-128, +127]$ *(Stallings Ch. 10)*; IEEE 754 single precision with bias $= 127$ *(IEEE Std 754-2019)*.
>
> **Step 1. Part (a): Compute $37 - 54 = 37 + (-54)$ in 8-bit two's complement**
> - $37_{10} = 00100101_2$
> - $54_{10} = 00110110_2$
> - Invert bits of $54$: $11001001_2$; add $1$: $-54_{10} = 11001010_2$
> - Add: $00100101_2 + 11001010_2 = 11101111_2$ (no carry out; operands had opposite signs, so no overflow).
> - Check value of negative result $11101111_2$: invert to $00010000_2$, add $1$ to get $00010001_2 = 17_{10}$, so $11101111_2 = -17_{10}$.
>
> **Step 2. Part (a): Overflow test for $+85 + (+60)$ in 8-bit two's complement**
> - $+85_{10} = 01010101_2$ and $+60_{10} = 00111100_2$
> - Add: $01010101_2 + 00111100_2 = 10010001_2$
> - Two positive numbers (MSB `0`) produced a result with MSB `1` (which interprets as $-111_{10}$). True sum $+145 > +127$, so **signed overflow occurs**.
>
> **Step 3. Part (b): Convert magnitude $13.625_{10}$ to normalized binary**
> - $13_{10} = 1101_2$ and $0.625_{10} = 0.5 + 0.125 = 0.101_2$, so $13.625_{10} = 1101.101_2$.
> - Normalize: $1101.101_2 = 1.101101_2 \times 2^3$, so the true exponent is $e = 3$ and the fractional bits are $101101$.
>
> **Step 4. Part (b): Assemble Sign ($S$), Biased Exponent ($E$), and Fraction ($F$)**
> - Sign bit: negative number $\implies S = 1$.
> - Biased exponent: $E = e + 127 = 3 + 127 = 130_{10} = 10000010_2$.
> - Fraction (23 bits, padded on the right with zeros): $F = 10110100000000000000000_2$.
> - Full 32-bit string grouped by 4-bit nibbles:
>
> $$1100\ 0001\ 0101\ 1010\ 0000\ 0000\ 0000\ 0000_2 = \text{0xC15A0000}$$
>
> > [!success] Answer
> > (a) $37 - 54 = 11101111_2 = -17_{10}$ (no overflow); $+85 + (+60) = 10010001_2$ causes **signed overflow** ($+145 > +127$). (b) IEEE 754 single precision: `1 10000010 10110100000000000000000` $= \text{0xC15A0000}$.

## 6. Boolean algebra, digital logic gates, and Karnaugh maps

Every arithmetic adder, register, and control-unit decoder inside a microprocessor is built from microscopic semiconductor switches (CMOS transistors) arranged into **logic gates**. Each gate takes binary voltage inputs (`0` = LOW, `1` = HIGH) and drives a deterministic binary output governed by **Boolean algebra**, formulated by George Boole and applied to switching circuits by Claude Shannon *(Mano Ch. 2)*.

### 6.1 Logic gates and truth tables

Seven standard logic gates form the building blocks of digital systems *(Mano Ch. 2)*:

| Gate | Boolean Expression | Output is `1` when... | Truth Table ($AB = 00, 01, 10, 11$) | Classification |
|---|---|---|---|---|
| **NOT** (Inverter) | $Y = \overline{A}$ (or $A'$) | Input $A$ is `0` | $A=0 \to 1;\ A=1 \to 0$ | Basic |
| **AND** | $Y = A \cdot B$ | **All** inputs are `1` | `0, 0, 0, 1` | Basic |
| **OR** | $Y = A + B$ | **At least one** input is `1` | `0, 1, 1, 1` | Basic |
| **NAND** | $Y = \overline{A \cdot B}$ | **Not all** inputs are `1` | `1, 1, 1, 0` | **Universal** |
| **NOR** | $Y = \overline{A + B}$ | **All** inputs are `0` | `1, 0, 0, 0` | **Universal** |
| **XOR** | $Y = A \oplus B = A\overline{B} + \overline{A}B$ | Inputs are **different** (odd parity) | `0, 1, 1, 0` | Exclusive |
| **XNOR** | $Y = \overline{A \oplus B} = AB + \overline{A}\overline{B}$ | Inputs are **equal** (equivalence) | `1, 0, 0, 1` | Exclusive |

> [!tip] Quick fact
> **NAND** and **NOR** are **universal gates**: any Boolean function (including NOT, AND, OR, and XOR) can be constructed using only NAND gates alone, or using only NOR gates alone *(Mano Ch. 2)*.

### 6.2 Boolean algebra laws and De Morgan's theorems

Boolean simplification reduces the number of logic gates on a chip. Fewer gates mean smaller silicon area, shorter propagation delay, and lower power draw. Key algebraic identities *(Mano Ch. 2)*:

- **Identity:** $A + 0 = A$, $\quad A \cdot 1 = A$
- **Null (Dominance):** $A + 1 = 1$, $\quad A \cdot 0 = 0$
- **Idempotent:** $A + A = A$, $\quad A \cdot A = A$
- **Complement:** $A + \overline{A} = 1$, $\quad A \cdot \overline{A} = 0$
- **Involution:** $\overline{\overline{A}} = A$
- **Distributive:** $A(B + C) = AB + AC$, $\quad A + BC = (A + B)(A + C)$ (note that OR distributes over AND in Boolean algebra, unlike ordinary arithmetic)
- **Absorption:** $A + AB = A$, $\quad A(A + B) = A$, $\quad A + \overline{A}B = A + B$

> [!info] De Morgan's theorems
> **De Morgan's theorems** convert complemented products into sums of complements and complemented sums into products of complements:
>
> $$\overline{A \cdot B} = \overline{A} + \overline{B} \qquad \text{and} \qquad \overline{A + B} = \overline{A} \cdot \overline{B}$$
>
> Memory rule: **"break the bar, change the sign"** (AND becomes OR, OR becomes AND).
>
> *(Mano Ch. 2)*

### 6.3 Canonical forms and Karnaugh maps (K-maps)

Any Boolean function of $n$ variables is uniquely specified by its truth table. Each row where the output equals `1` corresponds to a **minterm** $m_i$ (a product of all $n$ variables, complemented where the row has `0`). Summing all `1`-rows yields the canonical **Sum of Products (SOP)** form, written $F = \sum m(\dots)$. Dually, each `0`-row corresponds to a **maxterm** $M_i$, whose product gives the **Product of Sums (POS)** form $\prod M(\dots)$ *(Mano Ch. 2)*.

A **Karnaugh map (K-map)** rearranges the truth table into a 2D grid whose row and column headers follow **Gray code** (`00, 01, 11, 10`), so every pair of horizontally or vertically adjacent cells (including wrap-around between the leftmost and rightmost columns, or top and bottom rows) differs in **exactly one variable** *(Mano Ch. 3)*. Grouping adjacent `1`s into rectangular blocks of size $2^k$ ($1, 2, 4, 8, \dots$) automatically eliminates $k$ variables per loop:

1. Plot `1` for every listed minterm and `0` elsewhere.
2. Draw the **largest possible** rectangular power-of-two loops ($8$, then $4$, then $2$, then $1$) covering all `1`s, using wrap-around edges where helpful. Overlapping loops are allowed whenever they let you form a larger group.
3. For each loop, keep only the variables that stay **constant** across every cell in that loop (`1` $\to$ uncomplemented, `0` $\to$ complemented).
4. OR the resulting product terms together to form the minimized SOP expression.

![[cf-06-logic-gates-kmap.webp|480]]
*(a) Standard IEEE/ANSI logic gate symbols and Boolean equations; (b) 3-variable Karnaugh map for $F(A,B,C) = \sum m(0, 2, 4, 5, 6)$ showing the wrap-around quad ($\overline{C}$) and horizontal pair ($A\overline{B}$). Drawn from Mano Ch. 2 and Ch. 3.*

> [!example] Worked Example 6. De Morgan simplification and 3-variable K-map reduction (Board-style)
> (a) Simplify $Y = \overline{\overline{A}B + AB}$ using Boolean algebra and De Morgan's theorems.
> (b) Minimize $F(A,B,C) = \sum m(0, 2, 4, 5, 6)$ into minimal SOP form using a 3-variable Karnaugh map, and verify against the truth table.
>
> **Basis:** Boolean algebraic identities, De Morgan's theorems, and Gray-code K-map grouping *(Mano Ch. 2, 3)*.
>
> **Step 1. Part (a): Factor inside the bar first, then apply complement and identity laws**
>
> $$Y = \overline{(\overline{A} + A)B} = \overline{(1) \cdot B} = \overline{B}$$
>
> Alternative route via De Morgan's theorem directly:
>
> $$Y = \overline{\overline{A}B} \cdot \overline{AB} = (A + \overline{B})(\overline{A} + \overline{B}) = \overline{B} + A\overline{A} = \overline{B} + 0 = \overline{B}$$
>
> **Step 2. Part (b): Plot $F(A,B,C) = \sum m(0, 2, 4, 5, 6)$ on the 3-variable K-map (Figure 6b)**
> - Row $A = 0$: `1` at $BC = 00$ ($m_0$) and $BC = 10$ ($m_2$); `0` at $m_1, m_3$.
> - Row $A = 1$: `1` at $BC = 00$ ($m_4$), $BC = 01$ ($m_5$), and $BC = 10$ ($m_6$); `0` at $m_7$.
>
> **Step 3. Part (b): Form maximal power-of-two loops**
> - **Wrap-around quad** covering $\{m_0, m_2, m_4, m_6\}$ (columns `00` and `10`, both rows): $A$ changes (`0` and `1`), $B$ changes (`0` and `1`), and $C$ stays `0` $\implies$ term $\overline{C}$.
> - **Horizontal pair** covering $\{m_4, m_5\}$ (row $A = 1$, columns `00` and `01`): $A = 1$, $B = 0$, $C$ changes $\implies$ term $A\overline{B}$. (Overlap on $m_4$ is legal and gives a simpler term than isolating $m_5$ alone.)
>
> **Step 4. Part (b): Combine terms and verify**
>
> $$F(A,B,C) = \overline{C} + A\overline{B}$$
>
> Verification: $\overline{C} = 1$ for even minterms $\{0, 2, 4, 6\}$; $A\overline{B} = 1$ for $\{4, 5\}$; their union is $\{0, 2, 4, 5, 6\}$ exactly.
>
> > [!success] Answer
> > (a) $Y = \overline{B}$; (b) $F(A,B,C) = \overline{C} + A\overline{B}$.

## 7. Algorithms, control structures, flowcharts, and complexity

Before writing a single line of C, MATLAB, or Python, an engineer must specify the exact finite sequence of logical steps that transforms raw inputs into a verified numerical result. That language-independent procedure is an **algorithm** *(Brookshear Ch. 5)*.

### 7.1 Algorithm definition and Knuth's five properties

> [!info] Algorithm
> An **algorithm** is an ordered, finite set of unambiguous, executable instructions that takes zero or more inputs and terminates after a finite number of steps to produce one or more specified outputs.
>
> Donald Knuth's five essential properties of any valid algorithm:
> 1. **Finiteness:** it must always terminate after a finite number of steps.
> 2. **Definiteness:** every step must be precisely and unambiguously defined.
> 3. **Input:** it has zero or more well-defined inputs from a specified domain.
> 4. **Output:** it produces at least one output bearing a specified relation to the inputs.
> 5. **Effectiveness:** every step must be basic enough to be executed accurately in finite time.
>
> *(Brookshear Ch. 5)*

### 7.2 Structured control structures and ISO 5807 flowcharts

The **Structured Program Theorem** (Bohm and Jacopini, 1966) proves that any computable algorithm can be constructed from just **three** single-entry, single-exit control structures without using unstructured `goto` jumps *(Brookshear Ch. 5)*:

1. **Sequence:** statements execute strictly one after another in top-to-bottom order.
2. **Selection (branching):** a Boolean condition chooses between alternative paths (`if`, `if-else`, `switch`).
3. **Iteration (looping):** a block repeats while a condition holds.
   - **Pre-test loop (`while`, `for`):** tests the condition *before* entering the body. If initially false, the body executes **0 times**. If the body executes $N$ times, the loop condition is evaluated **$N + 1$ times** (the $N$ true evaluations plus $1$ final false exit check).
   - **Post-test loop (`do-while`, `repeat-until`):** executes the body *first*, then tests the condition. The body always executes **at least 1 time**, and for $N$ body executions the condition is evaluated **$N$ times**.

> [!tip] Quick fact
> Under **ISO/IEC 5807:1985**, a **terminator** (rounded pill/oval) marks Start/End, a **rectangle** marks a Process/assignment, a **parallelogram** marks Input/Output, a **diamond** marks a Decision branch, and a small **circle** marks an on-page Connector *(ISO/IEC 5807:1985)*.

![[cf-07-flowchart-symbols-example.webp|480]]
*(a) Standard ISO/IEC 5807 flowchart symbols; (b) complete structured flowchart for computing factorial $n!$ using a pre-test loop. Drawn from ISO/IEC 5807:1985 and Brookshear Ch. 5.*

### 7.3 Program errors, trace tables, and Big-O complexity

During testing and debugging, program defects fall into three standard categories *(Brookshear Ch. 5, 6)*:

- **Syntax error:** violation of language grammar (missing semicolon, misspelled keyword); caught by the compiler or parser before execution starts.
- **Runtime error:** illegal operation triggered during execution (division by zero, array index out of bounds, null pointer dereference).
- **Logic error:** program compiles and runs to completion without crashing, but produces the wrong numerical answer (e.g., off-by-one loop bound `<` instead of `<=`, or degrees passed to a radian sine function). A **dry-run trace table** (stepping through variables row by row by hand) is the primary tool for exposing logic errors.

To compare how algorithm runtime scales as input size $n$ grows large, computer science uses **Big-O notation** $O(g(n))$, which drops constant multipliers and lower-order terms to capture the dominant worst-case growth rate *(Brookshear Ch. 5)*:

| Big-O Class | Name | Typical Algorithm Example | Operations for $n = 1{,}024$ |
|---|---|---|---|
| $O(1)$ | Constant | Direct array element access `A[k]` | $1$ |
| $O(\log n)$ | Logarithmic | **Binary search** on a sorted array | $\lfloor \log_2 1024 \rfloor + 1 = 11$ |
| $O(n)$ | Linear | **Linear (sequential) search** on an unsorted array | $1{,}024$ |
| $O(n \log n)$ | Linearithmic | Merge sort, heapsort, average quicksort | $\approx 10{,}240$ |
| $O(n^2)$ | Quadratic | Bubble sort, insertion sort, nested $n \times n$ matrix loop | $\approx 1{,}048{,}576$ |

> [!example] Worked Example 7. Pre-test loop trace table and Big-O search comparison (Board-style)
> (a) Construct a dry-run trace table for the factorial flowchart in Figure 7(b) with input $n = 5$. State the final output, the number of loop body executions, and the number of condition checks (`i <= n`).
> (b) Compare the maximum (worst-case) number of element comparisons needed to search a sorted engineering property table of $n = 1{,}024$ entries using linear search versus binary search.
>
> **Basis:** Pre-test loop semantics and worst-case comparison bounds *(Brookshear Ch. 5)*.
>
> **Step 1. Part (a): Dry-run trace table for $n = 5$**
>
> | Step | Check `i <= 5` | Result | `fact` after body | `i` after body |
> |---|---|---|---|---|
> | Init | N/A | N/A | `1` | `1` |
> | Check 1 | `1 <= 5` | True (Body 1) | `1` | `2` |
> | Check 2 | `2 <= 5` | True (Body 2) | `2` | `3` |
> | Check 3 | `3 <= 5` | True (Body 3) | `6` | `4` |
> | Check 4 | `4 <= 5` | True (Body 4) | `24` | `5` |
> | Check 5 | `5 <= 5` | True (Body 5) | `120` | `6` |
> | Check 6 | `6 <= 5` | False (Exit) | `120` | `6` |
>
> Output: `fact = 120` ($5! = 120$). Loop body executes $5$ times; pre-test condition is checked $5 + 1 = 6$ times.
>
> **Step 2. Part (b): Linear search vs. binary search worst-case comparisons for $n = 1{,}024$**
> - Linear search checks every element in the worst case: $C_{\text{linear}} = n = 1{,}024\ \text{comparisons}$ ($O(n)$).
> - Binary search halves the remaining interval on each step:
>
> $$C_{\text{binary}} = \lfloor \log_2(1{,}024) \rfloor + 1 = 10 + 1 = 11\ \text{comparisons}$$
>
> > [!success] Answer
> > (a) Output $= 120$; body runs $5$ times; pre-test condition checked $6$ times. (b) Linear search: $1{,}024$ comparisons; binary search: $11$ comparisons.

## 8. Self-checks

> [!question]- 1. How many times more byte-addressable memory can a 32-bit address bus access compared to a 16-bit address bus?
> > [!success]- Answer
> > A 16-bit bus addresses $2^{16} = 64\ \text{KiB}$ and a 32-bit bus addresses $2^{32} = 4\ \text{GiB}$. The ratio is $2^{32} / 2^{16} = 2^{16} = 65{,}536$ times more addressable memory.

> [!question]- 2. Why does a brand-new external drive marketed as "1 TB" appear as roughly 931 GB inside Windows File Explorer?
> > [!success]- Answer
> > Drive manufacturers use SI decimal prefixes ($1\ \text{TB} = 10^{12}\ \text{bytes}$), whereas Windows divides by binary gibibytes ($1\ \text{GiB} = 2^{30} = 1{,}073{,}741{,}824\ \text{bytes}$) while still printing the label "GB". Dividing $10^{12} / 2^{30}$ gives $931.32\ \text{GiB}$.

> [!question]- 3. Why can a CPU execute a compiled C program faster than an equivalent interpreted script, and what trade-off does compilation introduce?
> > [!success]- Answer
> > A compiler translates the entire program into native machine instructions once ahead of time, so the CPU executes the binary directly with zero runtime translation overhead. The trade-off is that the compiled executable is tied to a specific CPU architecture and OS and must be recompiled after every source edit.

> [!question]- 4. Convert $(3\text{A})_{16}$ to binary and to decimal without using a calculator.
> > [!success]- Answer
> > Expand each hex digit into 4 bits: $3 = 0011_2$ and $\text{A} (10) = 1010_2$, so $(3\text{A})_{16} = (00111010)_2$. In decimal: $3(16) + 10(1) = 48 + 10 = 58_{10}$.

> [!question]- 5. In 8-bit two's complement, what decimal number does `10000000` represent, and why does it have no positive counterpart in 8 bits?
> > [!success]- Answer
> > `10000000` represents $-128_{10}$ ($-2^{7}$). Because zero (`00000000`) occupies one of the 128 non-negative patterns (`00000000` to `01111111`), positive 8-bit two's complement integers stop at $+127$, so $+128$ cannot be represented in 8 bits.

> [!question]- 6. A normalized IEEE 754 single-precision number has true binary exponent $e = -3$. What 8-bit binary pattern is stored in its exponent field $E$?
> > [!success]- Answer
> > Single precision uses bias $= 127$, so $E = e + 127 = -3 + 127 = 124_{10}$. Converting $124$ to 8-bit binary ($64 + 32 + 16 + 8 + 4$) gives `01111100`.

> [!question]- 7. A `while` loop (pre-test) and a `do-while` loop (post-test) both execute their loop body 12 times before terminating. How many times does each loop evaluate its exit condition?
> > [!success]- Answer
> > The pre-test `while` loop evaluates its condition $12 + 1 = 13$ times (12 true checks plus 1 final false check). The post-test `do-while` loop evaluates its condition exactly $12$ times (11 true checks to repeat plus 1 final false check to exit).

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: CPU timing, MIPS, and addressable memory
- **Spot it:** givens include clock frequency $f$ ($\text{MHz}$ or $\text{GHz}$), instruction count $\text{IC}$, $\text{CPI}$, or address-bus width $n$ bits.
- **3-Minute Steps:**
  1. Convert $f$ to $\text{Hz}$ ($\text{MHz} = 10^6$, $\text{GHz} = 10^9$). Note $1/(1\ \text{GHz}) = 1\ \text{ns}$.
  2. Compute $T_{\text{cycle}} = 1/f$, $T_{\text{exec}} = (\text{IC} \times \text{CPI})/f$, and $\text{MIPS} = f / (\text{CPI} \times 10^6)$.
  3. For address bus width $n$, compute $M_{\max} = 2^n\ \text{bytes}$ and divide by $2^{20}$ for $\text{MiB}$ or $2^{30}$ for $\text{GiB}$.
- **Traps & conventions:** mixing bits vs. bytes on word-addressable vs. byte-addressable machines (default is byte-addressable); forgetting $10^6$ in MIPS.
- **Sanity check:** a $2$ to $3\ \text{GHz}$ CPU has $T_{\text{cycle}}$ between $0.33$ and $0.50\ \text{ns}$, and $\text{MIPS}$ is roughly $1000 \times f_{\text{GHz}} / \text{CPI}$.

### Pattern 2: Cache EMAT and SI-to-IEC storage conversion
- **Spot it:** cache hit ratio $h$ (or miss rate $1-h$), $t_c$, $t_m$; or marketed drive size in GB/TB vs. OS-reported GiB/TiB.
- **3-Minute Steps:**
  1. Convert percentage $h$ to decimal (e.g., $92\% \to 0.92$).
  2. Apply sequential lookup $T_{\text{eff}} = t_c + (1 - h)\,t_m$ unless the problem states simultaneous lookup ($h\,t_c + (1-h)\,t_m$).
  3. For SI GB to IEC GiB, multiply by $10^9 / 2^{30} \approx 0.93132$; for SI TB to IEC GiB, multiply by $10^{12} / 2^{30} \approx 931.32$.
- **Traps & conventions:** using hit rate $h$ where miss rate $(1-h)$ belongs; confusing bits (`Mb`) with bytes (`MB`, divide by 8).
- **Sanity check:** $T_{\text{eff}}$ must always lie strictly between $t_c$ and $t_c + t_m$, and GiB count is always smaller than SI GB count.

### Pattern 3: Number base conversions (integers and fractions)
- **Spot it:** convert between base 2, 8, 10, 12, or 16, often with a radix point.
- **3-Minute Steps:**
  1. For base $r \to 10$: expand $\sum d_i r^i$ (negative powers to the right of the radix point).
  2. For $10 \to r$: repeated division on the integer part (read remainders **bottom to top**); repeated multiplication on the fractional part (read integer carries **top to bottom**).
  3. For $2 \leftrightarrow 8 \leftrightarrow 16$: never pass through base 10; group bits in 3s (octal) or 4s (hex) outward from the radix point.
- **Traps & conventions:** reading integer remainders top-to-bottom (reverses the number); padding fractional groups on the left instead of the right.
- **Sanity check:** a number in a larger base always has fewer or equal digits than the same value in a smaller base.

### Pattern 4: Two's complement arithmetic and IEEE 754 floating point
- **Spot it:** negative integer in $n$-bit binary, binary subtraction, overflow check, or 32-bit floating-point bit pattern.
- **3-Minute Steps:**
  1. Two's complement negation: flip all bits and add 1 (or copy up to first `1` from right, flip the rest).
  2. Check signed overflow: same-sign operands yielding opposite-sign MSB means overflow; opposite-sign operands never overflow.
  3. IEEE 754 single precision: convert magnitude to binary, normalize to $1.F \times 2^e$, set $S$ (`0` pos / `1` neg), compute $E = e + 127$ in 8 bits, pad $F$ to 23 bits on the right.
- **Traps & conventions:** forgetting to drop the implicit leading `1.` when filling $F$; using bias 128 instead of 127 (single) or 1023 (double).
- **Sanity check:** in single precision, positive numbers $\ge 1$ start with hex `3F800000` ($+1.0$) or higher; negative numbers $\le -1$ start with `BF800000` ($-1.0$) or higher.

### Pattern 5: Boolean simplification, K-maps, and flowchart/loop tracing
- **Spot it:** simplify a Boolean expression, minimize $\sum m(\dots)$, identify ISO 5807 symbol, or count loop iterations.
- **3-Minute Steps:**
  1. Apply De Morgan ("break the bar, change the sign") and absorption ($A + AB = A$, $A + \overline{A}B = A + B$).
  2. On a K-map, verify Gray-code headers (`00, 01, 11, 10`), check wrap-around edges, and loop maximal powers of 2.
  3. For loops, trace at least the first two and final exit iterations in a small table; remember pre-test checks $= N + 1$, post-test checks $= N$.
- **Traps & conventions:** ordering K-map columns as `00, 01, 10, 11` (breaks Gray-code adjacency); making K-map loops of size 3 or 6 (only powers of 2 are valid).
- **Sanity check:** plug one `1`-minterm and one `0`-minterm back into the simplified Boolean expression to confirm it matches the truth table.

## Appendix A. Formula sheet

### CPU performance and memory addressing

| Quantity | Formula | Symbols and Units |
|---|---|---|
| Clock cycle time | $T_{\text{cycle}} = \dfrac{1}{f}$ | $f$ in $\text{Hz}$ ($\text{s}^{-1}$); $T_{\text{cycle}}$ in $\text{s}$ (or $\text{ns}$) |
| CPU execution time | $T_{\text{exec}} = \dfrac{\text{IC} \times \text{CPI}}{f}$ | $\text{IC}$ = instruction count; $\text{CPI}$ = cycles/instruction |
| Throughput (MIPS) | $\text{MIPS} = \dfrac{\text{IC}}{T_{\text{exec}} \times 10^6} = \dfrac{f}{\text{CPI} \times 10^6}$ | Millions of instructions per second |
| Byte-addressable memory | $M_{\max} = 2^n\ \text{bytes}$ | $n$ = address-bus width in bits |

### Memory hierarchy, storage prefixes, and CPU scheduling

| Quantity | Formula | Symbols and Units |
|---|---|---|
| EMAT (sequential lookup) | $T_{\text{eff}} = h\,t_c + (1 - h)(t_c + t_m) = t_c + (1 - h)\,t_m$ | $h$ = hit ratio; $t_c$ = cache time; $t_m$ = DRAM time |
| EMAT (parallel lookup) | $T_{\text{eff, par}} = h\,t_c + (1 - h)\,t_m$ | Only when problem specifies simultaneous access |
| SI GB to IEC GiB | $C_{\text{GiB}} = C_{\text{GB}} \times \dfrac{10^9}{2^{30}}$ | $1\ \text{GB} = 10^9\ \text{B}$; $1\ \text{GiB} = 2^{30}\ \text{B}$ |
| Turnaround & waiting time | $\text{TAT} = t_{\text{completion}} - t_{\text{arrival}}$, $\quad \text{WT} = \text{TAT} - t_{\text{burst}}$ | Time in $\text{ms}$ or $\text{s}$ |

### Number systems, data representation, Boolean logic, and algorithms

| Quantity | Formula | Symbols and Units |
|---|---|---|
| Positional expansion | $N_r = \displaystyle\sum_{i=-k}^{m-1} d_i\,r^i$ | $r$ = radix (base); $0 \le d_i \le r - 1$ |
| $n$-bit two's complement range | $-2^{n-1} \text{ to } +(2^{n-1} - 1)$ | 8-bit: $-128$ to $+127$ |
| IEEE 754 normalized value | $V = (-1)^S \times (1.F)_2 \times 2^{E - \text{bias}}$ | Single: bias $= 127$ (8-bit $E$, 23-bit $F$); Double: bias $= 1023$ |
| De Morgan's theorems | $\overline{A \cdot B} = \overline{A} + \overline{B}$, $\quad \overline{A + B} = \overline{A} \cdot \overline{B}$ | Logical complement rules |
| Pre-test vs. post-test checks | Pre-test: $N + 1$ checks; Post-test: $N$ checks | $N$ = number of loop body executions |
| Binary search worst case | $C_{\max} = \lfloor \log_2 n \rfloor + 1$ | Sorted array of $n$ elements; complexity $O(\log n)$ |

## Appendix B. Board traps

1. **Volatile vs. non-volatile confusion:** RAM (SRAM and DRAM) is always volatile; ROM, EEPROM, Flash/SSD, and HDD are non-volatile.
2. **Bits (`b`) vs. Bytes (`B`):** Network speeds use bits per second (`Mbps`), while file sizes use bytes (`MB`). Divide `Mbps` by $8$ to get `MB/s`.
3. **SI decimal vs. IEC binary prefixes:** $1\ \text{GB} = 10^9\ \text{bytes}$, whereas $1\ \text{GiB} = 2^{30}\ \text{bytes} = 1{,}073{,}741{,}824\ \text{bytes}$. Never substitute $10^9$ for $2^{30}$ in address-bus or OS capacity problems.
4. **EMAT lookup convention:** Default sequential lookup is $t_c + (1 - h)\,t_m$, not $h\,t_c + (1 - h)\,t_m$ (which applies only to simultaneous lookup).
5. **Reading repeated-division remainders backwards:** Integer conversion reads remainders from **bottom to top** (last remainder is MSB); fractional multiplication reads integer parts from **top to bottom**.
6. **Padding binary fractions on the wrong side:** When grouping a binary fraction into octal (3 bits) or hex (4 bits), pad with **trailing zeros on the right** (e.g., $0.011_2 = 0.0110_2 = 0.6_{16}$, not $0.0011_2 = 0.3_{16}$).
7. **Two's complement asymmetry:** An 8-bit signed register holds $-128$ to $+127$, not $-128$ to $+128$. Trying to negate $-128$ in 8 bits overflows back to $-128$.
8. **Discard carry-out vs. signed overflow:** In two's complement addition, a carry out of the MSB does **not** by itself mean signed overflow (for instance, $(-1) + (+1) = 11111111 + 00000001 = (1)00000000$ has carry-out `1` and zero overflow). Signed overflow occurs only when two same-sign operands yield an opposite-sign MSB.
9. **Forgetting the hidden `1.` in IEEE 754:** The normalized significand is $(1.F)_2$, so the leading `1` before the binary point is omitted from the 23-bit fraction field $F$.
10. **Non-Gray-code K-map headers:** Writing K-map columns as `00, 01, 10, 11` destroys single-bit adjacency and produces wrong groupings. Always use `00, 01, 11, 10`.
11. **Invalid K-map loop sizes:** K-map groups must contain $1, 2, 4, 8, \dots$ ($2^k$) cells; a group of $3$ or $6$ cells is never valid.
12. **Off-by-one loop condition counts:** A pre-test `while` or `for` loop whose body runs $N$ times evaluates its loop condition $N + 1$ times, because the final false test is what terminates the loop.

## Appendix C. Source index

### Reference mapping

| Reference | Chapters / Scope | Pack Sections |
|---|---|---|
| Brookshear & Brylow, *Computer Science: An Overview* (13th ed.) | Ch. 1 (Data Storage), Ch. 2 (Data Manipulation), Ch. 3 (Operating Systems), Ch. 5 (Algorithms), Ch. 6 (Programming Languages) | Sections 1, 2, 3, 4, 5, 7 |
| Stallings, *Computer Organization and Architecture* (11th ed.) | Ch. 2 (Performance), Ch. 3 (Top-Level View), Ch. 4 (Cache Memory), Ch. 5 (Internal Memory), Ch. 8 (OS Support), Ch. 10 (Computer Arithmetic) | Sections 1, 2, 3, 5 |
| Mano & Ciletti, *Digital Design* (6th ed.) | Ch. 1 (Digital Systems and Binary Numbers), Ch. 2 (Boolean Algebra and Logic Gates), Ch. 3 (Gate-Level Minimization) | Sections 4, 5, 6 |
| IEEE Std 754-2019 | Single- and double-precision binary floating-point formats | Section 5 |
| ISO/IEC 5807:1985 | Standard flowchart symbols and conventions | Section 7 |
| CHED CMO No. 97, Series of 2017 | BSME curriculum scope for Computer Fundamentals and Programming | Overview, Sections 1 to 7 |

### Figure manifest (`Images/`)

| Figure | File | Section | Basis |
|---|---|---|---|
| Figure 1 | `cf-01-von-neumann-architecture.webp` | Section 1 | Von Neumann architecture and 3-bus layout (Stallings Ch. 3; Brookshear Ch. 2) |
| Figure 2 | `cf-02-memory-hierarchy.webp` | Section 2 | Five-tier memory hierarchy pyramid and volatility boundary (Stallings Ch. 4) |
| Figure 3 | `cf-03-software-layers-translators.webp` | Section 3 | Software layers stack and compiler vs. interpreter pipelines (Brookshear Ch. 3, 6) |
| Figure 4 | `cf-04-base-conversion-map.webp` | Section 4 | 12-bit binary word grouped into 3-bit octal and 4-bit hex digits (Mano Ch. 1) |
| Figure 5 | `cf-05-twos-complement-ieee754.webp` | Section 5 | 4-bit two's complement wheel and IEEE 754 32-bit layout for $-13.625_{10}$ (Stallings Ch. 10; IEEE 754-2019) |
| Figure 6 | `cf-06-logic-gates-kmap.webp` | Section 6 | Standard IEEE/ANSI logic gate symbols and 3-variable K-map for $\sum m(0,2,4,5,6)$ (Mano Ch. 2, 3) |
| Figure 7 | `cf-07-flowchart-symbols-example.webp` | Section 7 | ISO/IEC 5807 flowchart legend and pre-test factorial $n!$ flowchart (ISO/IEC 5807:1985; Brookshear Ch. 5) |
