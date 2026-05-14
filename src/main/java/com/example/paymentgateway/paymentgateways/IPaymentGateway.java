package com.example.paymentgateway.paymentgateways;

public interface IPaymentGateway {
    public String getPaymentLink(Long amount, String orderId, String phoneNumber, String name, String emailid);
}
