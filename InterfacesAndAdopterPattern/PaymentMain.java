package com.codegnan.InterfacesAndAdopterPattern;

import java.util.Scanner;

public class PaymentMain {
	public class Main {
		public static void main(String[] args) {
			Scanner scanner = new Scanner(System.in);
			double amount = scanner.nextDouble(); // Read amount
			double balance = scanner.nextDouble(); // Read balance
			CreditCard card = new CreditCard(); // Create object
			// Print result
			System.out.println(card.pay(amount, balance));
			scanner.close();
		}
	}
}


