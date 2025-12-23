package org.skypro.calculator.exception;

public class ZeroDivisorException extends IllegalArgumentException {
    public ZeroDivisorException() {
    }

    public ZeroDivisorException(String s) {
        super(s);
    }

    public ZeroDivisorException(String message, Throwable cause) {
        super(message, cause);
    }

    public ZeroDivisorException(Throwable cause) {
        super(cause);
    }
}
