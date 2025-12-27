package com.swapnil.warehouse.order.controller;

import com.swapnil.warehouse.order.dto.PlaceOrderRequest;
import com.swapnil.warehouse.order.dto.PlaceOrderResponse;
import com.swapnil.warehouse.order.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<PlaceOrderResponse> placeOrder(@RequestBody PlaceOrderRequest request) {
        return ResponseEntity.ok(orderService.placeOrder(request));
    }
}
