package com.rikkei.bai4.controller;

import com.rikkei.bai4.entity.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private static final List<Product> productDatabase = new ArrayList<>();

    static {
        productDatabase.add(new Product("P001", "Điện thoại iPhone 15", 25000000, 50));
        productDatabase.add(new Product("P002", "Laptop ASUS ROG", 35000000, 20));
        productDatabase.add(new Product("P003", "Bàn phím cơ Cơ", 1500000, 100));
    }


    @PutMapping("/{productId}")
    public ResponseEntity<?> updateProduct(
            @PathVariable("productId") String productId,
            @RequestBody Product updatedProduct) {

        Optional<Product> existingProductOpt = productDatabase.stream()
                .filter(p -> p.getId().equalsIgnoreCase(productId))
                .findFirst();

        if (existingProductOpt.isEmpty()) {
            // Trả về lỗi 404 nếu không tìm thấy ID kèm thông báo rõ ràng
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Thất bại", "message", "Không tìm thấy sản phẩm có mã: " + productId));
        }

        Product productToUpdate = existingProductOpt.get();
        productToUpdate.setName(updatedProduct.getName());
        productToUpdate.setPrice(updatedProduct.getPrice());
        productToUpdate.setQuantity(updatedProduct.getQuantity());

        return ResponseEntity.ok(productToUpdate);
    }


    @DeleteMapping("/{productId}")
    public ResponseEntity<?> deleteProduct(@PathVariable("productId") String productId) {

        Optional<Product> existingProductOpt = productDatabase.stream()
                .filter(p -> p.getId().equalsIgnoreCase(productId))
                .findFirst();

        if (existingProductOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Thất bại", "message", "Không thể xóa. Không tìm thấy sản phẩm mã: " + productId));
        }

        productDatabase.remove(existingProductOpt.get());

        return ResponseEntity.ok(Map.of(
                "status", "Thành công",
                "message", "Sản phẩm có mã " + productId + " đã được xóa khỏi hệ thống kho."
        ));
    }
}