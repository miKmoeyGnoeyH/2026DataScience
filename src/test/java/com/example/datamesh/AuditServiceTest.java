package com.example.datamesh;

import com.example.datamesh.audit.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class AuditServiceTest extends AbstractIntegrationTest {

    @Autowired
    private AuditService auditService;

    @Test
    void shouldLogAndRetrieveAuditEntries() {
        auditService.logAccess("researcher", "research", "GET /api/test", "q=test", 5, null, true, null);
        auditService.logAccess("admin", "audit", "GET /api/admin", null, 0, null, false, "Forbidden");

        List<AuditLog> logs = auditService.getAllLogs();
        assertEquals(2, logs.size());
        assertEquals("researcher", logs.get(0).getRequesterRole());
        assertTrue(logs.get(1).getSuccess());
    }
}
