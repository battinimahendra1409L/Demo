package com.mahendraa.StreamApi;

import java.util.Arrays;
import java.util.List;

public class Limit {
	public static void main(String[] args) {
		
		List<String> names = Arrays.asList("Mahendra","Ramya","Raju","Ranga","Kalyani");
		
		// limit() : to get elements of the stream based on the given size
		
		names.stream().limit(3).forEach(c -> System.out.println(c));
		
		// skip() : it will used skip for the given number of elements from starting position of the stream
		
		System.out.println("===================================");
		
		names.stream().skip(3).forEach(n -> System.out.println(n));
		
		
		List<String> name = Arrays.asList("Mahendra","Ramya","Raju","Ramya","Rajesh","Mahendra");
		
		// distinct() : to get unique elements of the stream 
		
		System.out.println("============================================");
		
		name.stream().distinct().forEach(d -> System.out.println(d));
		
		
	}

}
