# LearnTrack - Student & Course Management System

LearnTrack is a simple console-based Core Java application for managing students, courses, and enrollments. All data is stored in memory using ArrayList, and the code is structured around basic OOP concepts.

## Features
- Student management: add students with or without an email, view all students, search by ID, and deactivate a student.
- Course management: add courses, view all courses, and activate or deactivate a course.
- Enrollment management: enroll active students into active courses, check a student's enrollments, and mark an enrollment as COMPLETED or CANCELLED.
- Input validation and error handling: catches invalid inputs and missing records using InvalidInputException and EntityNotFoundException.

## Compile and Run

From the project root folder (LearnTrackStudent&CourseManagement):

On Windows PowerShell:
```powershell
mkdir bin -Force
javac -d bin (Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName })
java -cp bin com.airtribe.learntrack.ui.Main
```

On macOS or Linux:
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
