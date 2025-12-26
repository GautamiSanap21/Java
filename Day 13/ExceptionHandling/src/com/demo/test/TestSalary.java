package com.demo.test;
import java.util.Iterator;
import java.util.Scanner;
import com.demo.beans.*;
import com.demo.service.*;
import com.demo.exception.NegativeSalaryException;

public class TestSalary {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		for (int i = 0; i < 3; i++) {
			try {	
				System.out.print("Enter Salary: ");
				double sal = sc.nextDouble();
				if (sal<0) {
					throw new NegativeSalaryException ("Salary Cannot be Negative");
				}
				System.out.println("Salary :" +sal);
				break;
			}catch(NegativeSalaryException e) {
				System.out.println(e.getMessage());
			}

	}
	}
}
