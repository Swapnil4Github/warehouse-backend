package com.swapnil.warehouse.inventory.dto;

import java.util.List;

public class UpdateInventoryResponse {
    private Long productId;
    private int quantity;
    private List<Long> reservedFromBatchIds;
    private String message;

    public UpdateInventoryResponse() {}

    public UpdateInventoryResponse(Long productId, int quantity, List<Long> reservedFromBatchIds, String message) {
        this.productId = productId;
        this.quantity = quantity;
        this.reservedFromBatchIds = reservedFromBatchIds;
        this.message = message;
    }

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public List<Long> getReservedFromBatchIds() { return reservedFromBatchIds; }
    public void setReservedFromBatchIds(List<Long> reservedFromBatchIds) { this.reservedFromBatchIds = reservedFromBatchIds; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
