package com.nit.collectionLifeCycle2;

import java.util.Map;

public class ProductStore {

	private String storeName;
	private Map<String, Double> products;
	private String[] categories;

	public ProductStore() {
		super();
	}

	public ProductStore(Map<String, Double> products, String[] categories) {
		super();
		this.products = products;
		this.categories = categories;
	}

	public String getStoreName() {
		return storeName;
	}

	public void setStoreName(String storeName) {
		this.storeName = storeName;
	}

	public void init() {
		System.out.println("Product store initiazed successfully.");
	}

	public void displayDetails() {
		System.out.println("Display store name, products with prices and categories.");
	}

	public void destroy() {
		System.out.println("Product store closed successfully.");
	}
}
