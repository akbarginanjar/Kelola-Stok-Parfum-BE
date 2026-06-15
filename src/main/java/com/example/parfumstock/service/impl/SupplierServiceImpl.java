package com.example.parfumstock.service.impl;

import com.example.parfumstock.dto.request.SupplierRequest;
import com.example.parfumstock.dto.response.SupplierResponse;
import com.example.parfumstock.entity.Supplier;
import com.example.parfumstock.exception.ResourceNotFoundException;
import com.example.parfumstock.repository.SupplierRepository;
import com.example.parfumstock.service.SupplierService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class SupplierServiceImpl implements SupplierService {

    private final SupplierRepository supplierRepository;

    @Override
    @Transactional
    public SupplierResponse create(SupplierRequest request) {
        Supplier supplier = Supplier.builder()
                .namaSupplier(request.getNamaSupplier())
                .nomorHp(request.getNomorHp())
                .email(request.getEmail())
                .status(request.getStatus())
                .build();
        supplier = supplierRepository.save(supplier);
        return mapToResponse(supplier);
    }

    @Override
    @Transactional(readOnly = true)
    public SupplierResponse getById(Long id) {
        Supplier supplier = supplierRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Supplier tidak ditemukan dengan ID: " + id));
        return mapToResponse(supplier);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<SupplierResponse> getAll(String search, Pageable pageable) {
        Page<Supplier> supplierPage;
        if (search != null && !search.trim().isEmpty()) {
            supplierPage = supplierRepository.findByNamaSupplierContainingIgnoreCase(search, pageable);
        } else {
            supplierPage = supplierRepository.findAll(pageable);
        }
        return supplierPage.map(this::mapToResponse);
    }

    @Override
    @Transactional
    public SupplierResponse update(Long id, SupplierRequest request) {
        Supplier supplier = supplierRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Supplier tidak ditemukan dengan ID: " + id));
        
        supplier.setNamaSupplier(request.getNamaSupplier());
        supplier.setNomorHp(request.getNomorHp());
        supplier.setEmail(request.getEmail());
        supplier.setStatus(request.getStatus());
        
        supplier = supplierRepository.save(supplier);
        return mapToResponse(supplier);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!supplierRepository.existsById(id)) {
            throw new ResourceNotFoundException("Supplier tidak ditemukan dengan ID: " + id);
        }
        supplierRepository.deleteById(id);
    }

    private SupplierResponse mapToResponse(Supplier supplier) {
        return SupplierResponse.builder()
                .id(supplier.getId())
                .namaSupplier(supplier.getNamaSupplier())
                .nomorHp(supplier.getNomorHp())
                .email(supplier.getEmail())
                .status(supplier.getStatus())
                .createdAt(supplier.getCreatedAt())
                .updatedAt(supplier.getUpdatedAt())
                .build();
    }
}
