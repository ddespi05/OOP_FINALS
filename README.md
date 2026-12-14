# Spaghetti S-OOP: ITMC212 Final Project

A refactoring of a single-file, console-based university enrollment and billing system into a multi-file, object-oriented Java project.

**Team Members:**
- Andre Emmanuel R. Del Ayre
- Dwine Matthew P. Despi
- Olyn B. Francisco
- Salvador N. Baylon II

## Why This Design

The original code repeated the same fields and methods across classes, forced one large interface on every role, left fields public, and used unsafe type casts that caused crashes.

The refactored system addresses these issues through the following object-oriented programming principles:

- **Inheritance:** The abstract class `UniversityEntity` holds the common attributes and behaviors shared by all roles.
- **Encapsulation:** Fields are declared `private` or `protected` to control access and protect data.
- **Interfaces:** `Discountable`, `GrantEligible`, and `StipendEarner` separate discounts, grants, and stipends, ensuring that each role implements only the capabilities relevant to it.
- **Course Records:** `CourseItem` represents individual course records, including course codes and corresponding units.

Discounts and grants are entered as flat PHP amounts. Balances and stipends are also prevented from going below zero.

## Project Structure

```text
legacy/            Original single-file system, kept for reference
src/
├── contracts/     Capability interfaces
├── model/         Base class, CourseItem, and the five roles
└── controller/    Main.java (entry point and console menu)
```

## How to Run

### Prerequisites

- Java Development Kit (JDK) 17 or newer
- A terminal or command prompt
- Visual Studio Code (optional)

### Compilation

From the root folder of the repository, execute:

```bash
javac -d out src/contracts/*.java src/model/*.java src/controller/*.java
```

### Execution

After successful compilation, run:

```bash
java -cp out controller.Main
```

## How to Use

- Follow the instructions displayed in the console menu.
- Records are selected using their corresponding index, starting from `0`.
- Enter `0` at the main menu to exit the program.

## Project Status

The interfaces, model classes, and console controller have been implemented. The program successfully compiles and runs.

### Known Limitations

- Zero or negative units, or a blank course code, cause the program to close.
- Reassessing a record does not deduct earlier payments.
- A record that has not been assessed can still be cleared.
- `NaN` is accepted as a payment amount.
- There is no menu option for dropping a course.
- Duplicate IDs are accepted.
- Records are not saved after the program closes.
