package com.demo.dao;

import java.util.HashSet;
import java.util.TreeSet;
import java.util.Set;

import com.demo.beans.Employee;

public class EmployeeDaoImpl implements EmployeeDao{
	
	static Set<Employee> eset = new HashSet();
	static {
	eset.add(new Employee(1, "abc", "12/12/1212", 123123));
	eset.add(new Employee(2, "abc", "10/10/1212", 2345345));
	eset.add(new Employee(2, "abc", "10/10/1212", 2345345));
	eset.add(new Employee(3, "def", "09/10/2020", 342345));
	}
	Set<Employee> eset1 = new HashSet<>();
	
	@Override
	public boolean save(Employee e) {
		return eset.add(e);
	}

	@Override
	public Set<Employee> findAll() {
		return eset;
		
	}

	@Override
	public Employee findById(int id) {
		for(Employee e:eset) {
			if(e.getEmpid()==id) {
				return e;
			}
		}
		return null;
	}

	@Override
	public Set<Employee> findByName(String name) {
		
		for(Employee e:eset) {
			if(e.getEmpName().equals(name)) {
				eset1.add(e);
			}
		}
		if(eset1.size()>0) {
			return eset1;
		}
		return null;
	}

	@Override
	public boolean modifyBySal(int id, double sal) {
		Employee e = findById(id);
		if(e!=null) {
			e.setSalary(sal);
			return true;
		}
		return false;
	}

	@Override
	public boolean removeById(int id) {
		Employee e = findById(id);
		if(e!=null) {
			eset.remove(e);
			return true;
		}
		return false;

	}

	@Override
	public boolean removeBySal(double sal) {
			return eset.removeIf(e -> e.getSalary()>sal);
	}

	@Override
	public Employee findBySal(double sal) {
		for(Employee e:eset) {
			if(e.getSalary()==sal) {
				return e;
			}
		}
		return null;
	}

	@Override
	public Set<Employee> sortById() {
		Set<Employee> tset = new TreeSet();
		for(Employee e:eset) {
			tset.add(e);
		}
		return tset;
		
	}
}
	
