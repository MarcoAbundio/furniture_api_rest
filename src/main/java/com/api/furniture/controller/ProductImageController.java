package com.api.furniture.controller;

import com.api.furniture.dto.ProductImageRequest;
import com.api.furniture.dto.ProductImageResponse;
import com.api.furniture.service.ProductImageService;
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
@RequestMapping("/api/v1/product-images")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.DELETE, RequestMethod.PUT})
@Tag(name = "Product Images", description = "Provides methods for managing product images")
public class ProductImageController {

    private final ProductImageService service;

    @GetMapping
    @Operation(summary = "Get all product images")
    @ApiResponse(responseCode = "200", description = "List of product images", content = {
            @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ProductImageResponse.class)))})
    public List<ProductImageResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get product image by ID")
    @ApiResponse(responseCode = "200", description = "Product image found", content = {
            @Content(mediaType = "application/json", schema = @Schema(implementation = ProductImageResponse.class))})
    @ApiResponse(responseCode = "404", description = "Product image not found")
    public ProductImageResponse findById(@PathVariable Integer id) {
        return service.findById(id);
    }

    @PostMapping
    @Operation(summary = "Create a new product image")
    @ApiResponse(responseCode = "201", description = "Product image created", content = {
            @Content(mediaType = "application/json", schema = @Schema(implementation = ProductImageResponse.class))})
    public ResponseEntity<ProductImageResponse> create(@Valid @RequestBody ProductImageRequest request) {
        ProductImageResponse created = service.create(request);
        return ResponseEntity
                .created(URI.create("/api/v1/product-images/" + created.getId()))
                .body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing product image")
    @ApiResponse(responseCode = "200", description = "Product image updated", content = {
            @Content(mediaType = "application/json", schema = @Schema(implementation = ProductImageResponse.class))})
    @ApiResponse(responseCode = "404", description = "Product image not found")
    public ProductImageResponse update(@PathVariable Integer id, @Valid @RequestBody ProductImageRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete a product image")
    @ApiResponse(responseCode = "204", description = "Product image deleted")
    @ApiResponse(responseCode = "404", description = "Product image not found")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }

    @GetMapping("/product/{productId}")
    @Operation(summary = "Get product images by product ID")
    @ApiResponse(responseCode = "200", description = "List of product images for the product", content = {
            @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ProductImageResponse.class)))})
    public List<ProductImageResponse> findByProductId(@PathVariable Integer productId) {
        return service.findByProductId(productId);
    }

    @GetMapping("/product/{productId}/ordered")
    @Operation(summary = "Get product images by product ID ordered by display order")
    @ApiResponse(responseCode = "200", description = "List of product images ordered by display order", content = {
            @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ProductImageResponse.class)))})
    public List<ProductImageResponse> findByProductIdOrderByDisplayOrder(@PathVariable Integer productId) {
        return service.findByProductIdOrderByDisplayOrder(productId);
    }

    @GetMapping("/product/{productId}/primary")
    @Operation(summary = "Get primary image for a product")
    @ApiResponse(responseCode = "200", description = "Primary product image found", content = {
            @Content(mediaType = "application/json", schema = @Schema(implementation = ProductImageResponse.class))})
    @ApiResponse(responseCode = "404", description = "Primary image not found")
    public ProductImageResponse findPrimaryImageByProductId(@PathVariable Integer productId) {
        return service.findPrimaryImageByProductId(productId);
    }

    @DeleteMapping("/product/{productId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete all images for a product")
    @ApiResponse(responseCode = "204", description = "All product images deleted")
    public void deleteByProductId(@PathVariable Integer productId) {
        service.deleteByProductId(productId);
    }

    @GetMapping(value = "/pagination", params = {"page", "pageSize"})
    @Operation(summary = "Get all product images with pagination")
    @ApiResponse(responseCode = "200", description = "List of product images for the given page", content = {
            @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ProductImageResponse.class)))})
    public List<ProductImageResponse> findAllPaginated(@RequestParam(value = "page", defaultValue = "0", required = false) Integer page,
                                                       @RequestParam(value = "pageSize", defaultValue = "10", required = false) Integer pageSize) {
        return service.findAll(page, pageSize);
    }
}