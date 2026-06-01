package com.example.datamesh.masking;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MaskingService {

    private final DynamicMasker dynamicMasker;

    public MaskingService(DynamicMasker dynamicMasker) {
        this.dynamicMasker = dynamicMasker;
    }

    public List<MaskingRule> getMaskingRules(String role, String resourceType) {
        return dynamicMasker.getRules(role, resourceType);
    }
}
