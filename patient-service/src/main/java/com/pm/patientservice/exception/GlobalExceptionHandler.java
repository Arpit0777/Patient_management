package com.pm.patientservice.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> handleValidationException(MethodArgumentNotValidException err){
        Map<String,String> errors = new HashMap<>();
        err.getBindingResult().getFieldErrors().forEach(error -> errors.put(error.getField(),error.getDefaultMessage()));
        return ResponseEntity.badRequest().body(errors);

    }

    @ExceptionHandler(EmaiilValidationException.class)
    public ResponseEntity<Map<String,String>> handleEmailValidation(EmaiilValidationException ex){
        Map<String,String> error = new HashMap<>();
        error.put("Message",ex.getMessage());
        return ResponseEntity.badRequest().body(error);
    }

}
