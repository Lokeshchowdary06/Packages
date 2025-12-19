package com.bank.customers;

public class Customer {
	private String customerName;
	private int customerId;
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public int getCustomerId() {
		return customerId;
	}
	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}
	public void showCustomerDetails()
	{
		System.out.println("Customer Name: "+customerName);
		System.out.println("Customer Id: "+customerId);
	}

}
