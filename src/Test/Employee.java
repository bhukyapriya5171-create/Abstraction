package Test;

import java.util.Arrays;


class Employee{
	String empName;
	int empID;
	String department;
	public Employee(String empName, int empID, String department) {
		super();
		this.empName = empName;
		this.empID = empID;
		this.department = department;
	}
	
	
}
class ProjectEmployee extends Employee{
	String projectName;
	String projectRole;
	int[] score=new int[3];
	public ProjectEmployee(String empName, int empID, String department, String projectName, String projectRole,
			int[] score) {
		super(empName, empID, department);
		this.projectName = projectName;
		this.projectRole = projectRole;
		this.score = score;
		System.out.println("employee profile is created successfully");
	}
	public void updateProjectRole(String projectRole) {
		if(projectRole==null||projectRole.equals(" ")) {
			System.out.println("please enter valid role");
		}
		else {
			this.projectRole=projectRole;
		}
	}
	public void updateProjectName(String projectName) {
		if(projectName==null||projectName.equals(" ")) {
			System.out.println("please enter valid project name");
		}
		else {
			this.projectName=projectName;
		}
	}
	public void viewEmployeeProfile() {
		System.out.println("name:"+empName);
		System.out.println("employee id:"+empID);
		System.out.println("department:"+department);
		System.out.println("project name:"+projectName);
		System.out.println("project role:"+projectRole);
		System.out.println("performance scores:"+(Arrays.toString(score)));
		
	}
	
	
}

