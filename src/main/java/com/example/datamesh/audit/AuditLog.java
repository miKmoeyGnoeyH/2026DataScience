package com.example.datamesh.audit;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "audit_log")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuditLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long auditId;

    @Column(nullable = false, length = 20)
    private String requesterRole;

    @Column(nullable = false, length = 20)
    private String purpose;

    @Column(nullable = false, length = 200)
    private String endpoint;

    @Column(columnDefinition = "TEXT")
    private String queryParams;

    @Builder.Default
    private LocalDateTime timestamp = LocalDateTime.now();

    @Builder.Default
    private Integer returnedRecordCount = 0;

    @Column(length = 100)
    private String productId;

    @Builder.Default
    private Boolean success = true;

    @Column(columnDefinition = "TEXT")
    private String errorMessage;
}
