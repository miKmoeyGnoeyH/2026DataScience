package com.example.datamesh;

import com.example.datamesh.raw.RawRecord;
import com.example.datamesh.raw.RawRecordRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.junit.jupiter.api.Assertions.*;

class RawRecordRepositoryTest extends AbstractIntegrationTest {

    @Autowired
    private RawRecordRepository rawRecordRepository;

    @Test
    void shouldSaveAndFindRawRecord() {
        RawRecord record = RawRecord.builder()
                .sourceSystem("test")
                .format("json")
                .payload("{\"patient_id\":\"P001\"}")
                .validationStatus("pending")
                .build();

        RawRecord saved = rawRecordRepository.save(record);
        assertNotNull(saved.getRawRecordId());

        RawRecord found = rawRecordRepository.findById(saved.getRawRecordId()).orElse(null);
        assertNotNull(found);
        assertTrue(found.getPayload().contains("P001"));
    }
}
