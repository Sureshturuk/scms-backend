package com.scms.exception;

/**
 * Thrown when username/password do not match during custom authentication.
 * Mapped to HTTP 401 by the GlobalExceptionHandler.
 */
public class InvalidCredentialsException extends RuntimeException {

    public InvalidCredentialsException(String message) {
        super(message);
    }
}
