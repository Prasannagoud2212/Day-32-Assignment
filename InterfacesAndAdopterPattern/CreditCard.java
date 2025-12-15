package com.codegnan.InterfacesAndAdopterPattern;

//CreditCard class implementing Payment
public class CreditCard {
		public String pay(double amount, double balance) {
			// Check if amount is within balance
			if (amount <= balance) {
				return "Payment Successful";
			} else {
				return "Insufficient Balance";
			}
		}
	}



