package com.example.datamesh.deid;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DeidConditionRepository extends JpaRepository<DeidCondition, Long> {
    List<DeidCondition> findByPolicyProfile(String policyProfile);
    void deleteByPolicyProfile(String policyProfile);
}
