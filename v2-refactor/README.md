# University Enrollment & Billing System (Refactored v2)

Pure-JDK, console-based Java application refactored from the single-file `UniversityLegacySystem.java`
(ITMC212 Final Project). No external libraries. Requires JDK 17+ (uses `record` and pattern-matching `instanceof`).

## Build & run

```bash
# from the project root
mkdir -p out
javac -d out $(find src -name '*.java')
java -cp out com.university.enrollment.Main

# optional: rule checks (no JUnit needed)
javac -d out $(find src test -name '*.java')
java -cp out com.university.enrollment.SmokeTest
```
(Windows PowerShell: `javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName`)

## Repository layout

```
src/com/university/enrollment/
├── Main.java                      Entry point: wires registry, seeds data, starts console
├── capability/                    Segregated "CAN-DO" interfaces (replaces the fat interface)
│   ├── Registrable  Enrollable  Billable  Clearable  Recordable
│   ├── DiscountEligible (percentage)  GrantEligible (flat PHP)  StipendEarner (payroll)
│   ├── ThesisSupervised  VisaHolder
│   └── ClearanceResult            (record)
├── model/                         Domain "IS-A" hierarchy – NO console I/O in here
│   ├── Person  →  CourseParticipant (abstract base)
│   ├── RegularUndergrad  GraduateStudent  InternationalExchangeStudent
│   ├── TeachingAssistant  ExternalAuditor
│   └── Enrollment (record)  BillingLedger  FeeSchedule  Money  Validation
├── exception/RuleViolationException
├── service/                       UniversityRegistry (repository), PersonType (factory enum)
└── ui/                            ConsoleIO, UniversityConsole (menu / controller)
test/…/SmokeTest.java              26 dependency-free rule checks
```

## Class diagram

```mermaid
classDiagram
    class Person { <<abstract>> -id -fullName +getRoleTag()* +getListingDetail()* }
    class CourseParticipant {
        <<abstract>>
        -List~Enrollment~ enrollments
        -BillingLedger ledger
        #getMaxUnitLoad()
        #checkEnrollmentAllowed()
        #creditedUnits(int)
        #computeNetCharges()*
        #evaluateClearance()
    }
    Person <|-- CourseParticipant
    CourseParticipant <|-- RegularUndergrad
    CourseParticipant <|-- GraduateStudent
    CourseParticipant <|-- InternationalExchangeStudent
    CourseParticipant <|-- TeachingAssistant
    CourseParticipant <|-- ExternalAuditor

    class Registrable { <<interface>> }
    class Enrollable { <<interface>> }
    class Billable { <<interface>> }
    class Clearable { <<interface>> }
    class Recordable { <<interface>> }
    Person ..|> Registrable
    CourseParticipant ..|> Enrollable
    CourseParticipant ..|> Billable
    CourseParticipant ..|> Clearable
    CourseParticipant ..|> Recordable

    class DiscountEligible { <<interface>> }
    class GrantEligible { <<interface>> }
    class StipendEarner { <<interface>> }
    class ThesisSupervised { <<interface>> }
    class VisaHolder { <<interface>> }
    RegularUndergrad ..|> DiscountEligible
    InternationalExchangeStudent ..|> DiscountEligible
    ExternalAuditor ..|> DiscountEligible
    GraduateStudent ..|> GrantEligible
    GraduateStudent ..|> ThesisSupervised
    InternationalExchangeStudent ..|> VisaHolder
    TeachingAssistant ..|> StipendEarner

    CourseParticipant *-- BillingLedger
    CourseParticipant *-- Enrollment
    UniversityConsole --> UniversityRegistry
    UniversityConsole ..> PersonType
    UniversityRegistry o-- Person
```

## Topology rationale (IS-A + CAN-DO hybrid, with light composition)

* **IS-A**: `Person → CourseParticipant → five roles`. The duplicated fields and the four copy-pasted methods
  (`enrollCourse`, `dropCourse`, `processPayment`, `approveClearance`) now exist exactly once in `CourseParticipant`.
* **Template Method**: subclasses only supply what differs – unit cap, enrollment gate, units counted per course,
  the billing formula (`computeNetCharges`) and the clearance policy.
* **CAN-DO (Interface Segregation)**: the five-purpose fat interface is split by capability. A class implements only
  what it truly does, and the three kinds of "grant" are no longer one ambiguous `double`:
  `DiscountEligible` = percentage, `GrantEligible` = flat PHP, `StipendEarner` = payroll.
* **Composition**: `BillingLedger` (assessed vs. paid) and `Enrollment` (course + its units) are separate objects
  owned by `CourseParticipant`. **Why not Strategy for billing?** The five billing rules differ in *inputs* as well
  as arithmetic (visa, grant, stipend), so each rule is simplest and most cohesive next to the state it reads.
* **Why `ExternalAuditor` extends `CourseParticipant`** rather than standing alone: it enrolls, is billed and has a
  clearance, so it reuses the machinery and only overrides hooks (`creditedUnits → 0`, `formatEnrollment`,
  `evaluateClearance`). New learner category = one new subclass + one `PersonType` constant; no existing `if` chain is edited.

## Legacy problem → fix

| Legacy problem | Fix |
|---|---|
| Fat `UniversityEntityOperations` | 5 base + 5 role-specific capability interfaces |
| Ambiguous `applyScholarshipOrGrant(double)` (% vs flat) | Three separate, validated methods |
| Public fields | All `private`; changes go through validated methods; constructors validate |
| Copy-pasted methods | Single implementation in `CourseParticipant` |
| `if/else` menu chain | `Map<String, MenuItem>` command dispatch |
| `if/else` registration chain | `PersonType` factory enum |
| Unsafe casts (Option 7) → `ClassCastException` | `Class.isInstance` / pattern-matching `instanceof`; friendly error message |
| `Integer.parseInt` / `Double.parseDouble` crash on bad typing | `ConsoleIO` returns `Optional`; error message, back to menu |
| `database.get(idx)` with no bounds check (Option 7) | Same bounds-checked selection as every other option |
| Console printing inside entities | Model is I/O-free; domain returns values / throws `RuleViolationException`; UI prints |
| Magic numbers (1500, 4500, 24, …) | `FeeSchedule` constants |
| One 580-line file | 29 source files in 6 packages |

## Behaviour changes (deliberate bug fixes – mention these in your manuscript)

1. **Drop course** subtracted a hard-coded 3 units for any course; units are now stored per course. Exchange/TA/Auditor drop never adjusted units at all.
2. **Re-assessing erased payments** (balance was overwritten). Balance is now `assessed − paid` (`BillingLedger`).
3. **Exchange & Auditor discounts vanished** on the re-assessment that Option 4 performs right after applying the grant. The rate is now stored.
4. **Payment validation** (`amount > 0`) applied to every role, not just two.
5. **Exchange clearance** left a stale `cleared = true` after a hold; clearance is recomputed every time.
6. **TA**: the stipend (payroll) and tuition are separate concepts. The legacy rule "one month of stipend offsets tuition" is kept but is an explicit, named rule (`tuitionRemission()`); the charge now floors at 0 instead of going negative.
7. **Extra validation**: duplicate course codes and duplicate IDs are rejected; blank text, negative amounts and discount rates outside 0–1 are rejected; course matching is exact (case-insensitive) instead of `startsWith` (which let `IT2` drop `IT202`).
8. Money prints with two decimals (`PHP 13500.00`).

## Known limitations (good material for the "System Evaluation" section)

* Data is in-memory only (no persistence).
* Money uses `double`; a production system should use `BigDecimal`.
* Records are selected by list index (kept from legacy to preserve console behaviour), not by ID.
* No audit trail of payments (only the running total is stored).
