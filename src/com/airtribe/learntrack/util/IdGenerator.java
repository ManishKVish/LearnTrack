package com.airtribe.learntrack.util;

/**
 * Utility class to generate unique IDs for each entity type.
 *
 * Demonstrates:
 *   - static fields (shared across all usages, no instance needed)
 *   - static methods
 *   - private constructor to prevent instantiation (utility class pattern)
 */
public class IdGenerator {

    // Static counters — one per entity type
    private static int studentIdCounter = 1;
    private static int courseIdCounter = 1;
    private static int enrollmentIdCounter = 1;
    private static int trainerIdCounter = 1;

    // Prevent instantiation
    private IdGenerator() {}

    public static int getNextStudentId() {
        return studentIdCounter++;
    }

    public static int getNextCourseId() {
        return courseIdCounter++;
    }

    public static int getNextEnrollmentId() {
        return enrollmentIdCounter++;
    }

    public static int getNextTrainerId() {
        return trainerIdCounter++;
    }

    // Useful for testing/debugging — peek at current counter values
    public static int peekStudentId()    { return studentIdCounter; }
    public static int peekCourseId()     { return courseIdCounter; }
    public static int peekEnrollmentId() { return enrollmentIdCounter; }
}
