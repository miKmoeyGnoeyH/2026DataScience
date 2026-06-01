package com.example.datamesh.cdm;

import com.example.datamesh.raw.RawRecord;
import com.example.datamesh.raw.RawRecordRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class CdmTransformationService {

    private final RawRecordRepository rawRecordRepository;
    private final CdmPatientRepository cdmPatientRepository;
    private final CdmObservationRepository cdmObservationRepository;
    private final CdmConditionRepository cdmConditionRepository;
    private final ObjectMapper objectMapper;

    @Transactional
    public CdmPatient transformToCdmPatient(Long rawRecordId) {
        RawRecord raw = rawRecordRepository.findById(rawRecordId)
                .orElseThrow(() -> new IllegalArgumentException("Raw record not found: " + rawRecordId));

        @SuppressWarnings("unchecked")
        Map<String, Object> data = parsePayload(raw.getPayload());

        CdmPatient patient = CdmPatient.builder()
                .rawRecordId(raw.getRawRecordId())
                .patientId(safeStr(data, "patient_id"))
                .name(safeStr(data, "name"))
                .rrn(safeStr(data, "rrn"))
                .gender(safeStr(data, "gender"))
                .birthDate(safeLocalDate(data, "birth_date"))
                .age(safeInt(data, "age"))
                .build();

        return cdmPatientRepository.save(patient);
    }

    @Transactional
    public CdmObservation transformToCdmObservation(Long rawRecordId) {
        RawRecord raw = rawRecordRepository.findById(rawRecordId)
                .orElseThrow(() -> new IllegalArgumentException("Raw record not found: " + rawRecordId));

        @SuppressWarnings("unchecked")
        Map<String, Object> data = parsePayload(raw.getPayload());

        CdmObservation obs = CdmObservation.builder()
                .rawRecordId(raw.getRawRecordId())
                .patientId(safeStr(data, "patient_id"))
                .observationType(safeStr(data, "observation_type"))
                .observationValue(safeStr(data, "observation_value"))
                .observationDate(safeLocalDate(data, "observation_date"))
                .freeTextNote(safeStr(data, "free_text_note"))
                .build();

        return cdmObservationRepository.save(obs);
    }

    @Transactional
    public CdmCondition transformToCdmCondition(Long rawRecordId) {
        RawRecord raw = rawRecordRepository.findById(rawRecordId)
                .orElseThrow(() -> new IllegalArgumentException("Raw record not found: " + rawRecordId));

        @SuppressWarnings("unchecked")
        Map<String, Object> data = parsePayload(raw.getPayload());

        CdmCondition cond = CdmCondition.builder()
                .rawRecordId(raw.getRawRecordId())
                .patientId(safeStr(data, "patient_id"))
                .diagnosisCode(safeStr(data, "diagnosis_code"))
                .diagnosisDescription(safeStr(data, "diagnosis_description"))
                .observationDate(safeLocalDate(data, "observation_date"))
                .build();

        return cdmConditionRepository.save(cond);
    }

    private Map<String, Object> parsePayload(String payload) {
        try {
            return objectMapper.readValue(payload, Map.class);
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse raw payload", e);
        }
    }

    private String safeStr(Map<String, Object> map, String key) {
        Object v = map.get(key);
        return v != null ? v.toString() : null;
    }

    private Integer safeInt(Map<String, Object> map, String key) {
        Object v = map.get(key);
        if (v instanceof Number) return ((Number) v).intValue();
        return null;
    }

    private LocalDate safeLocalDate(Map<String, Object> map, String key) {
        Object v = map.get(key);
        if (v == null) return null;
        return LocalDate.parse(v.toString());
    }
}
