package com.mahendraa.practise;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Demo2 {
	public static void main(String[] args) {
		

		Test t1 = new Test("Mahendra",25);
		Test t2 = new Test("Rajesh",18);
		Test t3 = new Test("Ramya",30);
		Test t4 = new Test("Kalyani",6);
		Test t5 = new Test("Raju",10);
		
		List<Test> persons = Arrays.asList(t1,t2,t3,t4,t5);
		
		Predicate<Test> p = n -> n.age>=18;
		
		
		for(Test person :persons) {
			if(p.test(person)) {
				System.out.println(person.name);
				
			}
			
		}
		 
		
		
		
		
	}

}

class Test{
	String name;
	int age;
	
	Test(String name,int age){
		this.name=name;
		this.age=age;
	}

	@Override
	public String toString() {
		return "Test [name=" + name + ", age=" + age + "]";
	}
}
