package com.mahndraa.practise;

import java.util.Arrays;
import java.util.Comparator;

public class FindTheSecondWord {
	
	public static void main(String[] args) {
		
		String s = "Kalyani is the very Beautifull woman in the my place";
		
		Integer integer = Arrays.stream(s.split(" ")).map(x -> x.length())
		.sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
		
		System.out.print(integer);
	}

}
