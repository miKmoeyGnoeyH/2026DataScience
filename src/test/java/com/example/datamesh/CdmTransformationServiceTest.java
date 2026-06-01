package com.example.datamesh;

import com.example.datamesh.raw.RawRecord;
import com.example.datamesh.raw.RawRecordRepository;
import com.example.datamesh.cdm.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.junit.jupiter.api.Assertions.*;

class CdmTransformationServiceTest extends AbstractIntegrationTest {

    @Autowired
    private CdmTransformationService cdmTransformationService;

    @Autowired
    private RawRecordRepository rawRecordRepository;

    @Autowired
    private CdmPatientRepository cdmPatientRepository;

    private Long rawId;

    @BeforeEach
    void setUp() {
        RawRecord record = RawRecord.builder()
                .sourceSystem("test")
                .format("json")
                .payload("{\"patient_id\":\"P001\",\"name\":\"John Doe\",\"rrn\":\"900101-1234567\",\"gender\":\"M\",\"birth_date\":\"1990-01-01\",\"age\":35}")
                .validationStatus("pending")
                .build();
        rawId = rawRecordRepository.save(record).getRawRecordId();
    }

    @Test
    void shouldTransformToCdmPatient() {
        CdmPatient patient = cdmTransformationService.transformToCdmPatient(rawId);
        assertNotNull(patient.getCdmPatientId());
        assertEquals("P001", patient.getPatientId());
        assertEquals("John Doe", patient.getName());
        assertEquals("M", patient.getGender());
    }

    @Test
    void shouldTransformToCdmObservation() {
        CdmObservation obs = cdmTransformationService.transformToCdmObservation(rawId);
        assertNotNull(obs.getCdmObservationId());
        assertEquals("P001", obs.getPatientId());
    }

    @Test
    void shouldTransformToCdmCondition() {
        CdmCondition cond = cdmTransformationService.transformToCdmCondition(rawId);
        assertNotNull(cond.getCdmConditionId());
        assertEquals("P001", cond.getPatientId());
    }
}
