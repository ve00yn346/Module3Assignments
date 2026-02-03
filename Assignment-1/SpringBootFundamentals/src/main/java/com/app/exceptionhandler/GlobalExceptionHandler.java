package com.app.exceptionhandler;



import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import  com.app.exception.InvalidNameException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InvalidNameException.class)
    public String handleInvalidName(InvalidNameException ex) {
        return ex.getMessage();
    }
}
