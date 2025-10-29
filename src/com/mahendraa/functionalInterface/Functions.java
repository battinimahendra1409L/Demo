package com.mahendraa.functionalInterface;

import java.util.function.Function;

public class Functions {
	public static void main(String[] args) {
		
		Function<String,Integer> f = (name) -> name.length();
		
		System.out.println(f.apply("Maendra"));
		System.out.println(f.apply("Ramya"));
		System.out.println(f.apply("Kalyani"));
		
	}

}
