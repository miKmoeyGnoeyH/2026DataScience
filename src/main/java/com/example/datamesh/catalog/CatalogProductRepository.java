package com.example.datamesh.catalog;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CatalogProductRepository extends JpaRepository<CatalogProduct, String> {
    List<CatalogProduct> findByStatus(String status);
}
