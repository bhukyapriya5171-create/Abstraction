package com.abstraction;

public abstract class payment {
	abstract void  processPayment();
		abstract void validateTransaction();
		
		String generateTransactionId() {
			long transactionId = (long)(Math.random() * 10000000);
			return "Generated transcation ID:" +transactionId;
			
		}
		
	}


