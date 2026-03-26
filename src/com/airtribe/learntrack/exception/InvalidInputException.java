package com.airtribe.learntrack.exception;

/**
 * Thrown when input provided by the user is invalid or missing.
 * Demonstrates: custom exceptions for domain-specific error handling.
 */
public class InvalidInputException extends RuntimeException {

    public InvalidInputException(String message) {
        super(message);
    }
}
