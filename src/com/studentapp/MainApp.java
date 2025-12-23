package com.studentapp;

public class MainApp {
	public static void main(String[] args) {
	StudentOperations std=new StudentService();
	
	Student s1= new Student(101, "Ganesh", 22, "Computer Science Engineering");
	Student s2= new Student(102, "Milan", 18, "Mechanical Engineering"); 
	
	std.addStudent(s1);
	std.addStudent(s2);
	
	std.displayStudent();
	}
}
