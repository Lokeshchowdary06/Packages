package com.electronics.app;
import com.electronics.brands.Manufacturer;
import com.electronics.devices.Laptop;

public class ElectronicsApp {
	public static void main(String[] args) {
		Laptop l = new Laptop();
		l.setModel("Pavillion");
		l.setPrice(69696.69);
		Manufacturer m = new Manufacturer();
		m.setBrandName("HP");
		m.setCountry("America");
		l.showLaptopDetails();
		m.showManufacturerDetails();
	}

}
