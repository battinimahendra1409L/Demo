package com.mahendraa.StreamApi;

import java.util.Arrays;
import java.util.List;

public class MapOpperations {
	public static void main(String[] args) {
		
		List<String> names = Arrays.asList("Mahendra","MuaraliSai","Ramya","SaiPriya");
		
		names.stream().map(name -> name.toUpperCase()).forEach(n -> System.out.println(n));
		
		names.stream().mapToInt(name -> name.length()).forEach(n -> System.out.println(n));
	}

}
