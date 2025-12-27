package com.swapnil.warehouse.inventory.inventory;

import org.springframework.stereotype.Component;

@Component
public class InventoryStrategyFactory {
    private final FEFOInventoryAllocationStrategy fefoStrategy;

    public InventoryStrategyFactory(FEFOInventoryAllocationStrategy fefoStrategy) {
        this.fefoStrategy = fefoStrategy;
    }

    public InventoryAllocationStrategy getStrategy(String name) {
        if (name == null || name.isBlank()) {
            return fefoStrategy;
        }
        if ("FEFO".equalsIgnoreCase(name)) {
            return fefoStrategy;
        }
        throw new IllegalArgumentException("Unknown strategy: " + name);
    }
}
