package com.documind.common;

import java.util.Map;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.resource.NoResourceFoundException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

/** Return consistent JSON errors so clients can explain failed requests. */
@RestControllerAdvice
public class GlobalExceptionHandler {
    /** Explain a rejected request. */
    @ExceptionHandler(ResponseStatusException.class)
    ResponseEntity<?> status(ResponseStatusException ex) {
        // 1. Keep the status selected by the service.
        return error(ex.getStatusCode().value(), ex.getReason());
    }

    /** Identify the invalid field. */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    ResponseEntity<?> validation(MethodArgumentNotValidException ex) {
        // 1. Read the first validation error.
        var field = ex.getBindingResult().getFieldError();
        return error(400, field == null ? "Invalid request" : "Invalid " + field.getField());
    }

    /** Handle unreadable requests. */
    @ExceptionHandler({HttpMessageNotReadableException.class, MethodArgumentTypeMismatchException.class,
            org.springframework.web.method.annotation.HandlerMethodValidationException.class})
    ResponseEntity<?> malformed() {
        // 1. Return a safe message without parser details.
        return error(400, "Invalid request");
    }

    /** Handle duplicate database values. */
    @ExceptionHandler({DataIntegrityViolationException.class, org.springframework.dao.OptimisticLockingFailureException.class})
    ResponseEntity<?> conflict() {
        // 1. Report a conflict without exposing database details.
        return error(409, "Record conflicts with existing data");
    }

    /** Report a missing record. */
    @ExceptionHandler(NoResourceFoundException.class)
    ResponseEntity<?> missing() {
        // 1. Use HTTP 404 for an unknown ID.
        return error(404, "Resource not found");
    }

    /** Build the shared error body. */
    private ResponseEntity<?> error(int status, String message) {
        // 1. Put the status and message in one JSON object.
        return ResponseEntity.status(status).body(Map.of("status", status, "message", message));
    }
}
