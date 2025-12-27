package com.swapnil.warehouse.order.service;

import com.swapnil.warehouse.order.domain.OrderEntity;
import com.swapnil.warehouse.order.dto.PlaceOrderRequest;
import com.swapnil.warehouse.order.dto.PlaceOrderResponse;
import com.swapnil.warehouse.order.inventoryclient.InventoryClient;
import com.swapnil.warehouse.order.inventoryclient.InventoryResponse;
import com.swapnil.warehouse.order.inventoryclient.UpdateInventoryResponse;
import com.swapnil.warehouse.order.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final InventoryClient inventoryClient;

    public OrderService(OrderRepository orderRepository, InventoryClient inventoryClient) {
        this.orderRepository = orderRepository;
        this.inventoryClient = inventoryClient;
    }

    public PlaceOrderResponse placeOrder(PlaceOrderRequest request) {
        InventoryResponse inv = inventoryClient.getInventory(request.getProductId());
        if (inv == null) {
            throw new IllegalStateException("Product not found in inventory: " + request.getProductId());
        }

        UpdateInventoryResponse reserved = inventoryClient.reserve(request.getProductId(), request.getQuantity());

        OrderEntity order = new OrderEntity();
        order.setProductId(request.getProductId());
        order.setProductName(inv.getProductName());
        order.setQuantity(request.getQuantity());
        order.setStatus("PLACED");
        order.setOrderDate(LocalDate.now());
        order = orderRepository.save(order);

        return new PlaceOrderResponse(
                order.getId(),
                order.getProductId(),
                order.getProductName(),
                order.getQuantity(),
                order.getStatus(),
                reserved.getReservedFromBatchIds(),
                "Order placed. Inventory reserved."
        );
    }
}
