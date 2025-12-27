package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.PurchaseOrderItem;
import com.examly.springapp.repository.PurchaseOrderItemRepo;

@Service
public class PurchaseOrderItemServiceImpl implements PurchaseOrderItemService{

    private final PurchaseOrderItemRepo repo;

    public PurchaseOrderItemServiceImpl(PurchaseOrderItemRepo repo) {
        this.repo = repo;
    }

    public PurchaseOrderItem createPurchaseOrderItem(PurchaseOrderItem p){
        return repo.save(p);
    }

    public List<PurchaseOrderItem> getPurchaseOrderItemsByOrderId(Long orderId){
        List<PurchaseOrderItem> p=repo.findByOrderId(orderId);
        return p;
    }
    
}
