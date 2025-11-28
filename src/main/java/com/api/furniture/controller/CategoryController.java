package com.api.furniture.controller;

import com.api.furniture.dto.CategoryRequest;
import com.api.furniture.dto.CategoryResponse;
import com.api.furniture.service.CategoryService;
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
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.DELETE, RequestMethod.PUT})
@Tag(name = "Categories", description = "Provides methods for managing product categories")
public class CategoryController {

    private final CategoryService service;

    @GetMapping
    @Operation(summary = "Get all categories")
    @ApiResponse(responseCode = "200", description = "List of categories", content = {
            @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = CategoryResponse.class)))})
    public List<CategoryResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get category by ID")
    @ApiResponse(responseCode = "200", description = "Category found", content = {
            @Content(mediaType = "application/json", schema = @Schema(implementation = CategoryResponse.class))})
    @ApiResponse(responseCode = "404", description = "Category not found")
    public CategoryResponse findById(@PathVariable Integer id) {
        return service.findById(id);
    }

    @PostMapping
    @Operation(summary = "Create a new category")
    @ApiResponse(responseCode = "201", description = "Category created", content = {
            @Content(mediaType = "application/json", schema = @Schema(implementation = CategoryResponse.class))})
    public ResponseEntity<CategoryResponse> create(@Valid @RequestBody CategoryRequest request) {
        CategoryResponse created = service.create(request);
        return ResponseEntity
                .created(URI.create("/api/v1/categories/" + created.getId()))
                .body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing category")
    @ApiResponse(responseCode = "200", description = "Category updated", content = {
            @Content(mediaType = "application/json", schema = @Schema(implementation = CategoryResponse.class))})
    @ApiResponse(responseCode = "404", description = "Category not found")
    public CategoryResponse update(@PathVariable Integer id, @Valid @RequestBody CategoryRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete a category")
    @ApiResponse(responseCode = "204", description = "Category deleted")
    @ApiResponse(responseCode = "404", description = "Category not found")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }

    @GetMapping("/search/name/{name}")
    @Operation(summary = "Get category by name")
    @ApiResponse(responseCode = "200", description = "Category found", content = {
            @Content(mediaType = "application/json", schema = @Schema(implementation = CategoryResponse.class))})
    @ApiResponse(responseCode = "404", description = "Category not found")
    public CategoryResponse findByName(@PathVariable String name) {
        return service.findByName(name);
    }

    @GetMapping("/active")
    @Operation(summary = "Get all active categories")
    @ApiResponse(responseCode = "200", description = "List of active categories", content = {
            @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = CategoryResponse.class)))})
    public List<CategoryResponse> findAllActiveCategories() {
        return service.findAllActiveCategories();
    }

    @GetMapping("/main")
    @Operation(summary = "Get all main categories (without parent)")
    @ApiResponse(responseCode = "200", description = "List of main categories", content = {
            @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = CategoryResponse.class)))})
    public List<CategoryResponse> findMainCategories() {
        return service.findMainCategories();
    }

    @GetMapping("/parent/{parentId}")
    @Operation(summary = "Get subcategories by parent ID")
    @ApiResponse(responseCode = "200", description = "List of subcategories", content = {
            @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = CategoryResponse.class)))})
    public List<CategoryResponse> findSubcategoriesByParentId(@PathVariable Integer parentId) {
        return service.findSubcategoriesByParentId(parentId);
    }

    @GetMapping("/search/contains/{name}")
    @Operation(summary = "Search categories by name containing")
    @ApiResponse(responseCode = "200", description = "List of matching categories", content = {
            @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = CategoryResponse.class)))})
    public List<CategoryResponse> findByNameContaining(@PathVariable String name) {
        return service.findByNameContaining(name);
    }

    @GetMapping(value = "/pagination", params = {"page", "pageSize"})
    @Operation(summary = "Get all categories with pagination")
    @ApiResponse(responseCode = "200", description = "List of categories for the given page", content = {
            @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = CategoryResponse.class)))})
    public List<CategoryResponse> findAllPaginated(@RequestParam(value = "page", defaultValue = "0", required = false) Integer page,
                                                   @RequestParam(value = "pageSize", defaultValue = "10", required = false) Integer pageSize) {
        return service.findAll(page, pageSize);
    }
}