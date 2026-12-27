package com.nit.vectorPrograms;

import java.util.ArrayList;
import java.util.Vector;

public class VectorProblem2 {

	public static void main(String[] args) throws InterruptedException {

		Vector<Integer> v = new Vector<Integer>();

		long vStartTime = System.nanoTime();

		
		for (int i = 1; i <= 5000000; i++) {
			v.addElement(i);
		}
		long vEndTime = System.nanoTime();

		System.out.println(
				"Total time taken by Vector to add 500000 elements = " + ((vEndTime - vStartTime) / 1000000.0) + "ms");

		Thread.sleep(2000);
		System.gc();

		ArrayList<Integer> al = new ArrayList<Integer>();

		long alStartTime = System.nanoTime();

		for (int i = 1; i <= 5000000; i++) {
			al.add(i);
		}
		long alEndTime = System.nanoTime();
		System.out.println("Total time taken by ArrayList to add 500000 elements = "
				+ ((alEndTime - alStartTime) / 1000000.0) + "ms");
	}
}
