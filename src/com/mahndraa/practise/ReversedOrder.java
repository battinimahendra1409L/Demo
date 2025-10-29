package com.mahndraa.practise;

import java.util.Arrays;
import java.util.Collections;

public class ReversedOrder {
	
	public static void main(String[] args) {
		
		int[] arr = {10,2,3,4,8,9};
		
		Arrays.stream(arr).mapToObj(x->x).sorted(Collections.reverseOrder())
		.forEach(System.out::print);
	}

}
