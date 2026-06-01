package com.example.datamesh.cdm;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "cdm_observation")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CdmObservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cdmObservationId;

    private Long rawRecordId;

    @Column(length = 50)
    private String patientId;

    @Column(length = 100)
    private String observationType;

    @Column(length = 200)
    private String observationValue;

    private LocalDate observationDate;

    @Column(columnDefinition = "TEXT")
    private String freeTextNote;

    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();
}
