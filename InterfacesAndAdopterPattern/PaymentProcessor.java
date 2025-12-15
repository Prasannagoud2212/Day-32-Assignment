package com.codegnan.InterfacesAndAdopterPattern;

public interface PaymentProcessor {
		void process(double amt);
		void refund(double amt);
		double getBalance();
	}



