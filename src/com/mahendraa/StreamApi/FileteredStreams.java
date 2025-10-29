package com.mahendraa.StreamApi;


import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class FileteredStreams {
	public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList(25,66,80,52,30,32,38);
		/*
		 * for(Integer i : list) { if (i < 40) { System.out.println(i); } }
		 */
		
		/*
		 * Stream<Integer> stream = list.stream(); Stream<Integer> filtered =
		 * stream.filter(i -> i < 40); filtered.forEach(i -> System.out.println(i));
		 */
		
		list.stream().filter(i -> i % 2 == 0).forEach(i -> System.out.println(i));
		
	}

}
