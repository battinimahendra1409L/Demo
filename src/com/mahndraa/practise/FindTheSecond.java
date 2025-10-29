package com.mahndraa.practise;

import java.util.Arrays;
import java.util.Comparator;

public class FindTheSecond {
	
	public static void main(String[] args) {
		
		String s = "my name is mahendra is the booodgbrg jdmdjjrj";
		
		String anss = Arrays.stream(s.split(" ")).sorted(Comparator.comparing(String::length).reversed())
		.skip(1).findFirst().get();
		
		System.out.println(anss);
	}

}
