package com.example.datamesh.catalog;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "catalog_product")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CatalogProduct {
    @Id
    @Column(length = 100)
    private String productId;

    @Column(nullable = false, length = 200)
    private String productName;

    @Column(nullable = false, length = 200)
    private String domainOwner;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false, length = 20)
    @Builder.Default
    private String schemaVersion = "1.0.0";

    @Column(nullable = false, length = 20)
    @Builder.Default
    private String sensitivityLevel = "high";

    @Builder.Default
    private Double qualityScore = 0.0;

    @Column(length = 100)
    private String lineageId;

    @Column(columnDefinition = "TEXT")
    private String sla;

    @Column(nullable = false, length = 20)
    @Builder.Default
    private String validationStatus = "pending";

    @Column(nullable = false, length = 20)
    @Builder.Default
    private String status = "active";

    @Builder.Default
    private LocalDateTime registeredAt = LocalDateTime.now();
}
