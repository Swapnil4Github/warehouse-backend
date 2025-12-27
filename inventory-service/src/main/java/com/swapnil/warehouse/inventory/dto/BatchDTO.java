package com.swapnil.warehouse.inventory.dto;

import java.time.LocalDate;

public class BatchDTO {
    private Long batchId;
    private int quantity;
    private LocalDate expiryDate;

    public BatchDTO() {}

    public BatchDTO(Long batchId, int quantity, LocalDate expiryDate) {
        this.batchId = batchId;
        this.quantity = quantity;
        this.expiryDate = expiryDate;
    }

    public Long getBatchId() { return batchId; }
    public void setBatchId(Long batchId) { this.batchId = batchId; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public LocalDate getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDate expiryDate) { this.expiryDate = expiryDate; }
}
