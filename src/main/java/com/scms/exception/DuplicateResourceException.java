package com.scms.exception;

/**
 * Thrown when attempting to create/update a resource in a way that violates
 * a uniqueness constraint (duplicate Student ID, email, mobile, course code).
 * Mapped to HTTP 409 by the GlobalExceptionHandler.
 */
public class DuplicateResourceException extends RuntimeException {

    public DuplicateResourceException(String message) {
        super(message);
    }

    public DuplicateResourceException(String resourceName, String fieldName, Object fieldValue) {
        super(String.format("%s already exists with %s : '%s'", resourceName, fieldName, fieldValue));
    }
}
