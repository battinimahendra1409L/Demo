package com.mahndraa.practise;

import java.util.Arrays;

public class DuplicateRemove {
	
	public static void main(String[] args) {
		
		String s = " mahendrasmdhemehdjenrbrbffds";
		
		Arrays.stream(s.split("")).distinct().forEach(System.out::print);
	}

}
