package com.mahendraa.practise;

interface MyInterface{
	public void m1();
}

public class Demo5 {
	public static void m2() {
		System.out.println("m1 is called.....");
	}
	public static void main(String[] args) {
		
		MyInterface m = Demo5 ::m2;
		
		m.m1();
		
		
	}

}
