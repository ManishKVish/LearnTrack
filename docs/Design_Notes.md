# Design Notes

## Why ArrayList instead of Array?

Arrays in Java have a fixed size — you must declare the size upfront (e.g., `new Student[50]`).
In a student management system, you don't know how many students will be added at runtime.
`ArrayList` grows dynamically as items are added, so we never run out of space or waste memory.

ArrayList also provides built-in methods like `.add()`, `.remove()`, and iteration support,
which makes the service code cleaner compared to manually managing array indices.

**Where used:** `StudentService`, `CourseService`, and `EnrollmentService` each hold an
`ArrayList` as their private in-memory store.

---

## Where Static Members Were Used and Why

Static fields and methods belong to the **class itself**, not to any individual object.
This is the right choice when data or behaviour is shared across all instances.

**`IdGenerator` utility class:**
- `studentIdCounter`, `courseIdCounter`, `enrollmentIdCounter` are `static int` fields.
- Every time a new Student is created anywhere in the program, `getNextStudentId()` returns
  the next unique integer and increments the counter.
- If the counter were an instance variable, each `IdGenerator` object would have its own
  counter starting from 1, causing duplicate IDs.
- Making the constructor `private` prevents accidental instantiation — the class is purely
  a holder of static state and behaviour.

**`InputValidator` utility class:**
- All methods are `static` because they are stateless helper functions — they need no object
  data, they just examine the argument and throw if invalid.

---

## Where Inheritance Was Used and What We Gained

`Person` is a base class holding fields common to all people in the system:
`id`, `firstName`, `lastName`, `email`.

`Student` and `Trainer` both extend `Person` using `extends`.

**What we gained:**

1. **No duplication.** The four shared fields are written once in `Person`.
   `Student` and `Trainer` don't repeat them.

2. **`super()` in constructors.** Subclass constructors call `super(id, firstName, lastName, email)`
   to initialise the parent fields. This keeps initialisation logic in one place.

3. **Method overriding.** `Person` defines `getDisplayName()` returning `"firstName lastName"`.
   `Student` overrides it to append `"[Batch: X]"` and `Trainer` appends `"[Expert: X]"`.
   This is **runtime polymorphism** — calling `getDisplayName()` on a `Person` reference that
   holds a `Student` object will invoke `Student`'s version automatically.

4. **Extensibility.** Adding a new person type (e.g., `Admin`) in the future requires only a new
   subclass of `Person`, without touching existing code.

---

## Separation of Concerns

| Layer       | Package   | Responsibility                                      |
|-------------|-----------|-----------------------------------------------------|
| Entity      | `entity`  | Pure data — fields, constructors, getters/setters   |
| Service     | `service` | Business logic — validation, operations, rules      |
| UI          | `ui`      | Console I/O — menus, input reading, output printing |
| Utility     | `util`    | Stateless helpers — ID generation, input validation |
| Exception   | `exception` | Custom exception types for domain errors          |

`Main.java` never manipulates a `Student` object directly.
It calls service methods and prints the result.
This means the business rules live in one place and are easy to test or change independently.

---

## Exception Handling Strategy

- **`EntityNotFoundException`** is thrown by service `findById()` methods when a requested
  ID does not exist. This bubbles up to `Main.java` where it is caught and shown as a clean
  user-friendly message instead of a stack trace.

- **`InvalidInputException`** is thrown by `InputValidator` and service methods when input
  violates a business rule (blank name, negative duration, enrolling in an inactive course, etc.).

- **`DuplicateEnrollmentException`** is thrown specifically when a student tries to enroll
  in a course they are already actively enrolled in.

- All three extend `RuntimeException` so callers are not forced to declare `throws` clauses,
  keeping service method signatures clean.

- In `Main.java`, every menu action is wrapped in a `try-catch` block that catches these
  exceptions and prints `[ERROR] <message>` without crashing the program.
