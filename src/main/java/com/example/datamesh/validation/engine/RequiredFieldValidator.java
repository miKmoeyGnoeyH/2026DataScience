package com.example.datamesh.validation.engine;

import com.example.datamesh.validation.ValidationGate;
import com.example.datamesh.validation.ValidationResult;
import org.springframework.stereotype.Component;
import java.util.*;

@Component
public class RequiredFieldValidator implements ValidationGate {

    @Override
    public String getName() {
        return "required_field_validator";
    }

    @Override
    public List<ValidationResult> validate(String payload) {
        List<ValidationResult> results = new ArrayList<>();
        if (payload == null || payload.isBlank()) {
            results.add(new ValidationResult(false, getName(), "Payload is empty"));
        } else {
            results.add(new ValidationResult(true, getName(), "Payload is present"));
        }
        return results;
    }
}
