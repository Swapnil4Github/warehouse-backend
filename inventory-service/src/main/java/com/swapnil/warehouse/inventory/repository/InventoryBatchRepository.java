package com.swapnil.warehouse.inventory.repository;

import com.swapnil.warehouse.inventory.domain.InventoryBatch;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InventoryBatchRepository extends JpaRepository<InventoryBatch, Long> {
    List<InventoryBatch> findByProduct_IdOrderByExpiryDateAsc(Long productId);
}
