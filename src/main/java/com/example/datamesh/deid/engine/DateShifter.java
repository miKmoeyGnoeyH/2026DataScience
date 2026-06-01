package com.example.datamesh.deid.engine;

import org.springframework.stereotype.Component;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Random;

@Component
public class DateShifter {

    public LocalDate shift(LocalDate date, String seed, int daysRange) {
        if (date == null) return null;
        long hashSeed = seed != null ? seed.hashCode() : date.hashCode();
        Random rng = new Random(hashSeed);
        int shift = rng.nextInt(2 * daysRange + 1) - daysRange;
        return date.plus(shift, ChronoUnit.DAYS);
    }
}
