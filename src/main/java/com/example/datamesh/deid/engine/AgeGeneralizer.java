package com.example.datamesh.deid.engine;

import org.springframework.stereotype.Component;
import java.time.LocalDate;
import java.time.Period;

@Component
public class AgeGeneralizer {

    public int computeAge(LocalDate birthDate, LocalDate referenceDate) {
        if (birthDate == null || referenceDate == null) return 0;
        return Period.between(birthDate, referenceDate).getYears();
    }

    public String generalize(LocalDate birthDate, LocalDate referenceDate) {
        if (birthDate == null) return "unknown";
        int age = computeAge(birthDate, referenceDate);
        if (age <= 10)  return "0-10";
        if (age <= 20)  return "11-20";
        if (age <= 30)  return "21-30";
        if (age <= 40)  return "31-40";
        if (age <= 50)  return "41-50";
        if (age <= 60)  return "51-60";
        if (age <= 70)  return "61-70";
        if (age <= 80)  return "71-80";
        return "81+";
    }
}
