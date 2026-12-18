package com.example.orderservice;

public record OrderEvent(
        String orderId,
        String productId,
        int quantity,
        String createdAt,
        OrderStatus status) {
}
