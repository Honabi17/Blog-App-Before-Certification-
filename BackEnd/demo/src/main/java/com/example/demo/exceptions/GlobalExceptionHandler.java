package com.example.demo.exceptions;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    public ErrorResponse buildError(String message, HttpStatus status, String path){
        return new ErrorResponse(
                message,
                status.value(),
                LocalDateTime.now(),
                path
        );
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ErrorResponse> handleBadRequest(
            BadRequestException ex,
            HttpServletRequest request){

        return ResponseEntity
                .badRequest()
                .body(
                        buildError(
                            ex.getMessage(),
                            HttpStatus.BAD_REQUEST,
                            request.getRequestURI()
                        )
                );
    }

    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ErrorResponse> handleConflictException(
            ConflictException ex,
            HttpServletRequest request){

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(
                        buildError(
                                ex.getMessage(),
                                HttpStatus.CONFLICT,
                                request.getRequestURI()
                        )
                );
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFoundException(
            ResourceNotFoundException ex,
            HttpServletRequest request){

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(
                        buildError(
                                ex.getMessage(),
                                HttpStatus.NOT_FOUND,
                                request.getRequestURI()
                        )
                );
    }

    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<ErrorResponse> handleUnauthorizedException(
            UnauthorizedException ex,
            HttpServletRequest request){

        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(
                        buildError(
                                ex.getMessage(),
                                HttpStatus.UNAUTHORIZED,
                                request.getRequestURI()
                        )
                );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneric(
            Exception ex,
            HttpServletRequest request){

        return ResponseEntity
                .internalServerError()
                .body(
                        buildError(
                                ex.getMessage(),
                                HttpStatus.INTERNAL_SERVER_ERROR,
                                request.getRequestURI()
                        )
                );
    }
}
