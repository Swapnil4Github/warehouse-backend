package com.swapnil.warehouse.order.inventoryclient;

import java.util.List;

public class InventoryResponse {
    private Long productId;
    private String productName;
    private List<InventoryBatchDTO> batches;

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }
    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }
    public List<InventoryBatchDTO> getBatches() { return batches; }
    public void setBatches(List<InventoryBatchDTO> batches) { this.batches = batches; }

    public static class InventoryBatchDTO {
        private Long batchId;
        private int quantity;
        private java.time.LocalDate expiryDate;
        public Long getBatchId() { return batchId; }
        public void setBatchId(Long batchId) { this.batchId = batchId; }
        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
        public java.time.LocalDate getExpiryDate() { return expiryDate; }
        public void setExpiryDate(java.time.LocalDate expiryDate) { this.expiryDate = expiryDate; }
    }
}
