package com.stu;

import java.util.List;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;

public class StudentCrud {
	
	@Autowired
	private Scanner sc;
	
	@Autowired
	private JdbcTemplate template;
	
	public void addStudent() {
		System.out.println("Enter the student rollno");
		String rollno = sc.nextLine();
		
		System.out.println("Enter the student name");
		String name = sc.nextLine();
		
		System.out.println("Enter the student contact mobile number");
		String mob = sc.nextLine();
		
		System.out.println("Enter the student corressponding class");
		String section = sc.nextLine();
		
		System.out.println("Enter the student address");
		String address = sc.nextLine();
		
		System.out.println("Enter tht student father and mother name");
		String fatherName = sc.nextLine();
		String motherName = sc.nextLine();
		
		String query = "insert into students values(?,?,?,?,?,?,?)";
		template.update(query,rollno,name,mob,section,address,fatherName,motherName);
	}
	
	public void deleteStudent() {
		System.out.println("Plese enter the rollno of the student to be deleted");
		String rollno = sc.nextLine();
		String query = "delete from students where rollno=?";
		template.update(query,rollno);
	}

	public void updateStudent() {
		System.out.println("Please enter the rollno and choose what you want to update ");
		
		String rollno = sc.nextLine();
		
		System.out.println("1 : To edit the name of the student");
		System.out.println("2 : To edit the mobile number of the student" );
		System.out.println("3 : To edit the address of the student");
		
		int choice = sc.nextInt();
		sc.nextLine();
		
		if(choice == 1) {
			String name = sc.nextLine();
			String query = "update students set name = ? where rollno = ?";
			template.update(query,name,rollno);
		}
		else if(choice  == 2) {
			String mob = sc.nextLine();
			String query = "update students set mob = ? where rollno = ?";
			template.update(query,mob,rollno);
			
		}
		else if(choice == 3) {
			String address = sc.nextLine();
			String query = "update students set address = ? where rollno = ?";
			template.update(query,address,rollno);
		}
	}
	
	public void SeeAllStudents() {
		
		String sql = "select * from students";
		List<Student> stu = template.query(sql,new StudentMapper());
		for(Student s : stu) {
			System.out.println("Student :" +s.getRollno()+" , "+s.getName()+" , "+s.getSection() );
		}
		
	}
	
}
