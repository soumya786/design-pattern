package com.soumya.design_pattern.util;

import com.soumya.design_pattern.intfce.Payment;
import org.springframework.stereotype.Component;

@Component("upi")
public class UpiPayment implements Payment {
    public String pay(double amount) {
        return  "Paid: " + amount + " using UPI";
    }
}
