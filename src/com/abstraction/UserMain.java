package com.abstraction;

public class UserMain {

	public static void main(String[] args) {
		User s;
		
  s=new Student("student1", "student1@example.com", ("Math ,Science"), ( 90,85));
		
	s.accessDashboard();
	s.login();
	s.updateProfile();
	s.logout();
	
 s=new Instructor("instructor1", "instructor1@example.com",("Math 101"),  ("Submission 1", "Submission 2"));
	s.accessDashboard();
	s.login();
	s.updateProfile();
	s.logout();
	
  s= new Admin("admin1","admin1@example.com");
	s.accessDashboard();
	s.login();
	s.updateProfile();
	s.logout();

	}

}
