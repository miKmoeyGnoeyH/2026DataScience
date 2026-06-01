package com.example.datamesh.validation;

import java.util.List;

public interface ValidationGate {
    String getName();
    List<ValidationResult> validate(String payload);
}
