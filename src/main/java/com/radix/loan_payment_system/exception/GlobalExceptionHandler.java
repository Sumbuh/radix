package com.radix.loan_payment_system.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.List;
import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(LoanNotFoundException.class)
    public ResponseEntity<ApiError> handleLoanNotFound(LoanNotFoundException ex) {

        ApiError error = new ApiError(ex.getMessage(), 404);

        return ResponseEntity.status(404).body(error);
    }

    @ExceptionHandler(OverPaymentException.class)
    public ResponseEntity<ApiError> handleOverPayment(OverPaymentException ex) {

        ApiError error = new ApiError(ex.getMessage(), 400);

        return ResponseEntity.badRequest().body(error);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationErrorResponse> handleValidationErrors(
            MethodArgumentNotValidException ex) {

        List<String> errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.toList());

        ValidationErrorResponse response = new ValidationErrorResponse(
                "Validation failed",
                400,
                errors
        );

        return ResponseEntity.badRequest().body(response);
    }
}
