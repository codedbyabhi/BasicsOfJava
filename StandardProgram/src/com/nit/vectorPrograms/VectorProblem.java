package com.nit.vectorPrograms;

import java.util.Vector;

public class VectorProblem {
	public static void main(String[] args) throws InterruptedException {

		Vector<Integer> v1 = new Vector<Integer>();

		Thread t1 = new Thread(() -> {
			
			v1.addAll(v1);
				
		});
		Thread t2 = new Thread(() -> {

			v1.addAll(v1);
			
		});
		Thread t3 = new Thread(() -> {

			v1.addAll(v1);
			
		});
		Thread t4 = new Thread(() -> {

			v1.addAll(v1);
			
		});
		Thread t5 = new Thread(() -> {

			v1.addAll(v1);
			
		});

		t1.start();
		t2.start();
		t3.start();
		t4.start();
		t5.start();
		t1.join();
		t2.join();
		t3.join();
		t4.join();
		t5.join();

		System.out.println(v1);
		System.out.println("End of the Execution.");

	}
}
class Remote{
	Vector<Integer> v = new Vector<Integer>();
	
}