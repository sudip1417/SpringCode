package com.nit.AutowireAndQualifier;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class PaymentService {
	
	
	private Payment payment;

	

	
	@Autowired
	@Qualifier ("creditCard")
	public void setPayment(Payment payment) {
		this.payment = payment;
	}
	
	
	public void processPayment(double amount)
	{
		payment.makePayment(amount);
	}
	
	
}
