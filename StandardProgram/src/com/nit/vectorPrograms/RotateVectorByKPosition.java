package com.nit.vectorPrograms;

import java.util.Scanner;
import java.util.Vector;

public class RotateVectorByKPosition {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Vector<Integer> v1 = new Vector<Integer>();
		System.out.println("Enter Size of Vector : ");
		int size1 = sc.nextInt();
		System.out.println("Enter  vector element one by one : ");
		for (int i = 1; i <= size1; v1.add(sc.nextInt()), i++)
			;
		System.out.println("Enter number of left Rotatiions : ");
		int n = sc.nextInt();
		for (int a = 1; a <= n % size1; a++) {
			Integer temp = v1.get(0);
			for (int i = 1; i <= v1.size() - 1; v1.set(i - 1, v1.get(i)), i++)
				;
			v1.set(v1.size() - 1, temp);
		}
		System.out.println(v1);
	}
}