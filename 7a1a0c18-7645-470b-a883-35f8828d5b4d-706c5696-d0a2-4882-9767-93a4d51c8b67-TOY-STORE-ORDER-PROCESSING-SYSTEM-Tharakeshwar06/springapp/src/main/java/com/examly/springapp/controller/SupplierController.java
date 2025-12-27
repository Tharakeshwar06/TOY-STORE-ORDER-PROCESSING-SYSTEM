package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Supplier;
import com.examly.springapp.service.SupplierService;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {

    private final SupplierService supplierService;

    public SupplierController(SupplierService supplierService) {
        this.supplierService = supplierService;
    }

    @PostMapping
    public ResponseEntity<Supplier> createSupplier(@RequestBody Supplier sup)
    {
        try{
            Supplier supplier=supplierService.createSupplier(sup);
            return ResponseEntity.status(HttpStatus.CREATED).body(supplier);
        }catch(Exception e){
            return ResponseEntity.status(500).build();
        }
    }

    @GetMapping
    public ResponseEntity<List<Supplier>> getAllSuppliers(){
        try{
            List<Supplier> suppliers=supplierService.getAllSuppliers();
            return ResponseEntity.status(HttpStatus.OK).body(suppliers);
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Supplier> getSupplierById(@PathVariable Long id){
        try{
            Supplier sup=supplierService.getSupplierById(id);
            return ResponseEntity.status(HttpStatus.OK).body(sup);
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Supplier> updateSupplier(@PathVariable Long id,@RequestBody Supplier supplier){
        try{
            Supplier s=supplierService.updateSupplier(id,supplier);
            return ResponseEntity.status(200).body(s);
        }
        catch(Exception e){
            return ResponseEntity.status(404).build();
        }
    }
    
}
