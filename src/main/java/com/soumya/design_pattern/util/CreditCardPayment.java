package com.soumya.design_pattern.util;

import com.soumya.design_pattern.intfce.Payment;
import org.springframework.stereotype.Component;

@Component("creditcard")
public class CreditCardPayment implements Payment {
    @Override
    public String pay(double amount) {
        return "Paid: " + amount + " using credit card";
    }
}
