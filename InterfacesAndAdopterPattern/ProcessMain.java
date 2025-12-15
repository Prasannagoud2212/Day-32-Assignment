package com.codegnan.InterfacesAndAdopterPattern;

import java.util.Scanner;

public class ProcessMain {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = Integer.parseInt(sc.nextLine());
		PayPal paypal = new PayPal();
		for (int i = 0; i < n; i++) {
			String[] parts = sc.nextLine().split(" ");
			String cmd = parts[0];
			double amt = Double.parseDouble(parts[1]);
			if (cmd.equals("process"))
				paypal.process(amt);
			else
				paypal.refund(amt);
		}
		System.out.printf("Balance: %.2f", paypal.getBalance());
		sc.close();
	}


}
