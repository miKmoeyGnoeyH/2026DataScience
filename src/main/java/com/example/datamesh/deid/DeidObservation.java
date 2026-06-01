package com.example.datamesh.deid;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "deid_observation")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeidObservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long deidObservationId;

    private Long cdmObservationId;

    @Column(length = 100)
    private String pseudonymizedPatientId;

    @Column(length = 100)
    private String observationType;

    @Column(length = 200)
    private String observationValue;

    private LocalDate shiftedObservationDate;

    @Column(columnDefinition = "TEXT")
    private String redactedNote;

    @Column(nullable = false, length = 20)
    private String policyProfile;

    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();
}
