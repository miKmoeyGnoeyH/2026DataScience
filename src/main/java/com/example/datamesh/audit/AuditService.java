package com.example.datamesh.audit;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuditService {

    private final AuditLogRepository auditLogRepository;

    public AuditLog logAccess(String requesterRole, String purpose, String endpoint,
                              String queryParams, int recordCount, String productId,
                              boolean success, String errorMessage) {
        AuditLog log = AuditLog.builder()
                .requesterRole(requesterRole)
                .purpose(purpose)
                .endpoint(endpoint)
                .queryParams(queryParams)
                .returnedRecordCount(recordCount)
                .productId(productId)
                .success(success)
                .errorMessage(errorMessage)
                .build();
        return auditLogRepository.save(log);
    }

    public List<AuditLog> getAllLogs() {
        return auditLogRepository.findAllByOrderByTimestampDesc();
    }
}
