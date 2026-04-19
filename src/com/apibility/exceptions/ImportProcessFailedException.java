package com.apibility.exceptions;

public class ImportProcessFailedException extends Exception{
    public ImportProcessFailedException() {
        super();
    }

    public ImportProcessFailedException(String message) {
        super(message);
    }

    public ImportProcessFailedException(String message, Throwable cause) {
        super(message, cause);
    }

    public ImportProcessFailedException(Throwable cause) {
        super(cause);
    }

    protected ImportProcessFailedException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
