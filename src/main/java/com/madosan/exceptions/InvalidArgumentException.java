package com.madosan.exceptions;

public class InvalidArgumentException extends RuntimeException {
    public InvalidArgumentException() {
        super("nanosan: too much arguments! InvalidArgumentException");
    }

    public InvalidArgumentException(String message) {
        super(message);
    }

}
