package com.mahendraa.StreamApi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class FlatMap {
	public static void main(String[] args) {
		
		List<String> c = Arrays.asList("java","Python",".net");
		List<String> n = Arrays.asList("Sql","html","css");
		
		List<List<String>> m = Arrays.asList(c,n);
		
		Stream<String> fms =m.stream().flatMap(s -> s.stream());
		fms.forEach(g -> System.out.println(g));
	}

}
