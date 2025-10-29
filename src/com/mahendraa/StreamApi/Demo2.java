package com.mahendraa.StreamApi;

import java.util.stream.Stream;

public class Demo2 {
	public static void main(String[] args) {
		
		User u1 = new User("Mahendra",26,50000);
		User u2 = new User("Mahe",24,10000);
		User u3 = new User("Mahindra",16,40000);
		User u4 = new User("Murali",18,80000);
		User u5 = new User("Sai",15,70000);
		User u6 = new User("Pavan",6,90000);
		User u7 = new User("Mani",10,100000);
		
		Stream<User> stream = Stream.of(u1,u2,u3,u4,u5,u6,u7);
		
		// stream.filter(u -> u.age >= 18 && u.name.startsWith("M")).forEach(u -> System.out.println(u));
		
		stream.filter(u -> u.age >=25)
		.filter(u -> u.name.startsWith("M"))
		.forEach(u -> System.out.println(u));

}

		
	}
	



class User{
	String name;
	int age;
	double salary;
	
	
 User(String name,int age,double salary){
		
		this.name= name;
		this.age=age;
		this.salary=salary;
		
		
		
	}


	@Override
	public String toString() {
		return "User [name=" + name + ", age=" + age + ", salary=" + salary + "]";
	}
}
