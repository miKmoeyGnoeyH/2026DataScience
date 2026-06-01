package com.example.datamesh;

import com.example.datamesh.deid.*;
import com.example.datamesh.deid.policy.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class PolicyTest extends AbstractIntegrationTest {

    @Autowired
    private List<DeidPolicy> policies;

    @Test
    void shouldHaveThreePolicies() {
        assertEquals(3, policies.size());
    }

    @Test
    void researchPolicyShouldSuppressNameAndRrn() {
        DeidPolicy research = policies.stream()
                .filter(p -> p.getName().equals("research"))
                .findFirst().orElseThrow();
        assertTrue(research.getSuppressedFields().contains("rrn"));
        assertTrue(research.getSuppressedFields().contains("name"));
        assertEquals(30, research.getDateShiftDays());
    }

    @Test
    void commercialPolicyShouldHaveWiderShift() {
        DeidPolicy commercial = policies.stream()
                .filter(p -> p.getName().equals("commercial"))
                .findFirst().orElseThrow();
        assertEquals(60, commercial.getDateShiftDays());
        assertTrue(commercial.getSuppressedFields().contains("phone"));
    }

    @Test
    void internalPolicyShouldNotSuppress() {
        DeidPolicy internal = policies.stream()
                .filter(p -> p.getName().equals("internal"))
                .findFirst().orElseThrow();
        assertTrue(internal.getSuppressedFields().isEmpty());
        assertEquals(7, internal.getDateShiftDays());
        assertFalse(internal.isPseudoRequired());
    }
}
