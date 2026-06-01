package com.example.datamesh;

import com.example.datamesh.validation.*;
import com.example.datamesh.validation.engine.FullValidationRunner;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ValidationServiceTest extends AbstractIntegrationTest {

    @Autowired
    private FullValidationRunner fullValidationRunner;

    @Test
    void shouldPassValidPayload() {
        String payload = "{\"patient_id\":\"P001\",\"name\":\"John\",\"rrn\":\"900101-1234567\",\"gender\":\"M\",\"birth_date\":\"1990-01-01\"}";
        List<ValidationResult> results = fullValidationRunner.runAll(payload);
        assertTrue(results.stream().allMatch(r -> r.isValid() || !r.getRuleName().equals("privacy_rule_validator")));
    }

    @Test
    void shouldFailInvalidPayload() {
        String payload = "{}";
        List<ValidationResult> results = fullValidationRunner.runAll(payload);
        assertTrue(results.stream().anyMatch(r -> !r.isValid()));
    }

    @Test
    void shouldDetectPhiInPayload() {
        String payload = "{\"note\":\"Contact: test@email.com\"}";
        List<ValidationResult> results = fullValidationRunner.runAll(payload);
        assertTrue(results.stream().anyMatch(r -> !r.isValid() && r.getRuleName().equals("privacy_rule_validator")));
    }
}
