package com.api.furniture.controller;

import com.api.furniture.dto.ProductReviewRequest;
import com.api.furniture.dto.ProductReviewResponse;
import com.api.furniture.service.ProductReviewService;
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
@RequestMapping("/api/v1/product-reviews")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.DELETE, RequestMethod.PUT})
@Tag(name = "Product Reviews", description = "Provides methods for managing product reviews")
public class ProductReviewController {

    private final ProductReviewService service;

    @GetMapping
    @Operation(summary = "Get all product reviews")
    @ApiResponse(responseCode = "200", description = "List of product reviews", content = {
            @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ProductReviewResponse.class)))})
    public List<ProductReviewResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get product review by ID")
    @ApiResponse(responseCode = "200", description = "Product review found", content = {
            @Content(mediaType = "application/json", schema = @Schema(implementation = ProductReviewResponse.class))})
    @ApiResponse(responseCode = "404", description = "Product review not found")
    public ProductReviewResponse findById(@PathVariable Integer id) {
        return service.findById(id);
    }

    @PostMapping
    @Operation(summary = "Create a new product review")
    @ApiResponse(responseCode = "201", description = "Product review created", content = {
            @Content(mediaType = "application/json", schema = @Schema(implementation = ProductReviewResponse.class))})
    public ResponseEntity<ProductReviewResponse> create(@Valid @RequestBody ProductReviewRequest request) {
        ProductReviewResponse created = service.create(request);
        return ResponseEntity
                .created(URI.create("/api/v1/product-reviews/" + created.getId()))
                .body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing product review")
    @ApiResponse(responseCode = "200", description = "Product review updated", content = {
            @Content(mediaType = "application/json", schema = @Schema(implementation = ProductReviewResponse.class))})
    @ApiResponse(responseCode = "404", description = "Product review not found")
    public ProductReviewResponse update(@PathVariable Integer id, @Valid @RequestBody ProductReviewRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete a product review")
    @ApiResponse(responseCode = "204", description = "Product review deleted")
    @ApiResponse(responseCode = "404", description = "Product review not found")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }

    @GetMapping("/product/{productId}")
    @Operation(summary = "Get product reviews by product ID")
    @ApiResponse(responseCode = "200", description = "List of product reviews for the product", content = {
            @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ProductReviewResponse.class)))})
    public List<ProductReviewResponse> findByProductId(@PathVariable Integer productId) {
        return service.findByProductId(productId);
    }

    @GetMapping("/product/{productId}/ordered")
    @Operation(summary = "Get product reviews by product ID ordered by date descending")
    @ApiResponse(responseCode = "200", description = "List of product reviews ordered by date", content = {
            @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ProductReviewResponse.class)))})
    public List<ProductReviewResponse> findByProductIdOrderByDateDesc(@PathVariable Integer productId) {
        return service.findByProductIdOrderByDateDesc(productId);
    }

    @GetMapping("/product/{productId}/average-rating")
    @Operation(summary = "Get average rating for a product")
    @ApiResponse(responseCode = "200", description = "Average rating calculated", content = {
            @Content(mediaType = "application/json", schema = @Schema(implementation = Double.class))})
    public Double getAverageRatingByProductId(@PathVariable Integer productId) {
        return service.getAverageRatingByProductId(productId);
    }

    @GetMapping("/rating/{minRating}")
    @Operation(summary = "Get product reviews with rating greater than or equal to minRating")
    @ApiResponse(responseCode = "200", description = "List of product reviews with the specified rating", content = {
            @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ProductReviewResponse.class)))})
    public List<ProductReviewResponse> findByRatingGreaterThanEqual(@PathVariable Integer minRating) {
        return service.findByRatingGreaterThanEqual(minRating);
    }

    @GetMapping(value = "/pagination", params = {"page", "pageSize"})
    @Operation(summary = "Get all product reviews with pagination")
    @ApiResponse(responseCode = "200", description = "List of product reviews for the given page", content = {
            @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ProductReviewResponse.class)))})
    public List<ProductReviewResponse> findAllPaginated(@RequestParam(value = "page", defaultValue = "0", required = false) Integer page,
                                                        @RequestParam(value = "pageSize", defaultValue = "10", required = false) Integer pageSize) {
        return service.findAll(page, pageSize);
    }
}