package com.bfsi.mandate_service.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;
import java.util.TreeMap;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,Object>> handleValidationException(MethodArgumentNotValidException ex) {

        Map<String,String> errors = new TreeMap<>();

        ex.getBindingResult().getFieldErrors().forEach((error) -> {
            errors.put(error.getField(), error.getDefaultMessage());
        });

        Map<String,Object> response = Map.of(
                "status", HttpStatus.BAD_REQUEST.value(),
                "message", "Validation Failed",
                "errors", errors);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);

    }
}
