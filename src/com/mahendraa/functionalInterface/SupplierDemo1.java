package com.mahendraa.functionalInterface;

import java.util.function.Predicate;
import java.util.function.Supplier;

public class SupplierDemo1 {
	public static void main(String[] args) {
		
		Supplier<String> s = () -> {
			String sup = " ";
			for(int i= 1;i<=6;i++) {
				sup = sup + (int) (Math.random() *10);
				
			}
			Predicate<Employee> p1 = e -> e.location.equals("Hyd");
			return sup;
			
			
		};
		System.out.println(s.get());
		
		System.out.println(s.get());
		System.out.println(s.get());
		System.out.println(s.get());
		System.out.println(s.get());
		System.out.println(s.get());
		System.out.println(s.get());
	}

}
