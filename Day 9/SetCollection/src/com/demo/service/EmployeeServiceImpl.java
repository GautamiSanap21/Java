package com.demo.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import java.util.Set;

import com.demo.beans.Employee;
import com.demo.dao.EmployeeDao;
import com.demo.dao.EmployeeDaoImpl;

public class EmployeeServiceImpl implements EmployeeService {
	EmployeeDao edao;
	public EmployeeServiceImpl() {
		edao = new EmployeeDaoImpl();
		
	}

	@Override
	public boolean addNewEmployee() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter id");
		int id = sc.nextInt();
		System.out.println("Enter name");
		String name = sc.next();
		System.out.println("Enter joining date");
		String date = sc.next();
		LocalDate ldt = LocalDate.parse(date, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
		System.out.println("Enter salary");
		double sal = sc.nextDouble();
		
		Employee e = new Employee(id,name,date,sal);
		return edao.save(e);
	}

	@Override
	public Set<Employee> displayAll() {
		return edao.findAll();
		
	}

	@Override
	public Employee searchById(int id) {
		return edao.findById(id);
	}

	@Override
	public Set<Employee> searchByName(String name) {
		return edao.findByName(name);
	}

	@Override
	public boolean updateBySal(int id, double sal) {
		return edao.modifyBySal(id,sal);
	}

	@Override
	public boolean deleteById(int id) {
		return edao.removeById(id);
	}

	@Override
	public boolean deleteBySal(double sal) {
		return edao.removeBySal(sal);
	}

	@Override
	public Employee searchBySal(double sal) {
		return edao.findBySal(sal);
	}

	@Override
	public Set<Employee> sortById() {
		return edao.sortById();
	}

}
