package com.studentapp;

public class Student extends Person{
	
	protected int studentID;
	protected String department;

	public Student(int age, String name,int studentID,String department) {
		super(age, name);
		this.studentID=studentID;
		this.department=department;
	}

	public int getStudentID() {
		return studentID;
	}
	public void setStudentID(int studentID) {
		this.studentID=studentID;
	}
	public String getDepatment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department=department;
	}
	@Override
	public void displayInfo() {
		super.displayInfo();
		System.out.println("Student ID "+studentID);
		System.out.println("Department "+department);
	}
}
