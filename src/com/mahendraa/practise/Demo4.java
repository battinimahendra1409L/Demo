package com.mahendraa.practise;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class Demo4 {

	public static void main(String[] args) {
		
		Consumer<String> c = name -> System.out.println(name +", I Love You");
		
//		c.accept("Mahendra");
		c.accept("Kalyani");
		
	}
}
