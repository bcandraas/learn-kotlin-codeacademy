# Learn Kotlin with Codecademy

My practice repository for the Codecademy **Learn Kotlin** course. Each topic has its own package with small projects that apply the concepts in a runnable program.

Built with **Kotlin** and **IntelliJ IDEA** (Gradle project).

## Course Syllabus

Codecademy: **Learn Kotlin**

- [x] Introduction to Kotlin
- [x] Data Types & Variables
- [x] Conditional Expressions
- [x] Collections
- [ ] Loops (1 h 17 min)
- [ ] Functions (1 h 10 min)
- [ ] Classes (47 min)

## Project Structure

```
src/main/kotlin/
├── introtokotlin/     # Intro to Kotlin
├── datatypes/         # Data types & variables
├── conditionals/      # Conditional expressions
└── collections/       # Collections
```

## Topics and Projects

| # | Topic | Project | What it practices |
|---|-------|---------|-------------------|
| 1 | Intro to Kotlin | ASCII Art | `main()`, `println()`, multiline comments, escape sequences, raw strings |
| 2 | Data Types & Variables | Magic Age Trick | `val` vs `var`, `Int`, `String`, arithmetic and assignment operators |
| 3 | Conditional Expressions | Quiz Grader | `readln()`, `if` / `else if` / `else`, `when`, ranges (`in 0..59`) |
| 4 | Collections | Chimp Caretaker | `List`, `Set`, `MutableMap`, `random()`, `for` loops, string templates |

### 1. ASCII Art
Draws an image in the terminal using one `println()` per line, plus a single-print version using `\n`.

### 2. Magic Age Trick
Applies a sequence of arithmetic steps (x5, +3, x2, + second digit, -6) to the digits of an age. The result always equals the original age.

### 3. Quiz Grader
Asks four questions, reads the answers from the console, awards full or partial points, and prints a letter grade from F to A+.

### 4. Chimp Caretaker
Tracks a caregiver's shift: feeding chimps (map of fed status), playing a random game (set), and running a health check on Foxie (map). Counters track time spent and responsibilities completed, and the program reports whether the shift finished on time, in overtime, or incomplete.

Challenges included:
- Vet alert when a chimp's temperature is above 32.7 °C
- `totalResponsibilities` computed once instead of repeating `responsibilities.size`
- An extra responsibility added to the list
