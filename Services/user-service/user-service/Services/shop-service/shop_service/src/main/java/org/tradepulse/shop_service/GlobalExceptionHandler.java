package org.tradepulse.shop_service;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)

    public ResponseEntity<ErrorResponse> handleNotFound(

            ResourceNotFoundException ex,

            HttpServletRequest request){

        return ResponseEntity.status(HttpStatus.NOT_FOUND)

                .body(

                        ErrorResponse.builder()

                                .timestamp(LocalDateTime.now())

                                .status(404)

                                .error("Not Found")

                                .message(ex.getMessage())

                                .path(request.getRequestURI())

                                .build()

                );

    }

    @ExceptionHandler(ResourceAlreadyExistsException.class)

    public ResponseEntity<ErrorResponse> handleDuplicate(

            ResourceAlreadyExistsException ex,

            HttpServletRequest request){

        return ResponseEntity.status(HttpStatus.CONFLICT)

                .body(

                        ErrorResponse.builder()

                                .timestamp(LocalDateTime.now())

                                .status(409)

                                .error("Conflict")

                                .message(ex.getMessage())

                                .path(request.getRequestURI())

                                .build()

                );

    }

    @ExceptionHandler(MethodArgumentNotValidException.class)

    public ResponseEntity<ErrorResponse> validation(

            MethodArgumentNotValidException ex,

            HttpServletRequest request){

        List<String> errors =

                ex.getBindingResult()

                        .getFieldErrors()

                        .stream()

                        .map(FieldError::getDefaultMessage)

                        .toList();

        return ResponseEntity.badRequest()

                .body(

                        ErrorResponse.builder()

                                .timestamp(LocalDateTime.now())

                                .status(400)

                                .error("Validation Failed")

                                .message("Request validation failed.")

                                .details(errors)

                                .path(request.getRequestURI())

                                .build()

                );

    }

    @ExceptionHandler(Exception.class)

    public ResponseEntity<ErrorResponse> handleAny(

            Exception ex,

            HttpServletRequest request){

        return ResponseEntity.internalServerError()

                .body(

                        ErrorResponse.builder()

                                .timestamp(LocalDateTime.now())

                                .status(500)

                                .error("Internal Server Error")

                                .message(ex.getMessage())

                                .path(request.getRequestURI())

                                .build()

                );

    }
}