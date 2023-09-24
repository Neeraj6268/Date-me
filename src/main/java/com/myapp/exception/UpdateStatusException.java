package com.myapp.exception;

public class UpdateStatusException extends Exception{
    public UpdateStatusException() {
    }

    public UpdateStatusException(String message) {
        super(message);
    }

    public UpdateStatusException(String message, Throwable cause) {
        super(message, cause);
    }

    public UpdateStatusException(Throwable cause) {
        super(cause);
    }

    public UpdateStatusException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    } 
}
