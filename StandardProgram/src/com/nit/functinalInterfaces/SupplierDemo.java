package com.nit.functinalInterfaces;

import java.util.function.Supplier;

public class SupplierDemo {
	public static void main(String[] args) {
		Supplier<Integer> s = () -> (int) (Math.random() * 100);

		for (int i = 1; i <= 5; i++) {
			System.out.println(s.get());

		} 
	}
}
