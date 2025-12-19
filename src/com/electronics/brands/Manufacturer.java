package com.electronics.brands;

public class Manufacturer {
	private String brandName;
	private String country;
	public String getBrandName() {
		return brandName;
	}
	public void setBrandName(String brandName) {
		this.brandName = brandName;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public void showManufacturerDetails()
	{
		System.out.println("Brand Name:"+brandName);
		System.out.println("Country of Origin:"+country);
		
	}

}
