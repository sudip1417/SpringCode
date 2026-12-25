package com.nit.propertie2;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

@Component
@PropertySource("com/nit/propertie2/product.properties")
public class Product {

	@Value("${product.id}")
	private int id;
	
	@Value("${product.name")
	private String name;
	
	@Value("${product.brand")
	private String brand;
	
	@Value("${product.price}")
	private double price;
	
	@Value("${product.quantity}")
	private int quantity;
	
	public void dispalyProductDetails()
	{
		System.out.println("Product ID: "+id);
		System.out.println("product name: "+name);
		System.out.println("Product Brand: "+brand);
		System.out.println("Product Price: "+price);
		System.out.println("Product Quantity: "+quantity);
		System.out.println("Total Price: "+(price*quantity));
		
	}
	
	
}
