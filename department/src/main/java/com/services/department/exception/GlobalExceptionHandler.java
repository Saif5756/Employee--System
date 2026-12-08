package com.services.department.exception;

import com.services.department.dto.ErrorResponse;
import lombok.AllArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

@RestControllerAdvice
@AllArgsConstructor
public class GlobalExceptionHandler {


    private final MessageSource messageSource;


    @ExceptionHandler(DepartmentNotFoundException.class)
    public ResponseEntity<?> handleDepartmentNotFoundException(
            DepartmentNotFoundException e,
            Locale locale) {

         ErrorResponse errorResponse = new ErrorResponse();

        String message = messageSource.getMessage(
                "department.not.found",
                null,
                locale
        );

        errorResponse.setMessage(message);
        errorResponse.setStatus(404);
        errorResponse.setLocalDateTime(LocalDateTime.now());

        return ResponseEntity.status(404).body(errorResponse);
    }


    @ExceptionHandler(DepartmentAlreadyExistsException.class)
    public ResponseEntity<?> handleDepartmentAlreadyExistsException(
            DepartmentAlreadyExistsException e,
            Locale locale) {

        ErrorResponse errorResponse = new ErrorResponse();

        String message = messageSource.getMessage(
                "department.already.exists",
                null,
                locale
        );

        errorResponse.setMessage(message);
        errorResponse.setStatus(409);
        errorResponse.setLocalDateTime(LocalDateTime.now());

        return ResponseEntity.status(409).body(errorResponse);
    }


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidationException(
            MethodArgumentNotValidException e,
            Locale locale) {

        ErrorResponse errorResponse = new ErrorResponse();

        Map<String, String> errors = new HashMap<>();

        for (FieldError error : e.getBindingResult().getFieldErrors()) {
            errors.put(
                    error.getField(),
                    error.getDefaultMessage()
            );
        }

        String message = messageSource.getMessage(
                "validation.failed",
                null,
                locale
        );

        errorResponse.setMessage(message);
        errorResponse.setStatus(400);
        errorResponse.setLocalDateTime(LocalDateTime.now());
        errorResponse.setErrors(errors);

        return ResponseEntity.status(400).body(errorResponse);
    }


}
