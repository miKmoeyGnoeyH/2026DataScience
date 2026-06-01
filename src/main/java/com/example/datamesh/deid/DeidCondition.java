package com.example.datamesh.deid;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "deid_condition")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeidCondition {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long deidConditionId;

    private Long cdmConditionId;

    @Column(length = 100)
    private String pseudonymizedPatientId;

    @Column(length = 20)
    private String diagnosisCode;

    @Column(length = 500)
    private String diagnosisDescription;

    private LocalDate shiftedDate;

    @Column(nullable = false, length = 20)
    private String policyProfile;

    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();
}
