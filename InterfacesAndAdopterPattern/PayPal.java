package com.codegnan.InterfacesAndAdopterPattern;

	public class PayPal implements PaymentProcessor {
		private double balance = 0;
		public void process(double amt) {
			balance += amt;
		}
		public void refund(double amt) {
			balance -= amt;
		}
		public double getBalance() {
			return balance;
		}
	}



