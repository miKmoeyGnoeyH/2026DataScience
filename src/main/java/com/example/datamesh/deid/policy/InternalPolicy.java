package com.example.datamesh.deid.policy;

import com.example.datamesh.deid.engine.*;
import org.springframework.stereotype.Component;
import java.time.LocalDate;
import java.util.Set;

@Component
public class InternalPolicy implements DeidPolicy {

    @Override
    public String getName() {
        return "internal";
    }

    @Override
    public int getDateShiftDays() {
        return 7;
    }

    @Override
    public boolean isPseudoRequired() {
        return false;
    }

    @Override
    public Set<String> getSuppressedFields() {
        return Set.of();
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
        return text;
    }
}
