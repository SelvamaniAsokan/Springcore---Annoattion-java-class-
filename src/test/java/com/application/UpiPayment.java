package com.application;

import org.springframework.stereotype.Component;

@Component("upiPayment")
public class UpiPayment implements PaymentService {

    @Override
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using UPI");
    }
}