package com.rb.crisp.exception;

public class FatalException extends Exception {

    public FatalException(String message) {
        super(message);
    }

    public FatalException(String message, Exception cause) {
        super(message, cause);
    }
}
