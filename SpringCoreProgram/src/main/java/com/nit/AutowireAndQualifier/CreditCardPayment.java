package com.nit.AutowireAndQualifier;

public class CreditCardPayment implements Payment{

	public void makePayment(double amount)
	{
		System.out.println("Credit card payment....");
		System.out.println("Amount : "+amount);
	}
}
