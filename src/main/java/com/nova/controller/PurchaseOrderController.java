package com.nova.controller;

import com.nova.dto.PurchaseOrderRequest;
import com.nova.entity.PurchaseOrder;
import com.nova.service.PurchaseOrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/purchase-orders")
public class PurchaseOrderController {

    private final PurchaseOrderService service;

    public PurchaseOrderController(PurchaseOrderService service) {
        this.service = service;
    }

    @PostMapping
    public PurchaseOrder create(@RequestBody PurchaseOrderRequest request) {
        return service.createOrder(request);
    }

    @GetMapping("/{poNumber}")
    public PurchaseOrder get(@PathVariable String poNumber) {
        return service.getOrder(poNumber);
    }

    @PutMapping("/{poNumber}/cancel")
    public PurchaseOrder cancel(@PathVariable String poNumber) {
        return service.cancelOrder(poNumber);
    }

    @PutMapping("/{poNumber}/reactivate")
    public PurchaseOrder reactivate(@PathVariable String poNumber) {
        return service.reactivateOrder(poNumber);
    }
}
