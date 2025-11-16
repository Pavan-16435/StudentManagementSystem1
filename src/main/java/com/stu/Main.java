package com.stu;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;



public class Main {
	
	@Autowired
	private Scanner sc;
	
	@Autowired
	private StudentCrud stu;
	
	public void curd() {
	
	boolean flag = true;
	
	while(flag){
		System.out.println("Welcome admin");
		System.out.println("1 : Adding Student");
		System.out.println("2 : Deleting Student");
		System.out.println("3 : Updating Student" );
		System.out.println("4 : List of all Students");
		System.out.println("5 : exit");
		int choice = sc.nextInt();
		sc.nextLine();
		switch(choice) {
			case 1:
				stu.addStudent();
				break;
				
			case 2:
				stu.deleteStudent();;
				break;
				
			case 3:
				stu.updateStudent();;
				break;
				
			case 4:
				stu.SeeAllStudents();;
				break;
				
			case 5:
				System.out.println("Thanks");
				flag = false;
				break;
				
			default : System.out.println("Invalid choice");
		
		}
	}
	
	}
}
