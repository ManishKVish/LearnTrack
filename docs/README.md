# LearnTrack — Student & Course Management System

A console-based management system built with **Core Java** (no frameworks).  
Covers: OOP, encapsulation, inheritance, collections (ArrayList), and exception handling.

---

## Project Structure

```
learntrack/
├── src/
│   └── com/airtribe/learntrack/
│       ├── entity/
│       │   ├── Person.java              ← Base class (inheritance root)
│       │   ├── Student.java             ← Extends Person
│       │   ├── Trainer.java             ← Extends Person (demonstrates hierarchy)
│       │   ├── Course.java
│       │   ├── Enrollment.java
│       │   └── EnrollmentStatus.java    ← Enum: ACTIVE, COMPLETED, CANCELLED
│       ├── service/
│       │   ├── StudentService.java      ← All student business logic
│       │   ├── CourseService.java       ← All course business logic
│       │   └── EnrollmentService.java   ← Enrollment logic + cross-entity validation
│       ├── exception/
│       │   ├── EntityNotFoundException.java
│       │   ├── InvalidInputException.java
│       │   └── DuplicateEnrollmentException.java
│       ├── util/
│       │   ├── IdGenerator.java         ← Static ID counters
│       │   └── InputValidator.java      ← Static validation helpers
│       └── ui/
│           └── Main.java                ← Entry point, console menus
└── docs/
    ├── Setup_Instructions.md
    ├── JVM_Basics.md
    └── Design_Notes.md
```

---

## How to Compile and Run

### Prerequisites
- Java JDK 17 or higher installed
- Terminal / Command Prompt

### Step 1 — Compile all files

From the `learntrack/` root directory:

```bash
find src -name "*.java" > sources.txt
javac -d out @sources.txt
```

This compiles every `.java` file and places `.class` files inside the `out/` directory.

### Step 2 — Run

```bash
java -cp out com.airtribe.learntrack.ui.Main
```

### Using an IDE (IntelliJ IDEA / Eclipse)

1. Open the `learntrack/` folder as a project.
2. Mark `src/` as the **Sources Root**.
3. Run `Main.java` directly.

---

## Features

| Area               | Operations                                                     |
|--------------------|----------------------------------------------------------------|
| Student Management | Add (with/without email), View, Search by ID/name, Deactivate |
| Course Management  | Add (with/without description), View, Activate/Deactivate      |
| Enrollment         | Enroll, View by student/course, Mark complete, Cancel          |

---

## OOP Concepts Covered

| Concept            | Where                                                  |
|--------------------|--------------------------------------------------------|
| Encapsulation      | All entity classes — private fields + getters/setters  |
| Inheritance        | `Student` and `Trainer` both extend `Person`           |
| Method Overriding  | `getDisplayName()` overridden in `Student` & `Trainer` |
| Constructor OL     | `addStudent()` overloaded in `StudentService`          |
| Static members     | `IdGenerator` — static counters & methods              |
| Custom Exceptions  | `EntityNotFoundException`, `InvalidInputException`     |
| Enum               | `EnrollmentStatus`                                     |
| ArrayList          | Used in all three services as in-memory data store     |
