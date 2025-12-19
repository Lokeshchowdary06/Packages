package com.bank.accounts;

public class BankAccount {
	private String accountNumber;
	private double balance ;
	public String getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public void showAccountDetails()
	{
		System.out.println("Account Number: "+accountNumber);
		System.out.println("Balace Amount: "+balance);
	}

}
