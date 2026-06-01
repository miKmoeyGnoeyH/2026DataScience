package com.example.datamesh.deid;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DeidPatientRepository extends JpaRepository<DeidPatient, Long> {
    List<DeidPatient> findByPolicyProfile(String policyProfile);
    void deleteByPolicyProfile(String policyProfile);
}
