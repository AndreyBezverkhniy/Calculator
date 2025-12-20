package org.skypro.calculator.exception;

public class ZeroDivisorException extends RuntimeException{
    public ZeroDivisorException() {
    }

    public ZeroDivisorException(String message) {
        super(message);
    }

    public ZeroDivisorException(String message, Throwable cause) {
        super(message, cause);
    }

    public ZeroDivisorException(Throwable cause) {
        super(cause);
    }

    public ZeroDivisorException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
