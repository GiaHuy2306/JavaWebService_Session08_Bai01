package com.ex01.service;

import com.ex01.model.dto.InventorySummaryDTO;

public interface ProductService {

    void stockIn(String sku, Integer quantity);

    void stockOut(String sku, Integer quantity);

    InventorySummaryDTO inspectInventory();

    void deleteProduct(Long id);
}
