package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;

/**
 * Manages course records in memory.
 */
public class CourseService {
    private final ArrayList<Course> courses;

    public CourseService() {
        this.courses = new ArrayList<Course>();
    }

    public Course addCourse(String courseName, String description, int durationInWeeks) {
        int id = IdGenerator.getNextCourseId();
        Course course = new Course(id, courseName, description, durationInWeeks);
        courses.add(course);
        return course;
    }

    public ArrayList<Course> listCourses() {
        return new ArrayList<Course>(courses);
    }

    public Course findCourseById(int id) throws EntityNotFoundException {
        for (int i = 0; i < courses.size(); i++) {
            Course current = courses.get(i);
            if (current.getId() == id) {
                return current;
            }
        }
        throw new EntityNotFoundException("Course with ID " + id + " not found.");
    }

    public void setCourseActiveStatus(int id, boolean active) throws EntityNotFoundException {
        Course course = findCourseById(id);
        course.setActive(active);
    }
}
