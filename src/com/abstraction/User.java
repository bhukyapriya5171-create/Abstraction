package com.abstraction;

public abstract class User {
	String username;
	String email;
	String role;
	
	
	
	public User(String username, String email, String role) {
		super();
		this.username = username;
		this.email = email;
		this.role = role;
	}



	abstract void accessDashboard();
	
	void login() {
		System.out.println("implementation for logging in.");
		
	}
	
	void logout() {
		System.out.println("implementation for logging out.");
		
	}
	void updateProfile() {
		System.out.println("implementation for updating user profiles.");
		
	}

}

class Student extends User{
	String  enrolledCourses;
	int grades;
	public Student(String username, String email, String role, String enrolledCourses, int grades) {
		super(username, email, role);
		this.enrolledCourses = enrolledCourses;
		this.grades = grades;
	}
	
	@Override
	void accessDashboard(){
		System.out.println("Accessing student dashboard: Enrolled Course:" +enrolledCourses+";Grade:" +grades);
		
	}
}
class Instructor extends User{
	String createdCourses;
	String StudentSubmission;
	public Instructor(String username, String email, String role, String createdCourses, String studentSubmission) {
		super(username, email, role);
		this.createdCourses = createdCourses;
		StudentSubmission = studentSubmission;
	}
	@Override
	void accessDashboard() {
		System.out.println( "Accessing instructor dashboard:" +createdCourses+ "StudentSubmissions:"+StudentSubmission);
			
	}
	
}
class Admin extends User{
	String siteAnalytics;
	String useManagement;
	public Admin(String username, String email, String role, String siteAnalytics, String useManagement) {
		super(username, email, role);
		this.siteAnalytics = siteAnalytics;
		this.useManagement = useManagement;
	}
	@Override
	void  accessDashboard() {
		System.out.println( "Accessing admin dashboard" +siteAnalytics+ "User Management Tools" +useManagement);
	}
}