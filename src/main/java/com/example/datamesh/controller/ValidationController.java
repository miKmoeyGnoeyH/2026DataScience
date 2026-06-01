package com.example.datamesh.controller;

import com.example.datamesh.common.dto.ApiResponse;
import com.example.datamesh.validation.ValidationResult;
import com.example.datamesh.validation.ValidationService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/validation")
@RequiredArgsConstructor
public class ValidationController {

    private final ValidationService validationService;

    @PostMapping("/validate")
    public ResponseEntity<ApiResponse<List<ValidationResult>>> validate(
            @RequestBody String payload,
            HttpServletRequest request) {

        List<ValidationResult> results = validationService.validateRawPayload(payload);
        return ResponseEntity.ok(ApiResponse.success(results));
    }
}
