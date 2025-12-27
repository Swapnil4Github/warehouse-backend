package com.swapnil.warehouse.inventory.domain;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "inventory_batch")
public class InventoryBatch {
    @Id
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "product_id")
    private Product product;

    private int quantity;

    @Column(name = "expiry_date")
    private LocalDate expiryDate;

    public InventoryBatch() {}

    public InventoryBatch(Product product, int quantity, LocalDate expiryDate) {
        this.product = product;
        this.quantity = quantity;
        this.expiryDate = expiryDate;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public LocalDate getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDate expiryDate) { this.expiryDate = expiryDate; }
}
