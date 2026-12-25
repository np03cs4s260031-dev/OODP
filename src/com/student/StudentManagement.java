package com.student;
import java.util.ArrayList;
public class StudentManagement {
	
	static ArrayList<String> students = new ArrayList<>();
	public static void main(String[] args) {
		System.out.println("welcome to Student Management System");
		System.out.println("....................");
		
		addStudent("Ronisha");
		addStudent("Nitika");
		addStudent("Amisha");
		addStudent("Prekshya");
		addStudent("Swastika");
		addStudent("Bisakha");
		
		displayInfo();
		
		searchStudent();
	}
	
	public static void addStudent(String name) {
		students.add(name);
		System.out.println(name+ "added successfully");
	}
	public static void displayInfo() {
		System.out.println("Student list:");
		for(String student: students) {
			System.out.println(student);
		}
	}
	public void searchStudent(String name) {
		
		if(students.contains(name)) {
			System.out.println(name+ "Found");
		}
		else {
			System.out.println(name+ "not found");
		}
	}

}
