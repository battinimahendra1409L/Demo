package com.mahendraa.practise;

import java.util.function.Predicate;

public class Demo1 {
	public static void main(String[] args) {
		 String[] names = {"Mahendra","Mani","Mahesh","Murali","Rajesh","Raju"};
		Predicate<String> p = n -> n.charAt(0) == 'M';
		
		for(String name : names) {
			if(p.test(name)) {
				System.out.println(name);
			}
		}
		 
	
	}

}
