package com.airtribe.learntrack.entity;

/**
 * Represents a student in the system.
 * Demonstrates: inheritance from Person, constructor overloading, encapsulation.
 */
public class Student extends Person {

    private String batch;
    private boolean active;

    // Default constructor
    public Student() {
        super();
        this.active = true;
    }

    // Constructor overload 1 — without email
    public Student(int id, String firstName, String lastName, String batch) {
        super(id, firstName, lastName, null);
        this.batch = batch;
        this.active = true;
    }

    // Constructor overload 2 — with email (full details)
    public Student(int id, String firstName, String lastName, String email, String batch) {
        super(id, firstName, lastName, email);
        this.batch = batch;
        this.active = true;
    }

    /**
     * Overrides Person.getDisplayName() to include batch info.
     */
    @Override
    public String getDisplayName() {
        return firstName + " " + lastName + " [Batch: " + batch + "]";
    }

    // ---------- Getters & Setters ----------

    public String getBatch() { return batch; }
    public void setBatch(String batch) { this.batch = batch; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + getDisplayName() + "'" +
                ", email='" + (email != null ? email : "N/A") + "'" +
                ", active=" + active +
                "}";
    }
}
