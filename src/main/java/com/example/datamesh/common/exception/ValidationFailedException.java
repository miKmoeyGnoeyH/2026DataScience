package com.example.datamesh.common.exception;

import java.util.List;

public class ValidationFailedException extends RuntimeException {
    private final List<String> errors;

    public ValidationFailedException(List<String> errors) {
        super("Validation failed with " + errors.size() + " error(s)");
        this.errors = errors;
    }

    public List<String> getErrors() {
        return errors;
    }
}
