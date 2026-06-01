package com.example.datamesh.cdm;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CdmConditionRepository extends JpaRepository<CdmCondition, Long> {
}
