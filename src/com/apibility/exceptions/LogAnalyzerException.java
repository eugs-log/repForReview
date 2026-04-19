package com.apibility.exceptions;

public class LogAnalyzerException extends Exception{

    public LogAnalyzerException() {
        super();
    }

    public LogAnalyzerException(String message) {
        super(message);
    }

    public LogAnalyzerException(String message, Throwable cause) {
        super(message, cause);
    }

    public LogAnalyzerException(Throwable cause) {
        super(cause);
    }

    protected LogAnalyzerException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
