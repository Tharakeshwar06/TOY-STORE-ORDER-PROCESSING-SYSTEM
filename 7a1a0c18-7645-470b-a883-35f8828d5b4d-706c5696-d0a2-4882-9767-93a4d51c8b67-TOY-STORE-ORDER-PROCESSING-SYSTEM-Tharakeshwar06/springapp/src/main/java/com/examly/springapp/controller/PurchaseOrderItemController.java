package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.PurchaseOrderItem;
import com.examly.springapp.service.PurchaseOrderItemService;

@RestController
@RequestMapping("/api/purchase-order-items")
public class PurchaseOrderItemController {

    public final PurchaseOrderItemService service;

    public PurchaseOrderItemController(PurchaseOrderItemService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<PurchaseOrderItem> createPurchaseOrderItem(@RequestBody PurchaseOrderItem p){
        try{
            PurchaseOrderItem poi=service.createPurchaseOrderItem(p);
            return ResponseEntity.status(201).body(poi);
        }
        catch(Exception e){
            return ResponseEntity.status(500).build();
        }
        
    }
    
    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<PurchaseOrderItem>> getPurchaseOrderItemsByOrderId(@PathVariable Long orderId){
        try{
            List<PurchaseOrderItem> p=service.getPurchaseOrderItemsByOrderId(orderId);
            return ResponseEntity.status(HttpStatus.OK).body(p);
            
        }catch(Exception e){
            return ResponseEntity.status(204).build();
        }
    }
    
    
}
