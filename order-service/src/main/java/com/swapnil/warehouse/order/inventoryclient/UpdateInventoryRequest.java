package com.swapnil.warehouse.order.inventoryclient;

public class UpdateInventoryRequest {
    private Long productId;
    private int quantity;
    private String strategy;

    public UpdateInventoryRequest() {}

    public UpdateInventoryRequest(Long productId, int quantity, String strategy) {
        this.productId = productId;
        this.quantity = quantity;
        this.strategy = strategy;
    }

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String getStrategy() { return strategy; }
    public void setStrategy(String strategy) { this.strategy = strategy; }
}
