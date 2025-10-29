package com.mahndraa.practise;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class OccuranceCharacter {
	
	public static void main (String args[]) {
	
	String s = "My name is Maendra my love is my mom and dad";
	
	Map<String,Long> collect = Arrays.stream(s.split(" ")).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
	
	System.out.print(collect);
	
	}
}
