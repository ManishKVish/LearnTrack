package com.airtribe.learntrack.exception;

/**
 * Thrown when a requested entity (Student, Course, Enrollment) is not found.
 * Demonstrates: custom exception creation, extending RuntimeException.
 */
public class EntityNotFoundException extends RuntimeException {

    private final String entityType;
    private final int entityId;

    public EntityNotFoundException(String entityType, int entityId) {
        super(entityType + " with ID " + entityId + " not found.");
        this.entityType = entityType;
        this.entityId = entityId;
    }

    public String getEntityType() { return entityType; }
    public int getEntityId() { return entityId; }
}
