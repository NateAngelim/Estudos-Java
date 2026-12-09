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
