package com.example.datamesh.masking;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MaskingRule {
    private String fieldName;
    private boolean allowed;
    private String maskedValue;
}
