package com.abstraction;


public class EmpMain {

	public static void main(String[] args) {
		Employee e;
		e=new FullTimeEmployee( "priyanka",  "123",  50000.0,60000 );
		e.calculateSalary();
		e.applyLeave();
		e.getDetails();
		
		e=new PartTimeEmployee("Jane Smith", "67890", 20.0, 15);
		e.calculateSalary();
		e.applyLeave();
		e.getDetails();
		
		e=new Freelancer("Alice Johnson", "54321", 5000.0);
		e.calculateSalary();
		e.applyLeave();
		e.getDetails();

	}

}
