package com.api.furniture.controller;

import com.api.furniture.dto.ProductDimensionsRequest;
import com.api.furniture.dto.ProductDimensionsResponse;
import com.api.furniture.service.ProductDimensionsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/product-dimensions")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.DELETE, RequestMethod.PUT})
@Tag(name = "Product Dimensions", description = "Provides methods for managing product dimensions")
public class ProductDimensionsController {

    private final ProductDimensionsService service;

    @GetMapping
    @Operation(summary = "Get all product dimensions")
    @ApiResponse(responseCode = "200", description = "List of product dimensions", content = {
            @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ProductDimensionsResponse.class)))})
    public List<ProductDimensionsResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get product dimensions by ID")
    @ApiResponse(responseCode = "200", description = "Product dimensions found", content = {
            @Content(mediaType = "application/json", schema = @Schema(implementation = ProductDimensionsResponse.class))})
    @ApiResponse(responseCode = "404", description = "Product dimensions not found")
    public ProductDimensionsResponse findById(@PathVariable Integer id) {
        return service.findById(id);
    }

    @PostMapping
    @Operation(summary = "Create new product dimensions")
    @ApiResponse(responseCode = "201", description = "Product dimensions created", content = {
            @Content(mediaType = "application/json", schema = @Schema(implementation = ProductDimensionsResponse.class))})
    public ResponseEntity<ProductDimensionsResponse> create(@Valid @RequestBody ProductDimensionsRequest request) {
        ProductDimensionsResponse created = service.create(request);
        return ResponseEntity
                .created(URI.create("/api/v1/product-dimensions/" + created.getId()))
                .body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update existing product dimensions")
    @ApiResponse(responseCode = "200", description = "Product dimensions updated", content = {
            @Content(mediaType = "application/json", schema = @Schema(implementation = ProductDimensionsResponse.class))})
    @ApiResponse(responseCode = "404", description = "Product dimensions not found")
    public ProductDimensionsResponse update(@PathVariable Integer id, @Valid @RequestBody ProductDimensionsRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete product dimensions")
    @ApiResponse(responseCode = "204", description = "Product dimensions deleted")
    @ApiResponse(responseCode = "404", description = "Product dimensions not found")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }

    @GetMapping("/product/{productId}")
    @Operation(summary = "Get product dimensions by product ID")
    @ApiResponse(responseCode = "200", description = "Product dimensions found", content = {
            @Content(mediaType = "application/json", schema = @Schema(implementation = ProductDimensionsResponse.class))})
    @ApiResponse(responseCode = "404", description = "Product dimensions not found for the given product")
    public ProductDimensionsResponse findByProductId(@PathVariable Integer productId) {
        return service.findByProductId(productId);
    }

    @GetMapping(value = "/pagination", params = {"page", "pageSize"})
    @Operation(summary = "Get all product dimensions with pagination")
    @ApiResponse(responseCode = "200", description = "List of product dimensions for the given page", content = {
            @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ProductDimensionsResponse.class)))})
    public List<ProductDimensionsResponse> findAllPaginated(@RequestParam(value = "page", defaultValue = "0", required = false) Integer page,
                                                            @RequestParam(value = "pageSize", defaultValue = "10", required = false) Integer pageSize) {
        return service.findAll(page, pageSize);
    }
}