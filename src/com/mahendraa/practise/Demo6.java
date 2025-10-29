package com.mahendraa.practise;

public class Demo6  {
	public static void main(String[] args) {
		
		Runnable r = new Runnable() {

			@Override
			public void run() {
				for(int i = 1;i<=9;i++) {
					System.out.println(i);
				}
				
			}
			
		};
		
		Thread t = new Thread(r);
		t.start();
		
		//Approach 2
		/*
		 * Runnable r =() -> { for(int i =1;i<=5;i++) { System.out.println(i); }
		 * 
		 * }; Thread t = new Thread(r); t.start();
		 */
		
		
		// Approach 1
		/*
		 * Demo6 d = new Demo6(); Thread t = new Thread(d); t.start(); }
		 * 
		 * @Override public void run() { for(int i =1 ;i<=6;i++) {
		 * System.out.println(i); }
		 */
	}

}
