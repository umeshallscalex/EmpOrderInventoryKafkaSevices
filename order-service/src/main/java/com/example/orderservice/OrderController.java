package com.example.orderservice;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderPublisher orderPublisher;

    public OrderController(OrderPublisher orderPublisher) {
        this.orderPublisher = orderPublisher;
    }

    @PostMapping
    public CompletableFuture<ResponseEntity<OrderEvent>> createOrder(
            @Valid @RequestBody CreateOrderRequest request) {
        return orderPublisher.publish(request)
                .thenApply(event -> ResponseEntity.accepted()
                        .body(event));
    }
}
