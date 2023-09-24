package com.myapp.exception;

public class SignupException extends Exception{
    public SignupException() {
    }

    public SignupException(String message) {
        super(message);
    }

    public SignupException(String message, Throwable cause) {
        super(message, cause);
    }

    public SignupException(Throwable cause) {
        super(cause);
    }

    public SignupException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
