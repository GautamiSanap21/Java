package com.demo.dao;

import java.util.List;

import com.demo.beans.Employee;

public interface EmployeeDao {

	boolean save(Employee e);

	List<Employee> findAll();

	Employee findById(int eid);

	boolean removeById(int eid);
	
	boolean removeBySal(double sal);

	List<Employee> findByName(String nm);

	Employee findBySal(double sal);

	boolean modifySal(int eid);

	List<Employee> sortBySal();


}
