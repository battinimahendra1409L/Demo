package com.mahendraa.StreamApi;

import java.util.Arrays;
import java.util.List;

public class Demo3 {
	public static void main(String[] args) {
		
		List<String> namess = Arrays.asList("Rajesh","Ranga","Ramya","Raju","Mahendra","Hari","Fun");
		
		namess.stream().filter(name -> name.startsWith("R"))
		.map(name -> name +"-"+name.length())
		.forEach(name -> System.out.println(name));
	}

}
