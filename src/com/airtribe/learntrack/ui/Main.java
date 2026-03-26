package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.DuplicateEnrollmentException;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;

import java.util.List;
import java.util.Scanner;

/**
 * Entry point for LearnTrack.
 * Displays menus, reads user input, delegates to service classes.
 *
 * Demonstrates:
 *   - Menu-driven console application using Scanner and loops
 *   - try-catch around input parsing and service calls
 *   - Separation of concerns: Main only handles I/O, services handle logic
 */
public class Main {

    private static final StudentService studentService = new StudentService();
    private static final CourseService courseService = new CourseService();
    private static final EnrollmentService enrollmentService =
            new EnrollmentService(studentService, courseService);

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("   Welcome to LearnTrack v1.0");
        System.out.println("   Student & Course Management System");
        System.out.println("=========================================");

        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("Enter choice: ");
            switch (choice) {
                case 1 -> studentMenu();
                case 2 -> courseMenu();
                case 3 -> enrollmentMenu();
                case 0 -> {
                    running = false;
                    System.out.println("Goodbye!");
                }
                default -> System.out.println("[!] Invalid option. Try again.");
            }
        }

        scanner.close();
    }

    // ----------------------------------------------------------------
    // MAIN MENU
    // ----------------------------------------------------------------

    private static void printMainMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("0. Exit");
    }

    // ----------------------------------------------------------------
    // STUDENT MENU
    // ----------------------------------------------------------------

    private static void studentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- STUDENT MANAGEMENT ---");
            System.out.println("1. Add student (without email)");
            System.out.println("2. Add student (with email)");
            System.out.println("3. View all students");
            System.out.println("4. Search student by ID");
            System.out.println("5. Search students by name");
            System.out.println("6. Update student email");
            System.out.println("7. Deactivate student");
            System.out.println("8. Reactivate student");
            System.out.println("0. Back");

            int choice = readInt("Enter choice: ");
            try {
                switch (choice) {
                    case 1 -> {
                        String fn = readString("First name: ");
                        String ln = readString("Last name: ");
                        String batch = readString("Batch: ");
                        Student s = studentService.addStudent(fn, ln, batch);
                        System.out.println("[OK] Created: " + s);
                    }
                    case 2 -> {
                        String fn = readString("First name: ");
                        String ln = readString("Last name: ");
                        String email = readString("Email: ");
                        String batch = readString("Batch: ");
                        Student s = studentService.addStudent(fn, ln, email, batch);
                        System.out.println("[OK] Created: " + s);
                    }
                    case 3 -> {
                        List<Student> all = studentService.getAllStudents();
                        if (all.isEmpty()) {
                            System.out.println("No students found.");
                        } else {
                            all.forEach(System.out::println);
                        }
                    }
                    case 4 -> {
                        int id = readInt("Student ID: ");
                        System.out.println(studentService.findById(id));
                    }
                    case 5 -> {
                        String kw = readString("Name keyword: ");
                        List<Student> found = studentService.searchByName(kw);
                        if (found.isEmpty()) System.out.println("No students matched.");
                        else found.forEach(System.out::println);
                    }
                    case 6 -> {
                        int id = readInt("Student ID: ");
                        String email = readString("New email: ");
                        studentService.updateEmail(id, email);
                        System.out.println("[OK] Email updated.");
                    }
                    case 7 -> {
                        int id = readInt("Student ID to deactivate: ");
                        studentService.deactivateStudent(id);
                        System.out.println("[OK] Student deactivated.");
                    }
                    case 8 -> {
                        int id = readInt("Student ID to reactivate: ");
                        studentService.reactivateStudent(id);
                        System.out.println("[OK] Student reactivated.");
                    }
                    case 0 -> back = true;
                    default -> System.out.println("[!] Invalid option.");
                }
            } catch (EntityNotFoundException | InvalidInputException e) {
                System.out.println("[ERROR] " + e.getMessage());
            }
        }
    }

    // ----------------------------------------------------------------
    // COURSE MENU
    // ----------------------------------------------------------------

    private static void courseMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- COURSE MANAGEMENT ---");
            System.out.println("1. Add course (without description)");
            System.out.println("2. Add course (with description)");
            System.out.println("3. View all courses");
            System.out.println("4. Search course by ID");
            System.out.println("5. Deactivate course");
            System.out.println("6. Activate course");
            System.out.println("0. Back");

            int choice = readInt("Enter choice: ");
            try {
                switch (choice) {
                    case 1 -> {
                        String name = readString("Course name: ");
                        int weeks = readInt("Duration (weeks): ");
                        Course c = courseService.addCourse(name, weeks);
                        System.out.println("[OK] Created: " + c);
                    }
                    case 2 -> {
                        String name = readString("Course name: ");
                        String desc = readString("Description: ");
                        int weeks = readInt("Duration (weeks): ");
                        Course c = courseService.addCourse(name, desc, weeks);
                        System.out.println("[OK] Created: " + c);
                    }
                    case 3 -> {
                        List<Course> all = courseService.getAllCourses();
                        if (all.isEmpty()) System.out.println("No courses found.");
                        else all.forEach(System.out::println);
                    }
                    case 4 -> {
                        int id = readInt("Course ID: ");
                        System.out.println(courseService.findById(id));
                    }
                    case 5 -> {
                        int id = readInt("Course ID to deactivate: ");
                        courseService.deactivateCourse(id);
                        System.out.println("[OK] Course deactivated.");
                    }
                    case 6 -> {
                        int id = readInt("Course ID to activate: ");
                        courseService.activateCourse(id);
                        System.out.println("[OK] Course activated.");
                    }
                    case 0 -> back = true;
                    default -> System.out.println("[!] Invalid option.");
                }
            } catch (EntityNotFoundException | InvalidInputException e) {
                System.out.println("[ERROR] " + e.getMessage());
            }
        }
    }

    // ----------------------------------------------------------------
    // ENROLLMENT MENU
    // ----------------------------------------------------------------

    private static void enrollmentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- ENROLLMENT MANAGEMENT ---");
            System.out.println("1. Enroll student in course");
            System.out.println("2. View all enrollments");
            System.out.println("3. View enrollments by student");
            System.out.println("4. View enrollments by course");
            System.out.println("5. Mark enrollment as completed");
            System.out.println("6. Cancel enrollment");
            System.out.println("0. Back");

            int choice = readInt("Enter choice: ");
            try {
                switch (choice) {
                    case 1 -> {
                        int sid = readInt("Student ID: ");
                        int cid = readInt("Course ID: ");
                        Enrollment e = enrollmentService.enroll(sid, cid);
                        System.out.println("[OK] Enrolled: " + e);
                    }
                    case 2 -> {
                        List<Enrollment> all = enrollmentService.getAllEnrollments();
                        if (all.isEmpty()) System.out.println("No enrollments found.");
                        else all.forEach(System.out::println);
                    }
                    case 3 -> {
                        int sid = readInt("Student ID: ");
                        List<Enrollment> list = enrollmentService.getEnrollmentsByStudent(sid);
                        if (list.isEmpty()) System.out.println("No enrollments for this student.");
                        else list.forEach(System.out::println);
                    }
                    case 4 -> {
                        int cid = readInt("Course ID: ");
                        List<Enrollment> list = enrollmentService.getEnrollmentsByCourse(cid);
                        if (list.isEmpty()) System.out.println("No enrollments for this course.");
                        else list.forEach(System.out::println);
                    }
                    case 5 -> {
                        int eid = readInt("Enrollment ID: ");
                        enrollmentService.markCompleted(eid);
                        System.out.println("[OK] Marked as COMPLETED.");
                    }
                    case 6 -> {
                        int eid = readInt("Enrollment ID: ");
                        enrollmentService.cancelEnrollment(eid);
                        System.out.println("[OK] Enrollment CANCELLED.");
                    }
                    case 0 -> back = true;
                    default -> System.out.println("[!] Invalid option.");
                }
            } catch (EntityNotFoundException | InvalidInputException | DuplicateEnrollmentException e) {
                System.out.println("[ERROR] " + e.getMessage());
            }
        }
    }

    // ----------------------------------------------------------------
    // INPUT HELPERS
    // ----------------------------------------------------------------

    /**
     * Reads an integer from console with a prompt.
     * Handles non-numeric input gracefully via try-catch.
     */
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("[!] Please enter a valid number.");
            }
        }
    }

    /**
     * Reads a non-empty string from console.
     */
    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}
