package com.nit.Component2;

import org.springframework.stereotype.Component;

import lombok.Setter;

@Setter
@Component
public class Product {

	private int productId;
	private String productname;
	private double price;
	private int quantity;
	
	public void displayProductDetails()
	{
		System.out.println("Product Id : "+productId);
		System.out.println("Product Name : "+productname);
		System.out.println("Price : "+price);
		System.out.println("Quantity : "+quantity);
		System.out.println("Total Bill : "+(quantity*price));
	}
	
}
