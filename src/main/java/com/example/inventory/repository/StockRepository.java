package com.example.inventory.repository;

import com.example.inventory.model.Stock;
import com.example.inventory.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockRepository extends JpaRepository<Stock, Long> {
    // Find stock by product
    Stock findByProduct(Product product);
}
