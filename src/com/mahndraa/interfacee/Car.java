package com.mahndraa.interfacee;

public class Car implements Vechile {
	
	public void start() {
		System.out.println("car started.........");
		
	}
	public static void main(String[] args) {
		Car c = new Car();
		
		Vechile.clean();
		c.start();
	}

}
