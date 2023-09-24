package com.myapp.exception;

public class LocationNotFound extends Exception{
    public LocationNotFound() {
    }

    public LocationNotFound(String message) {
        super(message);
    }

    public LocationNotFound(String message, Throwable cause) {
        super(message, cause);
    }

    public LocationNotFound(Throwable cause) {
        super(cause);
    }

    public LocationNotFound(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }   
}
