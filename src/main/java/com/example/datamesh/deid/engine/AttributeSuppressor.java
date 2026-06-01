package com.example.datamesh.deid.engine;

import org.springframework.stereotype.Component;
import java.util.HashMap;
import java.util.Map;

@Component
public class AttributeSuppressor {

    public Map<String, Object> suppress(Map<String, Object> record, java.util.Set<String> fieldsToSuppress) {
        Map<String, Object> result = new HashMap<>();
        for (var entry : record.entrySet()) {
            if (!fieldsToSuppress.contains(entry.getKey())) {
                result.put(entry.getKey(), entry.getValue());
            }
        }
        return result;
    }
}
