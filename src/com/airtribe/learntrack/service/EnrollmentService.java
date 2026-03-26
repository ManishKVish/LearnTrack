package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.EnrollmentStatus;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.DuplicateEnrollmentException;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;

/**
 * Service class for managing enrollments between Students and Courses.
 *
 * Demonstrates:
 *   - Cross-entity validation (student must exist, course must be active)
 *   - Duplicate check before inserting
 *   - Filtering ArrayList with loops
 *   - Status transitions using enum
 */
public class EnrollmentService {

    private final ArrayList<Enrollment> enrollments = new ArrayList<>();

    // Services needed to validate student and course existence
    private final StudentService studentService;
    private final CourseService courseService;

    public EnrollmentService(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    // ----------------------------------------------------------------
    // ENROLL
    // ----------------------------------------------------------------

    /**
     * Enrolls a student in a course.
     * Validates:
     *   1. Student exists and is active
     *   2. Course exists and is active
     *   3. Student is not already actively enrolled in this course
     */
    public Enrollment enroll(int studentId, int courseId) {
        // Validate student
        Student student = studentService.findById(studentId); // throws if not found
        if (!student.isActive()) {
            throw new InvalidInputException("Cannot enroll inactive student ID " + studentId);
        }

        // Validate course
        Course course = courseService.findById(courseId); // throws if not found
        if (!course.isActive()) {
            throw new InvalidInputException("Cannot enroll in inactive course ID " + courseId);
        }

        // Duplicate check
        for (Enrollment e : enrollments) {
            if (e.getStudentId() == studentId
                    && e.getCourseId() == courseId
                    && e.getStatus() == EnrollmentStatus.ACTIVE) {
                throw new DuplicateEnrollmentException(studentId, courseId);
            }
        }

        int id = IdGenerator.getNextEnrollmentId();
        Enrollment enrollment = new Enrollment(id, studentId, courseId);
        enrollments.add(enrollment);
        System.out.println("[EnrollmentService] Enrolled student " + studentId
                + " in course " + courseId + " → " + enrollment);
        return enrollment;
    }

    // ----------------------------------------------------------------
    // READ
    // ----------------------------------------------------------------

    public List<Enrollment> getAllEnrollments() {
        return new ArrayList<>(enrollments);
    }

    /**
     * Returns all enrollments for a specific student.
     */
    public List<Enrollment> getEnrollmentsByStudent(int studentId) {
        studentService.findById(studentId); // validate student exists
        List<Enrollment> result = new ArrayList<>();
        for (Enrollment e : enrollments) {
            if (e.getStudentId() == studentId) {
                result.add(e);
            }
        }
        return result;
    }

    /**
     * Returns all enrollments for a specific course.
     */
    public List<Enrollment> getEnrollmentsByCourse(int courseId) {
        courseService.findById(courseId); // validate course exists
        List<Enrollment> result = new ArrayList<>();
        for (Enrollment e : enrollments) {
            if (e.getCourseId() == courseId) {
                result.add(e);
            }
        }
        return result;
    }

    /**
     * Finds a specific enrollment by ID.
     */
    public Enrollment findById(int enrollmentId) {
        for (Enrollment e : enrollments) {
            if (e.getId() == enrollmentId) {
                return e;
            }
        }
        throw new EntityNotFoundException("Enrollment", enrollmentId);
    }

    // ----------------------------------------------------------------
    // STATUS TRANSITIONS
    // ----------------------------------------------------------------

    /**
     * Marks an active enrollment as COMPLETED.
     */
    public void markCompleted(int enrollmentId) {
        Enrollment enrollment = findById(enrollmentId);
        if (enrollment.getStatus() != EnrollmentStatus.ACTIVE) {
            throw new InvalidInputException(
                    "Can only complete ACTIVE enrollments. Current status: " + enrollment.getStatus());
        }
        enrollment.setStatus(EnrollmentStatus.COMPLETED);
        System.out.println("[EnrollmentService] Marked enrollment " + enrollmentId + " as COMPLETED.");
    }

    /**
     * Cancels an active enrollment.
     */
    public void cancelEnrollment(int enrollmentId) {
        Enrollment enrollment = findById(enrollmentId);
        if (enrollment.getStatus() != EnrollmentStatus.ACTIVE) {
            throw new InvalidInputException(
                    "Can only cancel ACTIVE enrollments. Current status: " + enrollment.getStatus());
        }
        enrollment.setStatus(EnrollmentStatus.CANCELLED);
        System.out.println("[EnrollmentService] Cancelled enrollment " + enrollmentId + ".");
    }

    // ----------------------------------------------------------------
    // UTILITY
    // ----------------------------------------------------------------

    public int getTotalCount() { return enrollments.size(); }

    public int getActiveCount() {
        int count = 0;
        for (Enrollment e : enrollments) {
            if (e.getStatus() == EnrollmentStatus.ACTIVE) count++;
        }
        return count;
    }
}
