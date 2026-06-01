package com.example.datamesh.lineage;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "lineage_record")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LineageRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long lineageId;

    @Column(nullable = false, length = 100)
    private String productId;

    private Long rawRecordId;

    private Long cdmRecordId;

    private Long deidRecordId;

    @Column(nullable = false, length = 100)
    private String transformationStep;

    @Column(length = 20)
    private String policyProfile;

    @Column(columnDefinition = "TEXT")
    private String transformationDescription;

    @Builder.Default
    private LocalDateTime timestamp = LocalDateTime.now();
}
