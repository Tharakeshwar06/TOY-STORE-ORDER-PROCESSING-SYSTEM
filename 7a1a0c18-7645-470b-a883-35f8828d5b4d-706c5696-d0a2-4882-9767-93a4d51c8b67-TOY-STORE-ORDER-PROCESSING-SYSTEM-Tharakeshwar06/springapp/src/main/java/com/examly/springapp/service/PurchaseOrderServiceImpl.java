package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.examly.springapp.model.Product;
import com.examly.springapp.model.PurchaseOrder;
import com.examly.springapp.repository.PurchaseOrderRepo;


@Service
public class PurchaseOrderServiceImpl implements PurchaseOrderService{

    private final PurchaseOrderRepo repo;

    public PurchaseOrderServiceImpl(PurchaseOrderRepo repo) {
        this.repo = repo;
    }

    public PurchaseOrder createPurchaseOrder(PurchaseOrder p ){
        return repo.save(p);
    }

    public List<PurchaseOrder> getAllPurchaseOrders(){
        List<PurchaseOrder> purchaseOrders=repo.findAll();
        if(purchaseOrders.isEmpty()){
            throw new RuntimeException("No purchase order");
        }
        else{
            return purchaseOrders;
        }
    }
    
    public PurchaseOrder getPurchaseOrderById(Long id){
        Optional<PurchaseOrder> p=repo.findById(id);
        if(p.isPresent()){
            return p.get();
        }else{
            throw new RuntimeException("No purchase order");
        }
    }
    
    public PurchaseOrder updatePurchaseOrder(Long id,PurchaseOrder purchaseOrder){
        PurchaseOrder existingtPurchaseOrder=repo.findById(id).orElseThrow(()->new RuntimeException("No file found"));
        existingtPurchaseOrder.setOrderDate(purchaseOrder.getOrderDate());
        existingtPurchaseOrder.setOrderNumber(purchaseOrder.getOrderNumber());
        existingtPurchaseOrder.setStatus(purchaseOrder.getStatus());
        existingtPurchaseOrder.setSupplier(purchaseOrder.getSupplier());

        return repo.save(existingtPurchaseOrder);
    }
}
