package com.example.datamesh.controller;

import com.example.datamesh.common.dto.ApiResponse;
import com.example.datamesh.bulkexport.BulkExportService;
import com.example.datamesh.audit.AuditService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/export")
@RequiredArgsConstructor
public class BulkExportController {

    private final BulkExportService bulkExportService;
    private final AuditService auditService;

    @GetMapping("/bulk")
    public ResponseEntity<ApiResponse<Map<String, Object>>> bulkExport(
            @RequestParam(defaultValue = "research") String policy,
            HttpServletRequest request) {

        String role = (String) request.getAttribute("requesterRole");
        String purpose = (String) request.getAttribute("purpose");

        Map<String, Object> data = bulkExportService.exportAll(policy);

        auditService.logAccess(role, purpose, "GET /api/export/bulk",
                "policy=" + policy, 0, null, true, null);

        return ResponseEntity.ok(ApiResponse.success(data));
    }
}
