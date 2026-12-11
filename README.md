# LearnTrack — Student & Course Management System

LearnTrack is a console-based Core Java application for managing students, courses, and course enrollments using clean Object-Oriented Programming principles and in-memory `ArrayList` storage.

## Features
- **Student Management**: Register students (with or without email via constructor overloading), list all students, search by ID, and deactivate students.
- **Course Management**: Add courses, list all courses, and activate or deactivate courses.
- **Enrollment Management**: Enroll active students into active courses, view enrollments by student ID, and mark enrollments as `COMPLETED` or `CANCELLED`.
- **Input Validation & Custom Exceptions**: Handles invalid inputs and missing entities cleanly using `InvalidInputException` and `EntityNotFoundException`.

## Compile & Run

From the project root directory (`LearnTrackStudent&CourseManagement`):

```powershell
# Compile all Java source files into bin/
mkdir bin -Force
javac -d bin (Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName })

# Run the application
java -cp bin com.airtribe.learntrack.ui.Main
```

On macOS/Linux:
```bash
mkdir -p bin
javac -d bin $(find src -name "*.java")
java -cp bin com.airtribe.learntrack.ui.Main
```

## Class Diagram

```mermaid
classDiagram
    class Person {
        -int id
        -String firstName
        -String lastName
        -String email
        +getDisplayName() String
    }

    class Student {
        -String batch
        -boolean active
        +Student(id, firstName, lastName, email, batch)
        +Student(id, firstName, lastName, batch)
        +getDisplayName() String
    }

    class Trainer {
        -String specialization
        +getDisplayName() String
    }

    class Course {
        -int id
        -String courseName
        -String description
        -int durationInWeeks
        -boolean active
    }

    class Enrollment {
        -int id
        -int studentId
        -int courseId
        -String enrollmentDate
        -String status
    }

    class StudentService {
        -ArrayList~Student~ students
        +addStudent(...) Student
        +listStudents() ArrayList~Student~
        +findStudentById(int id) Student
        +updateStudent(...) void
        +deactivateStudent(int id) void
    }

    class CourseService {
        -ArrayList~Course~ courses
        +addCourse(...) Course
        +listCourses() ArrayList~Course~
        +findCourseById(int id) Course
        +setCourseActiveStatus(int id, boolean active) void
    }

    class EnrollmentService {
        -ArrayList~Enrollment~ enrollments
        -StudentService studentService
        -CourseService courseService
        +enrollStudent(int studentId, int courseId, String date) Enrollment
        +getEnrollmentsByStudentId(int studentId) ArrayList~Enrollment~
        +updateEnrollmentStatus(int enrollmentId, String status) void
    }

    Person <|-- Student
    Person <|-- Trainer
    StudentService "1" o-- "*" Student : manages
    CourseService "1" o-- "*" Course : manages
    EnrollmentService "1" o-- "*" Enrollment : manages
    EnrollmentService --> StudentService : validates student
    EnrollmentService --> CourseService : validates course
```
