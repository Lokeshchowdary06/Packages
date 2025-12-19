package com.bank.app;
import com.bank.accounts.BankAccount;
import com.bank.customers.Customer;

public class BankApp {
	public static void main(String[] args) {
		BankAccount ba = new BankAccount();
		ba.setAccountNumber("21KD1A0569");
		ba.setBalance(123456.789);
		Customer c = new Customer();
		c.setCustomerId(6969);
		c.setCustomerName("Mahesh Babu");
		c.showCustomerDetails();
		ba.showAccountDetails();
	}
}
