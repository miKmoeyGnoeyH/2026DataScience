package com.example.datamesh.lineage;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LineageService {

    private final LineageRecordRepository lineageRecordRepository;

    public List<LineageRecord> getLineageByProductId(String productId) {
        return lineageRecordRepository.findByProductId(productId);
    }
}
