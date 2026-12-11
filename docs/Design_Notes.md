# Design Notes

## Why ArrayList Instead of Arrays
In LearnTrack, students, courses, and enrollments are added at runtime through the console menu, so we do not know how many items there will be ahead of time. Regular Java arrays have a fixed size, which means you would have to guess a limit or manually copy everything into a bigger array whenever it fills up.

Using ArrayList avoids that boilerplate because it resizes automatically as items are added and gives us simple methods like add, get, size, and isEmpty.

## Where static Was Used and Why
- IdGenerator: Uses private static counters (studentIdCounter, courseIdCounter, enrollmentIdCounter) and static methods (getNextStudentId, getNextCourseId, getNextEnrollmentId). Making these static ensures every part of the app shares one sequence of IDs without having to create an IdGenerator object.
- InputValidator: Uses static helper methods like requireNonEmpty and parsePositiveInt because input validation is stateless and does not need an object instance.
- Main: Keeps static service instances and helper methods so the main method can run the console menu directly.

## What Inheritance Achieved
Student and Trainer both extend the Person class. Shared fields (id, firstName, lastName, email) and their getters and setters live in Person instead of being duplicated in both subclasses.

Both subclasses call super(...) in their constructors to reuse Person setup, and each one overrides getDisplayName to format its own details while keeping a common method signature.
