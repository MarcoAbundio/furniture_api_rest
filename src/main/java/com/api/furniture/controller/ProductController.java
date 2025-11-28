package com.api.furniture.controller;

import com.api.furniture.dto.ProductRequest;
import com.api.furniture.dto.ProductResponse;
import com.api.furniture.service.ProductService;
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
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.DELETE, RequestMethod.PUT})
@Tag(name = "Products", description = "Provides methods for managing products")
public class ProductController {

    private final ProductService service;

    @GetMapping
    @Operation(summary = "Get all products")
    @ApiResponse(responseCode = "200", description = "List of products", content = {
            @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ProductResponse.class)))})
    public List<ProductResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get product by ID")
    @ApiResponse(responseCode = "200", description = "Product found", content = {
            @Content(mediaType = "application/json", schema = @Schema(implementation = ProductResponse.class))})
    @ApiResponse(responseCode = "404", description = "Product not found")
    public ProductResponse findById(@PathVariable Integer id) {
        return service.findById(id);
    }

    @PostMapping
    @Operation(summary = "Create a new product")
    @ApiResponse(responseCode = "201", description = "Product created", content = {
            @Content(mediaType = "application/json", schema = @Schema(implementation = ProductResponse.class))})
    public ResponseEntity<ProductResponse> create(@Valid @RequestBody ProductRequest request) {
        ProductResponse created = service.create(request);
        return ResponseEntity
                .created(URI.create("/api/v1/products/" + created.getId()))
                .body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing product")
    @ApiResponse(responseCode = "200", description = "Product updated", content = {
            @Content(mediaType = "application/json", schema = @Schema(implementation = ProductResponse.class))})
    @ApiResponse(responseCode = "404", description = "Product not found")
    public ProductResponse update(@PathVariable Integer id, @Valid @RequestBody ProductRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete a product")
    @ApiResponse(responseCode = "204", description = "Product deleted")
    @ApiResponse(responseCode = "404", description = "Product not found")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }

    @GetMapping("/search/sku/{sku}")
    @Operation(summary = "Get product by SKU")
    @ApiResponse(responseCode = "200", description = "Product found", content = {
            @Content(mediaType = "application/json", schema = @Schema(implementation = ProductResponse.class))})
    @ApiResponse(responseCode = "404", description = "Product not found")
    public ProductResponse findBySku(@PathVariable String sku) {
        return service.findBySku(sku);
    }

    @GetMapping("/active")
    @Operation(summary = "Get all active products")
    @ApiResponse(responseCode = "200", description = "List of active products", content = {
            @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ProductResponse.class)))})
    public List<ProductResponse> findAllActiveProducts() {
        return service.findAllActiveProducts();
    }

    @GetMapping("/category/{categoryId}")
    @Operation(summary = "Get products by category ID")
    @ApiResponse(responseCode = "200", description = "List of products in category", content = {
            @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ProductResponse.class)))})
    public List<ProductResponse> findByCategoryId(@PathVariable Integer categoryId) {
        return service.findByCategoryId(categoryId);
    }

    @GetMapping("/search/name/{name}")
    @Operation(summary = "Search products by name containing")
    @ApiResponse(responseCode = "200", description = "List of matching products", content = {
            @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ProductResponse.class)))})
    public List<ProductResponse> findByNameContaining(@PathVariable String name) {
        return service.findByNameContaining(name);
    }

    @GetMapping("/price-range")
    @Operation(summary = "Get products by price range")
    @ApiResponse(responseCode = "200", description = "List of products in price range", content = {
            @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ProductResponse.class)))})
    public List<ProductResponse> findByPriceRange(@RequestParam Double minPrice, @RequestParam Double maxPrice) {
        return service.findByPriceRange(minPrice, maxPrice);
    }

    @GetMapping(value = "/pagination", params = {"page", "pageSize"})
    @Operation(summary = "Get all products with pagination")
    @ApiResponse(responseCode = "200", description = "List of products for the given page", content = {
            @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ProductResponse.class)))})
    public List<ProductResponse> findAllPaginated(@RequestParam(value = "page", defaultValue = "0", required = false) Integer page,
                                                  @RequestParam(value = "pageSize", defaultValue = "10", required = false) Integer pageSize) {
        return service.findAll(page, pageSize);
    }
}