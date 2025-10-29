package com.mahendraa.practise;

import java.util.ArrayList;
import java.util.Collections;

public class Demo7 {
	public static void main(String[] args) {
		
		ArrayList<Integer> al = new ArrayList<>();
		al.add(20);
		al.add(80);
		al.add(90);
		al.add(22);
		al.add(86);
		al.add(99);
		al.add(10);
		
		System.out.println("Before the sorting :" + al);
		
		Collections.sort(al,(i,j) ->( i > j) ?-1 : 1);
		
		System.out.println("After the sorting : "+ al );
	}

}
