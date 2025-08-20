package com.soumya.design_pattern.service;

import com.soumya.design_pattern.factory.PaymentFactory;
import com.soumya.design_pattern.intfce.Payment;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    private final PaymentFactory paymentFactory;

    public PaymentService(PaymentFactory paymentFactory) {
        this.paymentFactory = paymentFactory;
    }
    public String processPayment(String paymentType, double amount) {
        Payment payment = paymentFactory.getPaymentMethod(paymentType);
        return payment.pay(amount);
    }
}
