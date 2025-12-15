package com.codegnan.InterfacesAndAdopterPattern;

import java.util.Scanner;

public class GameMain {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = Integer.parseInt(sc.nextLine());
		Warrior warrior = new Warrior();
		for (int i = 0; i < n; i++) {
			String cmd = sc.nextLine();
			if (cmd.equals("attack")) {
				System.out.println(warrior.attack());
			} else {
				System.out.println(warrior.defend());
			}
		}
		sc.close();
	}

}
