package com.mahendraa.StreamApi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Demo4 {
	public static void main(String[] args) {
		
		Person p1 = new Person("Mahendra","India");
		Person p2 = new Person("Ramya","China");
		Person p3 = new Person("Raju","Japan");
		Person p4 = new Person("Mahesh","South");
		Person p5 = new Person("Ramu","India");
		
		List<Person> persons = Arrays.asList(p1,p2,p3,p4,p5);
		boolean status1 =persons.stream().anyMatch(p -> p.country.equals("India"));
		System.out.println("Any indian is available :: "+status1);
		
		boolean status2=persons.stream().anyMatch(p -> p.country.equals("North"));
		System.out.println("Any north indian is available ::"+status2);
		
		boolean status3 =persons.stream().allMatch(p -> p.country.equals("Japan"));
		System.out.println("all are japan :"+status3);
		
		boolean status4 = persons.stream().noneMatch(p -> p.country.equals("Mexico"));
		System.out.println("there are not matched ::"+status4);
		
		
		
		
	}

}

class Person{
	String name;
	String country;
	
	Person(String name,String country){
		this.name=name;
		this.country=country;
		
	}
}
