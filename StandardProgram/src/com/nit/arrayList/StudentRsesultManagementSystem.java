package com.nit.arrayList;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class StudentRsesultManagementSystem {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number of Students : ");
		int n = sc.nextInt();
		ArrayList<Student> list = new ArrayList<>();

		for (int i = 1; i <= n; i++) {
			System.out.println("Enter Roll no, name and marks of the Student " + i);
			int rollNo = sc.nextInt();
			//sc.nextLine();
			String name = sc.next();
			int marks = sc.nextInt();
			list.add(new Student(rollNo, name, marks));
		}
		Collections.sort(list);
		for (Student std : list) {
			System.out.println(std);
		}
	}
}

class Student implements Comparable<Student> {
	public int rollNo;
	public String name;
	public int marks;

	public Student(int rollNo, String name, int marks) {

		this.rollNo = rollNo;
		this.name = name;
		this.marks = marks;
	}

	public String toString() {
		return "Student [rollNo=" + rollNo + ", name=" + name + ", marks=" + marks + "]";
	}

	public int compareTo(Student o) {

		if (this.marks != o.marks) {
			return o.marks - this.marks;
		} else {
			return this.rollNo - o.rollNo;
		}
	}

}
