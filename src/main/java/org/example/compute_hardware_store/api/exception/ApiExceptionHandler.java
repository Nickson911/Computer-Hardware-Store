package org.example.compute_hardware_store.api.exception;

import lombok.extern.slf4j.Slf4j;
import org.example.compute_hardware_store.exception.BadProductRequestException;
import org.example.compute_hardware_store.exception.DuplicateSerialNumberException;
import org.example.compute_hardware_store.exception.ProductNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Global exception handler for the REST API.
 */
@RestControllerAdvice
@Slf4j
public class ApiExceptionHandler {

    /**
     * Handles the case when a product is not found.
     *
     * @param ex "not found" exception
     * @return error body with HTTP 404
     */
    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleNotFound(ProductNotFoundException ex) {
        log.warn("NOT_FOUND: id={}, message={}", ex.getId(), ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(error("NOT_FOUND", ex.getMessage()));
    }

    /**
     * Handles validation errors and malformed requests.
     *
     * @param ex exception
     * @return error body with HTTP 400
     */
    @ExceptionHandler({BadProductRequestException.class, MethodArgumentNotValidException.class})
    public ResponseEntity<Map<String, Object>> handleBadRequest(Exception ex) {
        log.warn("BAD_REQUEST: message={}", ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(error("BAD_REQUEST", ex.getMessage()));
    }

    /**
     * Handles data conflicts (for example, a duplicate serial number).
     *
     * @param ex exception
     * @return error body with HTTP 409
     */
    @ExceptionHandler({DuplicateSerialNumberException.class, DataIntegrityViolationException.class})
    public ResponseEntity<Map<String, Object>> handleConflict(Exception ex) {
        log.warn("CONFLICT: message={}", ex.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(error("CONFLICT", ex.getMessage()));
    }

    private static Map<String, Object> error(String code, String message) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("code", code);
        body.put("message", message);
        return body;
    }
}
