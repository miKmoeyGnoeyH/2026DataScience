package com.example.datamesh.lineage;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LineageRecordRepository extends JpaRepository<LineageRecord, Long> {
    List<LineageRecord> findByProductId(String productId);
}
