package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;
import java.util.List;

/**
 * Service class for Student management.
 *
 * Demonstrates:
 *   - ArrayList to store in-memory data
 *   - Method overloading (addStudent with/without email)
 *   - Separation of business logic from UI
 *   - Use of custom exceptions
 */
public class StudentService {

    // In-memory store — all data lives here during program runtime
    private final ArrayList<Student> students = new ArrayList<>();

    // ----------------------------------------------------------------
    // ADD — overloaded: with and without email
    // ----------------------------------------------------------------

    /**
     * Adds a student without an email address.
     * Demonstrates method overloading.
     */
    public Student addStudent(String firstName, String lastName, String batch) {
        InputValidator.requireNonBlank(firstName, "First name");
        InputValidator.requireNonBlank(lastName, "Last name");
        InputValidator.requireNonBlank(batch, "Batch");

        int id = IdGenerator.getNextStudentId();
        Student student = new Student(id, firstName, lastName, batch);
        students.add(student);
        System.out.println("[StudentService] Added: " + student);
        return student;
    }

    /**
     * Adds a student with a full set of details including email.
     * Demonstrates method overloading.
     */
    public Student addStudent(String firstName, String lastName, String email, String batch) {
        InputValidator.requireNonBlank(firstName, "First name");
        InputValidator.requireNonBlank(lastName, "Last name");
        InputValidator.requireNonBlank(batch, "Batch");
        InputValidator.validateEmail(email);

        int id = IdGenerator.getNextStudentId();
        Student student = new Student(id, firstName, lastName, email, batch);
        students.add(student);
        System.out.println("[StudentService] Added: " + student);
        return student;
    }

    // ----------------------------------------------------------------
    // READ
    // ----------------------------------------------------------------

    /**
     * Returns all students (active and inactive).
     */
    public List<Student> getAllStudents() {
        return new ArrayList<>(students); // defensive copy
    }

    /**
     * Returns only active students.
     */
    public List<Student> getActiveStudents() {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.isActive()) {
                result.add(s);
            }
        }
        return result;
    }

    /**
     * Finds a student by ID. Throws EntityNotFoundException if not found.
     */
    public Student findById(int studentId) {
        for (Student s : students) {
            if (s.getId() == studentId) {
                return s;
            }
        }
        throw new EntityNotFoundException("Student", studentId);
    }

    /**
     * Searches students by first or last name (case-insensitive, partial match).
     */
    public List<Student> searchByName(String keyword) {
        InputValidator.requireNonBlank(keyword, "Search keyword");
        String lower = keyword.toLowerCase();
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getFirstName().toLowerCase().contains(lower)
                    || s.getLastName().toLowerCase().contains(lower)) {
                result.add(s);
            }
        }
        return result;
    }

    // ----------------------------------------------------------------
    // UPDATE
    // ----------------------------------------------------------------

    /**
     * Updates the email of an existing student.
     */
    public void updateEmail(int studentId, String newEmail) {
        InputValidator.validateEmail(newEmail);
        Student student = findById(studentId); // throws if not found
        student.setEmail(newEmail);
        System.out.println("[StudentService] Updated email for student ID " + studentId);
    }

    /**
     * Updates the batch of an existing student.
     */
    public void updateBatch(int studentId, String newBatch) {
        InputValidator.requireNonBlank(newBatch, "Batch");
        Student student = findById(studentId);
        student.setBatch(newBatch);
        System.out.println("[StudentService] Updated batch for student ID " + studentId);
    }

    // ----------------------------------------------------------------
    // DEACTIVATE (soft delete — never remove from list)
    // ----------------------------------------------------------------

    /**
     * Deactivates a student (sets active = false).
     * We prefer soft delete over hard delete to preserve enrollment records.
     */
    public void deactivateStudent(int studentId) {
        Student student = findById(studentId);
        if (!student.isActive()) {
            throw new InvalidInputException("Student ID " + studentId + " is already inactive.");
        }
        student.setActive(false);
        System.out.println("[StudentService] Deactivated student ID " + studentId);
    }

    /**
     * Reactivates a previously deactivated student.
     */
    public void reactivateStudent(int studentId) {
        Student student = findById(studentId);
        if (student.isActive()) {
            throw new InvalidInputException("Student ID " + studentId + " is already active.");
        }
        student.setActive(true);
        System.out.println("[StudentService] Reactivated student ID " + studentId);
    }

    // ----------------------------------------------------------------
    // UTILITY
    // ----------------------------------------------------------------

    public int getTotalCount() {
        return students.size();
    }

    public int getActiveCount() {
        int count = 0;
        for (Student s : students) {
            if (s.isActive()) count++;
        }
        return count;
    }
}
