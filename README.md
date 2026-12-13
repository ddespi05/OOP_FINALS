# Spaghetti S-OOP: ITMC212 Final Project

Team Members: Andre Emmanuel R. Del Ayre, Dwine Matthew P. Despi, Olyn B. Francisco, and Salvador N. Baylon II

## Why This Design
In the old code, variables and methods were repeated like copypaste code. There was also one giant interface forced on everyone even when they did not need all its methods, public fields with no protection, and unsafe type casts that caused crashes.

To fix this, I used an abstract class (`UniversityEntity`) to group shared traits (inheritance) and keep fields safe with `private`/`protected` access (encapsulation). In the `model` folder, I organized `CourseItem` along with the five role classes (`RegularUndergrad`, `GraduateStudent`, `InternationalExchangeStudent`, `TeachingAssistant`, and `ExternalAuditor`) so each role follows its own rules. I also created small interfaces (`Discountable`, `GrantEligible`, and `StipendEarner`) so discounts, grants, and stipends stay separate and clean, making polymorphism in the main menu safe and easy to manage. Both discounts and grants now use flat PHP amounts, and balances and stipends stop at `0.0` instead of going negative.

## Overleaf Progress
I set up the Overleaf paper with the title page (project title, course info, and all four team members) and initial chapter structure ready for refinement.

## Project Status
1. The legacy backup (`legacy/UniversityLegacySystem.java`), contract interfaces (`src/contracts`), and all five role classes plus `CourseItem` and `UniversityEntity` (`src/model`) are implemented and pushed.
2. `src/controller/Main.java` is implemented with safe input and type checks, flat PHP discount/grant handling, and zero-floor balance protection.
3. The shared Overleaf project is ready for final paper and presentation/defense preparation.

## How to Run
When I first ran the project, `javac` hit `\ufeff` (UTF-8 BOM) and stray leading character errors on the `.java` files before `package` declarations. Cleaning those files to UTF-8 without BOM fixed the compile errors so `Main` could run.

To compile and run the project from `C:\Users\dmdes\OOP_FINALS` in PowerShell:

```powershell
javac -d out src/contracts/*.java src/model/*.java src/controller/*.java
java -cp out controller.Main
