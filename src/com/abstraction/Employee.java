package com.abstraction;

public abstract class Employee {
	String empName;
	String empId;
	
	public Employee(String empName, String empId) {
		
		this.empName = empName;
		this.empId = empId;
	}

	abstract void  calculateSalary();
	
	void applyLeave() {
		System.out.println("leave applyed sucessfully");
	}
	void getDetails() {
		System.out.println();
		
	}
}
	class FullTimeEmployee extends Employee {
		
		double basepay;
		double benefits;
		
		public FullTimeEmployee(String empName, String empId, double basepay, double benefits) {
			super(empName, empId);
			this.basepay = basepay;
			this.benefits = benefits;
		}
		@Override
		void calculateSalary() {
			double totalSalary=basepay +benefits;
			System.out.println( "Calculating salary: basepay + benefits =" +totalSalary);
			
			
		}
	}
class PartTimeEmployee extends  Employee{
	double houryrate;
	int hoursWorked;
	public PartTimeEmployee(String empName, String empId, double houryrate, int hoursWorked) {
		super(empName, empId);
		this.houryrate = houryrate;
		this.hoursWorked = hoursWorked;
	}
@Override
   void  calculateSalary(){
	double Salary=houryrate * hoursWorked;
	System.out.println("Calculating salary: houryrate*hoursWorked" + Salary);
	
	
}
}
class Freelancer extends  Employee{
	double projectpayment;

	public Freelancer(String empName, String empId, double projectpayment) {
		super(empName, empId);
		this.projectpayment = projectpayment;
	}
	@Override
	void calculateSalary() {
		
       System.out.println( "Calculating salary: Project payment = $5000");
		
	}
	
	 
			
		}
	
	


		
		
		
		
		
		
	
	


