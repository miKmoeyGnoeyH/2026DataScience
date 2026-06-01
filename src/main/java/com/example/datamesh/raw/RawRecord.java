package com.example.datamesh.raw;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "raw_record")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RawRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long rawRecordId;

    @Column(nullable = false, length = 50)
    private String patientId;

    @Column(nullable = false, length = 200)
    private String name;

    @Column(nullable = false, length = 20)
    private String rrn;

    @Column(length = 10)
    private String gender;

    private LocalDate birthDate;

    @Column(length = 20)
    private String diagnosisCode;

    @Column(length = 500)
    private String diagnosisDescription;

    @Column(length = 100)
    private String observationType;

    @Column(length = 200)
    private String observationValue;

    private LocalDate observationDate;

    @Column(columnDefinition = "TEXT")
    private String freeTextNote;

    @Column(length = 100)
    @Builder.Default
    private String sourceSystem = "MANUAL";

    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    @Builder.Default
    private LocalDateTime updatedAt = LocalDateTime.now();
}
