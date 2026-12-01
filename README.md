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
