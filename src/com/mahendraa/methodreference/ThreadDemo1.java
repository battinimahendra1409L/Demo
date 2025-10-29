package com.mahendraa.methodreference;

public class ThreadDemo1 {

// Approach - 1:

/*implements Runnable {

	@Override
	public void run() {
		for(int i = 1;i<=10;i++) {
			System.out.println(i);
		}
		
	}
	public static void main(String[] args) {
		ThreadDemo1 thd = new ThreadDemo1();
		
		Thread t = new Thread(thd);
		t.start();
	}*/

// Approach -2:

/*
 * public static void main(String[] args) { Runnable r = new Runnable() {
 * 
 * @Override public void run() { for(int i = 1; i<= 8;i++) {
 * System.out.println(i); }
 * 
 * }
 * 
 * };
 * 
 * Thread t = new Thread(r); t.start();
 * 
 * }
 */

	
	public static void main(String[] args) {
		Runnable r = () -> {
			for(int i = 1;i<=10;i++) {
				System.out.println(i);
			}
			
		};
		Thread t = new Thread(r);
		t.start();
	}
}
