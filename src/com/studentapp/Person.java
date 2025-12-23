package com.studentapp;

public class Person {

	private String name;
	private int age;
	
	public Person(int age,String name) {
		this.age=age;
		this.name=name;
	}
	public void displayInfo() {
		System.out.println("Name "+name);
		System.out.println("Age "+age);
		
	}
}
