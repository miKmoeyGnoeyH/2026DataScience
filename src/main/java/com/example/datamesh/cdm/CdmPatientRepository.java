package com.example.datamesh.cdm;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface CdmPatientRepository extends JpaRepository<CdmPatient, Long> {
    Optional<CdmPatient> findByPatientId(String patientId);
    boolean existsByPatientId(String patientId);
}
