package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.PurchaseOrderItem;

public interface PurchaseOrderItemService {
    
    public PurchaseOrderItem createPurchaseOrderItem(PurchaseOrderItem p);

    public List<PurchaseOrderItem> getPurchaseOrderItemsByOrderId(Long orderId);

}
