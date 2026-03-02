package com.application;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.core.annotation.Order;

public class Driver {
	public static void main(String[] args) {
		 AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(Appconfig.class);
	OrderService order = context.getBean(OrderService.class);
	
	order.placeOrder(1000);
	
	
	// to change the msg and payment
	  PaymentService upi = context.getBean("upiPayment",PaymentService.class);
	  MessageService sms = context.getBean("smsService", MessageService.class);
	
	order.changeMessage(sms);
	order.changePayment(upi);
	order.placeOrder(5000);
	
	
	
	}

}
