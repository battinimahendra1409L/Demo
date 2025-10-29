package com.mahendraa.methodreference;

import java.util.ArrayList;

public class ForEach1 {
	public static void main(String[] args) {
		
		ArrayList<Integer> all = new ArrayList<>();
		
		all.add(5);
		all.add(2);
		all.add(1);
		all.add(3);
		all.add(4);
		all.add(6);
		
		all.forEach(i -> System.out.println(i));
		
		
	}
	
	
	

}
