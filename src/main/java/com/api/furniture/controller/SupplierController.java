package com.api.furniture.controller;

import com.api.furniture.dto.SupplierRequest;
import com.api.furniture.dto.SupplierResponse;
import com.api.furniture.service.SupplierService;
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
@RequestMapping("/api/v1/suppliers")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.DELETE, RequestMethod.PUT})
@Tag(name = "Suppliers", description = "Provides methods for managing suppliers")
public class SupplierController {

    private final SupplierService service;

    @GetMapping
    @Operation(summary = "Get all suppliers")
    @ApiResponse(responseCode = "200", description = "List of suppliers", content = {
            @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = SupplierResponse.class)))})
    public List<SupplierResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get supplier by ID")
    @ApiResponse(responseCode = "200", description = "Supplier found", content = {
            @Content(mediaType = "application/json", schema = @Schema(implementation = SupplierResponse.class))})
    @ApiResponse(responseCode = "404", description = "Supplier not found")
    public SupplierResponse findById(@PathVariable Integer id) {
        return service.findById(id);
    }

    @PostMapping
    @Operation(summary = "Create a new supplier")
    @ApiResponse(responseCode = "201", description = "Supplier created", content = {
            @Content(mediaType = "application/json", schema = @Schema(implementation = SupplierResponse.class))})
    public ResponseEntity<SupplierResponse> create(@Valid @RequestBody SupplierRequest request) {
        SupplierResponse created = service.create(request);
        return ResponseEntity
                .created(URI.create("/api/v1/suppliers/" + created.getId()))
                .body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing supplier")
    @ApiResponse(responseCode = "200", description = "Supplier updated", content = {
            @Content(mediaType = "application/json", schema = @Schema(implementation = SupplierResponse.class))})
    @ApiResponse(responseCode = "404", description = "Supplier not found")
    public SupplierResponse update(@PathVariable Integer id, @Valid @RequestBody SupplierRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete a supplier")
    @ApiResponse(responseCode = "204", description = "Supplier deleted")
    @ApiResponse(responseCode = "404", description = "Supplier not found")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }

    @GetMapping("/search/name/{name}")
    @Operation(summary = "Get supplier by name")
    @ApiResponse(responseCode = "200", description = "Supplier found", content = {
            @Content(mediaType = "application/json", schema = @Schema(implementation = SupplierResponse.class))})
    @ApiResponse(responseCode = "404", description = "Supplier not found")
    public SupplierResponse findByName(@PathVariable String name) {
        return service.findByName(name);
    }

    @GetMapping("/active")
    @Operation(summary = "Get all active suppliers")
    @ApiResponse(responseCode = "200", description = "List of active suppliers", content = {
            @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = SupplierResponse.class)))})
    public List<SupplierResponse> findAllActiveSuppliers() {
        return service.findAllActiveSuppliers();
    }

    @GetMapping("/search/email/{email}")
    @Operation(summary = "Get supplier by contact email")
    @ApiResponse(responseCode = "200", description = "Supplier found", content = {
            @Content(mediaType = "application/json", schema = @Schema(implementation = SupplierResponse.class))})
    @ApiResponse(responseCode = "404", description = "Supplier not found")
    public SupplierResponse findByContactEmail(@PathVariable String email) {
        return service.findByContactEmail(email);
    }

    @GetMapping("/search/contains/{name}")
    @Operation(summary = "Search suppliers by name containing")
    @ApiResponse(responseCode = "200", description = "List of matching suppliers", content = {
            @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = SupplierResponse.class)))})
    public List<SupplierResponse> findByNameContaining(@PathVariable String name) {
        return service.findByNameContaining(name);
    }

    @GetMapping(value = "/pagination", params = {"page", "pageSize"})
    @Operation(summary = "Get all suppliers with pagination")
    @ApiResponse(responseCode = "200", description = "List of suppliers for the given page", content = {
            @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = SupplierResponse.class)))})
    public List<SupplierResponse> findAllPaginated(@RequestParam(value = "page", defaultValue = "0", required = false) Integer page,
                                                   @RequestParam(value = "pageSize", defaultValue = "10", required = false) Integer pageSize) {
        return service.findAll(page, pageSize);
    }
}