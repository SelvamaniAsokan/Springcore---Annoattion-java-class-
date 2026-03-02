package com.application;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class OrderService {

    private PaymentService paymentService;
    private MessageService messageService;

    // ✅ Constructor Injection (Default Payment = Credit Card)
    @Autowired
    public OrderService(@Qualifier("creditCardPayment") PaymentService paymentService) {
        this.paymentService = paymentService;
        System.out.println("Constructor Injection Executed (Default: Credit Card)");
    }

    // ✅ Setter Injection (Default Message = Email)
    @Autowired
    public void setMessageService(@Qualifier("emailService") MessageService messageService) {
        this.messageService = messageService;
        System.out.println("Setter Injection Executed (Default: Email)");
    }

    // 🔹 Method to change payment dynamically
    public void changePayment(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    // 🔹 Method to change message dynamically
    public void changeMessage(MessageService messageService) {
        this.messageService = messageService;
    }

    public void placeOrder(double amount) {
        paymentService.pay(amount);
        messageService.sendMessage("Order placed successfully!");
    }
}