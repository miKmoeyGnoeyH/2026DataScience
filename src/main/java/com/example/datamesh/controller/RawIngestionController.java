package com.example.datamesh.controller;

import com.example.datamesh.raw.RawRecord;
import com.example.datamesh.raw.RawRecordRepository;
import com.example.datamesh.audit.AuditService;
import com.example.datamesh.common.dto.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/raw")
@RequiredArgsConstructor
public class RawIngestionController {

    private final RawRecordRepository rawRecordRepository;
    private final AuditService auditService;

    @PostMapping("/ingest")
    public ResponseEntity<ApiResponse<RawRecord>> ingest(
            @RequestBody String payload,
            @RequestHeader(defaultValue = "json") String format,
            @RequestHeader(defaultValue = "raw") String source,
            HttpServletRequest request) {

        String role = (String) request.getAttribute("requesterRole");
        String purpose = (String) request.getAttribute("purpose");

        RawRecord record = RawRecord.builder()
                .sourceSystem(source)
                .format(format)
                .payload(payload)
                .validationStatus("pending")
                .build();

        RawRecord saved = rawRecordRepository.save(record);

        auditService.logAccess(role, purpose, "POST /api/raw/ingest",
                "source=" + source + ",format=" + format, 1, null, true, null);

        return ResponseEntity.ok(ApiResponse.success(saved));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<RawRecord>>> listAll(HttpServletRequest request) {
        String role = (String) request.getAttribute("requesterRole");
        String purpose = (String) request.getAttribute("purpose");

        List<RawRecord> records = rawRecordRepository.findAll();

        auditService.logAccess(role, purpose, "GET /api/raw",
                null, records.size(), null, true, null);

        return ResponseEntity.ok(ApiResponse.success(records));
    }
}
