package com.swapnil.warehouse.inventory.service;

import com.swapnil.warehouse.inventory.domain.InventoryBatch;
import com.swapnil.warehouse.inventory.domain.Product;
import com.swapnil.warehouse.inventory.dto.BatchDTO;
import com.swapnil.warehouse.inventory.dto.InventoryResponse;
import com.swapnil.warehouse.inventory.dto.UpdateInventoryRequest;
import com.swapnil.warehouse.inventory.dto.UpdateInventoryResponse;
import com.swapnil.warehouse.inventory.inventory.InventoryAllocationStrategy;
import com.swapnil.warehouse.inventory.inventory.InventoryStrategyFactory;
import com.swapnil.warehouse.inventory.repository.InventoryBatchRepository;
import com.swapnil.warehouse.inventory.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class InventoryService {

    private final InventoryBatchRepository batchRepository;
    private final ProductRepository productRepository;
    private final InventoryStrategyFactory strategyFactory;

    public InventoryService(InventoryBatchRepository batchRepository,
                            ProductRepository productRepository,
                            InventoryStrategyFactory strategyFactory) {
        this.batchRepository = batchRepository;
        this.productRepository = productRepository;
        this.strategyFactory = strategyFactory;
    }

    public InventoryResponse getInventoryForProduct(Long productId) {
        List<InventoryBatch> batches = batchRepository.findByProduct_IdOrderByExpiryDateAsc(productId);
        String productName = productRepository.findById(productId).map(Product::getName).orElse("");
        List<BatchDTO> dtos = batches.stream()
                .map(b -> new BatchDTO(b.getId(), b.getQuantity(), b.getExpiryDate()))
                .collect(Collectors.toList());
        return new InventoryResponse(productId, productName, dtos);
    }

    public UpdateInventoryResponse updateInventory(UpdateInventoryRequest request) {
        InventoryAllocationStrategy strategy = strategyFactory.getStrategy(request.getStrategy());
        List<Long> reserved = strategy.reserve(request.getProductId(), request.getQuantity());
        return new UpdateInventoryResponse(request.getProductId(), request.getQuantity(), reserved,
                "Order placed. Inventory reserved.");
    }
}
