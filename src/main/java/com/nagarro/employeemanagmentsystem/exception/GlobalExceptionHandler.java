package com.nagarro.employeemanagmentsystem.exception;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(
            EmployeeNotFoundException.class
    )
    public ResponseEntity<ErrorResponse>
    handleEmployeeNotFound(
            EmployeeNotFoundException ex,
            HttpServletRequest request
    ) {

        ErrorResponse response =
                ErrorResponse.builder()
                        .timestamp(
                                LocalDateTime.now()
                        )
                        .status(
                                HttpStatus.NOT_FOUND.value()
                        )
                        .error(
                                "Employee Not Found"
                        )
                        .message(
                                ex.getMessage()
                        )
                        .path(
                                request.getRequestURI()
                        )
                        .build();

        return ResponseEntity
                .status(
                        HttpStatus.NOT_FOUND
                )
                .body(response);
    }

    @ExceptionHandler(
            EmployeeAlreadyExistException.class
    )
    public ResponseEntity<ErrorResponse>
    handleEmployeeAlreadyExists(
            EmployeeAlreadyExistException ex,
            HttpServletRequest request
    ) {

        ErrorResponse response =
                ErrorResponse.builder()
                        .timestamp(
                                LocalDateTime.now()
                        )
                        .status(
                                HttpStatus.CONFLICT.value()
                        )
                        .error(
                                "Employee Already Exists"
                        )
                        .message(
                                ex.getMessage()
                        )
                        .path(
                                request.getRequestURI()
                        )
                        .build();

        return ResponseEntity
                .status(
                        HttpStatus.CONFLICT
                )
                .body(response);
    }


    @ExceptionHandler(
            MethodArgumentNotValidException.class
    )
    public ResponseEntity<ErrorResponse>
    handleValidation(
            MethodArgumentNotValidException ex,
            HttpServletRequest request
    ) {

        Map<String, String> errors =
                new HashMap<>();

        ex.getBindingResult()
                .getFieldErrors()
                .forEach(error ->
                        errors.put(
                                error.getField(),
                                error.getDefaultMessage()
                        ));

        ErrorResponse response =
                ErrorResponse.builder()
                        .timestamp(
                                LocalDateTime.now()
                        )
                        .status(400)
                        .error(
                                "Validation Failed"
                        )
                        .message(
                                "Input validation error"
                        )
                        .path(
                                request.getRequestURI()
                        )
                        .errors(
                                errors
                        )
                        .build();

        return ResponseEntity
                .badRequest()
                .body(response);
    }

}