package com.codegnan.InterfacesAndAdopterPattern;

import java.util.Scanner;

public class DrawableMain {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = Integer.parseInt(sc.nextLine());
		Sketch sketch = new Sketch(); // object to call methods
		for (int i = 0; i < n; i++) {
			String[] parts = sc.nextLine().split(" ", 2);
			String cmd = parts[0];
			String shape = parts[1];
			if (cmd.equals("draw")) {
				System.out.println(sketch.draw(shape));
			} else {
				System.out.println(sketch.erase(shape));
			}
		}
		sc.close();
	}
	


}
