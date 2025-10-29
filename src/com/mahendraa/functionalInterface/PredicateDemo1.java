package com.mahendraa.functionalInterface;

import java.util.function.Predicate;

public class PredicateDemo1 {
	public static void main(String[] args) {
		String[] names = {"kalyani","Ramya","SaiPriya","Supriya","Srileka"};
		
		Predicate<String> pre =name -> name.charAt(0) == 'S';
		for(String name:names){
			if(pre.test(name)) {
				System.out.println(name);
			}
			
		}
	}
	

}
