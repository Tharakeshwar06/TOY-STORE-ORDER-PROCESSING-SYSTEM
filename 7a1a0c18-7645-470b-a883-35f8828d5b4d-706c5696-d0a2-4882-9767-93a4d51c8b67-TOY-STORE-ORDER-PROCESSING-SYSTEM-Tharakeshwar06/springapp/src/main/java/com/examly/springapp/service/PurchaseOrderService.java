package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.PurchaseOrder;

public interface PurchaseOrderService {

    public PurchaseOrder createPurchaseOrder(PurchaseOrder p );

    public List<PurchaseOrder> getAllPurchaseOrders();
    
    public PurchaseOrder getPurchaseOrderById(Long id);
    
    public PurchaseOrder updatePurchaseOrder(Long id,PurchaseOrder purchaseOrder);
    
}
