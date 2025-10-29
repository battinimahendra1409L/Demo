package com.mahendraa.functionalInterface;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class PredicateDemo3 {
	
	public static void main(String[] args) {
		Person p1 = new Person("Mahendra",20);
		Person p2 = new Person("Raghavendra",28);
		Person p3 = new Person("Mahe",25);
		Person p4 = new Person("Mahindra",16);
		Person p5 = new Person("Ranga",6);
		
		
		List<Person> persons = Arrays.asList(p1,p2,p3,p4,p5);
		
		Predicate<Person> predicate = p -> p.age <= 18;
		
		for(Person person : persons) {
			if(predicate.test(person))  {
				System.out.println(person.name);
			}
		}
		
	}

}
