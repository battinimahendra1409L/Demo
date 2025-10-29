package com.mahndraa.practise;

import java.util.Arrays;
import java.util.stream.Collectors;

public class FirstTwoMultiply {
	
	public static void main(String[] args) {
		
		int[] arr = {6,4,5,3,2,8,9};
		
		Integer reduce = Arrays.stream(arr).boxed().collect(Collectors.toList())
		.stream().limit(2).reduce(1,(a,b) -> a*b);
		
		System.out.print(reduce);
	}

}
