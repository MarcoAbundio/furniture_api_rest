package com.api.furniture.mapper;

import com.api.furniture.model.Supplier;
import com.api.furniture.dto.SupplierRequest;
import com.api.furniture.dto.SupplierResponse;
import org.springframework.stereotype.Component;

@Component
public class SupplierMapper {
    
    public SupplierResponse toResponse(Supplier supplier) {
        return SupplierResponse.builder()
                .id(supplier.getId())
                .name(supplier.getName())
                .contactEmail(supplier.getContactEmail())
                .contactPhone(supplier.getContactPhone())
                .isActive(supplier.getIsActive())
                .build();
    }
    
    public Supplier toEntity(SupplierRequest supplierRequest) {
        Supplier supplier = new Supplier();
        supplier.setName(supplierRequest.getName());
        supplier.setContactEmail(supplierRequest.getContactEmail());
        supplier.setContactPhone(supplierRequest.getContactPhone());
        supplier.setIsActive(supplierRequest.getIsActive());
        return supplier;
    }
    
    public void copyToEntity(SupplierRequest supplierRequest, Supplier supplier) {
        if (supplierRequest.getName() != null) {
            supplier.setName(supplierRequest.getName());
        }
        if (supplierRequest.getContactEmail() != null) {
            supplier.setContactEmail(supplierRequest.getContactEmail());
        }
        if (supplierRequest.getContactPhone() != null) {
            supplier.setContactPhone(supplierRequest.getContactPhone());
        }
        if (supplierRequest.getIsActive() != null) {
            supplier.setIsActive(supplierRequest.getIsActive());
        }
    }
}