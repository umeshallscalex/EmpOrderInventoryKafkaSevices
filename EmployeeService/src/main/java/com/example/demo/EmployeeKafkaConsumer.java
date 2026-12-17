package com.example.demo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class EmployeeKafkaConsumer {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeKafkaConsumer.class);
    private final EmployeeMongoRepository employeeMongoRepository;

    public EmployeeKafkaConsumer(EmployeeMongoRepository employeeMongoRepository) {
        this.employeeMongoRepository = employeeMongoRepository;
    }

    @KafkaListener(
            topics = "${app.kafka.employee-topic}",
            groupId = "${spring.kafka.consumer.group-id}")
    public void consume(Employee employee) {
        EmployeeDocument savedEmployee = employeeMongoRepository.save(EmployeeDocument.from(employee));
        logger.info("Saved employee consumed from Kafka to MongoDB: {}", savedEmployee);
    }
}
