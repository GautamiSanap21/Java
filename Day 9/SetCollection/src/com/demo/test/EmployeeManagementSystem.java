package com.demo.test;
import java.util.Scanner;
import java.util.Set;

import com.demo.service.EmployeeServiceImpl;
import com.demo.beans.Employee;
import com.demo.service.EmployeeService;

public class EmployeeManagementSystem {

	public static void main(String[] args) {
		EmployeeService eservice = new EmployeeServiceImpl();
		Scanner sc = new Scanner(System.in);
		int choice=0;
		do {
			System.out.println("1.Add new employee\n2.Display all\n3.Search by id");
			System.out.println("4.Search By Name\n5.Update by Salary\n6.Delete by id");
			System.out.println("7.Delete by salary\n8.Search by Salary\n9.Sort by ID\n10.Exit\nchoice");
			choice = sc.nextInt();
			switch (choice) {
			case 1-> {
				boolean status = eservice.addNewEmployee();
				if(status) {
					System.out.println("Added successfully");
				}else {
					System.out.println("Not found");
				}
			}
			case 2->{
				Set<Employee> eset = eservice.displayAll();
				eset.forEach(System.out::println);
				
				}
			case 3 ->{
				System.out.println("Enter id");
				int id = sc.nextInt();
				Employee e = eservice.searchById(id);
				if(e!=null) {
					System.out.println(e);
				}else {
					System.out.println("not found");
				}
			}
			case 4->{
				System.out.println("Enter Name");
				String name = sc.next();
				Set<Employee> e = eservice.searchByName(name);
				if(e!=null) {
					e.forEach(System.out::println);
				}else {
					System.out.println("not found");
				}
			}
			case 5->{
				System.out.println("Enter id");
				int id = sc.nextInt();
				System.out.println("Enter salary");
				double sal = sc.nextDouble();
				boolean status = eservice.updateBySal(id,sal);
				if(status) {
					System.out.println("Updated successfully");
				}else {
					System.out.println("not found");
				}
				
			}
			
			
			case 6 ->{
				System.out.println("Enter id");
				int id = sc.nextInt();
				boolean status = eservice.deleteById(id);
				if(status) {
					System.out.println("Deleted Successfully");
				}else {
					System.out.println("not found");
				}
			}
			
			case 7 ->{
				System.out.println("Enter salary");
				double sal = sc.nextDouble();
				boolean status = eservice.deleteBySal(sal);
				if(status) {
					System.out.println("Deleted Successfully");
				}else {
					System.out.println("not found");
				}
			}
			
			case 8 ->{
				System.out.println("Enter salary");
				double sal = sc.nextDouble();
				Employee e = eservice.searchBySal(sal);
				if(e!=null) {
					System.out.println(e);
				}else {
					System.out.println("not found");
				}
			}
			
			case 9 -> {
				Set<Employee> eset = eservice.sortById();
				eset.forEach(System.out::println);
			}

			case 10->{
				System.out.println("thank you");
			}
			
			
			default->{
				System.out.println("wrong choice");
			}
			}
			
		} while (choice!=10);
		sc.close();

		
	}
}
