package com.swapnil.warehouse.inventory.controller;

import com.swapnil.warehouse.inventory.dto.InventoryResponse;
import com.swapnil.warehouse.inventory.dto.UpdateInventoryRequest;
import com.swapnil.warehouse.inventory.dto.UpdateInventoryResponse;
import com.swapnil.warehouse.inventory.service.InventoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping("/{productId}")
    public ResponseEntity<InventoryResponse> getInventory(@PathVariable Long productId) {
        return ResponseEntity.ok(inventoryService.getInventoryForProduct(productId));
    }

    @PostMapping("/update")
    public ResponseEntity<UpdateInventoryResponse> updateInventory(@RequestBody UpdateInventoryRequest request) {
        return ResponseEntity.ok(inventoryService.updateInventory(request));
    }
}
