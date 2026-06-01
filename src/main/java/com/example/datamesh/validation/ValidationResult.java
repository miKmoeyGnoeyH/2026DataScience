package com.example.datamesh.validation;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ValidationResult {
    private boolean valid;
    private String ruleName;
    private String message;
}
