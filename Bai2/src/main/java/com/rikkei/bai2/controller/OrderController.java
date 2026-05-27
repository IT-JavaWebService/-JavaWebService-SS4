package com.rikkei.bai2.controller;

import com.rikkei.bai2.entity.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody Order newOrder) {
        String randomId = UUID.randomUUID().toString();
        newOrder.setOrderId(randomId);
        return new ResponseEntity<>(newOrder, HttpStatus.CREATED);
    }
}
