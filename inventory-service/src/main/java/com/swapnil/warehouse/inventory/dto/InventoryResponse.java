package com.swapnil.warehouse.inventory.dto;

import java.util.List;

public class InventoryResponse {
    private Long productId;
    private String productName;
    private List<BatchDTO> batches;

    public InventoryResponse() {}

    public InventoryResponse(Long productId, String productName, List<BatchDTO> batches) {
        this.productId = productId;
        this.productName = productName;
        this.batches = batches;
    }

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public List<BatchDTO> getBatches() { return batches; }
    public void setBatches(List<BatchDTO> batches) { this.batches = batches; }
}
