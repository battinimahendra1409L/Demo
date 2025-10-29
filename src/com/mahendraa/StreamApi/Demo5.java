package com.mahendraa.StreamApi;

import java.util.stream.Stream;

public class Demo5 {
	
	//Task : Print Emp Name with Emp age whose salary is >= 50,000 using Stream API.

	public static void main(String[] args) {
		
		Employeee e1 = new Employeee("Mahendra",25,30000);
		Employeee e2 = new Employeee("Mahe",20,80000);
		Employeee e3 = new Employeee("Mahindra",27,3000);
		Employeee e4 = new Employeee("Rajesh",16,8000);
		Employeee e5 = new Employeee("Ramya",12,130000);
		Employeee e6 = new Employeee("Sai",10,10000);
		
		Stream<Employeee> streams = Stream.of(e1,e2,e3,e4,e5,e6);
		
		streams.filter(e -> e.salary >=50000).forEach(e -> System.out.println( e.name +"-"+e.age));
		
	}

}

class Employeee{
	String name;
	int age;
	Double salary;
	
	Employeee(String name,int age,double salary){
		this.name=name;
		this.age=age;
		this.salary=salary;
		
	}

	@Override
	public String toString() {
		return "Employee [name=" + name + ", age=" + age + ", salary=" + salary + "]";
	}
}


