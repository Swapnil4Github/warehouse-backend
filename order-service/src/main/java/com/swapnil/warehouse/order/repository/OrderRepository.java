package com.swapnil.warehouse.order.repository;

import com.swapnil.warehouse.order.domain.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<OrderEntity, Long> {
}
