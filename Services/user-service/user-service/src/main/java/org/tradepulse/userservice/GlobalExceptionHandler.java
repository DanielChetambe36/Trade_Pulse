package org.tradepulse.userservice;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {
    /* Bad Request */
    @ExceptionHandler( BadRequestException.class )
    public ResponseEntity<ErrorResponse>
    handleBadRequest( BadRequestException exception, HttpServletRequest request ) {
        return buildResponse(
                HttpStatus.BAD_REQUEST,
                "Bad Request",
                exception.getMessage(),
                request.getRequestURI()
        );
    }

    /* Unauthorized */
    @ExceptionHandler( UnauthorizedException.class )
    public ResponseEntity<ErrorResponse>
    handleUnauthorized( UnauthorizedException exception, HttpServletRequest request ) {
        return buildResponse(
                HttpStatus.UNAUTHORIZED,
                "Unauthorized",
                exception.getMessage(),
                request.getRequestURI()
        );
    }

    /* Not Found */
    @ExceptionHandler( ResourceNotFoundException.class )
    public ResponseEntity<ErrorResponse>
    handleNotFound( ResourceNotFoundException exception, HttpServletRequest request ) {
        return buildResponse(
                HttpStatus.NOT_FOUND,
                "Not Found",
                exception.getMessage(),
                request.getRequestURI()
        );
    }

    /* Generic Runtime Exception */
    @ExceptionHandler( RuntimeException.class )
    public ResponseEntity<ErrorResponse>
    handleRuntimeException( RuntimeException exception, HttpServletRequest request ) {
        return buildResponse(
                HttpStatus.BAD_REQUEST,
                "Bad Request",
                exception.getMessage(),
                request.getRequestURI()
        );
    }

    /* Generic Exception */
    @ExceptionHandler( Exception.class )
    public ResponseEntity<ErrorResponse>
    handleGenericException( Exception exception, HttpServletRequest request ) {
        return buildResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Internal Server Error",
                "An unexpected error occurred",
                request.getRequestURI()
        );
    }

    /* Build Response */
    private ResponseEntity<ErrorResponse>
    buildResponse( HttpStatus status, String error, String message, String path ) {
        ErrorResponse response = ErrorResponse.builder()
                .timestamp( LocalDateTime.now() )
                .status( status.value() )
                .error( error )
                .message( message )
                .path(  path )
                .build();

        return ResponseEntity.status(status).body(response);
    }
}
