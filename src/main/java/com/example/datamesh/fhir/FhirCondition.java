package com.example.datamesh.fhir;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FhirCondition {
    private String id;
    private String pseudonymizedPatientId;
    private String diagnosisCode;
    private String diagnosisDescription;
    private String shiftedDate;
}
