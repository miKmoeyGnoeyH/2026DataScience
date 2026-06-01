package com.example.datamesh.validation.engine;

import com.example.datamesh.validation.ValidationGate;
import com.example.datamesh.validation.ValidationResult;
import org.springframework.stereotype.Component;
import java.util.*;
import java.util.regex.Pattern;

@Component
public class PrivacyRuleValidator implements ValidationGate {

    private static final List<Pattern> PHI_PATTERNS = List.of(
            Pattern.compile("\\b\\d{6}[-]\\d{7}\\b"),
            Pattern.compile("\\b[\\w.-]+@[\\w.-]+\\.\\w+\\b"),
            Pattern.compile("\\b\\d{3}[-]\\d{3,4}[-]\\d{4}\\b")
    );

    @Override
    public String getName() {
        return "privacy_rule_validator";
    }

    @Override
    public List<ValidationResult> validate(String payload) {
        List<ValidationResult> results = new ArrayList<>();
        for (Pattern p : PHI_PATTERNS) {
            if (p.matcher(payload).find()) {
                results.add(new ValidationResult(false, getName(),
                        "Payload contains PHI matching: " + p.pattern()));
                return results;
            }
        }
        results.add(new ValidationResult(true, getName(), "No PHI patterns detected"));
        return results;
    }
}
