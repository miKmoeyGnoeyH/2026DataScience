package com.example.datamesh.deid.engine;

import org.springframework.stereotype.Component;
import java.util.regex.Pattern;

@Component
public class TextRedactor {

    private static final Pattern[] PHI_PATTERNS = {
            Pattern.compile("\\b\\d{6}[-]\\d{7}\\b"),       // RRN
            Pattern.compile("\\b\\d{3}[-]\\d{3,4}[-]\\d{4}\\b"), // Phone
            Pattern.compile("\\b[\\w.-]+@[\\w.-]+\\.\\w+\\b"),   // Email
            Pattern.compile("\\b\\d{3}[-]\\d{2}[-]\\d{4}\\b"),   // SSN
    };

    private static final String[] REPLACEMENTS = {
            "[RRN REDACTED]",
            "[PHONE REDACTED]",
            "[EMAIL REDACTED]",
            "[SSN REDACTED]",
    };

    public String redact(String text) {
        if (text == null || text.isBlank()) return text;
        String result = text;
        for (int i = 0; i < PHI_PATTERNS.length; i++) {
            result = PHI_PATTERNS[i].matcher(result).replaceAll(REPLACEMENTS[i]);
        }
        return result;
    }
}
