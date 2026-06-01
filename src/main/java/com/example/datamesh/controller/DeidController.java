package com.example.datamesh.controller;

import com.example.datamesh.deid.*;
import com.example.datamesh.cdm.*;
import com.example.datamesh.common.dto.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/deid")
@RequiredArgsConstructor
public class DeidController {

    private final DeidService deidService;
    private final CdmPatientRepository cdmPatientRepository;
    private final CdmObservationRepository cdmObservationRepository;
    private final CdmConditionRepository cdmConditionRepository;

    @PostMapping("/deidentify")
    public ResponseEntity<ApiResponse<String>> deidentify(
            @RequestParam(defaultValue = "research") String policy,
            HttpServletRequest request) {

        for (CdmPatient p : cdmPatientRepository.findAll()) {
            deidService.deidentifyPatient(p, policy);
        }
        for (CdmObservation o : cdmObservationRepository.findAll()) {
            CdmPatient p = cdmPatientRepository.findByPatientId(o.getPatientId()).orElse(null);
            String pid = p != null ? p.getPatientId() : o.getPatientId();
            deidService.deidentifyObservation(o, pid, policy);
        }
        for (CdmCondition c : cdmConditionRepository.findAll()) {
            CdmPatient p = cdmPatientRepository.findByPatientId(c.getPatientId()).orElse(null);
            String pid = p != null ? p.getPatientId() : c.getPatientId();
            deidService.deidentifyCondition(c, pid, policy);
        }

        return ResponseEntity.ok(ApiResponse.success("De-identified with policy: " + policy));
    }

    @GetMapping("/patients")
    public ResponseEntity<ApiResponse<List<DeidPatient>>> getPatients(
            @RequestParam(defaultValue = "research") String policy,
            HttpServletRequest request) {
        return ResponseEntity.ok(ApiResponse.success(deidService.getDeidentifiedPatients(policy)));
    }

    @GetMapping("/observations")
    public ResponseEntity<ApiResponse<List<DeidObservation>>> getObservations(
            @RequestParam(defaultValue = "research") String policy,
            HttpServletRequest request) {
        return ResponseEntity.ok(ApiResponse.success(deidService.getDeidentifiedObservations(policy)));
    }

    @GetMapping("/conditions")
    public ResponseEntity<ApiResponse<List<DeidCondition>>> getConditions(
            @RequestParam(defaultValue = "research") String policy,
            HttpServletRequest request) {
        return ResponseEntity.ok(ApiResponse.success(deidService.getDeidentifiedConditions(policy)));
    }
}
