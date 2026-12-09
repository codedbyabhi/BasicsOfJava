package com.nit.vectorPrograms;

import java.util.Collections;
import java.util.Scanner;
import java.util.Vector;

public class ReverseAVector {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

//		 // method 1
//		  
//	      Vector<Integer> v1 = new Vector<Integer>();
//	      System.out.println("Enter Size of first Vector : ");
//	      int size1 = sc.nextInt();
//	      System.out.println("Enter first vector element one by one : ");
//	      for(int i =1 ;i<=size1;v1.add(sc.nextInt()),i++);
//	      Vector<Integer> res = new Vector<Integer>();
//	      for(int i =  v1.size()-1;i>=0;i--)
//	      {
//	    	  res.add(v1.get(i));
//	      }
//	      System.out.println(res);

//		 // method 2
//		  
//	      Vector<Integer> v1 = new Vector<Integer>();
//	      System.out.println("Enter Size of first Vector : ");
//	      int size1 = sc.nextInt();
//	      System.out.println("Enter first vector element one by one : ");
//	      for(int i =1 ;i<=size1;v1.add(sc.nextInt()),i++);
//	      int left = 0;
//	      int right = v1.size()-1;
//	      while(left<right)
//	      {
//	    	  Integer temp = v1.get(left);
//	    	  v1.set(left,v1.get(right));
//	    	  v1.set(right, temp); 
//	    	  
//	    	  left++;
//	    	  right--;
//	    	  
//	      }
//	      System.out.println(v1);

		// method 3

		Vector<Integer> v1 = new Vector<Integer>();
		System.out.println("Enter Size of first Vector : ");
		int size1 = sc.nextInt();
		System.out.println("Enter first vector element one by one : ");
		for (int i = 1; i <= size1; v1.add(sc.nextInt()), i++)
			;
		Collections.reverse(v1);
		System.out.println(v1);
	}

}
