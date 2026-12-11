package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;

/**
 * Manages student enrollments in courses.
 */
public class EnrollmentService {
    private final ArrayList<Enrollment> enrollments;
    private final StudentService studentService;
    private final CourseService courseService;

    public EnrollmentService(StudentService studentService, CourseService courseService) {
        this.enrollments = new ArrayList<Enrollment>();
        this.studentService = studentService;
        this.courseService = courseService;
    }

    public Enrollment enrollStudent(int studentId, int courseId, String enrollmentDate)
            throws EntityNotFoundException, InvalidInputException {
        Student student = studentService.findStudentById(studentId);
        if (!student.isActive()) {
            throw new InvalidInputException("Student with ID " + studentId + " is inactive and cannot be enrolled.");
        }

        Course course = courseService.findCourseById(courseId);
        if (!course.isActive()) {
            throw new InvalidInputException("Course with ID " + courseId + " is inactive and cannot accept enrollments.");
        }

        int id = IdGenerator.getNextEnrollmentId();
        Enrollment enrollment = new Enrollment(id, studentId, courseId, enrollmentDate, "ACTIVE");
        enrollments.add(enrollment);
        return enrollment;
    }

    public ArrayList<Enrollment> getEnrollmentsByStudentId(int studentId) throws EntityNotFoundException {
        // Verify student exists
        studentService.findStudentById(studentId);

        ArrayList<Enrollment> result = new ArrayList<Enrollment>();
        for (int i = 0; i < enrollments.size(); i++) {
            Enrollment current = enrollments.get(i);
            if (current.getStudentId() == studentId) {
                result.add(current);
            }
        }
        return result;
    }

    public void updateEnrollmentStatus(int enrollmentId, String status)
            throws EntityNotFoundException, InvalidInputException {
        if (!"COMPLETED".equals(status) && !"CANCELLED".equals(status)) {
            throw new InvalidInputException("Status must be COMPLETED or CANCELLED.");
        }

        Enrollment target = findEnrollmentById(enrollmentId);
        target.setStatus(status);
    }

    private Enrollment findEnrollmentById(int enrollmentId) throws EntityNotFoundException {
        for (int i = 0; i < enrollments.size(); i++) {
            Enrollment current = enrollments.get(i);
            if (current.getId() == enrollmentId) {
                return current;
            }
        }
        throw new EntityNotFoundException("Enrollment with ID " + enrollmentId + " not found.");
    }
}
