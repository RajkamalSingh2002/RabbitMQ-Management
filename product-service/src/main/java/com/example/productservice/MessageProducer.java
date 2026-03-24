package com.example.productservice;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class MessageProducer {

    private final RabbitTemplate rabbitTemplate;

    public MessageProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    // Method 1 — Send Name
    public void sendName(String name) {
        rabbitTemplate.convertAndSend(RabbitMQConfig.NAME_QUEUE, name);
        System.out.println("[Producer] Sent Name: " + name);
    }

    // Method 2 — Send Age
    public void sendAge(String age) {
        rabbitTemplate.convertAndSend(RabbitMQConfig.AGE_QUEUE, age);
        System.out.println("[Producer] Sent Age: " + age);
    }
}
