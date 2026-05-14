package com.example.paymentgateway.service;

import com.example.paymentgateway.paymentgateways.IPaymentGateway;
import com.example.paymentgateway.paymentgateways.PaymentGatewayChooserStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    @Autowired
    private PaymentGatewayChooserStrategy paymentGatewayChooserStrategy;

    public String getPaymentLink(Long amount, String orderId, String phoneNumber, String name, String emailid) {
        IPaymentGateway paymentGateway = paymentGatewayChooserStrategy.getBestPerformingPaymentGateway();
        return paymentGateway.getPaymentLink(amount, orderId, phoneNumber, name, emailid);
    }
}
