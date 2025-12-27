package com.swapnil.warehouse.inventory.inventory;

import com.swapnil.warehouse.inventory.domain.InventoryBatch;
import com.swapnil.warehouse.inventory.repository.InventoryBatchRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class FEFOInventoryAllocationStrategy implements InventoryAllocationStrategy {

    private final InventoryBatchRepository batchRepository;

    public FEFOInventoryAllocationStrategy(InventoryBatchRepository batchRepository) {
        this.batchRepository = batchRepository;
    }

    @Override
    @Transactional
    public List<Long> reserve(Long productId, int quantity) {
        List<InventoryBatch> batches = batchRepository.findByProduct_IdOrderByExpiryDateAsc(productId);
        int remaining = quantity;
        List<Long> reservedBatchIds = new ArrayList<>();
        for (InventoryBatch b : batches) {
            if (remaining <= 0) break;
            if (b.getQuantity() <= 0) continue;
            int take = Math.min(b.getQuantity(), remaining);
            if (take > 0) {
                b.setQuantity(b.getQuantity() - take);
                batchRepository.save(b);
                reservedBatchIds.add(b.getId());
                remaining -= take;
            }
        }
        if (remaining > 0) {
            throw new IllegalStateException("Insufficient inventory for product " + productId);
        }
        return reservedBatchIds;
    }
}
