package com.example.datamesh.fhir;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FhirPatient {
    private String id;
    private String pseudonymizedId;
    private String gender;
    private String ageGroup;
    private String shiftedBirthDate;
}
