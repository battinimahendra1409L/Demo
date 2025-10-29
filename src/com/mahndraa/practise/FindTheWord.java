package com.mahndraa.practise;

import java.util.Arrays;
import java.util.Comparator;

public class FindTheWord {
	
	public static void main(String[] args) {
		
	
	
	String s = "I am a good boy of the mahendra in the hyderabad";
	
	String ans = Arrays.stream(s.split(" ")).max(Comparator.comparing(String :: length)).get();
	
	System.out.println(ans);
	
	
	}
}
