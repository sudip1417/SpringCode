package com.nit;

public class Bank {
	static {
		System.out.println("Bank Static Block Executed");
	}
	{
		System.out.println("Bank Non-Static Block Executed");
	}
	public Bank() {
		System.out.println("Bank Constructor Executed");
	}
	public void openAccount()
	{
		System.out.println("Account Opened Successfully");
	}
	public void depositMoney()
	{
		System.out.println("Money Deposited Successfully");
	}
	public void withdrawMoney()
	{
		System.out.println("Money Withdrawn Successfully");
	}
	public void checkBalance()
	{
		System.out.println("Balance Checked Successfully");
	}
	public void display()
	{
		System.out.println("Welcome to SBI Bank");
		openAccount();
		depositMoney();
		withdrawMoney();
		checkBalance();
		
	}
}
