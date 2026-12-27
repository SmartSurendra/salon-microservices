package com.user_service.Exception;

import com.user_service.ExceptionResponse.ExceptionResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandaler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> getException(Exception ex, WebRequest req){

        ExceptionResponse response= new ExceptionResponse(
        ex.getMessage(),
        req.getDescription(false), LocalDateTime.now());
        return ResponseEntity.ok(response);

 }

}
