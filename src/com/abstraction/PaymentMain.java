package com.abstraction;

public class PaymentMain {

	public static void main(String[] args) {
		 payment cc= new CreditCardPayment ("1234567890123456", "12/25", "123");
		 
		 payment upi= new UPIPayment("user@upi", "1234567890");
		 
		 payment ppp=new PayPalPayment("user@example.com", "abc123");
		 
		 cc.validateTransaction();
		 cc.processPayment();
		System.out.println(cc.generateTransactionId());
		System.out.println("--------------------------");
		
		upi.validateTransaction();
		upi.processPayment();
		System.out.println(upi.generateTransactionId());
		System.out.println("-------------------------");
		
		ppp.validateTransaction();
		ppp.processPayment();
		System.out.println(ppp.generateTransactionId());
	}
		 
		 
		 
	 
	}


