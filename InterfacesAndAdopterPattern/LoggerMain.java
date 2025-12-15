package com.codegnan.InterfacesAndAdopterPattern;

import java.util.Scanner;

public class LoggerMain {
		public static void main(String[] args) {
			Scanner scanner = new Scanner(System.in);
			int n = Integer.parseInt(scanner.nextLine()); // Read number of messages
			FileLogger logger = new FileLogger(); // Create logger
			// Read and log messages
			for (int i = 0; i < n; i++) {
				logger.log(scanner.nextLine());
			}
			String clearFlag = scanner.nextLine(); // Read clear flag
			// If clear = yes
			if (clearFlag.equals("yes")) {
				logger.clear();
				System.out.println("Cleared");
			} else {
				System.out.println("Logged: " + logger.getLogs());
			}
			scanner.close();
		}


}
