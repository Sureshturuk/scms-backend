package com.scms.exception;

/**
 * Thrown when an unexpected database-layer failure occurs. Mapped to
 * HTTP 500 by the GlobalExceptionHandler. Keeps low-level JDBC/Hibernate
 * detail out of the response body while still logging it server-side.
 */
public class DatabaseOperationException extends RuntimeException {

    public DatabaseOperationException(String message, Throwable cause) {
        super(message, cause);
    }
}
