package com.example.datamesh.fhir;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FhirObservation {
    private String id;
    private String pseudonymizedPatientId;
    private String observationType;
    private String observationValue;
    private String shiftedDate;
    private String redactedNote;
}
