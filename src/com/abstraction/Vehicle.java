package com.abstraction;

public abstract class Vehicle {
	String modelName;
	String vehicleName;
	String company;
	
	
	public Vehicle(String modelName, String vehicleName, String company) {
		
		this.modelName = modelName;
		this.vehicleName = vehicleName;
		this.company = company;
	}


	abstract void startEngine();
	
	String fuelType() {
		return "petrol";
		
	}
}
