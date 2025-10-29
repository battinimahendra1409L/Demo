package com.mahendraa.practise;

import java.util.function.Function;

public class FunctionD {
	public static void main(String[] args) {
		
		Function<String , Integer> s = name -> name.length();
		
		System.out.println(s.apply("Mahendra"));
		System.out.println(s.apply("Naveen"));
	}

}
