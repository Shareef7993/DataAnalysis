package com.automotive.ai.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleAll(Exception e) {
        log.error("[API] Unhandled exception", e);
        return ResponseEntity.internalServerError().body(Map.of(
            "success", false,
            "error", e.getMessage() != null ? e.getMessage() : "Internal server error"
        ));
    }
}
