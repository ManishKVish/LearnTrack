package com.airtribe.learntrack.exception;

/**
 * Thrown when a student is enrolled in a course they are already enrolled in.
 */
public class DuplicateEnrollmentException extends RuntimeException {

    public DuplicateEnrollmentException(int studentId, int courseId) {
        super("Student " + studentId + " is already actively enrolled in Course " + courseId + ".");
    }
}
