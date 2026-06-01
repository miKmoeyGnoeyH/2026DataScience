package com.example.datamesh.deid;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "deid_patient")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeidPatient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long deidPatientId;

    private Long cdmPatientId;

    @Column(nullable = false, length = 100)
    private String pseudonymizedId;

    @Column(length = 10)
    private String gender;

    @Column(length = 10)
    private String ageGroup;

    private LocalDate shiftedBirthDate;

    @Column(nullable = false, length = 20)
    private String policyProfile;

    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();
}
