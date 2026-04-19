package com.apibility.ui.wizard;

public class WizardValidationException extends Exception{

    public WizardValidationException() {
        super();
    }

    public WizardValidationException(String message) {
        super(message);
    }

    public WizardValidationException(String message, Throwable cause) {
        super(message, cause);
    }

    public WizardValidationException(Throwable cause) {
        super(cause);
    }

    protected WizardValidationException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
