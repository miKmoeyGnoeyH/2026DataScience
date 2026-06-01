package com.example.datamesh.fhir;

import com.example.datamesh.deid.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FhirQueryService {

    private final DeidService deidService;

    public FhirBundle queryPatients(String policyProfile) {
        List<DeidPatient> patients = deidService.getDeidentifiedPatients(policyProfile);
        List<FhirPatient> entries = patients.stream()
                .map(p -> FhirPatient.builder()
                        .id(p.getDeidPatientId().toString())
                        .pseudonymizedId(p.getPseudonymizedId())
                        .gender(p.getGender())
                        .ageGroup(p.getAgeGroup())
                        .shiftedBirthDate(p.getShiftedBirthDate() != null ? p.getShiftedBirthDate().toString() : null)
                        .build())
                .collect(Collectors.toList());

        return FhirBundle.builder()
                .resourceType("Bundle")
                .type("searchset")
                .total(entries.size())
                .entry(entries)
                .build();
    }

    public FhirBundle queryObservations(String policyProfile) {
        List<DeidObservation> observations = deidService.getDeidentifiedObservations(policyProfile);
        List<FhirObservation> entries = observations.stream()
                .map(o -> FhirObservation.builder()
                        .id(o.getDeidObservationId().toString())
                        .pseudonymizedPatientId(o.getPseudonymizedPatientId())
                        .observationType(o.getObservationType())
                        .observationValue(o.getObservationValue())
                        .shiftedDate(o.getShiftedObservationDate() != null ? o.getShiftedObservationDate().toString() : null)
                        .redactedNote(o.getRedactedNote())
                        .build())
                .collect(Collectors.toList());

        return FhirBundle.builder()
                .resourceType("Bundle")
                .type("searchset")
                .total(entries.size())
                .entry(entries)
                .build();
    }

    public FhirBundle queryConditions(String policyProfile) {
        List<DeidCondition> conditions = deidService.getDeidentifiedConditions(policyProfile);
        List<FhirCondition> entries = conditions.stream()
                .map(c -> FhirCondition.builder()
                        .id(c.getDeidConditionId().toString())
                        .pseudonymizedPatientId(c.getPseudonymizedPatientId())
                        .diagnosisCode(c.getDiagnosisCode())
                        .diagnosisDescription(c.getDiagnosisDescription())
                        .shiftedDate(c.getShiftedDate() != null ? c.getShiftedDate().toString() : null)
                        .build())
                .collect(Collectors.toList());

        return FhirBundle.builder()
                .resourceType("Bundle")
                .type("searchset")
                .total(entries.size())
                .entry(entries)
                .build();
    }
}
