package com.nagarro.employeemanagmentsystem.service.kafka;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import shared.events.EmployeeCreatedEvent;

@Service
@RequiredArgsConstructor
public class EventPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishEvent(EmployeeCreatedEvent event) {
        kafkaTemplate.send("employee-created", event.email(), event)
                .whenComplete((result, exception) -> {
                    if (exception != null) {
                        System.out.println(exception.getMessage());
                    }else  {
                        System.out.println(result.toString());
                    }
                });
    }

}
