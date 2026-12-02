# Spaghetti S-OOP: ITMC212 Final Project

Team Members: Andre Emmanuel R. Del Ayre, Dwine Matthew P. Despi, Olyn B. Francisco, and Salvador N. Baylon II

## Why This Design
In the old code, variables and methods were repeated like copypaste code. There was also one giant interface forced on everyone even when they did not need all its methods, public fields with no protection, and unsafe type casts that caused crashes.

To fix this, I used an abstract class (`UniversityEntity`) to group shared traits (inheritance) and keep fields safe with `private`/`protected` access (encapsulation). In the `model` folder, I organized `CourseItem` along with the five role classes (`RegularUndergrad`, `GraduateStudent`, `InternationalExchangeStudent`, `TeachingAssistant`, and `ExternalAuditor`) so each role follows its own rules. I also created small interfaces (`Discountable`, `GrantEligible`, and `StipendEarner`) so discounts, grants, and stipends stay separate and clean. Making polymorphism in the main menu safe and easy to manage.

## Overleaf Progress
I set up the Overleaf paper with the title page (project title, course info, and all four team members) and initial chapter structure ready for refinement.

## Next Steps
1. Pull the latest changes in VS Code to get the legacy backup (`legacy`), contract interfaces (`src/contracts`), and model classes (`src/model`: `CourseItem`, `UniversityEntity`, `RegularUndergrad`, `GraduateStudent`, `InternationalExchangeStudent`, `TeachingAssistant`, `ExternalAuditor`).
2. Open the shared Overleaf project to review the paper layout.
3. All five role classes in `model` are done (`RegularUndergrad`, `GraduateStudent`, `InternationalExchangeStudent`, `TeachingAssistant`, and `ExternalAuditor`), and I have now implemented `src/controller/Main.java`.

## How to Run
When I first ran the project, `javac` hit `\ufeff` (UTF-8 BOM) and stray leading character errors on the `.java` files before `package` declarations. Cleaning those files to UTF-8 without BOM fixed the compile errors so `Main` could run.

To compile and run the project from `C:\Users\dmdes\OOP_FINALS` in PowerShell:

```powershell
javac -d out src/contracts/*.java src/model/*.java src/controller/*.java
java -cp out controller.Main
