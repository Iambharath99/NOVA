package com.nova.service;

import com.nova.dto.PurchaseOrderRequest;
import com.nova.entity.PurchaseOrder;

public interface PurchaseOrderService {

    PurchaseOrder createOrder(PurchaseOrderRequest request);
    PurchaseOrder getOrder(String poNumber);
    PurchaseOrder cancelOrder(String poNumber);
    PurchaseOrder reactivateOrder(String poNumber);
}
