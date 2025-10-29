package com.mahendraa.functionalInterface;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class Consumerr {
	public static void main(String[] args) {
		
	
	
	Consumer<String> c = (name) -> System.out.println(name +", Good Evening");
	
	c.accept("Mahendra");
	c.accept("Ramya");
	
	
	List<Integer> numbers = Arrays.asList(10,20,30,40);
	
	numbers.forEach(i -> System.out.println(i));
	}

}
