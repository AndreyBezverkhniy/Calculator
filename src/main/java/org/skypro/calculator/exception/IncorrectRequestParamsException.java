package org.skypro.calculator.exception;

public class IncorrectRequestParamsException extends RuntimeException {
    public IncorrectRequestParamsException() {
    }

    public IncorrectRequestParamsException(String message) {
        super(message);
    }

    public IncorrectRequestParamsException(String message, Throwable cause) {
        super(message, cause);
    }

    public IncorrectRequestParamsException(Throwable cause) {
        super(cause);
    }

    public IncorrectRequestParamsException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
