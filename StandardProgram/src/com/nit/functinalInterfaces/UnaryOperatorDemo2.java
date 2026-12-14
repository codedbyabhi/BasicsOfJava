package com.nit.functinalInterfaces;

import java.util.function.UnaryOperator;

public class UnaryOperatorDemo2 {
	public static void main(String[] args) {
		
		UnaryOperator<Integer> doubleValue = num -> num * 2;
		
		//UnaryOperator contains a single abstract method apply().
		//apply() method accepts one input and returns one output of the same type.
		
		System.out.println(doubleValue.apply(10));
		System.out.println(doubleValue.apply(25));
	}

}
