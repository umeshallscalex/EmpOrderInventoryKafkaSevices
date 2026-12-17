package com.example.demo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/kafka/employees")
public class EmployeeKafkaController {

    private final EmployeeKafkaProducer producer;

    public EmployeeKafkaController(EmployeeKafkaProducer producer) {
        this.producer = producer;
    }

    @PostMapping
    public CompletableFuture<ResponseEntity<String>> publish(@RequestBody Employee employee) {
        return producer.publish(employee)
                .thenApply(result -> ResponseEntity.accepted().body(
                        "Published employee " + employee.getEmpId()
                                + " to Kafka topic at offset "
                                + result.getRecordMetadata().offset()));
    }
}
