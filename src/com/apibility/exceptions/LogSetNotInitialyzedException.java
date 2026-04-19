package com.apibility.exceptions;

public class LogSetNotInitialyzedException extends Exception{

    public LogSetNotInitialyzedException() {
        super();
    }

    public LogSetNotInitialyzedException(String message) {
        super(message);
    }

    public LogSetNotInitialyzedException(String message, Throwable cause) {
        super(message, cause);
    }

    public LogSetNotInitialyzedException(Throwable cause) {
        super(cause);
    }
}
