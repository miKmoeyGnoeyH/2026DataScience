package com.example.datamesh.cdm;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "cdm_patient")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CdmPatient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cdmPatientId;

    private Long rawRecordId;

    @Column(nullable = false, length = 50)
    private String patientId;

    @Column(length = 200)
    private String name;

    @Column(length = 20)
    private String rrn;

    @Column(length = 10)
    private String gender;

    private LocalDate birthDate;

    private Integer age;

    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();
}
