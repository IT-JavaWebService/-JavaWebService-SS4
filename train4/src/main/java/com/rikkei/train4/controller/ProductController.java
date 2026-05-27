package com.rikkei.train4.controller;

import com.rikkei.train4.dto.request.ProductRequestDto;
import com.rikkei.train4.dto.response.ApiResponse;
import com.rikkei.train4.dto.response.ProductResponseDto;
import com.rikkei.train4.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

public class ProductController {

    private final ProductService productService;

    @GetMapping
    public ResponseEntity<List<ProductResponseDto>> getProducts() {
        List<ProductResponseDto> products = productService.getProducts();
        return ResponseEntity.ok(ApiResponse.response("GET PRODUCTS SUCCSESS", products);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ProductResponseDto>> createProducts(@RequestBody ProductRequestDto requestDto) {
        ProductResponseDto requestDto = productService.createProduct(requestDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.response("Product created success", responseDto))
    }
}
