package com.mahendraa.StreamApi;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Task {
	public static void main(String[] args) {
		
		Test t1 = new Test(2,"Mahendra",50000.00);
		Test t2 = new Test(3,"Nadhini",2000.00);
		Test t3 = new Test(4,"Ramya",90000.00);
		Test t4 = new Test(5,"Srileka",1000.00);
		Test t5 = new Test(6,"SaiPriya",450000.00);
		Test t6 = new Test(7,"Kalyani",550000.00);
		
		List<Test> namee = Arrays.asList(t1,t2,t3,t4,t5,t6);
		
		Optional<Test> max = namee.stream().collect(Collectors.maxBy(Comparator.comparing(e -> e.salary)));
		System.out.println("Maximum salary :" +max.get().salary );
		
		Optional<Test> min = namee.stream().collect(Collectors.minBy(Comparator.comparing(e -> e.salary)));
		System.out.println("Minimum salary :"+min.get().salary);
		
		double avg = namee.stream().collect(Collectors.averagingDouble(e -> e.salary));
		
		System.out.println("Average salary is ::"+avg);
	}

}

class Test{
	int id;
	String name;
	double salary;
	
	Test(int id, String name,double salary){
		this.id = id;
		this.name= name;
		this.salary=salary;
		
	}

	@Override
	public String toString() {
		return "Test [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}
}
