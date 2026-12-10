package com.nit.hashMapPrograms;

import java.util.LinkedHashMap;
import java.util.Scanner;

public class StudentAttendanceManagementSystem {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int choice = 0;
		AttendanceManagement at = new AttendanceManagement();

		do {
			System.out.println("1. Register Student / Mark Attendance");
			System.out.println("2. Update Attendance");
			System.out.println("3. Search Student");
			System.out.println("4. Display all Attendance Records");
			System.out.println("5. Count present Student");
			System.out.println("6. Exit");

			choice = sc.nextInt();

			switch (choice) {

			case 1 -> {
				System.out.println("Enter Id, Name and Attendance ststus : ");
				int id = sc.nextInt();
				sc.nextLine();
				String name = sc.nextLine();
				String attendanceStatus = sc.nextLine();
				at.markAttendance(new Students(id, name, attendanceStatus));

			}

			case 2 -> {
				System.out.println("Enter Id, Status : ");
				int updateId = sc.nextInt();
				sc.nextLine();
				String updateStatus = sc.nextLine();
				at.uppdateAttendance(updateId, updateStatus);
			}

			case 3 -> {
				System.out.println("Enter Student Id to Search : ");
				int searchID = sc.nextInt();
				System.out.println(at.searchStudent(searchID));
			}

			case 4 -> {
				at.displayAttendance();
			}

			case 5 -> {
				System.out.println("Count of students Present : "+at.countPresentStudent());

			}

			case 6 -> {}

			default -> {
				System.out.println("Invalid Input");
			}
			}
		} while (choice != 6);
	}

}

class AttendanceManagement {

	LinkedHashMap<Integer, Students> map = new LinkedHashMap<Integer, Students>();

	public void markAttendance(Students std) {

		map.put(std.getId(), std);

	}

	public void uppdateAttendance(int id, String status) {
		if (map.containsKey(id)) {
			map.get(id).setAttenceStatus(status);
		}
	}

	public Students searchStudent(int id) {

		return map.get(id);
	}

	public void displayAttendance() {
		for (Students std : map.values()) {
			System.out.println(std.getName() + " : " + std.getAttenceStatus());
		}
	}

	public int countPresentStudent() {

		int count = 0;

		for (Students std : map.values()) {
			count++;
		}
		return count;

	}
}

class Person {
	int id;
	String name;

	public Person(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String toString() {
		return "Person [id = " + id + ", name = " + name + "]";
	}
}

class Students extends Person {

	String attenceStatus;

	public Students(int id, String name, String attenceStatus) {
		super(id, name);
		this.attenceStatus = attenceStatus;
	}

	public String getAttenceStatus() {
		return attenceStatus;
	}

	public void setAttenceStatus(String attenceStatus) {
		this.attenceStatus = attenceStatus;
	}

	public String toString() {
		return "Students [attenceStatus=" + attenceStatus + ", id=" + id + ", name=" + name + "]";
	}
}
