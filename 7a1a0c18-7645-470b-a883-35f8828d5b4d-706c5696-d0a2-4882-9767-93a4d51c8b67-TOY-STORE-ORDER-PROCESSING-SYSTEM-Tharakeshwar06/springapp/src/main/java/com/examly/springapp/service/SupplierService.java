package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Supplier;

public interface SupplierService{
    
    public Supplier createSupplier(Supplier s);

    public List<Supplier> getAllSuppliers();

    public Supplier getSupplierById(Long id);

    public Supplier updateSupplier(Long id,Supplier supplier);
} 