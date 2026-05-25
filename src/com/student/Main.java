package com.student;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
	
	public static void main(String [] args) {
		
		ArrayList<Student> student = new ArrayList<>();
		
		Scanner sc = new Scanner (System.in);
		
		System.out.println("Enter number of student : ");
		int n = sc.nextInt();
		
		for( int i=1; i<=n;i++) {
			System.out.println("Enter id : ");
			int id = sc.nextInt();
			sc.nextLine();

		    System.out.println("Enter Name:");
		    String name = sc.nextLine();
		    
		    System.out.println("Enter City :");
		    String city = sc.nextLine();

		    System.out.println("Enter Marks:");
		    double marks = sc.nextDouble();

		    student.add(new Student(id,name, city,marks));
		}
		
		for(Student s : student) {
			s.display();
			
			System.out.println(" --------------");
		}
		
	}

}
