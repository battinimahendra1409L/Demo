package com.mahendraa.StreamApi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Demo6 {
	public static void main(String[] args) {
		
		// collectors  : it is used to collect data from the streams
		
		Persons p1 = new Persons("Mahendra","India");
		Persons p2 = new Persons("Srileka","Mexico");
		Persons p3 = new Persons("Raju","Japan");
		Persons p4 = new Persons("Ramya","China");
		Persons p5 = new Persons("Rajesh","London");
		Persons p6 = new Persons("Ranga","London");
		Persons p7 = new Persons("Kalyani","India");
		
		List<Persons> persons = Arrays.asList(p1,p2,p3,p4,p5,p6,p7);
		
		List<Persons> name =persons.stream().filter(p -> p.country.equals("London")).collect(Collectors.toList());
		name.forEach(n -> System.out.println(n));
		
		System.out.println("==============================================");
		
		List<String> names =persons.stream().filter(n -> n.country.equals("India")).map(p -> p.name).collect(Collectors.toList());
		
		System.out.println(names);
	}

}

class Persons{
	String name;
	String country;
	
	Persons(String name,String country){
		this.name=name;
		this.country=country;
	}

	@Override
	public String toString() {
		return "Persons [name=" + name + ", country=" + country + "]";
	}
}
