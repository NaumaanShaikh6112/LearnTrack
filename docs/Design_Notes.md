# Design Notes

## Why `ArrayList` Instead of Fixed-Size Arrays
In LearnTrack, the number of students, courses, and enrollments grows dynamically as the user interacts with the console menu. Fixed-size arrays (`Student[]`, `Course[]`) require knowing the capacity upfront or manually allocating larger arrays and copying elements when full.

`ArrayList` automatically resizes its underlying storage as records are added, provides clean methods like `add()`, `get()`, `size()`, and `isEmpty()`, and keeps the service classes simple and readable.

## Where `static` Members Were Used and Why
- **`IdGenerator`**: Uses `private static` counters (`studentIdCounter`, `courseIdCounter`, `enrollmentIdCounter`) and `public static` methods (`getNextStudentId()`, `getNextCourseId()`, `getNextEnrollmentId()`). Making them `static` ensures a single shared sequence across the entire application without needing to instantiate `IdGenerator`.
- **`InputValidator`**: Uses `public static` helper methods (`requireNonEmpty`, `parsePositiveInt`) because validation is stateless utility logic that does not depend on any object instance.
- **`Main`**: Holds `private static final` service instances and menu helper methods so `public static void main(String[] args)` can coordinate the console workflow cleanly.

## What Inheritance Achieved
`Student` and `Trainer` both extend the `Person` base class. Common attributes (`id`, `firstName`, `lastName`, `email`) and their getters/setters are defined once in `Person`, eliminating code duplication.

Using `super(...)` in subclass constructors reuses `Person` initialization, while overriding `getDisplayName()` in `Student` and `Trainer` lets each subclass customize its display format polymorphically while sharing the base contract.
