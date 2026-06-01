package com.example.datamesh.deid.policy;

import com.example.datamesh.deid.engine.*;

public interface DeidPolicy {
    String getName();
    int getDateShiftDays();
    boolean isPseudoRequired();
    java.util.Set<String> getSuppressedFields();
    String applyPseudo(PseudonymizationEngine engine, String patientId);
    String generalizeAge(AgeGeneralizer engine, java.time.LocalDate birthDate, java.time.LocalDate referenceDate);
    java.time.LocalDate shiftDate(DateShifter engine, java.time.LocalDate date, String seed);
    String redactText(TextRedactor engine, String text);
}
