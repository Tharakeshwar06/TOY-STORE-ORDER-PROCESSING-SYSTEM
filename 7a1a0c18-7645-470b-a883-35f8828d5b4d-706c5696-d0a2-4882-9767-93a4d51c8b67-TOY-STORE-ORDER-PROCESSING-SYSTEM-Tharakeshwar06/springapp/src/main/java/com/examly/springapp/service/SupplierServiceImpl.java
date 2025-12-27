package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Supplier;
import com.examly.springapp.repository.SupplierRepo;

@Service
public class SupplierServiceImpl implements SupplierService{
    
     private final SupplierRepo supplierRepository;

    public SupplierServiceImpl(SupplierRepo supplierRepository) {
        this.supplierRepository = supplierRepository;
    }

    public Supplier createSupplier(Supplier s){
        return supplierRepository.save(s);
    }
    
    public List<Supplier> getAllSuppliers(){
        List<Supplier> supplier=supplierRepository.findAll();
        if(supplier.isEmpty()){
            throw new RuntimeException("No supplier found");
        }
        else{
            return supplier;
        }
    }

    public Supplier getSupplierById(Long id){
        Optional<Supplier>sup=supplierRepository.findById(id);
        if(sup.isPresent()){
            return sup.get();
        }else{
            throw new RuntimeException("No supplier found");
        }
    }
    
    public Supplier updateSupplier(Long id,Supplier supplier){
        Supplier existingSupplier=supplierRepository.findById(id).orElseThrow(()->new RuntimeException("No Supplier found"));
        existingSupplier.setAddress(supplier.getAddress());
        existingSupplier.setContactNumber(supplier.getContactNumber());
        existingSupplier.setEmail(supplier.getEmail());
        existingSupplier.setSupplierName(supplier.getSupplierName());

        return supplierRepository.save(existingSupplier);
    }

}
