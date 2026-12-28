package com.nit.collectionProgram;

public class WrapperClass {

	public static void main(String[] args) {
		
		// Boxing method 1
		//Integer a = new Integer(10); // explicit-boxing
		//Integer b = new Integer(20); // explicit-boxing

		//AutoBoxing method
		Integer a = 10;
		Integer b = 20;

		
		//Unboxing method 
		//int c = (int) a ;
		//int d = (int) b ;

		// AutoUnboxing method
		int c = a;
		int d = b;

		System.out.println((int) a + (int) b);
		System.out.println(c + d);
		System.out.println(a + b);

	}

}
