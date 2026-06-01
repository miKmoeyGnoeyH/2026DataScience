package com.example.datamesh.controller;

import com.example.datamesh.common.dto.ApiResponse;
import com.example.datamesh.fhir.*;
import com.example.datamesh.audit.AuditService;
import com.example.datamesh.masking.MaskingRule;
import com.example.datamesh.masking.MaskingService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fhir")
@RequiredArgsConstructor
public class FhirController {

    private final FhirQueryService fhirQueryService;
    private final AuditService auditService;
    private final MaskingService maskingService;

    @GetMapping("/Patient")
    public ResponseEntity<ApiResponse<FhirBundle>> getPatients(
            @RequestParam(defaultValue = "research") String policy,
            HttpServletRequest request) {

        String role = (String) request.getAttribute("requesterRole");
        String purpose = (String) request.getAttribute("purpose");

        FhirBundle bundle = fhirQueryService.queryPatients(policy);
        List<MaskingRule> rules = maskingService.getMaskingRules(role, "Patient");

        auditService.logAccess(role, purpose, "GET /api/fhir/Patient",
                "policy=" + policy, bundle.getTotal(), null, true, null);

        return ResponseEntity.ok(ApiResponse.success(bundle));
    }

    @GetMapping("/Observation")
    public ResponseEntity<ApiResponse<FhirBundle>> getObservations(
            @RequestParam(defaultValue = "research") String policy,
            HttpServletRequest request) {

        String role = (String) request.getAttribute("requesterRole");
        String purpose = (String) request.getAttribute("purpose");

        FhirBundle bundle = fhirQueryService.queryObservations(policy);

        auditService.logAccess(role, purpose, "GET /api/fhir/Observation",
                "policy=" + policy, bundle.getTotal(), null, true, null);

        return ResponseEntity.ok(ApiResponse.success(bundle));
    }

    @GetMapping("/Condition")
    public ResponseEntity<ApiResponse<FhirBundle>> getConditions(
            @RequestParam(defaultValue = "research") String policy,
            HttpServletRequest request) {

        String role = (String) request.getAttribute("requesterRole");
        String purpose = (String) request.getAttribute("purpose");

        FhirBundle bundle = fhirQueryService.queryConditions(policy);

        auditService.logAccess(role, purpose, "GET /api/fhir/Condition",
                "policy=" + policy, bundle.getTotal(), null, true, null);

        return ResponseEntity.ok(ApiResponse.success(bundle));
    }

    @GetMapping("/masking-rules")
    public ResponseEntity<ApiResponse<List<MaskingRule>>> getMaskingRules(
            @RequestParam String resourceType,
            HttpServletRequest request) {

        String role = (String) request.getAttribute("requesterRole");
        return ResponseEntity.ok(ApiResponse.success(maskingService.getMaskingRules(role, resourceType)));
    }
}
