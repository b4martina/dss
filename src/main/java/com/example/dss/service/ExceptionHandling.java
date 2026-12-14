package com.example.dss.service;


import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice

public class ExceptionHandling {

        // Handle invalid measurements and other input errors
        @ExceptionHandler(IllegalArgumentException.class)
        public ResponseEntity<Map<String, Object>> handleBadRequest(
                IllegalArgumentException ex) {

            return createErrorResponse(
                    HttpStatus.BAD_REQUEST,
                    ex.getMessage()
            );
        }

        // Handle missing readings
        @ExceptionHandler(IllegalStateException.class)
        public ResponseEntity<Map<String, Object>> handleNotFound(
                IllegalStateException ex) {

            return createErrorResponse(
                    HttpStatus.NOT_FOUND,
                    ex.getMessage()
            );
        }

        // Handle incorrect JSON requests
        @ExceptionHandler(HttpMessageNotReadableException.class)
        public ResponseEntity<Map<String, Object>> handleInvalidJson(
                HttpMessageNotReadableException ex) {

            return createErrorResponse(
                    HttpStatus.BAD_REQUEST,
                    "Invalid or missing JSON request body."
            );
        }

        // Handle database errors
        @ExceptionHandler(DataAccessException.class)
        public ResponseEntity<Map<String, Object>> handleDatabaseError(
                DataAccessException ex) {

            return createErrorResponse(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "A database error occurred."
            );
        }

        // Handle unexpected errors
        @ExceptionHandler(Exception.class)
        public ResponseEntity<Map<String, Object>> handleGeneralError(
                Exception ex) {

            return createErrorResponse(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "An unexpected server error occurred."
            );
        }

        // Create a consistent JSON error response
        private ResponseEntity<Map<String, Object>> createErrorResponse(
                HttpStatus status, String message) {

            Map<String, Object> error = new LinkedHashMap<>();

            error.put("status", status.value());
            error.put("error", status.getReasonPhrase());
            error.put("message", message);
            error.put("timestamp", LocalDateTime.now().toString());

            return ResponseEntity.status(status).body(error);
        }
    }
