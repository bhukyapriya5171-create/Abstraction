package com.abstraction;

public class Bike extends Vehicle {
	 boolean hasSideCar;
	 
	 Bike(String modelName, String VehicleNumber, String company,
			 boolean hasSidecar){
		 super(modelName, VehicleNumber, company);
		 this.hasSideCar=hasSideCar;
		 
	 }
	 @Override
	 void startEngine() {
		 System.out.println("Starting engine with kick-start.");
		 
	 }

}
