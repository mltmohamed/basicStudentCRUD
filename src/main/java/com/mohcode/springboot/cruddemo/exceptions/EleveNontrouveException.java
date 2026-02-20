package com.mohcode.springboot.cruddemo.exceptions;

public class EleveNontrouveException extends RuntimeException{
    public EleveNontrouveException(String message) {
        super(message);
    }

    public EleveNontrouveException(String message, Throwable cause) {
        super(message, cause);
    }

    public EleveNontrouveException(Throwable cause) {
        super(cause);
    }
}
