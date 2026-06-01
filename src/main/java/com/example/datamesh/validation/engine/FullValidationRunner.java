package com.example.datamesh.validation.engine;

import com.example.datamesh.validation.ValidationGate;
import com.example.datamesh.validation.ValidationResult;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class FullValidationRunner {

    private final List<ValidationGate> gates;

    public List<ValidationResult> runAll(String payload) {
        List<ValidationResult> all = new ArrayList<>();
        for (ValidationGate gate : gates) {
            all.addAll(gate.validate(payload));
        }
        return all;
    }
}
