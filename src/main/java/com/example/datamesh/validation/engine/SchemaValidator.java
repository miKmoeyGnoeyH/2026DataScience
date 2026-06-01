package com.example.datamesh.validation.engine;

import com.example.datamesh.validation.ValidationGate;
import com.example.datamesh.validation.ValidationResult;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import java.util.*;

@Component
@RequiredArgsConstructor
public class SchemaValidator implements ValidationGate {

    private final ObjectMapper objectMapper;

    private static final Set<String> REQUIRED_RAW_FIELDS = Set.of(
            "patient_id", "name", "rrn", "gender", "birth_date"
    );

    @Override
    public String getName() {
        return "schema_validator";
    }

    @Override
    public List<ValidationResult> validate(String payload) {
        List<ValidationResult> results = new ArrayList<>();
        try {
            @SuppressWarnings("unchecked")
            Map<String, Object> data = objectMapper.readValue(payload, Map.class);
            for (String field : REQUIRED_RAW_FIELDS) {
                if (data.get(field) == null || data.get(field).toString().isBlank()) {
                    results.add(new ValidationResult(false, getName(),
                            "Missing required field: " + field));
                }
            }
            if (results.isEmpty()) {
                results.add(new ValidationResult(true, getName(), "Schema validation passed"));
            }
        } catch (Exception e) {
            results.add(new ValidationResult(false, getName(),
                    "Invalid JSON payload: " + e.getMessage()));
        }
        return results;
    }
}
