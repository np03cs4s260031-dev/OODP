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
		
<<<<<<< HEAD
		searchStudent();
=======
		searchStudent("Ramesh");
		
		deleteStudent("Bisakha");
>>>>>>> feature-delete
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
<<<<<<< HEAD
	public void searchStudent(String name) {
=======
	public static void searchStudent(String name) {
>>>>>>> feature-delete
		
		if(students.contains(name)) {
			System.out.println(name+ "Found");
		}
		else {
			System.out.println(name+ "not found");
		}
	}
<<<<<<< HEAD
=======
	public static void deleteStudent(String name) {
		if(students.remove(name)) {
			System.out.println(name+ "record deleted successfully");
		}
		else {
			System.out.println(name+ "record not found");
		}
	}
>>>>>>> feature-delete

}
