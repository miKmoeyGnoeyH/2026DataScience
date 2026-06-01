package com.example.datamesh.cdm;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "cdm_condition")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CdmCondition {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cdmConditionId;

    private Long rawRecordId;

    @Column(length = 50)
    private String patientId;

    @Column(length = 20)
    private String diagnosisCode;

    @Column(length = 500)
    private String diagnosisDescription;

    private LocalDate observationDate;

    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();
}
