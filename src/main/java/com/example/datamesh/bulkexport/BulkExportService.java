package com.example.datamesh.bulkexport;

import com.example.datamesh.deid.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
@RequiredArgsConstructor
public class BulkExportService {

    private final DeidService deidService;

    public Map<String, Object> exportAll(String policyProfile) {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("exportTime", new Date().toString());
        result.put("policyProfile", policyProfile);

        List<Map<String, Object>> patients = new ArrayList<>();
        for (DeidPatient p : deidService.getDeidentifiedPatients(policyProfile)) {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("id", p.getDeidPatientId());
            m.put("pseudonymizedId", p.getPseudonymizedId());
            m.put("gender", p.getGender());
            m.put("ageGroup", p.getAgeGroup());
            patients.add(m);
        }
        result.put("patients", patients);

        List<Map<String, Object>> observations = new ArrayList<>();
        for (DeidObservation o : deidService.getDeidentifiedObservations(policyProfile)) {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("id", o.getDeidObservationId());
            m.put("pseudonymizedPatientId", o.getPseudonymizedPatientId());
            m.put("observationType", o.getObservationType());
            m.put("observationValue", o.getObservationValue());
            observations.add(m);
        }
        result.put("observations", observations);

        List<Map<String, Object>> conditions = new ArrayList<>();
        for (DeidCondition c : deidService.getDeidentifiedConditions(policyProfile)) {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("id", c.getDeidConditionId());
            m.put("pseudonymizedPatientId", c.getPseudonymizedPatientId());
            m.put("diagnosisCode", c.getDiagnosisCode());
            conditions.add(m);
        }
        result.put("conditions", conditions);

        return result;
    }
}
