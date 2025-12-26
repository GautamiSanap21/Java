package com.demo.service;

import java.util.Set;

import com.demo.beans.Employee;

public interface EmployeeService {

	boolean addNewEmployee();

	Set<Employee> displayAll();

	Employee searchById(int id);

	Set<Employee> searchByName(String name);

	boolean updateBySal(int id, double sal);

	boolean deleteById(int id);

	boolean deleteBySal(double sal);

	Employee searchBySal(double sal);

	Set<Employee> sortById();

}
