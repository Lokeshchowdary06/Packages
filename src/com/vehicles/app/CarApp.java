package com.vehicles.app;
import com.vehicles.Car;
import com.vehicles.parts.Engine;

public class CarApp {
	public static void main(String[] args) {
		Car c = new Car();
		c.setBrand("Toyota");
		c.setModel("Hilux");
		c.setPrice(1000000.69d);
		Engine e = new Engine();
		e.setEngineType("V8");
		e.setHorsepower(201);
		c.showCardetails();
		e.showCarDetails();
	}
}
