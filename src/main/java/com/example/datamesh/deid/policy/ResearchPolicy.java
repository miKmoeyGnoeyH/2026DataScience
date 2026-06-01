package com.example.datamesh.deid.policy;

import com.example.datamesh.deid.engine.*;
import org.springframework.stereotype.Component;
import java.time.LocalDate;
import java.util.Set;

@Component
public class ResearchPolicy implements DeidPolicy {

    @Override
    public String getName() {
        return "research";
    }

    @Override
    public int getDateShiftDays() {
        return 30;
    }

    @Override
    public boolean isPseudoRequired() {
        return true;
    }

    @Override
    public Set<String> getSuppressedFields() {
        return Set.of("rrn", "name");
    }

    @Override
    public String applyPseudo(PseudonymizationEngine engine, String patientId) {
        return engine.pseudonymize(patientId);
    }

    @Override
    public String generalizeAge(AgeGeneralizer engine, LocalDate birthDate, LocalDate referenceDate) {
        return engine.generalize(birthDate, referenceDate);
    }

    @Override
    public LocalDate shiftDate(DateShifter engine, LocalDate date, String seed) {
        return engine.shift(date, seed, getDateShiftDays());
    }

    @Override
    public String redactText(TextRedactor engine, String text) {
        return engine.redact(text);
    }
}
