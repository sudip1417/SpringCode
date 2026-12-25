package com.nit.AutowireAndQualifier;

public class UPIPayment implements Payment {

	public void makePayment(double amount)
	{
		System.out.println("Upi service payment...");
		System.out.println("Amount : "+amount);
	}
	
}
