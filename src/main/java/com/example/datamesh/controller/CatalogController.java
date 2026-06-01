package com.example.datamesh.controller;

import com.example.datamesh.catalog.CatalogProduct;
import com.example.datamesh.catalog.CatalogService;
import com.example.datamesh.common.dto.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/catalog")
@RequiredArgsConstructor
public class CatalogController {

    private final CatalogService catalogService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<CatalogProduct>> register(
            @RequestParam String productName,
            @RequestParam String domainOwner,
            @RequestParam(required = false) String description,
            @RequestParam(required = false) String schemaVersion,
            @RequestParam(required = false) String sensitivityLevel,
            HttpServletRequest request) {

        CatalogProduct product = catalogService.registerProduct(
                productName, domainOwner, description, schemaVersion, sensitivityLevel);
        return ResponseEntity.ok(ApiResponse.success(product));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<CatalogProduct>>> listAll(HttpServletRequest request) {
        return ResponseEntity.ok(ApiResponse.success(catalogService.listAllProducts()));
    }

    @GetMapping("/{productId}")
    public ResponseEntity<ApiResponse<CatalogProduct>> get(
            @PathVariable String productId,
            HttpServletRequest request) {
        return ResponseEntity.ok(ApiResponse.success(catalogService.getProduct(productId)));
    }
}
