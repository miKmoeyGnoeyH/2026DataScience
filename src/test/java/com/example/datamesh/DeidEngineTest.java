package com.example.datamesh;

import com.example.datamesh.deid.engine.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class DeidEngineTest extends AbstractIntegrationTest {

    @Autowired
    private PseudonymizationEngine pseudonymizationEngine;

    @Autowired
    private DateShifter dateShifter;

    @Autowired
    private AgeGeneralizer ageGeneralizer;

    @Autowired
    private TextRedactor textRedactor;

    @Test
    void shouldPseudonymize() {
        String result = pseudonymizationEngine.pseudonymize("P001");
        assertNotNull(result);
        assertTrue(result.startsWith("pseudo-"));
        assertEquals(result, pseudonymizationEngine.pseudonymize("P001"));
    }

    @Test
    void shouldShiftDate() {
        LocalDate date = LocalDate.of(2024, 1, 15);
        LocalDate shifted = dateShifter.shift(date, "P001", 30);
        assertNotNull(shifted);
        assertTrue(shifted.isAfter(date.minusDays(31)));
        assertTrue(shifted.isBefore(date.plusDays(31)));
    }

    @Test
    void shouldGeneralizeAge() {
        LocalDate birth = LocalDate.of(1990, 1, 1);
        LocalDate ref = LocalDate.of(2025, 1, 1);
        assertEquals(35, ageGeneralizer.computeAge(birth, ref));
        assertEquals("31-40", ageGeneralizer.generalize(birth, ref));
    }

    @Test
    void shouldRedactPhi() {
        String input = "Contact: 900101-1234567 or test@email.com";
        String redacted = textRedactor.redact(input);
        assertFalse(redacted.contains("900101-1234567"));
        assertFalse(redacted.contains("test@email.com"));
        assertTrue(redacted.contains("[RRN REDACTED]"));
        assertTrue(redacted.contains("[EMAIL REDACTED]"));
    }
}
