package com.example.demo;

public record OrderEvent(
        String orderId,
        String productId,
        int quantity,
        String createdAt,
        OrderStatus status) {
}
