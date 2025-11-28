package com.api.furniture.service.impl;

import com.api.furniture.dto.SupplierRequest;
import com.api.furniture.dto.SupplierResponse;
import com.api.furniture.mapper.SupplierMapper;
import com.api.furniture.model.Supplier;
import com.api.furniture.repository.SupplierRepository;
import com.api.furniture.service.SupplierService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class SupplierServiceImpl implements SupplierService {
    private final SupplierRepository repository;
    private final SupplierMapper mapper;

    @Override
    @Transactional
    public List<SupplierResponse> findAll() {
        return repository.findAll().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public List<SupplierResponse> findAll(int page, int pageSize) {
        Pageable pageReq = PageRequest.of(page, pageSize);
        Page<Supplier> suppliers = repository.findAll(pageReq);
        return suppliers.getContent().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public SupplierResponse findById(Integer id) {
        Supplier supplier = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Supplier not found: " + id));
        return mapper.toResponse(supplier);
    }

    @Override
    @Transactional
    public SupplierResponse create(SupplierRequest request) {
        Supplier supplier = mapper.toEntity(request);
        Supplier saved = repository.save(supplier);
        return mapper.toResponse(saved);
    }

    @Override
    @Transactional
    public SupplierResponse update(Integer id, SupplierRequest request) {
        Supplier existing = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Supplier not found: " + id));
        mapper.copyToEntity(request, existing);
        Supplier saved = repository.save(existing);
        return mapper.toResponse(saved);
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Supplier not found: " + id);
        }
        repository.deleteById(id);
    }

    @Override
    @Transactional
    public SupplierResponse findByName(String name) {
        Supplier supplier = repository.findByName(name)
                .orElseThrow(() -> new EntityNotFoundException("Supplier not found with name: " + name));
        return mapper.toResponse(supplier);
    }

    @Override
    @Transactional
    public List<SupplierResponse> findAllActiveSuppliers() {
        return repository.findAllActiveSuppliers().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public SupplierResponse findByContactEmail(String email) {
        Supplier supplier = repository.findByContactEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("Supplier not found with email: " + email));
        return mapper.toResponse(supplier);
    }

    @Override
    @Transactional
    public List<SupplierResponse> findByNameContaining(String name) {
        return repository.findByNameContaining(name).stream()
                .map(mapper::toResponse)
                .toList();
    }
}