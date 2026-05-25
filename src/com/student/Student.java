package com.student;

public class Student {
	
	int id;
	String name;
	String city;
	double marks;
	
	
	Student(int id, String name, String city, double marks){
		
		this.id = id;
		this.name = name;
		this.city = city;
		this.marks = marks;
	}

	void display() {
		System.out.println("Id : " +  id);
		System.out.println("Name : " + name);
		System.out.println("City "+ city);
		System.out.println("Marks : " + marks);
	}
}
