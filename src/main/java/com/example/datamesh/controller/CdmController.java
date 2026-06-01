package com.example.datamesh.controller;

import com.example.datamesh.cdm.*;
import com.example.datamesh.common.dto.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/cdm")
@RequiredArgsConstructor
public class CdmController {

    private final CdmTransformationService cdmTransformationService;
    private final CdmPatientRepository cdmPatientRepository;
    private final CdmObservationRepository cdmObservationRepository;
    private final CdmConditionRepository cdmConditionRepository;

    @PostMapping("/transform/{rawId}")
    public ResponseEntity<ApiResponse<String>> transform(
            @PathVariable Long rawId,
            HttpServletRequest request) {

        cdmTransformationService.transformToCdmPatient(rawId);
        cdmTransformationService.transformToCdmObservation(rawId);
        cdmTransformationService.transformToCdmCondition(rawId);

        return ResponseEntity.ok(ApiResponse.success("Transformed raw record " + rawId + " to CDM"));
    }

    @GetMapping("/patients")
    public ResponseEntity<ApiResponse<List<CdmPatient>>> getPatients(HttpServletRequest request) {
        return ResponseEntity.ok(ApiResponse.success(cdmPatientRepository.findAll()));
    }

    @GetMapping("/observations")
    public ResponseEntity<ApiResponse<List<CdmObservation>>> getObservations(HttpServletRequest request) {
        return ResponseEntity.ok(ApiResponse.success(cdmObservationRepository.findAll()));
    }

    @GetMapping("/conditions")
    public ResponseEntity<ApiResponse<List<CdmCondition>>> getConditions(HttpServletRequest request) {
        return ResponseEntity.ok(ApiResponse.success(cdmConditionRepository.findAll()));
    }
}
