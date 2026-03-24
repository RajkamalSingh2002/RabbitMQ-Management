package com.example.productservice;

import org.springframework.web.bind.annotation.*;

@RestController
public class MessageController {

    private final MessageProducer messageProducer;

    public MessageController(MessageProducer messageProducer) {
        this.messageProducer = messageProducer;
    }

    @GetMapping("/send/name")
    public String sendName(@RequestParam String name) {
        messageProducer.sendName(name);
        return "Name sent: " + name;
    }

    @GetMapping("/send/age")
    public String sendAge(@RequestParam String age) {
        messageProducer.sendAge(age);
        return "Age sent: " + age;
    }
}
