package com.abstraction;

public class truck extends Vehicle {
	int cargocapacity;
	 
	truck(String modelName, String VehicleNumber,String company,
			int cargoCapacity){
		super(modelName, VehicleNumber, company);
		this.cargocapacity=cargoCapacity;
		
	}
	@Override
	void startEngine() {
		System.out.println("Starting engine with heavy-load warm-up.");
	}
     @Override
     String fuelType() {
    	 return "Desel";
     }
     
}
