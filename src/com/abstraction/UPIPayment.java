package com.abstraction;

class  UPIPayment extends payment {
	
	String upiId;
	String phoneNumber;
	
	UPIPayment(String upiId, String phoneNumber){
		this.upiId = upiId;
		this.phoneNumber = phoneNumber;
		
	}
	
	@Override
	void processPayment() {
		System.out.println("validating UPI ID and phone number.");
	}
	@Override
	void validateTransaction() {
		System.out.println("Validating UPI ID and phone number");
	}

}
