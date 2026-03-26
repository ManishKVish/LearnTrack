package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;
import java.util.List;

/**
 * Service class for Course management.
 *
 * Demonstrates:
 *   - ArrayList as in-memory store
 *   - Method overloading (addCourse with/without description)
 *   - Custom exceptions
 *   - Separation of concerns
 */
public class CourseService {

    private final ArrayList<Course> courses = new ArrayList<>();

    // ----------------------------------------------------------------
    // ADD — overloaded
    // ----------------------------------------------------------------

    /**
     * Adds a course without a description.
     */
    public Course addCourse(String courseName, int durationInWeeks) {
        InputValidator.requireNonBlank(courseName, "Course name");
        InputValidator.requirePositive(durationInWeeks, "Duration");

        int id = IdGenerator.getNextCourseId();
        Course course = new Course(id, courseName, durationInWeeks);
        courses.add(course);
        System.out.println("[CourseService] Added: " + course);
        return course;
    }

    /**
     * Adds a course with a description.
     */
    public Course addCourse(String courseName, String description, int durationInWeeks) {
        InputValidator.requireNonBlank(courseName, "Course name");
        InputValidator.requireNonBlank(description, "Description");
        InputValidator.requirePositive(durationInWeeks, "Duration");

        int id = IdGenerator.getNextCourseId();
        Course course = new Course(id, courseName, description, durationInWeeks);
        courses.add(course);
        System.out.println("[CourseService] Added: " + course);
        return course;
    }

    // ----------------------------------------------------------------
    // READ
    // ----------------------------------------------------------------

    public List<Course> getAllCourses() {
        return new ArrayList<>(courses);
    }

    public List<Course> getActiveCourses() {
        List<Course> result = new ArrayList<>();
        for (Course c : courses) {
            if (c.isActive()) result.add(c);
        }
        return result;
    }

    /**
     * Finds a course by ID. Throws EntityNotFoundException if not found.
     */
    public Course findById(int courseId) {
        for (Course c : courses) {
            if (c.getId() == courseId) {
                return c;
            }
        }
        throw new EntityNotFoundException("Course", courseId);
    }

    public List<Course> searchByName(String keyword) {
        InputValidator.requireNonBlank(keyword, "Search keyword");
        String lower = keyword.toLowerCase();
        List<Course> result = new ArrayList<>();
        for (Course c : courses) {
            if (c.getCourseName().toLowerCase().contains(lower)) {
                result.add(c);
            }
        }
        return result;
    }

    // ----------------------------------------------------------------
    // UPDATE
    // ----------------------------------------------------------------

    public void updateDescription(int courseId, String newDescription) {
        InputValidator.requireNonBlank(newDescription, "Description");
        Course course = findById(courseId);
        course.setDescription(newDescription);
        System.out.println("[CourseService] Updated description for course ID " + courseId);
    }

    public void updateDuration(int courseId, int newDuration) {
        InputValidator.requirePositive(newDuration, "Duration");
        Course course = findById(courseId);
        course.setDurationInWeeks(newDuration);
        System.out.println("[CourseService] Updated duration for course ID " + courseId);
    }

    // ----------------------------------------------------------------
    // ACTIVATE / DEACTIVATE
    // ----------------------------------------------------------------

    public void deactivateCourse(int courseId) {
        Course course = findById(courseId);
        if (!course.isActive()) {
            throw new InvalidInputException("Course ID " + courseId + " is already inactive.");
        }
        course.setActive(false);
        System.out.println("[CourseService] Deactivated course ID " + courseId);
    }

    public void activateCourse(int courseId) {
        Course course = findById(courseId);
        if (course.isActive()) {
            throw new InvalidInputException("Course ID " + courseId + " is already active.");
        }
        course.setActive(true);
        System.out.println("[CourseService] Activated course ID " + courseId);
    }

    // ----------------------------------------------------------------
    // UTILITY
    // ----------------------------------------------------------------

    public int getTotalCount() { return courses.size(); }

    public int getActiveCount() {
        int count = 0;
        for (Course c : courses) {
            if (c.isActive()) count++;
        }
        return count;
    }
}
