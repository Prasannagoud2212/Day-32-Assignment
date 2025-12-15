package com.codegnan.InterfacesAndAdopterPattern;

	//Sketch class implements Drawable behavior
	public class Sketch implements Drawable {
		public String draw(String shape) {
			return "Drawing " + shape;
		}
		public String erase(String shape) {
			return "Erasing " + shape;
		}


}
