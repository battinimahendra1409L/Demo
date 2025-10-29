package com.mahndraa.practise;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class Repeatedchar {
	
	public static void main(String[] args) {
		
		String s = "mynameismahendraisagoodboy";
		
		Map<String, Long> collect = Arrays.stream(s.split("")).collect(Collectors.groupingBy(x->x,Collectors.counting()));
		
		System.out.println(collect);
		
		
	}

}
