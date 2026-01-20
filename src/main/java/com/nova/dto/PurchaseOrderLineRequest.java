package com.nova.dto;

public class PurchaseOrderLineRequest {
    private String itemId;
    private Integer quantity;
    
    // getters & setters
	public String getItemId() {
		return itemId;
	}
	public void setItemId(String itemId) {
		this.itemId = itemId;
	}
	public Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
}
