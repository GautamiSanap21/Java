package com.demo.dao;

import java.util.Set;

import com.demo.beans.Employee;

public interface EmployeeDao {

	boolean save(Employee e);

	Set<Employee> findAll();

	Employee findById(int id);

	Set<Employee> findByName(String name);

	boolean modifyBySal(int id, double sal);

	boolean removeById(int id);

	boolean removeBySal(double sal);

	Employee findBySal(double sal);

	Set<Employee> sortById();

}
