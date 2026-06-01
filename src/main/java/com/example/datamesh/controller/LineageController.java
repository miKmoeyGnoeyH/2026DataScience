package com.example.datamesh.controller;

import com.example.datamesh.common.dto.ApiResponse;
import com.example.datamesh.lineage.LineageRecord;
import com.example.datamesh.lineage.LineageService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lineage")
@RequiredArgsConstructor
public class LineageController {

    private final LineageService lineageService;

    @GetMapping("/{productId}")
    public ResponseEntity<ApiResponse<List<LineageRecord>>> getLineage(
            @PathVariable String productId,
            HttpServletRequest request) {
        return ResponseEntity.ok(ApiResponse.success(lineageService.getLineageByProductId(productId)));
    }
}
