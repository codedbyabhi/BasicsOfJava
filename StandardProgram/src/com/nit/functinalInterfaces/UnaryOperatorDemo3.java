package com.nit.functinalInterfaces;

import java.util.function.UnaryOperator;

public class UnaryOperatorDemo3 {
	public static void main(String[] args) {
		UnaryOperator<String> upper = str -> str.toUpperCase();
		
		System.out.println(upper.apply("java"));
	}

}
