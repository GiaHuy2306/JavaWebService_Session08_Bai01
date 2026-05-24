package com.ex01.service.impl;

import com.ex01.model.dto.InventorySummaryDTO;
import com.ex01.model.entity.Product;
import com.ex01.repository.ProductRepository;
import com.ex01.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public void stockIn(String sku, Integer quantity) {

        int updated = productRepository.stockIn(sku, quantity);

        if (updated == 0) {
            throw new RuntimeException("Khong tim thay san pham");
        }
    }

    @Override
    public void stockOut(String sku, Integer quantity) {

        int updated = productRepository.stockOut(sku, quantity);

        if (updated == 0) {
            throw new RuntimeException("Khong du hang hoac san pham khong ton tai");
        }
    }

    @Override
    public InventorySummaryDTO inspectInventory() {

        List<Product> products = productRepository.findAll();

        int totalQty = products.stream()
                .mapToInt(Product::getQuantity)
                .sum();

        double totalValue = products.stream()
                .mapToDouble(p -> p.getQuantity() * p.getPrice())
                .sum();

        return new InventorySummaryDTO(totalQty, totalValue);
    }

    @Override
    public void deleteProduct(Long id) {

        productRepository.deleteById(id);
    }
}
