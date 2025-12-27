package com.swapnil.warehouse.inventory.inventory;

import com.swapnil.warehouse.inventory.domain.InventoryBatch;
import com.swapnil.warehouse.inventory.domain.Product;
import com.swapnil.warehouse.inventory.repository.InventoryBatchRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class FEFOInventoryAllocationStrategyTest {

    private InventoryBatchRepository batchRepository;
    private FEFOInventoryAllocationStrategy strategy;

    @BeforeEach
    void setUp() {
        batchRepository = mock(InventoryBatchRepository.class);
        strategy = new FEFOInventoryAllocationStrategy(batchRepository);
    }

    @Test
    void reservesFromEarliestExpiringBatches() {
        Long productId = 1002L;
        Product p = new Product(productId, "Smartphone");
        InventoryBatch b1 = new InventoryBatch(p, 2, LocalDate.parse("2026-05-01"));
        b1.setId(9L);
        InventoryBatch b2 = new InventoryBatch(p, 5, LocalDate.parse("2026-11-15"));
        b2.setId(10L);
        when(batchRepository.findByProduct_IdOrderByExpiryDateAsc(productId))
                .thenReturn(Arrays.asList(b1, b2));

        List<Long> reserved = strategy.reserve(productId, 3);

        assertEquals(Arrays.asList(9L, 10L), reserved);
        // verify quantities updated and saved
        ArgumentCaptor<InventoryBatch> captor = ArgumentCaptor.forClass(InventoryBatch.class);
        verify(batchRepository, times(2)).save(captor.capture());
        List<InventoryBatch> saved = captor.getAllValues();
        // b1 reduced from 2 -> 0, b2 reduced from 5 -> 4
        assertEquals(0, saved.get(0).getQuantity());
        assertEquals(4, saved.get(1).getQuantity());
    }

    @Test
    void throwsWhenInsufficientInventory() {
        Long productId = 1004L;
        Product p = new Product(productId, "Headphones");
        InventoryBatch b1 = new InventoryBatch(p, 1, LocalDate.parse("2026-06-01"));
        b1.setId(6L);
        when(batchRepository.findByProduct_IdOrderByExpiryDateAsc(productId))
                .thenReturn(List.of(b1));
        assertThrows(IllegalStateException.class, () -> strategy.reserve(productId, 3));
    }
}
