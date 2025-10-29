package com.mahndraa.practise;

import java.util.Arrays;

public class FindTheTwoVowels {
	
	public static void main(String[] args) {
		
		String s = "my love is kalyani";
		
		Arrays.stream(s.split(" ")).filter(x->x.replaceAll("[^aeiouAEIOU]", "").length()==2)
		.forEach(System.out::println);
	}

}
