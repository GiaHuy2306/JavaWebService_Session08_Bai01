package com.ex01.controller;

import com.ex01.model.dto.StockRequestDTO;
import com.ex01.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping("/stock-in")
    public ResponseEntity<String> stockIn(
            @Valid @RequestBody StockRequestDTO dto) {

        productService.stockIn(
                dto.getSku(),
                dto.getQuantity()
        );

        return ResponseEntity.ok("Nhap hang vao kho thanh cong");
    }

    @PostMapping("/stock-out")
    public ResponseEntity<String> stockOut(
            @Valid @RequestBody StockRequestDTO dto) {

        productService.stockOut(
                dto.getSku(),
                dto.getQuantity()
        );

        return ResponseEntity.ok("Xuat hang khoi kho thanh cong");
    }

    @GetMapping("/inspect")
    public ResponseEntity<?> inspect() {

        return ResponseEntity.ok(
                productService.inspectInventory()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(
            @PathVariable Long id) {

        productService.deleteProduct(id);

        return ResponseEntity.ok("Da xoa thanh cong");
    }
}
