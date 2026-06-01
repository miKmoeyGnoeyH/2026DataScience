package com.example.datamesh.controller;

import com.example.datamesh.common.dto.ApiResponse;
import com.example.datamesh.audit.AuditLog;
import com.example.datamesh.audit.AuditService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/audit")
@RequiredArgsConstructor
public class AuditController {

    private final AuditService auditService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<AuditLog>>> getAll(HttpServletRequest request) {
        return ResponseEntity.ok(ApiResponse.success(auditService.getAllLogs()));
    }
}
