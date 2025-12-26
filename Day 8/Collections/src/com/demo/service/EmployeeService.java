package com.demo.service;

import java.util.List;

import com.demo.beans.Employee;

public interface EmployeeService {

	boolean addNewEmployee();

	List<Employee> displayAll();

	Employee searchById(int eid);

	boolean deleteById(int eid);

	List<Employee> findByName(String nm);
	
	Employee searchBySal(double sal);
	
	boolean deleteBySal(double sal);

	boolean updateBySal(int eid);

	List<Employee> sortBySalary();

}
