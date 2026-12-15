# Estudos-Java
# Java — Day 1: Project Structure, Variables, Data Types & User Input

First study session focused on Java fundamentals using **IntelliJ IDEA**, continuing the multi-language exploration track (Python, Java, and C#).

## Topics Covered

- **Project Structure & Packages:** Understanding the `main` method (`public static void main(String[] args)`) as the entry point and organizing lessons into packages (`Aula1`, `Main`).
- **Primitive Data Types & Strings:** Declaring variables with explicit types (`int`, `double`, `char`, `boolean`) and working with `String` using `camelCase` naming conventions (e.g., `isStudent`).
- **User Input with `Scanner`:** Importing `java.util.Scanner`, reading inputs with methods such as `nextLine()`, `nextInt()`, `nextDouble()`, and `nextBoolean()`, and closing the scanner resource properly.

## Practice & Exercises

- Built an interactive console program to collect user details (name, age, and GPA) and print formatted output using `System.out.print()` and `System.out.println()`.
- Implemented a rectangle area calculator (`width * height`) using `double` variables and `scanner.nextDouble()`.
- Resolved compiler errors caused by writing executable statements outside a `main` method and practiced refactoring files safely between packages.

## Key Takeaways

- Unlike Python, Java requires explicit data types, curly-brace block scoping, and a `main` entry point to execute statements.
- `Scanner.nextDouble()` depends on the system `Locale` for decimal separators (comma `,` vs. dot `.`), which can trigger an `InputMismatchException` if mismatched.

## Next Steps

- Move into arithmetic operations in Java, practice handling the `Scanner` newline buffer (`nextLine()` after numeric/boolean inputs), and solve introductory math exercises.


# Java — Day 2: Arithmetic Operators, Precedence, Shopping Cart & Conditionals

## Topics Covered
- **User Input Practice (`Mad Libs Game`):** Practicing `Scanner` (`next()`, `nextLine()`, `nextInt()`, `nextDouble()`) and handling leftover newline characters (`\n`) when mixing numeric and line inputs.
- **Arithmetic Operators:** Using `+`, `-`, `*`, `/`, and `%`, with special attention to integer division (`int / int`) vs. decimal division (`double` / `float` casting).
- **Augmented Assignment Operators:** Using `+=`, `-=`, `*=`, `/=`, and `%=` to update variables concisely and handle implicit type conversions.
- **Increment and Decrement Operators:** Understanding post-fix (`x++`, `x--`) vs. pre-fix (`++x`, `--x`) behavior in standalone statements and compound expressions.
- **Order of Operations (PEMDAS in Java):** Evaluating parentheses first, left-to-right precedence for `*`, `/`, `%` over `+`, `-`, using `Math.pow()` instead of `^` for exponentiation, and avoiding accidental `String` concatenation traps with `+`.
- **Practical Practice (`Shopping Cart Program`):** Combining `Scanner`, primitive types, arithmetic, augmented assignment, and operator precedence to compute item subtotals and cart totals.
- **Conditional Statements (`if` / `else if` / `else`):** Writing boolean conditions, comparing `String` values with `.equals()` / `.equalsIgnoreCase()` instead of `==`, ordering conditions from most specific to broadest, and transitioning from Python's `elif` to Java's `else if`.

## Key Takeaways & Reminders
- Integer division (`int / int`) truncates decimals; cast at least one operand to `double` when decimal precision is needed.
- `String` values should be compared with `.equals()` or `.equalsIgnoreCase()`, not `==`.
- In Java, `else if` is an `else` followed by a new `if`, requiring `(...)` around the condition and `{}` around the code block.

# Java — Day 3: `java.util.Random`, `Math` & `printf`

Hands-on practice transitioning from Python to Java, focusing on pseudo-random generation, built-in math utilities, formatted console output, and clean repository organization.

## Topics Covered

### 1. `java.util.Random` & Conditional Logic
- Imported `java.util.Random` and instantiated `Random random = new Random();`.
- Worked with `nextInt(bound)` where `bound` is an **exclusive** upper limit (e.g., `random.nextInt(7)` generates `0`–`6`, so `random.nextInt(7) + 1` shifts the range to `1`–`7`).
- General closed-interval formula for integers in `[min, max]`:
  ```java
  int value = random.nextInt(max - min + 1) + min;
  ```
- Used `random.nextBoolean()` for two-state simulations (`HEADS` / `TAILS`) paired with `if / else`.
- Followed Java naming conventions (`camelCase` for variables like `isHeads`, `PascalCase` for public classes matching the `.java` filename).

### 2. `Math` Class (`java.lang.Math`) & Numeric Precision
- Used `Math` constants (`Math.PI`, `Math.E`) and static methods (`Math.pow`, `Math.sqrt`, `Math.abs`, `Math.round`, `Math.ceil`, `Math.floor`) without explicit `import` (since `java.lang` is auto-imported) or `new`.
- Avoided integer division truncation by using floating-point literals such as `4.0 / 3.0` instead of `4 / 3`.
- Consolidated related circle formulas (circumference, area, and volume) into a single program rather than duplicating nearly identical files.

### 3. Formatted Output with `System.out.printf`
- Learned the format specifier structure:
  ```text
  %[flags][width][.precision][specifier-character]
  ```
- Practiced `%s` (`String`), `%d` (integers), `%.2f` (two decimal places), and `%n` (platform-independent newline).
- Passed arguments after the format string separated by commas (avoiding `MissingFormatArgumentException` and literal format strings inside `println`).
- Kept `char` literals in single quotes (`'...'`) and `String` literals in double quotes (`"..."`).

## Programs & Files

- **Hypotenuse Calculator** — Reads sides `a` and `b` via `Scanner` and computes $\sqrt{a^2 + b^2}$ using `Math.sqrt` and `Math.pow`.
- **`CircleMetrics.java`** — Reads `radius` once and calculates circumference ($2\pi r$), area ($\pi r^2$), and volume ($\frac{4}{3}\pi r^3$).
- **`CompoundInterestCalculator.java`** — Reads `principal`, annual interest `rate` (converted from `%` via `/ 100`), `timesCompounded`, and `years`, computing $A = P\left(1 + \frac{r}{n}\right)^{nt}$ and formatting output with `printf`.
- **Coin Flip (`CoinFlip.java`)** — Simulates `HEADS` or `TAILS` using `random.nextBoolean()` and `if / else`.

```
