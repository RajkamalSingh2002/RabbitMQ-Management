package com.example.consumerservice;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class MessageConsumer {

    @RabbitListener(queues = RabbitMQConfig.NAME_QUEUE)
    public void receiveName(String name) {
        System.out.println("[Consumer] Received Name: " + name);
    }

    @RabbitListener(queues = RabbitMQConfig.AGE_QUEUE)
    public void receiveAge(String age) {
        System.out.println("[Consumer] Received Age: " + age);
    }
}
