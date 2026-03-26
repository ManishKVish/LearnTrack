package com.airtribe.learntrack.entity;

/**
 * Base class representing a person.
 * Demonstrates: inheritance, encapsulation, method overriding.
 */
public class Person {

    protected int id;
    protected String firstName;
    protected String lastName;
    protected String email;

    // Default constructor
    public Person() {}

    // Parameterized constructor
    public Person(int id, String firstName, String lastName, String email) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    /**
     * Returns a display-friendly name.
     * Overridden in subclasses for specialized behavior.
     */
    public String getDisplayName() {
        return firstName + " " + lastName;
    }

    // ---------- Getters & Setters ----------

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return "Person{id=" + id + ", name='" + getDisplayName() + "', email='" + email + "'}";
    }
}
