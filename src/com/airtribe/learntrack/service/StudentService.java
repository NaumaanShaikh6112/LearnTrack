package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;

/**
 * Manages student records in memory.
 */
public class StudentService {
    private final ArrayList<Student> students;

    public StudentService() {
        this.students = new ArrayList<Student>();
    }

    public Student addStudent(String firstName, String lastName, String email, String batch) {
        int id = IdGenerator.getNextStudentId();
        Student student = new Student(id, firstName, lastName, email, batch);
        students.add(student);
        return student;
    }

    public Student addStudent(String firstName, String lastName, String batch) {
        int id = IdGenerator.getNextStudentId();
        Student student = new Student(id, firstName, lastName, batch);
        students.add(student);
        return student;
    }

    public ArrayList<Student> listStudents() {
        return new ArrayList<Student>(students);
    }

    public Student findStudentById(int id) throws EntityNotFoundException {
        for (int i = 0; i < students.size(); i++) {
            Student current = students.get(i);
            if (current.getId() == id) {
                return current;
            }
        }
        throw new EntityNotFoundException("Student with ID " + id + " not found.");
    }

    public void updateStudent(int id, String batch) throws EntityNotFoundException {
        Student student = findStudentById(id);
        student.setBatch(batch);
    }

    public void updateStudent(int id, String email, String batch) throws EntityNotFoundException {
        Student student = findStudentById(id);
        student.setEmail(email);
        student.setBatch(batch);
    }

    public void deactivateStudent(int id) throws EntityNotFoundException {
        Student student = findStudentById(id);
        student.setActive(false);
    }
}
