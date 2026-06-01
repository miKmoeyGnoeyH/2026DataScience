package com.example.datamesh.fhir;

import lombok.*;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FhirBundle {
    private String resourceType;
    private String type;
    private int total;
    private List<?> entry;
}
