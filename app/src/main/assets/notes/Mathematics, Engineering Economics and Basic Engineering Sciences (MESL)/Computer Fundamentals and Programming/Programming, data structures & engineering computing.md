---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: Computer Fundamentals and Programming
topic: "Programming, data structures & engineering computing"
subtopic:
  - "Control flow, functions, arrays & OOP"
  - "Numerical computation & algorithms"
concepts:
  - C build pipeline (preprocessor, compiler, assembler, linker), variables, data types, operator precedence, and type casting
  - Structured control flow (if-else, switch, for, while, do-while, break, continue, short-circuit evaluation)
  - Functions, prototypes, scope, call-by-value vs call-by-reference, call-stack activation frames, and recursion
  - 1D and 2D arrays, row-major vs column-major memory address calculation, C strings, structs, unions, and MATLAB vectors
  - Process memory map (text, data, heap, stack), pointers, pointer arithmetic, dynamic memory allocation (malloc, calloc, free), and text vs binary file I/O
  - Object-oriented programming (encapsulation, classes, constructors, inheritance, polymorphism, and composition)
  - Abstract data types (stack, queue, linked list, binary search tree, hash table), sorting algorithms, and Big-O complexity
  - Numerical error analysis (true and approximate relative error, round-off, truncation, machine epsilon, catastrophic cancellation)
  - Engineering numerical methods (bisection, Newton-Raphson, Gaussian elimination with partial pivoting, composite trapezoidal and Simpson's 1/3 integration)
sources:
  - "Kernighan & Ritchie, The C Programming Language (2nd ed.), Ch. 1 to 7 (cited by chapter)"
  - "Deitel & Deitel, C How to Program (8th ed.), Ch. 2 to 11 (cited by chapter)"
  - "Cormen, Leiserson, Rivest, & Stein, Introduction to Algorithms (4th ed.), Ch. 2, 3, 10, 11, and 12 (cited by chapter)"
  - "Chapra & Canale, Numerical Methods for Engineers (8th ed.), Ch. 3, 4, 5, 6, 9, and 21 (cited by chapter)"
  - "Gilat, MATLAB: An Introduction with Applications (6th ed.), Ch. 2 to 6 (cited by chapter)"
  - "CHED Memorandum Order No. 97, Series of 2017 (Policies, Standards and Guidelines for the BSME Program)"
status: unread
board-subject: MESL
tags:
  - programming
  - data-structures
  - engineering-computing
  - numerical-methods
  - c-programming
  - matlab
  - reading-pack
semester: 2nd Year - 2nd Semester
needs:
  - "[[Computer fundamentals]]"
  - "[[Algebra and Equations]]"
---

# Programming, data structures & engineering computing

> [!abstract] Overview
> - **Section 1** covers the C compilation pipeline, primitive data types, memory footprints, operator precedence, integer division vs. floating-point casting, short-circuit logic, and structured control flow in C and MATLAB (Worked Example 1).
> - **Section 2** develops modular functions, prototypes, storage classes, call-by-value vs. call-by-reference, call-stack activation frames, and recursion vs. iteration (Worked Example 2).
> - **Section 3** builds 1D and 2D arrays, row-major vs. column-major byte-address calculation, null-terminated C strings, structs with memory alignment, unions, and MATLAB matrix indexing (Worked Example 3).
> - **Section 4** explains the process memory map (text, data, heap, stack), pointer dereferencing and scaled pointer arithmetic, dynamic memory allocation, and text vs. binary file I/O for engineering logs (Worked Example 4).
> - **Section 5** introduces object-oriented programming: encapsulation, classes, constructors, inheritance, polymorphism, and composition for modeling mechanical equipment (Worked Example 5).
> - **Section 6** covers linear and nonlinear data structures (stacks, queues, linked lists, binary search trees, hash tables), core sorting algorithms, and Big-O time and space analysis (Worked Example 6).
> - **Section 7** develops engineering numerical computing: round-off and truncation errors, machine epsilon, catastrophic cancellation, bisection and Newton-Raphson root-finding, Gaussian elimination, and composite trapezoidal and Simpson's 1/3 integration (Worked Example 7).
> - **Section 8** provides seven folded self-checks, followed by the **Board-Exam Solving Guide (Under 3 Minutes)** and Appendices A through C.

**Sources.** Standard undergraduate engineering references cited by chapter: Kernighan and Ritchie, *The C Programming Language* (2nd ed.), cited as *(K&R Ch. n)*; Deitel and Deitel, *C How to Program* (8th ed.), cited as *(Deitel Ch. n)*; Cormen, Leiserson, Rivest, and Stein, *Introduction to Algorithms* (4th ed.), cited as *(CLRS Ch. n)*; Chapra and Canale, *Numerical Methods for Engineers* (8th ed.), cited as *(Chapra Ch. n)*; Gilat, *MATLAB: An Introduction with Applications* (6th ed.), cited as *(Gilat Ch. n)*; and *CHED Memorandum Order No. 97, Series of 2017* (BSME curriculum). Appendix C maps each reference and lists the figure specifications.

**How to read this pack.** Sections 1, 2, 5, and 6 establish program semantics, tracing rules, and structural trade-offs. Sections 3, 4, and 7 are directly computational (memory-address arithmetic, heap sizing, file storage, root-finding iterations, and numerical integration). Trace every code snippet and compute every numerical step by hand before opening the answer box.

**Assumed background.** This pack builds directly on [[Computer fundamentals]] (Von Neumann memory, two's complement integers, IEEE 754 floating-point representation, Boolean algebra, ISO 5807 flowcharts, and introductory Big-O notation) and [[Algebra and Equations]] (polynomial roots, linear systems, significant figures, and relative error). It prepares the computational foundation for [[Mechatronic architecture & interfacing]] and [[Numerical Methods for ODEs]].

## 1. Programming fundamentals: data types, operators, and control flow

A processor executes only binary machine instructions fetched from RAM, as established in [[Computer fundamentals]]. Writing engineering software directly in binary opcodes is impractical, so engineers write structured text in a high-level language such as **C** (for embedded controllers and high-speed solvers) or **MATLAB** (for matrix math and plotting), then rely on a toolchain to translate that source text into executable instructions *(K&R Ch. 1; Gilat Ch. 1)*.

### 1.1 The C build pipeline, variables, and data types

In a compiled language like C, turning a source file `main.c` into a runnable binary takes four sequential stages *(Deitel Ch. 1; K&R Ch. 1)*:

1. **Preprocessor:** handles directives beginning with `#` (such as `#include <math.h>` and `#define PI 3.14159265`) and expands header declarations and text macros before compilation begins.
2. **Compiler:** checks syntax and data types, then translates the preprocessed C code into target-specific assembly language.
3. **Assembler:** converts assembly mnemonics into binary machine code stored in an **object file** (`.o` or `.obj`).
4. **Linker:** combines one or more object files with external library binaries (such as the standard math library `libm`) to resolve function addresses and produce the final executable file.

![[pdec-01-compilation-control-flow.webp|480]]
*(a) Four-stage C/C++ build pipeline from source code to executable binary; (b) pre-test versus post-test loop control flow. Drawn from K&R Ch. 1, 3 and Deitel Ch. 1, 4.*

A **variable** is a named region of RAM whose **data type** tells the compiler two things: how many bytes to reserve and how to interpret the stored bit pattern (using the two's complement and IEEE 754 encodings from [[Computer fundamentals]]) *(K&R Ch. 2)*.

> [!info] Static vs. dynamic typing
> A **statically typed** language (such as C, C++, or Java) binds every variable to a fixed data type at compile time so the compiler catches type mismatches before execution. A **dynamically typed** language (such as MATLAB or Python) attaches types to values at runtime, so a variable name can hold different types during execution.
>
> *(K&R Ch. 2; Gilat Ch. 2)*

| C Data Type | Typical Size (64-bit LP64 / LLP64) | Encoding | Approximate Range / Precision | Typical Engineering Use |
|---|---|---|---|---|
| `char` | $1\ \text{byte}$ ($8\ \text{bits}$) | Signed or unsigned integer / ASCII | $-128$ to $+127$ (signed) or $0$ to $255$ (unsigned) | Single ASCII characters, raw byte buffers |
| `int` | $4\ \text{bytes}$ ($32\ \text{bits}$) | Two's complement | $-2{,}147{,}483{,}648$ to $+2{,}147{,}483{,}647$ ($\approx \pm 2.15 \times 10^9$) | Loop counters, array indices, discrete counts |
| `long long` | $8\ \text{bytes}$ ($64\ \text{bits}$) | Two's complement | $\approx \pm 9.22 \times 10^{18}$ | Large timestamps, byte offsets |
| `float` | $4\ \text{bytes}$ ($32\ \text{bits}$) | IEEE 754 single precision | $\pm 3.4 \times 10^{38}$; $\approx 7$ significant decimal digits | Memory-constrained sensor arrays, GPU work |
| `double` | $8\ \text{bytes}$ ($64\ \text{bits}$) | IEEE 754 double precision | $\pm 1.8 \times 10^{308}$; $\approx 15$ to $17$ significant decimal digits | Default for mechanical and numerical computing |

*(K&R Ch. 2; Deitel Ch. 2)*

> [!tip] Quick fact
> In C, **double** ($8\ \text{bytes}$, IEEE 754 double precision) is the standard type for engineering calculations, and in MATLAB every numeric literal defaults to `double` unless explicitly cast *(Gilat Ch. 2)*. Using `float` in iterative solvers invites severe round-off accumulation.

### 1.2 Operators, precedence, type casting, and integer division

When an expression contains multiple operators without parentheses, **operator precedence** decides which operation binds first, and **associativity** breaks ties among equal-precedence operators *(K&R Ch. 2)*:

1. **Highest:** parentheses `()`, array subscript `[]`, member access `.` and `->` (left to right).
2. **Unary:** logical NOT `!`, bitwise NOT `~`, unary minus `-`, increment/decrement `++` `--`, address-of `&`, dereference `*`, explicit cast `(double)` (right to left).
3. **Multiplicative:** `*`, `/`, modulus `%` (left to right).
4. **Additive:** `+`, `-` (left to right).
5. **Relational and equality:** `<`, `<=`, `>`, `>=` before `==`, `!=` (left to right).
6. **Logical:** `&&` (AND) binds tighter than `||` (OR) (left to right).
7. **Lowest:** assignment `=`, `+=`, `-=`, `*=` (right to left).

A frequent source of bugs in C and Java is **integer division**: dividing two `int` operands truncates the fractional part toward zero *before* any surrounding floating-point operation executes *(K&R Ch. 2)*. For example, `5 / 2` evaluates to `2`, and `double ratio = 5 / 2;` stores `2.0`, not `2.5`. To force floating-point division, promote at least one operand using an explicit **type cast** (`(double)5 / 2`) or a floating-point literal (`5.0 / 2`).

> [!tip] Quick fact
> In C, `=` is **assignment** (`x = 5` stores 5 in `x`), whereas `==` is **equality comparison** (`x == 5` yields `1` if true or `0` if false). Writing `if (x = 5)` assigns `5` (nonzero = true) instead of testing equality *(K&R Ch. 2)*.

Logical expressions using `&&` and `||` obey **short-circuit evaluation**: in `A && B`, if `A` is false (`0`), `B` is never evaluated; in `A || B`, if `A` is true (nonzero), `B` is never evaluated *(K&R Ch. 2)*. Engineers rely on short-circuiting to guard against runtime crashes, as in `if (n != 0 && total / n > 10.0)`, which guarantees `total / n` never divides by zero.

### 1.3 Selection and iteration in C and MATLAB

Section 7 of [[Computer fundamentals]] established the three structured control structures (sequence, selection, iteration) and pre-test vs. post-test loop counts. High-level languages map those structures directly to syntax *(K&R Ch. 3; Gilat Ch. 6)*:

- **Selection:** `if / else if / else` handles arbitrary Boolean ranges, while `switch (expr)` dispatches on discrete integer or character constants. In C, omitting `break;` inside a `switch` `case` causes **fall-through** into the next `case` block *(K&R Ch. 3)*.
- **Iteration:** `for (init; cond; update)` and `while (cond)` are **pre-test loops** (body executes $0$ to $N$ times; condition checked $N + 1$ times). `do { ... } while (cond);` is a **post-test loop** (body executes at least once; condition checked $N$ times).
- **Loop jump statements:** `break` exits the innermost enclosing loop (or `switch`) immediately; `continue` skips the rest of the current iteration and jumps straight to the loop's next condition/update check *(K&R Ch. 3)*.

> [!example] Worked Example 1. Operator precedence, integer division, and nested loop trace (Board-style)
> (a) In C, given `int a = 7, b = 2;` and `double c = 3.0;`, evaluate the three expressions:
> $E_1 = \texttt{(a / b) * c}$, $E_2 = \texttt{((double)a / b) * c}$, and $E_3 = \texttt{a + b * 4 - a \% b}$.
> (b) Trace the following C nested loop and determine the total number of inner-loop iterations and the final value of `total`:
> ```c
> int total = 0;
> for (int i = 1; i <= 4; i++) {
>     for (int j = i; j <= 4; j++) {
>         if ((i + j) % 2 == 0) {
>             total += i * j;
>         }
>     }
> }
> ```
>
> **Basis:** C operator precedence, integer division truncation, and pre-test `for`-loop execution rules *(K&R Ch. 2, 3)*.
>
> **Step 1. Part (a): Evaluate $E_1$, $E_2$, and $E_3$**
> - For $E_1$: `a / b` performs integer division `7 / 2 = 3` (fraction truncated), then multiplies by `double c = 3.0`:
>
> $$E_1 = 3 \times 3.0 = 9.0$$
>
> - For $E_2$: `(double)a` casts `7` to `7.0`, so `7.0 / 2` performs floating-point division `3.5`:
>
> $$E_2 = 3.5 \times 3.0 = 10.5$$
>
> - For $E_3$: multiplicative operators (`*`, `%`) bind before `+` and `-`; `7 % 2` gives remainder `1`:
>
> $$E_3 = 7 + (2 \times 4) - (7 \bmod 2) = 7 + 8 - 1 = 14$$
>
> **Step 2. Part (b): Dry-run trace table for the nested `for` loop**
> The inner loop starts at `j = i`, so the inner iteration count is $4 + 3 + 2 + 1 = 10$ iterations.
>
> | `i` | `j` | `i + j` | `(i + j) % 2 == 0` | Added (`i * j`) | `total` |
> |---|---|---|---|---|---|
> | `1` | `1` | `2` | True | `1` | `1` |
> | `1` | `2` | `3` | False | `0` | `1` |
> | `1` | `3` | `4` | True | `3` | `4` |
> | `1` | `4` | `5` | False | `0` | `4` |
> | `2` | `2` | `4` | True | `4` | `8` |
> | `2` | `3` | `5` | False | `0` | `8` |
> | `2` | `4` | `6` | True | `8` | `16` |
> | `3` | `3` | `6` | True | `9` | `25` |
> | `3` | `4` | `7` | False | `0` | `25` |
> | `4` | `4` | `8` | True | `16` | `41` |
>
> > [!success] Answer
> > (a) $E_1 = 9.0$, $E_2 = 10.5$, $E_3 = 14$. (b) Inner loop executes $10$ times; final `total = 41`.

## 2. Functions, modularity, recursion, and stack frames

Large engineering programs (such as a thermal-cycle simulator or truss finite-element solver) cannot be maintained as a single thousand-line `main()` block. **Modular programming** decomposes a complex problem into independent, testable **functions** (subprograms) with well-defined inputs and outputs *(K&R Ch. 4; Deitel Ch. 5)*.

### 2.1 Function prototypes, scope, and parameter passing

A **function prototype** declares a function's return type, name, and parameter types before its first call (for example, `double reynolds(double v, double D, double nu);`), enabling the compiler to verify argument counts and types across files *(K&R Ch. 4)*.

Variables have both **scope** (where the name is visible in source code) and **lifetime** (how long the memory stays allocated):

- **Local (automatic) variables:** declared inside a function or `{ }` block; created on the call stack when execution enters the block and destroyed on exit.
- **Global variables:** declared outside all functions; live in the static Data/BSS segment for the entire program run. Overusing globals creates hidden dependencies between modules and makes debugging difficult *(K&R Ch. 4)*.
- **Static local variables (`static`):** visible only inside their enclosing function, but stored in the Data/BSS segment so they retain their value between calls *(K&R Ch. 4)*.

> [!info] Call-by-value vs. call-by-reference
> In **call-by-value** (C's default mechanism), the caller passes a *copy* of each argument's value into the function's local parameter; modifying the parameter inside the function never alters the caller's original variable. In **call-by-reference** (simulated in C by passing a pointer `&x`, or native in C++ via `double& x`), the function receives the memory address of the caller's variable, so writes through that reference modify the caller's variable directly.
>
> *(K&R Ch. 1, 5; Deitel Ch. 5)*

> [!tip] Quick fact
> In C, scalar variables (`int`, `double`, `struct`) are passed **by value** by default, whereas passing an **array name** passes the memory address of its first element (`&arr[0]`), allowing the callee to modify array elements directly without copying the entire array *(K&R Ch. 5)*.

### 2.2 Call-stack activation frames and recursion

Every time a function is called, the runtime pushes a **stack frame** (activation record) onto the **call stack** containing the function's parameters, local variables, and the **return address** (the instruction in the caller to resume after `return`) *(Deitel Ch. 5; Brookshear Ch. 5)*. When the function returns, its frame is popped and reclaimed immediately.

> [!info] Recursion
> **Recursion** is a problem-solving technique in which a function calls itself on a strictly smaller subproblem until it reaches a **base case** that returns directly without further recursive calls.
>
> Two mandatory parts of every terminating recursive function:
> 1. **Base case:** a stopping condition that returns a direct result.
> 2. **Recursive step:** a self-call whose arguments move strictly closer to the base case.
>
> *(K&R Ch. 4; Deitel Ch. 5)*

![[pdec-02-call-stack-recursion.webp|480]]
*Call-stack activation frames pushed during recursive evaluation of `fact(4)` and popped as return values unwind back to `main()`. Drawn from Deitel Ch. 5 and K&R Ch. 4.*

Recursion expresses divide-and-conquer algorithms (merge sort, tree traversal, quicksort) cleanly, but each active recursive call consumes a full stack frame. If a recursive function has depth $n$, it uses $O(n)$ stack memory, whereas an equivalent loop uses $O(1)$ stack memory. If the base case is omitted or unreachable, the stack grows until it hits its OS limit and triggers a **stack overflow** runtime crash *(Deitel Ch. 5)*.

> [!example] Worked Example 2. Parameter passing and recursive call-stack trace (Board-style)
> (a) Trace the following C functions starting from `int x = 10, y = 4;` in `main()`, and state the values of `x` and `y` after both calls:
> ```c
> void swap_val(int a, int b) { int t = a; a = b; b = t; }
> void scale_ref(int *p, int k) { *p = (*p) * k + 3; }
> // Inside main():
> swap_val(x, y);
> scale_ref(&x, y);
> ```
> (b) Trace the recursive function `power(2, 5)` defined by:
> ```c
> int power(int base, int exp) {
>     if (exp == 0) return 1;
>     return base * power(base, exp - 1);
> }
> ```
> Find the returned value, the total number of calls to `power`, and the maximum simultaneous stack depth of `power` frames.
>
> **Basis:** C call-by-value vs. pointer-based call-by-reference semantics and call-stack frame allocation *(K&R Ch. 4, 5)*.
>
> **Step 1. Part (a): Trace `swap_val(x, y)` and `scale_ref(&x, y)`**
> - `swap_val(x, y)` copies `10` into local `a` and `4` into local `b`. Swapping `a` and `b` alters only the local stack frame; when `swap_val` returns, `x = 10` and `y = 4` remain unchanged.
> - `scale_ref(&x, y)` passes the address of `x` into pointer `p` and copies `4` into `k`. Dereferencing `*p` reads and updates `x` directly:
>
> $$x_{\text{new}} = (10)(4) + 3 = 43$$
>
> Variable `y` was passed by value and stays `4`.
>
> **Step 2. Part (b): Trace recursive calls and stack unwinding for `power(2, 5)`**
>
> | Call Depth | Active Call | Action / Wait | Returned Value |
> |---|---|---|---|
> | 1 | `power(2, 5)` | Calls `power(2, 4)` | $2 \times 16 = 32$ |
> | 2 | `power(2, 4)` | Calls `power(2, 3)` | $2 \times 8 = 16$ |
> | 3 | `power(2, 3)` | Calls `power(2, 2)` | $2 \times 4 = 8$ |
> | 4 | `power(2, 2)` | Calls `power(2, 1)` | $2 \times 2 = 4$ |
> | 5 | `power(2, 1)` | Calls `power(2, 0)` | $2 \times 1 = 2$ |
> | 6 | `power(2, 0)` | Base case (`exp == 0`) | $1$ |
>
> Total calls to `power` $= 6$; maximum simultaneous `power` frames on the call stack $= 6$.
>
> > [!success] Answer
> > (a) After both calls, `x = 43` and `y = 4`. (b) `power(2, 5) = 32`; total calls $= 6$; maximum stack depth $= 6$ frames.

## 3. Arrays, strings, structs, and memory layout

Engineering datasets rarely consist of isolated scalars. Temperature profiles along a fin, nodal displacements in a frame, and steam-table grids all require **composite data structures** that pack multiple values into organized memory blocks *(K&R Ch. 5, 6; Gilat Ch. 2)*.

### 3.1 Contiguous 1D and 2D arrays: row-major vs. column-major order

An **array** stores a fixed-size sequence of elements of the **same data type** in **contiguous** (adjacent) RAM bytes *(K&R Ch. 5)*. Because every element has the same size $s$ bytes, the CPU computes the address of element $k$ in a 1D array in $O(1)$ constant time without scanning earlier elements:

$$\text{Addr}(A[k]) = B + k \cdot s \quad (\text{0-based indexing: } k = 0, 1, \dots, n - 1)$$

where $B$ is the base address of the array (`&A[0]`) and $s = \texttt{sizeof(element)}$ in bytes.

Physical RAM is one-dimensional (a linear sequence of byte addresses). To store a 2D matrix $A$ having $M$ rows and $N$ columns, a language must flatten rows and columns onto that 1D address line using one of two standard conventions *(K&R Ch. 5; Gilat Ch. 2)*:

- **Row-major order (C, C++, Python/NumPy):** stores all elements of Row 0 contiguously, followed by Row 1, and so on. For 0-based indices $(i, j)$ ($0 \le i < M$, $0 \le j < N$):

$$\text{Addr}_{\text{row-major}}(i, j) = B + (i \cdot N + j) \cdot s$$

- **Column-major order (MATLAB, Fortran, Julia):** stores all elements of Column 0 contiguously, followed by Column 1, and so on. For 0-based indices $(i, j)$ (or 1-based MATLAB indices $(r, c)$ with $i = r - 1$, $j = c - 1$):

$$\text{Addr}_{\text{col-major}}(i, j) = B + (j \cdot M + i) \cdot s$$

![[pdec-03-array-memory-layout.webp|480]]
*Linear RAM layout of a $2 \times 3$ `double` matrix comparing row-major order (C/C++/NumPy) and column-major order (MATLAB/Fortran). Drawn from K&R Ch. 5 and Gilat Ch. 2.*

> [!tip] Quick fact
> **Indexing convention split:** C, C++, Java, and Python use **0-based indexing** (`A[0]` to `A[n-1]`), whereas **MATLAB** and **Fortran** use **1-based indexing** (`A(1)` to `A(n)`). Accessing `A[n]` in C is an **out-of-bounds** bug that corrupts adjacent memory or triggers a segmentation fault *(K&R Ch. 5; Gilat Ch. 2)*.

Because of spatial locality in CPU caches (see [[Computer fundamentals]] Section 2.1), traversing a large matrix in its native contiguous order (inner loop over columns `j` in C; inner loop over rows `i` in MATLAB) avoids cache misses and runs faster than striding across non-adjacent rows or columns.

### 3.2 Strings, structs, unions, and MATLAB matrix operations

- **C strings:** C has no built-in string primitive; a string is a `char` array terminated by the **null character** `'\0'` (ASCII code `0`). Storing a 10-character text label such as `"PUMP-01-AB"` therefore requires **$10 + 1 = 11$ bytes** *(K&R Ch. 1, 5)*.
- **Structures (`struct`):** group fields of **different** data types into one named record (for example, a sensor tag `char`, temperature `double`, and error code `int`). To satisfy hardware **memory alignment** (reading an 8-byte `double` on an 8-byte address boundary in one bus cycle), the compiler inserts invisible **padding bytes** between or after fields, so `sizeof(struct)` is often larger than the sum of its member sizes *(K&R Ch. 6)*. Ordering fields from largest alignment (`double`) to smallest (`char`) minimizes wasted padding.
- **Unions (`union`):** store multiple member declarations at the **same starting memory address**, so only one member holds a valid value at a time; the union's size equals its largest member (rounded up to alignment) *(K&R Ch. 6)*.
- **MATLAB array vs. matrix operators:** in MATLAB, `A * B` performs **linear-algebraic matrix multiplication** ($M \times K$ times $K \times N$), whereas `A .* B`, `A ./ B`, and `A .^ 2` (with a leading dot) perform **element-by-element** operations on same-sized arrays *(Gilat Ch. 3)*.

> [!example] Worked Example 3. 2D array address calculation and struct alignment (Board-style)
> (a) A $4 \times 6$ matrix $A$ of 8-byte `double` values starts at base memory address $B = \texttt{0x1000}$ ($4{,}096_{10}$). Compute the total size of $A$ in bytes, the byte address of element `A[2][5]` in row-major order (C, 0-based), and the byte address of the same logical position `A(3,6)` in column-major order (MATLAB, 1-based). Express both addresses in decimal and hexadecimal.
> (b) On a 64-bit system where `char` aligns to 1 byte, `int` (4 bytes) aligns to 4 bytes, and `double` (8 bytes) aligns to 8 bytes, compare the total `sizeof` of:
> ```c
> struct S1 { char id; double temp_C; int status; };
> struct S2 { double temp_C; int status; char id; };
> ```
>
> **Basis:** Row-major and column-major linear indexing formulas and natural hardware alignment rules *(K&R Ch. 5, 6; Gilat Ch. 2)*.
>
> **Step 1. Part (a): Total matrix size**
>
> $$\text{Size} = M \times N \times s = 4 \times 6 \times 8\ \text{bytes} = 192\ \text{bytes}$$
>
> **Step 2. Part (a): Row-major address for `A[2][5]` ($M = 4, N = 6, i = 2, j = 5$)**
>
> $$\text{Element offset} = i \cdot N + j = (2)(6) + 5 = 17\ \text{elements}$$
>
> $$\text{Byte offset} = 17 \times 8\ \text{bytes} = 136\ \text{bytes} = \texttt{0x88}$$
>
> $$\text{Addr}_{\text{row-major}} = 4{,}096 + 136 = 4{,}232_{10} = \texttt{0x1088}$$
>
> **Step 3. Part (a): Column-major address for `A(3,6)` ($i = 3 - 1 = 2$, $j = 6 - 1 = 5$)**
>
> $$\text{Element offset} = j \cdot M + i = (5)(4) + 2 = 22\ \text{elements}$$
>
> $$\text{Byte offset} = 22 \times 8\ \text{bytes} = 176\ \text{bytes} = \texttt{0xB0}$$
>
> $$\text{Addr}_{\text{col-major}} = 4{,}096 + 176 = 4{,}272_{10} = \texttt{0x10B0}$$
>
> **Step 4. Part (b): Struct layout and padding**
> Sum of raw field sizes $= 1 + 8 + 4 = 13\ \text{bytes}$ for both structs, and overall struct alignment equals the largest member alignment ($8\ \text{bytes}$).
> - In `struct S1`: `id` at byte `0` (1 B) + `7 B` padding so `temp_C` starts at byte `8` (bytes `8..15`) + `status` at bytes `16..19` (4 B) + `4 B` trailing padding so total size is a multiple of 8 $\implies \texttt{sizeof(S1)} = 24\ \text{bytes}$.
> - In `struct S2`: `temp_C` at bytes `0..7` (8 B) + `status` at bytes `8..11` (4 B) + `id` at byte `12` (1 B) + `3 B` trailing padding to reach a multiple of 8 $\implies \texttt{sizeof(S2)} = 16\ \text{bytes}$.
>
> > [!success] Answer
> > (a) Total size $= 192\ \text{bytes}$; row-major `A[2][5]` $= 4{,}232_{10}$ (`0x1088`); column-major `A(3,6)` $= 4{,}272_{10}$ (`0x10B0`). (b) `sizeof(S1) = 24 bytes`; `sizeof(S2) = 16 bytes` (reordering saves 33% memory).

## 4. Pointers, dynamic memory, and file I/O

Static arrays require knowing the size at compile time, and stack space is strictly limited (typically 1 to 8 MiB per thread). When an engineering solver reads a mesh size $N$ from an input file at runtime, it must request memory dynamically from the operating system and stream large datasets to and from disk *(K&R Ch. 5, 7; Deitel Ch. 7, 11)*.

### 4.1 Process memory layout and pointer arithmetic

A running program's virtual address space is divided into four main regions *(Deitel Ch. 7)*:

- **Text (Code) segment:** read-only compiled machine instructions.
- **Data / BSS segment:** initialized (`Data`) and zero-initialized (`BSS`) global and `static` variables.
- **Heap:** large pool of dynamic memory managed explicitly at runtime (`malloc`, `calloc`, `realloc`, `free` in C; `new`/`delete` in C++).
- **Stack:** LIFO region holding function activation frames and local automatic variables. It grows toward lower addresses as functions are called.

> [!info] Pointer
> A **pointer** is a variable whose stored value is the **memory address** of another object in RAM.
>
> Core C operators:
> - **Address-of (`&x`):** yields the memory address of variable `x`.
> - **Dereference (`*p`):** accesses the value stored at the address held in pointer `p`.
>
> *(K&R Ch. 5)*

![[pdec-04-memory-map-pointers.webp|480]]
*(a) Standard process virtual memory map showing Stack, Heap, Data/BSS, and Text segments; (b) scaled pointer arithmetic on an array of 8-byte doubles. Drawn from K&R Ch. 5 and Deitel Ch. 7.*

Adding an integer $k$ to a pointer `p` of type `T *` does **not** add $k$ bytes; **pointer arithmetic** scales automatically by the target element size *(K&R Ch. 5)*:

$$\text{Address}(p + k) = \text{Address}(p) + k \times \texttt{sizeof}(T)$$

Thus `*(p + k)` is strictly equivalent to `p[k]`. For `double *p` (`sizeof(double) = 8`), `p + 1` advances by $8\ \text{bytes}$, not $1\ \text{byte}$.

### 4.2 Dynamic memory allocation and common memory hazards

In C, `<stdlib.h>` provides dynamic heap allocation *(K&R Ch. 7, 8)*:

- `malloc(n * sizeof(double))`: reserves a contiguous block of uninitialized bytes on the heap and returns a pointer (or `NULL` if allocation fails).
- `calloc(n, sizeof(double))`: reserves space for `n` elements and **zero-initializes** every byte.
- `free(ptr)`: releases the heap block back to the allocator so it can be reused.

Two classic heap bugs cause long-running industrial software to fail:
1. **Memory leak:** allocating heap memory with `malloc` and losing the pointer without calling `free`, gradually exhausting system RAM.
2. **Dangling pointer:** dereferencing a pointer after `free(ptr)` has already released its memory, or returning the address of a local stack variable that no longer exists. Setting `ptr = NULL;` immediately after `free(ptr)` prevents accidental reuse *(Deitel Ch. 7)*.

> [!tip] Quick fact
> Always check `if (ptr == NULL)` after calling `malloc`/`calloc` before writing to the allocated buffer, and pair every heap allocation with exactly one `free(ptr)` *(K&R Ch. 7)*.

### 4.3 Text vs. binary file I/O

RAM is volatile (see [[Computer fundamentals]] Section 2.2), so sensor logs, simulation meshes, and test results are persisted to secondary storage through **file streams** (`FILE *fp = fopen("data.csv", "w");`, followed by `fprintf` / `fscanf` or `fread` / `fwrite`, and closed with `fclose(fp)`) *(K&R Ch. 7)*.

| Aspect | Text File (`.txt`, `.csv`) | Binary File (`.bin`, `.dat`, `.mat`) |
|---|---|---|
| Representation | Human-readable ASCII/UTF-8 characters | Raw IEEE 754 and two's complement bit patterns |
| Storage efficiency | Larger (each decimal digit + delimiter uses 1 byte) | Compact fixed size (e.g., 8 bytes per `double`) |
| Precision on round-trip | May lose least-significant bits during decimal formatting | Exact bit-for-bit preservation of floating-point values |
| Portability / inspection | Directly readable in spreadsheets and text editors | Requires knowing exact struct layout and endianness |

*(Deitel Ch. 11; K&R Ch. 7)*

> [!example] Worked Example 4. Pointer arithmetic, dynamic matrix sizing, and file storage (Board-style)
> (a) A C pointer `double *p` points to element `arr[0]` at address `0x2000` ($8{,}192_{10}$), where `sizeof(double) = 8` bytes. Find the memory address `p + 3` in hexadecimal and decimal.
> (b) A finite-element program dynamically allocates a dense $500 \times 500$ stiffness matrix of `double` values on the heap. Calculate the required memory in bytes, $\text{KiB}$, and $\text{MiB}$ ($1\ \text{KiB} = 2^{10}\ \text{bytes}$, $1\ \text{MiB} = 2^{20}\ \text{bytes}$).
> (c) A dynamometer logs $100{,}000$ samples, each recording 3 `double` channels (time, torque, speed). Compare the file size in SI megabytes ($\text{MB} = 10^6\ \text{bytes}$) when stored as raw binary versus ASCII CSV averaging $32\ \text{bytes/row}$.
>
> **Basis:** Scaled C pointer arithmetic *(K&R Ch. 5)*, IEEE 754 `double` width ($8\ \text{bytes}$), and IEC/SI prefixes from [[Computer fundamentals]] Section 2.4.
>
> **Step 1. Part (a): Pointer arithmetic for `p + 3`**
>
> $$\text{Address}(p + 3) = 8{,}192\ \text{B} + (3)(8\ \text{B}) = 8{,}192 + 24 = 8{,}216_{10}$$
>
> Since $24_{10} = \texttt{0x18}$, the hexadecimal address is $\texttt{0x2000} + \texttt{0x18} = \texttt{0x2018}$.
>
> **Step 2. Part (b): Heap memory for a $500 \times 500$ `double` matrix**
>
> $$\text{Total bytes} = 500 \times 500 \times 8\ \text{bytes} = 2{,}000{,}000\ \text{bytes}$$
>
> $$\text{Size in KiB} = \frac{2{,}000{,}000\ \text{bytes}}{1{,}024\ \text{bytes/KiB}} = 1{,}953.12\ \text{KiB}$$
>
> $$\text{Size in MiB} = \frac{2{,}000{,}000\ \text{bytes}}{1{,}048{,}576\ \text{bytes/MiB}} = 1.9073\ \text{MiB}$$
>
> **Step 3. Part (c): Binary vs. ASCII CSV file size for $100{,}000$ samples**
> - Binary storage (3 doubles $\times$ 8 bytes $= 24\ \text{bytes/sample}$):
>
> $$\text{Size}_{\text{bin}} = (100{,}000\ \text{samples})(24\ \text{bytes/sample}) = 2{,}400{,}000\ \text{bytes} = 2.40\ \text{MB}$$
>
> - ASCII CSV storage ($32\ \text{bytes/row}$):
>
> $$\text{Size}_{\text{CSV}} = (100{,}000\ \text{rows})(32\ \text{bytes/row}) = 3{,}200{,}000\ \text{bytes} = 3.20\ \text{MB}$$
>
> Ratio: $3.20 / 2.40 = 1.33\times$ larger for CSV.
>
> > [!success] Answer
> > (a) `p + 3` is `0x2018` ($8{,}216_{10}$). (b) $2{,}000{,}000\ \text{bytes} = 1{,}953.12\ \text{KiB} = 1.907\ \text{MiB}$. (c) Binary $= 2.40\ \text{MB}$; CSV $= 3.20\ \text{MB}$ ($1.33\times$ larger).

## 5. Object-oriented programming (OOP) fundamentals

In procedural C, data (`struct Pump`) and the functions operating on it (`calc_pump_power(struct Pump *p)`) live separately, so any part of the program can overwrite a pump's efficiency to a physically impossible value like `-0.5` or `1.4`. **Object-oriented programming (OOP)** (used in C++, Python, Java, and MATLAB classes) binds data and behavior together into self-protecting **objects** *(Deitel Ch. 16; Brookshear Ch. 6)*.

### 5.1 Classes, objects, and the four pillars of OOP

> [!info] Class and object
> A **class** is a user-defined blueprint specifying data attributes (fields) and operations (methods). An **object** is a concrete runtime instance of a class occupying its own memory for its attribute values. A **constructor** is a special method invoked automatically when an object is created to initialize its attributes into a valid state; a **destructor** releases acquired resources (such as heap buffers or open files) when the object is destroyed.
>
> *(Deitel Ch. 16; Brookshear Ch. 6)*

Four foundational principles organize OOP software *(Deitel Ch. 16, 19, 20)*:

1. **Encapsulation:** bundling data and methods inside a class while restricting direct external access to internal fields (`private` attributes accessed through validated `public` getter/setter methods). For example, `setEfficiency(double eta)` can reject any value outside $0 < \eta \le 1$.
2. **Abstraction:** exposing only the essential engineering interface (e.g., `calcPower()`) while hiding internal calculation details or lookup tables from the caller.
3. **Inheritance ("is-a" relationship):** defining a specialized **derived (child) class** that reuses and extends the attributes and methods of a general **base (parent) class** (for instance, `CentrifugalPump` and `AxialFan` both inherit `tag_id` and `efficiency` from `FluidMachine`).
4. **Polymorphism ("many forms"):** invoking the same method name through a base-class reference or pointer (`machine->calcPower()`) and having the runtime select the correct derived-class implementation automatically (**dynamic dispatch** via a virtual method table).

![[pdec-05-oop-inheritance-diagram.webp|480]]
*UML class hierarchy showing encapsulation (private `-` attributes, public `+` methods), inheritance from `FluidMachine`, and polymorphic `calcPower()` dispatch. Drawn from Deitel Ch. 19, 20.*

> [!tip] Quick fact
> Prefer **composition ("has-a")** over **inheritance ("is-a")** when assembling complex machines: a `PowerPlant` *has-a* `Boiler` and a `Turbine` (composition), whereas a `CentrifugalPump` *is-a* `FluidMachine` (inheritance) *(Deitel Ch. 19)*.

> [!example] Worked Example 5. Polymorphic power calculation for a plant equipment list (Board-style)
> Using the `FluidMachine` hierarchy in Figure 5, a plant simulation stores two objects in a base-class list `machines[]`:
> - `pump1` (`CentrifugalPump`): water density $\rho = 1{,}000\ \text{kg/m}^3$, volume flow $Q = 0.04\ \text{m}^3/\text{s}$, head $H = 25\ \text{m}$, efficiency $\eta = 0.78$, with $g = 9.81\ \text{m/s}^2$.
> - `fan1` (`AxialFan`): air flow $Q = 2.5\ \text{m}^3/\text{s}$, total pressure rise $\Delta P = 450\ \text{Pa}$, efficiency $\eta = 0.72$.
>
> A loop executes `total_power += machines[k]->calcPower();` across both items. Trace which derived method runs on each iteration and compute each machine's shaft power and the total shaft power in $\text{W}$ and $\text{kW}$.
>
> **Basis:** Dynamic dispatch on virtual method `calcPower()` *(Deitel Ch. 20)* and fluid-machinery shaft power relations $P_{\text{pump}} = \rho g Q H / \eta$ and $P_{\text{fan}} = Q \Delta P / \eta$.
>
> **Step 1. Iteration $k = 0$: `machines[0]` resolves to `CentrifugalPump::calcPower()`**
>
> $$P_{\text{pump}} = \frac{\rho g Q H}{\eta} = \frac{(1{,}000\ \text{kg/m}^3)(9.81\ \text{m/s}^2)(0.04\ \text{m}^3/\text{s})(25\ \text{m})}{0.78} = \frac{9{,}810\ \text{W}}{0.78} = 12{,}576.92\ \text{W} = 12.58\ \text{kW}$$
>
> **Step 2. Iteration $k = 1$: `machines[1]` resolves to `AxialFan::calcPower()`**
>
> $$P_{\text{fan}} = \frac{Q \Delta P}{\eta} = \frac{(2.5\ \text{m}^3/\text{s})(450\ \text{N/m}^2)}{0.72} = \frac{1{,}125\ \text{W}}{0.72} = 1{,}562.50\ \text{W} = 1.563\ \text{kW}$$
>
> **Step 3. Total accumulated shaft power**
>
> $$P_{\text{total}} = 12{,}576.92\ \text{W} + 1{,}562.50\ \text{W} = 14{,}139.42\ \text{W} = 14.14\ \text{kW}$$
>
> > [!success] Answer
> > `pump1` dispatches `CentrifugalPump::calcPower()` $= 12{,}576.92\ \text{W}$ ($12.58\ \text{kW}$); `fan1` dispatches `AxialFan::calcPower()` $= 1{,}562.50\ \text{W}$ ($1.563\ \text{kW}$); total $= 14{,}139.42\ \text{W}$ ($14.14\ \text{kW}$).

## 6. Fundamental data structures, sorting, and algorithm analysis

Choosing the right **data structure** determines whether an engineering tool responds in milliseconds or stalls for hours. Building on the Big-O complexity classes introduced in [[Computer fundamentals]] Section 7.3, this section compares how data structures organize memory and how sorting and searching algorithms scale *(CLRS Ch. 2, 10)*.

### 6.1 Linear and nonlinear abstract data types

An **Abstract Data Type (ADT)** defines the logical operations supported on a collection without tying the user to one memory implementation *(CLRS Ch. 10)*:

- **Stack (LIFO: Last-In, First-Out):** elements enter (`push`) and leave (`pop`) only at the **top** in $O(1)$ time. Uses include the CPU call stack (Section 2.2), expression parsing, and undo histories.
- **Queue (FIFO: First-In, First-Out):** elements enter at the **rear** (`enqueue`) and leave at the **front** (`dequeue`) in $O(1)$ time. Uses include OS process scheduling (see [[Computer fundamentals]] Section 3.1) and real-time sensor buffers.
- **Linked list:** a chain of dynamically allocated **nodes**, each storing a data payload and a pointer (`next`) to the following node. Inserting or deleting at the head takes $O(1)$ time without shifting elements, whereas reaching index $k$ requires $O(n)$ sequential traversal because nodes are not contiguous in RAM *(CLRS Ch. 10)*.
- **Binary Search Tree (BST):** a hierarchical node structure where every node in the left subtree has a smaller key and every node in the right subtree has a larger key. Lookup, insertion, and deletion run in $O(\log n)$ on a balanced tree and degrade to $O(n)$ if sorted input skews the tree into a chain *(CLRS Ch. 12)*.
- **Hash table:** maps keys directly to array buckets using a **hash function** $h(\text{key})$, achieving $O(1)$ average-case lookup and insertion (and $O(n)$ worst case under severe hash collisions) *(CLRS Ch. 11)*.

| Data Structure | Access by Index | Search (Average / Worst) | Insert at Front / End | Memory Contiguity |
|---|---|---|---|---|
| **Static Array** | $O(1)$ | $O(n)$ unsorted; $O(\log n)$ sorted | $O(n)$ (requires shifting) | Contiguous |
| **Singly Linked List** | $O(n)$ | $O(n)$ | $O(1)$ at head; $O(n)$ at tail (without tail ptr) | Non-contiguous (heap nodes) |
| **Stack / Queue** | N/A (ends only) | $O(n)$ | $O(1)$ (`push`/`pop`, `enqueue`/`dequeue`) | Array or linked list |
| **Balanced BST** | N/A (by key) | $O(\log n)$ / $O(\log n)$ | $O(\log n)$ | Non-contiguous (tree nodes) |
| **Hash Table** | N/A (by key) | $O(1)$ / $O(n)$ | $O(1)$ average | Bucket array + chains |

*(CLRS Ch. 10, 11, 12)*

![[pdec-06-data-structures-complexity.webp|480]]
*(a) Logical structure of a Stack (LIFO), Queue (FIFO), and Singly Linked List; (b) log-scale asymptotic growth of common Big-O complexity classes up to $n = 1{,}000$. Drawn from CLRS Ch. 3, 10.*

### 6.2 Searching and sorting algorithms

As established in [[Computer fundamentals]] Section 7.3, **linear search** checks an unsorted array in $O(n)$ worst-case time, whereas **binary search** halves a **sorted** array each step in $O(\log n)$ time and takes at most $\lfloor \log_2 n \rfloor + 1$ comparisons *(CLRS Ch. 2)*.

Sorting arranges $n$ records into ascending or descending order so binary search and fast lookups become possible *(CLRS Ch. 2, 7)*:

| Sorting Algorithm | Best Time | Average Time | Worst Time | Extra Space | Key Trait |
|---|---|---|---|---|---|
| **Bubble Sort** | $O(n)$ (with swap flag) | $O(n^2)$ | $O(n^2)$ | $O(1)$ | Repeatedly swaps adjacent out-of-order pairs; slow for large $n$ |
| **Selection Sort** | $O(n^2)$ | $O(n^2)$ | $O(n^2)$ | $O(1)$ | Always makes $n(n-1)/2$ comparisons; minimizes writes |
| **Insertion Sort** | $O(n)$ (nearly sorted) | $O(n^2)$ | $O(n^2)$ | $O(1)$ | Very fast on small or nearly sorted arrays; stable |
| **Merge Sort** | $O(n \log n)$ | $O(n \log n)$ | $O(n \log n)$ | $O(n)$ | Divide-and-conquer; guaranteed worst-case $O(n \log n)$; stable |
| **Quicksort** | $O(n \log n)$ | $O(n \log n)$ | $O(n^2)$ (bad pivot) | $O(\log n)$ stack | Fastest in-place sort in practice with randomized/median pivot |

*(CLRS Ch. 2, 7)*

> [!tip] Quick fact
> Any comparison-based sorting algorithm requires at least $\Omega(n \log n)$ comparisons in the worst case. **Merge sort** achieves $O(n \log n)$ in *all* cases at the cost of $O(n)$ auxiliary memory *(CLRS Ch. 2, 8)*.

> [!example] Worked Example 6. Stack trace, sorting cost ratio, and binary search bound (Board-style)
> (a) An initially empty stack undergoes the operations: `push(12)`, `push(7)`, `push(19)`, `pop()`, `push(25)`, `pop()`, `pop()`. List the popped values in order and the remaining contents of the stack.
> (b) Compare the worst-case comparison count of **insertion sort**, $C_{\text{ins}} = n(n - 1)/2$, against the $n \log_2 n$ scaling of **merge sort** for sorting $n = 1{,}000$ sensor records.
> (c) Find the maximum number of comparisons required by **binary search** on a sorted material-property table of $n = 4{,}096$ entries.
>
> **Basis:** LIFO stack semantics and worst-case asymptotic comparison formulas *(CLRS Ch. 2, 10)*.
>
> **Step 1. Part (a): Stack LIFO trace**
> - `push(12)` $\to$ `[12]` (top = 12)
> - `push(7)` $\to$ `[12, 7]` (top = 7)
> - `push(19)` $\to$ `[12, 7, 19]` (top = 19)
> - `pop()` removes `19` $\to$ `[12, 7]`
> - `push(25)` $\to$ `[12, 7, 25]` (top = 25)
> - `pop()` removes `25` $\to$ `[12, 7]`
> - `pop()` removes `7` $\to$ `[12]`
>
> **Step 2. Part (b): Insertion sort vs. merge sort scaling at $n = 1{,}000$**
>
> $$C_{\text{ins}} = \frac{n(n - 1)}{2} = \frac{1{,}000 \times 999}{2} = 499{,}500\ \text{comparisons}$$
>
> $$n \log_2 n = 1{,}000 \times \log_2(1{,}000) \approx 1{,}000 \times 9.9658 = 9{,}965.8\ \text{operations}$$
>
> $$\text{Ratio} = \frac{499{,}500}{9{,}965.8} \approx 50.1\times$$
>
> **Step 3. Part (c): Binary search worst-case comparisons for $n = 4{,}096 = 2^{12}$**
>
> $$C_{\max} = \lfloor \log_2(4{,}096) \rfloor + 1 = 12 + 1 = 13\ \text{comparisons}$$
>
> > [!success] Answer
> > (a) Popped in order: `19`, `25`, `7`; remaining stack: `[12]`. (b) Insertion sort worst case $= 499{,}500$ comparisons vs. $n \log_2 n \approx 9{,}966$ ($\approx 50.1\times$ ratio). (c) Binary search takes at most $13$ comparisons.

## 7. Engineering computing: numerical errors, root-finding, linear systems, and numerical integration

Closed-form algebraic solutions from [[Algebra and Equations]] break down on transcendental friction equations (such as the Colebrook-White pipe friction factor), nonlinear heat-transfer radiation balances, large finite-element matrices, and non-elementary integrals like $\int e^{-x^2}\,dx$. **Numerical methods** approximate these solutions to any required engineering tolerance using finite floating-point arithmetic *(Chapra Ch. 1, 3)*.

### 7.1 Numerical errors, machine epsilon, and catastrophic cancellation

Every numerical result differs from the exact mathematical value due to two distinct error sources *(Chapra Ch. 3, 4)*:

- **Round-off error:** originates from representing real numbers with finite binary precision in IEEE 754 floating point (see [[Computer fundamentals]] Section 5.3). The smallest spacing $\epsilon_{\text{mach}}$ such that $1 + \epsilon_{\text{mach}} > 1$ in floating point is **machine epsilon**: $\epsilon_{\text{mach}} = 2^{-23} \approx 1.19 \times 10^{-7}$ for 32-bit `float` and $\epsilon_{\text{mach}} = 2^{-52} \approx 2.22 \times 10^{-16}$ for 64-bit `double` *(Chapra Ch. 3)*.
- **Truncation error:** originates from replacing an exact infinite mathematical process (such as a Taylor series or continuous integral) with a finite discrete approximation (such as finite step size $h$).

Using the error definitions introduced in [[Algebra and Equations]], iterative algorithms track **true relative error** $\varepsilon_t$ (when the exact answer is known) and **approximate relative error** $\varepsilon_a$ (between consecutive iterations) *(Chapra Ch. 3)*:

$$\varepsilon_t = \left|\frac{\text{true} - \text{approx}}{\text{true}}\right| \times 100\%, \qquad \varepsilon_a = \left|\frac{x^{(k)} - x^{(k-1)}}{x^{(k)}}\right| \times 100\%$$

An iterative solver stops once $\varepsilon_a < \varepsilon_s$. To guarantee at least $m$ correct significant figures, Scarborough's stopping criterion sets *(Chapra Ch. 3)*:

$$\varepsilon_s = (0.5 \times 10^{2 - m})\%$$

> [!warning] Catastrophic cancellation
> Subtracting two nearly equal floating-point numbers cancels their matching leading bits and leaves mostly round-off noise. For example, evaluating $\sqrt{x^2 + 1} - x$ at $x = 10^8$ in 64-bit `double` yields `0.0` (100% error), whereas rationalizing it to $\dfrac{1}{\sqrt{x^2 + 1} + x}$ produces the accurate value $5.000 \times 10^{-9}$ *(Chapra Ch. 3)*.

### 7.2 Root-finding: bisection vs. Newton-Raphson

Finding a root $f(x^*) = 0$ numerically relies on either a **bracketing method** or an **open method** *(Chapra Ch. 5, 6)*:

- **Bisection method (bracketing):** requires an initial interval $[a, b]$ where $f(a)f(b) < 0$ (sign change guaranteed by the Intermediate Value Theorem). Each iteration evaluates the midpoint $m = (a + b)/2$ and keeps the subinterval where the sign change persists. Bisection **always converges** for continuous $f$ and cuts the maximum error in half each step (linear convergence). The exact number of iterations $n$ needed to guarantee $|x_n - x^*| \le E_{\text{tol}}$ is *(Chapra Ch. 5)*:

$$n \ge \left\lceil \log_2\!\left(\frac{b - a}{E_{\text{tol}}}\right) \right\rceil$$

- **Newton-Raphson method (open):** projects the tangent line at $x_k$ to the $x$-axis using the first derivative $f'(x_k)$:

$$x_{k+1} = x_k - \frac{f(x_k)}{f'(x_k)}$$

Near a simple root where $f'(x^*) \ne 0$, Newton-Raphson exhibits **quadratic convergence** (roughly doubling the number of correct digits every iteration), but it can diverge if $f'(x_k) \approx 0$ or if the initial guess $x_0$ lies far from the root *(Chapra Ch. 6)*.

### 7.3 Linear systems and Gaussian elimination

Large mechanical systems (truss equilibrium, finite-difference conduction grids, pipe networks) produce linear systems $\mathbf{A}\mathbf{x} = \mathbf{b}$ generalizing the $2 \times 2$ and $3 \times 3$ systems in [[Algebra and Equations]]. **Gaussian elimination** transforms $\mathbf{A}$ to upper-triangular form in $O(n^3/3)$ flops, followed by **back-substitution** in $O(n^2)$ flops *(Chapra Ch. 9)*.

In floating-point arithmetic, dividing by a tiny diagonal **pivot** $a_{kk} \approx 0$ magnifies round-off errors catastrophically. **Partial pivoting** swaps rows before each elimination step so the largest-magnitude entry in column $k$ sits on the diagonal *(Chapra Ch. 9)*. In MATLAB, the backslash operator `x = A \ b` automatically selects LU factorization with partial pivoting (or specialized sparse/Cholesky solvers) and should always be preferred over computing the explicit matrix inverse `inv(A) * b` *(Gilat Ch. 4)*.

### 7.4 Numerical integration: composite trapezoidal and Simpson's 1/3 rules

When an integrand $f(x)$ is known only at tabulated sensor points or has no elementary antiderivative, **Newton-Cotes quadrature** divides $[a, b]$ into $n$ equal subintervals of width $h = (b - a)/n$ with nodes $x_k = a + k h$ *(Chapra Ch. 21)*:

- **Composite Trapezoidal Rule** (piecewise linear segments, valid for any integer $n \ge 1$; global truncation error $O(h^2)$):

$$I_{\text{trap}} = \frac{h}{2}\left[f(x_0) + 2\sum_{k=1}^{n-1} f(x_k) + f(x_n)\right]$$

- **Composite Simpson's 1/3 Rule** (piecewise quadratic parabolas, **requires an even number of intervals $n$**; global truncation error $O(h^4)$):

$$I_{\text{Simp}} = \frac{h}{3}\left[f(x_0) + 4\sum_{\substack{k=1 \\ k\text{ odd}}}^{n-1} f(x_k) + 2\sum_{\substack{k=2 \\ k\text{ even}}}^{n-2} f(x_k) + f(x_n)\right]$$

> [!tip] Quick fact
> **Simpson's 1/3 rule** integrates any polynomial up to **degree 3 (cubic)** with zero truncation error, despite being derived from degree-2 parabolas, because the cubic error term cancels by symmetry across each pair of intervals. It **requires $n$ to be even** (an odd number of equally spaced data points) *(Chapra Ch. 21)*.

![[pdec-07-numerical-methods-plots.webp|480]]
*(a) Convergence of Bisection vs. Newton-Raphson on $f(x) = x^3 - 2x - 5 = 0$; (b) composite trapezoidal panels ($n = 4$) compared with Simpson's 1/3 accuracy on $\int_0^1 e^{-x^2}\,dx$. Plotted from exact numerical computation (Chapra Ch. 5, 6, 21).*

> [!example] Worked Example 7. Bisection bound, Newton-Raphson iterations, and numerical integration (Board-style)
> (a) Find the minimum number of **bisection** iterations needed to locate the root of $f(x) = x^3 - 2x - 5 = 0$ on $[2, 3]$ within an absolute error tolerance of $E_{\text{tol}} = 10^{-3}$.
> (b) Starting at $x_0 = 2.0$, perform two iterations of **Newton-Raphson** on $f(x) = x^3 - 2x - 5 = 0$ and compute the approximate relative error $\varepsilon_a$ after Iteration 2.
> (c) Approximate $I = \int_0^1 e^{-x^2}\,dx$ using $n = 4$ subintervals ($h = 0.25$) with both the **Composite Trapezoidal Rule** and **Composite Simpson's 1/3 Rule**, and compare each against the exact value $I_{\text{exact}} = 0.746824$.
>
> **Basis:** Bisection iteration bound, Newton-Raphson update, and Newton-Cotes quadrature rules *(Chapra Ch. 5, 6, 21)*.
>
> **Step 1. Part (a): Bisection iteration count on $[2, 3]$**
> First verify the sign change: $f(2) = 8 - 4 - 5 = -1 < 0$ and $f(3) = 27 - 6 - 5 = +16 > 0$.
>
> $$n \ge \left\lceil \log_2\!\left(\frac{3 - 2}{10^{-3}}\right) \right\rceil = \left\lceil \log_2(1{,}000) \right\rceil = \lceil 9.9658 \rceil = 10\ \text{iterations}$$
>
> **Step 2. Part (b): Newton-Raphson iterations from $x_0 = 2.0$**
> Derivative: $f'(x) = 3x^2 - 2$.
> - Iteration 1: $f(2.0) = -1.000000$, $f'(2.0) = 3(2.0)^2 - 2 = 10.000000$:
>
> $$x_1 = 2.0 - \frac{-1.0}{10.0} = 2.100000$$
>
> - Iteration 2: $f(2.1) = (2.1)^3 - 2(2.1) - 5 = 9.261 - 4.2 - 5 = 0.061000$, $f'(2.1) = 3(2.1)^2 - 2 = 11.230000$:
>
> $$x_2 = 2.100000 - \frac{0.061000}{11.230000} = 2.094568$$
>
> - Approximate relative error after Iteration 2:
>
> $$\varepsilon_a = \left|\frac{2.094568 - 2.100000}{2.094568}\right| \times 100\% = 0.2593\%$$
>
> **Step 3. Part (c): Evaluate $f(x) = e^{-x^2}$ at $n + 1 = 5$ nodes ($h = 0.25$)**
>
> | $k$ | $x_k$ | $f(x_k) = e^{-x_k^2}$ | Trapezoidal Weight | Simpson's 1/3 Weight |
> |---|---|---|---|---|
> | 0 | $0.00$ | $1.000000$ | 1 | 1 |
> | 1 | $0.25$ | $0.939413$ | 2 | 4 |
> | 2 | $0.50$ | $0.778801$ | 2 | 2 |
> | 3 | $0.75$ | $0.569783$ | 2 | 4 |
> | 4 | $1.00$ | $0.367879$ | 1 | 1 |
>
> **Step 4. Part (c): Compute $I_{\text{trap}}$, $I_{\text{Simp}}$, and true relative errors**
>
> $$I_{\text{trap}} = \frac{0.25}{2}\big[1.000000 + 2(0.939413 + 0.778801 + 0.569783) + 0.367879\big] = 0.125(5.943873) = 0.742984$$
>
> $$\varepsilon_{t,\text{trap}} = \left|\frac{0.746824 - 0.742984}{0.746824}\right| \times 100\% = 0.514\%$$
>
> $$I_{\text{Simp}} = \frac{0.25}{3}\big[1.000000 + 4(0.939413 + 0.569783) + 2(0.778801) + 0.367879\big] = \frac{0.25}{3}(8.962265) = 0.746855$$
>
> $$\varepsilon_{t,\text{Simp}} = \left|\frac{0.746824 - 0.746855}{0.746824}\right| \times 100\% = 0.0042\%$$
>
> > [!success] Answer
> > (a) Minimum bisection iterations $n = 10$. (b) $x_1 = 2.100000$, $x_2 = 2.094568$, $\varepsilon_a = 0.259\%$. (c) $I_{\text{trap}} = 0.742984$ ($0.514\%$ error); $I_{\text{Simp}} = 0.746855$ ($0.0042\%$ error).

## 8. Self-checks

> [!question]- 1. In C, what value does `double x = 9 / 4 + 0.5;` store in `x`, and how would you rewrite it to get `2.75`?
> > [!success]- Answer
> > `9 / 4` performs integer division and truncates to `2`, so `2 + 0.5` stores `2.5` in `x`. To obtain `2.75`, cast one integer operand to `double` or use a floating-point literal: `double x = 9.0 / 4 + 0.5;` or `((double)9 / 4) + 0.5;`.

> [!question]- 2. Why does a recursive function without a reachable base case crash with a stack overflow rather than running forever silently like an infinite `while (1)` loop?
> > [!success]- Answer
> > An infinite `while` loop reuses the same stack frame and consumes $O(1)$ memory, so it hangs without allocating new frames. Each recursive call pushes a new activation frame onto the finite call stack ($O(n)$ space), quickly exhausting the OS stack limit and crashing the process.

> [!question]- 3. A $10 \times 20$ matrix of 4-byte `int` values starts at base address `0x3000`. How many bytes apart are `A[1][2]` (row-major) and `A[1][2]` (column-major) from the base address?
> > [!success]- Answer
> > Row-major offset: $(1 \times 20 + 2) \times 4 = 22 \times 4 = 88\ \text{bytes}$. Column-major offset: $(2 \times 10 + 1) \times 4 = 21 \times 4 = 84\ \text{bytes}$.

> [!question]- 4. What is the difference between a memory leak and a dangling pointer in C?
> > [!success]- Answer
> > A **memory leak** occurs when heap memory allocated by `malloc`/`calloc` is never released with `free` and its pointer is lost, which wastes RAM. A **dangling pointer** still holds the address of memory that has already been freed (or a destroyed local stack variable). Dereferencing it produces undefined behavior.

> [!question]- 5. In MATLAB, given two $3 \times 3$ matrices `A` and `B`, how does `A * B` differ from `A .* B`?
> > [!success]- Answer
> > `A * B` computes the standard linear-algebraic matrix product (dot products of rows of `A` with columns of `B`), whereas `A .* B` multiplies corresponding entries element by element (`C(i,j) = A(i,j) * B(i,j)`).

> [!question]- 6. You need to insert new sensor timestamps at the front of a list thousands of times per second and never look up elements by random index. Should you use a contiguous array or a singly linked list?
> > [!success]- Answer
> > A **singly linked list**: inserting at the head takes $O(1)$ time by updating one pointer, whereas inserting at index `0` of a contiguous array requires shifting all $n$ existing elements in $O(n)$ time.

> [!question]- 7. Can you apply Composite Simpson's 1/3 Rule directly to a table of $n = 5$ equal subintervals (6 data points)? Explain why or why not.
> > [!success]- Answer
> > No. Composite Simpson's 1/3 Rule fits quadratic parabolas across pairs of subintervals and strictly requires an **even** number of intervals $n$ (an odd number of points). For $n = 5$, you would combine Simpson's 1/3 on 2 intervals with Simpson's 3/8 on 3 intervals (or use the Trapezoidal Rule on the leftover interval).

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: C expressions, integer division, and loop tracing
- **Spot it:** C snippet with mixed `int`/`double`, `%`, `&&`/`||`, `switch`, or nested `for`/`while` loops.
- **3-Minute Steps:**
  1. Check operator precedence (`*`, `/`, `%` before `+`, `-`; `&&` before `||`; `=` last).
  2. Flag every `int / int` division and truncate toward zero *before* widening to `double`.
  3. Build a compact trace table with one column per loop variable and accumulator; verify the exit condition (`<` vs. `<=`).
- **Traps & conventions:** missing `break;` in `switch` causes fall-through; `=` inside `if` assigns instead of comparing; short-circuit `&&`/`||` skips the right-hand operand.
- **Sanity check:** for `for (i = 1; i <= n; i++)` with inner `for (j = i; j <= n; j++)`, total inner iterations always equal $n(n + 1)/2$.

### Pattern 2: 2D array memory address and pointer arithmetic
- **Spot it:** $M \times N$ array, base address $B$, element size $s$, row-major vs. column-major, or pointer expression `p + k`.
- **3-Minute Steps:**
  1. Convert 1-based indices $(r, c)$ to 0-based $(i, j) = (r - 1, c - 1)$ if the problem uses MATLAB/Fortran notation.
  2. Apply row-major $B + (i N + j)s$ (C/NumPy) or column-major $B + (j M + i)s$ (MATLAB/Fortran).
  3. For pointer `T *p`, compute `p + k` as `addr(p) + k * sizeof(T)`.
- **Traps & conventions:** multiplying `i` by $M$ (rows) instead of $N$ (columns) in row-major; forgetting to scale pointer addition by `sizeof(T)`; forgetting the `+1` null terminator byte for C strings.
- **Sanity check:** any valid element address must satisfy $B \le \text{Addr} < B + M N s$.

### Pattern 3: Data structures and Big-O comparison bounds
- **Spot it:** stack/queue push-pop sequence, binary search max comparisons, or sorting operation count for input size $n$.
- **3-Minute Steps:**
  1. Stack = LIFO (pop from right/top); Queue = FIFO (dequeue from left/front).
  2. Binary search max comparisons $= \lfloor \log_2 n \rfloor + 1$; linear search worst case $= n$.
  3. Quadratic sort worst case $\approx n(n - 1)/2$; merge sort $\approx n \log_2 n$.
- **Traps & conventions:** applying binary search to an unsorted array (invalid); confusing LIFO (stack) with FIFO (queue).
- **Sanity check:** for $n = 1{,}024 = 2^{10}$, binary search takes $11$ steps, $n \log_2 n \approx 10^4$, and $n^2 \approx 10^6$.

### Pattern 4: Root-finding (bisection and Newton-Raphson)
- **Spot it:** solve $f(x) = 0$ on $[a, b]$ within tolerance $E_{\text{tol}}$, or compute $x_1, x_2$ from $x_0$.
- **3-Minute Steps:**
  1. For bisection iteration count, check $f(a)f(b) < 0$, then compute $n = \lceil \log_2((b - a)/E_{\text{tol}}) \rceil$.
  2. For Newton-Raphson, differentiate $f'(x)$ analytically, then apply $x_{k+1} = x_k - f(x_k)/f'(x_k)$.
  3. Compute approximate relative error $\varepsilon_a = |(x_{k+1} - x_k)/x_{k+1}| \times 100\%$.
- **Traps & conventions:** using $\ln$ instead of $\log_2$ in the bisection bound (remember $\log_2 u = \ln u / \ln 2$); dividing by $x_k$ instead of $x_{k+1}$ in $\varepsilon_a$.
- **Sanity check:** bisection error halves every step ($2^{10} = 1{,}024$, so every 10 steps adds $\approx 3$ decimal digits); Newton-Raphson roughly doubles correct digits per step near a simple root.

### Pattern 5: Numerical integration (Trapezoidal and Simpson's 1/3)
- **Spot it:** evaluate $\int_a^b f(x)\,dx$ from tabulated points or $n$ equal subintervals.
- **3-Minute Steps:**
  1. Compute step width $h = (b - a)/n$ and tabulate $f(x_0), f(x_1), \dots, f(x_n)$.
  2. Trapezoidal weights: `1, 2, 2, ..., 2, 1`, multiplied by $h/2$.
  3. Simpson's 1/3 weights (only when $n$ is **even**): `1, 4, 2, 4, ..., 4, 1`, multiplied by $h/3$.
- **Traps & conventions:** confusing number of points ($n + 1$) with number of intervals ($n$); applying Simpson's 1/3 when $n$ is odd; forgetting to multiply by $h/2$ or $h/3$.
- **Sanity check:** the result must sit near $(b - a) \times f_{\text{avg}}$, and the sum of weights times $h/2$ (or $h/3$) always equals the interval length $(b - a)$.

## Appendix A. Formula sheet

### Memory addressing, arrays, and pointers

| Quantity | Formula | Symbols and Units |
|---|---|---|
| 1D array element address | $\text{Addr}(A[k]) = B + k\,s$ | $B$ = base address; $k$ = 0-based index; $s$ = element size (bytes) |
| 2D row-major address (C, NumPy) | $\text{Addr}(i, j) = B + (i\,N + j)\,s$ | $M \times N$ matrix; 0-based $(i, j)$ |
| 2D column-major address (MATLAB, Fortran) | $\text{Addr}(i, j) = B + (j\,M + i)\,s$ | $M \times N$ matrix; $i = r - 1$, $j = c - 1$ for 1-based $(r, c)$ |
| Scaled pointer arithmetic | $\text{Addr}(p + k) = \text{Addr}(p) + k \cdot \texttt{sizeof}(T)$ | `T *p`; byte offset scales by target type size |
| C null-terminated string size | $\text{Bytes} = L + 1$ | $L$ = printable characters; $+1$ for `'\0'` |

### Algorithms, complexity, and numerical errors

| Quantity | Formula | Symbols and Units |
|---|---|---|
| Binary search max comparisons | $C_{\max} = \lfloor \log_2 n \rfloor + 1$ | Sorted array of $n$ elements; $O(\log n)$ |
| Insertion / Selection sort worst case | $C_{\max} = \dfrac{n(n - 1)}{2}$ | Unsorted array of $n$ elements; $O(n^2)$ |
| True and approximate relative error | $\varepsilon_t = \left|\dfrac{x_{\text{true}} - x_{\text{approx}}}{x_{\text{true}}}\right| \times 100\%$, $\quad \varepsilon_a = \left|\dfrac{x^{(k)} - x^{(k-1)}}{x^{(k)}}\right| \times 100\%$ | Percent error ($\%$) |
| Scarborough stopping criterion | $\varepsilon_s = (0.5 \times 10^{2 - m})\%$ | Guarantees at least $m$ significant figures |
| IEEE 754 machine epsilon | $\epsilon_{\text{single}} = 2^{-23} \approx 1.19 \times 10^{-7}$, $\quad \epsilon_{\text{double}} = 2^{-52} \approx 2.22 \times 10^{-16}$ | Dimensionless relative spacing at $1.0$ |

### Numerical root-finding and quadrature

| Quantity | Formula | Symbols and Units |
|---|---|---|
| Bisection iteration bound | $n \ge \left\lceil \log_2\!\left(\dfrac{b - a}{E_{\text{tol}}}\right) \right\rceil$ | Initial bracket $[a, b]$ with $f(a)f(b) < 0$ |
| Newton-Raphson update | $x_{k+1} = x_k - \dfrac{f(x_k)}{f'(x_k)}$ | Requires $f'(x_k) \ne 0$; quadratic convergence |
| Composite Trapezoidal Rule | $I_{\text{trap}} = \dfrac{h}{2}\left[f(x_0) + 2\displaystyle\sum_{k=1}^{n-1} f(x_k) + f(x_n)\right]$ | $h = (b - a)/n$; error $O(h^2)$; any $n \ge 1$ |
| Composite Simpson's 1/3 Rule | $I_{\text{Simp}} = \dfrac{h}{3}\left[f(x_0) + 4\displaystyle\sum_{k\text{ odd}} f(x_k) + 2\displaystyle\sum_{k\text{ even}} f(x_k) + f(x_n)\right]$ | $h = (b - a)/n$; error $O(h^4)$; **$n$ must be even** |

## Appendix B. Board traps

1. **Integer division truncation in C:** `5 / 2` evaluates to `2`, even when assigned to a `double`. Cast at least one operand (`5.0 / 2` or `(double)a / b`) before dividing.
2. **Assignment `=` vs. equality `==`:** Writing `if (a = 0)` assigns `0` (false) instead of comparing `a` with `0`.
3. **Missing `break` in `switch`:** Execution falls straight through into subsequent `case` blocks unless terminated by `break` or `return`.
4. **0-based vs. 1-based array indexing:** C/C++/Python index from `0` to `n - 1`; MATLAB/Fortran index from `1` to `n`. Convert 1-based indices to 0-based before applying byte-offset formulas.
5. **Swapping $M$ and $N$ in 2D address formulas:** Row-major multiplies row index $i$ by the number of **columns** $N$; column-major multiplies column index $j$ by the number of **rows** $M$.
6. **Forgetting the null terminator in C strings:** A string of length $L$ requires $L + 1$ bytes to hold the trailing `'\0'`.
7. **Unscaled pointer arithmetic:** Adding `3` to a `double *p` advances the address by $3 \times 8 = 24\ \text{bytes}$, not $3\ \text{bytes}$.
8. **Stack overflow vs. heap memory leak:** Unbounded recursion exhausts the finite **stack** and crashes immediately; missing `free()` leaks **heap** memory over time.
9. **MATLAB `*` vs. `.*`:** `A * B` is matrix multiplication, whereas `A .* B` is element-wise multiplication.
10. **Using $\ln$ instead of $\log_2$ in bisection:** The interval halves every step, so $n \ge \lceil \log_2((b - a)/E_{\text{tol}}) \rceil$, not $\ln$.
11. **Applying Simpson's 1/3 Rule to an odd $n$:** Simpson's 1/3 requires an **even** number of equal subintervals $n$ (odd number of tabulated points).
12. **Catastrophic cancellation and explicit `inv(A)`:** Subtracting nearly equal floating-point numbers destroys significant digits, and solving $\mathbf{A}\mathbf{x} = \mathbf{b}$ via `inv(A) * b` is slower and less accurate than Gaussian elimination with partial pivoting (`A \ b`).

## Appendix C. Source index

### Reference mapping

| Reference | Chapters / Scope | Pack Sections |
|---|---|---|
| Kernighan & Ritchie, *The C Programming Language* (2nd ed.) | Ch. 1 (Tutorial), Ch. 2 (Types, Operators, Expressions), Ch. 3 (Control Flow), Ch. 4 (Functions), Ch. 5 (Pointers & Arrays), Ch. 6 (Structures), Ch. 7 (Input & Output) | Sections 1, 2, 3, 4 |
| Deitel & Deitel, *C How to Program* (8th ed.) | Ch. 1 to 11 (C fundamentals, functions, pointers, files), Ch. 16, 19, 20 (C++ OOP, inheritance, polymorphism) | Sections 1, 2, 4, 5 |
| Cormen, Leiserson, Rivest, & Stein, *Introduction to Algorithms* (4th ed.) | Ch. 2 (Insertion & Merge Sort), Ch. 3 (Asymptotic Notation), Ch. 7 (Quicksort), Ch. 10 (Stacks, Queues, Linked Lists), Ch. 11 (Hash Tables), Ch. 12 (BSTs) | Section 6 |
| Chapra & Canale, *Numerical Methods for Engineers* (8th ed.) | Ch. 3 (Round-off & Truncation Errors), Ch. 5 (Bisection), Ch. 6 (Newton-Raphson), Ch. 9 (Gauss Elimination), Ch. 21 (Newton-Cotes Integration) | Section 7 |
| Gilat, *MATLAB: An Introduction with Applications* (6th ed.) | Ch. 2 (Arrays), Ch. 3 (Element-by-Element Operations), Ch. 4 (Linear Systems), Ch. 6 (Control Flow) | Sections 1, 3, 7 |
| CHED CMO No. 97, Series of 2017 | BSME curriculum scope for Computer Fundamentals and Programming | Overview, Sections 1 to 7 |

### Figure manifest (`Images/`)

| Figure | File | Section | Basis |
|---|---|---|---|
| Figure 1 | `pdec-01-compilation-control-flow.webp` | Section 1 | Four-stage C/C++ build pipeline and pre-test vs. post-test loop comparison (K&R Ch. 1, 3; Deitel Ch. 1, 4) |
| Figure 2 | `pdec-02-call-stack-recursion.webp` | Section 2 | Call-stack activation frames and unwinding for recursive `fact(4)` (Deitel Ch. 5; K&R Ch. 4) |
| Figure 3 | `pdec-03-array-memory-layout.webp` | Section 3 | Linear RAM layout of a $2 \times 3$ `double` matrix in row-major vs. column-major order (K&R Ch. 5; Gilat Ch. 2) |
| Figure 4 | `pdec-04-memory-map-pointers.webp` | Section 4 | Process virtual memory layout and scaled pointer arithmetic on `double arr[4]` (K&R Ch. 5; Deitel Ch. 7) |
| Figure 5 | `pdec-05-oop-inheritance-diagram.webp` | Section 5 | UML class hierarchy for `FluidMachine`, `CentrifugalPump`, and `AxialFan` illustrating encapsulation, inheritance, and polymorphism (Deitel Ch. 19, 20) |
| Figure 6 | `pdec-06-data-structures-complexity.webp` | Section 6 | Stack (LIFO), Queue (FIFO), Singly Linked List diagrams, and log-scale Big-O growth curves (CLRS Ch. 3, 10) |
| Figure 7 | `pdec-07-numerical-methods-plots.webp` | Section 7 | Bisection vs. Newton-Raphson convergence on $x^3 - 2x - 5 = 0$ and trapezoidal vs. Simpson's 1/3 integration of $\int_0^1 e^{-x^2}\,dx$ (Chapra Ch. 5, 6, 21) |
