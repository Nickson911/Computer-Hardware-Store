package org.example.compute_hardware_store.exception;

/**
 * Exception indicating an invalid client request (validation/business rule error).
 */
public class BadProductRequestException extends RuntimeException {

    /**
     * Creates an exception with an error description.
     *
     * @param message reason description
     */
    public BadProductRequestException(String message) {
        super(message);
    }
}
