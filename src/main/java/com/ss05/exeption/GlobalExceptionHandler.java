package com.ss05.exeption;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(
            GenieException.class
    )
    public ResponseEntity<?> handleGenieException(
            GenieException ex){

        Map<String,String> error=
                new HashMap<>();

        error.put(
                "message",
                ex.getMessage()
        );

        return ResponseEntity
                .status(
                        HttpStatus.FORBIDDEN
                )
                .body(error);

    }


    @ExceptionHandler(
            MethodArgumentNotValidException.class
    )
    public ResponseEntity<?> validationError(
            MethodArgumentNotValidException ex){

        Map<String,String> error=
                new HashMap<>();

        error.put(
                "message",
                ex.getBindingResult()
                        .getFieldError()
                        .getDefaultMessage()
        );

        return ResponseEntity
                .status(
                        HttpStatus.BAD_REQUEST
                )
                .body(error);

    }

}
