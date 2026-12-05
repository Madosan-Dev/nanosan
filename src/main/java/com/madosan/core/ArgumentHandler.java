package com.madosan.core;

import com.madosan.exceptions.InvalidArgumentException;

public class ArgumentHandler {

    public void run(String[] args) {
        validate(args);
    }

    private void validate(String[] args) {
        if (args.length > 1) {
            throw new InvalidArgumentException();
        }
    }
}
