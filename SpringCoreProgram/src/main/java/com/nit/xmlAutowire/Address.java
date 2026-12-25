package com.nit.xmlAutowire;

public class Address {

	private String city;
	private String state;
	private int pinCode;
	public Address() {
		super();
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public int getPinCode() {
		return pinCode;
	}
	public void setPinCode(int pinCode) {
		this.pinCode = pinCode;
	}
	
	
	public void displayAddress()
	{
		System.out.println("City : "+city);
		System.out.println("State : "+state);
		System.out.println("pinCode : "+pinCode);
	}
}
