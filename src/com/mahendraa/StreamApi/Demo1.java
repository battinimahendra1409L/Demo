package com.mahendraa.StreamApi;

import java.util.Arrays;
import java.util.List;

public class Demo1 {
	public static void main(String[] args) {
		
		List<String> names = Arrays.asList("Mahendra","Mahesh","Akshay","Mounika","Murali","Roshini","Raju","Ranga");
		
		names.stream().filter(i -> i.startsWith("M")).forEach(i -> System.out.println(i));
	}

}
