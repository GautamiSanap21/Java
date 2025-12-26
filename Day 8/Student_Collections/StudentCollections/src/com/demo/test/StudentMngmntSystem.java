package com.demo.test;
import java.util.List;
import java.util.Scanner;

import com.demo.beans.Student;
import com.demo.service.StudentService;
import com.demo.service.StudentServiceImpl;

public class StudentMngmntSystem {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		
		StudentService sservice = new StudentServiceImpl();
		
		
		int choice = 0;
		do {
			System.out.println("1. Add New Student \n2. Display All Students ");
			System.out.println("\n3. Sort By Id \n4. Sort By Name \n5. Sort By Marks");
			System.out.println("\n6. Exit \nChoice : ");
			choice = sc.nextInt();
			
			switch (choice) {
			case 1->{
				boolean status = sservice.addNewStudent();
			}
			case 2->{
				List<Student> slist = sservice.displayAll();
				slist.forEach(System.out::println);
			}
			
			case 3->{
				List<Student> slist = sservice.sortById();
			}
			case 4->{
				List<Student> slist = sservice.sortByName();
			}
			case 5->{
				
			}
			case 6->{
				sc.close();
				System.out.println("Dhanyawad...");
			}
			default->{
				System.out.println("Wrong choice");
			}
				
			}
			
		} while (choice!=6);
		

	}

}
