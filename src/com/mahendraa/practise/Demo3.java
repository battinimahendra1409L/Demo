package com.mahendraa.practise;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Demo3 {
	public static void main(String[] args) {
		
		Employee e1 = new Employee("Mahendra","DataBAse","Hyd");
		Employee e2 = new Employee("Ramya","DataScience","Ap");
		Employee e3 = new Employee("Kalyani","DataBAse","Hyd");
		Employee e4 = new Employee("Saipriya",".net","Guntur");
		Employee e5 = new Employee("SuPriya","Python","Kadapa");
		Employee e6 = new Employee("Srilekha","Java","South");
		
		List<Employee> emps = Arrays.asList(e1,e2,e3,e4,e5,e6);
		
		Predicate<Employee> p1 = e -> e.location.equals("Hyd");
		Predicate<Employee> p2 = e -> e.course.equals("DataBAse");
		
		Predicate<Employee> p = p1.and(p2);
		
		for(Employee e : emps) {
			if(p.test(e)) {
				System.out.println(e.name);
			}
		}
		
		
	}

}

class Employee{
	String name;
	String course;
	String location;
	
	Employee(String name,String course,String location){
		this.name=name;
		this.course=course;
		this.location=location;
	}
}
