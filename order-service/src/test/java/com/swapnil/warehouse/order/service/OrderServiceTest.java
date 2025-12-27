package com.swapnil.warehouse.order.service;

import com.swapnil.warehouse.order.domain.OrderEntity;
import com.swapnil.warehouse.order.dto.PlaceOrderRequest;
import com.swapnil.warehouse.order.dto.PlaceOrderResponse;
import com.swapnil.warehouse.order.inventoryclient.InventoryClient;
import com.swapnil.warehouse.order.inventoryclient.InventoryResponse;
import com.swapnil.warehouse.order.inventoryclient.UpdateInventoryResponse;
import com.swapnil.warehouse.order.repository.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class OrderServiceTest {

    private OrderRepository orderRepository;
    private InventoryClient inventoryClient;
    private OrderService orderService;

    @BeforeEach
    void setUp() {
        orderRepository = mock(OrderRepository.class);
        inventoryClient = mock(InventoryClient.class);
        orderService = new OrderService(orderRepository, inventoryClient);
    }

    @Test
    void placeOrder_success() {
        PlaceOrderRequest req = new PlaceOrderRequest(1002L, 3);
        InventoryResponse inv = new InventoryResponse();
        inv.setProductId(1002L);
        inv.setProductName("Smartphone");
        when(inventoryClient.getInventory(1002L)).thenReturn(inv);

        UpdateInventoryResponse u = new UpdateInventoryResponse();
        u.setProductId(1002L); u.setQuantity(3); u.setReservedFromBatchIds(List.of(9L));
        when(inventoryClient.reserve(1002L, 3)).thenReturn(u);

        OrderEntity persisted = new OrderEntity();
        persisted.setId(5012L);
        persisted.setProductId(1002L);
        persisted.setProductName("Smartphone");
        persisted.setQuantity(3);
        persisted.setStatus("PLACED");
        when(orderRepository.save(any(OrderEntity.class))).thenReturn(persisted);

        PlaceOrderResponse resp = orderService.placeOrder(req);
        assertEquals(5012L, resp.getOrderId());
        assertEquals(1002L, resp.getProductId());
        assertEquals("Smartphone", resp.getProductName());
        assertEquals(3, resp.getQuantity());
        assertEquals("PLACED", resp.getStatus());
        assertEquals(List.of(9L), resp.getReservedFromBatchIds());
    }

    @Test
    void placeOrder_noInventory() {
        PlaceOrderRequest req = new PlaceOrderRequest(9999L, 1);
        when(inventoryClient.getInventory(9999L)).thenReturn(null);
        assertThrows(IllegalStateException.class, () -> orderService.placeOrder(req));
    }
}
