package com.api.furniture.controller;

import com.api.furniture.dto.InventoryRequest;
import com.api.furniture.dto.InventoryResponse;
import com.api.furniture.service.InventoryService;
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
@RequestMapping("/api/v1/inventory")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.DELETE, RequestMethod.PUT})
@Tag(name = "Inventory", description = "Provides methods for managing inventory")
public class InventoryController {

    private final InventoryService service;

    @GetMapping
    @Operation(summary = "Get all inventory records")
    @ApiResponse(responseCode = "200", description = "List of inventory records", content = {
            @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = InventoryResponse.class)))})
    public List<InventoryResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get inventory record by ID")
    @ApiResponse(responseCode = "200", description = "Inventory record found", content = {
            @Content(mediaType = "application/json", schema = @Schema(implementation = InventoryResponse.class))})
    @ApiResponse(responseCode = "404", description = "Inventory record not found")
    public InventoryResponse findById(@PathVariable Integer id) {
        return service.findById(id);
    }

    @PostMapping
    @Operation(summary = "Create a new inventory record")
    @ApiResponse(responseCode = "201", description = "Inventory record created", content = {
            @Content(mediaType = "application/json", schema = @Schema(implementation = InventoryResponse.class))})
    public ResponseEntity<InventoryResponse> create(@Valid @RequestBody InventoryRequest request) {
        InventoryResponse created = service.create(request);
        return ResponseEntity
                .created(URI.create("/api/v1/inventory/" + created.getId()))
                .body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing inventory record")
    @ApiResponse(responseCode = "200", description = "Inventory record updated", content = {
            @Content(mediaType = "application/json", schema = @Schema(implementation = InventoryResponse.class))})
    @ApiResponse(responseCode = "404", description = "Inventory record not found")
    public InventoryResponse update(@PathVariable Integer id, @Valid @RequestBody InventoryRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete an inventory record")
    @ApiResponse(responseCode = "204", description = "Inventory record deleted")
    @ApiResponse(responseCode = "404", description = "Inventory record not found")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }

    @GetMapping("/product/{productId}")
    @Operation(summary = "Get inventory by product ID")
    @ApiResponse(responseCode = "200", description = "Inventory record found", content = {
            @Content(mediaType = "application/json", schema = @Schema(implementation = InventoryResponse.class))})
    @ApiResponse(responseCode = "404", description = "Inventory record not found for the given product")
    public InventoryResponse findByProductId(@PathVariable Integer productId) {
        return service.findByProductId(productId);
    }

    @GetMapping("/low-stock")
    @Operation(summary = "Get all low stock items")
    @ApiResponse(responseCode = "200", description = "List of low stock items", content = {
            @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = InventoryResponse.class)))})
    public List<InventoryResponse> findLowStockItems() {
        return service.findLowStockItems();
    }

    @GetMapping("/out-of-stock")
    @Operation(summary = "Get all out of stock items")
    @ApiResponse(responseCode = "200", description = "List of out of stock items", content = {
            @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = InventoryResponse.class)))})
    public List<InventoryResponse> findOutOfStockItems() {
        return service.findOutOfStockItems();
    }

    @GetMapping("/available")
    @Operation(summary = "Get all available stock items")
    @ApiResponse(responseCode = "200", description = "List of available stock items", content = {
            @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = InventoryResponse.class)))})
    public List<InventoryResponse> findAvailableStock() {
        return service.findAvailableStock();
    }

    @PutMapping("/decrease-stock")
    @Operation(summary = "Decrease stock for a product")
    @ApiResponse(responseCode = "200", description = "Stock decreased successfully")
    @ApiResponse(responseCode = "404", description = "Inventory record not found")
    @ApiResponse(responseCode = "400", description = "Insufficient stock")
    public void decreaseStock(@RequestParam Integer productId, @RequestParam Integer quantity) {
        service.decreaseStock(productId, quantity);
    }

    @GetMapping(value = "/pagination", params = {"page", "pageSize"})
    @Operation(summary = "Get all inventory records with pagination")
    @ApiResponse(responseCode = "200", description = "List of inventory records for the given page", content = {
            @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = InventoryResponse.class)))})
    public List<InventoryResponse> findAllPaginated(@RequestParam(value = "page", defaultValue = "0", required = false) Integer page,
                                                    @RequestParam(value = "pageSize", defaultValue = "10", required = false) Integer pageSize) {
        return service.findAll(page, pageSize);
    }
}