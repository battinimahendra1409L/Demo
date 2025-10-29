package com.mahendraa.methodreference;

public class InstanceMethodref {
	public void m1() {
		for(int i=1;i<=5;i++) {
			System.out.println(i);
		}
	}
	public static void main(String[] args) {
		InstanceMethodref imr = new InstanceMethodref();
		
		Runnable r = imr :: m1;
		
		Thread t = new Thread(r);
		t.start();
	}

}
