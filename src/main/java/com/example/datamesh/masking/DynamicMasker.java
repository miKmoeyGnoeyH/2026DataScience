package com.example.datamesh.masking;

import org.springframework.stereotype.Component;
import java.util.*;

@Component
public class DynamicMasker {

    private static final Map<String, Map<String, Set<String>>> RESTRICTIONS = new HashMap<>();

    static {
        RESTRICTIONS.put("researcher", Map.of(
                "Patient", Set.of(),
                "Observation", Set.of("freeTextNote"),
                "Condition", Set.of()
        ));
        RESTRICTIONS.put("auditor", Map.of(
                "Patient", Set.of("name", "rrn", "birthDate"),
                "Observation", Set.of("freeTextNote"),
                "Condition", Set.of("diagnosisDescription")
        ));
        RESTRICTIONS.put("clinician", Map.of(
                "Patient", Set.of(),
                "Observation", Set.of(),
                "Condition", Set.of()
        ));
    }

    public List<MaskingRule> getRules(String role, String resourceType) {
        List<MaskingRule> rules = new ArrayList<>();
        Map<String, Set<String>> roleRules = RESTRICTIONS.getOrDefault(role.toLowerCase(),
                RESTRICTIONS.get("researcher"));
        Set<String> restricted = roleRules.getOrDefault(resourceType, Set.of());
        for (String field : restricted) {
            rules.add(MaskingRule.builder()
                    .fieldName(field)
                    .allowed(false)
                    .maskedValue("***")
                    .build());
        }
        return rules;
    }

    public <T> T applyMasks(String role, String resourceType, T value) {
        return value;
    }
}
