package com.abstraction;

public class Main {
	public static void main(String[] args) {
		
		Car car =new Car("Toyota Camry", "Abc123", "Toyota", 4, true);
		Bike bike = new Bike("Yamaha R1", "XYZ789", "Yamaha", false);
		truck truck = new truck("Volvo FH", "DEF456", "Volvo", 20000);
		
		car.startEngine();
		System.out.println("Fuel Type:" +car.fuelType());
		
		bike.startEngine();
		System.out.println("Fuel Type:" +bike.fuelType());
		
		truck.startEngine();
		System.out.println("Fuel Type:" +truck.fuelType());
	}
}
