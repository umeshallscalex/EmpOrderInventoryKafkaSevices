package com.example.demo;

import org.slf4j.Logger;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class EmployeeKafkaConsumer {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeKafkaConsumer.class);
    private final EmployeeMongoRepository employeeMongoRepository;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public EmployeeKafkaConsumer(EmployeeMongoRepository employeeMongoRepository) {
        this.employeeMongoRepository = employeeMongoRepository;
    }

    @KafkaListener(
            topics = "${app.kafka.employee-topic}",
            groupId = "${spring.kafka.consumer.group-id}")
    public void consumeEmployee(String message) throws JsonProcessingException {
        Employee employee = objectMapper.readValue(message, Employee.class);
        EmployeeDocument savedEmployee = employeeMongoRepository.save(EmployeeDocument.from(employee));
        logger.info("Saved employee consumed from Kafka to MongoDB: {}", savedEmployee);
    }

    @KafkaListener(
            topics = "${app.kafka.order-topic}",
            groupId = "${spring.kafka.consumer.group-id}")
    public void consumeOrder(String message) throws JsonProcessingException {
        OrderEvent order = objectMapper.readValue(message, OrderEvent.class);
        logger.info("Employee service received order {}: product={}, quantity={}, status={}",
                order.orderId(), order.productId(), order.quantity(), order.status());
    }

}
