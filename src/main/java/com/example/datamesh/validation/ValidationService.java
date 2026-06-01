package com.example.datamesh.validation;

import com.example.datamesh.validation.engine.FullValidationRunner;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ValidationService {

    private final FullValidationRunner validationRunner;

    public List<ValidationResult> validateRawPayload(String payload) {
        return validationRunner.runAll(payload);
    }
}
