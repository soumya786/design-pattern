package com.soumya.design_pattern.factory;

import com.soumya.design_pattern.intfce.Payment;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class PaymentFactory {

    private final Map<String, Payment> paymentMap;

    public PaymentFactory(Map<String, Payment> paymentMap) {
        this.paymentMap = paymentMap;
    }

    public Payment getPaymentMethod(String type){

        Payment payment = paymentMap.get(type.toLowerCase());
        if(payment == null){
            throw new IllegalArgumentException("Unknown payment type: " + type);
        }
        return payment;

//        return switch (type.toLowerCase()) {
//            case "upi" -> new UpiPayment();
//            case "credit" -> new CreditCardPayment();
//            case "paypal" -> new PaypalPayment();
//            default -> throw new IllegalArgumentException("Unknown payment type: " + type);
//        };
    }
}
