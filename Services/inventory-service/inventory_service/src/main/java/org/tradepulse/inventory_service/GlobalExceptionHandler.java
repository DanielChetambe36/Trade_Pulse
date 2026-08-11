package org.tradepulse.inventory_service;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.tradepulse.inventory_service.ErrorResponse;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private ResponseEntity<ErrorResponse> build(
            HttpStatus status,
            String message,
            HttpServletRequest request
    ) {

        return ResponseEntity.status(status)

                .body(

                        ErrorResponse.builder()

                                .timestamp(LocalDateTime.now())

                                .status(status.value())

                                .error(status.getReasonPhrase())

                                .message(message)

                                .path(request.getRequestURI())

                                .build()
                );
    }

    @ExceptionHandler(InventoryNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleInventoryNotFound(

            InventoryNotFoundException ex,

            HttpServletRequest request) {

        return build(HttpStatus.NOT_FOUND,

                ex.getMessage(),

                request);
    }

    @ExceptionHandler(DuplicateInventoryException.class)
    public ResponseEntity<ErrorResponse> handleDuplicate(

            DuplicateInventoryException ex,

            HttpServletRequest request) {

        return build(HttpStatus.CONFLICT,

                ex.getMessage(),

                request);
    }

    @ExceptionHandler(InsufficientStockException.class)
    public ResponseEntity<ErrorResponse> handleStock(

            InsufficientStockException ex,

            HttpServletRequest request) {

        return build(HttpStatus.BAD_REQUEST,

                ex.getMessage(),

                request);
    }

    @ExceptionHandler(InvalidStockOperationException.class)
    public ResponseEntity<ErrorResponse> handleOperation(

            InvalidStockOperationException ex,

            HttpServletRequest request) {

        return build(HttpStatus.BAD_REQUEST,

                ex.getMessage(),

                request);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidation(

            MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();

        for (FieldError error : ex.getBindingResult().getFieldErrors()) {

            errors.put(error.getField(), error.getDefaultMessage());
        }

        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneral(

            Exception ex,

            HttpServletRequest request) {

        return build(HttpStatus.INTERNAL_SERVER_ERROR,

                ex.getMessage(),

                request);
    }
}
