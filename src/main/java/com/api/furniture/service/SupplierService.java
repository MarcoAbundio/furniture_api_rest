package com.api.furniture.service;

import com.api.furniture.dto.SupplierRequest;
import com.api.furniture.dto.SupplierResponse;
import java.util.List;

public interface SupplierService {
    List<SupplierResponse> findAll();
    List<SupplierResponse> findAll(int page, int pageSize);
    SupplierResponse findById(Integer id);
    SupplierResponse create(SupplierRequest request);
    SupplierResponse update(Integer id, SupplierRequest request);
    void delete(Integer id);
    
    // Métodos personalizados
    SupplierResponse findByName(String name);
    List<SupplierResponse> findAllActiveSuppliers();
    SupplierResponse findByContactEmail(String email);
    List<SupplierResponse> findByNameContaining(String name);
}