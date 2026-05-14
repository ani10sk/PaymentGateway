package com.example.paymentgateway.controller;

import com.example.paymentgateway.dto.InitiatePaymentDTO;
import com.example.paymentgateway.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payment")
public class PaymentController {
    @Autowired
    private PaymentService paymentService;

    @PostMapping
    public String createPayment(@RequestBody InitiatePaymentDTO initiatePaymentDTO) {
        return paymentService.getPaymentLink(initiatePaymentDTO.getAmount(), initiatePaymentDTO.getOrderId(),
                initiatePaymentDTO.getPhoneNumber(),  initiatePaymentDTO.getName(), initiatePaymentDTO.getEmailid());
    }
}
