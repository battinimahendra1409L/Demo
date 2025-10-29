package com.mahendraa.functionalInterface;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class PredicateDemo4 {
	public static void main(String[] args) {
	Employee e1 = new Employee("Mahendra","Hyd","Java");
	Employee e2 = new Employee("Mahe","Hyd","Java");
	Employee e3 = new Employee("Mahindra","Hyderabad","Db");
	Employee e4 = new Employee("Mahenra","Japan","SQL");
	Employee e5 = new Employee("Mahena","Pune","Python");
	
	List<Employee> emps = Arrays.asList(e1,e2,e3,e4,e5);
	
	Predicate<Employee> p1 = e -> e.location.equals("Hyd");
	Predicate<Employee> p2 = e -> e.dept.equals("Java");
	
	
	
	Predicate<Employee> p = p1.and(p2);
			
			for(Employee e : emps) {
				if(p.test(e)) {
				System.out.println(e);
			}
			}
	
	}

}
