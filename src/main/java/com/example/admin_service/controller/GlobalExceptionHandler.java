package com.example.admin_service.controller;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.server.ResponseStatusException;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String, String>> handleResponseStatusException(ResponseStatusException ex) {
        Map<String, String> body = new LinkedHashMap<>();
        String message = ex.getReason() != null ? ex.getReason() : ex.getStatusCode().toString();
        body.put("error", message);
        return ResponseEntity.status(ex.getStatusCode()).body(body);
    }
}
