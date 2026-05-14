package com.example.paymentgateway.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StripeWebhookController {
    @PostMapping("/stripeWebhook")
    public void respondToEvents(@RequestBody String event) {
        System.out.println(event);
    }
}
