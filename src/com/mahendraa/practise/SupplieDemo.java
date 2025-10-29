package com.mahendraa.practise;

import java.util.function.Supplier;

public class SupplieDemo {
	public static void main(String[] args) {
		
	Supplier<String> s = () -> {
		String otp = " ";
		for(int i =1;i<=8;i++) {
			otp = otp + (int) (Math.random() *10);
		}
		return otp;
		
	};
	System.out.println(s.get());
	System.out.println(s.get());
	System.out.println(s.get());
	System.out.println(s.get());
	}

}
