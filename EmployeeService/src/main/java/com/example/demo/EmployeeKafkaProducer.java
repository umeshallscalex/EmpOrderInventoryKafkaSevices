package com.example.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class EmployeeKafkaProducer {

    private final KafkaTemplate<String, Employee> kafkaTemplate;
    private final String topicName;

    public EmployeeKafkaProducer(
            KafkaTemplate<String, Employee> kafkaTemplate,
            @Value("${app.kafka.employee-topic}") String topicName) {
        this.kafkaTemplate = kafkaTemplate;
        this.topicName = topicName;
    }

    public CompletableFuture<SendResult<String, Employee>> publish(Employee employee) {
        return kafkaTemplate.send(topicName, String.valueOf(employee.getEmpId()), employee);
    }
}
