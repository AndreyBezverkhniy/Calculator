package org.skypro.calculator.exception;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class MyExceptionHandler {
    @ExceptionHandler(ZeroDivisorException.class)
    public void ZeroDivisorException(ZeroDivisorException e) {
        System.out.println("ZeroDivisorException catched");
    }
}
