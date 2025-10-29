package com.mahndraa.practise;

import java.util.Arrays;

public class SumUnique {
	
	public static void main(String[] args) {
		
	
	
	int[] ar = {1,5,9,8,7,6,6,4,4,8,8,2,9,5,2};
	
	int sum = Arrays.stream(ar).distinct().sum();
	
	System.out.println(sum);
	}

}
