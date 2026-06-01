package com.example.datamesh.deid;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DeidObservationRepository extends JpaRepository<DeidObservation, Long> {
    List<DeidObservation> findByPolicyProfile(String policyProfile);
    void deleteByPolicyProfile(String policyProfile);
}
