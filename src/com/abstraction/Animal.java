package com.abstraction;

public abstract class Animal {
	public abstract void animal() ;
		

}
class Dog extends Animal{
//	@Override;
	public void animal() {
		System.out.println("Bow Bow ........");
	
}	

	
	
public static void main(String[] args) {
		Animal ani =new Dog();
		ani.animal();
		
	}
}

	






