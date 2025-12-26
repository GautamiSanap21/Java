package com.demo.service;
import java.util.Scanner;
import com.demo.exception.NegativeSalaryException;
import com.demo.beans.*;

public class MyService {
	public void acceptData() throws NegativeSalaryException {
		Scanner sc = new Scanner(System.in);
		Employee emp = new Employee(1,"abc","12345678",100000);
		emp.setSal(-2000);
	}
}
