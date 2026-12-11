package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Console UI entry point for LearnTrack Student & Course Management System.
 */
public class Main {
    private static final StudentService studentService = new StudentService();
    private static final CourseService courseService = new CourseService();
    private static final EnrollmentService enrollmentService = new EnrollmentService(studentService, courseService);

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== Welcome to LearnTrack Student & Course Management ===");

        while (running) {
            printMainMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    handleStudentMenu(scanner);
                    break;
                case "2":
                    handleCourseMenu(scanner);
                    break;
                case "3":
                    handleEnrollmentMenu(scanner);
                    break;
                case "0":
                    running = false;
                    System.out.println("Exiting LearnTrack. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please select 0, 1, 2, or 3.");
            }
        }

        scanner.close();
    }

    private static void printMainMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void handleStudentMenu(Scanner scanner) {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Student Management ---");
            System.out.println("1. Add Student (with email)");
            System.out.println("2. Add Student (without email)");
            System.out.println("3. View All Students");
            System.out.println("4. Search Student by ID");
            System.out.println("5. Deactivate Student");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        addStudent(scanner, true);
                        break;
                    case "2":
                        addStudent(scanner, false);
                        break;
                    case "3":
                        viewAllStudents();
                        break;
                    case "4":
                        searchStudentById(scanner);
                        break;
                    case "5":
                        deactivateStudent(scanner);
                        break;
                    case "0":
                        back = true;
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } catch (InvalidInputException | EntityNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void addStudent(Scanner scanner, boolean withEmail) throws InvalidInputException {
        System.out.print("First Name: ");
        String firstName = InputValidator.requireNonEmpty(scanner.nextLine(), "First Name");
        System.out.print("Last Name: ");
        String lastName = InputValidator.requireNonEmpty(scanner.nextLine(), "Last Name");

        String email = null;
        if (withEmail) {
            System.out.print("Email: ");
            email = InputValidator.requireNonEmpty(scanner.nextLine(), "Email");
        }

        System.out.print("Batch: ");
        String batch = InputValidator.requireNonEmpty(scanner.nextLine(), "Batch");

        Student created;
        if (withEmail) {
            created = studentService.addStudent(firstName, lastName, email, batch);
        } else {
            created = studentService.addStudent(firstName, lastName, batch);
        }
        System.out.println("Student added successfully with ID: " + created.getId());
    }

    private static void viewAllStudents() {
        ArrayList<Student> list = studentService.listStudents();
        if (list.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            Student s = list.get(i);
            System.out.println("ID: " + s.getId()
                    + " | Name: " + s.getDisplayName()
                    + " | Email: " + s.getEmail()
                    + " | Active: " + s.isActive());
        }
    }

    private static void searchStudentById(Scanner scanner) throws InvalidInputException, EntityNotFoundException {
        System.out.print("Enter Student ID: ");
        int id = InputValidator.parsePositiveInt(scanner.nextLine(), "Student ID");
        Student s = studentService.findStudentById(id);
        System.out.println("Found -> ID: " + s.getId()
                + " | Name: " + s.getDisplayName()
                + " | Email: " + s.getEmail()
                + " | Active: " + s.isActive());
    }

    private static void deactivateStudent(Scanner scanner) throws InvalidInputException, EntityNotFoundException {
        System.out.print("Enter Student ID to deactivate: ");
        int id = InputValidator.parsePositiveInt(scanner.nextLine(), "Student ID");
        studentService.deactivateStudent(id);
        System.out.println("Student " + id + " deactivated.");
    }

    private static void handleCourseMenu(Scanner scanner) {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Course Management ---");
            System.out.println("1. Add Course");
            System.out.println("2. View All Courses");
            System.out.println("3. Activate Course");
            System.out.println("4. Deactivate Course");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        addCourse(scanner);
                        break;
                    case "2":
                        viewAllCourses();
                        break;
                    case "3":
                        toggleCourseStatus(scanner, true);
                        break;
                    case "4":
                        toggleCourseStatus(scanner, false);
                        break;
                    case "0":
                        back = true;
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } catch (InvalidInputException | EntityNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void addCourse(Scanner scanner) throws InvalidInputException {
        System.out.print("Course Name: ");
        String name = InputValidator.requireNonEmpty(scanner.nextLine(), "Course Name");
        System.out.print("Description: ");
        String description = InputValidator.requireNonEmpty(scanner.nextLine(), "Description");
        System.out.print("Duration (weeks): ");
        int weeks = InputValidator.parsePositiveInt(scanner.nextLine(), "Duration");

        Course created = courseService.addCourse(name, description, weeks);
        System.out.println("Course added successfully with ID: " + created.getId());
    }

    private static void viewAllCourses() {
        ArrayList<Course> list = courseService.listCourses();
        if (list.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            Course c = list.get(i);
            System.out.println("ID: " + c.getId()
                    + " | Name: " + c.getCourseName()
                    + " | Duration: " + c.getDurationInWeeks() + " weeks"
                    + " | Active: " + c.isActive());
        }
    }

    private static void toggleCourseStatus(Scanner scanner, boolean active)
            throws InvalidInputException, EntityNotFoundException {
        System.out.print("Enter Course ID: ");
        int id = InputValidator.parsePositiveInt(scanner.nextLine(), "Course ID");
        courseService.setCourseActiveStatus(id, active);
        System.out.println("Course " + id + " is now " + (active ? "ACTIVE" : "INACTIVE") + ".");
    }

    private static void handleEnrollmentMenu(Scanner scanner) {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Enrollment Management ---");
            System.out.println("1. Enroll Student in Course");
            System.out.println("2. View Student's Enrollments");
            System.out.println("3. Mark Enrollment Completed");
            System.out.println("4. Mark Enrollment Cancelled");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        enrollStudent(scanner);
                        break;
                    case "2":
                        viewStudentEnrollments(scanner);
                        break;
                    case "3":
                        updateEnrollmentStatus(scanner, "COMPLETED");
                        break;
                    case "4":
                        updateEnrollmentStatus(scanner, "CANCELLED");
                        break;
                    case "0":
                        back = true;
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } catch (InvalidInputException | EntityNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void enrollStudent(Scanner scanner) throws InvalidInputException, EntityNotFoundException {
        System.out.print("Enter Student ID: ");
        int studentId = InputValidator.parsePositiveInt(scanner.nextLine(), "Student ID");
        System.out.print("Enter Course ID: ");
        int courseId = InputValidator.parsePositiveInt(scanner.nextLine(), "Course ID");
        System.out.print("Enrollment Date (e.g., 2026-12-11): ");
        String date = InputValidator.requireNonEmpty(scanner.nextLine(), "Enrollment Date");

        Enrollment created = enrollmentService.enrollStudent(studentId, courseId, date);
        System.out.println("Enrollment created successfully with ID: " + created.getId());
    }

    private static void viewStudentEnrollments(Scanner scanner) throws InvalidInputException, EntityNotFoundException {
        System.out.print("Enter Student ID: ");
        int studentId = InputValidator.parsePositiveInt(scanner.nextLine(), "Student ID");
        ArrayList<Enrollment> list = enrollmentService.getEnrollmentsByStudentId(studentId);
        if (list.isEmpty()) {
            System.out.println("No enrollments found for Student ID: " + studentId);
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            Enrollment e = list.get(i);
            System.out.println("Enrollment ID: " + e.getId()
                    + " | Course ID: " + e.getCourseId()
                    + " | Date: " + e.getEnrollmentDate()
                    + " | Status: " + e.getStatus());
        }
    }

    private static void updateEnrollmentStatus(Scanner scanner, String status)
            throws InvalidInputException, EntityNotFoundException {
        System.out.print("Enter Enrollment ID: ");
        int enrollmentId = InputValidator.parsePositiveInt(scanner.nextLine(), "Enrollment ID");
        enrollmentService.updateEnrollmentStatus(enrollmentId, status);
        System.out.println("Enrollment " + enrollmentId + " marked as " + status + ".");
    }
}
