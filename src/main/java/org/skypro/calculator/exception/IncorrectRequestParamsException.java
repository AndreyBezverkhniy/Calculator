package org.skypro.calculator.exception;

public class IncorrectRequestParamsException extends IllegalArgumentException {
    public IncorrectRequestParamsException() {
    }

    public IncorrectRequestParamsException(String s) {
        super(s);
    }

    public IncorrectRequestParamsException(String message, Throwable cause) {
        super(message, cause);
    }

    public IncorrectRequestParamsException(Throwable cause) {
        super(cause);
    }
}
