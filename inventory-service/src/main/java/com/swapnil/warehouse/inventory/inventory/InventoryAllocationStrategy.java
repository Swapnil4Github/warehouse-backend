package com.swapnil.warehouse.inventory.inventory;

import java.util.List;

public interface InventoryAllocationStrategy {
    List<Long> reserve(Long productId, int quantity);
}
