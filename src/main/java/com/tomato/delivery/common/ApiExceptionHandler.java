package com.tomato.delivery.common;

import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.bind.MissingRequestHeaderException;

import java.time.Instant;
import java.util.Map;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler({
            IllegalArgumentException.class,
            IllegalStateException.class
    })
    ResponseEntity<?> badRequest(RuntimeException ex) {
        return ResponseEntity.badRequest().body(
                Map.of(
                        "timestamp", Instant.now(),
                        "error", "BAD_REQUEST",
                        "message", ex.getMessage()
                )
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    ResponseEntity<?> validation(MethodArgumentNotValidException ex) {
        return ResponseEntity.badRequest().body(
                Map.of(
                        "timestamp", Instant.now(),
                        "error", "VALIDATION_ERROR",
                        "message", "Request validation failed"
                )
        );
    }

    // Handles invalid JSON and invalid UUID values
    @ExceptionHandler(HttpMessageNotReadableException.class)
    ResponseEntity<?> invalidBody(HttpMessageNotReadableException ex) {
        return ResponseEntity.badRequest().body(
                Map.of(
                        "timestamp", Instant.now(),
                        "error", "INVALID_REQUEST_BODY",
                        "message", "Invalid JSON or incorrect data format"
                )
        );
    }

    // Handles missing required headers
    @ExceptionHandler(MissingRequestHeaderException.class)
    ResponseEntity<?> missingHeader(MissingRequestHeaderException ex) {
        return ResponseEntity.badRequest().body(
                Map.of(
                        "timestamp", Instant.now(),
                        "error", "MISSING_HEADER",
                        "message", "Required header is missing: " + ex.getHeaderName()
                )
        );
    }

    // Handles invalid UUIDs in URL parameters
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    ResponseEntity<?> invalidParameter(MethodArgumentTypeMismatchException ex) {
        return ResponseEntity.badRequest().body(
                Map.of(
                        "timestamp", Instant.now(),
                        "error", "INVALID_PARAMETER",
                        "message", "Invalid parameter format"
                )
        );
    }

    @ExceptionHandler(Exception.class)
    ResponseEntity<?> unexpected(Exception ex) {
        ex.printStackTrace();

        return ResponseEntity.status(500).body(
                Map.of(
                        "timestamp", Instant.now(),
                        "error", "INTERNAL_ERROR",
                        "message", "An unexpected error occurred"
                )
        );
    }
}