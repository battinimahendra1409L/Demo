package com.mahendraa.StreamApi;

import java.util.ArrayList;
import java.util.stream.Stream;

public class Demo {
	public static void main(String[] args) {
		
		Stream<Integer> stream = Stream.of(1,2,3,4,5);
		
		ArrayList<String> names = new ArrayList<>();
		
		names.add("Mahendra");
		names.add("Naveen");
		names.add("Ranga");
		names.add("Sai");
		
		Stream<String> stream2 = names.stream();
	}

}
