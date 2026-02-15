package com.abstraction;

public class Car extends Vehicle{
	int numberOfDoors;
	boolean hasSunroof;
	
	public Car(String modelName, String vehicleName, String company, int numberOfDoors, boolean hasSunroof) {
		super(modelName, vehicleName, company);
		
		this.numberOfDoors = numberOfDoors;
		this.hasSunroof = hasSunroof;
	}
	
	@Override
	void startEngine() {
		System.out.println("Starting engine with key ignition.");
	}

}
