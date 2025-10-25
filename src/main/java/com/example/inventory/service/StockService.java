package com.example.inventory.service;

import com.example.inventory.exception.ResourceNotFoundException;
import com.example.inventory.model.Product;
import com.example.inventory.model.Stock;
import com.example.inventory.repository.ProductRepository;
import com.example.inventory.repository.StockRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StockService {

    private final StockRepository stockRepository;
    private final ProductRepository productRepository;

    // Create new stock for a product
    public Stock createStock(Long productId, int quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id " + productId));

        // Check if stock already exists for this product
        Stock existingStock = stockRepository.findByProduct(product);
        if (existingStock != null) {
            throw new IllegalArgumentException("Stock already exists for product id " + productId);
        }

        Stock stock = Stock.builder()
                .product(product)
                .quantity(quantity)
                .build();

        return stockRepository.save(stock);
    }

    // Get stock by its ID
    public Stock getStockById(Long id) {
        return stockRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Stock not found with id " + id));
    }

    // Get all stocks
    public List<Stock> getAllStocks() {
        return stockRepository.findAll();
    }

    // Update stock quantity
    public Stock updateStock(Long id, int quantity) {
        Stock stock = stockRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Stock not found with id " + id));

        stock.setQuantity(quantity);
        return stockRepository.save(stock);
    }

    // Delete stock by ID
    public void deleteStock(Long id) {
        Stock stock = stockRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Stock not found with id " + id));
        stockRepository.delete(stock);
    }
}
