package com.soumya.design_pattern.util;

import com.soumya.design_pattern.intfce.Payment;
import org.springframework.stereotype.Component;

@Component("paypal")
public class PaypalPayment implements Payment {
    @Override
    public String pay(double amount) {
        return  "Paid: " + amount + " using Paypal";
    }
}
