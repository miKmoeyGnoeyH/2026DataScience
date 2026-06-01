package com.example.datamesh.cdm;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CdmObservationRepository extends JpaRepository<CdmObservation, Long> {
}
