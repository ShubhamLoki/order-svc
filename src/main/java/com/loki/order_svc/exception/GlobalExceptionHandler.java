package com.loki.order_svc.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.loki.order_svc.records.GlobalError;

@RestControllerAdvice 
public class GlobalExceptionHandler  {
    
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<GlobalError> handleGenericException(Exception ex) {

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new GlobalError(500, "Something went wrong"));
    }

}
