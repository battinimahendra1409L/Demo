package com.mahendraa.methodreference;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class NumberSort {
	
	public static void main(String[] args) {
		 ArrayList<Integer> al = new ArrayList<>();
		 
		 al.add(10);
		 al.add(5);
		 al.add(1);
		 al.add(4);
		 al.add(6);
		 al.add(3);
		 al.add(2);
		 
		 System.out.println("Before Sort :"+al);
		 
		 Collections.sort(al , (i,j) -> (i>j) ? -1:1);
		 
		 System.out.println("After sort :"+al);
		 
		 
		 //Approach -2;
			/*
			 * Collections.sort(al, new NumberComparator());
			 * 
			 * System.out.println("After Sort :"+al);
			 */
	}
}
	
/*
 * class NumberComparator implements Comparator<Integer>{
 * 
 * @Override public int compare(Integer i, Integer j) {
 * 
 * if(i > j) { return -1; } else if(i < j) { return 1; }
 * 
 * return 0; }
 * 
 * }
 */

