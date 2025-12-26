package com.demo.test;

import java.util.Scanner;
import com.demo.service.EmployeeService;
import com.demo.service.EmployeeServiceImpl;
public class EmployeeMngmtSystem {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		EmployeeService eservice = new EmployeeServiceImpl();
		eservice.readFile("empdata.txt");
		int choice = 0;
		do {
			System.out.println("1.Add new employee\n2.Display by id\n3.Modify by id");
			
		}while();
	}

}
