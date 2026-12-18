package com.example.orderservice;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Service
public class OrderPublisher {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final String topic;

    public OrderPublisher(
            KafkaTemplate<String, String> kafkaTemplate,
            @Value("${app.kafka.order-topic}") String topic) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    public CompletableFuture<OrderEvent> publish(CreateOrderRequest request) {
        OrderEvent event = new OrderEvent(
                UUID.randomUUID().toString(),
                request.productId(),
                request.quantity(),
                Instant.now().toString(),
                OrderStatus.PENDING);
        try {
            String message = objectMapper.writeValueAsString(event);
            return kafkaTemplate.send(topic, event.orderId(), message)
                    .thenApply(ignored -> event);
        } catch (JsonProcessingException exception) {
            throw new IllegalStateException("Could not serialize order event", exception);
        }
    }
}
