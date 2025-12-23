package com.studentapp;

import java.util.ArrayList;
import java.util.List;

public class StudentService implements StudentOperations {

	private List<Student> students=new ArrayList<>();
	
	@Override
	public void addStudent(Student student) {
			students.add(student);
			System.out.println("Student Added Succesfully!!!");
		
	}

	@Override
	public void displayStudent() {
		for(Student s : students) {
			s.displayInfo();
			System.out.println("==================================");
		}
		
	}

	
}
