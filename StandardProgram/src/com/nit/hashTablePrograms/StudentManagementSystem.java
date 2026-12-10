package com.nit.hashTablePrograms;

import java.util.Hashtable;
import java.util.Scanner;

public class StudentManagementSystem {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		StudentManagement sm = new StudentManagement();
		System.out.println("Enter number of students : ");
		int n = sc.nextInt();
		
		for(int i =1;i<=n;i++) {
			System.out.println("Enter Student ID, name and marks of Student : "+i);
			int studentId = sc.nextInt();
			sc.nextLine();
			String name = sc.nextLine();
			double marks = sc.nextDouble();
			
			sm.addStudent(new Student(studentId, name, marks));
		}
		
		System.out.println("Enter student ID to display the details : ");
		int id = sc.nextInt();
		sm.display(id);
	}
}

class StudentManagement {

	public Hashtable<Integer, Student> table = new Hashtable<Integer, Student>();

	public void addStudent(Student s) {
		
		table.put(s.studentId, s);
		System.out.println(s.name+" is added sucessfully...!");
	}
	
	public void display(int id) {
		
		if(table.containsKey(id)) {
			System.out.println(table.get(id));
		}
		else {
			System.out.println("Student ID doesn't exits");
		}

	}

}

class Student {
	public int studentId;
	public String name;
	public double marks;

	public Student(int studentId, String name, double marks) {

		this.studentId = studentId;
		this.name = name;
		this.marks = marks;
	}

	public String toString() {
		
		return "Student [studentId = " + studentId + ", name = " + name + ", marks = " + marks + "]";
	}

}
