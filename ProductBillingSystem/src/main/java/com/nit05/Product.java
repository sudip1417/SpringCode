package com.nit05;

public class Product {
	private int productId;
	private String productName;
	private double price;
	private int quantity;
	public Product() {
		super();
	}
	public int getProductId() {
		return productId;
	}
	public void setProductId(int productId) {
		this.productId = productId;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public Product(int productId, String productName, double price, int quantity) {
		super();
		this.productId = productId;
		this.productName = productName;
		this.price = price;
		this.quantity = quantity;
	}
	public double calculateProductDetails()
	{
		return getPrice()*getQuantity();
	}
	public void displayProductDetails()
	{
		System.out.println("Product ID : "+getProductId());
		System.out.println("Product Name : "+getProductName());
		System.out.println("Price : "+getPrice());
		System.out.println("Quantity : "+getQuantity());
		System.out.println("Total Amount : "+calculateProductDetails());
	}
}
