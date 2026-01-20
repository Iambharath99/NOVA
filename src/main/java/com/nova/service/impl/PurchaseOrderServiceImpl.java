package com.nova.service.impl;

import com.nova.dto.*;
import com.nova.entity.*;
import com.nova.exception.ResourceNotFoundException;
import com.nova.repository.PurchaseOrderRepository;
import com.nova.service.PurchaseOrderService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.stream.Collectors;

@Service
public class PurchaseOrderServiceImpl implements PurchaseOrderService {

    private final PurchaseOrderRepository repository;

    public PurchaseOrderServiceImpl(PurchaseOrderRepository repository) {
        this.repository = repository;
    }

    @Override
    public PurchaseOrder createOrder(PurchaseOrderRequest request) {

        PurchaseOrder po = new PurchaseOrder();
        po.setPoNumber(generatePoNumber());
        po.setSupplierId(request.getSupplierId());
        po.setOrderType(request.getOrderType());
        po.setWarehouseId(request.getWarehouseId());
        po.setStoreId(request.getStoreId());
        po.setStatus(OrderStatus.CREATED);
        po.setCreatedDate(LocalDate.now());

        po.setLines(
            request.getLines().stream().map(l -> {
                PurchaseOrderLine line = new PurchaseOrderLine();
                line.setItemId(l.getItemId());
                line.setQuantity(l.getQuantity());
                return line;
            }).collect(Collectors.toList())
        );

        return repository.save(po);
    }

    @Override
    public PurchaseOrder getOrder(String poNumber) {
        return repository.findById(poNumber)
                .orElseThrow(() -> new ResourceNotFoundException("PO not found"));
    }

    @Override
    public PurchaseOrder cancelOrder(String poNumber) {
        PurchaseOrder po = getOrder(poNumber);
        po.setStatus(OrderStatus.CANCELLED);
        return repository.save(po);
    }

    @Override
    public PurchaseOrder reactivateOrder(String poNumber) {
        PurchaseOrder po = getOrder(poNumber);
        po.setStatus(OrderStatus.REACTIVATED);
        return repository.save(po);
    }

    private String generatePoNumber() {
        return String.valueOf((long)(Math.random() * 1_000_000_0000L));
    }
}
