package com.nova.dto;

import com.nova.entity.OrderType;
import java.util.List;

public class PurchaseOrderRequest {

    private String supplierId;
    private OrderType orderType;
    private String warehouseId;
    private String storeId;
    private List<PurchaseOrderLineRequest> lines;
    
    // getters & setters
    
	public String getSupplierId() {
		return supplierId;
	}
	public void setSupplierId(String supplierId) {
		this.supplierId = supplierId;
	}
	public OrderType getOrderType() {
		return orderType;
	}
	public void setOrderType(OrderType orderType) {
		this.orderType = orderType;
	}
	public String getWarehouseId() {
		return warehouseId;
	}
	public void setWarehouseId(String warehouseId) {
		this.warehouseId = warehouseId;
	}
	public String getStoreId() {
		return storeId;
	}
	public void setStoreId(String storeId) {
		this.storeId = storeId;
	}
	public List<PurchaseOrderLineRequest> getLines() {
		return lines;
	}
	public void setLines(List<PurchaseOrderLineRequest> lines) {
		this.lines = lines;
	}

  
}
