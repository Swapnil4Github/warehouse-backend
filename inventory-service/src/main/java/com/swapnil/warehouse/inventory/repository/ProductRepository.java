package com.swapnil.warehouse.inventory.repository;

import com.swapnil.warehouse.inventory.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
