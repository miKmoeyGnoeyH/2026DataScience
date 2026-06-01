package com.example.datamesh.catalog;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CatalogService {

    private final CatalogProductRepository catalogProductRepository;

    public CatalogProduct registerProduct(String productName, String domainOwner, String description,
                                          String schemaVersion, String sensitivityLevel) {
        CatalogProduct product = CatalogProduct.builder()
                .productId(UUID.randomUUID().toString())
                .productName(productName)
                .domainOwner(domainOwner)
                .description(description)
                .schemaVersion(schemaVersion != null ? schemaVersion : "1.0.0")
                .sensitivityLevel(sensitivityLevel != null ? sensitivityLevel : "high")
                .validationStatus("validated")
                .build();
        return catalogProductRepository.save(product);
    }

    public List<CatalogProduct> listAllProducts() {
        return catalogProductRepository.findAll();
    }

    public List<CatalogProduct> listActiveProducts() {
        return catalogProductRepository.findByStatus("active");
    }

    public CatalogProduct getProduct(String productId) {
        return catalogProductRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found: " + productId));
    }
}
