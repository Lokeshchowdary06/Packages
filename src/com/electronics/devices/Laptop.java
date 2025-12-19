package com.electronics.devices;

public class Laptop {
	private String model;
	private double price;
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public void showLaptopDetails()
	{
		System.out.println("Laptop Model:"+model);
		System.out.println("Laptop Price:"+price+"/-");
	}
	

}
