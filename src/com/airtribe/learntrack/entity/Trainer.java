package com.airtribe.learntrack.entity;

/**
 * Represents a trainer/instructor.
 * Demonstrates: inheritance from Person, method overriding.
 * (Can be extended further in future iterations)
 */
public class Trainer extends Person {

    private String expertise;
    private boolean active;

    public Trainer() {
        super();
        this.active = true;
    }

    public Trainer(int id, String firstName, String lastName, String email, String expertise) {
        super(id, firstName, lastName, email);
        this.expertise = expertise;
        this.active = true;
    }

    /**
     * Overrides Person.getDisplayName() to include expertise.
     */
    @Override
    public String getDisplayName() {
        return firstName + " " + lastName + " [Expert: " + expertise + "]";
    }

    // ---------- Getters & Setters ----------

    public String getExpertise() { return expertise; }
    public void setExpertise(String expertise) { this.expertise = expertise; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    @Override
    public String toString() {
        return "Trainer{" +
                "id=" + id +
                ", name='" + getDisplayName() + "'" +
                ", email='" + email + "'" +
                ", active=" + active +
                "}";
    }
}
