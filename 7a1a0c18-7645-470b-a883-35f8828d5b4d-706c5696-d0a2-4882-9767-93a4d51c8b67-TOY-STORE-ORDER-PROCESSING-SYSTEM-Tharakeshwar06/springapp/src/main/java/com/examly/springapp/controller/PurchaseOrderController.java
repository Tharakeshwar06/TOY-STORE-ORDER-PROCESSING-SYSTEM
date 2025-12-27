package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.PurchaseOrder;
import com.examly.springapp.service.PurchaseOrderService;

@RestController
@RequestMapping("/api/purchase-orders")
public class PurchaseOrderController {

    private final PurchaseOrderService service;

    public PurchaseOrderController(PurchaseOrderService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<PurchaseOrder> createPurchaseOrder(@RequestBody PurchaseOrder p){
        try{
            PurchaseOrder porder=service.createPurchaseOrder(p);
            return ResponseEntity.status(201).body(porder);
        }catch (Exception e) {
            return ResponseEntity.status(400).build();
        }
    }

    @GetMapping
    public ResponseEntity<List<PurchaseOrder>> getAllCustomerReturns(){
        try{
            List<PurchaseOrder> purchaseOrders=service.getAllPurchaseOrders();
            return ResponseEntity.status(200).body(purchaseOrders);
        }catch(Exception e){
            return ResponseEntity.status(204).build();
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<PurchaseOrder> getPurchaseOrderById(@PathVariable Long id){
        try{
            PurchaseOrder purchaseOrder=service.getPurchaseOrderById(id);
            return ResponseEntity.status(200).body(purchaseOrder);
        }catch(Exception e){
            return ResponseEntity.status(404).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<PurchaseOrder> updatePurchaseOrder(@PathVariable Long id,@RequestBody PurchaseOrder p){
        try{
            PurchaseOrder purchaseOrder=service.updatePurchaseOrder(id, p);
            return ResponseEntity.status(200).body(purchaseOrder);
        }catch(Exception e){
            return ResponseEntity.status(404).build();
        }
    }
}
