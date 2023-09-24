package com.myapp.exception;

public class WaitingListException extends Exception{
    public WaitingListException() {
    }

    public WaitingListException(String message) {
        super(message);
    }

    public WaitingListException(String message, Throwable cause) {
        super(message, cause);
    }

    public WaitingListException(Throwable cause) {
        super(cause);
    }

    public WaitingListException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
